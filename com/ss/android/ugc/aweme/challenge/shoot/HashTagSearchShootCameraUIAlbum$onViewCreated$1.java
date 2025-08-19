package com.ss.android.ugc.aweme.challenge.shoot;

import X.InterfaceC675460QUr;
import com.bytedance.ies.ugc.aweme.category.utils.LazySuspend;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.shoot.HashTagSearchShootCameraUIAlbum$onViewCreated$1", f = "HashTagSearchShootCameraUIAlbum.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class HashTagSearchShootCameraUIAlbum$onViewCreated$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ SmartImageView $imageView;
    public int label;
    public final /* synthetic */ HashTagSearchShootCameraUIAlbum this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagSearchShootCameraUIAlbum$onViewCreated$1(HashTagSearchShootCameraUIAlbum hashTagSearchShootCameraUIAlbum, SmartImageView smartImageView, Continuation<? super HashTagSearchShootCameraUIAlbum$onViewCreated$1> continuation) {
        super(1, continuation);
        this.this$0 = hashTagSearchShootCameraUIAlbum;
        this.$imageView = smartImageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HashTagSearchShootCameraUIAlbum$onViewCreated$1(this.this$0, this.$imageView, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC675460QUr callbackAlbumFirstItemView;
        String iconUrl;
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
            LazySuspend<ShootAlbumCallback> lazySuspend = this.this$0.LIZJ;
            this.label = 1;
            obj = lazySuspend.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ShootAlbumCallback shootAlbumCallback = (ShootAlbumCallback) obj;
        if (shootAlbumCallback != null && (callbackAlbumFirstItemView = shootAlbumCallback.getCallbackAlbumFirstItemView()) != null && (iconUrl = callbackAlbumFirstItemView.getIconUrl()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl);
            lightenImageRequestBuilderLoad.into(this.$imageView);
            lightenImageRequestBuilderLoad.display();
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
