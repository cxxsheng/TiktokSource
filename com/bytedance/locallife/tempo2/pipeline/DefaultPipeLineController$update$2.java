package com.bytedance.locallife.tempo2.pipeline;

import X.C1869320ydT;
import X.C1869390yda;
import X.C1869400ydb;
import X.C1869440ydf;
import X.C1869480ydj;
import X.C1869500ydl;
import X.C1869690ye4;
import X.InterfaceC1869520ydn;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.UpdateSource;
import com.bytedance.locallife.tempo2.pipeline.task.BuildVMTaskKt;
import com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt;
import com.bytedance.locallife.tempo2.pipeline.task.LayoutTaskKt;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$update$2", f = "DefaultPipeLineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$update$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ TempoTemplateCard $card;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function2<List<C1869690ye4>, Throwable, Unit> $endCallback;
    public final /* synthetic */ C1869320ydT $oldLoadConfig;
    public final /* synthetic */ TempoView $rootView;
    public final /* synthetic */ C1869440ydf $updateRequest;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultPipeLineController$update$2(C1869440ydf c1869440ydf, TempoTemplateCard tempoTemplateCard, Context context, TempoView tempoView, C1869320ydT c1869320ydT, Function2<? super List<C1869690ye4>, ? super Throwable, Unit> function2, Continuation<? super DefaultPipeLineController$update$2> continuation) {
        super(1, continuation);
        this.$updateRequest = c1869440ydf;
        this.$card = tempoTemplateCard;
        this.$context = context;
        this.$rootView = tempoView;
        this.$oldLoadConfig = c1869320ydT;
        this.$endCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DefaultPipeLineController$update$2(this.$updateRequest, this.$card, this.$context, this.$rootView, this.$oldLoadConfig, this.$endCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ExecutionException, JSONException, IllegalAccessException, NoSuchFieldException, InterruptedException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        C1869500ydl c1869500ydlLIZ;
        StretchTree stretchTree;
        List<C1869690ye4> list;
        UpdateSource updateSource;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C1869440ydf updateRequestData = this.$updateRequest;
            final TempoTemplateCard tempoTemplateCard = this.$card;
            final Context context = this.$context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            final TempoView tempoView = this.$rootView;
            final C1869320ydT c1869320ydT = this.$oldLoadConfig;
            final Function2<List<C1869690ye4>, Throwable, Unit> function2 = this.$endCallback;
            C1869320ydT c1869320ydT2 = tempoTemplateCard.LIZJ;
            TempoTemplateCard.RefreshFrom refreshFrom = TempoTemplateCard.RefreshFrom.SET_STATE;
            c1869320ydT2.getClass();
            Intrinsics.checkNotNullParameter(refreshFrom, "<set-?>");
            c1869320ydT2.LJIILIIL = refreshFrom;
            boolean z = true;
            tempoView.getNeedYogaLayout$tempo2_core_release().set(true);
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            ExecutorService stretchTaskDispatcher = tempoView.getStretchTaskDispatcher();
            Intrinsics.checkNotNullParameter(updateRequestData, "updateRequestData");
            Map<String, Object> map = updateRequestData.LIZJ;
            if (map != null && (!map.isEmpty())) {
                tempoTemplateCard.LJI.putAll(map);
            } else {
                z = false;
            }
            StretchTree stretchTree2 = tempoTemplateCard.LJIIIIZZ;
            if (stretchTree2 == null) {
                c1869500ydlLIZ = null;
            } else {
                Map<String, Object> mapEmptyMap = updateRequestData.LIZIZ;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                c1869500ydlLIZ = new StretchTreeBuilder(mapEmptyMap, tempoTemplateCard.LJI, updateRequestData.LIZ, tempoTemplateCard.LIZJ, stretchTree2, tempoTemplateCard.LIZLLL, tempoTemplateCard.LJFF, null, false, z, stretchTaskDispatcher, null).LIZ();
                if (c1869500ydlLIZ != null && (stretchTree = c1869500ydlLIZ.LIZ) != null) {
                    tempoTemplateCard.LJIIIIZZ = stretchTree;
                }
            }
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (c1869500ydlLIZ != null && (list = c1869500ydlLIZ.LIZLLL) != null) {
                if (updateRequestData.LIZLLL) {
                    updateSource = UpdateSource.JSB;
                } else {
                    updateSource = UpdateSource.UPDATE;
                }
                BuildVMTaskKt.LIZ(tempoTemplateCard, list, updateSource, tempoView, updateRequestData.LJFF);
            } else {
                InterfaceC1869520ydn interfaceC1869520ydn = updateRequestData.LJFF;
                if (interfaceC1869520ydn != null) {
                    interfaceC1869520ydn.LIZ(null);
                }
            }
            final long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            C1869400ydb.LIZ(tempoTemplateCard);
            final C1869500ydl c1869500ydl = c1869500ydlLIZ;
            ThreadUtils.Companion.LIZLLL(null, null, new Function1<String, Unit>() { // from class: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$updateImpl$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    Throwable th;
                    List<C1869690ye4> list2;
                    final long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                    Context context2 = context;
                    TempoTemplateCard tempoTemplateCard2 = tempoTemplateCard;
                    ConcurrentHashMap concurrentHashMapLIZLLL = BuildViewTreeTaskKt.LIZLLL(context2, tempoTemplateCard2, tempoTemplateCard2, tempoView.getNodeHolderMap(), null, tempoView, null, c1869500ydl, null, 320);
                    final long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                    LayoutTaskKt.LIZIZ(tempoTemplateCard, tempoView, null);
                    final long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                    C1869480ydj.LIZ(c1869320ydT, tempoView, concurrentHashMapLIZLLL, tempoTemplateCard);
                    final long jElapsedRealtime7 = SystemClock.elapsedRealtime();
                    final TempoTemplateCard tempoTemplateCard3 = tempoTemplateCard;
                    final long j = jElapsedRealtime;
                    final C1869440ydf c1869440ydf = updateRequestData;
                    final long j2 = jElapsedRealtime2;
                    final long j3 = jElapsedRealtime3;
                    C1869390yda.LIZ("TempoUpdate", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$updateImpl$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(tempoTemplateCard3.LIZJ.LJIIJJI);
                            sb.append(":waitDuration:");
                            sb.append(j - c1869440ydf.LJI);
                            sb.append(",stretchDuration:");
                            sb.append(j2 - j);
                            sb.append(",vmDuration:");
                            sb.append(j3 - j2);
                            sb.append(",totalDuration:");
                            sb.append(SystemClock.elapsedRealtime() - j);
                            sb.append(",buildView:");
                            sb.append(jElapsedRealtime5 - jElapsedRealtime4);
                            sb.append(",layout:");
                            sb.append(jElapsedRealtime6 - jElapsedRealtime5);
                            sb.append(",applyView:");
                            sb.append(jElapsedRealtime7 - jElapsedRealtime6);
                            return StringBuilderCache.release(sb);
                        }
                    });
                    Function2<List<C1869690ye4>, Throwable, Unit> function22 = function2;
                    if (function22 != null) {
                        C1869500ydl c1869500ydl2 = c1869500ydl;
                        if (c1869500ydl2 != null) {
                            list2 = c1869500ydl2.LIZLLL;
                            th = null;
                        } else {
                            th = null;
                            list2 = null;
                        }
                        function22.invoke(list2, th);
                    }
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
