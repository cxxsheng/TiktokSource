package com.ss.android.ugc.aweme.xray.frame.upload;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xray.frame.upload.FrameZipUtils", f = "FrameZipUtils.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "zipFrameLocalBachDirFile", n = {}, s = {})
/* loaded from: classes11.dex */
public final class FrameZipUtils$zipFrameLocalBachDirFile$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FrameZipUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameZipUtils$zipFrameLocalBachDirFile$1(FrameZipUtils frameZipUtils, Continuation<? super FrameZipUtils$zipFrameLocalBachDirFile$1> continuation) {
        super(continuation);
        this.this$0 = frameZipUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
