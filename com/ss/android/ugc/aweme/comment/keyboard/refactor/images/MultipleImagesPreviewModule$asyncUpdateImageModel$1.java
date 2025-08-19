package com.ss.android.ugc.aweme.comment.keyboard.refactor.images;

import X.C0XJO;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$asyncUpdateImageModel$1", f = "MultipleImagesPreviewModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class MultipleImagesPreviewModule$asyncUpdateImageModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<ImageModel> $images;
    public int label;
    public final /* synthetic */ MultipleImagesPreviewModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleImagesPreviewModule$asyncUpdateImageModel$1(List<ImageModel> list, MultipleImagesPreviewModule multipleImagesPreviewModule, Continuation<? super MultipleImagesPreviewModule$asyncUpdateImageModel$1> continuation) {
        super(2, continuation);
        this.$images = list;
        this.this$0 = multipleImagesPreviewModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultipleImagesPreviewModule$asyncUpdateImageModel$1(this.$images, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Integer width;
        Integer height;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<ImageModel> list = this.$images;
            MultipleImagesPreviewModule multipleImagesPreviewModule = this.this$0;
            for (UrlModel urlModel : list) {
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null && (str = urlList.get(0)) != null && (((width = urlModel.getWidth()) != null && width.intValue() == 0) || ((height = urlModel.getHeight()) != null && height.intValue() == 0))) {
                    FragmentActivity fragmentActivity = multipleImagesPreviewModule.e.b;
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    Bitmap bitmapLIZ = C0XJO.LIZ(fragmentActivity, uri);
                    if (bitmapLIZ != null) {
                        urlModel.setWidth(Boxing.boxInt(bitmapLIZ.getWidth()));
                        urlModel.setHeight(Boxing.boxInt(bitmapLIZ.getHeight()));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
