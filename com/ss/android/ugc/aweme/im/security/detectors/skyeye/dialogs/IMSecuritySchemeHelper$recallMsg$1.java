package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper", f = "IMSecuritySchemeHelper.kt", i = {0}, l = {139}, m = "recallMsg", n = {"block"}, s = {"L$0"})
/* loaded from: classes44.dex */
public final class IMSecuritySchemeHelper$recallMsg$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMSecuritySchemeHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSecuritySchemeHelper$recallMsg$1(IMSecuritySchemeHelper iMSecuritySchemeHelper, Continuation<? super IMSecuritySchemeHelper$recallMsg$1> continuation) {
        super(continuation);
        this.this$0 = iMSecuritySchemeHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
