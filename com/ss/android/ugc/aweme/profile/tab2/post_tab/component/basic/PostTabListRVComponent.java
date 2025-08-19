package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.AbstractC1040360d4R;
import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C0XZV;
import X.C10ME;
import X.C10NH;
import X.C10RI;
import X.C10UV;
import X.C10XK;
import X.C10Z4;
import X.C11ET;
import X.C1218760hiB;
import X.C14HE;
import X.C19275810Mn;
import X.C19294910Tw;
import X.C19452410wp;
import X.C1DXR;
import X.C1DY8;
import X.C1DZA;
import X.C1DZD;
import X.C1DZW;
import X.C1DZX;
import X.C214800lT;
import X.C21629419e5;
import X.C21635919f8;
import X.C2261691DXo;
import X.C2261961DYp;
import X.C2262231DZq;
import X.C2262381Da5;
import X.C2262741Daf;
import X.C2262761Dah;
import X.C2262931Day;
import X.C511400Jup;
import X.C920003bv;
import X.C931360aEd;
import X.InterfaceC1017920cUF;
import X.InterfaceC1334200kiN;
import X.InterfaceC1512505pI;
import X.InterfaceC19288210Rh;
import X.InterfaceC19450710wY;
import X.InterfaceC19501011Bd;
import X.InterfaceC19509511Ek;
import X.InterfaceC2248511Cso;
import X.InterfaceC2262521DaJ;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262711Dac;
import X.InterfaceC2262771Dai;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262851Daq;
import X.InterfaceC2263171DbM;
import X.InterfaceC2263231DbS;
import X.InterfaceC2263251DbU;
import X.InterfaceC2263271DbW;
import X.InterfaceC2263331Dbc;
import X.InterfaceC2263341Dbd;
import X.InterfaceC2263351Dbe;
import X.InterfaceC2263511Dbu;
import X.InterfaceC2263521Dbv;
import X.InterfaceC2263581Dc1;
import X.InterfaceC869940Xxl;
import X.RunnableC986950bgI;
import Y.ACListenerS32S1100000_13;
import Y.AObjectS107S0000000_12;
import Y.AObjectS335S0100000_48;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptAB;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPostTabLayoutStyleExp;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabHotFilterLargeFontSettings;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.model.ProfileMixListViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.ProfilePostEmptyWithPrivateScrollFix;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.presenter.RecyclerViewPresenter;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserInfoTaskHorizontalCardExp;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserTaskHorizonCardSettings;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class PostTabListRVComponent extends AbsPostTabComponent implements InterfaceC2263231DbS, InterfaceC869940Xxl<RecyclerView.ViewHolder>, InterfaceC2262521DaJ {
    public static final /* synthetic */ Collection v;
    public ViewGroup e;
    public ProfileSerialGradientView f;
    public RecyclerView g;
    public ViewGroup h;
    public DmtStatusView i;
    public PostAwemeAdapter k;
    public C1DZA l;

    /* renamed from: m, reason: collision with root package name */
    public C10NH f11874m;
    public C2261961DYp r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final TransmitHandler f11875t;
    public final Lazy u;
    public final RecyclerViewPresenter j = new RecyclerViewPresenter();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public final Set<String> o = new LinkedHashSet();
    public final Set<String> p = new LinkedHashSet();
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(597));

    static {
        ArrayList arrayList = new ArrayList(13);
        v = arrayList;
        arrayList.add(new C0O4K(201, 100, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(202, 100, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 100, TabPageState.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(204, 100, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(205, 100, TabPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(206, 100, TabPageState.ON_DESTROY_VIEW_BEFORE_SUPER, false, "onDestroyViewBeforeSuper"));
        arrayList.add(new C0O4K(207, 100, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(208, 100, TabPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(209, 100, TabPageState.USER_VISIBLE_HINT, false, "setUserVisibleHint"));
        arrayList.add(new C0O4K(210, 100, TabPageState.LOAD_FULL_USER, false, "onSetUser"));
        arrayList.add(new C0O4K(211, 100, TabPageState.ON_VISIBLE_CHANGE, false, "onVisibleChange"));
        arrayList.add(new C0O4K(212, 0, TabPageState.HIDDEN_CHANGED, false, "onHiddenChanged"));
        arrayList.add(new C0O4K(213, 100, TabPageState.CLEAR_DATA, false, "onClearData"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent
    public final PostAwemeAdapter LJIILIIL() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent
    public final RecyclerView LJIILJJIL() {
        throw null;
    }

    public void LJJIII(List<Aweme> list) {
    }

    public void LJJIIZI(C21629419e5 c21629419e5) {
    }

    @Override // X.InterfaceC2262521DaJ
    public void Yg() {
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public Collection<C0O4K<TabPageState>> getComponentMessages() {
        return v;
    }

    @Override // X.InterfaceC2262521DaJ
    public void gi1(List<? extends Aweme> list) {
    }

    @Override // X.InterfaceC2262521DaJ
    public void xK0(List<? extends Aweme> list) {
    }

    @Override // X.InterfaceC2263231DbS
    public final PostAwemeAdapter getAwemeAdapter() {
        return this.k;
    }

    @Override // X.InterfaceC2262521DaJ
    public void Ax0() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "updatePostGuideTasks()");
    }

    @Override // X.InterfaceC2262521DaJ
    public final void Eq0() {
        C2261961DYp c2261961DYp = this.r;
        if (c2261961DYp != null) {
            c2261961DYp.LJ();
        }
    }

    public final void LJJII() {
        C10NH c10nh = this.f11874m;
        if (c10nh != null) {
            c10nh.LIZIZ();
        }
    }

    public final InterfaceC2262711Dac IM0() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.IM0();
        }
        return null;
    }

    @Override // X.InterfaceC2263231DbS
    public final void LLIFFJFJJ() {
        InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
        if (interfaceC2262851DaqLJJ != null) {
            interfaceC2262851DaqLJJ.mo0(false);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final InterfaceC2262771Dai a60() {
        return (InterfaceC2262771Dai) this.u.getValue();
    }

    @Override // X.InterfaceC2263231DbS
    public final void g2() {
        InterfaceC2263351Dbe interfaceC2263351Dbe = (InterfaceC2263351Dbe) LIZJ(InterfaceC2263351Dbe.class);
        if (interfaceC2263351Dbe != null) {
            interfaceC2263351Dbe.g2();
        }
    }

    public final InterfaceC19288210Rh iZ0() {
        C1DZD c1dzdPy = py();
        if (c1dzdPy != null) {
            return c1dzdPy.iZ0();
        }
        return null;
    }

    @Override // X.InterfaceC2262521DaJ
    public final boolean isEmpty() {
        isViewValid();
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter == null || postAwemeAdapter.getItemCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2262521DaJ
    public final void LD() {
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerViewPresenter recyclerViewPresenter = this.j;
        RecyclerView recyclerView = recyclerViewPresenter.LIZIZ;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(3);
        }
        RecyclerView recyclerView2 = recyclerViewPresenter.LIZIZ;
        if (recyclerView2 != null && (recycledViewPool = recyclerView2.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(0, 12);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void LLLLLZL() {
        InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
        if (interfaceC19288210RhIZ0 != null) {
            interfaceC19288210RhIZ0.LJ(LJJJ(), 0, false);
        }
        C10NH c10nh = this.f11874m;
        if (c10nh != null) {
            c10nh.LIZIZ();
        }
    }

    public final boolean getHasMore() {
        Boolean boolValueOf;
        InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
        if (interfaceC2262851DaqLJJ != null) {
            boolValueOf = Boolean.valueOf(interfaceC2262851DaqLJJ.getHasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.InterfaceC2262521DaJ
    public void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            postAwemeAdapter.setShowFooter(true);
        }
        PostAwemeAdapter postAwemeAdapter2 = this.k;
        if (postAwemeAdapter2 != null) {
            postAwemeAdapter2.showLoadMoreLoading();
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void DP() {
        Boolean boolValueOf;
        C10NH c10nh;
        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
        Boolean boolValueOf2 = null;
        if (c2262741DafLJJIFFI != null) {
            boolValueOf = Boolean.valueOf(c2262741DafLJJIFFI.LJFF);
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf)) {
            C2262741Daf c2262741DafLJJIFFI2 = LJJIFFI();
            if (c2262741DafLJJIFFI2 != null) {
                boolValueOf2 = Boolean.valueOf(c2262741DafLJJIFFI2.LJII);
            }
            if (!C098S.LIZIZ(boolValueOf2) && isViewValid() && (c10nh = this.f11874m) != null) {
                DmtStatusView dmtStatusView = c10nh.LIZIZ;
                if (dmtStatusView != null) {
                    C931360aEd.LIZJ(dmtStatusView);
                }
                c10nh.LIZJ();
            }
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void FJ() {
        View view;
        if (LJJIJ()) {
            Fragment fragment = this.b;
            if (fragment != null && (view = fragment.getView()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10RY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PostTabListRVComponent postTabListRVComponent = this.a;
                        C10NH c10nh = postTabListRVComponent.f11874m;
                        if (c10nh != null) {
                            c10nh.LJ(postTabListRVComponent.LJIJJLI());
                        }
                    }
                });
                return;
            }
            return;
        }
        C10NH c10nh = this.f11874m;
        if (c10nh == null) {
            return;
        }
        c10nh.LIZIZ();
    }

    public void LJJIIJ() {
        InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
        if (interfaceC2262851DaqLJJ != null) {
            interfaceC2262851DaqLJJ.m4(false);
        }
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null) {
            c2262381Da5LJIIJ.LIZIZ = 0;
        }
        C2261961DYp c2261961DYp = this.r;
        if (c2261961DYp != null) {
            c2261961DYp.LIZJ.LIZIZ();
            c2261961DYp.LJFF.clear();
        }
    }

    public final boolean LJJIJ() {
        if (!LJIJJLI()) {
            return true;
        }
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter == null || !postAwemeAdapter.LLZIL()) {
            PostAwemeAdapter postAwemeAdapter2 = this.k;
            if (postAwemeAdapter2 != null) {
                if (postAwemeAdapter2.C1 == null) {
                    if (postAwemeAdapter2.getItemCount() == 0) {
                        return true;
                    }
                }
            }
            PostAwemeAdapter postAwemeAdapter3 = this.k;
            if (postAwemeAdapter3 != null && postAwemeAdapter3.LLLZZ() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void initData() {
        RecyclerView.RecycledViewPool recycledViewPool;
        initAdapter();
        initListView();
        InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
        if (interfaceC2263171DbMLJIIIZ != null) {
            interfaceC2263171DbMLJIIIZ.initData();
        }
        RecyclerViewPresenter recyclerViewPresenter = this.j;
        RecyclerView recyclerView = recyclerViewPresenter.LIZIZ;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(6);
        }
        RecyclerView recyclerView2 = recyclerViewPresenter.LIZIZ;
        if (recyclerView2 != null && (recycledViewPool = recyclerView2.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(0, 20);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void qf() {
        PostAwemeAdapter postAwemeAdapter;
        View view;
        if (isViewValid() && (postAwemeAdapter = this.k) != null) {
            C10ME c10me = postAwemeAdapter.g2;
            if (c10me != null) {
                c10me.a.showLoading();
            }
            postAwemeAdapter.o3 = 0;
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            C10ME c10me2 = postAwemeAdapter.g2;
            if (c10me2 != null) {
                view = c10me2.itemView;
            } else {
                view = null;
            }
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view) && postAwemeAdapter.G3 < 0) {
                postAwemeAdapter.G3 = System.currentTimeMillis();
            }
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void zh() {
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null && postAwemeAdapter.getItemCount() == 0) {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.setImportantForAccessibility(2);
            }
            C10NH c10nh = this.f11874m;
            if (c10nh != null) {
                c10nh.LIZIZ();
            }
            InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
            if (interfaceC19288210RhIZ0 != null) {
                interfaceC19288210RhIZ0.LJ(LJJJ(), 0, true);
            }
        }
    }

    public PostTabListRVComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PostTabListRVComponent_<init>_mHandlerPost");
        this.f11875t = transmitHandler;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 468));
    }

    @Override // X.InterfaceC2262521DaJ
    public final void onShowLoading() {
        Boolean boolValueOf;
        C10NH c10nh = this.f11874m;
        if (c10nh != null) {
            boolValueOf = Boolean.valueOf(c10nh.LJI);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C10NH c10nh2 = this.f11874m;
            if (c10nh2 != null) {
                DmtStatusView dmtStatusView = c10nh2.LIZ;
                if (dmtStatusView != null) {
                    TimonTransmit.android_view_View_removeCallbacks(dmtStatusView, c10nh2.LJIIIIZZ);
                    ViewParent parent = dmtStatusView.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    TransitionManager.LIZ((ViewGroup) parent);
                    dmtStatusView.showLoading();
                }
                View view = c10nh2.LIZJ;
                if (view != null) {
                    C931360aEd.LJ(view);
                }
                C931360aEd.LIZJ(c10nh2.LIZIZ);
                return;
            }
            return;
        }
        if (ProfileNetworkErrorUIOptExp.LIZ()) {
            PostAwemeAdapter postAwemeAdapter = this.k;
            if (postAwemeAdapter == null || postAwemeAdapter.LLLZZ() != 0) {
                return;
            }
            PostAwemeAdapter postAwemeAdapter2 = this.k;
            if (postAwemeAdapter2 != null && postAwemeAdapter2.LLZIL()) {
                return;
            }
        } else {
            PostAwemeAdapter postAwemeAdapter3 = this.k;
            if (postAwemeAdapter3 == null || postAwemeAdapter3.getItemCount() != 0) {
                return;
            }
            PostAwemeAdapter postAwemeAdapter4 = this.k;
            if (postAwemeAdapter4 != null && postAwemeAdapter4.LLZIL()) {
                return;
            }
        }
        C10NH c10nh3 = this.f11874m;
        if (c10nh3 == null) {
            return;
        }
        DmtStatusView dmtStatusView2 = c10nh3.LIZIZ;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        c10nh3.LIZJ();
    }

    @Override // X.InterfaceC2262521DaJ
    public final void showCover() {
        Boolean boolValueOf;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        AbsFragment absFragment;
        RecyclerViewPresenter recyclerViewPresenter = this.j;
        Fragment fragment = recyclerViewPresenter.LJIIL;
        if ((fragment instanceof AbsFragment) && (absFragment = (AbsFragment) fragment) != null) {
            boolValueOf = Boolean.valueOf(absFragment.isViewValid());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (recyclerView = recyclerViewPresenter.LIZIZ) != null) {
            PostAwemeAdapter postAwemeAdapter = recyclerViewPresenter.LIZLLL;
            if (postAwemeAdapter != null) {
                if (!postAwemeAdapter.N) {
                    postAwemeAdapter.N = true;
                } else {
                    return;
                }
            }
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView recyclerView2 = recyclerViewPresenter.LIZIZ;
                if (recyclerView2 != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) {
                    C1DXR c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class);
                    if (c1dxr != null) {
                        c1dxr.LJJ();
                    }
                    InterfaceC869940Xxl<RecyclerView.ViewHolder> interfaceC869940Xxl = recyclerViewPresenter.LJIILL;
                    if (interfaceC869940Xxl != null) {
                        interfaceC869940Xxl.LJFF(viewHolderFindViewHolderForAdapterPosition);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2263231DbS, X.InterfaceC2262521DaJ
    public void t1() {
        C11ET c11et;
        ProfileUnLoginPostGuide profileUnLoginPostGuide;
        Aweme aweme;
        PandaLog.LIZLLL("PostTabFragment2TAG", "swapAdapter()");
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter == null) {
            return;
        }
        User user = null;
        Collection collection = postAwemeAdapter.mItems;
        MediaMixList mediaMixList = postAwemeAdapter.T;
        MediaPlayletList mediaPlayletList = postAwemeAdapter.U;
        MediaPlayletList mediaPlayletList2 = postAwemeAdapter.V;
        CombineMixListResponse combineMixListResponse = postAwemeAdapter.W;
        boolean zLLZLL = false;
        boolean z = postAwemeAdapter.f11870O;
        boolean zLLZLI = postAwemeAdapter.LLZLI();
        PostAwemeAdapter postAwemeAdapter2 = this.k;
        if (postAwemeAdapter2 != null) {
            c11et = postAwemeAdapter2.P2;
            profileUnLoginPostGuide = postAwemeAdapter2.T2;
            zLLZLL = postAwemeAdapter2.LLZLL();
        } else {
            c11et = null;
            profileUnLoginPostGuide = null;
        }
        initAdapter();
        PostAwemeAdapter postAwemeAdapter3 = this.k;
        if (postAwemeAdapter3 != null) {
            postAwemeAdapter3.G2 = zLLZLI;
            postAwemeAdapter3.P2 = c11et;
            postAwemeAdapter3.T2 = profileUnLoginPostGuide;
            postAwemeAdapter3.V2 = zLLZLL;
            postAwemeAdapter3.setData(collection);
        }
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null) {
            aweme = c2262381Da5LJIIJ.LJII;
        } else {
            aweme = null;
        }
        LJIJJ(aweme);
        RecyclerView recyclerView = this.g;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.k);
        }
        showCover();
        PostAwemeAdapter postAwemeAdapter4 = this.k;
        if (postAwemeAdapter4 != null) {
            C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
            if (c2262741DafLJJIFFI != null) {
                user = c2262741DafLJJIFFI.LIZ;
            }
            postAwemeAdapter4.n(mediaMixList, mediaPlayletList, mediaPlayletList2, user);
        }
        PostAwemeAdapter postAwemeAdapter5 = this.k;
        if (postAwemeAdapter5 != null) {
            postAwemeAdapter5.l(combineMixListResponse);
        }
        PostAwemeAdapter postAwemeAdapter6 = this.k;
        if (postAwemeAdapter6 != null) {
            postAwemeAdapter6.f11870O = z;
        }
    }

    public final void LJJIIJZLJL() {
        Boolean boolValueOf;
        boolean z;
        Collection collection;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        InterfaceC19288210Rh interfaceC19288210RhIZ0;
        InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
        if (interfaceC2263171DbMLJIIIZ != null) {
            interfaceC2263171DbMLJIIIZ.Kl(getHasMore());
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        User user = null;
        if (absPostAwemeModelOT != null) {
            boolValueOf = Boolean.valueOf(absPostAwemeModelOT.b);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
            if (interfaceC2262811DamQK0 != null) {
                boolValueOf2 = Boolean.valueOf(interfaceC2262811DamQK0.isLoading());
            } else {
                boolValueOf2 = null;
            }
            if (!C098S.LIZIZ(boolValueOf2)) {
                AbsPostAwemeModel absPostAwemeModelOT2 = oT();
                if (absPostAwemeModelOT2 != null) {
                    boolValueOf3 = Boolean.valueOf(absPostAwemeModelOT2.isHasMore());
                } else {
                    boolValueOf3 = null;
                }
                if (C098S.LIZ(boolValueOf3)) {
                    if (absPostAwemeModelOT2 != null) {
                        boolValueOf4 = Boolean.valueOf(absPostAwemeModelOT2.isDataEmpty());
                    } else {
                        boolValueOf4 = null;
                    }
                    if (C098S.LIZIZ(boolValueOf4) && (interfaceC19288210RhIZ0 = iZ0()) != null) {
                        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
                        if (c2262741DafLJJIFFI != null) {
                            user = c2262741DafLJJIFFI.LIZ;
                        }
                        interfaceC19288210RhIZ0.LJFF(user);
                    }
                }
            }
        }
        RecyclerViewPresenter recyclerViewPresenter = this.j;
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null && (collection = postAwemeAdapter.mItems) != null && !collection.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        recyclerViewPresenter.LJIILIIL(z);
    }

    @Override // X.InterfaceC2263231DbS, X.InterfaceC2262521DaJ
    public void LLJILJILJ() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        InterfaceC2262851Daq interfaceC2262851DaqLJJ;
        PostAwemeAdapter postAwemeAdapter;
        C10ME c10me;
        PostAwemeAdapter postAwemeAdapter2;
        MutableLiveData<Integer> mutableLiveDataYk1;
        int iRoundToInt;
        PostAwemeAdapter postAwemeAdapter3;
        Boolean boolValueOf3 = null;
        int iLIZIZ = 0;
        if (this.s || ((postAwemeAdapter3 = this.k) != null && postAwemeAdapter3.LLZLLLL() > 0)) {
            this.s = false;
            if (getHasMore() && (postAwemeAdapter2 = this.k) != null) {
                postAwemeAdapter2.b();
            }
            InterfaceC2262851Daq interfaceC2262851DaqLJJ2 = LJJ();
            if (interfaceC2262851DaqLJJ2 != null) {
                boolValueOf = Boolean.valueOf(interfaceC2262851DaqLJJ2.v11());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf) && (postAwemeAdapter = this.k) != null && C214800lT.LIZ && (c10me = postAwemeAdapter.g2) != null) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                View view = c10me.itemView;
                c2261691DXo.getClass();
                if (C2261691DXo.LJIILIIL(view)) {
                    InterfaceC1512505pI interfaceC1512505pI = postAwemeAdapter.o;
                    if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                        Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                        ((InterfaceC1334200kiN) interfaceC1512505pI).ow(0);
                    }
                }
            }
            Fragment fragment = this.b;
            if (fragment != null) {
                boolValueOf2 = Boolean.valueOf(fragment.getUserVisibleHint());
            } else {
                boolValueOf2 = null;
            }
            if (C098S.LIZIZ(boolValueOf2) && (interfaceC2262851DaqLJJ = LJJ()) != null) {
                interfaceC2262851DaqLJJ.V31(false);
            }
        }
        FragmentActivity fragmentActivityLIZLLL = LIZLLL();
        if (fragmentActivityLIZLLL != null) {
            ProfileMixListViewModel.Companion.getClass();
            ProfileMixListViewModel profileMixListViewModelLIZ = ProfileMixListViewModel.Companion.LIZ(fragmentActivityLIZLLL);
            if (profileMixListViewModelLIZ != null && (mutableLiveDataYk1 = profileMixListViewModelLIZ.Yk1()) != null) {
                PostAwemeAdapter postAwemeAdapter4 = this.k;
                if (postAwemeAdapter4 != null) {
                    boolValueOf3 = Boolean.valueOf(postAwemeAdapter4.LLZ());
                }
                if (C098S.LIZIZ(boolValueOf3)) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = 0;
                }
                ViewGroup viewGroup = this.h;
                if (viewGroup != null) {
                    iLIZIZ = LayoutParamExtensionsKt.LIZIZ(viewGroup);
                }
                mutableLiveDataYk1.postValue(Integer.valueOf(iRoundToInt + iLIZIZ));
            }
        }
        if (C10XK.LIZ(this) && LJIJJLI()) {
            C1DZX c1dzx = (C1DZX) LIZJ(C1DZX.class);
            if (c1dzx != null) {
                c1dzx.Vj1();
            }
            C1DZX c1dzx2 = (C1DZX) LIZJ(C1DZX.class);
            if (c1dzx2 != null) {
                c1dzx2.Ui1();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095 A[PHI: r10
      0x0095: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:42:0x0092, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initAdapter() {
        /*
            r14 = this;
            java.lang.Class<X.1Dbx> r0 = X.InterfaceC2263541Dbx.class
            r9 = r14
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r9.LIZJ(r0)
            X.1Dbx r0 = (X.InterfaceC2263541Dbx) r0
            if (r0 == 0) goto L8c
            X.05jg r8 = r0.tT0()
            if (r8 == 0) goto L8c
            X.1DbM r0 = r9.LJIIIZ()
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent r3 = r0.WR0()
            if (r3 == 0) goto L8c
            com.ss.android.ugc.aweme.profile.tab.presenter.RecyclerViewPresenter r1 = r9.j
            boolean r7 = r9.LJIJJLI()
            androidx.fragment.app.Fragment r13 = r9.b
            X.1Dac r12 = r9.IM0()
            X.1Day r2 = r9.LJIIL()
            r1.getClass()
            r1.getClass()
            r1.LJIILL = r9
            r1.LJIILLIIL = r3
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter r5 = new com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter
            r4 = 0
            if (r13 == 0) goto L97
            androidx.fragment.app.FragmentActivity r6 = r13.getActivity()
        L40:
            if (r2 == 0) goto L91
            X.1Daf r0 = r2.LIZIZ
            if (r0 == 0) goto L91
            java.lang.String r10 = r0.LIZIZ
        L48:
            X.1Daf r0 = r2.LIZIZ
            if (r0 == 0) goto L95
            java.lang.String r11 = r0.LIZJ
        L4e:
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r1.LIZLLL = r5
            if (r2 == 0) goto L8f
            X.1Da5 r0 = r2.LIZLLL
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.LJIILIIL
        L5b:
            r5.K = r0
            if (r2 == 0) goto L8d
            X.1Da5 r0 = r2.LIZLLL
            if (r0 == 0) goto L8d
            org.json.JSONObject r0 = r0.LJIILJJIL
        L65:
            r5.L = r0
            r5.o = r3
            if (r2 == 0) goto L75
            X.1Da5 r0 = r2.LIZLLL
            if (r0 == 0) goto L75
            boolean r0 = r0.LIZ
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L75:
            boolean r0 = X.C098S.LIZIZ(r4)
            r5.N = r0
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter r0 = r1.LIZLLL
            r9.k = r0
            java.lang.Class<X.1Dbt> r0 = X.InterfaceC2263501Dbt.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r9.LIZJ(r0)
            X.1Dbt r0 = (X.InterfaceC2263501Dbt) r0
            if (r0 == 0) goto L8c
            r0.initAdapter()
        L8c:
            return
        L8d:
            r0 = r4
            goto L65
        L8f:
            r0 = r4
            goto L5b
        L91:
            r10 = r4
            if (r2 == 0) goto L95
            goto L48
        L95:
            r11 = r4
            goto L4e
        L97:
            r6 = r4
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent.initAdapter():void");
    }

    @Override // X.InterfaceC2262521DaJ
    public void showLoadEmpty() {
        Boolean boolValueOf;
        PostTabListActionComponent postTabListActionComponentWR0;
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if (absPostAwemeModelOT != null && absPostAwemeModelOT.isHasMore()) {
            C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
            Boolean boolValueOf2 = null;
            if (c2262741DafLJJIFFI != null) {
                boolValueOf = Boolean.valueOf(c2262741DafLJJIFFI.LJII);
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                C2262741Daf c2262741DafLJJIFFI2 = LJJIFFI();
                if (c2262741DafLJJIFFI2 != null) {
                    boolValueOf2 = Boolean.valueOf(c2262741DafLJJIFFI2.LJFF);
                }
                if (!C098S.LIZIZ(boolValueOf2)) {
                    RecyclerViewPresenter recyclerViewPresenter = this.j;
                    AbsPostAwemeModel absPostAwemeModelOT2 = oT();
                    Intrinsics.checkNotNull(absPostAwemeModelOT2);
                    recyclerViewPresenter.LIZJ(absPostAwemeModelOT2);
                    this.j.LJIILIIL(true);
                    InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
                    if (interfaceC2263171DbMLJIIIZ != null && (postTabListActionComponentWR0 = interfaceC2263171DbMLJIIIZ.WR0()) != null) {
                        postTabListActionComponentWR0.loadMore(3);
                    }
                }
            }
        }
        C10NH c10nh = this.f11874m;
        if (c10nh != null) {
            DmtStatusView dmtStatusView = c10nh.LIZ;
            if (dmtStatusView != null) {
                dmtStatusView.setLoadSucceed();
            }
            DmtStatusView dmtStatusView2 = c10nh.LIZIZ;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setLoadSucceed();
            }
        }
        InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) LIZJ(InterfaceC2263341Dbd.class);
        if (interfaceC2263341Dbd != null) {
            interfaceC2263341Dbd.Cq0(false);
        }
        InterfaceC2263511Dbu interfaceC2263511Dbu = (InterfaceC2263511Dbu) LIZJ(InterfaceC2263511Dbu.class);
        if (interfaceC2263511Dbu != null) {
            interfaceC2263511Dbu.X1();
        }
        if (LJIJJLI()) {
            InterfaceC2263521Dbv interfaceC2263521Dbv = (InterfaceC2263521Dbv) LIZJ(InterfaceC2263521Dbv.class);
            if (interfaceC2263521Dbv != null) {
                interfaceC2263521Dbv.e20();
            }
            InterfaceC19501011Bd interfaceC19501011Bd = (InterfaceC19501011Bd) LIZJ(InterfaceC19501011Bd.class);
            if (interfaceC19501011Bd != null) {
                interfaceC19501011Bd.X1();
            }
        }
    }

    public void initListView() {
        PostTabFragment2 postTabFragment2;
        int iLJ;
        C10UV c10uv;
        C2262761Dah c2262761Dah;
        InterfaceC1017920cUF interfaceC1017920cUFWn0;
        InterfaceC19450710wY interfaceC19450710wY;
        Fragment fragment = this.b;
        Boolean boolValueOf = null;
        if ((fragment instanceof PostTabFragment2) && (postTabFragment2 = (PostTabFragment2) fragment) != null) {
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.setOverScrollMode(2);
            }
            RecyclerView recyclerView2 = this.g;
            if (recyclerView2 != null) {
                recyclerView2.setItemAnimator(null);
            }
            InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
            if (interfaceC2262851DaqLJJ != null) {
                interfaceC2262851DaqLJJ.initListView();
            }
            RecyclerView recyclerView3 = this.g;
            if (recyclerView3 != null) {
                ((C1218760hiB) this.n.getValue()).LIZIZ(recyclerView3, new ALambdaS932S0100000_48(this, 379));
                if (IPadUIService.LIZ.getInstance().LJIILJJIL() && (interfaceC19450710wY = (InterfaceC19450710wY) this.q.getValue()) != null) {
                    interfaceC19450710wY.LIZ(recyclerView3, new ALambdaS922S0100000_38(this, 743));
                }
            }
            InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
            if (interfaceC2263171DbMLJIIIZ != null && (interfaceC1017920cUFWn0 = interfaceC2263171DbMLJIIIZ.Wn0()) != null) {
                RecyclerView recyclerView4 = this.g;
                Intrinsics.checkNotNull(recyclerView4);
                C21635919f8.LIZ(recyclerView4, interfaceC1017920cUFWn0);
                this.g = recyclerView4;
            }
            RecyclerView recyclerView5 = this.g;
            if (recyclerView5 != null) {
                recyclerView5.setAdapter(this.k);
            }
            InterfaceC2263251DbU interfaceC2263251DbULJIJ = LJIJ();
            if (interfaceC2263251DbULJIJ != null) {
                interfaceC2263251DbULJIJ.initListView();
            }
            getContext();
            C2262931Day c2262931DayLJIIL = LJIIL();
            if (c2262931DayLJIIL != null && (c2262761Dah = c2262931DayLJIIL.LIZJ) != null) {
                iLJ = c2262761Dah.LIZIZ;
            } else {
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity fragmentActivityLIZLLL = LIZLLL();
                c14he.getClass();
                iLJ = C14HE.LJ(fragmentActivityLIZLLL);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult();
                RecyclerView recyclerView6 = this.g;
                if (recyclerView6 != null) {
                    recyclerView6.setPadding(0, 0, 0, iLJ);
                }
                this.j.LJII(postTabFragment2);
                if (C10XK.LIZ(this)) {
                    RecyclerView recyclerView7 = this.g;
                    if (recyclerView7 != null) {
                        RecyclerViewPresenter recyclerViewPresenter = this.j;
                        boolean zLJIJJLI = LJIJJLI();
                        recyclerViewPresenter.getClass();
                        recyclerViewPresenter.LIZ = true;
                        recyclerViewPresenter.LJI = zLJIJJLI;
                        recyclerViewPresenter.LJFF = this;
                        recyclerViewPresenter.LIZIZ = recyclerView7;
                        if (JxPostTabLayoutStyleExp.LIZ()) {
                            recyclerViewPresenter.LJIIJ();
                        } else {
                            recyclerViewPresenter.LJIIIZ();
                        }
                    }
                } else {
                    InterfaceC2262711Dac interfaceC2262711DacIM0 = IM0();
                    if (interfaceC2262711DacIM0 != null) {
                        RecyclerViewPresenter recyclerViewPresenter2 = this.j;
                        boolean zLJIJJLI2 = LJIJJLI();
                        RecyclerView rv = this.g;
                        Intrinsics.checkNotNull(rv);
                        recyclerViewPresenter2.getClass();
                        Intrinsics.checkNotNullParameter(rv, "rv");
                        recyclerViewPresenter2.LIZ = false;
                        recyclerViewPresenter2.LJI = zLJIJJLI2;
                        recyclerViewPresenter2.LJ = interfaceC2262711DacIM0;
                        recyclerViewPresenter2.LIZIZ = rv;
                        if (JxPostTabLayoutStyleExp.LIZ()) {
                            recyclerViewPresenter2.LJIIJ();
                        } else {
                            recyclerViewPresenter2.LJIIIZ();
                        }
                    }
                }
                RecyclerView recyclerView8 = this.g;
                C2262761Dah c2262761DahLJIL = LJIL();
                if (c2262761DahLJIL != null) {
                    c10uv = c2262761DahLJIL.LIZ;
                } else {
                    c10uv = null;
                }
                if (this.r == null && c10uv != null && recyclerView8 != null) {
                    C2261961DYp c2261961DYp = new C2261961DYp(postTabFragment2, c10uv, recyclerView8, postTabFragment2);
                    this.r = c2261961DYp;
                    Intrinsics.checkNotNull(c2261961DYp);
                    C2262761Dah c2262761DahLJIL2 = LJIL();
                    if (c2262761DahLJIL2 != null) {
                        boolValueOf = Boolean.valueOf(c2262761DahLJIL2.LIZJ);
                    }
                    boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
                    ItemVisibleObserver itemVisibleObserver = c2261961DYp.LIZJ;
                    itemVisibleObserver.LJI = zLIZIZ;
                    if (zLIZIZ) {
                        OtherEventObserver otherEventObserver = itemVisibleObserver.LIZLLL;
                        if (otherEventObserver != null) {
                            otherEventObserver.LIZ(ItemVisibleObserver.VisibleReason.PAGE_SELECTED);
                            return;
                        }
                        return;
                    }
                    c2261961DYp.LIZLLL.clear();
                    c2261961DYp.LJ.LIZJ = false;
                    return;
                }
                return;
            }
            callScope.getCallResult();
            throw new KotlinNothingValueException();
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public void showEmptyView() {
        String string;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        int iRoundToInt;
        int iRoundToInt2;
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if (absPostAwemeModelOT == null || (string = absPostAwemeModelOT.LJJIIJ()) == null) {
            string = "";
        }
        C10NH c10nh = this.f11874m;
        if (c10nh != null) {
            Context context = getContext();
            C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
            User user = null;
            if (c2262741DafLJJIFFI != null) {
                boolValueOf = Boolean.valueOf(c2262741DafLJJIFFI.LJFF);
            } else {
                boolValueOf = null;
            }
            boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
            C2262741Daf c2262741DafLJJIFFI2 = LJJIFFI();
            if (c2262741DafLJJIFFI2 != null) {
                boolValueOf2 = Boolean.valueOf(c2262741DafLJJIFFI2.LJII);
            } else {
                boolValueOf2 = null;
            }
            boolean zLIZIZ2 = C098S.LIZIZ(boolValueOf2);
            boolean zLJIJJLI = LJIJJLI();
            AbsPostAwemeModel absPostAwemeModelOT2 = oT();
            if (absPostAwemeModelOT2 != null && absPostAwemeModelOT2.LJJIJL()) {
                z = true;
            } else {
                z = false;
            }
            C2262741Daf c2262741DafLJJIFFI3 = LJJIFFI();
            if (c2262741DafLJJIFFI3 != null) {
                user = c2262741DafLJJIFFI3.LIZ;
            }
            if (context != null) {
                c10nh.LIZJ();
                int iLIZ = C10NH.LIZ(zLIZIZ, zLIZIZ2, zLJIJJLI);
                if (iLIZ != 0 && c10nh.LJ != null) {
                    DmtStatusView dmtStatusView = c10nh.LIZIZ;
                    if (dmtStatusView != null) {
                        dmtStatusView.reset();
                    }
                    DmtStatusView dmtStatusView2 = c10nh.LIZIZ;
                    if (dmtStatusView2 != null) {
                        C931360aEd.LIZJ(dmtStatusView2);
                    }
                    c10nh.LIZJ();
                    if (z) {
                        if (TextUtils.isEmpty(string)) {
                            string = context.getString(R.string.__res_0x7f116ebb);
                        }
                        C2261691DXo.LIZ.getClass();
                        DmtTextView dmtTextViewLIZIZ = C2261691DXo.LIZIZ(context, string);
                        dmtTextViewLIZIZ.setTextSize(12.0f);
                        DmtStatusView.Builder builder = c10nh.LJ;
                        Intrinsics.checkNotNull(builder);
                        builder.setEmptyView(dmtTextViewLIZIZ);
                        DmtTextView dmtTextViewLIZIZ2 = C2261691DXo.LIZIZ(context, string);
                        dmtTextViewLIZIZ2.setTextSize(12.0f);
                        DmtStatusView.Builder builder2 = c10nh.LJFF;
                        Intrinsics.checkNotNull(builder2);
                        builder2.setEmptyView(dmtTextViewLIZIZ2);
                        c10nh.LJFF();
                        return;
                    }
                    if (!zLJIJJLI) {
                        if (ProfileEmptyStatusUIOptExp.LIZ()) {
                            DmtStatusView.Builder builder3 = c10nh.LJ;
                            if (builder3 != null) {
                                int i = C0XZV.LIZ;
                                String string2 = context.getString(R.string.__res_0x7f112b55);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(C19294910Tw.LIZJ(user, false, false));
                                sb.append(context.getString(R.string.__res_0x7f117005));
                                builder3.LIZJ(C0XZV.LIZ(context, string2, StringBuilderCache.release(sb), 0, false), new ViewGroup.LayoutParams(-1, -2));
                            }
                            DmtStatusView.Builder builder4 = c10nh.LJFF;
                            if (builder4 != null) {
                                int i2 = C0XZV.LIZ;
                                String string3 = context.getString(R.string.__res_0x7f112b55);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(C19294910Tw.LIZJ(user, false, false));
                                sb2.append(context.getString(R.string.__res_0x7f117005));
                                builder4.LIZJ(C0XZV.LIZ(context, string3, StringBuilderCache.release(sb2), 0, false), new ViewGroup.LayoutParams(-1, -2));
                            }
                            DmtStatusView dmtStatusView3 = c10nh.LIZIZ;
                            if (dmtStatusView3 != null) {
                                if (ProfileEmptyStatusUIOptExp.LIZ()) {
                                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + c10nh.LJII;
                                } else {
                                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                }
                                LayoutParamExtensionsKt.LJII(iRoundToInt2, dmtStatusView3);
                            }
                        } else {
                            DmtStatusView.Builder builder5 = c10nh.LJ;
                            if (builder5 != null) {
                                builder5.setEmptyView(C10NH.LIZLLL(c10nh, context));
                            }
                            DmtStatusView.Builder builder6 = c10nh.LJFF;
                            if (builder6 != null) {
                                builder6.setEmptyView(C10NH.LIZLLL(c10nh, context));
                            }
                        }
                    } else if (ProfileEmptyStatusUIOptExp.LIZ()) {
                        DmtStatusView.Builder builder7 = c10nh.LJ;
                        if (builder7 != null) {
                            int i3 = C0XZV.LIZ;
                            String string4 = context.getString(R.string.__res_0x7f112b55);
                            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                            String string5 = context.getString(R.string.__res_0x7f116b78);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            builder7.LIZJ(C0XZV.LIZ(context, string4, string5, 0, false), new ViewGroup.LayoutParams(-1, -2));
                        }
                        DmtStatusView.Builder builder8 = c10nh.LJFF;
                        if (builder8 != null) {
                            int i4 = C0XZV.LIZ;
                            String string6 = context.getString(R.string.__res_0x7f112b55);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            String string7 = context.getString(R.string.__res_0x7f116b78);
                            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                            builder8.LIZJ(C0XZV.LIZ(context, string6, string7, 0, false), new ViewGroup.LayoutParams(-1, -2));
                        }
                        DmtStatusView dmtStatusView4 = c10nh.LIZIZ;
                        if (dmtStatusView4 != null) {
                            if (ProfileEmptyStatusUIOptExp.LIZ()) {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + c10nh.LJII;
                            } else {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            LayoutParamExtensionsKt.LJII(iRoundToInt, dmtStatusView4);
                        }
                    } else {
                        DmtStatusView.Builder builder9 = c10nh.LJ;
                        if (builder9 != null) {
                            C2261691DXo.LIZ.getClass();
                            builder9.setEmptyView(C2261691DXo.LIZ(context, iLIZ));
                        }
                        DmtStatusView.Builder builder10 = c10nh.LJFF;
                        if (builder10 != null) {
                            C2261691DXo.LIZ.getClass();
                            builder10.setEmptyView(C2261691DXo.LIZ(context, iLIZ));
                        }
                    }
                    c10nh.LJFF();
                }
                DmtStatusView dmtStatusView5 = c10nh.LIZIZ;
                if (dmtStatusView5 != null) {
                    dmtStatusView5.setMinimumHeight(UnitUtils.dp2px(100.0d));
                }
                DmtStatusView dmtStatusView6 = c10nh.LIZIZ;
                if (dmtStatusView6 == null) {
                    return;
                }
                dmtStatusView6.showEmpty();
            }
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void LJIJJ(Aweme aweme) {
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            postAwemeAdapter.Z = aweme;
        }
    }

    @Override // X.InterfaceC2263231DbS
    public final void T0(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC2263251DbU interfaceC2263251DbULJIJ = LJIJ();
        if (interfaceC2263251DbULJIJ != null) {
            interfaceC2263251DbULJIJ.T0(value);
        }
    }

    @Override // X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        InterfaceC869940Xxl interfaceC869940Xxl;
        if (viewHolder != null && viewHolder.getItemViewType() == 0 && (interfaceC869940Xxl = (InterfaceC869940Xxl) LIZJ(InterfaceC2248511Cso.class)) != null) {
            interfaceC869940Xxl.LJFF(viewHolder);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void onItemChanged(int i) {
        PostAwemeAdapter postAwemeAdapter;
        if (isViewValid() && (postAwemeAdapter = this.k) != null) {
            postAwemeAdapter.notifyItemChanged(postAwemeAdapter.LLLZL() + i);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void qh(Exception exc) {
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            C10ME c10me = postAwemeAdapter.g2;
            if (c10me != null) {
                c10me.a.showError();
            }
            postAwemeAdapter.o3 = 2;
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void showLoadMoreError(Exception exc) {
        PostAwemeAdapter postAwemeAdapter = this.k;
        Intrinsics.checkNotNull(postAwemeAdapter);
        if (postAwemeAdapter.getItemCount() == 0) {
            LJJII();
            InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
            if (interfaceC19288210RhIZ0 != null) {
                interfaceC19288210RhIZ0.LJ(LJJJ(), 0, true);
            }
        }
        PostAwemeAdapter postAwemeAdapter2 = this.k;
        if (postAwemeAdapter2 != null) {
            postAwemeAdapter2.LLLLLLZZ();
        }
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoEvent() eventType: ");
        sb.append(i);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        if ((i != 15 && i != 2 && i != 13 && i != 21 && i != 58 && i != 74 && i != 75) || !isViewValid()) {
            return;
        }
        LJJIIZI(event);
    }

    @Override // X.InterfaceC2262521DaJ
    public final void showLoadError(Exception exc) {
        InterfaceC19288210Rh interfaceC19288210RhIZ0;
        if (LJJIJ()) {
            PandaLog.LIZLLL("PostTabFragment2TAG", "showLoadError() showErrorView");
            boolean zLJIJJLI = LJIJJLI();
            InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) LIZJ(InterfaceC19509511Ek.class);
            if (interfaceC19509511Ek != null) {
                interfaceC19509511Ek.X01();
            }
            C10NH c10nh = this.f11874m;
            if (c10nh != null) {
                c10nh.LJ(zLJIJJLI);
            }
            if (ProfileNetworkErrorUIOptExp.LIZ() && (interfaceC19288210RhIZ0 = iZ0()) != null) {
                interfaceC19288210RhIZ0.LJI(LJJJ());
                return;
            }
            return;
        }
        PandaLog.LIZLLL("PostTabFragment2TAG", "showLoadError() hideAllStatusView");
        LJJII();
    }

    @Override // X.InterfaceC2262521DaJ
    public final void onItemDeleted(int i) {
        PostAwemeAdapter postAwemeAdapter;
        int itemCount;
        int basicItemCount;
        Object objValueOf;
        PostAwemeAdapter postAwemeAdapter2;
        if (!isViewValid()) {
            return;
        }
        PostAwemeAdapter postAwemeAdapter3 = this.k;
        if ((postAwemeAdapter3 != null && postAwemeAdapter3.LLZIL()) || ((postAwemeAdapter = this.k) != null && postAwemeAdapter.j())) {
            i++;
        }
        PostAwemeAdapter postAwemeAdapter4 = this.k;
        if (postAwemeAdapter4 != null) {
            itemCount = postAwemeAdapter4.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i > itemCount) {
            return;
        }
        PostAwemeAdapter postAwemeAdapter5 = this.k;
        if (postAwemeAdapter5 != null) {
            basicItemCount = postAwemeAdapter5.getBasicItemCount();
        } else {
            basicItemCount = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemDeleted, itemCount=");
        sb.append(basicItemCount);
        sb.append(", needShowPublishGuideStripes=");
        PostAwemeAdapter postAwemeAdapter6 = this.k;
        if (postAwemeAdapter6 != null) {
            objValueOf = Boolean.valueOf(postAwemeAdapter6.LLZLI());
        } else {
            objValueOf = null;
        }
        sb.append(objValueOf);
        PandaLog.LIZLLL("post_tab_log", StringBuilderCache.release(sb));
        if (basicItemCount == 1 && (postAwemeAdapter2 = this.k) != null && postAwemeAdapter2.LLZLI() && ProfileUserInfoTaskHorizontalCardExp.LIZ() && ProfileUserTaskHorizonCardSettings.LIZ().LIZ()) {
            PostAwemeAdapter postAwemeAdapter7 = this.k;
            if (postAwemeAdapter7 != null) {
                postAwemeAdapter7.G2 = false;
                postAwemeAdapter7.notifyDataSetChanged();
            }
        } else {
            PostAwemeAdapter postAwemeAdapter8 = this.k;
            if (postAwemeAdapter8 != null) {
                postAwemeAdapter8.notifyItemRemoved(i);
            }
        }
        if (((Boolean) ProfilePostEmptyWithPrivateScrollFix.LIZ.getValue()).booleanValue()) {
            PostAwemeAdapter postAwemeAdapter9 = this.k;
            if (postAwemeAdapter9 != null) {
                if (postAwemeAdapter9.getBasicItemCount() - ((postAwemeAdapter9.LLZ() ? 1 : 0) + (postAwemeAdapter9.LLZLI() ? 1 : 0)) != 0) {
                    return;
                }
            } else {
                return;
            }
        } else {
            PostAwemeAdapter postAwemeAdapter10 = this.k;
            if (postAwemeAdapter10 == null || postAwemeAdapter10.getBasicItemCount() != 0) {
                return;
            }
        }
        showEmptyView();
        this.j.LJIILIIL(true);
        InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
        if (interfaceC19288210RhIZ0 != null) {
            interfaceC19288210RhIZ0.LJ(LJJJ(), 0, true);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void Wx(String str, String str2) {
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            postAwemeAdapter.H0 = str;
            postAwemeAdapter.L0 = str2;
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void qF0(String str, String str2) {
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            postAwemeAdapter.F = str;
            postAwemeAdapter.G = str2;
        }
    }

    @Override // X.InterfaceC2263231DbS, X.InterfaceC2262521DaJ
    public final void LJLJJL(int i, boolean z) {
        if (C10XK.LIZ(this)) {
            InterfaceC2263331Dbc interfaceC2263331Dbc = (InterfaceC2263331Dbc) LIZJ(InterfaceC2263331Dbc.class);
            if (interfaceC2263331Dbc != null) {
                interfaceC2263331Dbc.LJLJJL(i, z);
                return;
            }
            return;
        }
        Context context = getContext();
        if (context != null) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            }
            if (z) {
                ProfileSerialGradientView profileSerialGradientView = this.f;
                if (profileSerialGradientView != null) {
                    profileSerialGradientView.setVisibility(0);
                    return;
                }
                return;
            }
            ProfileSerialGradientView profileSerialGradientView2 = this.f;
            if (profileSerialGradientView2 == null) {
                return;
            }
            profileSerialGradientView2.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public final void onItemInserted(List<Aweme> list, int i) {
        PostAwemeAdapter postAwemeAdapter;
        if (!isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        PostAwemeAdapter postAwemeAdapter2 = this.k;
        if ((postAwemeAdapter2 != null && postAwemeAdapter2.LLZIL()) || ((postAwemeAdapter = this.k) != null && postAwemeAdapter.j())) {
            i++;
        }
        PostAwemeAdapter postAwemeAdapter3 = this.k;
        if (postAwemeAdapter3 != null && postAwemeAdapter3.LLZLLLL() == 0) {
            PostAwemeAdapter postAwemeAdapter4 = this.k;
            if (postAwemeAdapter4 != null) {
                postAwemeAdapter4.setData(list);
            }
            LJJII();
        } else {
            PostAwemeAdapter postAwemeAdapter5 = this.k;
            if (postAwemeAdapter5 != null) {
                postAwemeAdapter5.notifyItemInserted(i);
            }
            InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
            if (interfaceC2262851DaqLJJ != null) {
                interfaceC2262851DaqLJJ.LLLLLZL();
            }
        }
        LJJII();
        InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
        if (interfaceC19288210RhIZ0 != null) {
            interfaceC19288210RhIZ0.LJ(LJJJ(), 0, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    @Override // X.InterfaceC2262521DaJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Zb(com.ss.android.ugc.aweme.feed.model.FeedItemList r8, int r9) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent.Zb(com.ss.android.ugc.aweme.feed.model.FeedItemList, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01bd  */
    @Override // X.InterfaceC2262521DaJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent.onRefreshResult(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        PostTabFragment2 postTabFragment2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        C1DZA c1dza = null;
        if ((fragment instanceof PostTabFragment2) && (postTabFragment2 = (PostTabFragment2) fragment) != null) {
            c1dza = new C1DZA(postTabFragment2);
        }
        this.l = c1dza;
    }

    @Override // X.InterfaceC2262521DaJ
    public void Mc(FeedItemList feedItemList, FeedItemList feedItemList2, FeedItemList feedItemList3) {
        List<Aweme> items;
        C2261961DYp c2261961DYp;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && (!items.isEmpty()) && (c2261961DYp = this.r) != null) {
            ItemVisibleObserver itemVisibleObserver = c2261961DYp.LIZJ;
            TimonTransmit.android_view_View_postDelayed(itemVisibleObserver.LIZ, new RunnableC986950bgI(itemVisibleObserver), 500L);
        }
    }

    @Override // X.InterfaceC2262521DaJ
    public void uc(FeedItemList feedItemList, FeedItemList feedItemList2, int i) {
        InterfaceC1017920cUF interfaceC1017920cUFWn0;
        InterfaceC19288210Rh interfaceC19288210RhIZ0;
        if (feedItemList != null && isViewValid()) {
            List<Aweme> items = feedItemList.getItems();
            boolean zIsHasMore = feedItemList.isHasMore();
            boolean zIsForwardHasMore = feedItemList.isForwardHasMore();
            PostAwemeAdapter postAwemeAdapter = this.k;
            if (postAwemeAdapter != null) {
                postAwemeAdapter.resetLoadMoreState();
            }
            PostAwemeAdapter postAwemeAdapter2 = this.k;
            if (postAwemeAdapter2 != null) {
                postAwemeAdapter2.y2 = true;
                if (!zIsHasMore || !postAwemeAdapter2.f11871X) {
                    postAwemeAdapter2.f11871X = zIsHasMore;
                } else {
                    postAwemeAdapter2.f11871X = zIsHasMore;
                }
            }
            InterfaceC2263271DbW interfaceC2263271DbW = (InterfaceC2263271DbW) LIZJ(InterfaceC2263271DbW.class);
            if (interfaceC2263271DbW != null) {
                interfaceC2263271DbW.Q90(zIsForwardHasMore);
            }
            PostAwemeAdapter postAwemeAdapter3 = this.k;
            if (postAwemeAdapter3 != null && postAwemeAdapter3.getItemCount() == 0) {
                if (!CollectionUtils.isEmpty(items)) {
                    InterfaceC19288210Rh interfaceC19288210RhIZ02 = iZ0();
                    if (interfaceC19288210RhIZ02 != null) {
                        interfaceC19288210RhIZ02.LJ(LJJJ(), 0, false);
                    }
                } else if (!zIsHasMore && (interfaceC19288210RhIZ0 = iZ0()) != null) {
                    interfaceC19288210RhIZ0.LJ(LJJJ(), 0, true);
                }
            }
            if (feedItemList.getLocateFrom() != 0) {
                PostAwemeAdapter postAwemeAdapter4 = this.k;
                if (postAwemeAdapter4 != null) {
                    postAwemeAdapter4.setData(items);
                }
            } else {
                PostAwemeAdapter postAwemeAdapter5 = this.k;
                if (postAwemeAdapter5 != null) {
                    postAwemeAdapter5.LLLLZI(items);
                }
            }
            InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
            if (interfaceC2262851DaqLJJ != null) {
                interfaceC2262851DaqLJJ.setHasMore(zIsHasMore);
            }
            InterfaceC2262851Daq interfaceC2262851DaqLJJ2 = LJJ();
            if (interfaceC2262851DaqLJJ2 != null) {
                interfaceC2262851DaqLJJ2.m4(zIsForwardHasMore);
            }
            InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
            if (interfaceC2263171DbMLJIIIZ != null && (interfaceC1017920cUFWn0 = interfaceC2263171DbMLJIIIZ.Wn0()) != null) {
                interfaceC1017920cUFWn0.handleHasMore(zIsHasMore);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        PostAwemeAdapter postAwemeAdapter;
        C1DZW c1dzw;
        C2262231DZq c2262231DZq;
        IProfileTabVisibleListener.VisibleChangeType visibleChangeType;
        C19275810Mn c19275810Mn;
        Boolean bool;
        String str;
        RecyclerView recyclerView;
        PostTabFragment2 postTabFragment2LIZ;
        PostAwemeAdapter postAwemeAdapter2;
        Boolean boolValueOf;
        Fragment fragment;
        Boolean boolValueOf2;
        PostTabListActionComponent postTabListActionComponentWR0;
        JSONObject jSONObject;
        String str2;
        String str3;
        String str4;
        Aweme aweme;
        PostTabFragment2 postTabFragment2LIZ2;
        C10Z4 c10z4;
        View view;
        String tabName;
        Fragment fragment2;
        MutableLiveData<Integer> mutableLiveDataYk1;
        Boolean boolValueOf3;
        View viewLIZ;
        C2262741Daf c2262741Daf;
        C2262741Daf c2262741Daf2;
        RecyclerView.ItemAnimator itemAnimator;
        FpsRecyclerView fpsRecyclerView;
        Boolean boolValueOf4 = null;
        boolValueOf = null;
        Boolean boolValueOf5 = null;
        Boolean boolValueOf6 = null;
        String str5 = null;
        if (i == 201) {
            if ((c039g instanceof C10Z4) && (c10z4 = (C10Z4) c039g) != null && (view = c10z4.LIZ) != null) {
                if (!C10XK.LIZ(this)) {
                    this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u0h);
                    this.f = (ProfileSerialGradientView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u0g);
                }
                RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihw);
                this.g = recyclerView2;
                if (recyclerView2 != null) {
                    recyclerView2.setImportantForAccessibility(2);
                }
                RecyclerView recyclerView3 = this.g;
                if ((recyclerView3 instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView3) != null) {
                    fpsRecyclerView.setLabel("profile_list");
                }
                RecyclerView recyclerView4 = this.g;
                if (recyclerView4 != null && (itemAnimator = recyclerView4.getItemAnimator()) != null) {
                    itemAnimator.setAddDuration(0L);
                }
                this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihx);
                DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipc);
                DmtStatusView dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipd);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ProfileDarkBgExp.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.i = dmtStatusView2;
                this.f11874m = new C10NH(dmtStatusView, dmtStatusView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (InterfaceC2263341Dbd) LIZJ(InterfaceC2263341Dbd.class));
                C1DZD c1dzdPy = py();
                if (c1dzdPy != null) {
                    tabName = c1dzdPy.getTabName();
                } else {
                    tabName = null;
                }
                C10NH c10nh = this.f11874m;
                if (c10nh != null) {
                    Context context = getContext();
                    C2262931Day c2262931DayLJIIL = LJIIL();
                    if (c2262931DayLJIIL != null && (c2262741Daf2 = c2262931DayLJIIL.LIZIZ) != null) {
                        boolValueOf3 = Boolean.valueOf(c2262741Daf2.LJFF);
                    } else {
                        boolValueOf3 = null;
                    }
                    boolean zLIZIZ = C098S.LIZIZ(boolValueOf3);
                    C2262931Day c2262931DayLJIIL2 = LJIIL();
                    if (c2262931DayLJIIL2 != null && (c2262741Daf = c2262931DayLJIIL2.LIZIZ) != null) {
                        boolValueOf5 = Boolean.valueOf(c2262741Daf.LJII);
                    }
                    boolean zLIZIZ2 = C098S.LIZIZ(boolValueOf5);
                    boolean zLJIJJLI = LJIJJLI();
                    ACListenerS32S1100000_13 aCListenerS32S1100000_13 = new ACListenerS32S1100000_13(this, tabName, 2);
                    if (context != null) {
                        int iLIZ = C10NH.LIZ(zLIZIZ, zLIZIZ2, zLJIJJLI);
                        Queue<DmtStatusView.Builder> queue = PandaViewUtils.LJIIIIZZ;
                        DmtStatusView.Builder builderCreateDefaultBuilder = (DmtStatusView.Builder) ((LinkedList) queue).poll();
                        if (builderCreateDefaultBuilder == null) {
                            builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
                            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
                        }
                        c10nh.LJ = builderCreateDefaultBuilder;
                        DmtStatusView.Builder builderCreateDefaultBuilder2 = (DmtStatusView.Builder) ((LinkedList) queue).poll();
                        if (builderCreateDefaultBuilder2 == null) {
                            builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(context);
                            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder2, "createDefaultBuilder(...)");
                        }
                        c10nh.LJFF = builderCreateDefaultBuilder2;
                        if (ProfileNetworkErrorUIOptExp.LIZ()) {
                            int i2 = C0XZV.LIZ;
                            viewLIZ = C0XZV.LIZLLL(context, aCListenerS32S1100000_13);
                        } else {
                            C2261691DXo.LIZ.getClass();
                            viewLIZ = C2261691DXo.LIZ(context, R.string.__res_0x7f115413);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, aCListenerS32S1100000_13);
                        }
                        C2261691DXo.LIZ.getClass();
                        DmtTextView dmtTextViewLIZ = C2261691DXo.LIZ(context, R.string.__res_0x7f1170c5);
                        DmtTextView dmtTextViewLIZ2 = C2261691DXo.LIZ(context, R.string.__res_0x7f1170c7);
                        Lazy lazy = ProfilePostTabHotFilterLargeFontSettings.LIZ;
                        if (((Boolean) lazy.getValue()).booleanValue()) {
                            dmtTextViewLIZ.setTextSize(2, 13.0f);
                        }
                        if (((Boolean) lazy.getValue()).booleanValue()) {
                            dmtTextViewLIZ2.setTextSize(2, 13.0f);
                        }
                        DmtStatusView.Builder builder = c10nh.LJ;
                        if (builder != null) {
                            builder.LJFF(dmtTextViewLIZ);
                        }
                        DmtStatusView.Builder builder2 = c10nh.LJ;
                        if (builder2 != null) {
                            builder2.LJII(dmtTextViewLIZ2);
                        }
                        DmtStatusView.Builder builder3 = c10nh.LJFF;
                        if (builder3 != null) {
                            builder3.setErrorView(viewLIZ);
                        }
                        DmtStatusView.Builder builder4 = c10nh.LJFF;
                        if (builder4 != null) {
                            builder4.setEmptyView(C2261691DXo.LIZ(context, iLIZ));
                        }
                        c10nh.LJFF();
                    }
                }
                FragmentActivity fragmentActivityLIZLLL = LIZLLL();
                if (fragmentActivityLIZLLL != null && (fragment2 = this.b) != null) {
                    ProfileMixListViewModel.Companion.getClass();
                    ProfileMixListViewModel profileMixListViewModelLIZ = ProfileMixListViewModel.Companion.LIZ(fragmentActivityLIZLLL);
                    if (profileMixListViewModelLIZ != null && (mutableLiveDataYk1 = profileMixListViewModelLIZ.Yk1()) != null) {
                        mutableLiveDataYk1.observe(fragment2, new C511400Jup(new ALambdaS922S0100000_38(this, 744)));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 202) {
            EventBus.getDefault().register(this);
            C1DZA c1dza = this.l;
            if (c1dza != null && (postTabFragment2LIZ2 = c1dza.LIZ()) != null && postTabFragment2LIZ2.g) {
                ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS335S0100000_48(c1dza, 0));
            }
            initData();
            C2262761Dah c2262761DahLJIL = LJIL();
            if (c2262761DahLJIL != null) {
                boolValueOf = Boolean.valueOf(c2262761DahLJIL.LJ);
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                PostAwemeAdapter postAwemeAdapter3 = this.k;
                if (postAwemeAdapter3 != null) {
                    C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
                    if (c2262381Da5LJIIJ != null) {
                        aweme = c2262381Da5LJIIJ.LJII;
                    } else {
                        aweme = null;
                    }
                    postAwemeAdapter3.Z = aweme;
                }
                PostAwemeAdapter postAwemeAdapter4 = this.k;
                if (postAwemeAdapter4 != null) {
                    C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
                    if (c2262381Da5LJIIJ2 != null) {
                        str3 = c2262381Da5LJIIJ2.LJIIIZ;
                    } else {
                        str3 = null;
                    }
                    C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
                    if (c2262381Da5LJIIJ3 != null) {
                        str4 = c2262381Da5LJIIJ3.LJIIJ;
                    } else {
                        str4 = null;
                    }
                    postAwemeAdapter4.H0 = str3;
                    postAwemeAdapter4.L0 = str4;
                }
                PostAwemeAdapter postAwemeAdapter5 = this.k;
                if (postAwemeAdapter5 != null) {
                    C2262381Da5 c2262381Da5LJIIJ4 = LJIIJ();
                    if (c2262381Da5LJIIJ4 != null) {
                        str2 = c2262381Da5LJIIJ4.LJIILIIL;
                    } else {
                        str2 = null;
                    }
                    postAwemeAdapter5.K = str2;
                }
                PostAwemeAdapter postAwemeAdapter6 = this.k;
                if (postAwemeAdapter6 != null) {
                    C2262381Da5 c2262381Da5LJIIJ5 = LJIIJ();
                    if (c2262381Da5LJIIJ5 != null) {
                        jSONObject = c2262381Da5LJIIJ5.LJIILJJIL;
                    } else {
                        jSONObject = null;
                    }
                    postAwemeAdapter6.L = jSONObject;
                }
                PostAwemeAdapter postAwemeAdapter7 = this.k;
                if (postAwemeAdapter7 != null) {
                    InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
                    if (interfaceC2263171DbMLJIIIZ != null) {
                        postTabListActionComponentWR0 = interfaceC2263171DbMLJIIIZ.WR0();
                    } else {
                        postTabListActionComponentWR0 = null;
                    }
                    postAwemeAdapter7.o = postTabListActionComponentWR0;
                }
                PostAwemeAdapter postAwemeAdapter8 = this.k;
                if (postAwemeAdapter8 != null) {
                    C2262381Da5 c2262381Da5LJIIJ6 = LJIIJ();
                    if (c2262381Da5LJIIJ6 != null) {
                        boolValueOf2 = Boolean.valueOf(c2262381Da5LJIIJ6.LIZ);
                    } else {
                        boolValueOf2 = null;
                    }
                    postAwemeAdapter8.N = C098S.LIZIZ(boolValueOf2);
                }
                C2262761Dah c2262761DahLJIL2 = LJIL();
                if (c2262761DahLJIL2 != null) {
                    boolValueOf6 = Boolean.valueOf(c2262761DahLJIL2.LIZJ);
                }
                if (C098S.LIZIZ(boolValueOf6) && (fragment = this.b) != null) {
                    fragment.setUserVisibleHint(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 203) {
            try {
                if (this.k != null) {
                    C2262381Da5 c2262381Da5LJIIJ7 = LJIIJ();
                    if (c2262381Da5LJIIJ7 != null) {
                        boolValueOf4 = Boolean.valueOf(c2262381Da5LJIIJ7.LJIILL);
                    }
                    if (C098S.LIZIZ(boolValueOf4)) {
                        PandaLog.LIZLLL("PostTabFragment2TAG", "onStart() 不刷新");
                    } else {
                        C19452410wp.LIZ.getClass();
                        if (!C19452410wp.LIZIZ() && (postAwemeAdapter = this.k) != null) {
                            postAwemeAdapter.notifyDataSetChanged();
                        }
                    }
                    this.s = true;
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.bas1.PostTabListRVComponent", "ost", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                return;
            }
        }
        if (i == 204) {
            InterfaceC2263251DbU interfaceC2263251DbULJIJ = LJIJ();
            if (interfaceC2263251DbULJIJ != null) {
                interfaceC2263251DbULJIJ.SD0("onResume");
            }
            Ax0();
            InterfaceC2263581Dc1 interfaceC2263581Dc1 = (InterfaceC2263581Dc1) LIZJ(InterfaceC2263581Dc1.class);
            if (interfaceC2263581Dc1 != null) {
                interfaceC2263581Dc1.Be0();
            }
            InterfaceC2263271DbW interfaceC2263271DbW = (InterfaceC2263271DbW) LIZJ(InterfaceC2263271DbW.class);
            if (interfaceC2263271DbW != null) {
                interfaceC2263271DbW.s41();
            }
            C19452410wp.LIZ.getClass();
            if (C19452410wp.LIZIZ() && (postAwemeAdapter2 = this.k) != null) {
                postAwemeAdapter2.notifyDataSetChanged();
            }
            C2262381Da5 c2262381Da5LJIIJ8 = LJIIJ();
            if (c2262381Da5LJIIJ8 != null) {
                c2262381Da5LJIIJ8.LJIILL = false;
                return;
            }
            return;
        }
        if (i == 205) {
            C2261961DYp c2261961DYp = this.r;
            if (c2261961DYp != null) {
                c2261961DYp.LIZLLL.clear();
                c2261961DYp.LJ.LIZJ = false;
                return;
            }
            return;
        }
        if (i == 206) {
            C1218760hiB c1218760hiB = (C1218760hiB) this.n.getValue();
            c1218760hiB.LIZIZ = null;
            c1218760hiB.LIZ = null;
            C1DZA c1dza2 = this.l;
            if (c1dza2 != null && (postTabFragment2LIZ = c1dza2.LIZ()) != null && postTabFragment2LIZ.g) {
                ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin").then(new AObjectS107S0000000_12(0));
            }
            InterfaceC19450710wY interfaceC19450710wY = (InterfaceC19450710wY) this.q.getValue();
            if (interfaceC19450710wY != null) {
                interfaceC19450710wY.clear();
                return;
            }
            return;
        }
        if (i == 207) {
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
            }
            InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
            if (interfaceC2262811DamQK0 != null) {
                interfaceC2262811DamQK0.unBindView();
            }
            ((HashSet) C1DY8.LIZ().LIZIZ).clear();
            C1DY8.LIZ().LIZJ = false;
            FragmentActivity fragmentActivityLIZLLL2 = LIZLLL();
            if (fragmentActivityLIZLLL2 != null && !fragmentActivityLIZLLL2.isFinishing() && DetailRebuildOptAB.LIZ()) {
                PandaLog.LIZLLL("PostTabFragment2TAG", "onDestroyView() 重建不清除数据");
            } else {
                PostAwemeAdapter postAwemeAdapter9 = this.k;
                if (postAwemeAdapter9 != null) {
                    postAwemeAdapter9.clearData();
                }
            }
            PostAwemeAdapter postAwemeAdapter10 = this.k;
            if (postAwemeAdapter10 != null) {
                postAwemeAdapter10.a();
            }
            RecyclerViewPresenter recyclerViewPresenter = this.j;
            recyclerViewPresenter.getClass();
            try {
                RecyclerView recyclerView5 = recyclerViewPresenter.LIZIZ;
                if (recyclerView5 != null) {
                    recyclerView5.setLayoutManager(null);
                }
                RecyclerView.ItemDecoration itemDecoration = recyclerViewPresenter.LJII;
                if (itemDecoration != null && (recyclerView = recyclerViewPresenter.LIZIZ) != null) {
                    recyclerView.removeItemDecoration(itemDecoration);
                }
                RecyclerView recyclerView6 = recyclerViewPresenter.LIZIZ;
                if (recyclerView6 != null) {
                    recyclerView6.setAdapter(null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.pre.rec144", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
            }
            recyclerViewPresenter.LIZJ = null;
            recyclerViewPresenter.LJII = null;
            recyclerViewPresenter.LJIIIIZZ = false;
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<BreakPointUpdate> observer = recyclerViewPresenter.LJIIJJI;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJ(observer);
            recyclerViewPresenter.LJIIJJI = null;
            recyclerViewPresenter.LJIIL = null;
            C2261961DYp c2261961DYp2 = this.r;
            if (c2261961DYp2 != null) {
                c2261961DYp2.LJ();
                return;
            }
            return;
        }
        if (i == 208) {
            PostAwemeAdapter postAwemeAdapter11 = this.k;
            if (postAwemeAdapter11 != null) {
                postAwemeAdapter11.a();
            }
            QmiHandler.removeCallbacksAndMessages2(this.f11875t, null);
            return;
        }
        if (i == 209) {
            if ((c039g instanceof C19275810Mn) && (c19275810Mn = (C19275810Mn) c039g) != null && (bool = c19275810Mn.LIZ) != null) {
                boolean zBooleanValue = bool.booleanValue();
                if (zBooleanValue) {
                    showCover();
                    this.f11875t.postDelayed(new Runnable() { // from class: X.1DbO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PostAwemeAdapter postAwemeAdapter12;
                            PostAwemeAdapter postAwemeAdapter13 = this.a.k;
                            if (postAwemeAdapter13 != null && postAwemeAdapter13.LLZLLLL() > 0 && this.a.getHasMore() && (postAwemeAdapter12 = this.a.k) != null) {
                                postAwemeAdapter12.b();
                            }
                        }
                    }, 100L);
                    InterfaceC2263251DbU interfaceC2263251DbULJIJ2 = LJIJ();
                    if (interfaceC2263251DbULJIJ2 != null) {
                        interfaceC2263251DbULJIJ2.SD0("setUserVisibleHint");
                    }
                }
                InterfaceC2263251DbU interfaceC2263251DbULJIJ3 = LJIJ();
                if (interfaceC2263251DbULJIJ3 != null) {
                    interfaceC2263251DbULJIJ3.setUserVisibleHint(zBooleanValue);
                }
                C1DY8.LIZ().LIZJ = true;
                PostAwemeAdapter postAwemeAdapter12 = this.k;
                if (postAwemeAdapter12 != null) {
                    C2262381Da5 c2262381Da5LJIIJ9 = LJIIJ();
                    if (c2262381Da5LJIIJ9 != null) {
                        str = c2262381Da5LJIIJ9.LJIIZILJ;
                    } else {
                        str = null;
                    }
                    postAwemeAdapter12.V1 = str;
                }
                PostAwemeAdapter postAwemeAdapter13 = this.k;
                if (postAwemeAdapter13 != null) {
                    C2262381Da5 c2262381Da5LJIIJ10 = LJIIJ();
                    if (c2262381Da5LJIIJ10 != null) {
                        str5 = c2262381Da5LJIIJ10.LJFF;
                    }
                    postAwemeAdapter13.u2 = str5;
                }
                C2261961DYp c2261961DYp3 = this.r;
                if (c2261961DYp3 != null) {
                    ItemVisibleObserver itemVisibleObserver = c2261961DYp3.LIZJ;
                    itemVisibleObserver.LJI = zBooleanValue;
                    if (zBooleanValue) {
                        OtherEventObserver otherEventObserver = itemVisibleObserver.LIZLLL;
                        if (otherEventObserver != null) {
                            otherEventObserver.LIZ(ItemVisibleObserver.VisibleReason.PAGE_SELECTED);
                            return;
                        }
                        return;
                    }
                    c2261961DYp3.LIZLLL.clear();
                    c2261961DYp3.LJ.LIZJ = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 210) {
            LJJIIJZLJL();
            return;
        }
        if (i == 211) {
            if ((c039g instanceof C2262231DZq) && (c2262231DZq = (C2262231DZq) c039g) != null && (visibleChangeType = c2262231DZq.LIZJ) != null) {
                boolean z2 = c2262231DZq.LIZIZ;
                InterfaceC19450710wY interfaceC19450710wY2 = (InterfaceC19450710wY) this.q.getValue();
                if (interfaceC19450710wY2 != null) {
                    interfaceC19450710wY2.LJ(z2);
                }
                if (visibleChangeType == IProfileTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE) {
                    if (!z2) {
                        this.o.clear();
                        if (LJIJJLI() && this.p.size() > 0) {
                            int size = this.p.size();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("msg_type", "audit_notice");
                            eventMapBuilderNewBuilder.appendParam("msg_cnt", size);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_video_msg_show_stat", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileMobUtil", "mobShowReviewLabelItemCount", "(Ljava/lang/String;I)V", "0");
                            this.p.clear();
                        }
                    }
                    C1218760hiB c1218760hiB2 = (C1218760hiB) this.n.getValue();
                    if (z2) {
                        c1218760hiB2.LIZ();
                        return;
                    } else {
                        c1218760hiB2.getClass();
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 212) {
            if ((c039g instanceof C1DZW) && (c1dzw = (C1DZW) c039g) != null && !C098S.LIZIZ(c1dzw.LIZ)) {
                Ax0();
                return;
            }
            return;
        }
        if (i == 213) {
            LJJIIJ();
        }
    }
}
