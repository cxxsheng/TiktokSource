package com.ss.android.ugc.aweme.album;

import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initView$19$onPageSelected$1", f = "MvChoosePhotoScene.kt", i = {}, l = {1884}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MvChoosePhotoScene$initView$19$onPageSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AvAlbumTab $tab;
    public int label;
    public final /* synthetic */ MvChoosePhotoScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvChoosePhotoScene$initView$19$onPageSelected$1(MvChoosePhotoScene mvChoosePhotoScene, AvAlbumTab avAlbumTab, Continuation<? super MvChoosePhotoScene$initView$19$onPageSelected$1> continuation) {
        super(2, continuation);
        this.this$0 = mvChoosePhotoScene;
        this.$tab = avAlbumTab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MvChoosePhotoScene$initView$19$onPageSelected$1(this.this$0, this.$tab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<AvAlbumTab> mutableSharedFlow;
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
            ChooseMediaViewModel mChooseMediaViewModel = this.this$0.getMChooseMediaViewModel();
            if (mChooseMediaViewModel != null && (mutableSharedFlow = mChooseMediaViewModel.g) != null) {
                AvAlbumTab avAlbumTab = this.$tab;
                this.label = 1;
                if (mutableSharedFlow.emit(avAlbumTab, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
