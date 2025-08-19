package com.bytedance.ies.ugc.aweme.smartverify;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.smartverify.VerifyBusiness", f = "VerifyBusiness.kt", i = {0, 0}, l = {68}, m = "performVerify", n = {"this", Scene.SCENE_SERVICE}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class VerifyBusiness$performVerify$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VerifyBusiness this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerifyBusiness$performVerify$1(VerifyBusiness verifyBusiness, Continuation<? super VerifyBusiness$performVerify$1> continuation) {
        super(continuation);
        this.this$0 = verifyBusiness;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
