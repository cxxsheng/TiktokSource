package com.ss.android.ugc.aweme.video;

import X.C19895412m5;
import X.C20059413Tx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public abstract class PlayInfoCallback implements IPlayInfoCallback {
    public boolean mIsUseSuperResolution;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public void LJ() {
    }

    public PlayInfoCallback(boolean z) {
        this.mIsUseSuperResolution = z;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public void LIZJ(String str, long j, PlayerConfig.Type type, boolean z, int i) {
        String str2;
        boolean z2;
        if (j > 0) {
            int i2 = C19895412m5.LIZ[type.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            str2 = "aweme_movie_play";
                        } else {
                            str2 = "aweme_movie_tt_ijk_engine";
                        }
                    } else {
                        str2 = "aweme_movie_ijk_hardware";
                    }
                } else {
                    str2 = "aweme_movie_play_tt";
                }
            } else {
                str2 = "aweme_movie_play_exo";
            }
            SimPlayerConfigCenter.instance().playerConfig().onRecordPrepareTime(str, j, str2, z, i);
            ISimPlayerConfig iSimPlayerConfigPlayerConfig = SimPlayerConfigCenter.instance().playerConfig();
            if (1 == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            iSimPlayerConfigPlayerConfig.onRecordPrepareTime(str, j, str2, z, z2);
            if (!PlayerSettingCenter.getDisableRedundantMonitor()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", str);
                    jSONObject.put("player_type", str2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", j);
                    C20059413Tx.LJII().monitorEvent("ttmp_play_info_prepare", jSONObject, jSONObject2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pla46", "orecpre2ti", "java/lang/Throwable", ProfileManager.VERSION);
                    C20059413Tx.LJII().ensureNotReachHere(th);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public void LIZLLL(String str, long j, PlayerConfig.Type type, boolean z, int i) {
        String str2;
        boolean z2;
        if (j > 0) {
            int i2 = C19895412m5.LIZ[type.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (i2 != 6) {
                                str2 = "aweme_movie_play";
                            } else {
                                str2 = "aweme_movie_tt_hardware";
                            }
                        } else {
                            str2 = "aweme_movie_tt_ijk_engine";
                        }
                    } else {
                        str2 = "aweme_movie_ijk_hardware";
                    }
                } else {
                    str2 = "aweme_movie_play_tt";
                }
            } else {
                str2 = "aweme_movie_play_exo";
            }
            SimPlayerConfigCenter.instance().playerConfig().onRecordFirstFrameTime(str, j, str2, z, i);
            ISimPlayerConfig iSimPlayerConfigPlayerConfig = SimPlayerConfigCenter.instance().playerConfig();
            if (1 == i) {
                z2 = true;
            } else {
                z2 = false;
            }
            iSimPlayerConfigPlayerConfig.onRecordFirstFrameTime(str, j, str2, z, z2);
            if (!PlayerSettingCenter.getDisableRedundantMonitor()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", str);
                    jSONObject.put("player_type", str2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", j);
                    C20059413Tx.LJII().monitorEvent("ttmp_play_info_ff", jSONObject, jSONObject2, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pla46", "orecfirfrati", "java/lang/Throwable", ProfileManager.VERSION);
                    C20059413Tx.LJII().ensureNotReachHere(th);
                }
            }
        }
    }
}
