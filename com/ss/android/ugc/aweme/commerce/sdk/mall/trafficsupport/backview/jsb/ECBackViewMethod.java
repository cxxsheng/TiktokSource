package com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.jsb;

import X.C01PE;
import X.C0NH2;
import X.C0NH3;
import X.C1027390cjW;
import X.C589700Mxp;
import X.C806820Ve9;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.api.CommonGetSchemaResponse;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.api.MallBackViewSchemaApi;
import com.ss.android.ugc.aweme.experiment.HomepageMallRouteAnimExperiment;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.ALambdaS133S1000000_40;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECBackViewMethod extends BaseStatefulMethod<Map<String, Object>, Object> {
    public static final Lazy<Integer> a = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(391));

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Map] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Map<String, Object> map, CallContext context) throws JSONException {
        Map linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Observable<CommonGetSchemaResponse> schema;
        Observable observableIo2main;
        Map<String, Object> params = map;
        String strAsMutableMap = "c.s.a.u.aw.com2.sd.ma.tra1.bac1.js.ecb3";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIIIZ = C589700Mxp.LJIIIZ(Scene.SCENE_SERVICE, params);
        try {
            Object value = MapsKt__MapsKt.getValue(params, "params");
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            linkedHashMap = TypeIntrinsics.asMutableMap(value);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.bac1.js.ecb3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap = new LinkedHashMap();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        String strLJIIIZ2 = C589700Mxp.LJIIIZ("schema", linkedHashMap);
        if (C1027390cjW.LIZ(strLJIIIZ2)) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ2, (CharSequence) "tabid", false, 2, (Object) null) && a.getValue().intValue() == 1) {
                Uri uri = Uri.parse(strLJIIIZ2);
                final String queryParameter = uri.getQueryParameter("tabid");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                String queryParameter2 = uri.getQueryParameter("jumpUrl");
                if (queryParameter2 != null) {
                    str = queryParameter2;
                }
                if (!C1027390cjW.LIZ(str)) {
                    IMExtKt.LJIJJLI(new ALambdaS133S1000000_40(queryParameter, 2), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                            Exception e2 = exc;
                            Intrinsics.checkNotNullParameter(e2, "e");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context.getContext(), str);
                    smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.jsb.ECBackViewMethod$openSchema$1
                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onSuccess() {
                            if (C1027390cjW.LIZ(queryParameter)) {
                                IMExtKt.LJIJJLI(new ALambdaS102S1000000_1(queryParameter, 7), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                                        Exception e2 = exc;
                                        Intrinsics.checkNotNullParameter(e2, "e");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                            ALog.i("ECBackViewMethod", "open schema success with route tabId");
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onIntercept(String str2) {
                            ALog.i("ECBackViewMethod", "open schema success onIntercept");
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onMatched(String str2) {
                            ALog.i("ECBackViewMethod", "open schema success onMatched");
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onMissed(String str2) {
                            ALog.i("ECBackViewMethod", "open schema success onMissed");
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onActionResult(Object obj) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open schema success onActionResult: ");
                            sb.append(obj);
                            ALog.i("ECBackViewMethod", StringBuilderCache.release(sb));
                        }

                        @Override // com.bytedance.router.OpenResultCallback
                        public final void onFail(String str2, String str3) {
                            ALog.i("ECBackViewMethod", "open schema success onFail");
                        }
                    });
                    smartRouteBuildRoute.open();
                }
                finishWithSuccess();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIIZ2);
            sb.append("&live_schema_support_activity_penetrate=1");
            objectRef.element = StringBuilderCache.release(sb);
            if (HomepageMallRouteAnimExperiment.isOpen()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) objectRef.element);
                sb2.append("&enter_anim=");
                sb2.append(R.anim.__res_0x7f0100b7);
                sb2.append("&exit_anim=");
                sb2.append(R.anim.__res_0x7f0100b8);
                objectRef.element = StringBuilderCache.release(sb2);
            }
        } else if (TextUtils.equals(strLJIIIZ, "iesec_payment_success_page")) {
            objectRef.element = "";
            try {
                Object value2 = MapsKt__MapsKt.getValue(linkedHashMap, "extraParams");
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                strAsMutableMap = TypeIntrinsics.asMutableMap(value2);
                linkedHashMap2 = strAsMutableMap;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, strAsMutableMap, "inv1", "java/lang/Exception", ProfileManager.VERSION);
                linkedHashMap2 = new LinkedHashMap();
            }
            if (linkedHashMap2.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("msg", "extraParams is empty");
                finishWithResult(jSONObject);
                return;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap3.put(entry.getKey(), entry.getValue().toString());
            }
            C0NH3 c0nh3 = C0NH2.u;
            JSONObject jSONObject2 = FormatExtensionKtKt.toJSONObject(linkedHashMap3);
            c0nh3.getClass();
            String strLIZ = C0NH3.LIZ(jSONObject2);
            if (C1027390cjW.LIZ(strLIZ)) {
                linkedHashMap3.put("sku_ecom_scene_id", strLIZ);
                linkedHashMap3.put("mall_previous_page", "");
                C806820Ve9 c806820Ve9 = MallBackViewSchemaApi.LIZ;
                C01PE c01pe = new C01PE(1, linkedHashMap3);
                c806820Ve9.getClass();
                MallBackViewSchemaApi mallBackViewSchemaApi = C806820Ve9.LIZIZ;
                if (mallBackViewSchemaApi != null && (schema = mallBackViewSchemaApi.getSchema(c01pe)) != null && (observableIo2main = RxExtKt.io2main(schema)) != null) {
                    observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(objectRef, 568), 123), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(259), 123));
                }
            }
        }
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context.getContext(), (String) objectRef.element);
        if (smartRouteBuildRoute2 != null) {
            smartRouteBuildRoute2.open();
        }
        finishWithSuccess();
    }
}
