package com.ss.android.ugc.aweme.album.importpipeline.pipelines;

import X.C0QQ5;
import X.C1879630yu6;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C1880570yvc;
import X.C376430Eic;
import X.C756160Ted;
import X.InterfaceC679290Qdw;
import android.content.Context;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotModelDataSourceV2;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes32.dex */
public final class MixContentPipelineV2 implements InterfaceC679290Qdw<C1879630yu6> {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final List<TarotProcessorScene> LJ;
    public final List<TarotProcessorScene> LJFF;
    public final RenamedLruCache<Uri, C756160Ted> LJI;
    public final List<Pair<BarrierType, TarotProcessorScene>> LJII;
    public CoroutineScope LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC679290Qdw
    public final void cancel() {
        try {
            CoroutineScope coroutineScope = this.LJIIIIZZ;
            if (coroutineScope != null) {
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
            }
            this.LJIIIIZZ = null;
            ((C1880220yv3) this.LJIIIZ.getValue()).LIZ();
            C1880220yv3 c1880220yv3 = (C1880220yv3) this.LJIIIZ.getValue();
            c1880220yv3.getClass();
            Iterator it = new ArrayList(c1880220yv3.LJI).iterator();
            while (it.hasNext()) {
                ((C0QQ5) it.next()).close();
            }
            this.LJI.evictAll();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.pipelines.MixContentPipelineV2", "can1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC679290Qdw
    public final void LIZ(BarrierType barrierType) {
        Intrinsics.checkNotNullParameter(barrierType, "barrierType");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LJII, (Function1) new ALambdaS888S0100000_4(barrierType, 133));
    }

    @Override // X.InterfaceC679290Qdw
    public final C0QQ5<C1879630yu6> LIZJ(C1880570yvc resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        CoroutineScope coroutineScopeMainScope = this.LJIIIIZZ;
        if (coroutineScopeMainScope == null) {
            coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        }
        this.LJIIIIZZ = coroutineScopeMainScope;
        TarotModelDataSourceV2 tarotModelDataSourceV2 = new TarotModelDataSourceV2(new C1880290yvA(resource), (C1880220yv3) this.LJIIIZ.getValue(), coroutineScopeMainScope, new ALambdaS311S0300000_37(resource, this, coroutineScopeMainScope, 25));
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object barrierType = pair.getFirst();
            Object barrierAfter = pair.getSecond();
            Intrinsics.checkNotNullParameter(barrierType, "barrierType");
            Intrinsics.checkNotNullParameter(barrierAfter, "barrierAfter");
            C376430Eic<T> c376430Eic = tarotModelDataSourceV2.LJIILIIL;
            if (c376430Eic != 0) {
                TarotPipelineProcessor tarotPipelineProcessor = c376430Eic.LIZIZ.LIZ;
                while (true) {
                    if (tarotPipelineProcessor == null) {
                        break;
                    }
                    if (tarotPipelineProcessor.LIZ() != barrierAfter) {
                        tarotPipelineProcessor = tarotPipelineProcessor.LIZ;
                    } else {
                        BarrierProcessor barrierProcessor = new BarrierProcessor();
                        LinkedHashMap linkedHashMap = (LinkedHashMap) c376430Eic.LIZJ;
                        Object arrayList = linkedHashMap.get(barrierType);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(barrierType, arrayList);
                        }
                        ((List) arrayList).add(barrierProcessor);
                        barrierProcessor.LIZ = tarotPipelineProcessor.LIZ;
                        tarotPipelineProcessor.LIZ = barrierProcessor;
                    }
                }
            }
        }
        tarotModelDataSourceV2.LJIIIIZZ();
        return tarotModelDataSourceV2;
    }

    @Override // X.InterfaceC679290Qdw
    public final void LIZIZ(BarrierType barrierType, TarotProcessorScene barrierAfter) {
        Intrinsics.checkNotNullParameter(barrierType, "barrierType");
        Intrinsics.checkNotNullParameter(barrierAfter, "barrierAfter");
        ((ArrayList) this.LJII).add(new Pair(barrierType, barrierAfter));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MixContentPipelineV2(String creationId, Context context, Integer num, String str, Boolean bool, List<? extends TarotProcessorScene> imagePipelineSceneList, List<? extends TarotProcessorScene> videoPipelineSceneList) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePipelineSceneList, "imagePipelineSceneList");
        Intrinsics.checkNotNullParameter(videoPipelineSceneList, "videoPipelineSceneList");
        this.LIZ = creationId;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = imagePipelineSceneList;
        this.LJFF = videoPipelineSceneList;
        this.LJI = new RenamedLruCache<>(50);
        this.LJII = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, context, 95));
    }
}
