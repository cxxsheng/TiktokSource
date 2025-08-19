package com.bytedance.android.shopping.mall.homepage.preload.resource;

import X.C501530Jeu;
import com.bytedance.android.shopping.api.mall.IECMallHostService;
import com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallHostService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallResourcePreloader implements JsEventSubscriber {
    public static final ECMallResourcePreloader a = new ECMallResourcePreloader();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(328));

    public static ECMallResourcePreloadConfig LIZ() {
        return (ECMallResourcePreloadConfig) b.getValue();
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        Map<String, Object> map;
        Map<String, ECMallResourcePreloadConfig.ItemConfig> itemConfigMap;
        ECMallResourcePreloadConfig.ItemConfig itemConfig;
        String str;
        String str2;
        Integer num;
        Integer num2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual(jsEvent.getEventName(), "ec.event.mallPreloadResource") && (params = jsEvent.getParams()) != null && (map = params.toMap()) != null && (itemConfigMap = LIZ().getItemConfigMap()) != null && !itemConfigMap.isEmpty()) {
            Object obj = map.get("key");
            Boolean bool2 = null;
            if ((obj instanceof String) && obj != null && (itemConfig = itemConfigMap.get(obj)) != null) {
                Object obj2 = map.get("url");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Object obj3 = map.get(Scene.SCENE_SERVICE);
                if (obj3 instanceof String) {
                    str2 = (String) obj3;
                } else {
                    str2 = null;
                }
                Object obj4 = map.get("type");
                if (obj4 instanceof Integer) {
                    num = (Integer) obj4;
                } else {
                    num = null;
                }
                Object obj5 = map.get("max_age");
                if (obj5 instanceof Integer) {
                    num2 = (Integer) obj5;
                } else {
                    num2 = null;
                }
                Object obj6 = map.get("async_enable");
                if (obj6 instanceof Boolean) {
                    bool = (Boolean) obj6;
                } else {
                    bool = null;
                }
                Object obj7 = map.get("predecode_enable");
                if (obj7 instanceof Boolean) {
                    bool2 = (Boolean) obj7;
                }
                LIZIZ(itemConfig, str, str2, num, num2, bool, bool2, true);
            }
        }
    }

    public static void LIZIZ(final ECMallResourcePreloadConfig.ItemConfig itemConfig, final String str, final String str2, final Integer num, final Integer num2, final Boolean bool, final Boolean bool2, boolean z) {
        final IECMallHostService iECMallHostServiceLJIIIZ = ECMallHostService.LJIIIZ();
        if (iECMallHostServiceLJIIIZ == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0Mok
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:39:0x0076 A[PHI: r0
              0x0076: PHI (r0v5 java.lang.Boolean) = (r0v4 java.lang.Boolean), (r0v11 java.lang.Boolean), (r0v14 java.lang.Boolean) binds: [B:26:0x004b, B:28:0x0053, B:30:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[PHI: r0
              0x007b: PHI (r0v3 java.lang.Integer) = (r0v2 java.lang.Integer), (r0v16 java.lang.Integer), (r0v19 java.lang.Integer) binds: [B:19:0x0032, B:21:0x003a, B:23:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r10 = this;
                    com.bytedance.android.shopping.api.mall.IECMallHostService r3 = r1
                    java.lang.String r4 = r2
                    if (r4 != 0) goto Lf
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig$ItemConfig r0 = r3
                    java.lang.String r4 = r0.getUrl()
                    if (r4 != 0) goto Lf
                    return
                Lf:
                    java.lang.String r5 = r4
                    if (r5 != 0) goto L19
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig$ItemConfig r0 = r3
                    java.lang.String r5 = r0.getScene()
                L19:
                    java.lang.Integer r2 = r5
                    if (r2 != 0) goto L26
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig$ItemConfig r0 = r3
                    java.lang.Integer r2 = r0.getType()
                    if (r2 != 0) goto L26
                L25:
                    return
                L26:
                    int r1 = r2.intValue()
                    r0 = 1
                    if (r1 != r0) goto L80
                    com.bytedance.forest.model.PreloadType r6 = com.bytedance.forest.model.PreloadType.LYNX
                L2f:
                    java.lang.Integer r0 = r6
                    r9 = 0
                    if (r0 != 0) goto L7b
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig$ItemConfig r0 = r3
                    java.lang.Integer r0 = r0.getMaxAge()
                    if (r0 != 0) goto L7b
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader r0 = com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader.a
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig r0 = com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader.LIZ()
                    java.lang.Integer r0 = r0.getDefaultMaxAge()
                    if (r0 != 0) goto L7b
                    r7 = 0
                L49:
                    java.lang.Boolean r0 = r7
                    if (r0 != 0) goto L76
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig$ItemConfig r0 = r3
                    java.lang.Boolean r0 = r0.getAsyncEnable()
                    if (r0 != 0) goto L76
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader r0 = com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader.a
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig r0 = com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloader.LIZ()
                    java.lang.Boolean r0 = r0.getDefaultAsyncEnable()
                    if (r0 != 0) goto L76
                    r8 = 0
                L62:
                    java.lang.Boolean r0 = r8
                    if (r0 != 0) goto L6e
                    com.bytedance.android.shopping.mall.homepage.preload.resource.ECMallResourcePreloadConfig$ItemConfig r0 = r3
                    java.lang.Boolean r0 = r0.getPredecodeEnable()
                    if (r0 == 0) goto L72
                L6e:
                    boolean r9 = r0.booleanValue()
                L72:
                    r3.LIZIZ(r4, r5, r6, r7, r8, r9)
                    return
                L76:
                    boolean r8 = r0.booleanValue()
                    goto L62
                L7b:
                    int r7 = r0.intValue()
                    goto L49
                L80:
                    int r1 = r2.intValue()
                    r0 = 2
                    if (r1 != r0) goto L25
                    com.bytedance.forest.model.PreloadType r6 = com.bytedance.forest.model.PreloadType.WEB
                    goto L2f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC584070Mok.run():void");
            }
        };
        if (!z) {
            Long delay = itemConfig.getDelay();
            long jLongValue = 0;
            if ((delay != null || (delay = LIZ().getDefaultDelay()) != null) && delay.longValue() > 0) {
                TransmitHandler transmitHandler = C501530Jeu.LIZ;
                Long delay2 = itemConfig.getDelay();
                if (delay2 != null || (delay2 = LIZ().getDefaultDelay()) != null) {
                    jLongValue = delay2.longValue();
                }
                C501530Jeu.LIZ.postDelayed(runnable, jLongValue);
                return;
            }
        }
        runnable.run();
    }
}
