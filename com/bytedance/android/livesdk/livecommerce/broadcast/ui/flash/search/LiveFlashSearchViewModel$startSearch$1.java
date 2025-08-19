package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search;

import X.C20579115Xu;
import X.C287020B6r;
import X.C287040B6t;
import X.InterfaceC533050Koe;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashSearchViewModel$startSearch$1", f = "LiveFlashSearchViewModel.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LiveFlashSearchViewModel$startSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $searchText;
    public int label;
    public final /* synthetic */ C20579115Xu this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFlashSearchViewModel$startSearch$1(C20579115Xu c20579115Xu, String str, Continuation<? super LiveFlashSearchViewModel$startSearch$1> continuation) {
        super(2, continuation);
        this.this$0 = c20579115Xu;
        this.$searchText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveFlashSearchViewModel$startSearch$1(this.this$0, this.$searchText, continuation);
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
            InterfaceC533050Koe interfaceC533050Koe = this.this$0.b;
            if (interfaceC533050Koe != null) {
                String str = this.$searchText;
                this.label = 1;
                obj = interfaceC533050Koe.LIZ(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        List<Pair> list = (List) obj;
        if (list != null) {
            C20579115Xu c20579115Xu = this.this$0;
            MutableLiveData<List<C287040B6t>> mutableLiveData = c20579115Xu.f;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Pair pair : list) {
                arrayList.add(new C287020B6r((String) pair.getFirst(), (String) pair.getSecond(), Intrinsics.areEqual(c20579115Xu.d.getValue(), pair.getFirst())));
            }
            mutableLiveData.setValue(arrayList);
        }
        return Unit.INSTANCE;
    }
}
