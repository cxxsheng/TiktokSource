package com.ss.android.ugc.aweme.profile.ui;

import X.C029J;
import X.C536530KuG;
import X.C537320KvX;
import android.graphics.Bitmap;
import android.graphics.RectF;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity$doUploadOpt$2$1$path$1", f = "ProfileCoverCropActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ProfileCoverCropActivity$doUploadOpt$2$1$path$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ProfileCoverCropActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCoverCropActivity$doUploadOpt$2$1$path$1(ProfileCoverCropActivity profileCoverCropActivity, Continuation<? super ProfileCoverCropActivity$doUploadOpt$2$1$path$1> continuation) {
        super(2, continuation);
        this.this$0 = profileCoverCropActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProfileCoverCropActivity$doUploadOpt$2$1$path$1 profileCoverCropActivity$doUploadOpt$2$1$path$1 = new ProfileCoverCropActivity$doUploadOpt$2$1$path$1(this.this$0, continuation);
        profileCoverCropActivity$doUploadOpt$2$1$path$1.L$0 = obj;
        return profileCoverCropActivity$doUploadOpt$2$1$path$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RectF rectFLJIIIIZZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            C029J c029j = this.this$0.w;
            if (c029j != null) {
                c029j.LIZJ("save_bitmap_to_file");
            }
            C536530KuG.LIZ("y+6X0OzqfIqkZDbYHfFiN/8XI5fyqrwX5cyGZWpH2Ctu5qrx/Q==");
            BdFile bdFileLIZIZ = C536530KuG.LIZIZ("y+6X0OzqfIqkZDbYHfFiN/8XI5fyqrwX5cyGZWpH2Ctu5qrx/Q==");
            Intrinsics.checkNotNullExpressionValue(bdFileLIZIZ, "getCropImageCacheFile(...)");
            ProfileCoverCropActivity profileCoverCropActivity = this.this$0;
            PinchImageView pinchImageView = profileCoverCropActivity.c;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = profileCoverCropActivity.j;
            boolean zLIZ = false;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                if (pinchImageView != null) {
                    rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
                } else {
                    rectFLJIIIIZZ = null;
                }
                if (profileCoverCropActivity.k != null && rectFLJIIIIZZ != null) {
                    if (!Intrinsics.areEqual(rectFLJIIIIZZ, profileCoverCropActivity.u)) {
                        profileCoverCropActivity.u = rectFLJIIIIZZ;
                        int iWidth = (int) (((r11.left - rectFLJIIIIZZ.left) / rectFLJIIIIZZ.width()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
                        int iHeight = (int) (((r11.top - rectFLJIIIIZZ.top) / rectFLJIIIIZZ.height()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                        int iWidth2 = (int) ((r11.width() / rectFLJIIIIZZ.width()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
                        int iHeight2 = (int) ((r11.height() / rectFLJIIIIZZ.height()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                        if (iWidth < 0) {
                            iWidth = 0;
                        }
                        if (iHeight < 0) {
                            iHeight = 0;
                        }
                        if (iWidth2 > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth()) {
                            iWidth2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                        }
                        if (iHeight2 > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()) {
                            iHeight2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                        }
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iWidth, iHeight, iWidth2, iHeight2);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    }
                } else {
                    profileCoverCropActivity.u = null;
                }
                String parent = bdFileLIZIZ.getParent();
                String name = bdFileLIZIZ.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                zLIZ = C537320KvX.LIZ(parent, name, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
            String strLIZIZ = FunctoolsKt.LIZIZ(obj2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doUploadOpt status: ");
            sb.append(zLIZ);
            sb.append(", file length =");
            sb.append(bdFileLIZIZ.length());
            sb.append(", dir path = ");
            sb.append(bdFileLIZIZ.getAbsolutePath());
            CrashlyticsWrapper.log(4, strLIZIZ, StringBuilderCache.release(sb));
            C029J c029j2 = this.this$0.w;
            if (c029j2 != null) {
                c029j2.LIZ("save_bitmap_to_file");
            }
            if (!zLIZ) {
                return null;
            }
            return bdFileLIZIZ.getAbsolutePath();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
