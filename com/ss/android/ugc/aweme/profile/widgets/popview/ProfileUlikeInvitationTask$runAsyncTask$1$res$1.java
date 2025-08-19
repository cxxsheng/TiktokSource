package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.C0G0N;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.BeautyMeAccountRequestApi;
import com.ss.android.ugc.aweme.profile.model.PublishPageServerConfigResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask$runAsyncTask$1$res$1", f = "ProfileUlikeInvitationRegistry.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ProfileUlikeInvitationTask$runAsyncTask$1$res$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublishPageServerConfigResponse>, Object> {
    public int label;

    public ProfileUlikeInvitationTask$runAsyncTask$1$res$1(Continuation<? super ProfileUlikeInvitationTask$runAsyncTask$1$res$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileUlikeInvitationTask$runAsyncTask$1$res$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PublishPageServerConfigResponse> continuation) {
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
                Deferred<PublishPageServerConfigResponse> config = ((BeautyMeAccountRequestApi) C0G0N.LIZIZ.create(BeautyMeAccountRequestApi.class)).getConfig("profile", "image.list.publish");
                this.label = 1;
                obj = config.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (PublishPageServerConfigResponse) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.wid.pop1.ProfileUlikeInvitationTask$runAsyncTask$1$res$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
