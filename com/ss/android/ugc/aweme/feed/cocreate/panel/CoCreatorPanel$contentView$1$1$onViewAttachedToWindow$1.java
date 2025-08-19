package com.ss.android.ugc.aweme.feed.cocreate.panel;

import X.C1077180e1p;
import X.C21618719cM;
import X.C21619919cY;
import X.C21620019cZ;
import X.C561680Ltj;
import X.InterfaceC21620419cd;
import androidx.recyclerview.widget.DiffUtil;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1", f = "CoCreatorPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1 extends SuspendLambda implements Function2<List<? extends CoCreatorStruct>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC21620419cd $itemFactory;
    public final /* synthetic */ C561680Ltj $this_apply;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CoCreatorPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1(C561680Ltj c561680Ltj, CoCreatorPanel coCreatorPanel, InterfaceC21620419cd interfaceC21620419cd, Continuation<? super CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1> continuation) {
        super(2, continuation);
        this.$this_apply = c561680Ltj;
        this.this$0 = coCreatorPanel;
        this.$itemFactory = interfaceC21620419cd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1 coCreatorPanel$contentView$1$1$onViewAttachedToWindow$1 = new CoCreatorPanel$contentView$1$1$onViewAttachedToWindow$1(this.$this_apply, this.this$0, this.$itemFactory, continuation);
        coCreatorPanel$contentView$1$1$onViewAttachedToWindow$1.L$0 = obj;
        return coCreatorPanel$contentView$1$1$onViewAttachedToWindow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends CoCreatorStruct> list, Continuation<? super Unit> continuation) {
        return invoke2((List<CoCreatorStruct>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<CoCreatorStruct> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            C561680Ltj c561680Ltj = this.$this_apply;
            C1077180e1p.LIZLLL(c561680Ltj.a, true);
            C1077180e1p.LIZLLL(c561680Ltj.b, false);
            CoCreatorPanel coCreatorPanel = this.this$0;
            C21619919cY c21619919cY = coCreatorPanel.LJIIJ;
            List<C21618719cM> items = this.$itemFactory.LIZ(coCreatorPanel.LIZ, list);
            c21619919cY.getClass();
            Intrinsics.checkNotNullParameter(items, "items");
            c21619919cY.c.LIZIZ = items;
            C21620019cZ c21620019cZ = c21619919cY.a;
            c21620019cZ.getClass();
            ((ArrayList) c21620019cZ.a).clear();
            ((ArrayList) c21620019cZ.a).addAll(c21620019cZ.b);
            ((ArrayList) c21620019cZ.b).clear();
            ((ArrayList) c21620019cZ.b).addAll(items);
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(c21620019cZ);
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(c21619919cY);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
