package com.bytedance.ies.ugc.aweme.classroom.course.video.trial;

import X.AbstractC374180Eez;
import X.C842180Wu5;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrialBuyTipPresenter$initComponent$1$2", f = "TrialBuyTipPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class TrialBuyTipPresenter$initComponent$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ TrialBuyTipPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrialBuyTipPresenter$initComponent$1$2(TrialBuyTipPresenter trialBuyTipPresenter, Continuation<? super TrialBuyTipPresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = trialBuyTipPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrialBuyTipPresenter$initComponent$1$2 trialBuyTipPresenter$initComponent$1$2 = new TrialBuyTipPresenter$initComponent$1$2(this.this$0, continuation);
        trialBuyTipPresenter$initComponent$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return trialBuyTipPresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LessonTrialType trial;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                TrialBuyTipPresenter trialBuyTipPresenter = this.this$0;
                LessonState lessonStateE0 = trialBuyTipPresenter.e0();
                if (lessonStateE0 != null) {
                    trial = lessonStateE0.getTrial();
                } else {
                    trial = null;
                }
                trialBuyTipPresenter.o = trial;
                if (!Intrinsics.areEqual(String.valueOf(trialBuyTipPresenter.V()), AccountUtils.LIZ()) && trialBuyTipPresenter.q0()) {
                    trialBuyTipPresenter.p = "立即开通";
                } else {
                    trialBuyTipPresenter.p = null;
                }
                C842180Wu5.LJIILJJIL(trialBuyTipPresenter, trialBuyTipPresenter);
                AbstractC374180Eez.dl1(trialBuyTipPresenter.i0(), trialBuyTipPresenter.c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrialBuyTipPresenter$initObserver$1$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj2) {
                        return ((LessonOperationState) obj2).getSwitchLesson();
                    }
                }, false, false, null, new TrialBuyTipPresenter$initObserver$1$2(trialBuyTipPresenter, null), 62);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
