package com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand;

import O.O;
import X.C1898770zOy;
import X.C1FNM;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ContentUnderstandingUtils {
    public static String LIZJ;
    public static String LJ;
    public static List<String> LJFF;
    public static final ContentUnderstandingUtils LIZ = new ContentUnderstandingUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(433));
    public static final Integer LIZLLL = 0;

    public static String LIZ(String str) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        options.inSampleSize = Math.max((int) Math.max(options.outWidth / 224.0f, options.outHeight / 224.0f), 1);
        options.inJustDecodeBounds = false;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 224, 224, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            File fileLIZ = C1898770zOy.LIZ(C1FNM.LIZJ.LIZ, false);
            fileLIZ.mkdirs();
            try {
                File fileCreateTempFile = File.createTempFile("compressed_224_", ".jpg", fileLIZ);
                Intrinsics.checkNotNull(fileCreateTempFile);
                FileOutputStream fileOutputStreamLJ = C1898770zOy.LJ(fileCreateTempFile);
                Throwable th = null;
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStreamLJ);
                    CloseableKt.closeFinally(fileOutputStreamLJ, null);
                    String absolutePath = fileCreateTempFile.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return absolutePath;
                } finally {
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec2.contentunderstand.ContentUnderstandingUtils", "com3im", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw new IOException(O.C("无法创建临时文件: ", e.getMessage()), e);
            }
        } else {
            throw new IOException("无法解码图片");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r8, kotlin.coroutines.Continuation<? super java.util.List<X.C425020Gen>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$1
            if (r0 == 0) goto L4d
            r6 = r9
            com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$1 r6 = (com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4d
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L29
            if (r0 != r4) goto L53
            java.lang.Object r3 = r6.L$0
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            T r0 = r3.element
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.element = r0
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$2 r1 = new com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$2
            r0 = 0
            r1.<init>(r8, r3, r0)
            r6.L$0 = r3
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L26
            return r5
        L4d:
            com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$1 r6 = new com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils$getImageBytesData$1
            r6.<init>(r7, r9)
            goto L12
        L53:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingUtils.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
