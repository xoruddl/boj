#include <iostream>
#include <algorithm>
using namespace std;

typedef long long ll;

int T;
ll A, B, N;

int main() {
	ios::sync_with_stdio(0); cin.tie(0);
    
    cin >> T;
    for (int t = 0; t < T; t++) {
    	cin >> A >> B >> N;
        int ans = 0;
		while (1) {
        	ans++;
            if (A > B) {
                B += A;
            } 
            else {
            	A += B;
            }
            
            if (A > N || B > N) {
				cout << ans << '\n';
                break;
            }
        }
    }
}