package com.minigame.merge.miniapp.jsbridge;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameJsRuntimeService extends JsRuntimeService {
    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public TMGRuntime getJsRuntime() {
        JsRuntime v;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        boolean z = false;
        if (schemeInfo != null && InteractionSdkKt.openGameUseInteractionSdk(schemeInfo)) {
            z = true;
        }
        if (z) {
            return null;
        }
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null) {
            v = value.getV();
        } else {
            v = null;
        }
        if (!(v instanceof TMGRuntime)) {
            return null;
        }
        return (TMGRuntime) v;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        JsRuntime v;
        super.onDestroy();
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null && (v = value.getV()) != null) {
            v.release();
        } else {
            logInfo(getTAG(), "#JsRuntime destroy jsc is null");
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public Chain<JsRuntime> loadJsRuntime() {
        BdpLogger.i(getTAG(), "calling MiniGameJsRuntimeService.loadJsRuntime");
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null) {
            BdpLogger.i(getTAG(), "return mJsRuntimeValue");
            return Chain.Companion.simple(value.getV());
        }
        return Chain.Companion.create().map(new ALambdaS948S0100000_11(this, 415)).nullJoin(new ALambdaS948S0100000_11(this, 416)).map(new ALambdaS948S0100000_11(this, 417));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameJsRuntimeService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void reportJscPoint(final TMGRuntime tMGRuntime) {
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).engineInitReady(tMGRuntime.LJJ, tMGRuntime.LJFF.getEngineType().getType(), tMGRuntime.LJFF.version());
        final boolean zIsJscReady = tMGRuntime.isJscReady();
        Chain<Event> chainJscReady = tMGRuntime.jscReady();
        chainJscReady.postOnCPU();
        chainJscReady.lock(tMGRuntime);
        Chain<N> chainCertain = chainJscReady.certain(new Function3<Flow, Event, Throwable, Throwable>() { // from class: com.minigame.merge.miniapp.jsbridge.MiniGameJsRuntimeService.reportJscPoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Throwable] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Event event, Throwable th) {
                Flow certain = flow;
                Event event2 = event;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (event2 == null && (event2 = th2) == null) {
                    int iIntValue = 0;
                    long jLongValue = 0;
                    for (Map.Entry<String, Pair<Integer, Long>> entry : tMGRuntime.LJIILLIIL.entrySet()) {
                        iIntValue += entry.getValue().getFirst().intValue();
                        jLongValue += entry.getValue().getSecond().longValue();
                    }
                    GameTimeline gameTimeline = (GameTimeline) this.getAppContext().getService(GameTimeline.class);
                    long jsCoreLoadDuration = tMGRuntime.getJsCoreLoadDuration();
                    boolean z = zIsJscReady;
                    TMGRuntime tMGRuntime2 = tMGRuntime;
                    gameTimeline.jscReady(jsCoreLoadDuration, z, tMGRuntime2.LJIIZILJ, iIntValue, jLongValue, tMGRuntime2.LJJI, tMGRuntime2.LJJIFFI);
                }
                return event2;
            }
        });
        chainCertain.unlock(tMGRuntime);
        chainCertain.start();
    }
}
