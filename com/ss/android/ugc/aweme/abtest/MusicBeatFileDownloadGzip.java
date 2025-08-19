package com.ss.android.ugc.aweme.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("music_beat_file_download_gzip")
/* loaded from: classes.dex */
public final class MusicBeatFileDownloadGzip {
    static {
        new MusicBeatFileDownloadGzip();
    }

    @JvmStatic
    public static final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "music_beat_file_download_gzip", 31744, false);
    }
}
