package com.ss.android.ugc.aweme.refactor.douyin.share.impl;

import X.AnonymousClass0122;
import X.C01KU;
import X.C02EA;
import X.C181300g4;
import X.C303000zh;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.RewardSortModeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.service.IShareExperimentService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShareExperimentImpl implements IShareExperimentService {
    public static volatile ShareExperimentImpl LIZ;

    public static ShareExperimentImpl LJIILJJIL() {
        if (LIZ == null) {
            synchronized (ShareExperimentImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareExperimentImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final String LJIIL() {
        return C303000zh.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final String getDialogType() {
        return AnonymousClass0122.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LIZ() {
        return Intrinsics.areEqual(C181300g4.LIZ(), "link");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final String LIZJ() {
        return ((C01KU) RewardSortModeExperiment.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final int LIZLLL() {
        return ((C01KU) RewardSortModeExperiment.LIZIZ.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJ() {
        List<String> list = AnonymousClass0122.LIZ;
        return AnonymousClass0122.LIZ.contains(AnonymousClass0122.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final String LJII() {
        return ((C01KU) RewardSortModeExperiment.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJIIIZ() {
        List<String> list = AnonymousClass0122.LIZ;
        return Intrinsics.areEqual(AnonymousClass0122.LIZ(), "simpleShare");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJIIJ() {
        return Intrinsics.areEqual(C181300g4.LIZ(), "token");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJIIJJI() {
        return SettingsManager.getInstance().getBooleanValue("share_video_mob_fix_enabled", true);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean isDialogB() {
        List<String> list = AnonymousClass0122.LIZ;
        return Intrinsics.areEqual(AnonymousClass0122.LIZ(), "planB");
    }

    public static IShareExperimentService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareExperimentService.class, false);
        if (serviceFromMap != null) {
            return (IShareExperimentService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "douplus_entry_style", 31744, 1) == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJI() {
        if (!Intrinsics.areEqual(C181300g4.LIZ(), "link") && !Intrinsics.areEqual(C181300g4.LIZ(), "token")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJIIIIZZ() {
        List<String> list = AnonymousClass0122.LIZ;
        if (!AnonymousClass0122.LIZ.contains(AnonymousClass0122.LIZ()) && !Intrinsics.areEqual(AnonymousClass0122.LIZ(), "common")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareExperimentService
    public final boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C02EA.LIZ(aweme);
    }
}
