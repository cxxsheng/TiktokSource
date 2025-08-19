package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide;

import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$autoNext$1", f = "FullScreenPlayerUserGuidePresenter.kt", i = {}, l = {295, 296}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullScreenPlayerUserGuidePresenter$autoNext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FullScreenPlayerUserGuidePresenter.GuideType $nextType;
    public int label;
    public final /* synthetic */ FullScreenPlayerUserGuidePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenPlayerUserGuidePresenter$autoNext$1(FullScreenPlayerUserGuidePresenter.GuideType guideType, FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter, Continuation<? super FullScreenPlayerUserGuidePresenter$autoNext$1> continuation) {
        super(2, continuation);
        this.$nextType = guideType;
        this.this$0 = fullScreenPlayerUserGuidePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullScreenPlayerUserGuidePresenter$autoNext$1(this.$nextType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$autoNext$1$1", f = "FullScreenPlayerUserGuidePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$autoNext$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FullScreenPlayerUserGuidePresenter.GuideType $nextType;
        public int label;
        public final /* synthetic */ FullScreenPlayerUserGuidePresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullScreenPlayerUserGuidePresenter.GuideType guideType, FullScreenPlayerUserGuidePresenter fullScreenPlayerUserGuidePresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$nextType = guideType;
            this.this$0 = fullScreenPlayerUserGuidePresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$nextType, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                if (r0 != 0) goto L3d
                kotlin.ResultKt.throwOnFailure(r5)
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$GuideType r2 = r4.$nextType
                r1 = 0
                if (r2 != 0) goto L17
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r0 = r4.this$0
                r0.B0(r1)
            L14:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L17:
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$GuideType r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter.GuideType.DOUBLE_TAP
                if (r2 != r0) goto L2c
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r0 = r4.this$0
                r0.getClass()
                boolean r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter.v0()
                if (r0 != 0) goto L2c
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r0 = r4.this$0
                r0.B0(r1)
                goto L14
            L2c:
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r3 = r4.this$0
                com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$GuideType r2 = r4.$nextType
                android.view.View r1 = r3.getView()
                X.0WvE r0 = new X.0WvE
                r0.<init>(r3, r2)
                t.TimonTransmit.android_view_View_postOnAnimation(r1, r0)
                goto L14
            L3d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$autoNext$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$nextType, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
