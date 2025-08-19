package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.AbstractC1040360d4R;
import X.C039G;
import X.C098S;
import X.C0M4D;
import X.C0O4K;
import X.C0WV2;
import X.C10HV;
import X.C10QY;
import X.C10UV;
import X.C10XK;
import X.C1332540kfh;
import X.C1332570kfk;
import X.C19288310Ri;
import X.C19291410Sn;
import X.C19452410wp;
import X.C1DXR;
import X.C21629419e5;
import X.C2261691DXo;
import X.C2262761Dah;
import X.C464000I1j;
import X.C880910YaM;
import X.InterfaceC2262521DaJ;
import X.InterfaceC2262771Dai;
import X.InterfaceC2262851Daq;
import X.InterfaceC2262901Dav;
import X.InterfaceC2263331Dbc;
import Y.ASListenerS34S0100000_48;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.experiment.ProfileGradientViewTranslationSetting;
import com.ss.android.ugc.aweme.profile.experiment.ProfileQuickToTopThresholdSettings;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class PostTabListScrollComponent extends AbsPostTabComponent implements InterfaceC2262851Daq {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ Collection f11876m;
    public long f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;
    public C1332540kfh k;
    public long e = -1;
    public String l = "";

    static {
        ArrayList arrayList = new ArrayList(3);
        f11876m = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f11876m;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListScrollComponent";
    }

    @Override // X.InterfaceC2262851Daq
    public final C1332540kfh LJJJJ() {
        return this.k;
    }

    @Override // X.InterfaceC2262851Daq
    public final boolean getHasMore() {
        return this.i;
    }

    @Override // X.InterfaceC2262851Daq
    public final boolean v11() {
        return this.j;
    }

    @Override // X.InterfaceC2262851Daq
    public final void LLLLLZL() {
        RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
        if (recyclerViewLJIILJJIL != null) {
            TimonTransmit.android_view_View_post(recyclerViewLJIILJJIL, new Runnable() { // from class: X.1Db7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerViewLJIILJJIL2 = this.a.LJIILJJIL();
                    if (recyclerViewLJIILJJIL2 != null) {
                        recyclerViewLJIILJJIL2.scrollToPosition(0);
                    }
                    C1332540kfh c1332540kfh = this.a.k;
                    if (c1332540kfh != null) {
                        c1332540kfh.LIZ(false, false);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2262851Daq
    public final void initListView() {
        C1332570kfk c1332570kfk;
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
            if (recyclerViewLJIILJJIL != null) {
                recyclerViewLJIILJJIL.addOnScrollListener(c1332570kfk);
            }
        } else {
            c1332570kfk = null;
        }
        this.k = new C1332540kfh(LJIILJJIL(), c1332570kfk);
    }

    public final void LJJII() {
        InterfaceC2262521DaJ interfaceC2262521DaJ;
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        ProfileSerialGradientView profileSerialGradientViewSd;
        int measuredHeight;
        float f;
        if (C10XK.LIZ(this)) {
            InterfaceC2263331Dbc interfaceC2263331Dbc = (InterfaceC2263331Dbc) LIZJ(InterfaceC2263331Dbc.class);
            if (interfaceC2263331Dbc != null) {
                interfaceC2263331Dbc.Sm(this.g);
                return;
            }
            return;
        }
        if (ProfileGradientViewTranslationSetting.LIZ() && (interfaceC2262521DaJ = (InterfaceC2262521DaJ) LIZJ(InterfaceC2262521DaJ.class)) != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJ.a60()) != null && (profileSerialGradientViewSd = interfaceC2262771DaiA60.sd()) != null && profileSerialGradientViewSd.getVisibility() == 0 && (measuredHeight = profileSerialGradientViewSd.getMeasuredHeight()) > 0) {
            long j = this.g;
            if (j > 0) {
                if (j < measuredHeight) {
                    f = -j;
                } else {
                    f = -measuredHeight;
                }
            } else {
                f = 0.0f;
            }
            profileSerialGradientViewSd.setTranslationY(f);
        }
    }

    @Override // X.InterfaceC2262851Daq
    public final void q21() {
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if (absPostAwemeModelOT != null && absPostAwemeModelOT.LJJIJIIJIL()) {
            absPostAwemeModelOT.LJJJ();
            PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
            if (postAwemeAdapterLJIILIIL != null) {
                postAwemeAdapterLJIILIIL.i(false);
            }
            m4(false);
            setHasMore(absPostAwemeModelOT.isHasMore());
            PostAwemeAdapter postAwemeAdapterLJIILIIL2 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL2 != null) {
                postAwemeAdapterLJIILIIL2.h(0);
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL3 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL3 != null) {
                postAwemeAdapterLJIILIIL3.setData(absPostAwemeModelOT.getItems());
            }
        }
        RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
        if (recyclerViewLJIILJJIL != null) {
            recyclerViewLJIILJJIL.scrollToPosition(0);
        }
    }

    @Override // X.InterfaceC2262851Daq
    public final void m4(boolean z) {
        NestedScrollingChild nestedScrollingChildLJIILJJIL = LJIILJJIL();
        if (nestedScrollingChildLJIILJJIL instanceof C10HV) {
            ((C10HV) nestedScrollingChildLJIILJJIL).setCanLoadLatest(z);
        }
        this.j = z;
    }

    @Override // X.InterfaceC2262851Daq
    public final void setHasMore(boolean z) {
        NestedScrollingChild nestedScrollingChildLJIILJJIL = LJIILJJIL();
        if (nestedScrollingChildLJIILJJIL instanceof C10HV) {
            ((C10HV) nestedScrollingChildLJIILJJIL).setCanLoadMore(z);
        }
        this.i = z;
    }

    public final void LJJIII(long j) {
        if (j < 0) {
            j = 0;
        }
        this.g = j;
        if (ProfileGradientViewTranslationSetting.LIZ() && this.g == 0) {
            LJJII();
        }
    }

    @Override // X.InterfaceC2262851Daq
    public final void V31(boolean z) {
        Boolean boolValueOf;
        if (!this.j) {
            InterfaceC2262901Dav interfaceC2262901DavYb = yb();
            if (interfaceC2262901DavYb != null) {
                boolValueOf = Boolean.valueOf(interfaceC2262901DavYb.LIZIZ());
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf) || LJIILIIL() == null || this.h <= UtilityKotlinExtentionsKt.getDp(((Number) ProfileQuickToTopThresholdSettings.LIZ.getValue()).intValue())) {
                y4(0, z);
                return;
            }
        }
        gC(0, z);
    }

    @Override // X.InterfaceC2262851Daq
    public final void mo0(boolean z) {
        RecyclerView recyclerViewLJIILJJIL;
        if (z) {
            InterfaceC2262901Dav interfaceC2262901DavYb = yb();
            if (interfaceC2262901DavYb != null) {
                interfaceC2262901DavYb.LLIFFJFJJ();
                return;
            }
            return;
        }
        if (!isViewValid() || (recyclerViewLJIILJJIL = LJIILJJIL()) == null || recyclerViewLJIILJJIL.getChildCount() <= 0) {
            return;
        }
        RecyclerView recyclerViewLJIILJJIL2 = LJIILJJIL();
        if (recyclerViewLJIILJJIL2 != null) {
            recyclerViewLJIILJJIL2.scrollToPosition(0);
        }
        LJJIII(0L);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onDetailSwipeBackEvent(C880910YaM event) {
        RecyclerView recyclerViewLJIILJJIL;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJJ() != event.LIZIZ || (recyclerViewLJIILJJIL = LJIILJJIL()) == null || (fragment = this.b) == null) {
            return;
        }
        C19452410wp c19452410wp = C19452410wp.LIZ;
        boolean zLJIJJLI = LJIJJLI();
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 380);
        c19452410wp.getClass();
        C19452410wp.LIZ(event, fragment, recyclerViewLJIILJJIL, zLJIJJLI, aLambdaS932S0100000_48);
    }

    @Override // X.InterfaceC2262851Daq
    public final void LLZZZZ(int i) {
        C10UV c10uv;
        ProfileTabManager profileTabManagerLJIILJJIL;
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
        Boolean boolValueOf = null;
        if (c19291410SnLIZLLL != null && (profileTabManagerLJIILJJIL = c19291410SnLIZLLL.a.LJIILJJIL()) != null) {
            c10uv = profileTabManagerLJIILJJIL.LJIIL;
        } else {
            c10uv = null;
        }
        if (!(c10uv instanceof C10UV)) {
            c10uv = null;
        }
        if (c19291410SnLIZLLL != null) {
            boolValueOf = Boolean.valueOf(c19291410SnLIZLLL.a.i);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (c10uv != null && c10uv.ay()) {
                AbsPostAwemeModel absPostAwemeModelOT = oT();
                if (absPostAwemeModelOT != null && absPostAwemeModelOT.LJJIJIIJIL()) {
                    c10uv.setPinOnSticked(true);
                }
                V31(false);
                return;
            }
            q21();
            y4(0, false);
            if (c10uv == null) {
                return;
            }
            c10uv.setPinOnSticked(false);
        }
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        int iLLZZ;
        RecyclerView.LayoutManager layoutManager;
        final String str;
        final String str2;
        PostAwemeAdapter postAwemeAdapterLJIILIIL2;
        final int iLLZZ2;
        final RecyclerView recyclerViewLJIILJJIL;
        C1DXR c1dxr;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if ((i != 15 && i != 2 && i != 13 && i != 21 && i != 58 && i != 74 && i != 75) || !isViewValid()) {
            return;
        }
        Object layoutManager2 = null;
        if (i != 21) {
            if (i == 75) {
                C19452410wp.LIZ.getClass();
                if (!C19452410wp.LIZIZ() && LJJJ() == event.LJI) {
                    Object obj = event.LIZIZ;
                    if ((obj instanceof String) && (str = (String) obj) != null && (str2 = event.LJJIIZI) != null && (postAwemeAdapterLJIILIIL2 = LJIILIIL()) != null && (iLLZZ2 = postAwemeAdapterLJIILIIL2.LLZZ(str)) >= 0 && (recyclerViewLJIILJJIL = LJIILJJIL()) != null && !Intrinsics.areEqual(str2, this.l)) {
                        this.l = str2;
                        if (recyclerViewLJIILJJIL.getLayoutManager() instanceof C0M4D) {
                            C2261691DXo.LIZ.getClass();
                            if (C2261691DXo.LJIILLIIL(recyclerViewLJIILJJIL, iLLZZ2)) {
                                EventBusWrapper.post(new C10QY(LJIJJLI()));
                                C0M4D c0m4d = (C0M4D) recyclerViewLJIILJJIL.getLayoutManager();
                                if (c0m4d != null) {
                                    c0m4d.scrollToPositionWithOffset(iLLZZ2, 0);
                                }
                            }
                        }
                        if (ViewCompat.isLaidOut(recyclerViewLJIILJJIL) && !recyclerViewLJIILJJIL.isLayoutRequested()) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerViewLJIILJJIL.findViewHolderForAdapterPosition(iLLZZ2);
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) && (c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class)) != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
                                SlidesStaggerScaleAnimStore.LJII(str2, str, smartImageView, false, true, new C0WV2(smartImageView));
                                return;
                            }
                            return;
                        }
                        recyclerViewLJIILJJIL.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10wr
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                C1DXR c1dxr2;
                                SmartImageView smartImageView2;
                                view.removeOnLayoutChangeListener(this);
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerViewLJIILJJIL.findViewHolderForAdapterPosition(iLLZZ2);
                                if ((viewHolderFindViewHolderForAdapterPosition2 instanceof ProfileAwemeHolder) && (c1dxr2 = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition2).h2(C1DXR.class)) != null && (smartImageView2 = c1dxr2.LJIIIIZZ) != null) {
                                    C0WV2 c0wv2 = new C0WV2(smartImageView2);
                                    LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                                    SlidesStaggerScaleAnimStore.LJII(str2, str, smartImageView2, false, true, c0wv2);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Object obj2 = event.LIZIZ;
        if ((obj2 instanceof Aweme) && (aweme = (Aweme) obj2) != null && LJJJ() == event.LJI && (postAwemeAdapterLJIILIIL = LJIILIIL()) != null && (iLLZZ = postAwemeAdapterLJIILIIL.LLZZ(aweme.getAid())) != -1) {
            RecyclerView recyclerViewLJIILJJIL2 = LJIILJJIL();
            if (recyclerViewLJIILJJIL2 != null) {
                layoutManager = recyclerViewLJIILJJIL2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof C0M4D) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                RecyclerView recyclerViewLJIILJJIL3 = LJIILJJIL();
                Intrinsics.checkNotNull(recyclerViewLJIILJJIL3);
                c2261691DXo.getClass();
                if (C2261691DXo.LJIILLIIL(recyclerViewLJIILJJIL3, iLLZZ)) {
                    EventBusWrapper.post(new C10QY(LJIJJLI()));
                    RecyclerView recyclerViewLJIILJJIL4 = LJIILJJIL();
                    if (recyclerViewLJIILJJIL4 != null) {
                        layoutManager2 = recyclerViewLJIILJJIL4.getLayoutManager();
                    }
                    C0M4D c0m4d2 = (C0M4D) layoutManager2;
                    if (c0m4d2 != null) {
                        c0m4d2.scrollToPositionWithOffset(iLLZZ, 0);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2262851Daq
    public final void y4(int i, boolean z) {
        C19291410Sn c19291410SnLIZLLL;
        if (!LJIJJLI() && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b)) != null) {
            c19291410SnLIZLLL.y4(i, z);
        }
    }

    public final void gC(int i, boolean z) {
        C10UV c10uv;
        C19291410Sn c19291410SnLIZLLL;
        C2262761Dah c2262761DahLJIL = LJIL();
        if (c2262761DahLJIL != null && (c10uv = c2262761DahLJIL.LIZ) != null && c10uv.ay() && !LJIJJLI() && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b)) != null) {
            c19291410SnLIZLLL.gC(0, z);
        }
    }

    @Override // X.InterfaceC2262851Daq
    public final void LLFF(int i, int i2, int i3, int i4) {
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        if (this.i && (postAwemeAdapterLJIILIIL = LJIILIIL()) != null) {
            postAwemeAdapterLJIILIIL.b();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        if (i == 201) {
            RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
            if (recyclerViewLJIILJJIL != null) {
                recyclerViewLJIILJJIL.addOnScrollListener(new ASListenerS34S0100000_48(this, 5));
                return;
            }
            return;
        }
        if (i == 202) {
            EventBus.getDefault().register(this);
        } else if (i == 203 && EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
