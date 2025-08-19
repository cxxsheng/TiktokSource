package com.ss.android.ugc.aweme.live.widget;

import X.C266440APn;
import X.C422510Gak;
import X.InterfaceC1214770hbk;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.lighten.core.Lighten;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.widget.CarouselWidgetPreloadUtils$asyncDownloadStore$1$1$1", f = "CarouselWidgetPreloadUtils.kt", i = {0}, l = {129}, m = "invokeSuspend", n = {"urls"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class CarouselWidgetPreloadUtils$asyncDownloadStore$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FeedItem $itemData;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselWidgetPreloadUtils$asyncDownloadStore$1$1$1(FeedItem feedItem, Continuation<? super CarouselWidgetPreloadUtils$asyncDownloadStore$1$1$1> continuation) {
        super(2, continuation);
        this.$itemData = feedItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CarouselWidgetPreloadUtils$asyncDownloadStore$1$1$1(this.$itemData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> urls;
        InterfaceC1214770hbk interfaceC1214770hbkLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                interfaceC1214770hbkLIZ = (InterfaceC1214770hbk) this.L$1;
                urls = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ImageModel imageModelLIZ = C266440APn.LIZ(this.$itemData);
            if (imageModelLIZ == null || (urls = imageModelLIZ.getUrls()) == null || !(!urls.isEmpty())) {
                return null;
            }
            interfaceC1214770hbkLIZ = Lighten.LIZ();
            C422510Gak c422510Gak = CarouselWidgetPreloadUtils.LIZ;
            this.L$0 = urls;
            this.L$1 = interfaceC1214770hbkLIZ;
            this.label = 1;
            obj = CarouselWidgetPreloadUtils.LIZIZ(urls, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        interfaceC1214770hbkLIZ.LJ((Bitmap) obj, Uri.parse(urls.get(0)));
        return Unit.INSTANCE;
    }
}
