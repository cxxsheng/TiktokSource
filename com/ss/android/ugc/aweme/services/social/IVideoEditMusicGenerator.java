package com.ss.android.ugc.aweme.services.social;

import X.C432510Gqs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface IVideoEditMusicGenerator {
    public static final Companion Companion = Companion.$$INSTANCE;

    Observable<Music> getMusic();

    /* loaded from: classes10.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String DELIVERED_MUSIC_EXTRA_FLAG;

        static {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("delivered_music_extra_flag", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.so.IVideoEditMusicGenerator$Companion", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C432510Gqs.LIZIZ, e);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            DELIVERED_MUSIC_EXTRA_FLAG = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }

        public final Music createDeliveredMusic(long j) {
            Music music = new Music();
            music.setMid(String.valueOf(j));
            music.setId(j);
            music.setExtra(DELIVERED_MUSIC_EXTRA_FLAG);
            return music;
        }

        public final boolean isDeliveredMusic(Music music) {
            if (music != null && !TextUtils.isEmpty(music.getExtra()) && Intrinsics.areEqual(music.getExtra(), DELIVERED_MUSIC_EXTRA_FLAG) && !TextUtils.isEmpty(music.getMid())) {
                return true;
            }
            return false;
        }
    }
}
