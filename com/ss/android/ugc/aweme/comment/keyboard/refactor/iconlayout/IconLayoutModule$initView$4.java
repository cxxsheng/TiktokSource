package com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout;

import X.AbstractC1058070dX0;
import X.C0X0P;
import X.C1057430dVy;
import X.C1057440dVz;
import X.C1057450dW0;
import X.C1058780dY9;
import X.C1058790dYA;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule$initView$4", f = "IconLayoutModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class IconLayoutModule$initView$4 extends SuspendLambda implements Function2<AbstractC1058070dX0, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ IconLayoutModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconLayoutModule$initView$4(IconLayoutModule iconLayoutModule, Continuation<? super IconLayoutModule$initView$4> continuation) {
        super(2, continuation);
        this.this$0 = iconLayoutModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IconLayoutModule$initView$4 iconLayoutModule$initView$4 = new IconLayoutModule$initView$4(this.this$0, continuation);
        iconLayoutModule$initView$4.L$0 = obj;
        return iconLayoutModule$initView$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1058070dX0 abstractC1058070dX0, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC1058070dX0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            if (Intrinsics.areEqual(obj2, C1058780dY9.LIZ)) {
                Iterator<T> it = this.this$0.u.values().iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            } else if (Intrinsics.areEqual(obj2, C1057450dW0.LIZ)) {
                Iterator<T> it2 = this.this$0.u.values().iterator();
                while (it2.hasNext()) {
                    ((C0X0P) it2.next()).LJII();
                }
            } else if (Intrinsics.areEqual(obj2, C1057440dVz.LIZ)) {
                Iterator<T> it3 = this.this$0.u.values().iterator();
                while (it3.hasNext()) {
                    ((C0X0P) it3.next()).LJI();
                }
            } else if (Intrinsics.areEqual(obj2, C1058790dYA.LIZ)) {
                Iterator<T> it4 = this.this$0.u.values().iterator();
                while (it4.hasNext()) {
                    it4.next().getClass();
                }
            } else if (Intrinsics.areEqual(obj2, C1057430dVy.LIZ)) {
                IconLayoutModule iconLayoutModule = this.this$0;
                Iterator<T> it5 = iconLayoutModule.u.values().iterator();
                while (it5.hasNext()) {
                    ((C0X0P) it5.next()).LJFF();
                }
                ThreadUtils.LIZ(iconLayoutModule.v);
                DuxPopover duxPopover = iconLayoutModule.f8988t;
                if (duxPopover != null) {
                    duxPopover.LJIILJJIL();
                }
                iconLayoutModule.f8988t = null;
                ActivityStack.removeAppBackGroundListener(iconLayoutModule.w);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
