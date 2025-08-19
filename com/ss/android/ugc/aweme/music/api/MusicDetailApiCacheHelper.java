package com.ss.android.ugc.aweme.music.api;

import X.C1292890jdk;
import X.C1335550kkY;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.music.model.MusicDiversionRequestParams;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class MusicDetailApiCacheHelper {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    @JvmStatic
    public static final String LIZ() {
        String str;
        MusicDiversionRequestParams musicDiversionRequestParams = new MusicDiversionRequestParams();
        if (DspBaseHelper.LJIIJ().LJFF(true)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        musicDiversionRequestParams.setInstallLuna(str);
        return FormatExtensionKtKt.toJSONString(musicDiversionRequestParams);
    }

    static {
        MusicDetailApiCacheHelper musicDetailApiCacheHelper = new MusicDetailApiCacheHelper();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(414));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(416));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(417));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(415));
        EventBusWrapper.register(musicDetailApiCacheHelper);
    }

    @Subscribe
    public final void onMusicCollect(C1335550kkY event) {
        MusicModel musicModel;
        String musicId;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZJ, "music_detail") && (musicModel = event.LIZIZ) != null && (musicId = musicModel.getMusicId()) != null) {
            ((ConcurrentHashMap) LIZLLL.getValue()).put(musicId, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    @JvmStatic
    public static final C1292890jdk LIZIZ(String str) {
        if (str == null) {
            return (C1292890jdk) LIZJ.getValue();
        }
        Long l = (Long) ((ConcurrentHashMap) LIZLLL.getValue()).get(str);
        if (l != null) {
            if (SystemClock.elapsedRealtime() - l.longValue() > 15000) {
                return (C1292890jdk) LIZIZ.getValue();
            }
            return (C1292890jdk) LIZJ.getValue();
        }
        return (C1292890jdk) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZJ(String str) {
        if (str != null) {
            ((ConcurrentHashMap) LIZLLL.getValue()).remove(str);
        }
        Lazy lazy = LIZLLL;
        if (!((ConcurrentHashMap) lazy.getValue()).isEmpty()) {
            Iterator it = ((ConcurrentHashMap) lazy.getValue()).entrySet().iterator();
            while (it.hasNext()) {
                if (SystemClock.elapsedRealtime() - ((Number) ((Map.Entry) it.next()).getValue()).longValue() > 15000) {
                    it.remove();
                }
            }
        }
    }
}
