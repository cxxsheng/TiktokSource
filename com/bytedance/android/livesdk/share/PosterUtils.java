package com.bytedance.android.livesdk.share;

import O.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PosterUtils {
    public static final PosterUtils INSTANCE = new PosterUtils();
    public static final String LIZ;

    static {
        String strRelease;
        if (Build.VERSION.SDK_INT >= 30) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb.append('/');
            sb.append(Environment.DIRECTORY_DCIM);
            sb.append("/Camera/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath());
            sb2.append("/Camera/");
            strRelease = StringBuilderCache.release(sb2);
        }
        LIZ = strRelease;
    }

    @JvmStatic
    public static final Uri LIZIZ(Context context, Bitmap bitmap, String str) throws FileNotFoundException {
        if (bitmap == null || context == null) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            Uri uriLIZ = BdMediaFileSystem.LIZ(context, StringBuilderCache.release(sb), "image/png");
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriLIZ);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            bitmap.compress(compressFormat, 100, outputStreamOpenOutputStream);
            return uriLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha.pos1", "guri", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("save bitmap failure: ");
            sb2.append(e.getMessage());
            ALogger.d("ttlive_poster", StringBuilderCache.release(sb2));
            return null;
        }
    }

    @JvmStatic
    public static final String saveImg(Context context, Bitmap bitmap, String str) throws FileNotFoundException {
        String strRelease = "";
        if (bitmap != null && context != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                sb.append('_');
                sb.append(System.currentTimeMillis());
                sb.append(".png");
                String strRelease2 = StringBuilderCache.release(sb);
                OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(BdMediaFileSystem.LIZ(context, strRelease2, "image/png"));
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                Intrinsics.checkNotNull(outputStreamOpenOutputStream);
                bitmap.compress(compressFormat, 100, outputStreamOpenOutputStream);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LIZ);
                sb2.append(strRelease2);
                strRelease = StringBuilderCache.release(sb2);
                return strRelease;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sha.pos1", "saimg", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("save bitmap failure: ");
                sb3.append(e.getMessage());
                ALogger.d("ttlive_poster", StringBuilderCache.release(sb3));
            }
        }
        return strRelease;
    }

    @JvmStatic
    public static final Bitmap LIZ(View view, int i, Rect rect, float f) {
        if (view == null) {
            return null;
        }
        try {
            int i2 = (int) f;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((view.getWidth() * i2) + rect.left + rect.right, (view.getHeight() * i2) + rect.top + rect.bottom, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(i);
            canvas.translate(rect.left, rect.top);
            canvas.scale(f, f);
            view.draw(canvas);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha.pos1", "capvwba", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.d("ttlive_poster", O.C("draw bitmap failure: ", e.getMessage()));
            return null;
        }
    }

    public static Bitmap captureView$default(View view, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        if (view != null) {
            try {
                int i2 = (int) f;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth() * i2, view.getHeight() * i2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                canvas.scale(f, f);
                view.draw(canvas);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sha.pos1", "capv", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("ttlive_poster", O.C("draw bitmap failure: ", e.getMessage()));
            }
        }
        return null;
    }

    @JvmStatic
    public static final Bitmap getCacheViewWithBg(View view, int i, Rect position, float f, int i2) {
        Intrinsics.checkNotNullParameter(position, "position");
        Bitmap bitmapLIZ = null;
        if (view == null) {
            return null;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            bitmapLIZ = LIZ(view, i, position, f);
            return bitmapLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sha.pos1", "gcavwbg", "java/lang/Throwable", ProfileManager.VERSION);
            return bitmapLIZ;
        }
    }

    public final Uri clipBitmapAndSave(Context context, String name, View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Bitmap bitmapCaptureView$default = captureView$default(view, 0.0f, 2, null);
            if (bitmapCaptureView$default != null) {
                INSTANCE.getClass();
                if (i3 > bitmapCaptureView$default.getWidth()) {
                    i3 = bitmapCaptureView$default.getWidth();
                }
                if (i4 > bitmapCaptureView$default.getHeight()) {
                    i4 = bitmapCaptureView$default.getHeight();
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCaptureView$default, i, i2, i3, i4);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                return LIZIZ(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, name);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sha.pos1", "cli1bitandsa", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clipBitmapAndSave failure: ");
            sb.append(e.getMessage());
            ALogger.d("ttlive_poster", StringBuilderCache.release(sb));
        }
        return null;
    }
}
