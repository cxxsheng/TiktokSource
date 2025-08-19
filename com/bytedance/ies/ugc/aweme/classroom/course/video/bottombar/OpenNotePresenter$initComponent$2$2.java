package com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar;

import X.C398420Fcz;
import X.C844180WxJ;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.OpenNotePresenter$initComponent$2$2", f = "OpenNotePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class OpenNotePresenter$initComponent$2$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ OpenNotePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenNotePresenter$initComponent$2$2(OpenNotePresenter openNotePresenter, Continuation<? super OpenNotePresenter$initComponent$2$2> continuation) {
        super(2, continuation);
        this.this$0 = openNotePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenNotePresenter$initComponent$2$2 openNotePresenter$initComponent$2$2 = new OpenNotePresenter$initComponent$2$2(this.this$0, continuation);
        openNotePresenter$initComponent$2$2.L$0 = obj;
        return openNotePresenter$initComponent$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLesson switchLesson = (SwitchLesson) this.L$0;
            OpenNotePresenter openNotePresenter = this.this$0;
            LessonState nextLesson = switchLesson.getNextLesson();
            if (Intrinsics.areEqual(openNotePresenter.p0(), Boolean.TRUE)) {
                View view = openNotePresenter.o;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
            } else if (((C844180WxJ) openNotePresenter.n.getValue()).Yk1(nextLesson) > 0) {
                View view2 = openNotePresenter.o;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                C398420Fcz.LIZ("show", openNotePresenter.o0().Zk1());
            } else {
                View view3 = openNotePresenter.o;
                if (view3 != null) {
                    ViewExtensionsKt.makeGone(view3);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
