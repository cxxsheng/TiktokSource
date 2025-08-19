package com.ss.android.ugc.aweme.campaign_impl;

import O.O;
import X.C1146590fpm;
import X.C1157360g79;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper;
import com.ss.android.ugc.campaign.router.MaydayCampaignUri;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class FlowerRouterOpenHelper implements IFlowerRouterOpenHelper {
    public static volatile FlowerRouterOpenHelper LJIIIZ;
    public boolean LJI;
    public final String LIZ = "FlowerRouterOpenHelper";
    public final String LIZIZ = "flower";
    public final String LIZJ = "luckydog";
    public final String LIZLLL = "union";
    public final String LJ = "cold";
    public final String LJFF = "hot";
    public final String LJII = "lite_coin_business_schema_report";
    public final String LJIIIIZZ = "business_schema";

    public static FlowerRouterOpenHelper LJFF() {
        if (LJIIIZ == null) {
            synchronized (FlowerRouterOpenHelper.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new FlowerRouterOpenHelper();
                }
            }
        }
        return LJIIIZ;
    }

    public static IFlowerRouterOpenHelper LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFlowerRouterOpenHelper.class, false);
        if (serviceFromMap != null) {
            return (IFlowerRouterOpenHelper) serviceFromMap;
        }
        return LJFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper
    public final boolean LIZJ(String str) {
        if (new MaydayCampaignUri(str).LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper
    public final boolean isLuckyDogSchema(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return LJIIIIZZ(schema);
    }

    public final boolean LJII(String str) {
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("enter_from");
            if (queryParameter == null) {
                return false;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "task_page_widget", false, 2, (Object) null)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.flo8", "isGoldWidgetSchema", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isGoldWidgetSchema, errMsg=");
            sb.append(e.getMessage());
            ALog.e(str2, StringBuilderCache.release(sb));
            return false;
        }
    }

    public final boolean LJIIIZ(String str) {
        try {
            if (LJI() && ((Boolean) OpenGoldWidgetLinkOptExp.LIZ.getValue()).booleanValue()) {
                if (LJII(str)) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.flo8", "isoptopgolwid", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.LIZ, O.C("isOptOpenGoldWidget, errMsg = ", e.getMessage()));
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper
    public final boolean LIZIZ(String schema) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1157360g79.LIZ().setAppId(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (LJIIIIZZ(schema)) {
            ALog.i(this.LIZ, "is lucky dog schema, handle in luckydog sdk");
            return true;
        }
        try {
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(Uri.parse(schema).getHost(), this.LIZIZ));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.flo8", "isflo2pro21", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        ALog.i(this.LIZ, "if flower schema: " + zBooleanValue);
        return zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    public final boolean LJIIIIZZ(String str) {
        boolean z;
        try {
            Uri uri = Uri.parse(str);
            List<String> pathSegments = uri.getPathSegments();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            if (Intrinsics.areEqual(uri.getHost(), this.LIZJ) && pathSegments.size() >= 1 && Intrinsics.areEqual(pathSegments.get(0), this.LIZLLL)) {
                ALog.d(this.LIZ, "is douyin union task, handle self");
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                return false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.flo8", "isdou2unisc", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.LIZ, "Exception when parse schema : " + str);
        }
        ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        return iLuckyBaseServiceLIZ.isLuckySchema(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper
    public final boolean LIZ(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            iLuckyDogServiceProviderLJIILJJIL.LJII(new ALambdaS107S1200000_25(schema, this, context, 1));
        }
        if (!AppMonitor.INSTANCE.isAppHot() && AppContextManager.INSTANCE.isHotsoon()) {
            ALog.i(this.LIZ, "openFlowerPageAsync. huoshan 拉起首页 isColdBoot. open mainActivity");
            Intent intent = new Intent();
            Intrinsics.checkNotNull(context);
            intent.setClassName(context, "com.ss.android.ugc.aweme.splash.SplashActivity");
            intent.setFlags(335544320);
            intent.putExtra("key_is_start_main_activity", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper
    public final boolean LIZLLL(Context context, String str) {
        String string;
        MaydayCampaignUri maydayCampaignUri;
        if (context != null && str != null) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                maydayCampaignUri = new MaydayCampaignUri(uri);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.flo8", "con1tflo2sc", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (maydayCampaignUri.LJ()) {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                builderBuildUpon.authority("flower");
                MaydayCampaignUri.Companion.EngineType engineType = maydayCampaignUri.LIZIZ;
                MaydayCampaignUri.Companion.EngineType engineType2 = MaydayCampaignUri.Companion.EngineType.LYNX;
                if (engineType == engineType2 && maydayCampaignUri.LIZIZ()) {
                    builderBuildUpon.path("lynxview");
                } else if (maydayCampaignUri.LIZIZ == engineType2 && maydayCampaignUri.LIZJ()) {
                    builderBuildUpon.path("lynxview_popup");
                } else if (maydayCampaignUri.LIZLLL() && maydayCampaignUri.LIZIZ()) {
                    builderBuildUpon.path("webview");
                } else if (maydayCampaignUri.LIZLLL() && maydayCampaignUri.LIZJ()) {
                    builderBuildUpon.path("webview_popup");
                }
                string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str2 = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("convert success, flower schema is ");
                sb.append(string);
                ALog.d(str2, StringBuilderCache.release(sb));
            } else {
                string = str;
            }
            if (!Intrinsics.areEqual(string, str)) {
                LIZ(context, string);
                String str3 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mayday container offline, open schema ");
                sb2.append(true);
                sb2.append(" with flower :");
                sb2.append(str);
                ALog.d(str3, StringBuilderCache.release(sb2));
                C1146590fpm.LIZ(str, string, true);
                return true;
            }
            String str4 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("schema convert error, open with mayday ");
            sb3.append(str);
            ALog.d(str4, StringBuilderCache.release(sb3));
            C1146590fpm.LIZ(str, "", false);
            return false;
        }
        ALog.d(this.LIZ, "context or url is null");
        if (str == null) {
            str = "";
        }
        C1146590fpm.LIZ(str, "", false);
        return false;
    }
}
