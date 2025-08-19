package com.ss.android.ugc.aweme.live.widget;

import X.C468740IJp;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.R;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.widget.CarouselViewFactory$getViewAt$bitmap$1", f = "CarouselWidgetService.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CarouselViewFactory$getViewAt$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<String> $urls;
    public int label;
    public final /* synthetic */ CarouselViewFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselViewFactory$getViewAt$bitmap$1(List<String> list, CarouselViewFactory carouselViewFactory, Context context, Continuation<? super CarouselViewFactory$getViewAt$bitmap$1> continuation) {
        super(2, continuation);
        this.$urls = list;
        this.this$0 = carouselViewFactory;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CarouselViewFactory$getViewAt$bitmap$1(this.$urls, this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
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
            List<String> list = this.$urls;
            if (list != null && !list.isEmpty()) {
                CarouselViewFactory carouselViewFactory = this.this$0;
                List<String> list2 = this.$urls;
                this.label = 1;
                carouselViewFactory.getClass();
                obj = Lighten.LIZ().LIZJ(Uri.parse(list2.get(0)));
                if (obj == null) {
                    obj = CarouselWidgetPreloadUtils.LIZIZ(list2, this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Context context = this.$context;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f084347);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                return C468740IJp.LIZ(context, bitmapDecodeResource, 1);
            }
        }
        return obj;
    }
}
