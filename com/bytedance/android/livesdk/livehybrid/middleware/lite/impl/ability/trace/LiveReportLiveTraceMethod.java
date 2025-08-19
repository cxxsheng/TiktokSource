package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.trace;

import X.AbstractC19864412h5;
import X.AbstractC19864712h8;
import X.C1498740ozl;
import X.C1500620p2n;
import X.C1GRW;
import X.C1GRX;
import X.C1GRY;
import X.C508101rg;
import X.C524120KaF;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveReportLiveTraceMethod extends AbstractC19864412h5 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(45));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        C1GRW params = (C1GRW) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1498740ozl.LIZ(bridgeContext);
        LiveReportLiveTraceAbility liveReportLiveTraceAbility = (LiveReportLiveTraceAbility) this.d.getValue();
        LiveJsbAbilityContextXBridge3Impl context = C508101rg.LIZ(bridgeContext);
        Gson gson = GsonHelper.get();
        String eventType = params.getEventType();
        String businessType = params.getBusinessType();
        String productId = params.getProductId();
        String roomId = params.getRoomId();
        String anchorId = params.getAnchorId();
        Map<String, Object> index = params.getIndex();
        JSONObject jSONObject4 = null;
        if (index != null) {
            jSONObject = new JSONObject(GsonProtectorUtils.toJson(gson, index));
        } else {
            jSONObject = null;
        }
        Map<String, Object> metric = params.getMetric();
        if (metric != null) {
            jSONObject2 = new JSONObject(GsonProtectorUtils.toJson(gson, metric));
        } else {
            jSONObject2 = null;
        }
        Map<String, Object> category = params.getCategory();
        if (category != null) {
            jSONObject3 = new JSONObject(GsonProtectorUtils.toJson(gson, category));
        } else {
            jSONObject3 = null;
        }
        Map<String, Object> extra = params.getExtra();
        if (extra != null) {
            jSONObject4 = new JSONObject(GsonProtectorUtils.toJson(gson, extra));
        }
        JSONObject jSONObject5 = jSONObject;
        C1GRY c1gry = new C1GRY(eventType, businessType, productId, roomId, anchorId, params.getStep(), params.getTraceId(), jSONObject5, jSONObject2, jSONObject3, jSONObject4);
        ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(callback, (CompletionBlock<Object>) 370);
        liveReportLiveTraceAbility.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        liveReportLiveTraceAbility.LIZ.getValue().getClass();
        if (C1500620p2n.LIZ.LIZLLL.LIZ()) {
            C524120KaF.LIZ(C524120KaF.LIZ, "report() >>> isLiveSDKInitialized is TRUE, do reportImpl.");
            C1GRX.LIZ(c1gry);
        } else {
            C524120KaF c524120KaF = C524120KaF.LIZ;
            C524120KaF.LIZ(c524120KaF, "report() >>> isLiveSDKInitialized is FALSE, try insert into buffer");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report() >>> try acquire lock[");
            Class<LiveTraceMonitorDelegate> cls = LiveTraceMonitorDelegate.LIZ;
            sb.append(cls.hashCode());
            sb.append("].");
            C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb));
            synchronized (cls) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report() >>> acquire lock[");
                sb2.append(cls.hashCode());
                sb2.append("] SUCCESS.");
                C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb2));
                C524120KaF.LIZ(c524120KaF, "report() >>> double check: liveSdk is initialized?");
                if (C1500620p2n.LIZ.LIZLLL.LIZ()) {
                    C524120KaF.LIZ(c524120KaF, "report() >>> double check: liveSdk is INITIALIZED, do reportImpl.");
                    C1GRX.LIZ(c1gry);
                } else {
                    C524120KaF.LIZ(c524120KaF, "report() >>> double check: liveSdk is NOT initialized, insert into buffer.");
                    ((ArrayList) LiveTraceMonitorDelegate.LIZIZ).add(c1gry);
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("report() >>> unAcquire lock[");
            sb3.append(cls.hashCode());
            sb3.append("].");
            C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb3));
            C524120KaF.LIZ(c524120KaF, "triggerLiveSDKInitialized() >>> START.");
            AtomicBoolean atomicBoolean = LiveTraceMonitorDelegate.LIZJ;
            if (atomicBoolean.get()) {
                C524120KaF.LIZ(c524120KaF, "triggerLiveSDKInitialized() >>> triggerLiveSDKInitializedFlag is TRUE, skip.");
            } else {
                atomicBoolean.compareAndSet(false, true);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("triggerLiveSDKInitialized() >>> triggerLiveSDKInitializedFlag#compareAndSet result ");
                sb4.append(atomicBoolean.get());
                C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb4));
                C1500620p2n.LIZ.LIZLLL.LIZIZ(AFLambdaS349S0000000_51.get$arr$(47), AFLambdaS411S0000000_51.get$arr$(39));
            }
        }
        aLambdaS923S0100000_39.invoke(new AbstractC19864712h8() { // from class: X.12h9
        });
    }
}
