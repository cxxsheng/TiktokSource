package com.ss.android.ugc.aweme.tools.draft.extfuns;

import X.C1893500zGT;
import X.C527200KfD;
import X.C540660L2f;
import X.C728670SbO;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.GlobalProxyLancet;
import java.io.File;
import java.io.IOException;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$bitmap$1", f = "ViewStickerExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ViewStickerExtKt$toStickerBitmap$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ String $stickerPath;
    public final /* synthetic */ int $targetHeight;
    public final /* synthetic */ int $targetWidth;
    public final /* synthetic */ View $this_toStickerBitmap;
    public final /* synthetic */ int $viewHeight;
    public final /* synthetic */ int $viewWidth;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewStickerExtKt$toStickerBitmap$bitmap$1(String str, View view, int i, int i2, int i3, int i4, Continuation<? super ViewStickerExtKt$toStickerBitmap$bitmap$1> continuation) {
        super(2, continuation);
        this.$stickerPath = str;
        this.$this_toStickerBitmap = view;
        this.$viewWidth = i;
        this.$viewHeight = i2;
        this.$targetWidth = i3;
        this.$targetHeight = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewStickerExtKt$toStickerBitmap$bitmap$1(this.$stickerPath, this.$this_toStickerBitmap, this.$viewWidth, this.$viewHeight, this.$targetWidth, this.$targetHeight, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            File file = new File(this.$stickerPath);
            List<String> list = C1893500zGT.LIZ;
            if (!file.exists() && (file.getParentFile().exists() || file.getParentFile().mkdirs())) {
                file.createNewFile();
            }
            View view = this.$this_toStickerBitmap;
            int i = this.$viewWidth;
            int i2 = this.$viewHeight;
            int i3 = this.$targetWidth;
            int i4 = this.$targetHeight;
            view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Application application = C728670SbO.LIZ;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("application");
                application = null;
            }
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setDensity(application.getResources().getDisplayMetrics().densityDpi);
            view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            Bitmap bitmapLIZ = C527200KfD.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i3, i4);
            if (!Intrinsics.areEqual(bitmapLIZ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap)) {
                C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
            Intrinsics.checkNotNull(bitmapLIZ);
            return bitmapLIZ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
