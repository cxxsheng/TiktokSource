package com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout;

import X.AbstractC1049740dJZ;
import X.C1049750dJa;
import X.C1049760dJb;
import X.C1059470dZG;
import X.C1063160dfD;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.CommentAddGroupOptExp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.iconlayout.IconLayoutModule$initView$2", f = "IconLayoutModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class IconLayoutModule$initView$2 extends SuspendLambda implements Function2<C1063160dfD<AbstractC1049740dJZ>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ IconLayoutModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconLayoutModule$initView$2(IconLayoutModule iconLayoutModule, Continuation<? super IconLayoutModule$initView$2> continuation) {
        super(2, continuation);
        this.this$0 = iconLayoutModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IconLayoutModule$initView$2 iconLayoutModule$initView$2 = new IconLayoutModule$initView$2(this.this$0, continuation);
        iconLayoutModule$initView$2.L$0 = obj;
        return iconLayoutModule$initView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1063160dfD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1063160dfD c1063160dfD = (C1063160dfD) this.L$0;
            if (c1063160dfD != null) {
                obj2 = c1063160dfD.LIZ;
            } else {
                obj2 = null;
            }
            if (Intrinsics.areEqual(obj2, C1049760dJb.LIZ)) {
                IconLayoutModule iconLayoutModule = this.this$0;
                iconLayoutModule.e.LJI();
                if (((C1059470dZG) CommentAddGroupOptExp.LIZIZ.getValue()).LIZ()) {
                    ThreadUtils.LIZJ(500L, iconLayoutModule.v);
                }
            } else if (Intrinsics.areEqual(obj2, C1049750dJa.LIZ)) {
                IconLayoutModule iconLayoutModule2 = this.this$0;
                ThreadUtils.LIZ(iconLayoutModule2.v);
                DuxPopover duxPopover = iconLayoutModule2.f8988t;
                if (duxPopover != null) {
                    duxPopover.LJFF();
                }
                iconLayoutModule2.f8988t = null;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
