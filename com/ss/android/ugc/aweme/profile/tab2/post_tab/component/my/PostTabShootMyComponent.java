package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.C039G;
import X.C0O4K;
import X.C18OL;
import X.C19275810Mn;
import X.C2261751DXu;
import X.InterfaceC2262901Dav;
import X.InterfaceC2263551Dby;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PostTabShootMyComponent extends AbsPostTabComponent implements InterfaceC2263551Dby {
    public static final /* synthetic */ Collection f;
    public final C18OL e = new C18OL();

    static {
        ArrayList arrayList = new ArrayList(1);
        f = arrayList;
        arrayList.add(new C0O4K(201, 100, TabPageState.USER_VISIBLE_HINT, false, "setUserVisibleHint"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabShootMyComponent";
    }

    @Override // X.InterfaceC2263551Dby
    public final void initData() {
        final RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
        if (recyclerViewLJIILJJIL != null) {
            final C18OL c18ol = this.e;
            final PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
            c18ol.getClass();
            recyclerViewLJIILJJIL.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.1Db1
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view) {
                    RecyclerView.ViewHolder viewHolderFindContainingViewHolder;
                    boolean z;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (recyclerViewLJIILJJIL.getScrollState() != 0 || (viewHolderFindContainingViewHolder = recyclerViewLJIILJJIL.findContainingViewHolder(view)) == null) {
                        return;
                    }
                    C18OL c18ol2 = c18ol;
                    PostAwemeAdapter postAwemeAdapter = postAwemeAdapterLJIILIIL;
                    c18ol2.getClass();
                    if (postAwemeAdapter != null && (viewHolderFindContainingViewHolder instanceof C2261751DXu)) {
                        if (postAwemeAdapter.LLZLLLL() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c18ol2.LIZ(z);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2263551Dby
    public final void hh() {
        InterfaceC2262901Dav interfaceC2262901DavYb;
        RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
        if (recyclerViewLJIILJJIL != null && (interfaceC2262901DavYb = yb()) != null) {
            C18OL c18ol = this.e;
            c18ol.getClass();
            int iFindFirstVisibleItemPosition = interfaceC2262901DavYb.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = interfaceC2262901DavYb.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                c18ol.LIZ = false;
                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                    while (true) {
                        if (recyclerViewLJIILJJIL.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition) instanceof C2261751DXu) {
                            c18ol.LIZ = true;
                        }
                        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                            break;
                        } else {
                            iFindFirstVisibleItemPosition++;
                        }
                    }
                }
                if (!c18ol.LIZ) {
                    c18ol.LIZIZ = true;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C19275810Mn c19275810Mn;
        Boolean bool;
        if (i == 201 && (c039g instanceof C19275810Mn) && (c19275810Mn = (C19275810Mn) c039g) != null && (bool = c19275810Mn.LIZ) != null) {
            boolean z2 = true;
            if (bool.booleanValue()) {
                if (LJIILIIL() != null) {
                    C18OL c18ol = this.e;
                    PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
                    if (postAwemeAdapterLJIILIIL == null || postAwemeAdapterLJIILIIL.LLZLLLL() <= 0) {
                        z2 = false;
                    }
                    if (c18ol.LIZ) {
                        c18ol.LIZ(z2);
                        return;
                    }
                    return;
                }
                return;
            }
            this.e.LIZIZ = true;
        }
    }
}
