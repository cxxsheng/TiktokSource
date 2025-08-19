package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C19288310Ri;
import X.C19291410Sn;
import X.C19312610aH;
import X.C1DZD;
import X.InterfaceC19307810Yv;
import X.InterfaceC19312510aG;
import X.InterfaceC2263501Dbt;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class PostTabScrollOptComponent extends AbsTabComponent implements InterfaceC2263501Dbt {
    public InterfaceC19312510aG e;
    public final C19312610aH f = new RecyclerView.AdapterDataObserver() { // from class: X.10aH
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            InterfaceC19312510aG interfaceC19312510aG = this.LIZ.e;
            if (interfaceC19312510aG != null) {
                interfaceC19312510aG.LIZ();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            super.onItemRangeChanged(i, i2);
            InterfaceC19312510aG interfaceC19312510aG = this.LIZ.e;
            if (interfaceC19312510aG != null) {
                interfaceC19312510aG.LIZ();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            super.onItemRangeInserted(i, i2);
            InterfaceC19312510aG interfaceC19312510aG = this.LIZ.e;
            if (interfaceC19312510aG != null) {
                interfaceC19312510aG.LIZ();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            super.onItemRangeRemoved(i, i2);
            InterfaceC19312510aG interfaceC19312510aG = this.LIZ.e;
            if (interfaceC19312510aG != null) {
                interfaceC19312510aG.LIZ();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            super.onItemRangeMoved(i, i2, i3);
            InterfaceC19312510aG interfaceC19312510aG = this.LIZ.e;
            if (interfaceC19312510aG != null) {
                interfaceC19312510aG.LIZ();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            super.onItemRangeChanged(i, i2, obj);
            InterfaceC19312510aG interfaceC19312510aG = this.LIZ.e;
            if (interfaceC19312510aG != null) {
                interfaceC19312510aG.LIZ();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabScrollOptComponent";
    }

    @Override // X.InterfaceC2263501Dbt
    public final void Od() {
        C1DZD c1dzdPy;
        boolean zBooleanValue;
        Boolean boolIsMyProfile;
        final C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null) {
            c1dzdPy = interfaceC19307810Yv.py();
        } else {
            c1dzdPy = null;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (c1dzdPy != null && (boolIsMyProfile = c1dzdPy.isMyProfile()) != null) {
            zBooleanValue = boolIsMyProfile.booleanValue();
        } else {
            zBooleanValue = false;
        }
        booleanRef.element = zBooleanValue;
        this.e = new InterfaceC19312510aG() { // from class: X.10aF
            @Override // X.InterfaceC19312510aG
            public final void LIZ() {
                if (!booleanRef.element) {
                    C19291410Sn c19291410Sn = c19291410SnLIZLLL;
                    if (c19291410Sn != null) {
                        C10TZ c10tz = c19291410Sn.a;
                        c10tz.getClass();
                        PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class);
                        if (pandaProfileUserPager == null || !pandaProfileUserPager.B) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                C19291410Sn c19291410Sn2 = c19291410SnLIZLLL;
                if (c19291410Sn2 != null) {
                    C10TZ c10tz2 = c19291410Sn2.a;
                    c10tz2.getClass();
                    PandaProfileUserPager pandaProfileUserPager2 = (PandaProfileUserPager) c10tz2.LIZLLL(PandaProfileUserPager.class);
                    if (pandaProfileUserPager2 != null) {
                        pandaProfileUserPager2.oc1();
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC2263501Dbt
    public final void initAdapter() {
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        PostAwemeAdapter awemeAdapter = null;
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            awemeAdapter = c1dzdPy.getAwemeAdapter();
        }
        if (OtherProfileScrollOptExperiment.isOptOpened && awemeAdapter != null) {
            awemeAdapter.registerAdapterDataObserver(this.f);
        }
    }
}
