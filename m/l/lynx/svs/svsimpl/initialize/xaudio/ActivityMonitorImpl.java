package m.l.lynx.svs.svsimpl.initialize.xaudio;

import X.C2201911Azq;
import X.InterfaceC2200551Axe;
import X.InterfaceC2201931Azs;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ActivityMonitorImpl implements InterfaceC2200551Axe, ActivityStack.OnAppBackGroundListener {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(577));

    @Override // X.InterfaceC2200551Axe
    public final boolean isAppBackground() {
        return ActivityStack.isAppBackGround();
    }

    public ActivityMonitorImpl() {
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        ((C2201911Azq) this.a.getValue()).LIZIZ(AFLambdaS405S0000000_46.get$arr$(320));
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        ((C2201911Azq) this.a.getValue()).LIZIZ(AFLambdaS405S0000000_46.get$arr$(321));
    }

    @Override // X.InterfaceC2200551Axe
    public final void LIZ() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Object systemService = applicationContext.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            activityManager.moveTaskToFront(topActivity.getTaskId(), 0);
            return;
        }
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext.getPackageManager(), applicationContext.getPackageName());
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
    }

    @Override // X.InterfaceC2200551Axe
    public final void LIZIZ(InterfaceC2201931Azs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((C2201911Azq) this.a.getValue()).LIZ(listener);
    }

    @Override // X.InterfaceC2200551Axe
    public final void LIZJ(InterfaceC2201931Azs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((C2201911Azq) this.a.getValue()).LIZ.remove(listener);
    }
}
