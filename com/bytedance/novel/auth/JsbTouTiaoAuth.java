package com.bytedance.novel.auth;

import X.C0IGY;
import com.aweme.account.toutiaoauth.BaseTouTiaoAuth;
import com.ss.android.agilelogger.ALog;

/* loaded from: classes13.dex */
public final class JsbTouTiaoAuth extends BaseTouTiaoAuth {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.aweme.account.toutiaoauth.BaseTouTiaoAuth, X.InterfaceC810960Vkp
    public final void LIZIZ(int i, String str, String str2, boolean z) {
        if (!z && i == -2) {
            C0IGY c0igy = this.LJI;
            if (c0igy != null) {
                c0igy.onCancel();
            }
            ALog.i("JsbTouTiaoAuth", "user cancel auth");
            return;
        }
        super.LIZIZ(i, str, str2, z);
    }
}
