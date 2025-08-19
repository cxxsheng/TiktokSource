package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.AnonymousClass1454;
import X.C1362770lSS;
import X.InterfaceC1681470tkU;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class HighlightNameSwitcher implements InterfaceC1681470tkU {
    public final RecyclerView LIZ;
    public final Lazy LIZIZ;
    public Aweme LIZJ;
    public long LIZLLL;
    public List<EpisodeHighlight> LJ;

    public abstract void LIZLLL(int i);

    @Override // X.InterfaceC1681470tkU
    public final List<EpisodeHighlight> LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1681470tkU
    public final void LIZJ(long j) {
        this.LIZLLL = j;
    }

    @Override // X.InterfaceC1681470tkU
    public final void setAweme(Aweme aweme) {
        this.LIZJ = aweme;
    }

    public HighlightNameSwitcher(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new View.OnTouchListener() { // from class: X.0lPV
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new HighlightLinearLayoutManager(context));
        recyclerView.setAdapter(new C1362770lSS(this));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(380));
    }

    @Override // X.InterfaceC1681470tkU
    public final void LIZIZ(List<EpisodeHighlight> list) {
        this.LJ = list;
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        int i = 0;
        if (this.LJ == null || !(!r0.isEmpty())) {
            i = -1;
        }
        LIZLLL(i);
    }

    public final void LJ(long j) {
        Pair<List<EpisodeHighlight>, Long> pairLIZIZ = AnonymousClass1454.LIZIZ.LIZIZ(this.LIZJ, this.LIZLLL, j);
        if (pairLIZIZ != null) {
            LIZIZ(pairLIZIZ.getFirst());
            this.LIZLLL = pairLIZIZ.getSecond().longValue();
        }
    }
}
