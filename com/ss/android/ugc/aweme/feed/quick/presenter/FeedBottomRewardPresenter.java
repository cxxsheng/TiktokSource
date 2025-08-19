package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1076190e0E;
import X.C816770VuC;
import Y.ACListenerS6S0300000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.FeedProfileRewardEntranceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRewardPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdmireAuth;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FeedBottomRewardPresenter extends AbstractC1076190e0E {
    public final Lazy r = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 276));
    public boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public final String f10027t = "feed_reward_btn_show_date";
    public final String u = "feed_reward_btn_show_times";
    public final String v = "interact_button";

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        this.s = true;
        C816770VuC.LIZLLL(this, LJJIZ());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        View viewLJJIJL = ((AsyncQuery) this.r.getValue()).LJJIJL();
        if (viewLJJIJL != null) {
            TimonTransmit.android_view_View_post(viewLJJIJL, new Runnable() { // from class: X.0dxu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedBottomRewardPresenter feedBottomRewardPresenter = this.a;
                    feedBottomRewardPresenter.getClass();
                    C816770VuC.LIZJ(feedBottomRewardPresenter, 8);
                    View viewLJJIJL2 = ((AsyncQuery) feedBottomRewardPresenter.r.getValue()).LJJIJL();
                    if (viewLJJIJL2 != null) {
                        UtilsKt.LJI(0, viewLJJIJL2);
                        viewLJJIJL2.requestLayout();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        DuxButton duxButton;
        if ((qModel instanceof VideoItemParams) && qModel != null && (duxButton = (DuxButton) ((AsyncQuery) this.r.getValue()).LJJIJL()) != null) {
            duxButton.setText("赞赏视频");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS6S0300000_4(duxButton, this, qModel, 34));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        AdmireAuth admireAuth;
        AdmireAuth admireAuth2;
        AdmireAuth admireAuth3;
        AdmireAuth admireAuth4;
        AdmireAuth admireAuth5;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (admireAuth = awemeLJJIJLIJ.admireAuth) == null || admireAuth.authorCanAdmire != 1 || ((Number) FeedProfileRewardEntranceExperiment.LIZ.getValue()).intValue() != 3) {
            return false;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && awemeLJJIJLIJ2.isStory()) {
            return false;
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (admireAuth5 = awemeLJJIJLIJ3.admireAuth) != null && admireAuth5.isAdmire == 0) {
            return false;
        }
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null && (admireAuth4 = awemeLJJIJLIJ4.admireAuth) != null && admireAuth4.exitAdmireInAwemePost == 1) {
            return false;
        }
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null && (admireAuth3 = awemeLJJIJLIJ5.admireAuth) != null && admireAuth3.isClickAdmireIconRecently == 1) {
            return true;
        }
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (admireAuth2 = awemeLJJIJLIJ6.admireAuth) != null && admireAuth2.isFiftyAdmireAuthorStableFans == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0175  */
    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleModuleVisibility(int r16) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomRewardPresenter.handleModuleVisibility(int):boolean");
    }
}
