package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationUgcLoraHelper", f = "AICreationUgcLoraHelper.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4}, l = {MotionEventCompat.AXIS_GENERIC_6, IMOptSubThreadExperiment.ALL_OPEN, 81, 82, 95}, m = "saveCustomCover", n = {"this", "context", "effectCoverUrlList", "loraModelUrlList", "avatarUrlList", "draftBackgroundBitmap", "draftCoverSaveFile", "queueCoverSaveFile", "this", "context", "draftBackgroundBitmap", "draftCoverSaveFile", "queueCoverSaveFile", "this", "draftBackgroundBitmap", "draftCoverSaveFile", "queueCoverSaveFile", "avatarBitmap", "draftBackgroundBitmap", "draftCoverSaveFile", "queueCoverSaveFile"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
/* loaded from: classes24.dex */
public final class AICreationUgcLoraHelper$saveCustomCover$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AICreationUgcLoraHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationUgcLoraHelper$saveCustomCover$1(AICreationUgcLoraHelper aICreationUgcLoraHelper, Continuation<? super AICreationUgcLoraHelper$saveCustomCover$1> continuation) {
        super(continuation);
        this.this$0 = aICreationUgcLoraHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, null, this);
    }
}
