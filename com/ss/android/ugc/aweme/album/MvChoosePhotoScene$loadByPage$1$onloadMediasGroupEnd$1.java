package com.ss.android.ugc.aweme.album;

import X.C099G;
import X.C1G59;
import X.C418110GKw;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$loadByPage$1$onloadMediasGroupEnd$1", f = "MvChoosePhotoScene.kt", i = {}, l = {904}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MvChoosePhotoScene$loadByPage$1$onloadMediasGroupEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C099G> $albumModels;
    public final /* synthetic */ C099G $all;
    public int label;
    public final /* synthetic */ MvChoosePhotoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MvChoosePhotoScene$loadByPage$1$onloadMediasGroupEnd$1(MvChoosePhotoScene mvChoosePhotoScene, List<? extends C099G> list, C099G c099g, Continuation<? super MvChoosePhotoScene$loadByPage$1$onloadMediasGroupEnd$1> continuation) {
        super(2, continuation);
        this.this$0 = mvChoosePhotoScene;
        this.$albumModels = list;
        this.$all = c099g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MvChoosePhotoScene$loadByPage$1$onloadMediasGroupEnd$1(this.this$0, this.$albumModels, this.$all, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<List<C099G>> mutableSharedFlow;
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
            C418110GKw tag = C418110GKw.LIZIZ;
            int i2 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            ChooseMediaViewModel mChooseMediaViewModel = this.this$0.getMChooseMediaViewModel();
            if (mChooseMediaViewModel != null && (mutableSharedFlow = mChooseMediaViewModel.f) != null) {
                List<C099G> list = this.$albumModels;
                this.label = 1;
                if (mutableSharedFlow.emit(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        AvAlbumMobUtilsKt.LJJIJLIJ(this.$all, this.this$0.enterPageTime, true);
        return Unit.INSTANCE;
    }
}
