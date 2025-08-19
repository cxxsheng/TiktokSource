package com.bytedance.timonbase.v2.kit;

import X.C1242530iKW;
import X.C1242540iKX;
import X.C1242550iKY;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS301S0300000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class AbsBusinessFrame<Input> {
    public final HashMap<String, IDataProvider<Input>> LIZ = new HashMap<>();
    public final C1242540iKX LIZIZ = new Object() { // from class: X.0iKX
    };
    public final Map<String, TimonPipeline<Input>> LIZJ = new LinkedHashMap();
    public final Map<String, TimonPipeline<Input>> LIZLLL = new LinkedHashMap();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(372));
    public final Map<String, TimonPipeline<Input>> LJFF = new LinkedHashMap();
    public final boolean LJI = LJI();

    public abstract Map<String, String> LIZIZ(C1242550iKY<Input> c1242550iKY);

    public abstract void LIZJ();

    public abstract Map<String, String> LIZLLL(C1242550iKY<Input> c1242550iKY);

    public abstract HookType LJ();

    public abstract boolean LJI();

    public final void LJII(final Function0<Unit> function0) {
        ((ExecutorService) this.LJ.getValue()).execute(new Runnable() { // from class: X.07nb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
            }
        });
    }

    public void LJFF(Stage stage, C1242550iKY<Input> c1242550iKY) {
        if (c1242550iKY.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TimonPipeline timonPipeline = (TimonPipeline) ((LinkedHashMap) this.LIZJ).get(stage.getValue());
            if (timonPipeline != null && timonPipeline.LJIIIIZZ(c1242550iKY)) {
                c1242550iKY.LIZIZ(timonPipeline.LIZLLL, timonPipeline.LIZIZ(c1242550iKY));
            }
            TimonPipeline timonPipeline2 = (TimonPipeline) ((LinkedHashMap) this.LIZLLL).get(stage.getValue());
            if (timonPipeline2 != null && timonPipeline2.LJIIIIZZ(c1242550iKY)) {
                LIZJ();
                if (C1242530iKW.LIZ(1)) {
                    LJII(new ALambdaS301S0300000_27(timonPipeline2, this, c1242550iKY, 5));
                }
            }
            if (jCurrentTimeMillis > 0) {
                c1242550iKY.LJII.put("total_sync", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            return;
        }
        TimonPipeline timonPipeline3 = (TimonPipeline) ((LinkedHashMap) this.LIZJ).get(stage.getValue());
        if (timonPipeline3 != null && timonPipeline3.LJIIIIZZ(c1242550iKY)) {
            c1242550iKY.LIZIZ(timonPipeline3.LIZLLL, timonPipeline3.LIZIZ(c1242550iKY));
        }
        TimonPipeline timonPipeline4 = (TimonPipeline) ((LinkedHashMap) this.LIZLLL).get(stage.getValue());
        if (timonPipeline4 == null || !timonPipeline4.LJIIIIZZ(c1242550iKY)) {
            return;
        }
        LIZJ();
        if (!C1242530iKW.LIZ(1)) {
            return;
        }
        LJII(new ALambdaS301S0300000_27(timonPipeline4, this, c1242550iKY, 6));
    }

    public final void LIZ(TimonPipeline<Input> timonPipeline, Stage stage, boolean z) {
        if (z) {
            if (((LinkedHashMap) this.LIZLLL).get(stage.getValue()) == null) {
                Map<String, TimonPipeline<Input>> map = this.LIZLLL;
                String value = stage.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(stage.getValue());
                sb.append("_ASYNC");
                map.put(value, new TimonPipeline<>(StringBuilderCache.release(sb), this.LJI));
            }
            TimonPipeline timonPipeline2 = (TimonPipeline) ((LinkedHashMap) this.LIZLLL).get(stage.getValue());
            if (timonPipeline2 != null) {
                timonPipeline2.LJFF(timonPipeline);
                return;
            }
            return;
        }
        if (((LinkedHashMap) this.LIZJ).get(stage.getValue()) == null) {
            Map<String, TimonPipeline<Input>> map2 = this.LIZJ;
            String value2 = stage.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(stage.getValue());
            sb2.append("_SYNC");
            map2.put(value2, new TimonPipeline<>(StringBuilderCache.release(sb2), this.LJI));
        }
        TimonPipeline timonPipeline3 = (TimonPipeline) ((LinkedHashMap) this.LIZJ).get(stage.getValue());
        if (timonPipeline3 == null) {
            return;
        }
        timonPipeline3.LJFF(timonPipeline);
    }
}
