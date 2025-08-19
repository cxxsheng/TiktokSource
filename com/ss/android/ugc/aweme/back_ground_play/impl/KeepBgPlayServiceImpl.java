package com.ss.android.ugc.aweme.back_ground_play.impl;

import X.C1671300tU5;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayConnection;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgPlayConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class KeepBgPlayServiceImpl implements IKeepBgPlayService {
    public static volatile KeepBgPlayServiceImpl LIZJ;
    public boolean LIZ;
    public boolean LIZIZ;

    public static KeepBgPlayServiceImpl LJI() {
        if (LIZJ == null) {
            synchronized (KeepBgPlayServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new KeepBgPlayServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService
    public final boolean LIZIZ() {
        Lazy lazy = SupportBgPlayConfig.LIZ;
        return ((Boolean) SupportBgPlayConfig.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService
    public final boolean LIZLLL() {
        return !Keva.getRepo("keep_bg_play_repo").contains("enable_keep_bg_play");
    }

    public static IKeepBgPlayService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IKeepBgPlayService.class, false);
        if (serviceFromMap != null) {
            return (IKeepBgPlayService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService
    public final boolean LIZJ() {
        if (!LIZIZ()) {
            return false;
        }
        if (!this.LIZ) {
            this.LIZ = true;
            this.LIZIZ = Keva.getRepo("keep_bg_play_repo").getBoolean("enable_keep_bg_play", false);
        }
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService
    public final void LIZ(boolean z) {
        this.LIZIZ = z;
        Keva.getRepo("keep_bg_play_repo").storeBoolean("enable_keep_bg_play", z);
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService
    public final KeepBgPlayConnection LJ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((C1671300tU5.LIZIZ.LIZLLL(aweme) || BgPlaySwitchOptConfig.LIZ()) && RomUtils.isHuaweiOrHonor()) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        return new KeepBgPlayConnection(context);
    }
}
