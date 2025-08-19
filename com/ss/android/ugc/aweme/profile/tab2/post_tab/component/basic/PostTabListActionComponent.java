package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C10S6;
import X.C1334180kiL;
import X.C1DZD;
import X.C2261691DXo;
import X.C2262381Da5;
import X.C2262611DaS;
import X.C2262741Daf;
import X.C2263801DcN;
import X.C3148013v;
import X.C407650Frs;
import X.C415090G9g;
import X.InterfaceC1017920cUF;
import X.InterfaceC1334200kiN;
import X.InterfaceC19288210Rh;
import X.InterfaceC2262521DaJ;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262851Daq;
import X.InterfaceC2263171DbM;
import X.InterfaceC2263251DbU;
import X.InterfaceC2263341Dbd;
import X.InterfaceC2263351Dbe;
import X.InterfaceC2263561Dbz;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.profile.event.WeakPostRefreshType;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public class PostTabListActionComponent extends AbsPostTabComponent implements InterfaceC2263171DbM, C10S6, InterfaceC1334200kiN, InterfaceC1017920cUF {
    public static final /* synthetic */ Collection e;

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    public int LJJII() {
        return 0;
    }

    public String LJJIII() {
        return null;
    }

    public int LJJIIJ() {
        return 0;
    }

    @Override // X.InterfaceC2263171DbM
    public final PostTabListActionComponent WR0() {
        return this;
    }

    @Override // X.InterfaceC2263171DbM
    public final InterfaceC1017920cUF Wn0() {
        return this;
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return e;
    }

    @Override // X.InterfaceC1334200kiN
    public void ow(int i) {
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        loadMore(3);
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore(1);
    }

    @Override // X.InterfaceC2263171DbM
    public void tt() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "setListData()");
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        Boolean boolValueOf;
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) LIZJ(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262851Daq.getHasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.InterfaceC2263171DbM
    public final void initData() {
        Boolean boolValueOf;
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            c1dzdPy.kc1();
        }
        if (!LJIJJLI()) {
            C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
            Boolean boolValueOf2 = null;
            if (c2262381Da5LJIIJ != null) {
                boolValueOf = Boolean.valueOf(c2262381Da5LJIIJ.LIZLLL);
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                C1DZD c1dzdPy2 = py();
                if (c1dzdPy2 != null) {
                    boolValueOf2 = Boolean.valueOf(c1dzdPy2.II0());
                }
                if (!C098S.LIZIZ(boolValueOf2)) {
                    return;
                }
            }
        }
        tt();
    }

    public final void LJJIIJZLJL() {
        Fragment fragment;
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if (absPostAwemeModelOT != null && absPostAwemeModelOT.LJJIJL()) {
            AbsPostAwemeModel absPostAwemeModelOT2 = oT();
            Intrinsics.checkNotNull(absPostAwemeModelOT2);
            String strLJJIIJ = absPostAwemeModelOT2.LJJIIJ();
            if (TextUtils.isEmpty(strLJJIIJ) && ((fragment = this.b) == null || (strLJJIIJ = fragment.getString(R.string.__res_0x7f116ebb)) == null)) {
                strLJJIIJ = "";
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
            if (postAwemeAdapterLJIILIIL != null) {
                postAwemeAdapterLJIILIIL.LLLLLIL(strLJJIIJ);
                C1334180kiL c1334180kiL = postAwemeAdapterLJIILIIL.y1;
                if (c1334180kiL != null) {
                    View view = c1334180kiL.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
                    View statusView = ((DmtStatusView) view).getStatusView(1);
                    Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) statusView;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                    layoutParams.gravity = 1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    FragmentActivity fragmentActivity = postAwemeAdapterLJIILIIL.B;
                    Intrinsics.checkNotNull(fragmentActivity);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivity.getResources(), R.color.TextSecondary));
                    textView.setText(strLJJIIJ);
                    postAwemeAdapterLJIILIIL.LLLLLLLLLL();
                }
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL2 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL2 != null) {
                postAwemeAdapterLJIILIIL2.setShowFooter(true);
            }
        }
    }

    @Override // X.InterfaceC2263171DbM, X.C10S6
    public boolean tryRefreshList() {
        int iD90;
        String str;
        String str2;
        C2262741Daf c2262741DafLJJIFFI;
        C2262741Daf c2262741DafLJJIFFI2;
        C2262381Da5 c2262381Da5LJIIJ;
        if (!isViewValid()) {
            return false;
        }
        InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) LIZJ(InterfaceC2262521DaJ.class);
        if (interfaceC2262521DaJ != null) {
            interfaceC2262521DaJ.onShowLoading();
        }
        String str3 = null;
        Boolean boolValueOf = null;
        if (!NetworkStateManager.getInstance().LIZ()) {
            ALog.d("Net_Diag", "Post Tab show net error toast.");
            if (!((Boolean) C3148013v.LIZ.getValue()).booleanValue() && !ProfileNetworkErrorUIOptExp.LIZ()) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable);
            }
            InterfaceC2262521DaJ interfaceC2262521DaJ2 = (InterfaceC2262521DaJ) LIZJ(InterfaceC2262521DaJ.class);
            if (interfaceC2262521DaJ2 != null) {
                interfaceC2262521DaJ2.FJ();
            }
            C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
            if (c2262381Da5LJIIJ2 != null) {
                c2262381Da5LJIIJ2.LIZJ = true;
            }
            C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
            if (c2262381Da5LJIIJ3 != null) {
                boolValueOf = Boolean.valueOf(c2262381Da5LJIIJ3.LJIJJLI);
            }
            if (!C098S.LIZIZ(boolValueOf) && (c2262381Da5LJIIJ = LJIIJ()) != null) {
                c2262381Da5LJIIJ.LJIJJ = true;
            }
            return false;
        }
        InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
        if (interfaceC2262811DamQK0 == null) {
            return false;
        }
        boolean zIsLoading = true ^ interfaceC2262811DamQK0.isLoading();
        if (LJIJJLI()) {
            C2262741Daf c2262741DafLJJIFFI3 = LJJIFFI();
            if (c2262741DafLJJIFFI3 != null) {
                str = c2262741DafLJJIFFI3.LIZIZ;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) && (c2262741DafLJJIFFI2 = LJJIFFI()) != null) {
                c2262741DafLJJIFFI2.LIZIZ = AccountProxyService.userService().getCurUserId();
            }
            C2262741Daf c2262741DafLJJIFFI4 = LJJIFFI();
            if (c2262741DafLJJIFFI4 != null) {
                str2 = c2262741DafLJJIFFI4.LIZJ;
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) && (c2262741DafLJJIFFI = LJJIFFI()) != null) {
                c2262741DafLJJIFFI.LIZJ = AccountProxyService.userService().getCurSecUserId();
            }
        }
        InterfaceC2263251DbU interfaceC2263251DbULJIJ = LJIJ();
        if (interfaceC2263251DbULJIJ != null) {
            interfaceC2263251DbULJIJ.Nn0();
        }
        C2262741Daf c2262741DafLJJIFFI5 = LJJIFFI();
        if (c2262741DafLJJIFFI5 != null) {
            str3 = c2262741DafLJJIFFI5.LIZIZ;
        }
        if (!TextUtils.isEmpty(str3)) {
            InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) LIZJ(InterfaceC2263341Dbd.class);
            String strLJJIII = LJJIII();
            if (interfaceC2263341Dbd != null) {
                iD90 = interfaceC2263341Dbd.D90();
            } else {
                iD90 = 0;
            }
            interfaceC2262811DamQK0.v31(new C2262611DaS(1, strLJJIII, iD90, LJJIIJ(), null, null, 392));
            C2262381Da5 c2262381Da5LJIIJ4 = LJIIJ();
            if (c2262381Da5LJIIJ4 != null) {
                c2262381Da5LJIIJ4.LIZJ = false;
            }
            InterfaceC2263561Dbz interfaceC2263561Dbz = (InterfaceC2263561Dbz) LIZJ(InterfaceC2263561Dbz.class);
            if (interfaceC2263561Dbz != null) {
                interfaceC2263561Dbz.cM();
            }
            if (zIsLoading) {
                PandaLog.LIZLLL("PostTabFragment2TAG", "tryRefreshList() preloadViewHolder");
                InterfaceC2263351Dbe interfaceC2263351Dbe = (InterfaceC2263351Dbe) LIZJ(InterfaceC2263351Dbe.class);
                if (interfaceC2263351Dbe != null) {
                    interfaceC2263351Dbe.yK();
                }
            }
            C2262381Da5 c2262381Da5LJIIJ5 = LJIIJ();
            if (c2262381Da5LJIIJ5 != null) {
                c2262381Da5LJIIJ5.LJIJJ = false;
            }
        }
        return zIsLoading;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onProfileTryRefreshList(C2263801DcN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PandaLog.LIZLLL("PostTabFragment2TAG", "onProfileTryRefreshList()");
        tryRefreshList();
    }

    @Override // X.InterfaceC2263171DbM
    public final void Kl(boolean z) {
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        C1DZD c1dzdPy;
        InterfaceC19288210Rh interfaceC19288210RhIZ0;
        List mutableList;
        if (!z && (postAwemeAdapterLJIILIIL = LJIILIIL()) != null && (c1dzdPy = py()) != null && (interfaceC19288210RhIZ0 = c1dzdPy.iZ0()) != null) {
            Collection collection = postAwemeAdapterLJIILIIL.mItems;
            User user = null;
            if (collection != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList(collection);
            } else {
                mutableList = null;
            }
            C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
            if (c2262741DafLJJIFFI != null) {
                user = c2262741DafLJJIFFI.LIZ;
            }
            interfaceC19288210RhIZ0.LIZ(user, mutableList);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWeakPostRefreshEvent(C415090G9g event) {
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIJJLI() && event.LIZIZ == WeakPostRefreshType.JSB_REFRESH && (postAwemeAdapterLJIILIIL = LJIILIIL()) != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            List<C407650Frs> list = event.LIZ;
            int iLLLZL = postAwemeAdapterLJIILIIL.LLLZL();
            c2261691DXo.getClass();
            C2261691DXo.LJIIZILJ(postAwemeAdapterLJIILIIL, list, iLLLZL);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        int iLLZLLLL;
        Boolean boolValueOf;
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        if (!z) {
            InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) LIZJ(InterfaceC2262851Daq.class);
            if (interfaceC2262851Daq != null) {
                boolValueOf = Boolean.valueOf(interfaceC2262851Daq.v11());
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf) && (postAwemeAdapterLJIILIIL = LJIILIIL()) != null) {
                postAwemeAdapterLJIILIIL.o = null;
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL2 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL2 != null) {
                postAwemeAdapterLJIILIIL2.LLLLLLLLLL();
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL3 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL3 != null) {
                postAwemeAdapterLJIILIIL3.setShowFooter(true);
            }
            LJJIIJZLJL();
        } else {
            PostAwemeAdapter postAwemeAdapterLJIILIIL4 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL4 != null) {
                postAwemeAdapterLJIILIIL4.setShowFooter(true);
            }
            PostAwemeAdapter postAwemeAdapterLJIILIIL5 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL5 != null) {
                postAwemeAdapterLJIILIIL5.o = this;
            }
            LJJIIJZLJL();
        }
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null) {
            PostAwemeAdapter postAwemeAdapterLJIILIIL6 = LJIILIIL();
            if (postAwemeAdapterLJIILIIL6 != null) {
                iLLZLLLL = postAwemeAdapterLJIILIIL6.LLZLLLL();
            } else {
                iLLZLLLL = 0;
            }
            c2262381Da5LJIIJ.LJJIIZ = iLLZLLLL;
        }
    }

    @Override // X.InterfaceC1334200kiN
    public final void loadMore(int i) {
        Fragment parentFragment;
        String strLJIIJJI;
        Long lValueOf;
        User user;
        User user2;
        Fragment fragment = this.b;
        Integer numValueOf = null;
        if (fragment != null) {
            parentFragment = fragment.getParentFragment();
        } else {
            parentFragment = null;
        }
        Fragment fragmentVW0 = VW0(parentFragment);
        int iD90 = 0;
        if (fragmentVW0 != null && fragmentVW0.getUserVisibleHint()) {
            C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
            if (c2262381Da5LJIIJ != null) {
                c2262381Da5LJIIJ.LIZIZ++;
            }
            InterfaceC2263251DbU interfaceC2263251DbULJIJ = LJIJ();
            if (interfaceC2263251DbULJIJ != null) {
                interfaceC2263251DbULJIJ.loadMore(i);
            }
            C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
            if (c2262381Da5LJIIJ2 != null) {
                c2262381Da5LJIIJ2.LJIJI = i;
            }
            InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) LIZJ(InterfaceC2263341Dbd.class);
            if (interfaceC2263341Dbd != null) {
                iD90 = interfaceC2263341Dbd.D90();
            }
            PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
            if (postLocateAwemePresenterCe1 != null) {
                strLJIIJJI = postLocateAwemePresenterCe1.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            int iLJJII = LJJII();
            C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
            if (c2262741DafLJJIFFI != null && (user2 = c2262741DafLJJIFFI.LIZ) != null) {
                lValueOf = Long.valueOf(user2.getTotalFavorited());
            } else {
                lValueOf = null;
            }
            C2262741Daf c2262741DafLJJIFFI2 = LJJIFFI();
            if (c2262741DafLJJIFFI2 != null && (user = c2262741DafLJJIFFI2.LIZ) != null) {
                numValueOf = Integer.valueOf(user.getAwemeCount());
            }
            C2262611DaS c2262611DaS = new C2262611DaS(4, strLJIIJJI, iD90, iLJJII, lValueOf, numValueOf, 40);
            InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
            if (interfaceC2262811DamQK0 != null) {
                interfaceC2262811DamQK0.v31(c2262611DaS);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        if (i == 201) {
            EventBus.getDefault().register(this);
        } else if (i == 202 && EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
