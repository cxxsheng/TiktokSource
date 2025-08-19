package com.bytedance.ies.ugc.aweme.classroom.note;

import X.C844180WxJ;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceRange;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$3$2", f = "SwitchNotePageFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchNotePageFragmentPresenter$initComponent$3$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchNotePageFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchNotePageFragmentPresenter$initComponent$3$2(SwitchNotePageFragmentPresenter switchNotePageFragmentPresenter, Continuation<? super SwitchNotePageFragmentPresenter$initComponent$3$2> continuation) {
        super(2, continuation);
        this.this$0 = switchNotePageFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchNotePageFragmentPresenter$initComponent$3$2 switchNotePageFragmentPresenter$initComponent$3$2 = new SwitchNotePageFragmentPresenter$initComponent$3$2(this.this$0, continuation);
        switchNotePageFragmentPresenter$initComponent$3$2.L$0 = obj;
        return switchNotePageFragmentPresenter$initComponent$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String action;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLesson switchLesson = (SwitchLesson) this.L$0;
            if (switchLesson.getSwitchType() == SwitchLessonType.INITIAL) {
                ClassroomEnterParams classroomEnterParams = this.this$0.o0().a;
                if (classroomEnterParams != null) {
                    action = classroomEnterParams.getAction();
                } else {
                    action = null;
                }
                if (Intrinsics.areEqual(action, ClassroomEnterParams.ClassroomEnterAction.OPEN_ALL_NOTE.getValue())) {
                    ((NoteOperationViewModel) this.this$0.f7638m.getValue()).il1(OrientationType.HALF_SCREEN, this.this$0.e0(), this.this$0.Y().Yk1());
                } else if (Intrinsics.areEqual(action, ClassroomEnterParams.ClassroomEnterAction.OPEN_MY_NOTE.getValue())) {
                    NoteOperationViewModel noteOperationViewModel = (NoteOperationViewModel) this.this$0.f7638m.getValue();
                    OrientationType videoOrientation = OrientationType.HALF_SCREEN;
                    LessonState lessonStateE0 = this.this$0.e0();
                    String strYk1 = this.this$0.Y().Yk1();
                    noteOperationViewModel.getClass();
                    Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
                    noteOperationViewModel.ll1(NotePageType.MyNotePage, videoOrientation, false, lessonStateE0, strYk1, strYk1, new ServiceRange(0L, 0L), 1);
                } else if (Intrinsics.areEqual(action, ClassroomEnterParams.ClassroomEnterAction.OPEN_NOTE_EDIT.getValue())) {
                    if (((C844180WxJ) this.this$0.n.getValue()).al1(switchLesson.getNextLesson())) {
                        Context context = QPresenterKt.getContext(this.this$0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        DuxToast.showText(context, "笔记数量已达上限");
                        return Unit.INSTANCE;
                    }
                    ((NoteOperationViewModel) this.this$0.f7638m.getValue()).jl1(OrientationType.HALF_SCREEN);
                }
            } else if (switchLesson.getSwitchType() != SwitchLessonType.CLICK_REPLAY) {
                this.this$0.v0(false, OrientationType.HALF_SCREEN, true);
                this.this$0.v0(false, OrientationType.LANDSCAPE_FULL_SCREEN, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
