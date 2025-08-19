package com.bytedance.locallife.tempo2.pipeline;

import X.C1868900ycn;
import X.C1869250ydM;
import X.C1869320ydT;
import X.C1869350ydW;
import X.C1869470ydi;
import X.C1869680ye3;
import X.C1869690ye4;
import X.C1869700ye5;
import X.C1869770yeC;
import X.C1870220yev;
import X.InterfaceC1511670pKc;
import X.InterfaceC1869510ydm;
import X.InterfaceC1869540ydp;
import X.InterfaceC1869550ydq;
import X.InterfaceC1869570yds;
import android.util.Pair;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.UpdateSource;
import com.bytedance.locallife.tempo2.ViewLoadStatus;
import com.bytedance.locallife.tempo2.basic.UpdateType;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.pipeline.task.BuildVMTaskKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$scriptLoad$1", f = "DefaultPipeLineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$scriptLoad$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<InterfaceC1869510ydm, C1869320ydT, Unit> $endCallback;
    public final /* synthetic */ C1869320ydT $loadConfig;
    public final /* synthetic */ C1869470ydi $loadTask;
    public final /* synthetic */ long $loadedCount;
    public final /* synthetic */ TempoTemplateCard $oldCard;
    public final /* synthetic */ TempoView $rootView;
    public final /* synthetic */ List<C1869690ye4> $updateOps;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultPipeLineController$scriptLoad$1(C1869470ydi c1869470ydi, Function2<? super InterfaceC1869510ydm, ? super C1869320ydT, Unit> function2, C1869320ydT c1869320ydT, TempoView tempoView, TempoTemplateCard tempoTemplateCard, List<C1869690ye4> list, long j, Continuation<? super DefaultPipeLineController$scriptLoad$1> continuation) {
        super(1, continuation);
        this.$loadTask = c1869470ydi;
        this.$endCallback = function2;
        this.$loadConfig = c1869320ydT;
        this.$rootView = tempoView;
        this.$oldCard = tempoTemplateCard;
        this.$updateOps = list;
        this.$loadedCount = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DefaultPipeLineController$scriptLoad$1(this.$loadTask, this.$endCallback, this.$loadConfig, this.$rootView, this.$oldCard, this.$updateOps, this.$loadedCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0ydk] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        TempoTemplateCard tempoTemplateCard;
        Map<String, Object> map;
        Map<String, Object> map2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$loadTask.LIZIZ) {
                Function2<InterfaceC1869510ydm, C1869320ydT, Unit> function2 = this.$endCallback;
                if (function2 != null) {
                    function2.invoke(this.$loadTask, this.$loadConfig);
                }
                return Unit.INSTANCE;
            }
            C1869320ydT c1869320ydT = this.$loadConfig;
            final TempoView tempoView = this.$rootView;
            TempoTemplateCard tempoTemplateCard2 = this.$oldCard;
            List<C1869690ye4> listLIZJ = this.$updateOps;
            if (this.$loadedCount == tempoView.getLoadedCount().get() && (tempoTemplateCard = tempoView.getTempoTemplateCard()) != null) {
                String scriptRawStr = tempoTemplateCard.LIZLLL.getScriptRawStr();
                if (scriptRawStr.length() == 0) {
                    c1869320ydT.LJIIIIZZ.logVMError(-701, "scriptBytes is null or downloadFailed", new Pair[0]);
                } else {
                    c1869320ydT.LJFF.LJ(System.currentTimeMillis(), "bind_js_start_timestamps");
                    if (tempoView.getStatus() != ViewLoadStatus.DESTROYED) {
                        InterfaceC1869540ydp vmRuntime = tempoView.getVmRuntime();
                        if (!Intrinsics.areEqual(tempoTemplateCard2, tempoTemplateCard) || !vmRuntime.LJFF()) {
                            C1869250ydM c1869250ydM = tempoTemplateCard.LIZJ.LJI;
                            if (c1869250ydM != null) {
                                tempoView.v = c1869250ydM;
                                Iterator it = ((CopyOnWriteArrayList) tempoView.u).iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC1511670pKc) it.next()).LIZ(c1869250ydM);
                                }
                            }
                            final LogMonitor logMonitor = tempoTemplateCard.LIZJ.LJIIIIZZ;
                            vmRuntime.LJ(new InterfaceC1869570yds(logMonitor) { // from class: X.0ydk
                                public final LogMonitor LIZ;

                                {
                                    this.LIZ = logMonitor;
                                }

                                @Override // X.InterfaceC1869570yds
                                public final void LIZ(int i, String msg) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    LogMonitor logMonitor2 = this.LIZ;
                                    if (logMonitor2 != null) {
                                        logMonitor2.logVMError(i, msg, new Pair[0]);
                                    }
                                }
                            });
                            if (!vmRuntime.LJFF()) {
                                if (C1869770yeC.LIZIZ) {
                                    tempoTemplateCard.LIZJ.getClass();
                                }
                                C1869700ye5 c1869700ye5 = tempoTemplateCard.LJFF.get("main");
                                String containerID = tempoView.getContainerID();
                                String containerID2 = tempoView.getContainerID();
                                if (c1869700ye5 != null) {
                                    map = c1869700ye5.LIZLLL;
                                    map2 = c1869700ye5.LIZJ;
                                } else {
                                    map = null;
                                    map2 = null;
                                }
                                Map mapLIZIZ = BuildVMTaskKt.LIZIZ(containerID2, true, map, map2, tempoTemplateCard.LJI);
                                if (listLIZJ == null) {
                                    listLIZJ = BuildVMTaskKt.LIZJ(null, tempoTemplateCard);
                                }
                                vmRuntime.LIZLLL(scriptRawStr, containerID, null, mapLIZIZ, C1869680ye3.LIZ(listLIZJ, UpdateSource.LOAD_HIT_CACHE), new InterfaceC1869550ydq(tempoView) { // from class: X.0ydo
                                    public final TempoView LIZ;

                                    @Override // X.InterfaceC1869550ydq
                                    public final List<C1874110ylC> LIZ() {
                                        ConcurrentHashMap<String, C1869700ye5> concurrentHashMap;
                                        TempoTemplateCard tempoTemplateCard3 = this.LIZ.getTempoTemplateCard();
                                        if (tempoTemplateCard3 != null && (concurrentHashMap = tempoTemplateCard3.LJFF) != null) {
                                            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
                                            for (Map.Entry<String, C1869700ye5> entry : concurrentHashMap.entrySet()) {
                                                arrayList.add(new C1869690ye4(UpdateType.DELETE, entry.getKey(), entry.getValue().LIZ, null, null, null, null));
                                            }
                                            return C1869680ye3.LIZ(arrayList, UpdateSource.UPDATE);
                                        }
                                        return null;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(tempoView, "tempoView");
                                        this.LIZ = tempoView;
                                    }
                                });
                            } else {
                                BuildVMTaskKt.LIZ(tempoTemplateCard, BuildVMTaskKt.LIZJ(tempoTemplateCard2, tempoTemplateCard), UpdateSource.LOAD_HIT_CACHE, tempoView, null);
                            }
                        }
                    }
                    c1869320ydT.LJFF.LJ(System.currentTimeMillis(), "bind_js_end_timestamps");
                    C1868900ycn c1868900ycn = c1869320ydT.LJFF;
                    c1868900ycn.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("before_bind_js_duration", c1868900ycn.LIZ("bind_js_start_timestamps", "start_timestamps"));
                    jSONObject.put("bind_js_duration", c1868900ycn.LIZ("bind_js_end_timestamps", "bind_js_start_timestamps"));
                    jSONObject.put("total_bind_js_duration", c1868900ycn.LIZ("bind_js_end_timestamps", "start_timestamps"));
                    C1870220yev.LJ();
                    C1869350ydW.LIZ.LIZIZ("tempo2_js_bind_performance", jSONObject);
                }
            }
            Function2<InterfaceC1869510ydm, C1869320ydT, Unit> function22 = this.$endCallback;
            if (function22 != null) {
                function22.invoke(this.$loadTask, this.$loadConfig);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
