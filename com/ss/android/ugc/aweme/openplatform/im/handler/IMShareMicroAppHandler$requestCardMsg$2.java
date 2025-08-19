package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LHN;
import X.C0LIN;
import X.C544780LIb;
import X.C544790LIc;
import X.C544840LIh;
import com.ss.android.ugc.aweme.openplatform.network.ContactsApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler$requestCardMsg$2", f = "IMShareMicroAppHandler.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IMShareMicroAppHandler$requestCardMsg$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C544790LIc>, Object> {
    public final /* synthetic */ C0LHN $request;
    public int label;
    public final /* synthetic */ IMShareMicroAppHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMicroAppHandler$requestCardMsg$2(C0LHN c0lhn, IMShareMicroAppHandler iMShareMicroAppHandler, Continuation<? super IMShareMicroAppHandler$requestCardMsg$2> continuation) {
        super(2, continuation);
        this.$request = c0lhn;
        this.this$0 = iMShareMicroAppHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMShareMicroAppHandler$requestCardMsg$2(this.$request, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C544790LIc> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ContactsApi.LIZ.getClass();
            ContactsApi contactsApiLIZ = C0LIN.LIZ();
            String str6 = this.$request.LIZIZ;
            C544780LIb c544780LIbLJIILIIL = this.this$0.LJIILIIL();
            String str7 = null;
            if (c544780LIbLJIILIIL != null) {
                str = c544780LIbLJIILIIL.LIZ;
            } else {
                str = null;
            }
            C544780LIb c544780LIbLJIILIIL2 = this.this$0.LJIILIIL();
            if (c544780LIbLJIILIIL2 != null) {
                str2 = c544780LIbLJIILIIL2.LIZIZ;
            } else {
                str2 = null;
            }
            C544780LIb c544780LIbLJIILIIL3 = this.this$0.LJIILIIL();
            if (c544780LIbLJIILIIL3 != null) {
                str3 = c544780LIbLJIILIIL3.LJ;
            } else {
                str3 = null;
            }
            C544780LIb c544780LIbLJIILIIL4 = this.this$0.LJIILIIL();
            if (c544780LIbLJIILIIL4 != null) {
                str4 = c544780LIbLJIILIIL4.LIZJ;
            } else {
                str4 = null;
            }
            C544780LIb c544780LIbLJIILIIL5 = this.this$0.LJIILIIL();
            if (c544780LIbLJIILIIL5 != null) {
                str5 = c544780LIbLJIILIIL5.LIZLLL;
            } else {
                str5 = null;
            }
            C544780LIb c544780LIbLJIILIIL6 = this.this$0.LJIILIIL();
            if (c544780LIbLJIILIIL6 != null) {
                str7 = c544780LIbLJIILIIL6.LJFF;
            }
            C544840LIh c544840LIh = new C544840LIh(str6, str, str2, str3, str4, str5, str7);
            this.label = 1;
            obj = contactsApiLIZ.getImAppletCard(c544840LIh, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
