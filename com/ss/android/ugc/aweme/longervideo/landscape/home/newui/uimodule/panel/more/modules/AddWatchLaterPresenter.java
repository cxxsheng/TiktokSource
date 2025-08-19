package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C1450605fJ;
import X.C2315108vS;
import Y.ACListenerS0S0500000_2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes23.dex */
public final class AddWatchLaterPresenter extends QPresenter {
    public LandscapeFeedItem a;

    public AddWatchLaterPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.a = (LandscapeFeedItem) qModel;
        AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) getQuery().viewNullable();
        if (abstractC2228708hW != null) {
            if (LandscapeLayoutStrategyExp.LIZ() && !C2315108vS.LJ(qModel)) {
                z = true;
            } else {
                z = false;
            }
            abstractC2228708hW.setItemViewNewStyle(z);
            if (abstractC2228708hW.getItemViewNewStyle()) {
                AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f084437, "稍后再看");
            } else {
                AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f082e3e, "稍后再看");
            }
        }
        LandscapeFeedItem landscapeFeedItem = this.a;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme == null) {
            return;
        }
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        Context context = getQContext().context();
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
        AbstractC2228708hW abstractC2228708hW2 = (AbstractC2228708hW) view;
        if (aweme.watchLaterInfo == null) {
            abstractC2228708hW2.setText("稍后再看");
        } else {
            abstractC2228708hW2.setText("已添加");
        }
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS0S0500000_2(aweme, context, landscapeActivityVM, this, abstractC2228708hW2, 0));
        }
        String str = landscapeActivityVM.g1;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        C1450605fJ.LIZ(str, "long_press", aid, null);
    }

    public final void T(Aweme aweme, Context context, AbstractC2228708hW abstractC2228708hW) {
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        WatchLaterInfoStruct watchLaterInfoStruct = aweme.watchLaterInfo;
        if (watchLaterInfoStruct != null) {
            watchLaterInfoStruct.addTimestamp = System.currentTimeMillis() * 1000;
            DuxToast.showText(context, "你已添加过该视频");
        } else {
            BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), null, null, new AddWatchLaterPresenter$upsertWatchLater$1(context, aweme, abstractC2228708hW, landscapeActivityVM, null), 3, null);
        }
    }
}
