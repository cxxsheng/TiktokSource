package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GE0;
import X.C540660L2f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AICreationUgcLoraHelper {
    public static final AICreationUgcLoraHelper LIZ = new AICreationUgcLoraHelper();

    public static Bitmap LIZ(Bitmap bitmap) {
        int width = bitmap.getWidth();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, width, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        float f = width / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Object LIZIZ(Context context, List list, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download image, urlList = ");
        sb.append(list);
        ToolsLogUtil.i(c0ge0, "AICreationUgcLoraHelper", StringBuilderCache.release(sb));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.LJJJJIZL = true;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0mK3
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                ToolsLogUtil.i(C0GE0.LIZIZ, "AICreationUgcLoraHelper", "download image success");
                Continuation<Bitmap> continuation2 = safeContinuation;
                Result.m1866constructorimpl(bitmap);
                continuation2.resumeWith(bitmap);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                ToolsLogUtil.e(C0GE0.LIZIZ, "AICreationUgcLoraHelper", th);
                Continuation<Bitmap> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static void LIZLLL(File file, Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) UIUtils.dip2Px(207.0f), (int) UIUtils.dip2Px(276.0f), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, "createScaledBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Bitmap bitmapLIZ = null;
            if (bitmap2 == null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = null;
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap2, (int) UIUtils.dip2Px(140.0f), (int) UIUtils.dip2Px(140.0f), true);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != null) {
                    LIZ.getClass();
                    bitmapLIZ = LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                    if (bitmapLIZ != null) {
                        canvas.drawBitmap(bitmapLIZ, UIUtils.dip2Px(33.5f), UIUtils.dip2Px(22.0f), paint);
                    }
                }
            }
            canvas.save();
            canvas.restore();
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, file);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            C540660L2f.LJI(bitmapLIZ);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.aic4", "saquavcov", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02b0 A[Catch: Exception -> 0x02dd, all -> 0x030e, TryCatch #2 {Exception -> 0x02dd, blocks: (B:103:0x02ac, B:105:0x02b0, B:106:0x02c6, B:107:0x02ca, B:57:0x01c9, B:59:0x01cd, B:60:0x01e1, B:61:0x01e6), top: B:125:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ca A[Catch: Exception -> 0x02dd, all -> 0x030e, TRY_LEAVE, TryCatch #2 {Exception -> 0x02dd, blocks: (B:103:0x02ac, B:105:0x02b0, B:106:0x02c6, B:107:0x02ca, B:57:0x01c9, B:59:0x01cd, B:60:0x01e1, B:61:0x01e6), top: B:125:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01cd A[Catch: Exception -> 0x02dd, all -> 0x030e, TryCatch #2 {Exception -> 0x02dd, blocks: (B:103:0x02ac, B:105:0x02b0, B:106:0x02c6, B:107:0x02ca, B:57:0x01c9, B:59:0x01cd, B:60:0x01e1, B:61:0x01e6), top: B:125:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e6 A[Catch: Exception -> 0x02dd, all -> 0x030e, TryCatch #2 {Exception -> 0x02dd, blocks: (B:103:0x02ac, B:105:0x02b0, B:106:0x02c6, B:107:0x02ca, B:57:0x01c9, B:59:0x01cd, B:60:0x01e1, B:61:0x01e6), top: B:125:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024a A[Catch: Exception -> 0x028e, all -> 0x02df, TryCatch #1 {Exception -> 0x028e, blocks: (B:81:0x023a, B:83:0x0244, B:86:0x0253, B:85:0x024a), top: B:123:0x023a }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x026d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0275 A[Catch: all -> 0x0289, Exception -> 0x028c, TryCatch #11 {Exception -> 0x028c, all -> 0x0289, blocks: (B:89:0x026e, B:90:0x0271, B:92:0x0275, B:93:0x0282), top: B:130:0x026e }] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v16, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r6v18, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.content.Context r17, java.util.List<java.lang.String> r18, java.util.List<java.lang.String> r19, java.util.List<java.lang.String> r20, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, java.lang.String>> r21) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationUgcLoraHelper.LIZJ(android.content.Context, java.util.List, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
