package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C0MDU;
import android.graphics.Bitmap;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.IFlowerLoaderKt$flower$1", f = "IFlowerLoader.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IFlowerLoaderKt$flower$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flower $flower;
    public final /* synthetic */ LightenImageRequestBuilder $this_flower;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IFlowerLoaderKt$flower$1(LightenImageRequestBuilder lightenImageRequestBuilder, Flower flower, Continuation<? super IFlowerLoaderKt$flower$1> continuation) {
        super(2, continuation);
        this.$this_flower = lightenImageRequestBuilder;
        this.$flower = flower;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IFlowerLoaderKt$flower$1(this.$this_flower, this.$flower, continuation);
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
            HandlerDispatcher handlerDispatcher = C0MDU.LIZ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_flower, this.$flower, null);
            this.label = 1;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.IFlowerLoaderKt$flower$1$1", f = "IFlowerLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.IFlowerLoaderKt$flower$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Flower $flower;
        public final /* synthetic */ LightenImageRequestBuilder $this_flower;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LightenImageRequestBuilder lightenImageRequestBuilder, Flower flower, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_flower = lightenImageRequestBuilder;
            this.$flower = flower;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_flower, this.$flower, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap.Config bitmapConfig;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LightenImageRequestBuilder lightenImageRequestBuilder = this.$this_flower;
                lightenImageRequestBuilder.with(this.$flower.getContext());
                lightenImageRequestBuilder.into(this.$flower.getSmartImageView());
                lightenImageRequestBuilder.intoImageView(this.$flower.getImageView());
                lightenImageRequestBuilder.actualImageScaleType(this.$flower.getActualImageScaleType());
                int placeholder = this.$flower.getPlaceholder();
                ScaleType placeholderScaleType = this.$flower.getPlaceholderScaleType();
                lightenImageRequestBuilder.LJIILL = placeholder;
                lightenImageRequestBuilder.LJIJ = placeholderScaleType;
                int failureImage = this.$flower.getFailureImage();
                ScaleType failureImageScaleType = this.$flower.getFailureImageScaleType();
                lightenImageRequestBuilder.LJIJI = failureImage;
                lightenImageRequestBuilder.LJIJJLI = failureImageScaleType;
                if (this.$flower.getBitmapConfig() != null) {
                    bitmapConfig = this.$flower.getBitmapConfig();
                } else {
                    bitmapConfig = Bitmap.Config.RGB_565;
                }
                lightenImageRequestBuilder.bitmapConfig(bitmapConfig);
                lightenImageRequestBuilder.resize(this.$flower.getWidth(), this.$flower.getHeight());
                lightenImageRequestBuilder.display(this.$flower.getDisplayListener());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
