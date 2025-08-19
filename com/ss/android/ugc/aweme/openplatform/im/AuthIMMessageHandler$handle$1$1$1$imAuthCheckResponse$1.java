package com.ss.android.ugc.aweme.openplatform.im;

import X.C0LIN;
import X.C0LK7;
import X.C535900KtF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1", f = "AuthIMMessageHandler.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LK7>, Object> {
    public int label;
    public final /* synthetic */ AuthIMMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1(AuthIMMessageHandler authIMMessageHandler, Continuation<? super AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = authIMMessageHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LK7> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContactsApi.LIZ.getClass();
            ContactsApi contactsApiLIZ = C0LIN.LIZ();
            String str = (String) this.this$0.LIZJ.getValue();
            AuthIMMessageHandler authIMMessageHandler = this.this$0;
            String str2 = authIMMessageHandler.LIZLLL;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = authIMMessageHandler.LIZ.LJ;
            String str4 = (String) authIMMessageHandler.LJIIJ.getValue();
            this.label = 1;
            Object objImAuthCheck = contactsApiLIZ.imAuthCheck(str, str2, "im.direct_message.bind", str3, str4, this);
            if (objImAuthCheck == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objImAuthCheck;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.i.AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("AuthIMMessageHandler", e);
            C0LK7 c0lk7 = new C0LK7();
            c0lk7.LIZ = 20001;
            c0lk7.LIZIZ = "Unknown";
            return c0lk7;
        }
    }
}
