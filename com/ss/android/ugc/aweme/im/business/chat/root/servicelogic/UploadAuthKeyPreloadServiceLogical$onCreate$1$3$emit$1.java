package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UploadAuthKeyPreloadServiceLogical$onCreate$1$3", f = "UploadAuthKeyPreloadServiceLogical.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UploadAuthKeyPreloadServiceLogical.AnonymousClass1.AnonymousClass3<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1(UploadAuthKeyPreloadServiceLogical.AnonymousClass1.AnonymousClass3<? super T> anonymousClass3, Continuation<? super UploadAuthKeyPreloadServiceLogical$onCreate$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(false, this);
    }
}
