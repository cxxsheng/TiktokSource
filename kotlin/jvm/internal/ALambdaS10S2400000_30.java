package kotlin.jvm.internal;

import X.C1295704vQ;
import X.C1429510nC6;
import X.C1430760nE7;
import X.C1621630sBy;
import X.C288910BDy;
import X.C615460NyH;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.ILiveCoreService;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS10S2400000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S2400000_30 aLambdaS10S2400000_30, Object obj) throws JSONException, Resources.NotFoundException {
        JSONObject jSONObject = (JSONObject) obj;
        HybridLogger.INSTANCE.i("BDXBridge", "fetch success", null, null);
        FetchV3Method fetchV3Method = (FetchV3Method) aLambdaS10S2400000_30.l5;
        Intrinsics.checkNotNull(jSONObject);
        fetchV3Method.handleStatusCodeInterception(jSONObject, ((CallContext) aLambdaS10S2400000_30.l2).getContext(), (JSONObject) ((Ref.ObjectRef) aLambdaS10S2400000_30.l4).element);
        FetchTimingSession fetchTimingSession = ((FetchV3Method) aLambdaS10S2400000_30.l5).timingSession;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordJsbEndTiming(jSONObject);
        }
        C615460NyH.LIZIZ((JSONObject) aLambdaS10S2400000_30.l3, jSONObject);
        ((FetchV3Method) aLambdaS10S2400000_30.l5).finishWithResult(jSONObject);
        int code = ActivityMonitor.ActivityStatusCode.SUCCESS.getCode();
        String str = aLambdaS10S2400000_30.s1;
        String str2 = aLambdaS10S2400000_30.s0;
        JSONObject jSONObject2 = (JSONObject) ((Ref.ObjectRef) aLambdaS10S2400000_30.l4).element;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result =  ");
        sb.append(jSONObject);
        C288910BDy.LIZIZ(code, str, str2, "success", StringBuilderCache.release(sb), jSONObject2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S2400000_30 aLambdaS10S2400000_30, Object obj) throws JSONException, Resources.NotFoundException {
        String string;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Object objCreateFailure;
        String str;
        String asString;
        JsonObject asJsonObject2;
        JsonElement jsonElement2;
        JsonObject asJsonObject3;
        JsonElement jsonElement3;
        JsonObject jsonObject = (JsonObject) obj;
        C1429510nC6 c1429510nC6 = (C1429510nC6) aLambdaS10S2400000_30.l5;
        Intrinsics.checkNotNull(jsonObject);
        Context context = ((CallContext) aLambdaS10S2400000_30.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        JsonObject jsonObject2 = (JsonObject) ((Ref.ObjectRef) aLambdaS10S2400000_30.l4).element;
        c1429510nC6.getClass();
        JsonElement jsonElement4 = jsonObject.get("raw");
        if (jsonElement4 != null && (asJsonObject = jsonElement4.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("status_code")) != null) {
            int asInt = jsonElement.getAsInt();
            IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveCoreService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            ILiveCoreService iLiveCoreService = (ILiveCoreService) iServiceLJIIJ;
            if (!iLiveCoreService.liveRechargeIntercept(null, asInt, new C1430760nE7<>(), "", null)) {
                RequestError requestError = new RequestError();
                iLiveCoreService.minorInterceptOld(null, asInt, "live_detail", requestError, null);
                String str2 = requestError.alert;
                if (str2 != null && str2.length() != 0) {
                    String str3 = null;
                    if (!false) {
                        try {
                            JsonElement jsonElement5 = jsonObject2.get("request_source");
                            if (jsonElement5 != null) {
                                objCreateFailure = jsonElement5.getAsString();
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.fet5", "hcusale", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        if (TextUtils.equals("coin_pay", (String) objCreateFailure)) {
                            try {
                                JsonElement jsonElement6 = jsonObject.get("raw");
                                if (jsonElement6 != null && (asJsonObject2 = jsonElement6.getAsJsonObject()) != null && (jsonElement2 = asJsonObject2.get("data")) != null && (asJsonObject3 = jsonElement2.getAsJsonObject()) != null && (jsonElement3 = asJsonObject3.get("prompts")) != null) {
                                    asString = jsonElement3.getAsString();
                                } else {
                                    asString = null;
                                }
                                Result.m1866constructorimpl(asString);
                                str = asString;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.j.new.fet5", "hcusale", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                                str = objCreateFailure2;
                            }
                            if (!Result.m1872isFailureimpl(str)) {
                                str3 = str;
                            }
                            str3 = str3;
                        }
                        Activity activityLIZ = C1295704vQ.LIZ(context);
                        if (activityLIZ != null) {
                            if (str3 == null) {
                                str3 = requestError.alert;
                            }
                            ExceptionUtils.displayAlert(activityLIZ, str3, C1621630sBy.LJJIII(R.string.__res_0x7f119459));
                        }
                    }
                }
            }
        }
        FetchTimingSession fetchTimingSession = ((C1429510nC6) aLambdaS10S2400000_30.l5).c;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordJsbEndTiming(jsonObject);
        }
        C615460NyH.LIZ((JsonObject) aLambdaS10S2400000_30.l3, jsonObject);
        C1429510nC6 c1429510nC62 = (C1429510nC6) aLambdaS10S2400000_30.l5;
        if (c1429510nC62.b) {
            string = UtilsKt.LIZJ(jsonObject);
        } else {
            string = jsonObject.toString();
            Intrinsics.checkNotNull(string);
        }
        c1429510nC62.finishWithResult(string);
        int code = ActivityMonitor.ActivityStatusCode.SUCCESS.getCode();
        String str4 = aLambdaS10S2400000_30.s1;
        String str5 = aLambdaS10S2400000_30.s0;
        C288910BDy.LIZ(code, (JsonObject) ((Ref.ObjectRef) aLambdaS10S2400000_30.l4).element, str4, str5, "success", "result =  " + jsonObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S2400000_30(FetchV3Method fetchV3Method, FetchV3Method fetchV3Method2, CallContext callContext, Ref.ObjectRef<JSONObject> objectRef, JSONObject jSONObject, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l5 = fetchV3Method;
        this.l2 = fetchV3Method2;
        this.l4 = callContext;
        this.l3 = objectRef;
        this.s1 = jSONObject;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S2400000_30(C1429510nC6 c1429510nC6, C1429510nC6 c1429510nC62, CallContext callContext, Ref.ObjectRef<JsonObject> objectRef, JsonObject jsonObject, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l5 = c1429510nC6;
        this.l2 = c1429510nC62;
        this.l4 = callContext;
        this.l3 = objectRef;
        this.s1 = jsonObject;
        this.s0 = str;
    }
}
