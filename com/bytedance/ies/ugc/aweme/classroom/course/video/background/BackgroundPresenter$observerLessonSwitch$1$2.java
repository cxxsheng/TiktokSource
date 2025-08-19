package com.bytedance.ies.ugc.aweme.classroom.course.video.background;

import com.bytedance.ies.ugc.aweme.classroom.background.audio.BackgroundAudioManager;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.background.BackgroundPresenter$observerLessonSwitch$1$2", f = "BackgroundPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BackgroundPresenter$observerLessonSwitch$1$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BackgroundPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundPresenter$observerLessonSwitch$1$2(BackgroundPresenter backgroundPresenter, Continuation<? super BackgroundPresenter$observerLessonSwitch$1$2> continuation) {
        super(2, continuation);
        this.this$0 = backgroundPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BackgroundPresenter$observerLessonSwitch$1$2 backgroundPresenter$observerLessonSwitch$1$2 = new BackgroundPresenter$observerLessonSwitch$1$2(this.this$0, continuation);
        backgroundPresenter$observerLessonSwitch$1$2.L$0 = obj;
        return backgroundPresenter$observerLessonSwitch$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String videoModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            VideoInfo video = ((SwitchLesson) this.L$0).getNextLesson().getVideo();
            BackgroundAudioManager backgroundAudioManagerV0 = this.this$0.v0();
            if (video != null) {
                videoModel = video.getVideoModel();
            } else {
                videoModel = null;
            }
            BackgroundAudioManager.updateNotificationState$default(backgroundAudioManagerV0, videoModel, null, null, null, null, null, null, null, null, null, null, 2046, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
