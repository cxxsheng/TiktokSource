package com.bytedance.ies.ugc.aweme.classroom.course.video.right.lock;

import androidx.appcompat.widget.AppCompatImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.right.lock.LockScreenPresenter$initComponent$2$2", f = "LockScreenPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LockScreenPresenter$initComponent$2$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ LockScreenPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockScreenPresenter$initComponent$2$2(LockScreenPresenter lockScreenPresenter, Continuation<? super LockScreenPresenter$initComponent$2$2> continuation) {
        super(2, continuation);
        this.this$0 = lockScreenPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LockScreenPresenter$initComponent$2$2 lockScreenPresenter$initComponent$2$2 = new LockScreenPresenter$initComponent$2$2(this.this$0, continuation);
        lockScreenPresenter$initComponent$2$2.Z$0 = ((Boolean) obj).booleanValue();
        return lockScreenPresenter$initComponent$2$2;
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
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.this$0.n.getValue();
            if (appCompatImageView != null) {
                this.this$0.getClass();
                if (z) {
                    i = R.drawable.__res_0x7f082c68;
                } else {
                    i = R.drawable.__res_0x7f082e2d;
                }
                appCompatImageView.setImageResource(i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
