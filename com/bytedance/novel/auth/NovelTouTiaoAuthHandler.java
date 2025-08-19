package com.bytedance.novel.auth;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NovelTouTiaoAuthHandler {
    public final Activity LIZ;
    public final Function2<Boolean, Object, Unit> LIZIZ;
    public final JsbTouTiaoAuth LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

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

    /* JADX WARN: Multi-variable type inference failed */
    public NovelTouTiaoAuthHandler(Activity activity, Function2<? super Boolean, Object, Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = function2;
        JsbTouTiaoAuth jsbTouTiaoAuth = new JsbTouTiaoAuth();
        this.LIZJ = jsbTouTiaoAuth;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 74));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 76));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 75));
        this.LJFF = lazy;
        jsbTouTiaoAuth.LIZLLL(activity, (NovelTouTiaoAuthHandler$platformAuthorizeResult$2$1) lazy.getValue(), "toutiao_v2");
    }

    public static Map LIZ(ThirdPartyAuthInfo thirdPartyAuthInfo, int i, String str) {
        ILoginService iLoginServiceLoginService;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(thirdPartyAuthInfo.d)) {
            map.put("uid", Uri.encode(thirdPartyAuthInfo.d));
        }
        if (i != -1) {
            map.put("verify_type", Uri.encode(String.valueOf(i)));
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("verified_ticket", Uri.encode(str));
        }
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iLoginServiceLoginService = iAccountServiceLIZLLL.loginService()) != null) {
            iLoginServiceLoginService.LJIILIIL();
        }
        if (!TextUtils.isEmpty(thirdPartyAuthInfo.j)) {
            map.put("profile_key", Uri.encode(thirdPartyAuthInfo.j));
        }
        return map;
    }
}
