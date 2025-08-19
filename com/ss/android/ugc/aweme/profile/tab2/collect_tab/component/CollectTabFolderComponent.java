package com.ss.android.ugc.aweme.profile.tab2.collect_tab.component;

import X.AbstractC1334170kiK;
import X.C039G;
import X.C0O4K;
import X.C0X7S;
import X.C10RM;
import X.C19270310Kk;
import X.C1DZJ;
import X.C1DZU;
import X.C1DZW;
import X.C2261681DXn;
import Y.AConsumerS135S0100000_48;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import com.ss.android.ugc.aweme.favorites.impl.FavoritesServiceImpl;
import com.ss.android.ugc.aweme.profile.favorites.IFavoritesService;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class CollectTabFolderComponent extends AbsTabComponent implements C1DZU {
    public static final /* synthetic */ Collection h;
    public Boolean e;
    public Boolean f;
    public Disposable g;

    static {
        ArrayList arrayList = new ArrayList(6);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.HIDDEN_CHANGED, false, "onHiddenChanged"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_REFRESH_RESULT, false, "onRefreshResult"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_SHOW_LOAD_ERROR, false, "onShowLoadError"));
        arrayList.add(new C0O4K(106, 0, TabPageState.ON_SHOW_LOAD_EMPTY, false, "onShowLoadEmpty"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "CollectTabFolderComponent";
    }

    @Override // X.C1DZU
    public final boolean tryRefreshList() {
        LJIIJ(false);
        return true;
    }

    public final boolean LJIIIZ() {
        boolean z;
        if (this.f == null) {
            IFavoritesService iFavoritesServiceLIZ = FavoritesServiceImpl.LIZ();
            if (iFavoritesServiceLIZ != null && iFavoritesServiceLIZ.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            this.f = Boolean.valueOf(z);
        }
        return Intrinsics.areEqual(this.f, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL() {
        final C1DZJ c1dzjXn;
        T awemeAdapter;
        C1DZJ c1dzjXn2;
        boolean zYG;
        boolean z;
        Boolean bool;
        C10RM c10rm = (C10RM) LIZJ(C10RM.class);
        C2261681DXn awemeAdapter2 = null;
        if (c10rm != null) {
            c1dzjXn = c10rm.xn();
        } else {
            c1dzjXn = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (c1dzjXn != null) {
            awemeAdapter = c1dzjXn.getAwemeAdapter();
        } else {
            awemeAdapter = 0;
        }
        objectRef.element = awemeAdapter;
        if (c1dzjXn != null) {
            c1dzjXn.xW();
        }
        C10RM c10rm2 = (C10RM) LIZJ(C10RM.class);
        if (c10rm2 != null) {
            c1dzjXn2 = c10rm2.xn();
            if (c1dzjXn2 != null) {
                awemeAdapter2 = c1dzjXn2.getAwemeAdapter();
            }
        } else {
            c1dzjXn2 = null;
        }
        if (c1dzjXn2 != null) {
            zYG = c1dzjXn2.YG();
        } else {
            zYG = false;
        }
        if (awemeAdapter2 != null) {
            if (zYG && (!LJIIIZ() || ((bool = this.e) != null && Intrinsics.areEqual(bool, Boolean.TRUE)))) {
                z = true;
            } else {
                z = false;
            }
            awemeAdapter2.S = z;
            awemeAdapter2.f4729Y = true;
            awemeAdapter2.notifyDataSetChanged();
        }
        C2261681DXn c2261681DXn = (C2261681DXn) objectRef.element;
        if (c2261681DXn != null) {
            c2261681DXn.R = false;
            c2261681DXn.f4729Y = true;
            c2261681DXn.notifyDataSetChanged();
        }
        AbstractC1334170kiK abstractC1334170kiK = (AbstractC1334170kiK) objectRef.element;
        if (abstractC1334170kiK != null) {
            abstractC1334170kiK.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.1DZK
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    int iUU0;
                    C1DZJ c1dzj = c1dzjXn;
                    if (c1dzj != null) {
                        iUU0 = c1dzj.uU0();
                    } else {
                        iUU0 = 0;
                    }
                    C2261681DXn c2261681DXn2 = objectRef.element;
                    Intrinsics.checkNotNull(c2261681DXn2);
                    if (c2261681DXn2.getBasicItemViewType(i) != 12) {
                        return 1;
                    }
                    return iUU0;
                }
            };
        }
    }

    @Subscribe
    public final void onColFolderStateChange(C0X7S c0x7s) {
        LJIIJ(true);
    }

    public final void LJIIJ(boolean z) {
        boolean zBooleanValue;
        C1DZJ c1dzjXn;
        Boolean boolIsMyProfile;
        if (z) {
            this.e = null;
        }
        C10RM c10rm = (C10RM) LIZJ(C10RM.class);
        if (c10rm != null && (c1dzjXn = c10rm.xn()) != null && (boolIsMyProfile = c1dzjXn.isMyProfile()) != null) {
            zBooleanValue = boolIsMyProfile.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (LJIIIZ() && this.e == null && zBooleanValue) {
            Disposable disposable = this.g;
            if (disposable != null) {
                Intrinsics.checkNotNull(disposable);
                disposable.dispose();
            }
            this.g = C19270310Kk.LIZIZ.LJIIZILJ(1, 0L, null, null, null).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS922S0100000_38(this, 741), 80), new AConsumerS135S0100000_48((Function1) new ALambdaS922S0100000_38(this, 742), 80));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZW c1dzw;
        Boolean bool;
        if (i == 101) {
            EventBus.getDefault().register(this);
            return;
        }
        if (i == 102) {
            EventBus.getDefault().unregister(this);
            return;
        }
        if (i == 103) {
            if ((bundle instanceof C1DZW) && (c1dzw = (C1DZW) bundle) != null && (bool = c1dzw.LIZ) != null) {
                bool.booleanValue();
                return;
            }
            return;
        }
        if (i == 104) {
            LJIIL();
        } else if (i == 105) {
            LJIIL();
        } else if (i == 106) {
            LJIIL();
        }
    }
}
