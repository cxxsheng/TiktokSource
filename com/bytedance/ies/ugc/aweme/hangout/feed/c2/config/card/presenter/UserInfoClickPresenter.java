package com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.presenter;

import X.AbstractC2204171B8i;
import X.C20295714Mu;
import Y.ACListenerS1S0400000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UserInfoClickPresenter extends AbstractC2204171B8i {
    public final Lazy a = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 44));

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Context context;
        View rootView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        FeedScene feedScene = ((C20295714Mu) this.a.getValue()).g;
        if (feedScene != null && (context = getCardContext().c.getContext()) != null && (rootView = getRootView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS1S0400000_2(rootView, feedScene, aweme, context, 6));
        }
    }
}
