package com.bytedance.ies.bullet.kit.resourceloader;

import android.content.res.AssetManager;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class ResourceLoaderUtils {
    public static final ResourceLoaderUtils INSTANCE = new ResourceLoaderUtils();
    public static final Pattern LIZ;
    public static final char[] LIZIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^/obj/[^/]+/[^/]+/gecko/resource");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(patternStr)");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
        LIZIZ = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static String LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            String strLJ = LJ(uri, "a_surl");
            if (strLJ == null) {
                String strLJ2 = LJ(uri, "surl");
                if (strLJ2 == null) {
                    return LJ(uri, "url");
                }
                return strLJ2;
            }
            return strLJ;
        }
        return uri.toString();
    }

    public static String LJFF(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= bArr.length) {
                int i = length * 2;
                char[] cArr = new char[i];
                int i2 = 0;
                for (byte b : bArr) {
                    int i3 = b & 255;
                    int i4 = i2 + 1;
                    char[] cArr2 = LIZIZ;
                    cArr[i2] = cArr2[i3 >> 4];
                    i2 = i4 + 1;
                    cArr[i4] = cArr2[i3 & 15];
                }
                return new String(cArr, 0, i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    public static String LIZLLL(String str) {
        boolean z;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    byte[] bytes = str.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    messageDigest.update(bytes);
                    return LJFF(messageDigest.digest());
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res15", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final WebResourceResponse loadLocalDiskResponse(String str) {
        boolean z;
        if (str != null) {
            try {
                File file = new File(str);
                if (file.exists() && !file.isDirectory()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    file = null;
                }
                if (file != null) {
                    return LIZJ(new FileInputStream(file), INSTANCE.getMimeType(str));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.res15", "lolocdis3res1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        Result.m1866constructorimpl(null);
        return null;
    }

    public final String getMimeType(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".js", false, 2, null)) {
            return "application/x-javascript";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".json", false, 2, null)) {
            return "application/json";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".css", false, 2, null)) {
            return "text/css";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".html", false, 2, null)) {
            return "text/html";
        }
        if (StringsKt__StringsJVMKt.endsWith$default(url, ".ico", false, 2, null)) {
            return "image/x-icon";
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(url, ".jpeg", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(url, ".jpg", false, 2, null)) {
            if (StringsKt__StringsJVMKt.endsWith$default(url, ".png", false, 2, null)) {
                return "image/png";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(url, ".gif", false, 2, null)) {
                return "image/gif";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(url, ".woff", false, 2, null)) {
                return "font/woff";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(url, ".svg", false, 2, null)) {
                return "image/svg+xml";
            }
            if (StringsKt__StringsJVMKt.endsWith$default(url, ".ttf", false, 2, null)) {
                return "font/ttf";
            }
            return "";
        }
        return "image/jpeg";
    }

    public static String LJ(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            return uri.getQueryParameter(key);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.res15", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final WebResourceResponse loadLocalAssetResponse(AssetManager assetManager, String str) {
        if (assetManager != null && str != null && str.length() != 0) {
            return LIZJ(assetManager.open(str), getMimeType(str));
        }
        return null;
    }

    public static WebResourceResponse LIZJ(InputStream inputStream, String str) {
        if (inputStream != null) {
            try {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", "*");
                if (Intrinsics.areEqual("font/ttf", str)) {
                    return new WebResourceResponse(str, "", CameraPositionSearchWaitTime.DEFAULT, "OK", map, inputStream);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(str, "", inputStream);
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.res15", "lolocres1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static String LIZ(ResourceInfo input, TaskConfig config) {
        String bundle;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        if (StringsKt__StringsJVMKt.startsWith$default(config.getBundle(), "/", false, 2, null)) {
            bundle = config.getBundle().substring(1);
            Intrinsics.checkNotNullExpressionValue(bundle, "substring(...)");
        } else {
            bundle = config.getBundle();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(config.getAccessKey());
        sb.append('_');
        sb.append(config.getChannel());
        sb.append('_');
        sb.append(bundle);
        return StringBuilderCache.release(sb);
    }
}
