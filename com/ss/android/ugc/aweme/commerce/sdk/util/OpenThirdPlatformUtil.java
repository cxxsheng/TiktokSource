package com.ss.android.ugc.aweme.commerce.sdk.util;

import X.C1030140cnx;
import X.C1042500d7t;
import X.C1042560d7z;
import X.C1042630d86;
import X.C1333960khz;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS106S1200000_24;
import kotlin.jvm.internal.ALambdaS342S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class OpenThirdPlatformUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, C1042500d7t thirdParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(thirdParam, "thirdParam");
        C1042630d86 c1042630d86 = C1042630d86.LIZ;
        long j = thirdParam.LIZ;
        ALambdaS342S0300000_24 aLambdaS342S0300000_24 = new ALambdaS342S0300000_24(activity, (Activity) thirdParam, (C1042500d7t) null, (Function1<? super Boolean, Unit>) 4);
        c1042630d86.getClass();
        C1042630d86.LIZ(activity, j, aLambdaS342S0300000_24);
    }

    public static void LIZIZ(final Activity activity, C1042500d7t c1042500d7t) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = c1042500d7t.LIZJ;
        String str6 = c1042500d7t.LIZLLL;
        final String str7 = c1042500d7t.LJ;
        if (C1030140cnx.LIZLLL(c1042500d7t.LIZ) && !TextUtils.isEmpty(str5)) {
            if (ToolUtils.isInstalledApp(activity, "com.taobao.taobao")) {
                String str8 = c1042500d7t.LIZIZ;
                C1042560d7z c1042560d7z = c1042500d7t.LJFF;
                String str9 = null;
                if (c1042560d7z != null) {
                    str9 = c1042560d7z.LIZ;
                    str2 = c1042560d7z.LIZIZ;
                    str3 = c1042560d7z.LIZJ;
                    str4 = c1042560d7z.LIZLLL;
                } else {
                    str2 = null;
                    str3 = null;
                    str4 = null;
                }
                C1333960khz.LJFF(activity, str5, str8, str9, str2, str3, str4, null);
                return;
            }
            C1333960khz.LJI(str5, activity, activity.getResources().getString(R.string.__res_0x7f118287), false, false);
            return;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        if (!TextUtils.isEmpty(str6) && service.openMiniApp(activity, str6, new ExtraParams.Builder().build())) {
            return;
        }
        long j = c1042500d7t.LIZ;
        ALambdaS106S1200000_24 aLambdaS106S1200000_24 = new ALambdaS106S1200000_24(str5, activity, c1042500d7t, 2);
        if (TextUtils.isEmpty(str7)) {
            aLambdaS106S1200000_24.invoke(Boolean.FALSE);
            return;
        }
        BaseDetailPromotion.SourceType sourceType = BaseDetailPromotion.SourceType.JINGDONG;
        if (j != sourceType.getType() && j != BaseDetailPromotion.SourceType.KAOLA.getType()) {
            aLambdaS106S1200000_24.invoke(Boolean.FALSE);
            return;
        }
        if (!TextUtils.isEmpty(str7) && activity != null) {
            if (j == sourceType.getType()) {
                str = "com.jingdong.app.mall";
            } else if (j == BaseDetailPromotion.SourceType.KAOLA.getType()) {
                str = "com.kaola";
            } else {
                str = "";
            }
            Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.router.CommerceRouter$openApp$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    boolean z;
                    Activity activity2 = activity;
                    String str10 = str7;
                    try {
                        Intent intent = new Intent();
                        intent.setData(Uri.parse(str10));
                        z = true;
                        intent.putExtra("start_only_for_android", true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ro.com380", "isjutappsu", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            };
            if (ToolUtils.isInstalledApp(activity, str)) {
                aLambdaS106S1200000_24.invoke(Boolean.valueOf(((Boolean) function0.invoke()).booleanValue()));
                return;
            } else {
                aLambdaS106S1200000_24.invoke(Boolean.FALSE);
                return;
            }
        }
        aLambdaS106S1200000_24.invoke(Boolean.FALSE);
    }
}
