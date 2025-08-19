package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C0HHR;
import X.C1694520u5X;
import X.C2297808sf;
import X.C2307808uH;
import X.C817760Vvn;
import X.C831880WdT;
import X.InterfaceC831900WdV;
import Y.ACListenerS16S0200000_2;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.FeedShareBtnPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedShareBtnPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public final Lazy c;
    public int d;

    public final LandscapeActivityVM U() {
        return (LandscapeActivityVM) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedLiveShareService r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl.LJIIL()
            com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService r4 = r0.LJIIJJI()
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r7.getQContext()
            androidx.fragment.app.FragmentActivity r3 = r0.activity()
            X.14K2 r2 = new X.14K2
            r2.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.b
            r6 = 0
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L1e:
            r2.LJ = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.b
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Ld0
            java.lang.String r0 = r0.getAid()
        L2e:
            r2.LIZJ = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.b
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lcd
            int r0 = r0.getAwemeType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L42:
            r2.LIZLLL = r0
            X.1454 r5 = X.AnonymousClass1454.LIZIZ
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.U()
            java.lang.String r1 = r0.y1
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.b
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.getAweme()
        L54:
            boolean r0 = r5.LJIIJJI(r6, r1)
            if (r0 != 0) goto L8e
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.U()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto Lca
            long r0 = r0.getCurrentPosition()
        L6e:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LJFF = r0
            r0 = 1
            r2.LJII = r0
            X.10Lq r1 = new X.10Lq
            r1.<init>()
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.U()
            java.lang.String r0 = r0.g1
            r1.LIZ = r0
            java.lang.String r0 = "lvideo_detail_page"
            r1.LIZIZ = r0
            r2.LIZIZ = r1
            r4.LIZJ(r3, r2)
            return
        L8e:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.U()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r1 = r0.getVideoInfoProvider()
            if (r1 == 0) goto Lb5
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.b
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lae
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto Lb0
        Lae:
            java.lang.String r0 = ""
        Lb0:
            long r0 = r1.getCurrentPosition(r0)
            goto L6e
        Lb5:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.U()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto Lca
            long r0 = r0.getCurrentPosition()
            goto L6e
        Lca:
            r0 = 0
            goto L6e
        Lcd:
            r0 = r6
            goto L42
        Ld0:
            r0 = r6
            goto L2e
        Ld3:
            r0 = r6
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.FeedShareBtnPresenter.T():void");
    }

    public FeedShareBtnPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 398));
        this.d = 1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme = null;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.b = landscapeFeedItem;
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        }
        if (c1694520u5X.LJIIL(aweme)) {
            return;
        }
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 757));
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            this.d = activity.getResources().getConfiguration().orientation;
            C831880WdT.LIZ(activity, activity, new InterfaceC831900WdV() { // from class: X.14K9
                @Override // X.InterfaceC831900WdV
                public final void LIZ(Configuration configuration) {
                    if (configuration != null) {
                        int i = configuration.orientation;
                        FeedShareBtnPresenter feedShareBtnPresenter = this.LIZ;
                        if (i != feedShareBtnPresenter.d) {
                            feedShareBtnPresenter.d = i;
                        }
                    }
                }
            });
        }
        C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
        View view2 = getView();
        AhaUtil.Companion.getClass();
        C0HHR.LIZ(view2, C817760Vvn.LJFF(R.string.__res_0x7f11558c));
    }
}
