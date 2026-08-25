#include <iostream>
#include <algorithm>
using namespace std;

int main() {
    int N;
    cin >> N;

    int x1[100], x2[100];

    for (int i = 0; i < N; i++) {
        cin >> x1[i] >> x2[i];
    }

    int ans = 1e9;

    for (int remove = 0; remove < N; remove++) {
        int mn = 1e9;
        int mx = -1e9;

        for (int i = 0; i < N; i++) {
            if (i == remove) continue;

            mn = min(mn, x1[i]);
            mx = max(mx, x2[i]);
        }

        ans = min(ans, mx - mn);
    }

    cout << ans;

    return 0;
}