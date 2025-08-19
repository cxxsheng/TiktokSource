package com.ss.android.ugc.aweme.music.detail;

import X.C1337470kne;
import X.C1337510kni;
import X.C1338560kpP;
import X.C2194201AnP;
import X.C5622020z;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes22.dex */
public final class MusicDetailHeaderService implements IMusicDetailHeaderService {
    public static volatile MusicDetailHeaderService LIZIZ;

    public static MusicDetailHeaderService LJIIIZ() {
        if (LIZIZ == null) {
            synchronized (MusicDetailHeaderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicDetailHeaderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final C1337510kni LJFF() {
        return new C1337510kni();
    }

    public static IMusicDetailHeaderService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDetailHeaderService.class, false);
        if (serviceFromMap != null) {
            return (IMusicDetailHeaderService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final void LIZ(String lunaSongId) {
        Intrinsics.checkNotNullParameter(lunaSongId, "lunaSongId");
        ((IDspPluginGlueService) ServiceManagerExt.getOrDefault((KClass<C2194201AnP>) Reflection.getOrCreateKotlinClass(IDspPluginGlueService.class), C2194201AnP.LIZ)).LIZ(lunaSongId);
    }

    public static boolean LJII(Music music) {
        MusicDiversion musicDiversion;
        IMusicDetailHeaderService.LIZ.getClass();
        List<Integer> value = IMusicDetailHeaderService.Companion.LIZIZ.getValue();
        MusicDiversion musicDiversion2 = music.musicDiversion;
        Integer numValueOf = null;
        if (musicDiversion2 != null) {
            numValueOf = Integer.valueOf(musicDiversion2.getScene());
        }
        if (CollectionsKt___CollectionsKt.contains(value, numValueOf) && (musicDiversion = music.musicDiversion) != null && musicDiversion.getLunaSongId() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final boolean LIZJ(MDMusic mDMusic) {
        String lunaSongId;
        MusicDiversion musicDiversion;
        String mediaType = null;
        if (mDMusic != null) {
            MusicDiversion musicDiversion2 = mDMusic.musicDiversion;
            if (musicDiversion2 != null) {
                lunaSongId = musicDiversion2.getLunaSongId();
            } else {
                lunaSongId = null;
            }
            if (lunaSongId == null) {
                if (mDMusic != null && (musicDiversion = mDMusic.musicDiversion) != null && musicDiversion.getLunaSongId() != null) {
                    MusicDiversion musicDiversion3 = mDMusic.musicDiversion;
                    if (musicDiversion3 != null) {
                        mediaType = musicDiversion3.getMediaType();
                    }
                    if (!Intrinsics.areEqual(mediaType, NetMediaType.MV.getServerValue())) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final boolean LIZLLL(Music music) {
        String lunaSongId;
        MusicDiversion musicDiversion = music.musicDiversion;
        if (musicDiversion != null) {
            lunaSongId = musicDiversion.getLunaSongId();
        } else {
            lunaSongId = null;
        }
        if ((lunaSongId != null && !GuideUseLunaUtils.LJIL(false)) || (LJII(music) && GuideUseLunaUtils.LJIL(false))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final boolean LJ(Music music) {
        MusicDiversion musicDiversion = music.musicDiversion;
        String mediaType = null;
        if (musicDiversion != null) {
            mediaType = musicDiversion.getMediaType();
        }
        if (!Intrinsics.areEqual(mediaType, NetMediaType.MV.getServerValue())) {
            return false;
        }
        MusicDiversion musicDiversion2 = music.musicDiversion;
        if ((musicDiversion2 == null || musicDiversion2.getLunaSongId() == null || GuideUseLunaUtils.LJIL(false)) && (!LJII(music) || !GuideUseLunaUtils.LJIL(false))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.music.detail.IMusicDetailHeaderService
    public final boolean LJI(Music music) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(music, "music");
        MusicDiversion musicDiversion = music.musicDiversion;
        if (musicDiversion != null && musicDiversion.getScene() == 3) {
            if (GuideUseLunaUtils.LJIL(false)) {
                C5622020z c5622020z = C5622020z.LJ;
                synchronized (c5622020z) {
                    zContains = c5622020z.LIZ().contains(c5622020z.LIZ);
                }
                if (zContains) {
                    long jLongValue = c5622020z.LIZJ().longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1337470kne c1337470kne = (C1337470kne) SettingsManager.getInstance().getValueSafely("music_detail_header_luna_config", C1337470kne.class, null);
                    if (c1337470kne == null) {
                        c1337470kne = C1338560kpP.LIZ;
                    }
                    float fLIZ = c1337470kne.LIZ() * 3600000;
                    long j = jCurrentTimeMillis - jLongValue;
                    if (j <= 0 || j > fLIZ) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
