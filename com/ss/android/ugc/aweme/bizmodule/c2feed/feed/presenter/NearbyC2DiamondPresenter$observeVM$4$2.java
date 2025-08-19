package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter$observeVM$4$2", f = "NearbyC2DiamondPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2DiamondPresenter$observeVM$4$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C987780bhd> $diamondInfos;
    public int label;
    public final /* synthetic */ NearbyC2DiamondPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2DiamondPresenter$observeVM$4$2(NearbyC2DiamondPresenter nearbyC2DiamondPresenter, List<C987780bhd> list, Continuation<? super NearbyC2DiamondPresenter$observeVM$4$2> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2DiamondPresenter;
        this.$diamondInfos = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2DiamondPresenter$observeVM$4$2(this.this$0, this.$diamondInfos, continuation);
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
            NearbyC2DiamondPresenter nearbyC2DiamondPresenter = this.this$0;
            List<C987780bhd> list = this.$diamondInfos;
            nearbyC2DiamondPresenter.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                DiamondPropsCacheData diamondPropsCacheDataLJJIIJ = nearbyC2DiamondPresenter.LJJIIJ((C987780bhd) it.next());
                if (diamondPropsCacheDataLJJIIJ != null) {
                    arrayList.add(diamondPropsCacheDataLJJIIJ);
                }
            }
            C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
            DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(nearbyC2DiamondPresenter.c.getPageType());
            if (diamondPropsCacheManagerLIZ != null) {
                diamondPropsCacheManagerLIZ.LIZJ(arrayList);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
