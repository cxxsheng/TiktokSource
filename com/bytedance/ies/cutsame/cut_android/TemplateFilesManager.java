package com.bytedance.ies.cutsame.cut_android;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes19.dex */
public final class TemplateFilesManager {
    public static final /* synthetic */ int LIZ = 0;

    public enum Directory {
        VESDK("vesdk"),
        VEEDITOR("veeditor"),
        EFFECT_MANAGER("effectmanager"),
        EFFECT_MANAGER_MODEL("effectmodel"),
        MEDIA_CACHE("media_cache"),
        TEMPLATE_CACHE("template_cache"),
        TEMPLATE_WORKSPACE("workspace"),
        OUTPUT("output"),
        ARTIST_CACHE("artist_cache"),
        IMUSE_CACHE("imuse_cache"),
        LOCAL_ALGORITHM_CACHE("local_algorithm_cache"),
        MATTING_CACHE("matting_cache");

        public final String dirName;

        public final String getDirName() {
            return this.dirName;
        }

        Directory(String str) {
            this.dirName = str;
        }
    }

    public static String LIZ(String sourceStr) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(sourceStr, "sourceStr");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = sourceStr.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            String str = String.format("%032x", Arrays.copyOf(new Object[]{new BigInteger(1, messageDigest.digest(bytes))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            return str;
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.cut27.TemplateFilesManager", "digestStringSafe", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return Intrinsics.stringPlus("TS_", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static String LIZIZ(Context context, Directory directory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directory, "directory");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Intrinsics.stringPlus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), "/cutsame"));
        sb.append('/');
        sb.append(directory.getDirName());
        String strRelease = StringBuilderCache.release(sb);
        new File(strRelease).mkdirs();
        return strRelease;
    }
}
