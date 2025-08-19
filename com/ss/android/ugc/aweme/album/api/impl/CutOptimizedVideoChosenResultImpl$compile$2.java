package com.ss.android.ugc.aweme.album.api.impl;

import X.C1ANJ;
import X.C1ANK;
import X.C1G59;
import X.C433190Gry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.api.impl.CutOptimizedVideoChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.vesdk.VEListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.CutOptimizedVideoChosenResultImpl$compile$2", f = "CutOptimizedVideoChosenResultImpl.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class CutOptimizedVideoChosenResultImpl$compile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ long $calculateFpsCostTime;
    public final /* synthetic */ CutOptimizedCompressVideoHelper $compressor;
    public final /* synthetic */ int $fps;
    public final /* synthetic */ String $outputPath;
    public final /* synthetic */ VideoSegment $videoSegment;
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ CutOptimizedVideoChosenResultImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutOptimizedVideoChosenResultImpl$compile$2(VideoSegment videoSegment, String str, int i, CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper, CutOptimizedVideoChosenResultImpl cutOptimizedVideoChosenResultImpl, long j, Continuation<? super CutOptimizedVideoChosenResultImpl$compile$2> continuation) {
        super(2, continuation);
        this.$videoSegment = videoSegment;
        this.$outputPath = str;
        this.$fps = i;
        this.$compressor = cutOptimizedCompressVideoHelper;
        this.this$0 = cutOptimizedVideoChosenResultImpl;
        this.$calculateFpsCostTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutOptimizedVideoChosenResultImpl$compile$2(this.$videoSegment, this.$outputPath, this.$fps, this.$compressor, this.this$0, this.$calculateFpsCostTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            final VideoSegment videoSegment = this.$videoSegment;
            String str = this.$outputPath;
            int i2 = this.$fps;
            CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = this.$compressor;
            final CutOptimizedVideoChosenResultImpl cutOptimizedVideoChosenResultImpl = this.this$0;
            final long j = this.$calculateFpsCostTime;
            this.L$0 = videoSegment;
            this.L$1 = str;
            this.L$2 = cutOptimizedCompressVideoHelper;
            this.L$3 = cutOptimizedVideoChosenResultImpl;
            this.I$0 = i2;
            this.J$0 = j;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final C1ANJ c1anjLIZ = C1ANK.LIZ(i2, str, CollectionsKt__CollectionsJVMKt.listOf(videoSegment));
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start: video compile ");
            sb.append(videoSegment.LJI(false));
            C1G59.LJIILJJIL(c433190Gry, "VECompile", StringBuilderCache.release(sb));
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            cutOptimizedCompressVideoHelper.LIZIZ(CollectionsKt__CollectionsKt.mutableListOf(videoSegment.LJI(false)), c1anjLIZ, new VEListener.VEEditorCompileListener() { // from class: X.0RXp
                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileDone() {
                    CutOptimizedVideoChosenResultImpl.LJII(cutOptimizedVideoChosenResultImpl, 0, j, System.currentTimeMillis() - jCurrentTimeMillis, c1anjLIZ);
                    C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("end: video compile success ");
                    sb2.append(videoSegment.LJI(false));
                    C1G59.LJIILJJIL(c433190Gry2, "VECompile", StringBuilderCache.release(sb2));
                    Continuation<Boolean> continuation = safeContinuation;
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileProgress(float f) {
                    Ref.FloatRef floatRef2 = floatRef;
                    if (f - floatRef2.element >= 0.1d) {
                        floatRef2.element = f;
                        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("progress: video compile ");
                        sb2.append(videoSegment.LJI(false));
                        sb2.append(" is ");
                        sb2.append(f);
                        C1G59.LJIILJJIL(c433190Gry2, "VECompile", StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileError(int i3, int i4, float f, String str2) {
                    CutOptimizedVideoChosenResultImpl.LJII(cutOptimizedVideoChosenResultImpl, 1, j, System.currentTimeMillis() - jCurrentTimeMillis, c1anjLIZ);
                    C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("end: video compile is error ");
                    sb2.append(videoSegment.LJI(false));
                    sb2.append(' ');
                    sb2.append(i3);
                    sb2.append(' ');
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    C1G59.LJII(c433190Gry2, "VECompile", StringBuilderCache.release(sb2));
                    Continuation<Boolean> continuation = safeContinuation;
                    Boolean bool = Boolean.FALSE;
                    Result.m1866constructorimpl(bool);
                    continuation.resumeWith(bool);
                }
            });
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return orThrow;
    }
}
