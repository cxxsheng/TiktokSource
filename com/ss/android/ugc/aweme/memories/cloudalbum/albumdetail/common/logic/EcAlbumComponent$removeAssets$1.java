package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C528780Khl;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent$removeAssets$1", f = "EcAlbumComponent.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcAlbumComponent$removeAssets$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C528780Khl> $allSelectedItem;
    public int label;
    public final /* synthetic */ EcAlbumComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAlbumComponent$removeAssets$1(EcAlbumComponent ecAlbumComponent, List<C528780Khl> list, Continuation<? super EcAlbumComponent$removeAssets$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAlbumComponent;
        this.$allSelectedItem = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAlbumComponent$removeAssets$1(this.this$0, this.$allSelectedItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) this.this$0.f.getValue();
            Long lBoxLong = Boxing.boxLong(this.this$0.s0().LIZIZ);
            List<C528780Khl> list = this.$allSelectedItem;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C528780Khl) it.next()).LIZIZ);
            }
            ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12((List) this.$allSelectedItem, (List<C528780Khl>) this.this$0, (EcAlbumComponent) 53);
            ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12((List) this.$allSelectedItem, (List<C528780Khl>) this.this$0, (EcAlbumComponent) 163);
            this.label = 1;
            if (cloudAlbumInnerService.LJIILLIIL(lBoxLong, arrayList, aLambdaS537S0200000_12, aLambdaS485S0200000_12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
