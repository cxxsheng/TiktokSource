package com.ss.android.ugc.aweme.ml.video.channel.card.playable.control;

import X.C0M4N;
import Y.ACListenerS32S0300000_33;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public final class LandscapeSwitchPresenter extends OBasePlayerPresenter {
    public final C0M4N b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 788));
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS852S0100000_21(this, 789));

    public LandscapeSwitchPresenter(C0M4N c0m4n) {
        this.b = c0m4n;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        Aweme aweme;
        super.onBind(qModel);
        if ((qModel instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) qModel) != null && (aweme = mLChannelPlayableCardModel.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.m76).view(), new ACListenerS32S0300000_33(aweme, qModel, this, 2));
            View viewViewNullable = getQuery().find(R.id.m76).viewNullable();
            if (viewViewNullable != null) {
                viewViewNullable.setContentDescription(QPresenterKt.getContext(this).getString(R.string.__res_0x7f115dab));
            }
        }
    }
}
