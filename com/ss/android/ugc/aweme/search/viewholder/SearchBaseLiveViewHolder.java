package com.ss.android.ugc.aweme.search.viewholder;

import X.C0Y11;
import X.C0Y9Q;
import X.C0YAG;
import X.C0YN2;
import X.C874840YDn;
import X.InterfaceC872300Y3t;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchBaseLiveViewHolder extends C0YAG {
    public a0 j;
    public Aweme k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public a0 l2() {
        return this.j;
    }

    public final SearchLiveView w2() {
        return (SearchLiveView) this.l.getValue();
    }

    @Override // X.C0YAG
    public void s2() {
        super.s2();
        SearchMediaCenter.LIZ.LJIILJJIL(w2().getLiveCore());
    }

    @Override // X.C0YAG
    public final void t2() {
        super.t2();
        SearchMediaCenter.LIZ.LJIJ(w2().getLiveCore());
    }

    public final SearchLiveView v2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (SearchLiveView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public void r2(a0 a0Var) {
        this.j = a0Var;
    }

    public final void u2(Aweme aweme) {
        String title;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.k = aweme;
        C874840YDn c874840YDnLIZJ = C0YN2.LIZJ(aweme);
        if (c874840YDnLIZJ.LIZ > c874840YDnLIZJ.LIZIZ) {
            w2().getLiveCore().setFitType(1);
        } else {
            w2().getLiveCore().setFitType(0);
        }
        w2().LIZLLL(aweme, LJJJIL());
        SearchLiveView searchLiveViewW2 = w2();
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ != null) {
            title = roomLIZ.getTitle();
        } else {
            title = null;
        }
        searchLiveViewW2.setContentDescription(title);
    }

    public /* synthetic */ SearchBaseLiveViewHolder(View view, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var) {
        this(view, interfaceC872300Y3t, c0y11, a0Var, Boolean.FALSE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBaseLiveViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Boolean bool) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = a0Var;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1009));
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            this.i = C0Y9Q.LIZ(new ALambdaS244S0300000_21(this, interfaceC872300Y3t, c0y11, 19));
        }
    }
}
