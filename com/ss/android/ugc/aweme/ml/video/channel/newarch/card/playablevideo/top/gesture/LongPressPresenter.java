package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1685990trm;
import X.C1686000trn;
import android.view.View;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class LongPressPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 664));
    public DPlayerState b = DPlayerState.STATE_IDLE;

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1685990trm.class), new ALambdaS917S0100000_33(this, 443));
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C1686000trn.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 444));
    }
}
