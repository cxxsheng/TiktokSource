package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.AbstractC1880370yvI;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C376430Eic;
import X.InterfaceC1880400yvL;
import X.InterfaceC376390EiY;
import X.InterfaceC376410Eia;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotModelDataSourceV2;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes32.dex */
public final class TarotModelDataSourceV2<T> extends AbstractC1880370yvI<T> {
    public final C1880290yvA LJI;
    public final C1880220yv3 LJII;
    public final CoroutineScope LJIIIIZZ;
    public final Function0<C376430Eic<T>> LJIIIZ;
    public final Map<TarotProcessorScene, Float> LJIIJ;
    public final Map<TarotProcessorScene, TarotProcessorState> LJIIJJI;
    public float LJIIL;
    public C376430Eic<T> LJIILIIL;

    public final void LJIIIIZZ() {
        C376430Eic<T> c376430Eic = this.LJIILIIL;
        if (c376430Eic != null) {
            ((ArrayList) c376430Eic.LIZ).add(new InterfaceC376390EiY<T>(this) { // from class: X.0yvJ
                public final /* synthetic */ TarotModelDataSourceV2<T> LIZ;

                @Override // X.InterfaceC376390EiY
                public final void LIZ() {
                    TarotModelDataSourceV2<T> tarotModelDataSourceV2 = this.LIZ;
                    tarotModelDataSourceV2.getClass();
                    tarotModelDataSourceV2.LIZ = TarotDataSourceStatusV2.ASYNC_PROGRESS;
                    tarotModelDataSourceV2.LIZJ = 1.0f;
                    tarotModelDataSourceV2.LJI(true, false);
                }

                @Override // X.InterfaceC376390EiY
                public final void LIZIZ() {
                    TarotModelDataSourceV2<T> tarotModelDataSourceV2 = this.LIZ;
                    tarotModelDataSourceV2.getClass();
                    tarotModelDataSourceV2.LIZ = TarotDataSourceStatusV2.SUCCESS;
                    tarotModelDataSourceV2.LIZJ = 1.0f;
                    tarotModelDataSourceV2.LJI(false, true);
                    this.LIZ.LJIILIIL = null;
                }

                {
                    this.LIZ = this;
                }
            });
        }
        BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ, Dispatchers.getUnconfined(), null, new TarotModelDataSourceV2$startProcess$2(this, null), 2, null);
    }

    @Override // X.C0QQ5
    public final void LIZ(BarrierType barrierType) {
        List<BarrierProcessor> list;
        Intrinsics.checkNotNullParameter(barrierType, "barrierType");
        C376430Eic<T> c376430Eic = this.LJIILIIL;
        if (c376430Eic != null && (list = (List) ((LinkedHashMap) c376430Eic.LIZJ).get(barrierType)) != null) {
            for (BarrierProcessor barrierProcessor : list) {
                SafeContinuation safeContinuation = barrierProcessor.LIZJ;
                if (safeContinuation != null) {
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    safeContinuation.resumeWith(unit);
                }
                barrierProcessor.LIZLLL = true;
            }
            c376430Eic.LIZJ.remove(barrierType);
        }
    }

    @Override // X.C0QQ5
    public final boolean LJ(List<? extends TarotProcessorScene> tarotProcessorSceneList) {
        Intrinsics.checkNotNullParameter(tarotProcessorSceneList, "tarotProcessorSceneList");
        Iterator<T> it = tarotProcessorSceneList.iterator();
        while (it.hasNext()) {
            Object obj = ((LinkedHashMap) this.LJIIJJI).get(it.next());
            if (obj != null && obj != TarotProcessorState.FINISH) {
                return false;
            }
        }
        return true;
    }

    @Override // X.C0QQ5
    public final boolean LIZIZ(int i, TarotProcessorScene tarotProcessorScene) {
        Object obj = ((LinkedHashMap) this.LJIIJJI).get(tarotProcessorScene);
        if (obj == null || obj == TarotProcessorState.FINISH) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(TarotPipelineProcessor tarotPipelineProcessor, int i) {
        this.LJIIJ.put(tarotPipelineProcessor.LIZ(), Float.valueOf(i / 100.0f));
        float fFloatValue = 0.0f;
        for (Map.Entry entry : ((LinkedHashMap) this.LJIIJ).entrySet()) {
            fFloatValue += ((Number) entry.getValue()).floatValue() * (((TarotProcessorScene) entry.getKey()).getProgressWeight() / this.LJIIL);
        }
        synchronized (this) {
            if (!this.LIZIZ && this.LIZ == TarotDataSourceStatusV2.SYNC_PROGRESS) {
                if (fFloatValue > this.LIZJ) {
                    this.LIZJ = fFloatValue;
                }
                Iterator<InterfaceC1880400yvL<T>> it = this.LJFF.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    final InterfaceC1880400yvL<T> next = it.next();
                    DefaultSchedules.LIZ().execute(new Runnable() { // from class: X.0yvM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            next.LIZJ(this);
                        }
                    });
                }
            }
        }
    }

    public TarotModelDataSourceV2(C1880290yvA taskContext, C1880220yv3 pipelineContext, CoroutineScope scope, Function0<C376430Eic<T>> createChain) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(createChain, "createChain");
        this.LJI = taskContext;
        this.LJII = pipelineContext;
        this.LJIIIIZZ = scope;
        this.LJIIIZ = createChain;
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new LinkedHashMap();
        C376430Eic<T> c376430EicInvoke = createChain.invoke();
        this.LJIILIIL = c376430EicInvoke;
        if (c376430EicInvoke != null) {
            ArrayList arrayList = new ArrayList();
            for (TarotPipelineProcessor<T> tarotPipelineProcessor = c376430EicInvoke.LIZIZ.LIZ; tarotPipelineProcessor != null; tarotPipelineProcessor = tarotPipelineProcessor.LIZ) {
                arrayList.add(tarotPipelineProcessor);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC376410Eia interfaceC376410Eia = (InterfaceC376410Eia) it.next();
                this.LJIIJJI.put(interfaceC376410Eia.LIZ(), interfaceC376410Eia.getState());
            }
        }
        C376430Eic<T> c376430Eic = this.LJIILIIL;
        if (c376430Eic != null) {
            ArrayList arrayList2 = new ArrayList();
            for (TarotPipelineProcessor<T> tarotPipelineProcessor2 = c376430Eic.LIZIZ.LIZ; tarotPipelineProcessor2 != null; tarotPipelineProcessor2 = tarotPipelineProcessor2.LIZ) {
                arrayList2.add(tarotPipelineProcessor2);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC376410Eia interfaceC376410Eia2 = (InterfaceC376410Eia) it2.next();
                this.LJIIJ.put(interfaceC376410Eia2.LIZ(), Float.valueOf(0.0f));
                this.LJIIL += interfaceC376410Eia2.LIZ().getProgressWeight();
            }
        }
    }
}
