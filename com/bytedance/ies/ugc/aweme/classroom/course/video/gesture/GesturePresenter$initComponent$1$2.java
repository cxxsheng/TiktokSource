package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.GesturePresenter$initComponent$1$2", f = "GesturePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GesturePresenter$initComponent$1$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GesturePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GesturePresenter$initComponent$1$2(GesturePresenter gesturePresenter, Continuation<? super GesturePresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = gesturePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GesturePresenter$initComponent$1$2 gesturePresenter$initComponent$1$2 = new GesturePresenter$initComponent$1$2(this.this$0, continuation);
        gesturePresenter$initComponent$1$2.L$0 = obj;
        return gesturePresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Double dBoxDouble;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            VideoInfo video = ((SwitchLesson) this.L$0).getNextLesson().getVideo();
            GesturePresenter gesturePresenter = this.this$0;
            if (video != null && (dBoxDouble = Boxing.boxDouble(video.getDuration())) != null) {
                dBoxDouble.doubleValue();
            }
            gesturePresenter.getClass();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
