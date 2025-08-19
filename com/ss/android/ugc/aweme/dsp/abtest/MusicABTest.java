package com.ss.android.ugc.aweme.dsp.abtest;

import X.C000D;
import X.C000E;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.abtest.IMusicABTest;

/* loaded from: classes.dex */
public final class MusicABTest implements IMusicABTest {
    public static MusicABTest createNewServiceImplInstanceForSPI() {
        return new MusicABTest();
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean getMiniLunaDiversionRoadOpt() {
        return ABManager.getInstance().getBooleanValue(true, "mini_luna_diversion_road_optimize", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public int getMusicGuideLunaAfterInstallAbTestValue() {
        return ABManager.getInstance().getIntValue(true, "guide_luna_after_installation", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public int getMusicianGuideUseLunaArtistAbTestValue() {
        return ABManager.getInstance().getIntValue(true, "musician_guide_use_luna_artist", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isDPPAddMusicAnchor() {
        return ABManager.getInstance().getBooleanValue(true, "related_detail_page_add_music_anchor", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isFeedGuideTouchAreaOpt() {
        return ABManager.getInstance().getBooleanValue(true, "luna_music_anchor_touch_area_opt", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isGuideOnInstallSuccessOpt() {
        return ABManager.getInstance().getBooleanValue(true, "luna_guide_on_session_install_success", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isLunaDownloadSmallPkgV2Opt() {
        return ABManager.getInstance().getBooleanValue(true, "luna_download_small_pkg_v2", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isMiniLunaDefaultPopupInterceptPlay() {
        return ABManager.getInstance().getBooleanValue(true, "mini_default_popup_intercept_auto_play", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isMiniLunaDefaultPopupShow() {
        return ABManager.getInstance().getBooleanValue(true, "mini_default_popup_show", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isMusicCardShareAweme() {
        return ABManager.getInstance().getBooleanValue(true, "music_card_share_aweme_opt", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isMusicDetailGPUOpt() {
        return ABManager.getInstance().getBooleanValue(true, "music_detail_gpu_opt", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isUseSessionInstall() {
        return ABManager.getInstance().getBooleanValue(true, "luna_use_session_install", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean lunaSessionInstallPreTimeOpt() {
        return ABManager.getInstance().getBooleanValue(true, "luna_session_install_pre_time_opt", 31744, false);
    }

    public boolean getWillUpdateDownloadCompliance() {
        if (ABManager.getInstance().getIntValue(true, "luna_download_compliance_update", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isTrackToMiniLunaGuide() {
        if (ABManager.getInstance().getIntValue(true, "video_runloop_click_scheme", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean isTrackUseMiniLunaGuideDialog() {
        if (ABManager.getInstance().getIntValue(true, "video_runloop_click_scheme", 31744, 0) == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean myMiniLunaVipQuit() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C000D c000d = C000E.LIZ;
        C000D c000d2 = (C000D) settingsManager.getValueSafely("mini_luna", C000D.class, c000d);
        if (c000d2 != null) {
            c000d = c000d2;
        }
        return c000d.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.abtest.IMusicABTest
    public boolean useMiniLuna() {
        if (ABManager.getInstance().getIntValue(true, "mini_luna_card", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    public static IMusicABTest createIMusicABTestbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicABTest.class, z);
        if (serviceFromMap != null) {
            return (IMusicABTest) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
