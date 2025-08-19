package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C2315108vS;
import Y.ACListenerS4S0300000_2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;

/* loaded from: classes23.dex */
public final class LandscapeCacheVideoPresenter extends QPresenter {
    public Aweme a;
    public AbstractC2228708hW b;
    public boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        boolean z;
        AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) getQuery().viewNullable();
        if (abstractC2228708hW != null) {
            if (LandscapeLayoutStrategyExp.LIZ() && !C2315108vS.LJ(qModel)) {
                z = true;
            } else {
                z = false;
            }
            abstractC2228708hW.setItemViewNewStyle(z);
            if (abstractC2228708hW.getItemViewNewStyle()) {
                AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f08442c, "缓存视频");
            } else {
                AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f082bb8, "缓存视频");
            }
        }
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        AbstractC2228708hW abstractC2228708hW2 = null;
        if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null && (qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            this.a = aweme;
            View view = getView();
            if (view instanceof AbstractC2228708hW) {
                abstractC2228708hW2 = (AbstractC2228708hW) view;
            }
            this.b = abstractC2228708hW2;
            DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
            Aweme aweme2 = this.a;
            downLoadUtils.getClass();
            if (DownLoadUtils.LIZLLL(aweme2)) {
                AbstractC2228708hW abstractC2228708hW3 = this.b;
                if (abstractC2228708hW3 != null) {
                    AbstractC2228708hW.LIZIZ(abstractC2228708hW3, R.drawable.__res_0x7f082bb8, "已添加");
                }
                this.c = true;
            }
            View view2 = getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS4S0300000_2(view2, this, fragmentActivityActivity, 109));
        }
    }
}
