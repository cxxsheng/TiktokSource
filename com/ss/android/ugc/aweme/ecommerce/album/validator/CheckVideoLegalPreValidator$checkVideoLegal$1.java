package com.ss.android.ugc.aweme.ecommerce.album.validator;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator", f = "CheckVideoLegalPreValidator.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "checkVideoLegal", n = {"activity", "visible"}, s = {"L$0", "Z$0"})
/* loaded from: classes6.dex */
public final class CheckVideoLegalPreValidator$checkVideoLegal$1 extends ContinuationImpl {
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CheckVideoLegalPreValidator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckVideoLegalPreValidator$checkVideoLegal$1(CheckVideoLegalPreValidator checkVideoLegalPreValidator, Continuation<? super CheckVideoLegalPreValidator$checkVideoLegal$1> continuation) {
        super(continuation);
        this.this$0 = checkVideoLegalPreValidator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, 0L, null, false, this);
    }
}
