package com.ss.android.ugc.aweme.editSticker.text.bean;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean", f = "EffectTextBean.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "isNeedDownload", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EffectTextBean$isNeedDownload$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EffectTextBean this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextBean$isNeedDownload$1(EffectTextBean effectTextBean, Continuation<? super EffectTextBean$isNeedDownload$1> continuation) {
        super(continuation);
        this.this$0 = effectTextBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
