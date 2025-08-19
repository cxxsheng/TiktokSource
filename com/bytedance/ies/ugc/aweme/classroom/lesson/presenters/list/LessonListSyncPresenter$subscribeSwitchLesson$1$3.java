package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C845110Wyo;
import X.C845130Wyq;
import X.InterfaceC844280WxT;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonListScrollViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollTarget;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListSyncPresenter$subscribeSwitchLesson$1$3", f = "LessonListSyncPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class LessonListSyncPresenter$subscribeSwitchLesson$1$3 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C845130Wyq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListSyncPresenter$subscribeSwitchLesson$1$3(C845130Wyq c845130Wyq, Continuation<? super LessonListSyncPresenter$subscribeSwitchLesson$1$3> continuation) {
        super(2, continuation);
        this.this$0 = c845130Wyq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonListSyncPresenter$subscribeSwitchLesson$1$3 lessonListSyncPresenter$subscribeSwitchLesson$1$3 = new LessonListSyncPresenter$subscribeSwitchLesson$1$3(this.this$0, continuation);
        lessonListSyncPresenter$subscribeSwitchLesson$1$3.L$0 = obj;
        return lessonListSyncPresenter$subscribeSwitchLesson$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        LessonVideoPlayState lessonVideoPlayState;
        String uniqueId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLesson switchLesson = (SwitchLesson) this.L$0;
            List<InterfaceC844280WxT> data = v0().getData().getData();
            Iterator<InterfaceC844280WxT> it = data.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = -1;
                if (it.hasNext()) {
                    String uniqueId2 = it.next().getUniqueId();
                    LessonState preLesson = switchLesson.getPreLesson();
                    if (preLesson != null) {
                        uniqueId = preLesson.getUniqueId();
                    } else {
                        uniqueId = null;
                    }
                    if (Intrinsics.areEqual(uniqueId2, uniqueId)) {
                        break;
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            Iterator<InterfaceC844280WxT> it2 = data.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getUniqueId(), switchLesson.getNextLesson().getUniqueId())) {
                    i = i2;
                    break;
                }
                i2++;
            }
            if (!Intrinsics.areEqual(switchLesson.getPreLesson(), switchLesson.getNextLesson()) || i3 != i || i < 0) {
                LessonState preLesson2 = switchLesson.getPreLesson();
                if (i3 >= 0 && preLesson2 != null) {
                    v0().getData().LIZLLL(i3, preLesson2.copy(preLesson2.uniqueId, preLesson2.courseId, preLesson2.title, preLesson2.timeInfo, preLesson2.sequence, preLesson2.studyStatus, LessonVideoPlayState.NOT_PLAYED, preLesson2.parentCategory, preLesson2.video, preLesson2.history, preLesson2.teacherInfo, preLesson2.lessonStatus, preLesson2.trial, preLesson2.unitId, preLesson2.noteInfo, preLesson2.liveRoomSchema, preLesson2.lessonType));
                }
                LessonState nextLesson = switchLesson.getNextLesson();
                if (i >= 0) {
                    if (!C845110Wyo.LIZ(nextLesson)) {
                        lessonVideoPlayState = LessonVideoPlayState.PAUSE;
                    } else {
                        lessonVideoPlayState = LessonVideoPlayState.PLAY;
                    }
                    v0().getData().LIZLLL(i, nextLesson.copy(nextLesson.uniqueId, nextLesson.courseId, nextLesson.title, nextLesson.timeInfo, nextLesson.sequence, nextLesson.studyStatus, lessonVideoPlayState, nextLesson.parentCategory, nextLesson.video, nextLesson.history, nextLesson.teacherInfo, nextLesson.lessonStatus, nextLesson.trial, nextLesson.unitId, nextLesson.noteInfo, nextLesson.liveRoomSchema, nextLesson.lessonType));
                }
            }
            ((ClassroomLessonListScrollViewModel) this.this$0.u.getValue()).gl1(switchLesson.getNextLesson().getUniqueId(), this.this$0.o.getUniqueId(), ScrollTarget.CENTER);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
