package com.ss.android.ugc.aweme.back_ground_play.impl;

import X.C14P8;
import X.C1671290tU4;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService;
import com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgConnectionConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgConnectionConfigNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.PlayProgressStruct;
import kotlin.Lazy;

/* loaded from: classes37.dex */
public final class KeepBgConnectionServiceImpl implements IKeepBgConnectionService {
    public static volatile KeepBgConnectionServiceImpl LIZJ;
    public boolean LIZ;
    public boolean LIZIZ = true;

    public static KeepBgConnectionServiceImpl LJ() {
        if (LIZJ == null) {
            synchronized (KeepBgConnectionServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new KeepBgConnectionServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final boolean LIZIZ() {
        if (!((Boolean) SupportBgConnectionConfig.LIZIZ.getValue()).booleanValue() && !((Boolean) SupportBgConnectionConfigNew.LIZJ.getValue()).booleanValue()) {
            return false;
        }
        if (!this.LIZ) {
            this.LIZ = true;
            this.LIZIZ = Keva.getRepo("keep_bg_connection_repo").getBoolean("enable_keep_bg_connection", true);
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final boolean LIZJ() {
        Lazy lazy = SupportBgConnectionConfig.LIZ;
        if (!((Boolean) SupportBgConnectionConfig.LIZJ.getValue()).booleanValue()) {
            C14P8 c14p8 = SupportBgConnectionConfigNew.LIZ;
            if (!((Boolean) SupportBgConnectionConfigNew.LIZLLL.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final void LIZ(boolean z) {
        this.LIZIZ = z;
        Keva.getRepo("keep_bg_connection_repo").storeBoolean("enable_keep_bg_connection", z);
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final boolean LIZLLL(Aweme aweme) {
        long j;
        PlayProgressStruct playProgressStruct;
        if (!((Boolean) SupportBgConnectionConfig.LIZIZ.getValue()).booleanValue()) {
            if (LIZIZ()) {
                int iLIZJ = C1671290tU4.LIZJ(aweme);
                if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
                    j = playProgressStruct.playProgress;
                } else {
                    j = 0;
                }
                if (iLIZJ < ((Number) SupportBgConnectionConfigNew.LJ.getValue()).longValue() || j < ((Number) SupportBgConnectionConfigNew.LJFF.getValue()).longValue()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
