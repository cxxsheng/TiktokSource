package com.ss.android.ugc.aweme.shortvideo.recommend;

import X.C1776250wDM;
import X.C540660L2f;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public final class RecommendFrameCommonHelper {
    public static final RecommendFrameCommonHelper LIZ = new RecommendFrameCommonHelper();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static boolean LIZLLL;

    public static List LIZ(VideoPublishEditModel editMode) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(editMode, "editMode");
        ImageAlbumData imageAlbumData = editMode.getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(imageAlbumItems), AFLambdaS367S0000000_13.get$arr$(197)), AFLambdaS353S0000000_1.get$arr$(410)), AFLambdaS373S0000000_17.get$arr$(59)));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() <= i) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        float size = ((list.size() - 1) * 1.0f) / (i - 1);
        int i2 = i - 2;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                arrayList.add(list.get(MathKt__MathJVMKt.roundToInt(i3 * size)));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        arrayList.add(CollectionsKt___CollectionsKt.last(list));
        return arrayList;
    }

    public static File LIZLLL(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ);
        sb.append(File.separator);
        sb.append(i);
        sb.append(".jpg");
        File file = new File(StringBuilderCache.release(sb));
        C540660L2f.LJII(90, Bitmap.CompressFormat.JPEG, bitmap, file);
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.util.List<java.lang.String> r11, kotlin.coroutines.Continuation<? super java.lang.String> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1
            if (r0 == 0) goto La3
            r6 = r12
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1 r6 = (com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La3
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r0 = 1
            if (r1 == 0) goto L2d
            if (r1 != r0) goto Laa
            java.lang.Object r5 = r6.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = X.C0HQ2.LIZ(r5, r2)
            return r0
        L2d:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.String r5 = com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper.LIZJ
            r6.L$0 = r5
            r6.label = r0
            kotlin.coroutines.SafeContinuation r4 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r6)
            r4.<init>(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r11 == 0) goto L9c
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto L9c
            X.0TuJ r8 = new X.0TuJ
            r8.<init>()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            Y.ACallableS405S0100000_18 r1 = new Y.ACallableS405S0100000_18
            r0 = 2
            r1.<init>(r11, r0)
            bolts.Task r0 = bolts.Task.callInBackground(r1)
            java.lang.String r2 = "callInBackground(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r9.add(r0)
            Y.ACallableS405S0100000_18 r1 = new Y.ACallableS405S0100000_18
            r0 = 3
            r1.<init>(r11, r0)
            bolts.Task r0 = bolts.Task.callInBackground(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r9.add(r0)
            bolts.Task r2 = bolts.Task.whenAllResult(r9)
            Y.AContinuationS304S0200000_18 r1 = new Y.AContinuationS304S0200000_18
            r0 = 7
            r1.<init>(r8, r3, r0)
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR
            r2.continueWith(r1, r0)
        L8c:
            java.lang.Object r2 = r4.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L99
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L99:
            if (r2 != r7) goto L26
            return r7
        L9c:
            kotlin.Result.m1866constructorimpl(r1)
            r4.resumeWith(r1)
            goto L8c
        La3:
            com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1 r6 = new com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1
            r6.<init>(r10, r12)
            goto L12
        Laa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper.LJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static String LIZJ(int i, String srcPath) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        float f;
        float f2;
        Bitmap bitmapLIZLLL;
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        if (!FileUtils.LIZJ(srcPath)) {
            return null;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(srcPath, "rgba", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ);
            sb.append(File.separator);
            sb.append(i);
            sb.append(".jpg");
            File file = new File(StringBuilderCache.release(sb));
            if (VEUtils.ConvertRGBAToIMG(srcPath, file.getAbsolutePath(), VEUtils.Resolution.RES_720P, VEUtils.ImgType.Img_jpeg) != 0) {
                return null;
            }
            return file.getAbsolutePath();
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i2 = 1;
            options.inJustDecodeBounds = true;
            FileAdapterUtils.LIZLLL(srcPath, options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            f = 432.0f;
            if (i3 >= i4) {
                f2 = (i3 * 432.0f) / i4;
            } else {
                f2 = 432.0f;
                f = (i4 * 432.0f) / i3;
            }
            if (i4 > f || i3 > f2) {
                float f3 = 2;
                float f4 = f2 / f3;
                float f5 = f / f3;
                while (true) {
                    float f6 = i2;
                    if (f5 / f6 < f || f4 / f6 <= f2) {
                        break;
                    }
                    i2 *= 2;
                }
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i2;
            bitmapLIZLLL = FileAdapterUtils.LIZLLL(srcPath, options);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.rec2.rec11", "res9pic1", "java/lang/Throwable", ProfileManager.VERSION);
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            ToolsLogUtil.e(c1776250wDM, "src path:" + srcPath + ", exist:" + FileUtils.LIZJ(srcPath));
            StringBuilder sb2 = new StringBuilder("error:");
            sb2.append(Log.getStackTraceString(th));
            ToolsLogUtil.e(c1776250wDM, sb2.toString());
        }
        if (bitmapLIZLLL != null) {
            Matrix matrix = new Matrix();
            matrix.postScale(f2 / bitmapLIZLLL.getWidth(), f / bitmapLIZLLL.getHeight());
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZLLL, 0, 0, bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (!bitmapLIZLLL.isRecycled()) {
                bitmapLIZLLL.recycle();
            }
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
            return null;
        }
        return LIZLLL(i, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).getAbsolutePath();
    }
}
