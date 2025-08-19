package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper", f = "IMSecuritySchemeHelper.kt", i = {0, 0, 0}, l = {54}, m = "openSchemeBatch", n = {"schemeList", "listener", "rMap"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes44.dex */
public final class IMSecuritySchemeHelper$openSchemeBatch$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IMSecuritySchemeHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSecuritySchemeHelper$openSchemeBatch$1(IMSecuritySchemeHelper iMSecuritySchemeHelper, Continuation<? super IMSecuritySchemeHelper$openSchemeBatch$1> continuation) {
        super(continuation);
        this.this$0 = iMSecuritySchemeHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
