package kotlin.jvm.internal;

import X.C0LIT;
import X.C1800980wrF;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenPlatformGetLocationMethod;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes30.dex */
public class ALambdaS5S2210000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2210000_35 aLambdaS5S2210000_35, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        OpenPlatformGetLocationMethod.LJ((OpenPlatformGetLocationMethod) aLambdaS5S2210000_35.l3, "mp_location_sys_click", aLambdaS5S2210000_35.s0, aLambdaS5S2210000_35.s1, false, 0L, 0, 0, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "refuse")), aLambdaS5S2210000_35.z4, 248);
        ((Function1) aLambdaS5S2210000_35.l2).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2210000_35 aLambdaS5S2210000_35, Object obj, Object obj2) {
        boolean z;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (DevicesUtil.isMiui()) {
            Activity activity = (Activity) aLambdaS5S2210000_35.l2;
            if (activity != null) {
                Intent intent = new Intent();
                String packageName = activity.getPackageName();
                if (DevicesUtil.isMiui()) {
                    intent.setAction("miui.intent.action.APP_PERM_EDITOR");
                    intent.putExtra("extra_pkgname", packageName);
                    intent.putExtra("extra_package_uid", Process.myUid());
                    z = true;
                } else {
                    C1800980wrF.LIZ(intent, packageName);
                    z = false;
                }
                if (!C1800980wrF.LIZIZ(intent, activity)) {
                    if (z) {
                        C1800980wrF.LIZ(intent, packageName);
                        if (!C1800980wrF.LIZIZ(intent, activity)) {
                            intent.setAction("android.intent.action.MAIN");
                            intent.setClassName("com.android.settings", "com.android.settings.ManageApplications");
                            C1800980wrF.LIZIZ(intent, activity);
                        }
                    } else {
                        intent.setAction("android.intent.action.MAIN");
                        intent.setClassName("com.android.settings", "com.android.settings.ManageApplications");
                        C1800980wrF.LIZIZ(intent, activity);
                    }
                }
            }
        } else {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("package:");
                sb.append(((Activity) aLambdaS5S2210000_35.l2).getPackageName());
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
                C0LIT.LIZIZ(intent2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS5S2210000_35.l2, intent2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.bulletjsb.OpenPlatformGetLocationMethod$getLocationReal$1$onPermissionDenied$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        OpenPlatformGetLocationMethod.LJ((OpenPlatformGetLocationMethod) aLambdaS5S2210000_35.l3, "mp_location_confirm_click", aLambdaS5S2210000_35.s0, aLambdaS5S2210000_35.s1, false, 0L, 0, 0, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_position", "to_use")), aLambdaS5S2210000_35.z4, 248);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2210000_35(OpenPlatformGetLocationMethod openPlatformGetLocationMethod, OpenPlatformGetLocationMethod openPlatformGetLocationMethod2, String str, String str2, boolean z, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l3 = openPlatformGetLocationMethod;
        this.s0 = openPlatformGetLocationMethod2;
        this.s1 = str;
        this.z4 = str2;
        this.l2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2210000_35(Activity activity, OpenPlatformGetLocationMethod openPlatformGetLocationMethod, String str, String str2, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l2 = activity;
        this.l3 = openPlatformGetLocationMethod;
        this.s0 = str;
        this.s1 = str2;
        this.z4 = z;
    }
}
