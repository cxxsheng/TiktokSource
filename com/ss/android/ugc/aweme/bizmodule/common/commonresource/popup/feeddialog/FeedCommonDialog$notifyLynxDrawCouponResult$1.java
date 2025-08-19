package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.FeedCommonDialog$notifyLynxDrawCouponResult$1", f = "FeedCommonDialog.kt", i = {}, l = {417}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FeedCommonDialog$notifyLynxDrawCouponResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dawCouponInfoStr;
    public final /* synthetic */ boolean $success;
    public final /* synthetic */ Long $ticketId;
    public int label;
    public final /* synthetic */ FeedCommonDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCommonDialog$notifyLynxDrawCouponResult$1(FeedCommonDialog feedCommonDialog, boolean z, Long l, String str, Continuation<? super FeedCommonDialog$notifyLynxDrawCouponResult$1> continuation) {
        super(2, continuation);
        this.this$0 = feedCommonDialog;
        this.$success = z;
        this.$ticketId = l;
        this.$dawCouponInfoStr = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedCommonDialog$notifyLynxDrawCouponResult$1(this.this$0, this.$success, this.$ticketId, this.$dawCouponInfoStr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            CompletableDeferred<Boolean> completableDeferred = this.this$0.LJIILJJIL;
            if (completableDeferred != null) {
                this.label = 1;
                if (completableDeferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        FeedCommonDialog feedCommonDialog = this.this$0;
        MapModeKtxKt.runOnUiThread(feedCommonDialog, 0L, new FeedCommonDialog$notifyLynxDrawCouponResult$notifyOnMainThread$1(feedCommonDialog, this.$success, this.$ticketId, this.$dawCouponInfoStr));
        return Unit.INSTANCE;
    }
}
