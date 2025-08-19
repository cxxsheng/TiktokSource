package com.ss.android.ugc.aweme.teen.creation.edit;

import X.C1120920fAN;
import X.C1F3W;
import X.C1F3X;
import X.C1F3Z;
import X.C1FEX;
import X.C2293861Ejl;
import X.InterfaceC714950RuM;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VEWaterMarkPosition;
import com.ss.android.vesdk.VEWatermarkParam;
import java.io.File;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter$compileActually$1", f = "PublishPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class PublishPresenter$compileActually$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $continuePublish;
    public final /* synthetic */ Bitmap $watermarkViewBitmap;
    public int label;
    public final /* synthetic */ PublishPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPresenter$compileActually$1(PublishPresenter publishPresenter, boolean z, Bitmap bitmap, Continuation<? super PublishPresenter$compileActually$1> continuation) {
        super(2, continuation);
        this.this$0 = publishPresenter;
        this.$continuePublish = z;
        this.$watermarkViewBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishPresenter$compileActually$1(this.this$0, this.$continuePublish, this.$watermarkViewBitmap, continuation);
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
            C1F3X c1f3xLIZLLL = this.this$0.LIZLLL();
            boolean z = this.$continuePublish;
            InterfaceC714950RuM interfaceC714950RuM = (InterfaceC714950RuM) this.this$0.r.getValue();
            PublishPresenter publishPresenter = this.this$0;
            Bitmap bitmap = this.$watermarkViewBitmap;
            publishPresenter.getClass();
            C1F3Z c1f3z = new C1F3Z();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(publishPresenter.k.NR().getAbsolutePath());
            sb.append('_');
            int i = publishPresenter.A;
            publishPresenter.A = i + 1;
            sb.append(i);
            String path = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(path, "path");
            C1F3W c1f3w = c1f3z.LIZ;
            c1f3w.getClass();
            c1f3w.LJI = path;
            C1F3W c1f3w2 = c1f3z.LIZ;
            c1f3w2.LIZLLL = 30;
            c1f3w2.LJ = 6291456;
            c1f3w2.LIZ = OpenOptimizeTakePhotoMaxW.OPTION_W;
            c1f3w2.LIZIZ = OpenOptimizeTakePhotoMaxH.OPTION_H;
            c1f3w2.LIZJ = 2;
            if (bitmap != null && bitmap.getWidth() != 0) {
                int height = (int) ((bitmap.getHeight() / bitmap.getWidth()) * OpenOptimizeTakePhotoMaxW.OPTION_W);
                if (!C2293861Ejl.LJIIIZ(bitmap)) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, OpenOptimizeTakePhotoMaxW.OPTION_W, height, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1FEX.LIZJ);
                    sb2.append("sticker.png");
                    String strRelease = StringBuilderCache.release(sb2);
                    if (C1120920fAN.LIZLLL(100, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, new File(strRelease))) {
                        VEWatermarkParam vEWatermarkParam = new VEWatermarkParam();
                        vEWatermarkParam.needExtFile = false;
                        vEWatermarkParam.images = new String[]{strRelease};
                        vEWatermarkParam.width = OpenOptimizeTakePhotoMaxW.OPTION_W;
                        vEWatermarkParam.height = height;
                        vEWatermarkParam.xOffset = 0;
                        vEWatermarkParam.yOffset = 0;
                        vEWatermarkParam.position = VEWaterMarkPosition.TL;
                        c1f3z.LIZ.LJII = vEWatermarkParam;
                    }
                }
            }
            c1f3xLIZLLL.NX0(z, interfaceC714950RuM, c1f3z.LIZ, this.this$0.l);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
