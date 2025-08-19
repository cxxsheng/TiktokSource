package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.InterfaceC844280WxT;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2", f = "LessonListViewInitPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class LessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LessonListViewInitPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2(LessonListViewInitPresenter lessonListViewInitPresenter, Continuation<? super LessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2> continuation) {
        super(2, continuation);
        this.this$0 = lessonListViewInitPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2 lessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2 = new LessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2(this.this$0, continuation);
        lessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2.L$0 = obj;
        return lessonListViewInitPresenter$unlockCategoryWhenSwitchLesson$1$2;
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
            if (switchLesson.getSwitchType() != SwitchLessonType.INITIAL) {
                LessonState nextLesson = switchLesson.getNextLesson();
                List<InterfaceC844280WxT> data = this.this$0.v0().getData().getData();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    String uniqueId = ((InterfaceC844280WxT) it.next()).getUniqueId();
                    if (uniqueId != null) {
                        arrayList.add(uniqueId);
                    }
                }
                if ((!arrayList.isEmpty()) && arrayList.contains(nextLesson.getUniqueId())) {
                    this.this$0.B = false;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
