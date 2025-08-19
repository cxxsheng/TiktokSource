package com.ss.android.ugc.aweme.checkpoint;

import X.C2268221DjV;
import X.C2317371Fga;
import X.C756630TfO;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onComplete$1", f = "CheckPointServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity$inlined;
    public final /* synthetic */ AwemeDraft $draft$inlined;
    public final /* synthetic */ boolean $fromOriginTextOffline$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ boolean $withToast$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, AwemeDraft awemeDraft, boolean z, boolean z2, Activity activity) {
        super(2, continuation);
        this.$it = obj;
        this.$draft$inlined = awemeDraft;
        this.$fromOriginTextOffline$inlined = z;
        this.$withToast$inlined = z2;
        this.$activity$inlined = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$draft$inlined, this.$fromOriginTextOffline$inlined, this.$withToast$inlined, this.$activity$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if ("hotsoon_history_draft".equals(this.$draft$inlined.LJLZ())) {
                ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZJ(this.$draft$inlined.LJJIII());
            }
            if (!this.$fromOriginTextOffline$inlined && this.$withToast$inlined && !C2317371Fga.LJIJI.isTeenModeOn()) {
                Activity activity = this.$activity$inlined;
                CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f117741));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
