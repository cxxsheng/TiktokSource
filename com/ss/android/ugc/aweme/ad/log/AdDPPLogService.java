package com.ss.android.ugc.aweme.ad.log;

import X.C19818112Zc;
import com.ss.android.ugc.aweme.commercialize.log.IAdDPPLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdDPPLogService implements IAdDPPLogService {
    public static volatile AdDPPLogService LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(46));

    public static AdDPPLogService LJ() {
        if (LIZIZ == null) {
            synchronized (AdDPPLogService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdDPPLogService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdDPPLogService
    public final void LIZJ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IAdLogService iAdLogService = (IAdLogService) this.LIZ.getValue();
        if (iAdLogService == null) {
            return;
        }
        C19818112Zc c19818112ZcLJ = iAdLogService.LJ("title_detail", AwemeRawAdExtensions.LIZIZ(aweme), "share", null);
        LIZLLL(c19818112ZcLJ, aweme, str);
        c19818112ZcLJ.LJIIIZ();
    }

    public static void LIZLLL(C19818112Zc c19818112Zc, Aweme aweme, String str) {
        Integer type;
        c19818112Zc.LIZJ(aweme.getGroupIdForMob(), "group_id");
        c19818112Zc.LIZJ(aweme.getAuthorUid(), "author_id");
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        c19818112Zc.LIZJ(type, "anchor_type");
        c19818112Zc.LIZJ(str, "enter_from");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdDPPLogService
    public final void LIZ(Aweme aweme, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IAdLogService iAdLogService = (IAdLogService) this.LIZ.getValue();
        if (iAdLogService == null) {
            return;
        }
        if (z) {
            str2 = "follow";
        } else {
            str2 = "follow_cancel";
        }
        C19818112Zc c19818112ZcLJ = iAdLogService.LJ("title_detail", AwemeRawAdExtensions.LIZIZ(aweme), str2, null);
        LIZLLL(c19818112ZcLJ, aweme, str);
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdDPPLogService
    public final void LIZIZ(Aweme aweme, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IAdLogService iAdLogService = (IAdLogService) this.LIZ.getValue();
        if (iAdLogService == null) {
            return;
        }
        if (z) {
            str2 = "collect";
        } else {
            str2 = "collect_cancel";
        }
        C19818112Zc c19818112ZcLJ = iAdLogService.LJ("title_detail", AwemeRawAdExtensions.LIZIZ(aweme), str2, null);
        LIZLLL(c19818112ZcLJ, aweme, str);
        c19818112ZcLJ.LJIIIZ();
    }
}
