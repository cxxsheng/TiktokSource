package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan;

import X.C1B8J;
import X.C2209211BRs;
import X.C2209221BRt;
import Y.AObserverS235S0100000_1;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class JingxuanSyncNoticeComponent extends C1B8J {
    public String b;

    @Override // X.C1B8J
    public final void onResume() {
        LJJIIJZLJL();
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        C2209221BRt c2209221BRtLIZ;
        ObserveManager observeManager;
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (c2209221BRtLIZ = C2209211BRs.LIZ(activity)) != null && (observeManager = c2209221BRtLIZ.c) != null) {
            observeManager.LIZIZ(LJIILIIL().getFragment(), new AObserverS235S0100000_1(this, 30));
        }
    }

    public final void LJJIIJZLJL() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!Intrinsics.areEqual(curUserId, this.b)) {
            ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LIZIZ();
            this.b = curUserId;
        }
    }
}
