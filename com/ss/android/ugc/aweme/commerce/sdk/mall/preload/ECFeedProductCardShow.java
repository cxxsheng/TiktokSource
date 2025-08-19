package com.ss.android.ugc.aweme.commerce.sdk.mall.preload;

import X.C0NDH;
import X.C0NDJ;
import X.C0NDK;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardShow;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECFeedProductCardShow implements JsEventSubscriber {
    public static String h;
    public static String i;
    public int a;
    public C0NDK b;
    public static final Lazy<Boolean> c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(565));
    public static final Lazy<Integer> d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(568));
    public static final Lazy<Integer> e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(567));
    public static final Lazy<ArrayList<String>> f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(569));
    public static final Lazy<ArrayList<String>> g = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(570));
    public static boolean j = true;
    public static final ConcurrentHashMap<String, Boolean> k = new ConcurrentHashMap<>();
    public static final Lazy<ECFeedProductCardShow> l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(566));

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0NDK] */
    public final void LIZIZ(String str) {
        IECNativeDataEngine iECNativeDataEngine;
        this.a++;
        C0NDK c0ndk = this.b;
        if (c0ndk != null && (iECNativeDataEngine = c0ndk.LIZJ) != null) {
            iECNativeDataEngine.LJIIL();
        }
        final Uri uri = Uri.parse(str);
        if (uri != null) {
            Map mapLIZ = MallDrainageUtil.LIZ(uri);
            if (mapLIZ == null) {
                return;
            }
            final C0NDJ c0ndj = new C0NDJ(str, mapLIZ, new Function4<String, Long, ECHybridConfigDTO, String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardShow$startPrefetch$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(String str2, Long l2, ECHybridConfigDTO eCHybridConfigDTO, String str3) {
                    Lazy<Boolean> lazy = ECFeedProductCardShow.c;
                    ECFeedProductCardShow.i = uri.getQueryParameter("triggers");
                    ECFeedProductCardShow.h = str3;
                    return Unit.INSTANCE;
                }
            });
            this.b = new C0NDH(c0ndj) { // from class: X.0NDK
                @Override // X.C0NDH
                public final boolean LIZIZ() {
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0ndj);
                    Intrinsics.checkNotNullParameter(c0ndj, "params");
                }

                @Override // X.C0NDH
                public final void LIZ(Map<String, Object> extraParams) {
                    Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                    super.LIZ(extraParams);
                    extraParams.put("is_ai_prefetch", 1);
                }
            };
        }
        C0NDK c0ndk2 = this.b;
        if (c0ndk2 != null) {
            c0ndk2.LIZJ();
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
        IECNativeDataEngine iECNativeDataEngine;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (!j) {
            j = false;
            EventCenter.unregisterJsEventSubscriber("ec.feed_product_card_will_show", l.getValue());
            LIZ(null, 206);
            return;
        }
        int i2 = this.a;
        Lazy<Integer> lazy = e;
        if (i2 >= lazy.getValue().intValue()) {
            if (this.a == lazy.getValue().intValue()) {
                j = false;
                EventCenter.unregisterJsEventSubscriber("ec.feed_product_card_will_show", l.getValue());
                LIZ(null, 207);
                this.a++;
                return;
            }
            return;
        }
        C0NDK c0ndk = this.b;
        if (c0ndk != null && (iECNativeDataEngine = c0ndk.LIZJ) != null) {
            iECNativeDataEngine.LJIIL();
        }
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0NDP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XReadableArray array;
                Js2NativeEvent js2NativeEvent = jsEvent;
                ECFeedProductCardShow eCFeedProductCardShow = this;
                try {
                    XReadableMap params = js2NativeEvent.getParams();
                    Unit unit = null;
                    if (params != null) {
                        String string = params.getString("schema");
                        if (string.length() == 0) {
                            eCFeedProductCardShow.getClass();
                            ECFeedProductCardShow.LIZ(null, 201);
                            return;
                        }
                        String string2 = params.getString("transType");
                        if (string2.length() != 0 && ECFeedProductCardShow.f.getValue().contains(string2)) {
                            String string3 = params.getString("transTypeSecond");
                            if (string3.length() != 0 && ECFeedProductCardShow.g.getValue().contains(string3)) {
                                XReadableMap map = params.getMap(MiPushMessage.KEY_EXTRA);
                                if (map != null && (array = map.getArray("recommend_infos")) != null) {
                                    if (array.size() <= 0) {
                                        eCFeedProductCardShow.getClass();
                                        ECFeedProductCardShow.LIZ(null, 204);
                                        return;
                                    }
                                    JSONObject jSONObjectOptJSONObject = new JSONObject(array.get(0).asString()).optJSONObject("mix");
                                    if (jSONObjectOptJSONObject != null) {
                                        double dOptDouble = jSONObjectOptJSONObject.optDouble("pctr");
                                        double dOptDouble2 = jSONObjectOptJSONObject.optDouble("pcvr");
                                        double d2 = dOptDouble / dOptDouble2;
                                        Double dValueOf = Double.valueOf(d2);
                                        eCFeedProductCardShow.getClass();
                                        ECFeedProductCardShow.LIZ(dValueOf, null);
                                        if (dOptDouble > 0.0d && dOptDouble2 > 0.0d) {
                                            if (ECFeedProductCardShow.d.getValue().intValue() > 0 && d2 >= r1.getValue().intValue()) {
                                                String string4 = params.getString("uniqueId");
                                                if (string4.length() > 0) {
                                                    ECFeedProductCardShow.k.put(string4, Boolean.TRUE);
                                                }
                                                ECFeedProductCardShow.LIZ(null, 1);
                                                eCFeedProductCardShow.LIZIZ(string);
                                                unit = Unit.INSTANCE;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                eCFeedProductCardShow.getClass();
                                ECFeedProductCardShow.LIZ(null, 203);
                                return;
                            }
                        } else {
                            eCFeedProductCardShow.getClass();
                            ECFeedProductCardShow.LIZ(null, 202);
                            return;
                        }
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow$onReceiveJsEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public static void LIZ(Double d2, Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("probability", d2);
            jSONObject.putOpt("threshold", Integer.valueOf(d.getValue().intValue()));
            jSONObject.putOpt("status", num);
            jSONObject.putOpt("enter_from", "feed_product_card");
            jSONObject.putOpt("type", "feed_product_card_show");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("commerce_preload_mall_prefetch_event", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardShow", "com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardShow", "reportPrefetchEvent", "(Ljava/lang/Double;Ljava/lang/Integer;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardShow", "reportPrefetchEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
