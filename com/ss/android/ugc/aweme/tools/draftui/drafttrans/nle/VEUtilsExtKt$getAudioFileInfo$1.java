package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import X.C758710Tik;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt", f = "VEUtilsExt.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "getAudioFileInfo", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VEUtilsExtKt$getAudioFileInfo$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public VEUtilsExtKt$getAudioFileInfo$1(Continuation<? super VEUtilsExtKt$getAudioFileInfo$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C758710Tik.LIZIZ(0L, null, this);
    }
}
