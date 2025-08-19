package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import Y.ACListenerS4S0300000_2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;

/* loaded from: classes23.dex */
public final class LandscapeCacheVideoPresenter extends QPresenter {
    public Aweme a;
    public boolean b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null && (qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            this.a = aweme;
            MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
            if (morePanelCommonItemView != null) {
                morePanelCommonItemView.D1(AFLambdaS354S0000000_2.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            }
            DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
            Aweme aweme2 = this.a;
            downLoadUtils.getClass();
            if (DownLoadUtils.LIZLLL(aweme2)) {
                getQuery().find(R.id._14o_res_0x7f0ab693).text("已添加");
                this.b = true;
            }
            View view = getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, this, fragmentActivityActivity, 110));
        }
    }
}
