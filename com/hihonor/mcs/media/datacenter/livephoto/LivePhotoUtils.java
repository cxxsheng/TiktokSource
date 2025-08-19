package com.hihonor.mcs.media.datacenter.livephoto;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.motion.core.LivePhotoCore;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes30.dex */
public class LivePhotoUtils {
    public static boolean useMotionPhoto;

    static {
        try {
            useMotionPhoto = LivePhotoCore.useMotionPhoto();
        } catch (Throwable unused) {
        }
    }

    public static boolean isSupportLivePhotoPlay() {
        if (Build.VERSION.SDK_INT <= 33 || !"HONOR".equals(Build.MANUFACTURER)) {
            return false;
        }
        return true;
    }

    public static LivePhoto decode(String str) throws FileNotFoundException {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                if (HnLivePhotoUtils.isLivePhoto(str)) {
                    return HnLivePhotoUtils.decode(str);
                }
                if (useMotionPhoto) {
                    return MotionPhotoUtils.decode(str);
                }
                return null;
            }
            throw new FileNotFoundException("Invalid file path or file does not exist");
        }
        throw new NullPointerException("input param is invalid");
    }

    public static InputStream extractImageStream(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (HnLivePhotoUtils.isLivePhoto(str)) {
                return HnLivePhotoUtils.extractImageStream(str);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractImageStream(str);
            }
            return null;
        }
        throw new NullPointerException("path is invalid");
    }

    public static InputStream extractVideoStream(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (HnLivePhotoUtils.isLivePhoto(str)) {
                return HnLivePhotoUtils.extractVideoStream(str);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractVideoStream(str);
            }
            return null;
        }
        throw new NullPointerException("path is invalid");
    }

    public static boolean isLivePhoto(String str) throws FileNotFoundException {
        if (!TextUtils.isEmpty(str)) {
            if (new File(str).exists()) {
                boolean zIsLivePhoto = HnLivePhotoUtils.isLivePhoto(str);
                if (!zIsLivePhoto && useMotionPhoto) {
                    return MotionPhotoUtils.isLivePhoto(str);
                }
                return zIsLivePhoto;
            }
            throw new FileNotFoundException("file not exists");
        }
        throw new NullPointerException("input param is invalid");
    }

    public static boolean encode(File file, LivePhoto livePhoto) {
        if (Utils.validateFile(file) && Utils.validateParameters(livePhoto)) {
            if (useMotionPhoto) {
                return MotionPhotoUtils.encode(file, livePhoto);
            }
            return HnLivePhotoUtils.encode(file, livePhoto);
        }
        return false;
    }

    public static boolean isLivePhoto(Context context, Uri uri) {
        if (context != null && uri != null) {
            boolean zIsLivePhoto = HnLivePhotoUtils.isLivePhoto(context, uri);
            if (!zIsLivePhoto && useMotionPhoto) {
                return MotionPhotoUtils.isLivePhoto(context, uri);
            }
            return zIsLivePhoto;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static boolean extractVideo(String str, File file) throws FileNotFoundException {
        if (!TextUtils.isEmpty(str) && file != null) {
            File file2 = new File(str);
            if (file2.exists() && file2.isFile()) {
                if (HnLivePhotoUtils.isLivePhoto(str)) {
                    return HnLivePhotoUtils.extractVideo(str, file);
                }
                if (useMotionPhoto) {
                    return MotionPhotoUtils.extractVideo(str, file);
                }
                return false;
            }
            throw new FileNotFoundException("Invalid file path or file does not exist");
        }
        throw new NullPointerException("input param is invalid");
    }

    public static LivePhoto decode(Context context, Uri uri) {
        if (context != null && uri != null) {
            if (HnLivePhotoUtils.isLivePhoto(context, uri)) {
                return HnLivePhotoUtils.decode(context, uri);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.decode(context, uri);
            }
            return null;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static boolean extractImage(String str, File file) {
        if (!TextUtils.isEmpty(str) && file != null) {
            if (HnLivePhotoUtils.isLivePhoto(str)) {
                return HnLivePhotoUtils.extractImage(str, file);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractImage(str, file);
            }
            return false;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static InputStream extractImageStream(Context context, Uri uri) {
        if (context != null && uri != null) {
            if (HnLivePhotoUtils.isLivePhoto(context, uri)) {
                return HnLivePhotoUtils.extractImageStream(context, uri);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractImageStream(context, uri);
            }
            return null;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static InputStream extractVideoStream(Context context, Uri uri) {
        if (context != null && uri != null) {
            if (HnLivePhotoUtils.isLivePhoto(context, uri)) {
                return HnLivePhotoUtils.extractVideoStream(context, uri);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractVideoStream(context, uri);
            }
            return null;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static boolean extractImage(Context context, Uri uri, File file) {
        if (context != null && uri != null && file != null) {
            if (HnLivePhotoUtils.isLivePhoto(context, uri)) {
                return HnLivePhotoUtils.extractImage(context, uri, file);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractImage(context, uri, file);
            }
            return false;
        }
        throw new NullPointerException("input param is invalid");
    }

    public static boolean extractVideo(Context context, Uri uri, File file) {
        if (context != null && uri != null && file != null) {
            if (HnLivePhotoUtils.isLivePhoto(context, uri)) {
                return HnLivePhotoUtils.extractVideo(context, uri, file);
            }
            if (useMotionPhoto) {
                return MotionPhotoUtils.extractVideo(context, uri, file);
            }
            return false;
        }
        throw new NullPointerException("input param is invalid");
    }
}
