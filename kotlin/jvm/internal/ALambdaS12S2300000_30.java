package kotlin.jvm.internal;

import X.C1429510nC6;
import X.C288910BDy;
import X.InterfaceC1482300oZF;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.browser.jsbridge.newmethods.RawNotJsonException;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS12S2300000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S2300000_30 aLambdaS12S2300000_30, Object obj) throws JSONException {
        int i;
        InterfaceC1482300oZF interfaceC1482300oZFWebViewMonitorHelper;
        NetworkErrorException networkErrorException;
        Throwable th = (Throwable) obj;
        ((C1429510nC6) aLambdaS12S2300000_30.l4).finishWithFailure(th);
        int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
        String str = aLambdaS12S2300000_30.s1;
        String str2 = aLambdaS12S2300000_30.s0;
        JsonObject jsonObject = (JsonObject) ((Ref.ObjectRef) aLambdaS12S2300000_30.l3).element;
        String message = null;
        if (th != null) {
            message = th.getMessage();
        }
        C288910BDy.LIZ(code, jsonObject, str, str2, message, "");
        C1429510nC6 c1429510nC6 = (C1429510nC6) aLambdaS12S2300000_30.l4;
        View hybridView = ((CallContext) aLambdaS12S2300000_30.l2).getHybridView();
        String str3 = aLambdaS12S2300000_30.s1;
        String str4 = aLambdaS12S2300000_30.s0;
        Intrinsics.checkNotNull(th);
        c1429510nC6.getClass();
        if ((th instanceof NetworkErrorException) && (networkErrorException = (NetworkErrorException) th) != null) {
            i = networkErrorException.statusCode;
        } else {
            i = -1;
        }
        if (hybridView != null) {
            if (hybridView instanceof WebView) {
                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
                if (iBaseBrowserService != null && (interfaceC1482300oZFWebViewMonitorHelper = iBaseBrowserService.webViewMonitorHelper()) != null) {
                    interfaceC1482300oZFWebViewMonitorHelper.LIZ((WebView) hybridView, str3, str4, i, th.getMessage());
                }
            } else {
                IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
                if (iBrowserService != null) {
                    iBrowserService.reportLynxFetchJsbError(hybridView, str3, str4, i, th.getMessage());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S2300000_30 aLambdaS12S2300000_30, Object obj) throws JSONException {
        int i;
        NetworkErrorException networkErrorException;
        Throwable th = (Throwable) obj;
        HybridLogger.INSTANCE.i("BDXBridge", "fetch failed", null, null);
        String message = null;
        if (new SSettingKey<Boolean>() { // from class: X.0OpE
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            FetchV3Method fetchV3Method = (FetchV3Method) aLambdaS12S2300000_30.l4;
            jSONObject.putOpt("code", 0);
            jSONObject.putOpt("request_error_code", fetchV3Method.tryGetErrorCodeFromMessage(th.getMessage()));
            if ((th instanceof NetworkErrorException) && (networkErrorException = (NetworkErrorException) th) != null) {
                i = networkErrorException.statusCode;
            } else {
                i = -1;
            }
            jSONObject.putOpt("status_code", Integer.valueOf(i));
            if (th instanceof RawNotJsonException) {
                RawNotJsonException rawNotJsonException = (RawNotJsonException) th;
                jSONObject.putOpt("raw", rawNotJsonException.getRaw());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("x-tt-logid", rawNotJsonException.getXTTLogId());
                jSONObject.putOpt("header", jSONObject2);
            }
            ((FetchV3Method) aLambdaS12S2300000_30.l4).finishWithRawResult(jSONObject);
        } else {
            ((FetchV3Method) aLambdaS12S2300000_30.l4).finishWithFailure();
        }
        int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
        String str = aLambdaS12S2300000_30.s1;
        String str2 = aLambdaS12S2300000_30.s0;
        JSONObject jSONObject3 = (JSONObject) ((Ref.ObjectRef) aLambdaS12S2300000_30.l3).element;
        if (th != null) {
            message = th.getMessage();
        }
        C288910BDy.LIZIZ(code, str, str2, message, "", jSONObject3);
        FetchV3Method fetchV3Method2 = (FetchV3Method) aLambdaS12S2300000_30.l4;
        View hybridView = ((CallContext) aLambdaS12S2300000_30.l2).getHybridView();
        String str3 = aLambdaS12S2300000_30.s1;
        Intrinsics.checkNotNull(str3);
        String str4 = aLambdaS12S2300000_30.s0;
        Intrinsics.checkNotNull(th);
        fetchV3Method2.reportJsbError(hybridView, str3, str4, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S2300000_30(C1429510nC6 c1429510nC6, C1429510nC6 c1429510nC62, String str, String str2, Ref.ObjectRef<JsonObject> objectRef, CallContext callContext) {
        super(1);
        this.$t = callContext;
        this.l4 = c1429510nC6;
        this.s1 = c1429510nC62;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S2300000_30(FetchV3Method fetchV3Method, FetchV3Method fetchV3Method2, String str, String str2, Ref.ObjectRef<JSONObject> objectRef, CallContext callContext) {
        super(1);
        this.$t = callContext;
        this.l4 = fetchV3Method;
        this.s1 = fetchV3Method2;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = objectRef;
    }
}
