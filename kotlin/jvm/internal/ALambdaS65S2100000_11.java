package kotlin.jvm.internal;

import X.C0IZ9;
import X.C473260IaP;
import X.C482310Ip0;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusAbTestServiceImpl;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.LogOperator;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.settings.SettingsModel;
import com.bytedance.bdp.appbase.settings.dao.BdpSettingsDaoHelper;
import com.bytedance.bdp.appbase.settings.update.BdpAppSettingsUpdater;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.report.analysis.RuntimeContextLogServiceImpl;
import com.tt.miniapp.view.webcore.NestWebView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS65S2100000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        InnerEventHelper.mpEasterEggUseInfo((BdpAppContext) aLambdaS65S2100000_11.l2, aLambdaS65S2100000_11.s0, aLambdaS65S2100000_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        ((UnisusAbTestServiceImpl) aLambdaS65S2100000_11.l2).getMainProvider().updateVidInfo(aLambdaS65S2100000_11.s0, aLambdaS65S2100000_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        ((JsRuntimeService) ((BdpAppContext) aLambdaS65S2100000_11.l2).getService(JsRuntimeService.class)).sendMsgToJsCore(aLambdaS65S2100000_11.s0, aLambdaS65S2100000_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS65S2100000_11 aLambdaS65S2100000_11) throws JSONException {
        NestWebView nestWebView = (NestWebView) aLambdaS65S2100000_11.l2;
        String it = aLambdaS65S2100000_11.s0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        nestWebView.handleScriptMetrics(it, aLambdaS65S2100000_11.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        Throwable th = (Throwable) aLambdaS65S2100000_11.l2;
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("libname", aLambdaS65S2100000_11.s0);
        sandboxJsonObject.put("state", aLambdaS65S2100000_11.s1);
        BdpExceptionMonitor.reportCustomException(null, "douyinSoLoadException", th, sandboxJsonObject.toJson(), null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        SettingsModel settingsModel = SettingsModel.Companion.toSettingsModel(BdpSettingsDaoHelper.INSTANCE.readSettingTmpFileString(((BdpAppSettingsUpdater) aLambdaS65S2100000_11.l2).LIZJ));
        String str = ((BdpAppSettingsUpdater) aLambdaS65S2100000_11.l2).LJ;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifySettingsChange ");
        sb.append(aLambdaS65S2100000_11.s1);
        sb.append(" settingTime: ");
        Long lValueOf = null;
        if (settingsModel != null) {
            lValueOf = Long.valueOf(settingsModel.getSettingsTime());
        }
        sb.append(lValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i(str, objArr);
        if (settingsModel == null || settingsModel.getSettings() == null) {
            settingsModel = ((BdpAppSettingsUpdater) aLambdaS65S2100000_11.l2).LIZJ.loadSettingsModel();
        }
        settingsModel.setReqFrom(aLambdaS65S2100000_11.s0);
        ((BdpAppSettingsUpdater) aLambdaS65S2100000_11.l2).LIZLLL.LIZ(settingsModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle(aLambdaS65S2100000_11.s1);
        builder.setContent(aLambdaS65S2100000_11.s0);
        builder.showCancel(false);
        builder.setConfirmText("确定");
        builder.setConfirmColor(null);
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Activity currentActivity = ((UnityJsEngine) aLambdaS65S2100000_11.l2).appContext.getCurrentActivity();
        if (currentActivity != null) {
            bdpHostBaseUIService.showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: com.bytedance.minigame.common.engine.UnityJsEngine$showErrorMessage$1$1$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S2100000_11 aLambdaS65S2100000_11) {
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS65S2100000_11.l2;
        String str = aLambdaS65S2100000_11.s0;
        String str2 = aLambdaS65S2100000_11.s1;
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_easter_egg_use_info", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("mp_id", bdpAppContext.getAppInfo().getAppId());
        c473260IaPLIZ.LIZ.kv("easter_scene", str);
        c473260IaPLIZ.LIZ.kv("type", str2);
        c473260IaPLIZ.LIZ.kv("schema_type", bdpAppContext.getAppInfo().getSchemeInfo().getVersionType().name());
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS65S2100000_11 aLambdaS65S2100000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = "";
        jSONObject.put("phase", "");
        JSONObject jSONObject2 = new JSONObject();
        String str2 = aLambdaS65S2100000_11.s0;
        String str3 = aLambdaS65S2100000_11.s1;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject2.put("type", str2);
        if (str3 != null) {
            str = str3;
        }
        jSONObject2.put("message", str);
        jSONObject.put("data", jSONObject2);
        ArrayList arrayList = new ArrayList();
        RuntimeContextLogServiceImpl runtimeContextLogServiceImpl = (RuntimeContextLogServiceImpl) aLambdaS65S2100000_11.l2;
        arrayList.add(TuplesKt.to("type", MiPushMessage.KEY_EXTRA));
        arrayList.add(TuplesKt.to("name", "jsError"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native-");
        sb.append(runtimeContextLogServiceImpl.extraId.getAndIncrement());
        arrayList.add(TuplesKt.to("logId", StringBuilderCache.release(sb)));
        arrayList.add(TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
        LogOperator operator = ((RuntimeContextLogServiceImpl) aLambdaS65S2100000_11.l2).getOperator();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "value.toString()");
        operator.saveCollectLogs(arrayList, "error", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(BdpAppSettingsUpdater bdpAppSettingsUpdater, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpAppSettingsUpdater;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(NestWebView nestWebView, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = nestWebView;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(UnisusAbTestServiceImpl unisusAbTestServiceImpl, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = unisusAbTestServiceImpl;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(RuntimeContextLogServiceImpl runtimeContextLogServiceImpl, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = runtimeContextLogServiceImpl;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(BdpAppContext bdpAppContext, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpAppContext;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(Throwable th, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = th;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S2100000_11(String str, String str2, UnityJsEngine unityJsEngine, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = unityJsEngine;
    }
}
