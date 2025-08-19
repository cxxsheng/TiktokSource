package com.ss.android.ugc.aweme.mid;

import android.app.Application;
import android.content.Context;
import android.view.View;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.redirect.data.RedirectException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mid.JxAppBottomView$bind$1$finalSchema$1", f = "JxAppBottomView.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class JxAppBottomView$bind$1$finalSchema$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $schema;
    public int label;
    public final /* synthetic */ JxAppBottomView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JxAppBottomView$bind$1$finalSchema$1(JxAppBottomView jxAppBottomView, String str, Continuation<? super JxAppBottomView$bind$1$finalSchema$1> continuation) {
        super(2, continuation);
        this.this$0 = jxAppBottomView;
        this.$schema = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JxAppBottomView$bind$1$finalSchema$1(this.this$0, this.$schema, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context context;
        Context applicationContext;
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
            JxAppBottomView jxAppBottomView = this.this$0;
            String str = this.$schema;
            this.label = 1;
            jxAppBottomView.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            View view = jxAppBottomView.q;
            if (view != null && (context = view.getContext()) != null && (applicationContext = context.getApplicationContext()) != null && (applicationContext instanceof Application)) {
                AnnieX.INSTANCE.getClass();
                if (!Boxing.boxBoolean(AnnieX.LJFF((Application) applicationContext).redirect(str, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0LQJ
                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onSuccess(String finalSchema) {
                        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                        Continuation<String> continuation = safeContinuation;
                        Result.m1866constructorimpl(finalSchema);
                        continuation.resumeWith(finalSchema);
                    }

                    @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                    public final void onFail(int i2, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Continuation<String> continuation = safeContinuation;
                        Object objCreateFailure = ResultKt.createFailure(new RedirectException(i2, msg, null));
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation.resumeWith(objCreateFailure);
                    }
                })).booleanValue()) {
                    Object objCreateFailure = ResultKt.createFailure(new RedirectException(-1, "", null));
                    Result.m1866constructorimpl(objCreateFailure);
                    safeContinuation.resumeWith(objCreateFailure);
                }
            } else {
                Object objCreateFailure2 = ResultKt.createFailure(new RedirectException(-1, "Invalid context", null));
                Result.m1866constructorimpl(objCreateFailure2);
                safeContinuation.resumeWith(objCreateFailure2);
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
