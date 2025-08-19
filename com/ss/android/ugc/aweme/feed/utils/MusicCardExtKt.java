package com.ss.android.ugc.aweme.feed.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.MusicCardInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class MusicCardExtKt {
    public static final boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getAwemeType() == 155) {
            return true;
        }
        return false;
    }

    public static final EventMapBuilder appendMusicCardParams(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (aweme != null && LIZIZ(aweme)) {
            Music music = aweme.getMusic();
            if (music != null) {
                eventMapBuilder.appendParam("music_id", music.getId());
            }
            MusicCardInfo musicCardInfo = aweme.musicCardInfo;
            if (musicCardInfo != null && (str = musicCardInfo.songId) != null) {
                eventMapBuilder.appendParam("meta_song_id", str);
            } else if (aweme.musicCardInfo == null) {
                eventMapBuilder.appendParam("meta_song_id", -1);
            } else {
                eventMapBuilder.appendParam("meta_song_id", -2);
            }
            eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        }
        return eventMapBuilder;
    }

    public static final void LIZ(JSONObject jSONObject, Aweme aweme) {
        JSONObject jSONObjectPut;
        String str;
        JSONObject jSONObjectPut2;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (aweme != null && LIZIZ(aweme)) {
            try {
                Music music = aweme.getMusic();
                if (music != null) {
                    jSONObjectPut2 = jSONObject.put("music_id", music.getId());
                } else {
                    jSONObjectPut2 = null;
                }
                Result.m1866constructorimpl(jSONObjectPut2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.mus25", "apmucarp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                MusicCardInfo musicCardInfo = aweme.musicCardInfo;
                if (musicCardInfo == null || (str = musicCardInfo.songId) == null || (jSONObjectPut = jSONObject.put("meta_song_id", str)) == null) {
                    if (aweme.musicCardInfo == null) {
                        jSONObjectPut = jSONObject.put("meta_song_id", -1);
                    } else {
                        jSONObjectPut = jSONObject.put("meta_song_id", -2);
                    }
                }
                Result.m1866constructorimpl(jSONObjectPut);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ut.mus25", "apmucarp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                Result.m1866constructorimpl(jSONObject.put("aweme_type", String.valueOf(aweme.getAwemeType())));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.f.ut.mus25", "apmucarp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }
}
