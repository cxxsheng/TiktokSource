package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C00DA;
import X.C039G;
import X.C0O4K;
import X.C143Q;
import X.C19512111Fk;
import X.InterfaceC2263351Dbe;
import Y.ASListenerS34S0100000_48;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.experiment.ProfilePostHolderPreCreateExp;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS623S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class PostTabPreloadOptComponent extends AbsPostTabComponent implements InterfaceC2263351Dbe {
    public static final /* synthetic */ Collection g;
    public boolean e;
    public C143Q f;

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabPreloadOptComponent";
    }

    @Override // X.InterfaceC2263351Dbe
    public final void U60() {
        C143Q c143q = this.f;
        if (c143q != null) {
            c143q.LIZ();
        }
    }

    @Override // X.InterfaceC2263351Dbe
    public final void g2() {
        C143Q c143q = this.f;
        if (c143q != null) {
            c143q.dispose();
        }
    }

    @Override // X.InterfaceC2263351Dbe
    public final void xl() {
        VideoPlayOptKt.LIZJ(LJJJ(), new ALambdaS879S0100000_48(this, 469));
    }

    @Override // X.InterfaceC2263351Dbe
    public final void yK() {
        boolean zIsStaggerLayoutSupported = C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported();
        boolean zLIZJ = JxPostTabLayoutStyleExp.LIZJ();
        if (!ProfilePostHolderPreCreateExp.LIZ() && (zIsStaggerLayoutSupported || zLIZJ)) {
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 18;
        if (LJIJJLI()) {
            intRef.element = 12;
            if (!C00DA.LIZ && this.e) {
                return;
            }
        }
        if (C00DA.LIZ && this.e) {
            return;
        }
        if (this.f == null && LJIILIIL() != null) {
            GlobalApiKt.ifNotNull(LJIILJJIL(), LJIILIIL(), new ALambdaS623S0200000_48(this, intRef, 4));
        }
        C143Q c143q = this.f;
        if (c143q != null) {
            c143q.LIZLLL();
        }
        this.e = true;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C143Q c143q;
        RecyclerView recyclerViewLJIILJJIL;
        if (i == 201) {
            if (!LJIJJLI() && (recyclerViewLJIILJJIL = LJIILJJIL()) != null) {
                recyclerViewLJIILJJIL.addOnScrollListener(new ASListenerS34S0100000_48(this, 6));
                return;
            }
            return;
        }
        if (i == 202 && (c143q = this.f) != null) {
            c143q.dispose();
            this.f = null;
        }
    }
}
