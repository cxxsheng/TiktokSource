package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("ec_comment_upload_compress_config")
/* loaded from: classes5.dex */
public final class ECCommentCompressHelper {

    @Group(isDefault = true, value = "默认不压缩")
    public static final ECCommentUploadCompressConfig LIZ = new ECCommentUploadCompressConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(98));

    public static final class ECCommentUploadCompressConfig implements Serializable {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("threshold_mb")
        public float thresholdMB;

        @SerializedName("lb_sample")
        public boolean useLbSample;

        @SerializedName("quality")
        public int quality = 80;

        @SerializedName("format")
        public String format = "jpeg";

        public final boolean getEnable() {
            return this.enable;
        }

        public final String getFormat() {
            return this.format;
        }

        public final int getQuality() {
            return this.quality;
        }

        public final float getThresholdMB() {
            return this.thresholdMB;
        }

        public final boolean getUseLbSample() {
            return this.useLbSample;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setFormat(String str) {
            this.format = str;
        }

        public final void setQuality(int i) {
            this.quality = i;
        }

        public final void setThresholdMB(float f) {
            this.thresholdMB = f;
        }

        public final void setUseLbSample(boolean z) {
            this.useLbSample = z;
        }
    }

    public static ECCommentUploadCompressConfig LJFF() {
        return (ECCommentUploadCompressConfig) LIZIZ.getValue();
    }

    public static Bitmap.CompressFormat LJ() {
        String format = LJFF().getFormat();
        if (format == null) {
            format = "jpeg";
        }
        int iHashCode = format.hashCode();
        if (iHashCode != 111145) {
            if (iHashCode != 3268712) {
                if (iHashCode == 3645340 && format.equals(LiveAudienceAvatarConfig.V2)) {
                    return Bitmap.CompressFormat.WEBP;
                }
            } else if (format.equals("jpeg")) {
                return Bitmap.CompressFormat.JPEG;
            }
        } else if (format.equals("png")) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    public static int LIZIZ(BitmapFactory.Options options) {
        int i = 1;
        if (LJFF().getUseLbSample()) {
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            if (i2 % 2 == 1) {
                i2++;
            }
            if (i3 % 2 == 1) {
                i3++;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, i3);
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, i3) / iCoerceAtLeast;
            double d = fCoerceAtMost;
            if (d > 0.5625d && fCoerceAtMost <= 1.0f) {
                if (iCoerceAtLeast >= 1664) {
                    if (iCoerceAtLeast < 4990) {
                        return 2;
                    }
                    if (iCoerceAtLeast < 10239) {
                        return 4;
                    }
                    return iCoerceAtLeast / OpenOptimizeTakePhotoMaxH.OPTION_H;
                }
                return 1;
            }
            if (d > 0.5d && d <= 0.5625d) {
                int i4 = iCoerceAtLeast / OpenOptimizeTakePhotoMaxH.OPTION_H;
                if (i4 != 0) {
                    return i4;
                }
                return 1;
            }
            return (int) Math.ceil(iCoerceAtLeast / (1280.0d / d));
        }
        while (true) {
            int i5 = options.outWidth;
            if (i5 < 1080) {
                return i;
            }
            options.outWidth = i5 / 2;
            options.outHeight /= 2;
            i *= 2;
        }
    }

    public static Pair LIZJ(File file) throws IOException {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(file);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            fileInputStream.close();
            if (options.outWidth > 0 && options.outHeight > 0) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = LIZIZ(options);
                options2.inPurgeable = true;
                FileInputStream fileInputStream2 = new FileInputStream(file);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream2, null, options2);
                fileInputStream2.close();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                return new Pair(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, "success");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decodeBitmap: o.outWidth=");
            sb.append(options.outWidth);
            sb.append(", o.outHeight=");
            sb.append(options.outHeight);
            return new Pair(null, StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.ECCommentCompressHelper", "decbit", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
            String message = e.getMessage();
            if (message == null) {
                message = "decodeBitmap_exception";
            }
            return new Pair(null, message);
        }
    }

    @JvmStatic
    public static final Pair<Boolean, String> LIZ(String str, String str2) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File fileLIZJ = FileHelper.LIZJ(str, true);
            if (fileLIZJ == null) {
                return new Pair<>(Boolean.FALSE, "createSrcFile_fail");
            }
            Pair pairLIZJ = LIZJ(fileLIZJ);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Bitmap bitmap = (Bitmap) pairLIZJ.getFirst();
            if (bitmap == null) {
                return new Pair<>(Boolean.FALSE, pairLIZJ.getSecond());
            }
            File fileLIZJ2 = FileHelper.LIZJ(str2, true);
            if (fileLIZJ2 == null) {
                return new Pair<>(Boolean.FALSE, "createFile_fail");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(fileLIZJ2);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            boolean zCompress = bitmap.compress(LJ(), LJFF().getQuality(), fileOutputStream);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decode cost: ");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb.append("ms, compress cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis3);
            sb.append("ms");
            ALog.i("ECCommentUploadCompressHelper", StringBuilderCache.release(sb));
            return new Pair<>(Boolean.valueOf(zCompress), "compress_complete");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.ECCommentCompressHelper", "com3", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
            ALog.e("MediaUtils-compress", e);
            Boolean bool = Boolean.FALSE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new Pair<>(bool, message);
        }
    }

    public static Pair LIZLLL(Context context, String str) throws IOException {
        if (context != null && str != null && str.length() != 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                Uri uri = Uri.parse(str);
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("decodeBitmapV2: openInputStream1 fail: srcUri=");
                    sb.append(str);
                    return new Pair(null, StringBuilderCache.release(sb));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                inputStreamOpenInputStream.close();
                if (options.outWidth > 0 && options.outHeight > 0) {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = LIZIZ(options);
                    options2.inJustDecodeBounds = false;
                    InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream2 == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("decodeBitmapV2: openInputStream2 fail: srcUri=");
                        sb2.append(str);
                        return new Pair(null, StringBuilderCache.release(sb2));
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream2, null, options2);
                    inputStreamOpenInputStream2.close();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("decodeBitmapV2: decodeStream fail: srcUri=");
                        sb3.append(str);
                        return new Pair(null, StringBuilderCache.release(sb3));
                    }
                    return new Pair(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, "success");
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("decodeBitmapV2: o.outWidth=");
                sb4.append(options.outWidth);
                sb4.append(", o.outHeight=");
                sb4.append(options.outHeight);
                return new Pair(null, StringBuilderCache.release(sb4));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.ECCommentCompressHelper", "decodeBitmapV2", "java/lang/Exception", ProfileManager.VERSION);
                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                String message = e.getMessage();
                if (message == null) {
                    message = "decodeBitmapV2_exception";
                }
                return new Pair(null, message);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("decodeBitmapV2: input invalid: srcUri=");
        sb5.append(str);
        sb5.append(", context=");
        sb5.append(context);
        return new Pair(null, StringBuilderCache.release(sb5));
    }
}
