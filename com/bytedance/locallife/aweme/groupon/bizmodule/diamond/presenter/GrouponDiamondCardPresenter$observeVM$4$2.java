package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter;

import X.C972830bJW;
import X.C980630bW6;
import X.C987780bhd;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheManager;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter$observeVM$4$2", f = "GrouponDiamondCardPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GrouponDiamondCardPresenter$observeVM$4$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C987780bhd> $diamondInfos;
    public int label;
    public final /* synthetic */ GrouponDiamondCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponDiamondCardPresenter$observeVM$4$2(GrouponDiamondCardPresenter grouponDiamondCardPresenter, List<C987780bhd> list, Continuation<? super GrouponDiamondCardPresenter$observeVM$4$2> continuation) {
        super(2, continuation);
        this.this$0 = grouponDiamondCardPresenter;
        this.$diamondInfos = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponDiamondCardPresenter$observeVM$4$2(this.this$0, this.$diamondInfos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GrouponDiamondCardPresenter grouponDiamondCardPresenter = this.this$0;
            List<C987780bhd> list = this.$diamondInfos;
            grouponDiamondCardPresenter.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                DiamondPropsCacheData diamondPropsCacheDataLJIJ = grouponDiamondCardPresenter.LJIJ((C987780bhd) it.next());
                if (diamondPropsCacheDataLJIJ != null) {
                    arrayList.add(diamondPropsCacheDataLJIJ);
                }
            }
            C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
            DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(grouponDiamondCardPresenter.c.LIZ.getPageType());
            if (diamondPropsCacheManagerLIZ != null) {
                diamondPropsCacheManagerLIZ.LIZJ(arrayList);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
