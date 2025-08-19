package com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview;

import X.AbstractC1309480k4V;
import X.AbstractC1309490k4W;
import X.C1318760kJT;
import X.C2203208dP;
import Y.AObserverS258S0100000_28;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.viewholder.item.base.AbsFeedItemDelegateExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public abstract class LikeViewHelper extends AbstractC1309480k4V {
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        super.LIZLLL();
        C1318760kJT c1318760kJT = (C1318760kJT) this.h.getValue();
        if (c1318760kJT != null) {
            c1318760kJT.al1("video_player_double_click", new AObserverS258S0100000_28(this, 28), false);
        }
        C2203208dP.LIZ(LJIIJJI(), C2203208dP.LIZJ(new ALambdaS912S0100000_28(this, 586)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeViewHelper(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 937));
        this.f = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 939));
        this.g = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 938));
        this.h = AbsFeedItemDelegateExtKt.LIZ(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeDiggEvent(DiggChangeEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.getAweme();
        String aid2 = aweme.getAid();
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        ((AbstractC1309490k4W) this.e.getValue()).LJIIJJI(aweme);
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        Aweme aweme = (Aweme) obj;
        super.LIZIZ(i, aweme);
        ((AbstractC1309490k4W) this.e.getValue()).LJIIJJI(aweme);
    }
}
