package com.ss.android.ugc.aweme.feed.vr.detail;

import X.C0X5J;
import X.C112J;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.vr.detail.guide.VRDetailHeadPoseGuideTrigger;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.vr.detail.VRDetailFragment$tryShowHeadPoseGuide$1$1$1", f = "VRDetailFragment.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VRDetailFragment$tryShowHeadPoseGuide$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $act;
    public final /* synthetic */ int $delayTime;
    public final /* synthetic */ C112J $popViewContext;
    public int label;
    public final /* synthetic */ VRDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VRDetailFragment$tryShowHeadPoseGuide$1$1$1(FragmentActivity fragmentActivity, VRDetailFragment vRDetailFragment, int i, C112J c112j, Continuation<? super VRDetailFragment$tryShowHeadPoseGuide$1$1$1> continuation) {
        super(2, continuation);
        this.$act = fragmentActivity;
        this.this$0 = vRDetailFragment;
        this.$delayTime = i;
        this.$popViewContext = c112j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VRDetailFragment$tryShowHeadPoseGuide$1$1$1(this.$act, this.this$0, this.$delayTime, this.$popViewContext, continuation);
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
            Lifecycle lifecycle = this.$act.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$delayTime, this.$act, this.$popViewContext, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.LIZ(lifecycle, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.vr.detail.VRDetailFragment$tryShowHeadPoseGuide$1$1$1$1", f = "VRDetailFragment.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.vr.detail.VRDetailFragment$tryShowHeadPoseGuide$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $act;
        public final /* synthetic */ int $delayTime;
        public final /* synthetic */ C112J $popViewContext;
        public int label;
        public final /* synthetic */ VRDetailFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VRDetailFragment vRDetailFragment, int i, FragmentActivity fragmentActivity, C112J c112j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = vRDetailFragment;
            this.$delayTime = i;
            this.$act = fragmentActivity;
            this.$popViewContext = c112j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$delayTime, this.$act, this.$popViewContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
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
                Keva keva = C0X5J.b;
                if (C0X5J.b.getInt("head_pose_guide_show_times", 0) >= 1 && (job = this.this$0.g) != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                long j = this.$delayTime * 1000;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PopViewManager.LJIIIIZZ(this.$act, new String[]{"VRDetailHeadPoseGuideTrigger"}, new ALambdaS844S0100000_13(this.this$0, 277));
            PopViewManager.LJIIJJI(this.$popViewContext, VRDetailHeadPoseGuideTrigger.LIZ);
            return Unit.INSTANCE;
        }
    }
}
