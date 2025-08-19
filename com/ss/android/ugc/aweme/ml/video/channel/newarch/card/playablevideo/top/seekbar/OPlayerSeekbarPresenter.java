package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.seekbar;

import X.C1685400tqp;
import X.C1685430tqs;
import X.C1686130ts0;
import X.C1686140ts1;
import X.C2337008yz;
import X.C2337208z1;
import X.C510210Jsu;
import android.view.View;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class OPlayerSeekbarPresenter extends C1685430tqs {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 683));

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        NextLiveData<C2337008yz> nextLiveData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        C2337208z1 c2337208z1 = (C2337208z1) this.b.getValue();
        if (c2337208z1 != null && (nextLiveData = c2337208z1.a) != null) {
            C2CardContext cardContext = getCardContext();
            cardContext.getClass();
            nextLiveData.observe(cardContext, new C510210Jsu(new ALambdaS917S0100000_33(this, 467)));
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1685400tqp.class), new ALambdaS917S0100000_33(this, 468));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686130ts0.class), new ALambdaS917S0100000_33(this, 469));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686140ts1.class), new ALambdaS917S0100000_33(this, 470));
    }
}
