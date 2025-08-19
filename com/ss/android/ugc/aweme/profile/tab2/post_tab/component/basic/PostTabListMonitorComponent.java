package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic;

import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C14F5;
import X.C14F6;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19290810Sh;
import X.C19291410Sn;
import X.C19293210Tf;
import X.C19348110g0;
import X.C19361010i5;
import X.C19361110i6;
import X.C19361310i8;
import X.C21629519e6;
import X.C2261691DXo;
import X.C2262741Daf;
import X.C2262751Dag;
import X.C2263411Dbk;
import X.C2319041FjH;
import X.C566650M4e;
import X.InterfaceC2263251DbU;
import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.experiment.ProfileBugMonitorSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class PostTabListMonitorComponent extends AbsPostTabComponent implements InterfaceC2263251DbU {
    public static final /* synthetic */ Collection g;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 467));
    public final Lazy f = LazyKt__LazyJVMKt.lazy((PostTabListMonitorComponent$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListMonitorComponent$mHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PostTabListMonitorComponent$mHandler$2_invoke");
            return transmitHandler;
        }
    });

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(201, 100, TabPageState.PAGE_CHANGED, false, "onPageChanged"));
        arrayList.add(new C0O4K(202, 100, TabPageState.ON_DESTROY, false, "onDestroy"));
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
        return "PostTabListMonitorComponent";
    }

    @Override // X.InterfaceC2263251DbU
    public final void initListView() {
        final RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
        FpsMonitorFactory.Companion.create((String) this.e.getValue()).startRecyclerView(recyclerViewLJIILJJIL);
        if (recyclerViewLJIILJJIL != null) {
            recyclerViewLJIILJJIL.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1DaK
                public boolean a = true;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    RealFpsMonitor realFpsMonitorLIZ;
                    String simpleName;
                    Integer numValueOf;
                    PostLayoutType postLayoutTypeLJ;
                    GridLayoutManager gridLayoutManager;
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    if (i == 0) {
                        this.a = true;
                        return;
                    }
                    if (!this.a) {
                        return;
                    }
                    FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                    String str = (String) this.b.e.getValue();
                    companion.getClass();
                    FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(str);
                    if (fpsMonitorLIZ != null && (realFpsMonitorLIZ = fpsMonitorLIZ.LIZ("post", "profile_tab_name")) != null) {
                        Fragment fragment = this.b.b;
                        if (fragment != null && (activity = fragment.getActivity()) != null) {
                            simpleName = activity.getClass().getSimpleName();
                        } else {
                            simpleName = "";
                        }
                        realFpsMonitorLIZ.LIZ(simpleName, "current_page");
                        RecyclerView.LayoutManager layoutManager = recyclerViewLJIILJJIL.getLayoutManager();
                        String str2 = null;
                        if ((layoutManager instanceof WrapGridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                            numValueOf = Integer.valueOf(gridLayoutManager.getSpanCount());
                        } else {
                            InterfaceC2262901Dav interfaceC2262901DavYb = this.b.yb();
                            if (interfaceC2262901DavYb != null && (postLayoutTypeLJ = interfaceC2262901DavYb.LJ()) != null) {
                                numValueOf = Integer.valueOf(postLayoutTypeLJ.getValue());
                            } else {
                                numValueOf = null;
                            }
                        }
                        realFpsMonitorLIZ.LIZ(numValueOf, "column");
                        C2262381Da5 c2262381Da5LJIIJ = this.b.LJIIJ();
                        if (c2262381Da5LJIIJ != null) {
                            str2 = c2262381Da5LJIIJ.LJIIZILJ;
                        }
                        realFpsMonitorLIZ.LIZ(str2, "enter_from");
                    }
                    this.a = false;
                }
            });
        }
    }

    @Override // X.InterfaceC2263251DbU
    public final void Nn0() {
        String str;
        Fragment fragment = this.b;
        if (fragment == null) {
            return;
        }
        int iLJJJ = LJJJ();
        boolean zLJIJJLI = LJIJJLI();
        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
        if (c2262741DafLJJIFFI != null) {
            str = c2262741DafLJJIFFI.LIZIZ;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (zLJIJJLI) {
                C566650M4e.LIZJ(iLJJJ, 0, false);
            }
            C566650M4e.LIZ(iLJJJ, str);
            C14F6.LJ(iLJJJ, R.bool.config_showDefaultEmergency, zLJIJJLI);
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = iLJJJ;
            c2262751Dag.LIZIZ = 1;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            C19293210Tf.LIZ(fragment, zLJIJJLI).LJIIL(c19361310i8LIZ);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(zLJIJJLI);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LJII(c19361310i8LIZ);
            }
        }
    }

    @Override // X.InterfaceC2263251DbU
    public final void yN0() {
        List<Aweme> list;
        String str;
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if ((absPostAwemeModelOT != null && absPostAwemeModelOT.a) || !C2319041FjH.LIZIZ.LJIIJ()) {
            return;
        }
        PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
        Integer numValueOf = null;
        if (postAwemeAdapterLJIILIIL != null) {
            list = postAwemeAdapterLJIILIIL.mItems;
        } else {
            list = null;
        }
        boolean zLJIJJLI = LJIJJLI();
        if (list != null) {
            Aweme aweme = null;
            for (Aweme aweme2 : list) {
                if (C21629519e6.LJIJI(aweme2)) {
                    aweme = aweme2;
                }
            }
            if (aweme != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (zLJIJJLI) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (!zLJIJJLI) {
                    User author = aweme.getAuthor();
                    if (author != null) {
                        numValueOf = Integer.valueOf(author.getFollowStatus());
                    }
                    eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_homepage_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.MomentMobUtil", "com.ss.android.ugc.aweme.profile.tab.util.MomentMobUtil", "tryMobMomentShow", "(Ljava/util/List;Z)V", "0");
            }
        }
    }

    @Override // X.InterfaceC2263251DbU
    public final void setUserVisibleHint(boolean z) throws JSONException {
        boolean zLJIJJLI = LJIJJLI();
        int iLJJJ = LJJJ();
        if (!z) {
            C14F5.LIZJ(iLJJJ, zLJIJJLI);
            C14F6.LIZIZ(iLJJJ, zLJIJJLI);
        }
    }

    @Override // X.InterfaceC2263251DbU
    public final void loadMore(int i) {
        int size;
        List<T> list;
        Fragment fragment = this.b;
        if (fragment == null) {
            return;
        }
        boolean zLJIJJLI = LJIJJLI();
        int iLJJJ = LJJJ();
        PostAwemeAdapter postAwemeAdapterLJIILIIL = LJIILIIL();
        if (zLJIJJLI) {
            if (postAwemeAdapterLJIILIIL != null && (list = postAwemeAdapterLJIILIIL.mItems) != 0) {
                size = list.size();
            } else {
                size = 0;
            }
            C566650M4e.LIZJ(iLJJJ, size, true);
        }
        C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(fragment, zLJIJJLI);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = iLJJJ;
        c2262751Dag.LIZIZ = 4;
        c19361110i6LIZ.LJIIL(c2262751Dag.LIZ());
    }

    @Override // X.InterfaceC2263251DbU
    public final void SD0(String from) {
        String uid;
        User user;
        User user2;
        FeedItemList data;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!ProfileBugMonitorSettings.LIZ()) {
            return;
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        String uid2 = null;
        if (absPostAwemeModelOT != null && (data = absPostAwemeModelOT.getData()) != null) {
            uid = data.getUid();
        } else {
            uid = null;
        }
        if (LJIJJLI()) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this.b);
            if (c19290610SfLIZJ != null && (user2 = c19290610SfLIZJ.LJIIIIZZ) != null) {
                uid2 = user2.getUid();
            }
        } else {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ != null && (user = c19290610SfLIZ.LJIIIIZZ) != null) {
                uid2 = user.getUid();
            }
        }
        final C2263411Dbk c2263411Dbk = new C2263411Dbk(uid2, uid, from, LJIJJLI(), 0);
        ((Handler) this.f.getValue()).postDelayed(new Runnable() { // from class: X.1Dbl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2263401Dbj.LIZ(c2263411Dbk);
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // X.InterfaceC2263251DbU
    public final void T0(String value) {
        HashMap map;
        HashMap map2;
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> map3 = null;
        if (LJIJJLI()) {
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.b);
            if (c19290810ShLIZIZ != null) {
                MyPandaFragment myPandaFragment = c19290810ShLIZIZ.c;
                myPandaFragment.getClass();
                Map<String, String> map4 = ((AnalysisStayTimeFragmentComponent) myPandaFragment.I.getValue()).f;
                if ((map4 instanceof HashMap) && (map2 = (HashMap) map4) != null) {
                    map2.put("is_profile_post_double_rank", value);
                    return;
                }
                return;
            }
            return;
        }
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
        if (c19291410SnLIZLLL == null) {
            return;
        }
        UserPandaFragment userPandaFragment = c19291410SnLIZLLL.c;
        userPandaFragment.getClass();
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = userPandaFragment.F;
        if (analysisStayTimeFragmentComponent != null) {
            map3 = analysisStayTimeFragmentComponent.f;
        }
        if (!(map3 instanceof HashMap) || (map = (HashMap) map3) == null) {
            return;
        }
        map.put("is_profile_post_double_rank", value);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        Boolean boolValueOf = null;
        if (i == 201) {
            Fragment fragment = this.b;
            if (fragment != null) {
                boolValueOf = Boolean.valueOf(fragment.getUserVisibleHint());
            }
            if (C098S.LIZIZ(boolValueOf)) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                RecyclerView recyclerViewLJIILJJIL = LJIILJJIL();
                c2261691DXo.getClass();
                C2261691DXo.LJIILL(recyclerViewLJIILJJIL);
                return;
            }
            return;
        }
        if (i == 202) {
            C14F5.LJ(LJJJ(), LJIJJLI());
            QmiHandler.removeCallbacksAndMessages2((Handler) this.f.getValue(), null);
        }
    }
}
