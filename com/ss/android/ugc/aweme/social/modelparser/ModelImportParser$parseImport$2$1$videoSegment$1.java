package com.ss.android.ugc.aweme.social.modelparser;

import X.C0QXG;
import X.C1G59;
import X.C418110GKw;
import X.C702820Ran;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS135S0400000_16;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.ModelImportParser$parseImport$2$1$videoSegment$1", f = "ModelImportParser.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ModelImportParser$parseImport$2$1$videoSegment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<VideoSegment>>, Object> {
    public final /* synthetic */ ArrayList<MediaModel> $mediaModelList;
    public final /* synthetic */ MaterialProcessPipeline $pipeline;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C702820Ran this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelImportParser$parseImport$2$1$videoSegment$1(MaterialProcessPipeline materialProcessPipeline, C702820Ran c702820Ran, ArrayList<MediaModel> arrayList, Continuation<? super ModelImportParser$parseImport$2$1$videoSegment$1> continuation) {
        super(2, continuation);
        this.$pipeline = materialProcessPipeline;
        this.this$0 = c702820Ran;
        this.$mediaModelList = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelImportParser$parseImport$2$1$videoSegment$1(this.$pipeline, this.this$0, this.$mediaModelList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<VideoSegment>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MaterialProcessPipeline materialProcessPipeline = this.$pipeline;
            C702820Ran c702820Ran = this.this$0;
            ArrayList<MediaModel> arrayList = this.$mediaModelList;
            this.L$0 = materialProcessPipeline;
            this.L$1 = c702820Ran;
            this.L$2 = arrayList;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            ALambdaS135S0400000_16 aLambdaS135S0400000_16 = new ALambdaS135S0400000_16(c702820Ran, (C702820Ran) materialProcessPipeline, (MaterialProcessPipeline) arrayList, (ArrayList<MediaModel>) safeContinuation, (Continuation<? super ArrayList<VideoSegment>>) 2);
            materialProcessPipeline.getClass();
            if (materialProcessPipeline.LJ != null) {
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MaterialProcessPipeline ");
                sb.append("double wait");
                C1G59.LJI(c418110GKw, StringBuilderCache.release(sb));
            }
            materialProcessPipeline.LJ = new C0QXG(aLambdaS135S0400000_16);
            materialProcessPipeline.LJIIJ();
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
