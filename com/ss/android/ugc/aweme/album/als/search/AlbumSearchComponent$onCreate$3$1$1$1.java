package com.ss.android.ugc.aweme.album.als.search;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchComponent$onCreate$3$1$1$1", f = "AlbumSearchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AlbumSearchComponent$onCreate$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<MyMediaModel> $allMedias;
    public int label;
    public final /* synthetic */ AlbumSearchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSearchComponent$onCreate$3$1$1$1(List<MyMediaModel> list, AlbumSearchComponent albumSearchComponent, Continuation<? super AlbumSearchComponent$onCreate$3$1$1$1> continuation) {
        super(2, continuation);
        this.$allMedias = list;
        this.this$0 = albumSearchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlbumSearchComponent$onCreate$3$1$1$1(this.$allMedias, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<MyMediaModel> list = this.$allMedias;
            AlbumSearchComponent albumSearchComponent = this.this$0;
            for (MediaModel mediaModel : list) {
                if (mediaModel != null) {
                    albumSearchComponent.r.put(mediaModel.getId(), mediaModel);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
