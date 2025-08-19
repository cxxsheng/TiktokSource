package com.example.ug.explore.api.widget.miuiwidget;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil$asyncDownloadBitmap$1$jobs$1$1", f = "WidgetProcessUtil.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class WidgetProcessUtil$asyncDownloadBitmap$1$jobs$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    public final /* synthetic */ Map<String, Bitmap> $bitmaps;
    public final /* synthetic */ boolean $imageOptimize;
    public final /* synthetic */ String $imageUrl;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetProcessUtil$asyncDownloadBitmap$1$jobs$1$1(boolean z, String str, Map<String, Bitmap> map, Continuation<? super WidgetProcessUtil$asyncDownloadBitmap$1$jobs$1$1> continuation) {
        super(2, continuation);
        this.$imageOptimize = z;
        this.$imageUrl = str;
        this.$bitmaps = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WidgetProcessUtil$asyncDownloadBitmap$1$jobs$1$1(this.$imageOptimize, this.$imageUrl, this.$bitmaps, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (this.$imageOptimize) {
                    WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
                    String str = this.$imageUrl;
                    widgetProcessUtil.getClass();
                    Bitmap bitmapLIZIZ = WidgetProcessUtil.LIZIZ(str);
                    if (bitmapLIZIZ != null) {
                        this.$bitmaps.put(this.$imageUrl, bitmapLIZIZ);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
                WidgetProcessUtil widgetProcessUtil2 = WidgetProcessUtil.INSTANCE;
                String str2 = this.$imageUrl;
                this.label = 1;
                widgetProcessUtil2.getClass();
                obj = WidgetProcessUtil.LJI(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$bitmaps.put(this.$imageUrl, ((Pair) obj).getSecond());
            return Unit.INSTANCE;
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error downloading image: ");
            sb.append(this.$imageUrl);
            StringBuilderCache.release(sb);
            return Boxing.boxInt(0);
        }
    }
}
