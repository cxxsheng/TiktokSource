package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C1143070fk6;
import X.C1143210fkK;
import X.C1145170fnU;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PopupInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String key;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        String path = request.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (StringsKt__StringsJVMKt.startsWith$default(path, "/luckycat/", false, 2, null)) {
            String path2 = request.getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(path2, "/luckycat/aweme/v1/popup/activity_popup", false, 2, null)) {
                try {
                    TypedInput body = ssResponseProceed.raw().getBody();
                    Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                    byte[] bytes = ((TypedByteArray) body).getBytes();
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    JSONObject jSONObjectOptJSONObject2 = new JSONObject(new String(bytes, Charsets.UTF_8)).optJSONObject("data");
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("popup_v2")) != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                        C1143210fkK c1143210fkK = new C1143210fkK("", 0, null, null, null, null, null, null, null, null, null, null, true, false, null, false, false, null, 0L, 0L, (PopupStruct) C1145170fnU.LIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, PopupStruct.class), null, 0.0d);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("phase", "get_popup_data");
                        PopupStruct popupStructLJIIIZ = c1143210fkK.LJIIIZ();
                        if (popupStructLJIIIZ == null || (key = popupStructLJIIIZ.getKey()) == null) {
                            key = "no_key";
                        }
                        eventMapBuilderNewBuilder.appendParam("key", key);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_popup_show_phase", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupInterceptor", "com.ss.android.ugc.aweme.goldbooster.popup.activity.PopupInterceptor", "intercept", "(Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;)Lcom/bytedance/retrofit2/SsResponse;", "0");
                        if (!(!PopViewManager.LJFF().isEmpty()) && (AppMonitor.INSTANCE.getCurrentActivity() instanceof LifecycleOwner)) {
                            C1143070fk6.LIZIZ = c1143210fkK;
                            ExtKt.LJ(AFLambdaS321S0000000_23.get$arr$(573));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.act.pop19", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
