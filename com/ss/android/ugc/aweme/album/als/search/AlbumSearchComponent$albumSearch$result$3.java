package com.ss.android.ugc.aweme.album.als.search;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$albumSearch$result$3", f = "AlbumSearchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AlbumSearchComponent$albumSearch$result$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MyMediaModel>>, Object> {
    public final /* synthetic */ String $input;
    public int label;
    public final /* synthetic */ AlbumSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchComponent$albumSearch$result$3(AlbumSearchComponent albumSearchComponent, String str, Continuation<? super AlbumSearchComponent$albumSearch$result$3> continuation) {
        super(2, continuation);
        this.this$0 = albumSearchComponent;
        this.$input = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchComponent$albumSearch$result$3(this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MyMediaModel>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MyMediaModel>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MyMediaModel>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.B0().LJIIIIZZ(MyMediaModel.class, this.$input);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
