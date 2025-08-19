package com.ss.android.ugc.aweme.compliance.protection.parentalplatform;

import O.O;
import X.C819590Vyk;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.ChildDynamicPassword;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager$getDynamicPassword$1", f = "ParentalPlatformManager.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ParentalPlatformManager$getDynamicPassword$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ ListenableFuture<ChildDynamicPassword> $future;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentalPlatformManager$getDynamicPassword$1(ListenableFuture<ChildDynamicPassword> listenableFuture, Context context, Continuation<? super ParentalPlatformManager$getDynamicPassword$1> continuation) {
        super(2, continuation);
        this.$future = listenableFuture;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ParentalPlatformManager$getDynamicPassword$1(this.$future, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ListenableFuture<ChildDynamicPassword> listenableFuture = this.$future;
                this.label = 1;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                Futures.LIZ(listenableFuture, new FutureCallback<Object>() { // from class: X.0209
                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onSuccess(Object obj2) {
                        if (obj2 != null) {
                            Continuation<Object> continuation = safeContinuation;
                            Result.m1866constructorimpl(obj2);
                            continuation.resumeWith(obj2);
                        }
                    }

                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Continuation<Object> continuation = safeContinuation;
                        Object objCreateFailure = ResultKt.createFailure(t2);
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation.resumeWith(objCreateFailure);
                    }
                });
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = ((ChildDynamicPassword) obj).a;
            CrashlyticsWrapper.log("ParentalPlatformManager", O.C("get dynamic password success ", str));
            ParentalPlatformManager parentalPlatformManager = ParentalPlatformManager.LIZ;
            Context context = this.$context;
            Intrinsics.checkNotNull(str);
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(String.valueOf(context.getString(R.string.__res_0x7f1126fd)));
            builder.setMessage(String.valueOf(str));
            builder.setPositiveButton(R.string.__res_0x7f111e60, new DialogInterface.OnClickListener() { // from class: X.0Vrt
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                }
            });
            builder.show();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.par9.ParentalPlatformManager$getDynamicPassword$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            C819590Vyk.LJ(this.$context, e);
        }
        return Unit.INSTANCE;
    }
}
