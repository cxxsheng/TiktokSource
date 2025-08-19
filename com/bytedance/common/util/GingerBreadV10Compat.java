package com.bytedance.common.util;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;

/* loaded from: classes35.dex */
public class GingerBreadV10Compat {
    public static final BaseImpl IMPL = new V10Impl();

    public static Bitmap createVideoThumbnail(String str, int i, int i2) {
        return IMPL.createVideoThumbnail(str, i, i2);
    }

    public static class BaseImpl {
        public Bitmap createVideoThumbnail(String str, int i, int i2) {
            return ThumbnailUtils.createVideoThumbnail(str, i);
        }

        public Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
            return ThumbnailUtils.createVideoThumbnail(str, i);
        }
    }

    public static class V10Impl extends BaseImpl {
        /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[RETURN] */
        @Override // com.bytedance.common.util.GingerBreadV10Compat.BaseImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.graphics.Bitmap createVideoThumbnail(java.lang.String r9, int r10, int r11) throws java.io.IOException {
            /*
                r8 = this;
                java.lang.String r6 = "java/lang/RuntimeException"
                java.lang.String r5 = "1"
                java.lang.String r4 = "createVideoThumbnail"
                java.lang.String r3 = "c.b.com.uti.GingerBreadV10Compat$V10Impl"
                android.media.MediaMetadataRetriever r7 = new android.media.MediaMetadataRetriever
                r7.<init>()
                r2 = 0
                r7.setDataSource(r9)     // Catch: java.lang.RuntimeException -> L20 java.lang.IllegalArgumentException -> L28 java.lang.Throwable -> L3b
                r0 = -1
                android.graphics.Bitmap r1 = r7.getFrameAtTime(r0)     // Catch: java.lang.RuntimeException -> L20 java.lang.IllegalArgumentException -> L28 java.lang.Throwable -> L3b
                r7.release()     // Catch: java.lang.RuntimeException -> L1b
                goto L37
            L1b:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
                goto L37
            L20:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L3b
                r7.release()     // Catch: java.lang.RuntimeException -> L32
                goto L36
            L28:
                r1 = move-exception
                java.lang.String r0 = "java/lang/IllegalArgumentException"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L3b
                r7.release()     // Catch: java.lang.RuntimeException -> L32
                goto L36
            L32:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            L36:
                r1 = r2
            L37:
                if (r1 != 0) goto L3a
                return r2
            L3a:
                return r1
            L3b:
                r1 = move-exception
                r7.release()     // Catch: java.lang.RuntimeException -> L40
                throw r1
            L40:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.util.GingerBreadV10Compat.V10Impl.createVideoThumbnail(java.lang.String, int, int):android.graphics.Bitmap");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
        @Override // com.bytedance.common.util.GingerBreadV10Compat.BaseImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.graphics.Bitmap createVideoThumbnail(java.lang.String r9, int r10, int r11, int r12) throws java.io.IOException {
            /*
                r8 = this;
                java.lang.String r5 = "java/lang/RuntimeException"
                java.lang.String r4 = "1"
                java.lang.String r3 = "createVideoThumbnail"
                java.lang.String r2 = "c.b.com.uti.GingerBreadV10Compat$V10Impl"
                android.media.MediaMetadataRetriever r7 = new android.media.MediaMetadataRetriever
                r7.<init>()
                r6 = 0
                r7.setDataSource(r9)     // Catch: java.lang.RuntimeException -> L20 java.lang.IllegalArgumentException -> L28 java.lang.Throwable -> L40
                r0 = -1
                android.graphics.Bitmap r1 = r7.getFrameAtTime(r0)     // Catch: java.lang.RuntimeException -> L20 java.lang.IllegalArgumentException -> L28 java.lang.Throwable -> L40
                r7.release()     // Catch: java.lang.RuntimeException -> L1b
                goto L37
            L1b:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                goto L37
            L20:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)     // Catch: java.lang.Throwable -> L40
                r7.release()     // Catch: java.lang.RuntimeException -> L32
                goto L36
            L28:
                r1 = move-exception
                java.lang.String r0 = "java/lang/IllegalArgumentException"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L40
                r7.release()     // Catch: java.lang.RuntimeException -> L32
                goto L36
            L32:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            L36:
                r1 = r6
            L37:
                if (r1 != 0) goto L3a
                return r6
            L3a:
                r0 = 1
                android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r1, r11, r12, r0)
                return r0
            L40:
                r1 = move-exception
                r7.release()     // Catch: java.lang.RuntimeException -> L45
                throw r1
            L45:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.util.GingerBreadV10Compat.V10Impl.createVideoThumbnail(java.lang.String, int, int, int):android.graphics.Bitmap");
        }
    }

    public static Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
        return IMPL.createVideoThumbnail(str, i, i2, i3);
    }
}
