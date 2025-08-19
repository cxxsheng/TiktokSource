package com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview;

import X.AbstractC1309480k4V;
import X.AbstractC1309490k4W;
import X.C1305070jxO;
import X.C2203208dP;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public abstract class CollectViewHelper extends AbstractC1309480k4V {
    public final Lazy e;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        super.LIZLLL();
        C2203208dP.LIZ(LJIIJJI(), C2203208dP.LIZJ(AFLambdaS356S0000000_4.get$arr$(606)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectViewHelper(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 936));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoCollectEvent(C1305070jxO event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme == null) {
            return;
        }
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
        ((AbstractC1309490k4W) this.e.getValue()).LJIIJJI((Aweme) obj);
    }
}
