package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import androidx.core.view.MotionEventCompat;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader", f = "AIGCUgcFusionToolsImageUploader.kt", i = {0, 1}, l = {MotionEventCompat.AXIS_GENERIC_4, MotionEventCompat.AXIS_GENERIC_14}, m = "upload", n = {AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsImageUploader$upload$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsImageUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsImageUploader$upload$1(AIGCUgcFusionToolsImageUploader aIGCUgcFusionToolsImageUploader, Continuation<? super AIGCUgcFusionToolsImageUploader$upload$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsImageUploader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
