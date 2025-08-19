package com.ss.android.ugc.aweme.commerce.sdk.mall.preload;

import X.C0NDH;
import X.C0NDJ;
import X.C0NDN;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardShow;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
public final class ECFeedProductCardClick implements JsEventSubscriber {
    public static String g;
    public static String h;
    public int a;
    public C0NDN b;
    public static final Lazy<Boolean> c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(561));
    public static final Lazy<Integer> d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(562));
    public static final Lazy<ArrayList<String>> e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(563));
    public static final Lazy<ArrayList<String>> f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(564));
    public static boolean i = true;
    public static final Lazy<ECFeedProductCardClick> j = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(560));

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0NDN] */
    public final void LIZIZ(String str) {
        IECNativeDataEngine iECNativeDataEngine;
        this.a++;
        C0NDN c0ndn = this.b;
        if (c0ndn != null && (iECNativeDataEngine = c0ndn.LIZJ) != null) {
            iECNativeDataEngine.LJIIL();
        }
        final Uri uri = Uri.parse(str);
        if (uri != null) {
            Map mapLIZ = MallDrainageUtil.LIZ(uri);
            if (mapLIZ == null) {
                return;
            }
            final C0NDJ c0ndj = new C0NDJ(str, mapLIZ, new Function4<String, Long, ECHybridConfigDTO, String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick$startPrefetch$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(String str2, Long l, ECHybridConfigDTO eCHybridConfigDTO, String str3) {
                    Lazy<Boolean> lazy = ECFeedProductCardClick.c;
                    ECFeedProductCardClick.h = uri.getQueryParameter("triggers");
                    ECFeedProductCardClick.g = str3;
                    return Unit.INSTANCE;
                }
            });
            this.b = new C0NDH(c0ndj) { // from class: X.0NDN
                @Override // X.C0NDH
                public final boolean LIZIZ() {
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0ndj);
                    Intrinsics.checkNotNullParameter(c0ndj, "params");
                }
            };
        }
        C0NDN c0ndn2 = this.b;
        if (c0ndn2 != null) {
            c0ndn2.LIZJ();
        }
    }

    public static void LIZ(Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("state", num);
            jSONObject.putOpt("enter_from", "feed_product_card");
            jSONObject.putOpt("type", "feed_product_card_click");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("commerce_preload_mall_prefetch_event", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick", "com.ss.android.ugc.aweme.commerce.sdk.mall.preload.ECFeedProductCardClick", "reportPrefetchEvent", "(Ljava/lang/Integer;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick", "reportPrefetchEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
        IECNativeDataEngine iECNativeDataEngine;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (!i) {
            i = false;
            EventCenter.unregisterJsEventSubscriber("ec.feed_product_card_will_click", j.getValue());
            LIZ(206);
            return;
        }
        int i2 = this.a;
        Lazy<Integer> lazy = d;
        if (i2 >= lazy.getValue().intValue()) {
            if (this.a == lazy.getValue().intValue()) {
                i = false;
                EventCenter.unregisterJsEventSubscriber("ec.feed_product_card_will_click", j.getValue());
                LIZ(207);
                this.a++;
                return;
            }
            return;
        }
        C0NDN c0ndn = this.b;
        if (c0ndn != null && (iECNativeDataEngine = c0ndn.LIZJ) != null) {
            iECNativeDataEngine.LJIIL();
        }
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0NDI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                Js2NativeEvent js2NativeEvent = jsEvent;
                ECFeedProductCardClick eCFeedProductCardClick = this;
                try {
                    XReadableMap params = js2NativeEvent.getParams();
                    if (params != null) {
                        String string = params.getString("schema");
                        if (string.length() == 0) {
                            eCFeedProductCardClick.getClass();
                            ECFeedProductCardClick.LIZ(201);
                            return;
                        }
                        String string2 = params.getString("transType");
                        if (string2.length() != 0 && ECFeedProductCardClick.e.getValue().contains(string2)) {
                            String string3 = params.getString("transTypeSecond");
                            if (string3.length() != 0 && ECFeedProductCardClick.f.getValue().contains(string3)) {
                                String string4 = params.getString("uniqueId");
                                if (string4.length() == 0) {
                                    eCFeedProductCardClick.getClass();
                                    ECFeedProductCardClick.LIZ(204);
                                    return;
                                }
                                Lazy<Boolean> lazy2 = ECFeedProductCardShow.c;
                                ConcurrentHashMap<String, Boolean> concurrentHashMap = ECFeedProductCardShow.k;
                                Boolean bool = concurrentHashMap.get(string4);
                                Boolean bool2 = Boolean.TRUE;
                                if (!Intrinsics.areEqual(bool, bool2)) {
                                    concurrentHashMap.put(string4, bool2);
                                }
                                if (Intrinsics.areEqual(bool, bool2)) {
                                    eCFeedProductCardClick.getClass();
                                    ECFeedProductCardClick.LIZ(205);
                                    return;
                                } else {
                                    eCFeedProductCardClick.getClass();
                                    ECFeedProductCardClick.LIZ(1);
                                    eCFeedProductCardClick.LIZIZ(string);
                                    unit = Unit.INSTANCE;
                                }
                            } else {
                                eCFeedProductCardClick.getClass();
                                ECFeedProductCardClick.LIZ(203);
                                return;
                            }
                        } else {
                            eCFeedProductCardClick.getClass();
                            ECFeedProductCardClick.LIZ(202);
                            return;
                        }
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pre1.ECFeedProductCardClick$onReceiveJsEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
