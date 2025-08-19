package com.bytedance.ies.ugc.aweme.classroom.course.video.copyright;

import com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.view.CopyRightRaceView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.CopyRightRacePresenter$showRaceView$1", f = "CopyRightRacePresenter.kt", i = {}, l = {176, 177, 178, 179, 180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CopyRightRacePresenter$showRaceView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CopyRightRaceView $raceView;
    public int label;
    public final /* synthetic */ CopyRightRacePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyRightRacePresenter$showRaceView$1(CopyRightRacePresenter copyRightRacePresenter, CopyRightRaceView copyRightRaceView, Continuation<? super CopyRightRacePresenter$showRaceView$1> continuation) {
        super(2, continuation);
        this.this$0 = copyRightRacePresenter;
        this.$raceView = copyRightRaceView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CopyRightRacePresenter$showRaceView$1(this.this$0, this.$raceView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.CopyRightRacePresenter$showRaceView$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
