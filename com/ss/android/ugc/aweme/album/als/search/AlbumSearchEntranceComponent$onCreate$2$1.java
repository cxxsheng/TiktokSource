package com.ss.android.ugc.aweme.album.als.search;

import X.C526060KdN;
import X.C526220Kdd;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent$onCreate$2$1", f = "AlbumSearchEntranceComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AlbumSearchEntranceComponent$onCreate$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C526060KdN $it;
    public int label;
    public final /* synthetic */ AlbumSearchEntranceComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchEntranceComponent$onCreate$2$1(C526060KdN c526060KdN, AlbumSearchEntranceComponent albumSearchEntranceComponent, Continuation<? super AlbumSearchEntranceComponent$onCreate$2$1> continuation) {
        super(2, continuation);
        this.$it = c526060KdN;
        this.this$0 = albumSearchEntranceComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchEntranceComponent$onCreate$2$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set<String> setKeySet;
        List list;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, C526220Kdd> map = this.$it.LIZLLL;
            if (map != null && (setKeySet = map.keySet()) != null && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!Intrinsics.areEqual(obj2, "全部")) {
                        arrayList.add(obj2);
                    }
                }
                this.this$0.setState(new ALambdaS900S0100000_16(arrayList, (List<String>) 88));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
