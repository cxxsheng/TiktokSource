package kotlin.jvm.internal;

import X.AnonymousClass1199;
import X.C1526940pjF;
import X.C1546710qF8;
import X.C1546850qFM;
import X.C543870LEo;
import X.C819660Vyr;
import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.monitor.standard.ContainerStandardMonitor;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS10S3200000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S3200000_31 aLambdaS10S3200000_31) {
        UGLogger uGLogger = UGLogger.INSTANCE;
        String str = aLambdaS10S3200000_31.s2;
        String str2 = aLambdaS10S3200000_31.s0;
        uGLogger.getClass();
        UGLogger.LIZ.d(UGLogger.LIZJ(str, str2), UGLogger.LIZIZ(aLambdaS10S3200000_31.s1, (Map) aLambdaS10S3200000_31.l4, (UGLogger.Context) aLambdaS10S3200000_31.l3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S3200000_31 aLambdaS10S3200000_31) {
        UGLogger uGLogger = UGLogger.INSTANCE;
        String str = aLambdaS10S3200000_31.s2;
        String str2 = aLambdaS10S3200000_31.s0;
        uGLogger.getClass();
        UGLogger.LIZ.e(UGLogger.LIZJ(str, str2), UGLogger.LIZIZ(aLambdaS10S3200000_31.s1, (Map) aLambdaS10S3200000_31.l4, (UGLogger.Context) aLambdaS10S3200000_31.l3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S3200000_31 aLambdaS10S3200000_31) {
        UGLogger uGLogger = UGLogger.INSTANCE;
        String str = aLambdaS10S3200000_31.s2;
        String str2 = aLambdaS10S3200000_31.s0;
        uGLogger.getClass();
        UGLogger.LIZ.i(UGLogger.LIZJ(str, str2), UGLogger.LIZIZ(aLambdaS10S3200000_31.s1, (Map) aLambdaS10S3200000_31.l4, (UGLogger.Context) aLambdaS10S3200000_31.l3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S3200000_31 aLambdaS10S3200000_31) throws JSONException {
        ContainerStandardMonitor containerStandardMonitor = ContainerStandardMonitor.INSTANCE;
        String str = aLambdaS10S3200000_31.s0;
        LynxView lynxView = (LynxView) aLambdaS10S3200000_31.l4;
        String str2 = aLambdaS10S3200000_31.s2;
        String str3 = aLambdaS10S3200000_31.s1;
        IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(str, IMonitorReportService.class);
        if (iMonitorReportServiceLIZ == null) {
            MonitorReportService.Companion.getClass();
            iMonitorReportServiceLIZ = C1526940pjF.LIZ();
        }
        MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
        String bizTag = monitorConfig.getBizTag();
        String str4 = "";
        if (bizTag == null) {
            bizTag = "";
        }
        String virtualAID = monitorConfig.getVirtualAID();
        if (virtualAID != null) {
            str4 = virtualAID;
        }
        containerStandardMonitor.reportError(lynxView, str2, -1, str3, bizTag, str4);
        LinkedHashMap linkedHashMap = (LinkedHashMap) MonitorManager.LJIIJ;
        C1546850qFM c1546850qFM = (C1546850qFM) linkedHashMap.get(aLambdaS10S3200000_31.s2);
        if (c1546850qFM != null) {
            c1546850qFM.LIZJ = "fail";
        }
        C1546850qFM c1546850qFM2 = (C1546850qFM) linkedHashMap.get(aLambdaS10S3200000_31.s2);
        if (c1546850qFM2 != null) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            AbsBulletMonitorCallback.ErrStage errStage = (AbsBulletMonitorCallback.ErrStage) aLambdaS10S3200000_31.l3;
            monitorManager.getClass();
            String strLIZJ = MonitorManager.LIZJ(errStage);
            Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
            c1546850qFM2.LJ = strLIZJ;
        }
        Regex regex = C1546710qF8.LIZ;
        MonitorManager monitorManager2 = MonitorManager.LIZ;
        String str5 = aLambdaS10S3200000_31.s2;
        monitorManager2.getClass();
        C1546710qF8.LIZJ(MonitorManager.LJFF(str5), MonitorManager.LJJJLZIJ(aLambdaS10S3200000_31.s2), (AbsBulletMonitorCallback.ErrStage) aLambdaS10S3200000_31.l3, aLambdaS10S3200000_31.s1);
        MonitorManager.LJJJJZI(monitorManager2, aLambdaS10S3200000_31.s2, aLambdaS10S3200000_31.s1, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S3200000_31 aLambdaS10S3200000_31) throws JSONException {
        ContainerStandardMonitor containerStandardMonitor = ContainerStandardMonitor.INSTANCE;
        String str = aLambdaS10S3200000_31.s0;
        View view = (View) aLambdaS10S3200000_31.l4;
        String str2 = aLambdaS10S3200000_31.s2;
        String str3 = aLambdaS10S3200000_31.s1;
        IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(str, IMonitorReportService.class);
        if (iMonitorReportServiceLIZ == null) {
            MonitorReportService.Companion.getClass();
            iMonitorReportServiceLIZ = C1526940pjF.LIZ();
        }
        MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
        String bizTag = monitorConfig.getBizTag();
        String str4 = "";
        if (bizTag == null) {
            bizTag = "";
        }
        String virtualAID = monitorConfig.getVirtualAID();
        if (virtualAID != null) {
            str4 = virtualAID;
        }
        containerStandardMonitor.reportError(view, str2, -1, str3, bizTag, str4);
        LinkedHashMap linkedHashMap = (LinkedHashMap) MonitorManager.LJIIJ;
        C1546850qFM c1546850qFM = (C1546850qFM) linkedHashMap.get(aLambdaS10S3200000_31.s2);
        if (c1546850qFM != null) {
            c1546850qFM.LIZJ = "fail";
        }
        C1546850qFM c1546850qFM2 = (C1546850qFM) linkedHashMap.get(aLambdaS10S3200000_31.s2);
        if (c1546850qFM2 != null) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            AbsBulletMonitorCallback.ErrStage errStage = (AbsBulletMonitorCallback.ErrStage) aLambdaS10S3200000_31.l3;
            monitorManager.getClass();
            String strLIZJ = MonitorManager.LIZJ(errStage);
            Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
            c1546850qFM2.LJ = strLIZJ;
        }
        Regex regex = C1546710qF8.LIZ;
        MonitorManager monitorManager2 = MonitorManager.LIZ;
        String str5 = aLambdaS10S3200000_31.s2;
        monitorManager2.getClass();
        C1546710qF8.LIZJ(MonitorManager.LJFF(str5), MonitorManager.LJJJLZIJ(aLambdaS10S3200000_31.s2), (AbsBulletMonitorCallback.ErrStage) aLambdaS10S3200000_31.l3, aLambdaS10S3200000_31.s1);
        MonitorManager.LJJJJZI(monitorManager2, aLambdaS10S3200000_31.s2, aLambdaS10S3200000_31.s1, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS10S3200000_31 aLambdaS10S3200000_31) {
        String secretNumDialogUrl;
        OfflineInfo.Phone phone = ((C819660Vyr) aLambdaS10S3200000_31.l4).LJ;
        if (phone != null && (secretNumDialogUrl = phone.getSecretNumDialogUrl()) != null && secretNumDialogUrl.length() > 0) {
            C819660Vyr c819660Vyr = (C819660Vyr) aLambdaS10S3200000_31.l4;
            String str = aLambdaS10S3200000_31.s0;
            String str2 = aLambdaS10S3200000_31.s1;
            Activity activity = (Activity) aLambdaS10S3200000_31.l3;
            String str3 = aLambdaS10S3200000_31.s2;
            try {
                Uri uri = Uri.parse(secretNumDialogUrl);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                String queryParameter = uri.getQueryParameter("secret_number");
                if (queryParameter == null || queryParameter.length() == 0) {
                    builderBuildUpon.appendQueryParameter("secret_number", c819660Vyr.LIZ);
                }
                String queryParameter2 = uri.getQueryParameter("secret_type");
                if (queryParameter2 == null || queryParameter2.length() == 0) {
                    builderBuildUpon.appendQueryParameter("secret_type", "2");
                }
                if (StringUtilKt.isNotNullOrEmpty(str) && StringUtilKt.isNotNullOrEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cid", str);
                    jSONObject.put("log_extra", str2);
                    jSONObject.put("tag", str3);
                    builderBuildUpon.appendQueryParameter("event_extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                Uri uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0cUm
                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onClose(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        EventCenter.unregisterJsEventSubscriber("life_governance_inlet_call_secret_num", EnterprisePhoneHelper.LIZ);
                    }

                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onLoadSuccess(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        EventCenter.registerJsEventSubscriber("life_governance_inlet_call_secret_num", EnterprisePhoneHelper.LIZ);
                    }
                });
                Result.m1866constructorimpl(Boolean.valueOf(bulletSdk.open(activity, uriBuild, routerOpenConfig, "default_bid")));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.sma15.EnterprisePhoneHelper$makePhoneNumberCall$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            C819660Vyr c819660Vyr2 = (C819660Vyr) aLambdaS10S3200000_31.l4;
            String str4 = aLambdaS10S3200000_31.s0;
            String str5 = aLambdaS10S3200000_31.s1;
            String str6 = aLambdaS10S3200000_31.s2;
            String str7 = SmartPhoneSDKHelper.LIZ;
            SmartPhoneSDKHelper smartPhoneSDKHelper = AnonymousClass1199.LIZ;
            String str8 = c819660Vyr2.LIZ;
            smartPhoneSDKHelper.getClass();
            SmartPhoneSDKHelper.LIZJ(str8, str4, str5, str6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S3200000_31(String str, AbsBulletMonitorCallback.ErrStage errStage, String str2, String str3, View view, int i) {
        super(0);
        this.$t = i;
        this.s2 = str;
        this.l3 = errStage;
        this.s1 = str2;
        this.s0 = str3;
        this.l4 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S3200000_31(String str, AbsBulletMonitorCallback.ErrStage errStage, String str2, String str3, LynxView lynxView, int i) {
        super(0);
        this.$t = i;
        this.s2 = str;
        this.l3 = errStage;
        this.s1 = str2;
        this.s0 = str3;
        this.l4 = lynxView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S3200000_31(C819660Vyr c819660Vyr, String str, String str2, Activity activity, String str3, int i) {
        super(0);
        this.$t = i;
        this.l4 = c819660Vyr;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = activity;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S3200000_31(String str, String str2, String str3, String str4, Map<String, ? extends Object> map, UGLogger.Context context) {
        super(0);
        this.$t = context;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
        this.l4 = str4;
        this.l3 = map;
    }
}
