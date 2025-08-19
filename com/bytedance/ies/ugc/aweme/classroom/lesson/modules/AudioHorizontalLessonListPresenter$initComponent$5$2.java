package com.bytedance.ies.ugc.aweme.classroom.lesson.modules;

import X.AbstractC844450Wxk;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioHorizontalLessonListPresenter$initComponent$5$2", f = "AudioHorizontalLessonListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AudioHorizontalLessonListPresenter$initComponent$5$2 extends SuspendLambda implements Function2<AbstractC844450Wxk, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AudioHorizontalLessonListPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioHorizontalLessonListPresenter$initComponent$5$2(AudioHorizontalLessonListPresenter audioHorizontalLessonListPresenter, Continuation<? super AudioHorizontalLessonListPresenter$initComponent$5$2> continuation) {
        super(2, continuation);
        this.this$0 = audioHorizontalLessonListPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AudioHorizontalLessonListPresenter$initComponent$5$2 audioHorizontalLessonListPresenter$initComponent$5$2 = new AudioHorizontalLessonListPresenter$initComponent$5$2(this.this$0, continuation);
        audioHorizontalLessonListPresenter$initComponent$5$2.L$0 = obj;
        return audioHorizontalLessonListPresenter$initComponent$5$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC844450Wxk abstractC844450Wxk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC844450Wxk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            if (r0 != 0) goto L7d
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r0 = r9.L$0
            boolean r0 = r0 instanceof X.C844480Wxn
            if (r0 == 0) goto L75
            com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioHorizontalLessonListPresenter r0 = r9.this$0
            X.0Wyv r0 = r0.m0()
            java.lang.Object r0 = r0.hl1()
            com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState r0 = (com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState) r0
            com.bytedance.ies.ugc.aweme.classroom.bean.Course r1 = r0.getCourse()
            r7 = 0
            if (r1 == 0) goto L78
            java.lang.Long r0 = r1.getPresetLessonNum()
            if (r0 == 0) goto L78
            long r5 = r0.longValue()
        L2e:
            java.lang.Long r0 = r1.getLessonNum()
            if (r0 == 0) goto L38
            long r7 = r0.longValue()
        L38:
            com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioHorizontalLessonListPresenter r0 = r9.this$0
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.getQuery()
            r0 = 2131371691(0x7f0a26ab, float:1.8363424E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r4 = r0.view()
            com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioHorizontalLessonListPresenter r0 = r9.this$0
            android.widget.TextView r4 = (android.widget.TextView) r4
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r0.getQContext()
            android.content.Context r3 = r0.context()
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            r2[r1] = r0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L64
            r5 = r7
        L64:
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            r0 = 1
            r2[r0] = r1
            r0 = 2131825709(0x7f11142d, float:1.9284282E38)
            java.lang.String r0 = r3.getString(r0, r2)
            r4.setText(r0)
        L75:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L78:
            r5 = 0
            if (r1 == 0) goto L38
            goto L2e
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioHorizontalLessonListPresenter$initComponent$5$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
