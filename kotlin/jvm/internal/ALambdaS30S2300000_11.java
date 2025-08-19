package kotlin.jvm.internal;

import X.C477350Ih0;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.se.business.host.HostRelatedServiceImpl;
import com.bytedance.bdp.app.miniapp.se.contextservice.hostrelated.HostRelatedService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS30S2300000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S2300000_11 aLambdaS30S2300000_11, Object obj, Object obj2) {
        Flow joinIfAbsent = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        if (errorCodeEvent != null) {
            return Chain.Companion.simple(errorCodeEvent);
        }
        ((WebJsFileResult) aLambdaS30S2300000_11.l3).setTriggerTimeMillis(System.currentTimeMillis());
        NestWebView nestWebView = (NestWebView) aLambdaS30S2300000_11.l4;
        String str = nestWebView.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" triggerPageFrameReady start load:");
        sb.append(aLambdaS30S2300000_11.s0);
        nestWebView.logInfo(str, StringBuilderCache.release(sb));
        AbsentValue<Boolean> absentValueCheckIndustryReadyResult = ((NestWebView) aLambdaS30S2300000_11.l4).checkIndustryReadyResult((MiniAppFileDao) aLambdaS30S2300000_11.l2);
        AbsentValue<Boolean> webviewReadyResult = ((NestWebView) aLambdaS30S2300000_11.l4).getWebviewReadyResult((MiniAppFileDao) aLambdaS30S2300000_11.l2);
        String strProduceJsVal = ((NestWebView) aLambdaS30S2300000_11.l4).produceJsVal("_PAGE");
        Chain<List<PkgFileData>> chainLoadPageFrame = ((NestWebView) aLambdaS30S2300000_11.l4).loadPageFrame(aLambdaS30S2300000_11.s0, (MiniAppFileDao) aLambdaS30S2300000_11.l2);
        ((WebJsFileResult) aLambdaS30S2300000_11.l3).fileLoadedTimeMillis = System.currentTimeMillis();
        if (absentValueCheckIndustryReadyResult != null) {
            chainLoadPageFrame = chainLoadPageFrame.join(new ALambdaS948S0100000_11(absentValueCheckIndustryReadyResult, (AbsentValue<String>) 657));
        }
        return chainLoadPageFrame.join(new ALambdaS948S0100000_11(webviewReadyResult, (AbsentValue<String>) 658)).map(new ALambdaS180S1200000_11((NestWebView) aLambdaS30S2300000_11.l4, aLambdaS30S2300000_11.s1, (MiniAppFileDao) aLambdaS30S2300000_11.l2, 56)).foldJoin(0, new ALambdaS120S1300000_11((NestWebView) aLambdaS30S2300000_11.l4, strProduceJsVal, (MiniAppFileDao) aLambdaS30S2300000_11.l2, (WebJsFileResult) aLambdaS30S2300000_11.l3, 1)).certain(new ALambdaS632S0200000_11((WebJsFileResult) aLambdaS30S2300000_11.l3, (NestWebView) aLambdaS30S2300000_11.l4, 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S2300000_11 aLambdaS30S2300000_11, Object obj, Object obj2) throws JSONException {
        String strOptString;
        String strOptString2;
        boolean z;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject2;
        Flow map = (Flow) obj;
        NetResult result = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.errInfo.errCode == 0) {
            C477350Ih0 c477350Ih0 = (C477350Ih0) result.data;
            if (c477350Ih0 != null && (jSONObject2 = c477350Ih0.LIZ) != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(aLambdaS30S2300000_11.s1)) != null) {
                strOptString = jSONObjectOptJSONObject2.optString("sec_uid");
            } else {
                strOptString = null;
            }
            C477350Ih0 c477350Ih02 = (C477350Ih0) result.data;
            if (c477350Ih02 != null && (jSONObject = c477350Ih02.LIZ) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(aLambdaS30S2300000_11.s1)) != null) {
                strOptString2 = jSONObjectOptJSONObject.optString("status_code");
            } else {
                strOptString2 = null;
            }
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                ((MiniAppStatusService) ((HostRelatedServiceImpl) aLambdaS30S2300000_11.l4).getAppContext().getService(MiniAppStatusService.class)).setOpenedSchema(true);
                if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openProfile((Activity) aLambdaS30S2300000_11.l2, null, strOptString, aLambdaS30S2300000_11.s0)) {
                    ((ExtendOperateListener) aLambdaS30S2300000_11.l3).onCompleted(ExtendOperateResult.Companion.createOK());
                } else {
                    BdpAppContext appContext = ((HostRelatedServiceImpl) aLambdaS30S2300000_11.l4).getAppContext();
                    JsonBuilder jsonBuilder = new JsonBuilder();
                    jsonBuilder.put("errCode", 2004);
                    JSONObject jSONObjectBuild = jsonBuilder.build();
                    JsonBuilder jsonBuilder2 = new JsonBuilder();
                    jsonBuilder2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "not support openUserProfile");
                    AppBrandMonitor.event(appContext, null, null, "mp_start_error", jSONObjectBuild, null, jsonBuilder2.build());
                    ((ExtendOperateListener) aLambdaS30S2300000_11.l3).onCompleted(ExtendOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                }
            } else {
                ExtendOperateListener extendOperateListener = (ExtendOperateListener) aLambdaS30S2300000_11.l3;
                ExtendOperateResult.Companion companion = ExtendOperateResult.Companion;
                HostRelatedService.OpenUserProfileError openUserProfileError = HostRelatedService.OpenUserProfileError.REQUEST_SEC_UID_ERROR;
                if (strOptString2 == null) {
                    strOptString2 = "";
                }
                extendOperateListener.onCompleted(companion.createCustomizeFail(openUserProfileError, strOptString2));
            }
            BdpLogger.i(((HostRelatedServiceImpl) aLambdaS30S2300000_11.l4).openUserProfileTAG, "secUid is ", strOptString);
        } else {
            BdpAppContext appContext2 = ((HostRelatedServiceImpl) aLambdaS30S2300000_11.l4).getAppContext();
            JsonBuilder jsonBuilder3 = new JsonBuilder();
            jsonBuilder3.put("errCode", 2004);
            JSONObject jSONObjectBuild2 = jsonBuilder3.build();
            JsonBuilder jsonBuilder4 = new JsonBuilder();
            jsonBuilder4.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, result.errInfo.msg);
            AppBrandMonitor.event(appContext2, null, null, "mp_start_error", jSONObjectBuild2, null, jsonBuilder4.build());
            ((ExtendOperateListener) aLambdaS30S2300000_11.l3).onCompleted(ExtendOperateResult.Companion.createCustomizeFail(HostRelatedService.OpenUserProfileError.SERVER_ERROR, String.valueOf(result.errInfo.errCode)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S2300000_11(String str, String str2, HostRelatedServiceImpl hostRelatedServiceImpl, Activity activity, String str3, ExtendOperateListener<HostRelatedService.OpenUserProfileError> extendOperateListener) {
        super(2);
        this.$t = extendOperateListener;
        this.s1 = str;
        this.l4 = str2;
        this.l2 = hostRelatedServiceImpl;
        this.s0 = activity;
        this.l3 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S2300000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, String str, MiniAppFileDao miniAppFileDao, String str2, int i) {
        super(2);
        this.$t = i;
        this.l3 = webJsFileResult;
        this.l4 = nestWebView;
        this.s0 = str;
        this.l2 = miniAppFileDao;
        this.s1 = str2;
    }
}
