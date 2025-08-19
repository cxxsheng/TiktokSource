package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.converter;

import X.C1842140xvd;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.converter.SecUid2IMMemberConverter", f = "SecUid2IMMemberConverter.kt", i = {0}, l = {MotionEventCompat.AXIS_LTRIGGER}, m = "convert", n = {"src"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class SecUid2IMMemberConverter$convert$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1842140xvd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecUid2IMMemberConverter$convert$1(C1842140xvd c1842140xvd, Continuation<? super SecUid2IMMemberConverter$convert$1> continuation) {
        super(continuation);
        this.this$0 = c1842140xvd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
