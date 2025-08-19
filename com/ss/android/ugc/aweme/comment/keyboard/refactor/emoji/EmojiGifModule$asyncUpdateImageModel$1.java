package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import X.C0XJO;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule$asyncUpdateImageModel$1", f = "EmojiGifModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class EmojiGifModule$asyncUpdateImageModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ImageModel $image;
    public final /* synthetic */ String $url;
    public int label;
    public final /* synthetic */ EmojiGifModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiGifModule$asyncUpdateImageModel$1(EmojiGifModule emojiGifModule, String str, ImageModel imageModel, Continuation<? super EmojiGifModule$asyncUpdateImageModel$1> continuation) {
        super(2, continuation);
        this.this$0 = emojiGifModule;
        this.$url = str;
        this.$image = imageModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmojiGifModule$asyncUpdateImageModel$1(this.this$0, this.$url, this.$image, continuation);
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
            FragmentActivity fragmentActivity = this.this$0.e.b;
            Uri uri = Uri.parse(this.$url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Bitmap bitmapLIZ = C0XJO.LIZ(fragmentActivity, uri);
            if (bitmapLIZ == null) {
                return Unit.INSTANCE;
            }
            this.$image.setWidth(Boxing.boxInt(bitmapLIZ.getWidth()));
            this.$image.setHeight(Boxing.boxInt(bitmapLIZ.getHeight()));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
