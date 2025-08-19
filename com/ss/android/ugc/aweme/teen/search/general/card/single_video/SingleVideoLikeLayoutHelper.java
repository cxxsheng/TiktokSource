package com.ss.android.ugc.aweme.teen.search.general.card.single_video;

import X.AbstractC1309890k5A;
import X.C1318760kJT;
import Y.AObserverS258S0100000_28;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.viewholder.item.base.AbsFeedItemDelegateExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SingleVideoLikeLayoutHelper extends AbstractC1309890k5A<Aweme> {
    public final Lazy d;
    public final Lazy e;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZJ() {
        super.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) this.e.getValue());
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        super.LIZLLL();
        C1318760kJT c1318760kJT = (C1318760kJT) this.d.getValue();
        if (c1318760kJT != null) {
            c1318760kJT.al1("video_player_double_click", new AObserverS258S0100000_28(this, 27), false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleVideoLikeLayoutHelper(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = AbsFeedItemDelegateExtKt.LIZ(this);
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(itemView, 934));
    }
}
