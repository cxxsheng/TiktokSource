package com.ss.android.ugc.aweme.main.landing.push;

import X.C21626919dg;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes42.dex */
public final class PushLandingServiceImpl implements IPushLandingService {
    public static volatile PushLandingServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(689));

    public static PushLandingServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (PushLandingServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PushLandingServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.push.IPushLandingService
    public final boolean LIZ(C21626919dg c21626919dg) {
        if (c21626919dg == null) {
            return false;
        }
        String str = c21626919dg.b.LJ;
        if (str == null) {
            str = "";
        }
        if (!TextUtils.equals(str, "click_push_recommend") && !TextUtils.equals(str, "trending_videos") && !TextUtils.equals(str, "click_push_interest_author")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x018e  */
    @Override // com.ss.android.ugc.aweme.main.landing.push.IPushLandingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.fragment.app.FragmentActivity r12) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.landing.push.PushLandingServiceImpl.LIZIZ(androidx.fragment.app.FragmentActivity):void");
    }

    public static void LJ(Intent intent, Bundle bundle, String str) {
        bundle.putString("hp_original_uri", str);
        bundle.putBundle("hp_intent_extra_bundle", intent.getExtras());
        if (!bundle.containsKey("enter_from") && intent.hasExtra("enter_from")) {
            bundle.putString("enter_from", intent.getStringExtra("enter_from"));
        }
        if (!bundle.containsKey("enter_method") && intent.hasExtra("enter_method")) {
            bundle.putString("enter_method", intent.getStringExtra("enter_method"));
        }
        if (!bundle.containsKey("route_cid") && !bundle.containsKey("hp_route_cid") && intent.hasExtra("route_cid")) {
            bundle.putString("route_cid", intent.getStringExtra("route_cid"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    @Override // com.ss.android.ugc.aweme.main.landing.push.IPushLandingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(android.os.Bundle r16, android.content.Intent r17, com.ss.android.ugc.aweme.gateway.TabRouteConfig r18, androidx.fragment.app.FragmentActivity r19, X.C1BQH r20) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.landing.push.PushLandingServiceImpl.LIZJ(android.os.Bundle, android.content.Intent, com.ss.android.ugc.aweme.gateway.TabRouteConfig, androidx.fragment.app.FragmentActivity, X.1BQH):java.lang.String");
    }
}
