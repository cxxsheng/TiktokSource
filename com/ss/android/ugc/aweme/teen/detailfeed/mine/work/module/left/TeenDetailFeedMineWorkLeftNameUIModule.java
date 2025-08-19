package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.left;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.TeenFeedUIModule;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenDetailFeedMineWorkLeftNameUIModule extends TeenFeedUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenDetailFeedMineWorkLeftNameUIModule";
    }

    public TeenDetailFeedMineWorkLeftNameUIModule() {
        super(R.id.q_7);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.08yH
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C2203508dS c2203508dS;
                Aweme aweme;
                String nickname;
                if ((qModel instanceof C2203508dS) && (c2203508dS = (C2203508dS) qModel) != null && (aweme = c2203508dS.a) != null) {
                    TeenUserSelf curUser = C1305620jyH.LIZIZ.getCurUser();
                    if (curUser == null || (nickname = curUser.getNickname()) == null) {
                        nickname = "";
                    }
                    String strLIZIZ = C207520162h.LIZIZ(getQContext().context(), TimeUnit.SECONDS.toMillis(aweme.getCreateTime()));
                    String string = UiExtKt.LJI().getString(R.string.__res_0x7f11887d, nickname);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = UiExtKt.LJI().getString(R.string.__res_0x7f118874, strLIZIZ);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    getQuery().find(R.id.q_9).text(string);
                    getQuery().find(R.id.q_5).text(string2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0100000_2(this, 4674));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3638, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
