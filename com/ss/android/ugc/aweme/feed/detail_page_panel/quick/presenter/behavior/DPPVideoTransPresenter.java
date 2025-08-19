package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior;

import X.C1059150dYk;
import X.C1225190hsY;
import X.C14HE;
import X.C21588519Ua;
import X.C21588719Uc;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC2209508eQ;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelCloseSpeedExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelOpenSpeedExperiment;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes20.dex */
public final class DPPVideoTransPresenter extends C1225190hsY {
    public OnShowHeightChangeListener s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2209508eQ f9865t;
    public InterfaceC1058130dX6 u;
    public InterfaceC1058140dX7 v;
    public boolean w;
    public boolean x;
    public boolean y = true;
    public final C21588719Uc z;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public DPPVideoTransPresenter() {
        C21588519Ua c21588519Ua = new C21588519Ua(0.0f, 0.0f, PanelType.DETAIL_PAGE);
        C21588719Uc c21588719Uc = c21588519Ua.LIZ;
        c21588719Uc.LJ = true;
        c21588719Uc.LIZLLL = C14HE.LJIJ;
        c21588519Ua.LIZ.LJIIJ = DetailPagePanelOpenSpeedExperiment.LIZ() - 30;
        c21588519Ua.LIZ.LJIIJJI = DetailPagePanelCloseSpeedExperiment.LIZ() - 30;
        c21588519Ua.LIZIZ(C1059150dYk.LIZ(false));
        c21588519Ua.LIZ(C1059150dYk.LIZ(false));
        this.z = c21588519Ua.LIZ;
    }

    public final void LJJJLL(final boolean z) {
        final Activity currentActivity;
        final int i;
        long j;
        if (z == this.x) {
            return;
        }
        Fragment fragmentLJJJJLL = LJJJJLL();
        if ((fragmentLJJJJLL != null && (currentActivity = fragmentLJJJJLL.getActivity()) != null) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            this.x = z;
            if (currentActivity instanceof IMainActivity) {
                i = 1;
            } else {
                i = 2;
            }
            Runnable runnable = new Runnable() { // from class: X.07qf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new C1351460lAD(z, i, 8, currentActivity.hashCode()));
                }
            };
            if (z) {
                j = 100;
            } else {
                j = 0;
            }
            ThreadUtils.LIZJ(j, runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0108  */
    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior.DPPVideoTransPresenter.LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
