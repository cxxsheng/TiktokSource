package com.bytedance.ies.ui_for_d.view.publish;

import X.C2186281Aad;
import X.C2186611AbA;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ui_for_d.view.customView.NaviRenderView;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment$startRecordVideo$1$onDone$1", f = "ProfileNaviPublishFragment.kt", i = {}, l = {461}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class ProfileNaviPublishFragment$startRecordVideo$1$onDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ProfileNaviPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileNaviPublishFragment$startRecordVideo$1$onDone$1(ProfileNaviPublishFragment profileNaviPublishFragment, Continuation<? super ProfileNaviPublishFragment$startRecordVideo$1$onDone$1> continuation) {
        super(2, continuation);
        this.this$0 = profileNaviPublishFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileNaviPublishFragment$startRecordVideo$1$onDone$1(this.this$0, continuation);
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
            this.label = 1;
            if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        NaviRenderView naviRenderView = (NaviRenderView) this.this$0._$_findCachedViewById(R.id.u7e);
        if (naviRenderView != null) {
            ProfileNaviPublishFragment profileNaviPublishFragment = this.this$0;
            if (naviRenderView.f7816m) {
                profileNaviPublishFragment.getClass();
                C2186281Aad.LIZ("停止录制");
                ((NaviRenderView) profileNaviPublishFragment._$_findCachedViewById(R.id.u7e)).LJIIJ(new C2186611AbA(profileNaviPublishFragment));
            }
        }
        return Unit.INSTANCE;
    }
}
