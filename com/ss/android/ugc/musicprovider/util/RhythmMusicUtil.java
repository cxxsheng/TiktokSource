package com.ss.android.ugc.musicprovider.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class RhythmMusicUtil {
    public static final String MUSIC_RHYTHM_DIR;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMusicExternalServiceKt.LIZ().LIZIZ().LIZIZ());
        sb.append("rhythm/");
        MUSIC_RHYTHM_DIR = StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MUSIC_RHYTHM_DIR);
        sb.append(LIZIZ(str));
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        String string = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            string = JSONObjectProtectorUtils.getString(new JSONObject(str), "image_beats_url");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.mus.uti.rhy", "gimbea3dowur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return string;
        }
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("ImageBeat");
        sb.append(DigestUtils.md5Hex(StringBuilderCache.release(sb2)));
        sb.append(".json");
        return StringBuilderCache.release(sb);
    }
}
