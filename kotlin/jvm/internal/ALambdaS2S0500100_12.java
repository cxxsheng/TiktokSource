package kotlin.jvm.internal;

import X.C0SDQ;
import X.C0THS;
import X.C23533093w;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.publish.AbsSaveTask;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S0500100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0500100_12 aLambdaS2S0500100_12, Object obj) {
        Long lValueOf;
        int iIntValue = ((Number) obj).intValue();
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[7];
        TraceLog traceLog = (TraceLog) aLambdaS2S0500100_12.l3;
        String strLIZ = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("useTime", Long.valueOf(System.currentTimeMillis() - aLambdaS2S0500100_12.j5));
        pairArr[2] = TuplesKt.to("oldSize", Integer.valueOf(((List) aLambdaS2S0500100_12.l1).size()));
        pairArr[3] = TuplesKt.to("newSize", Integer.valueOf(((List) aLambdaS2S0500100_12.l0).size()));
        TraceLog traceLog2 = (TraceLog) aLambdaS2S0500100_12.l3;
        if (traceLog2 != null) {
            strLIZ = traceLog2.LIZ();
        }
        pairArr[4] = TuplesKt.to("callPath", strLIZ);
        pairArr[5] = TuplesKt.to("mMaxScheduledGeneration", Integer.valueOf(iIntValue));
        pairArr[6] = TuplesKt.to("hashCode", Integer.toHexString(((RipsSessionListAdapter) aLambdaS2S0500100_12.l4).hashCode()));
        IMLog2.LJIIJ(iMModuleTag, "RipsSessionListAdapter_updateAllDataByDiff all diff get failed", MapsKt__MapsKt.mapOf(pairArr));
        ((RipsSessionListAdapter) aLambdaS2S0500100_12.l4).setData((List) aLambdaS2S0500100_12.l0);
        Function0 function0 = (Function0) aLambdaS2S0500100_12.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0500100_12 aLambdaS2S0500100_12, Object obj) {
        List syntheticResults = (List) obj;
        Intrinsics.checkNotNullParameter(syntheticResults, "syntheticResults");
        if (((VideoPublishEditModel) aLambdaS2S0500100_12.l1).getSaveLocalModel().getStartDownloadTime() == null) {
            ((VideoPublishEditModel) aLambdaS2S0500100_12.l1).getSaveLocalModel().setStartDownloadTime(Long.valueOf(((AbsSaveTask) aLambdaS2S0500100_12.l4).f11930m.LIZIZ));
        }
        SaveLocalModel saveLocalModel = ((VideoPublishEditModel) aLambdaS2S0500100_12.l1).getSaveLocalModel();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long startDownloadTime = ((VideoPublishEditModel) aLambdaS2S0500100_12.l1).getSaveLocalModel().getStartDownloadTime();
        Intrinsics.checkNotNull(startDownloadTime);
        saveLocalModel.setCompileDuration(String.valueOf(jCurrentTimeMillis - startDownloadTime.longValue()));
        C23533093w.LIZ(((VideoPublishEditModel) aLambdaS2S0500100_12.l1).getImageAlbumData().getImageAlbumItems().size(), System.currentTimeMillis() - aLambdaS2S0500100_12.j5, "images_save_local");
        C0THS c0ths = C0THS.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all compile success cost = ");
        sb.append(System.currentTimeMillis() - aLambdaS2S0500100_12.j5);
        String strRelease = StringBuilderCache.release(sb);
        c0ths.getClass();
        C0THS.LJIIL("images_save_local", strRelease);
        ((AbsSaveTask) aLambdaS2S0500100_12.l4).LJIJ((VEImagePublishEditPresenter) aLambdaS2S0500100_12.l2);
        if (!((AtomicBoolean) aLambdaS2S0500100_12.l3).getAndSet(true)) {
            if (syntheticResults.isEmpty()) {
                Continuation continuation = (Continuation) aLambdaS2S0500100_12.l0;
                Object objCreateFailure = ResultKt.createFailure(new RuntimeException("Image synthetic returns null"));
                Result.m1866constructorimpl(objCreateFailure);
                continuation.resumeWith(objCreateFailure);
            } else {
                Continuation continuation2 = (Continuation) aLambdaS2S0500100_12.l0;
                Result.m1866constructorimpl(syntheticResults);
                continuation2.resumeWith(syntheticResults);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S0500100_12) (LINE:117637127) kotlin.jvm.internal.ALambdaS2S0500100_12.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S0500100_12(TraceLog traceLog, TraceLog traceLog2, long j, List<? extends Object> list, List<? extends Object> list2, RipsSessionListAdapter ripsSessionListAdapter, Function0<Unit> function0) {
        Object obj;
        super(1);
        this.$t = function0;
        this.l3 = traceLog;
        this.j5 = traceLog2;
        this.l1 = obj;
        this.l0 = list;
        this.l4 = list2;
        this.l2 = ripsSessionListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS2S0500100_12) (LINE:117702665) kotlin.jvm.internal.ALambdaS2S0500100_12.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS2S0500100_12(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, AbsSaveTask absSaveTask, long j, VEImagePublishEditPresenter vEImagePublishEditPresenter, AtomicBoolean atomicBoolean, Continuation<? super List<C0SDQ>> continuation) {
        Object obj;
        super(1);
        this.$t = continuation;
        this.l1 = videoPublishEditModel;
        this.l4 = videoPublishEditModel2;
        this.j5 = absSaveTask;
        this.l2 = obj;
        this.l3 = vEImagePublishEditPresenter;
        this.l0 = atomicBoolean;
    }
}
