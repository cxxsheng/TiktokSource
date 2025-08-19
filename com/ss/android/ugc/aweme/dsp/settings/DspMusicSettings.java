package com.ss.android.ugc.aweme.dsp.settings;

import X.C01BM;
import X.C1337470kne;
import X.C1337900koL;
import X.C1338400kp9;
import X.C1338560kpP;
import X.C2191851Ajc;
import X.C2191861Ajd;
import X.C2192941AlN;
import X.C2196041AqN;
import X.C2196051AqO;
import X.C2196061AqP;
import X.C2196691ArQ;
import X.C2196751ArW;
import X.C2196801Arb;
import X.C2196811Arc;
import X.C2199491Avw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogOptSettingsStruct;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.settings.IDspMusicSettings;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspMusicSettings implements IDspMusicSettings {
    public static DspMusicSettings LJIIJJI() {
        return new DspMusicSettings();
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C1337900koL LJIIIIZZ() {
        return C1338400kp9.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final int LJ() {
        Lazy lazy = GuideUseLunaCommentPrioritySettings.LIZ;
        return ((Number) GuideUseLunaCommentPrioritySettings.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final long LJII() {
        return SettingsManager.getInstance().getLongValue("is_luna_install_cache_time", 600000L);
    }

    public static IDspMusicSettings LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDspMusicSettings.class, false);
        if (serviceFromMap != null) {
            return (IDspMusicSettings) serviceFromMap;
        }
        return new DspMusicSettings();
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C2191851Ajc LIZIZ() {
        C2191851Ajc c2191851Ajc = (C2191851Ajc) SettingsManager.getInstance().getValueSafely("collection_music_guide_use_luna_config", C2191851Ajc.class, null);
        if (c2191851Ajc == null) {
            return C2191861Ajd.LIZ;
        }
        return c2191851Ajc;
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C1337470kne LIZLLL() {
        C1337470kne c1337470kne = (C1337470kne) SettingsManager.getInstance().getValueSafely("music_detail_header_luna_config", C1337470kne.class, null);
        if (c1337470kne == null) {
            return C1338560kpP.LIZ;
        }
        return c1337470kne;
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C2196061AqP LJFF() {
        C2196061AqP c2196061AqP = C2196811Arc.LIZ;
        C2196061AqP c2196061AqP2 = (C2196061AqP) SettingsManager.getInstance().getValueSafely("music_guide_use_luna_config", C2196061AqP.class, null);
        if (c2196061AqP2 == null) {
            return C2196811Arc.LIZ;
        }
        return c2196061AqP2;
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C2199491Avw LJI() {
        C2199491Avw c2199491Avw = (C2199491Avw) SettingsManager.getInstance().getValueSafely("slider_musician_center", C2199491Avw.class, C2196751ArW.LIZIZ);
        if (c2199491Avw == null) {
            return C2196751ArW.LIZ;
        }
        return c2199491Avw;
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C2192941AlN LJIIIZ() {
        C2192941AlN c2192941AlN = (C2192941AlN) SettingsManager.getInstance().getValueSafely("music_resource_settings", C2192941AlN.class, null);
        if (c2192941AlN == null) {
            return C2196801Arb.LIZ;
        }
        return c2192941AlN;
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final C2196041AqN LIZJ(ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene) {
        C2196051AqO c2196051AqO = C2196691ArQ.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2196051AqO c2196051AqO2 = C2196691ArQ.LIZ;
        C2196051AqO c2196051AqO3 = (C2196051AqO) settingsManager.getValueSafely("mini_luna_bottom_btn_config", C2196051AqO.class, c2196051AqO2);
        if (c2196051AqO3 != null) {
            c2196051AqO2 = c2196051AqO3;
        }
        return c2196051AqO2.LIZ(showFeedDiversionBottomBarScene);
    }

    @Override // com.ss.android.ugc.aweme.settings.IDspMusicSettings
    public final GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct LIZ(GuideUseLunaDialogScene dialogScene) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(dialogScene, "dialogScene");
        HashMap map = (HashMap) SettingsManager.getInstance().getValueSafely("music_guide_use_luna_dialog_config", HashMap.class, C01BM.LIZ);
        HashMap map2 = new HashMap();
        map2.put("common", new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct());
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct.setMiniEntryType(1);
        map2.put("feed", guideUseLunaDialogSettingsStruct);
        map2.put("dsp_player", new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct());
        map2.put("music_detail", new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct());
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct2 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct2.setMiniEntryType(1);
        map2.put(UGCMonitor.EVENT_COMMENT, guideUseLunaDialogSettingsStruct2);
        map2.put("search", new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct());
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct3 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct3.setStyle(6);
        map2.put("dsp_my_luna_banner", guideUseLunaDialogSettingsStruct3);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct4 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct4.setStyle(7);
        String str4 = "下载汽水听更高音质版本";
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str = "下载汽水听更高音质版本";
        } else {
            str = "去汽水听更高音质版本";
        }
        guideUseLunaDialogSettingsStruct4.setNewUserBtnText(str);
        if (!DownloadComplianceKeysButtonTextChange.LIZ()) {
            str4 = "去汽水听更高音质版本";
        }
        guideUseLunaDialogSettingsStruct4.setOldUserBtnText(str4);
        map2.put("mini_bottom_bar", guideUseLunaDialogSettingsStruct4);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct5 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct5.setStyle(6);
        map2.put("collection", guideUseLunaDialogSettingsStruct5);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct6 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct6.setMiniEntryType(1);
        map2.put("video_bottom_luna_bar", guideUseLunaDialogSettingsStruct6);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct7 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        if (!DownloadComplianceKeysButtonTextChange.LIZ()) {
            str2 = "去汽水听高清音质版本";
        } else {
            str2 = "下载汽水听高清音质版本";
        }
        guideUseLunaDialogSettingsStruct7.setNewUserBtnText(str2);
        guideUseLunaDialogSettingsStruct7.setOldUserBtnText("去汽水听高清音质版本");
        map2.put("mini_cover_anchor", guideUseLunaDialogSettingsStruct7);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct8 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct8.setStyle(7);
        map2.put("me_tab_export_luna_btn", guideUseLunaDialogSettingsStruct8);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct9 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct9.setMiniEntryType(1);
        map2.put("music_card_song_title", guideUseLunaDialogSettingsStruct9);
        map2.put("mini_default_popup", new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct());
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct10 = new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct10.setStyle(14);
        String str5 = "免费听完整版";
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str3 = "下载汽水免费听完整版";
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            str3 = "免费听完整版";
        } else {
            str3 = "去汽水免费听完整版";
        }
        guideUseLunaDialogSettingsStruct10.setNewUserBtnText(str3);
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str5 = "下载汽水免费听完整版";
        } else if (!DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            str5 = "去汽水免费听完整版";
        }
        guideUseLunaDialogSettingsStruct10.setOldUserBtnText(str5);
        map2.put("mini_default_popup_vip", guideUseLunaDialogSettingsStruct10);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    Object key = entry.getKey();
                    Json json = Json.INSTANCE;
                    map2.put(key, json.fromJson(json.toJson(entry.getValue()), GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct.class));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.set1.GuideUseLunaDialogOptSettings", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        GuideUseLunaDialogOptSettingsStruct guideUseLunaDialogOptSettingsStruct = new GuideUseLunaDialogOptSettingsStruct(map2);
        GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct11 = guideUseLunaDialogOptSettingsStruct.LIZ.get(dialogScene.getValue());
        if (guideUseLunaDialogSettingsStruct11 == null) {
            GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct12 = guideUseLunaDialogOptSettingsStruct.LIZ.get("common");
            if (guideUseLunaDialogSettingsStruct12 == null) {
                return new GuideUseLunaDialogOptSettingsStruct.GuideUseLunaDialogSettingsStruct();
            }
            return guideUseLunaDialogSettingsStruct12;
        }
        return guideUseLunaDialogSettingsStruct11;
    }
}
