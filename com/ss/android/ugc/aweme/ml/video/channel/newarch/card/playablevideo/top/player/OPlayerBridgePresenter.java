package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.player;

import X.C1685390tqo;
import X.C1685430tqs;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OPlayerBridgePresenter extends C1685430tqs {
    public final C1685390tqo b;
    public final Lazy c;

    public OPlayerBridgePresenter(C1685390tqo clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.b = clientConfig;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 679));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        getCardContext().LIZLLL(LIZ());
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        QUIManager qUIManagerLIZ = LIZ();
        QUIModule qUIModule = (QUIModule) this.c.getValue();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManagerLIZ.init(qUIModule, context, getPageContext().getFragment());
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, this.b.LIZ);
        if (viewGroup != null) {
            viewGroup.addView(LIZ().rootView());
        }
        getCardContext().LIZLLL(LIZ());
    }
}
