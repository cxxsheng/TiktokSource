package com.ss.android.ugc.aweme.challenge.ui;

import X.AbstractC1023460cdB;
import X.AbstractC1330810kcu;
import X.AbstractC1331410kds;
import X.AbstractC1331620keD;
import X.C083W;
import X.C08CP;
import X.C0MF9;
import X.C0NQ8;
import X.C0XH9;
import X.C1050920dLT;
import X.C10T4;
import X.C1315180kDh;
import X.C1331510ke2;
import X.C1331690keK;
import X.C1331740keP;
import X.C1331750keQ;
import X.C1332540kfh;
import X.C1332570kfk;
import X.C1338580kpR;
import X.C19893212lj;
import X.C20123413hl;
import X.C21012084x;
import X.C21629419e5;
import X.C2263631Dc6;
import X.C464000I1j;
import X.C554210Lhg;
import X.C556160Lkp;
import X.C562600LvD;
import X.InterfaceC1017920cUF;
import X.InterfaceC1023630cdS;
import X.InterfaceC1324000kRv;
import X.InterfaceC1330760kcp;
import X.InterfaceC1331550ke6;
import X.InterfaceC1331770keS;
import X.InterfaceC1331780keT;
import X.InterfaceC1331790keU;
import X.InterfaceC1332560kfj;
import X.InterfaceC1477705jg;
import X.InterfaceC1512505pI;
import X.InterfaceC869940Xxl;
import Y.ACListenerS65S0100000_28;
import Y.AObjectS165S0100000_28;
import Y.AObjectS319S0100000_28;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class DetailAwemeListFragment extends AbstractC1330810kcu implements InterfaceC1477705jg, InterfaceC1512505pI, InterfaceC1324000kRv, InterfaceC1017920cUF, InterfaceC869940Xxl<AbstractC1331410kds>, InterfaceC1023630cdS, InterfaceC1330760kcp {
    public static final /* synthetic */ int N = 0;
    public boolean A;
    public RecyclerView.ItemDecoration B;
    public Challenge C;
    public boolean D;
    public boolean E;
    public DetailAwemeListProvider M;
    public int d;
    public String e;
    public String f;
    public BaseListPresenter g;
    public String h;
    public String j;
    public DetailAwemeListConfig k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8862m;
    public float n;
    public RecyclerView o;
    public DmtStatusView p;
    public FrameLayout q;
    public C1331690keK r;
    public WrapGridLayoutManager s;

    /* renamed from: t, reason: collision with root package name */
    public C1332540kfh f8863t;
    public int u;
    public InterfaceC1331770keS v;
    public InterfaceC1331790keU w;
    public String x;
    public String y;
    public String z;
    public final int c = 3;
    public Boolean F = Boolean.FALSE;
    public long G = 0;
    public final SparseArray<BaseListPresenter> H = new SparseArray<>();
    public final SparseArray<C1331690keK> I = new SparseArray<>();

    /* renamed from: J, reason: collision with root package name */
    public final SparseBooleanArray f8861J = new SparseBooleanArray();
    public final SparseBooleanArray K = new SparseBooleanArray();
    public final SparseArray<DmtStatusView> L = new SparseArray<>();

    public interface DetailAwemeListProvider extends Serializable {

        /* renamed from: com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment$DetailAwemeListProvider$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Function5 $default$getSpanGroupIndex(DetailAwemeListProvider detailAwemeListProvider) {
                return null;
            }

            public static Function5 $default$getSpanIndex(DetailAwemeListProvider detailAwemeListProvider) {
                return null;
            }

            public static Function1 $default$getSpanSize(DetailAwemeListProvider detailAwemeListProvider) {
                return null;
            }

            public static View $default$onCreateHeaderView(DetailAwemeListProvider detailAwemeListProvider, ViewGroup viewGroup) {
                return null;
            }

            public static void $default$onJumpToDetail(DetailAwemeListProvider detailAwemeListProvider, Aweme aweme) {
            }
        }

        C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme);

        BaseListPresenter getPresenter(int i, FragmentActivity fragmentActivity);

        Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanGroupIndex();

        Function5<Integer, Integer, Integer, Boolean, Boolean, Integer> getSpanIndex();

        Function1<Integer, Integer> getSpanSize();

        C1331510ke2 onCreateDetailAwemeViewHolder(View view, String str, InterfaceC1477705jg interfaceC1477705jg);

        View onCreateHeaderView(ViewGroup viewGroup);

        void onJumpToDetail(Aweme aweme);

        boolean sendCustomRequest(BaseListPresenter baseListPresenter, int i);
    }

    public static abstract class MultiTypeDetailAwemeListProvider implements DetailAwemeListProvider {
        public int getDetailAwemeViewType(int i, Aweme aweme) {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public abstract /* synthetic */ C1331750keQ getJumpToVideoParam(C1331750keQ c1331750keQ, Aweme aweme);

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public abstract /* synthetic */ BaseListPresenter getPresenter(int i, FragmentActivity fragmentActivity);

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
            return DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
            return DetailAwemeListProvider.CC.$default$getSpanIndex(this);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ Function1 getSpanSize() {
            return DetailAwemeListProvider.CC.$default$getSpanSize(this);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public C1331510ke2 onCreateDetailAwemeViewHolder(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
            return null;
        }

        public abstract AbstractC1331620keD onCreateDetailAwemeViewHolder(ViewGroup viewGroup, int i, String str, InterfaceC1477705jg interfaceC1477705jg);

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
            return DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public /* bridge */ /* synthetic */ void onJumpToDetail(Aweme aweme) {
            DetailAwemeListProvider.CC.$default$onJumpToDetail(this, aweme);
        }

        @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
        public abstract /* synthetic */ boolean sendCustomRequest(BaseListPresenter baseListPresenter, int i);
    }

    public boolean NV() {
        return true;
    }

    public /* synthetic */ boolean Ul() {
        return true;
    }

    @Override // X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/DetailAwemeListFragment";
    }

    @Override // X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    public void uV(RecyclerView recyclerView) {
    }

    public DetailAwemeListProvider vV() {
        return null;
    }

    public boolean zV() {
        return false;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.o;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    public WrapGridLayoutManager CV() {
        return new WrapGridLayoutManager(getActivity(), this.c, 0);
    }

    public DmtStatusView.Builder EV() {
        return DmtStatusView.Builder.createDefaultBuilder(getContext());
    }

    public C1331690keK FV() {
        return new C1331690keK(this.e, this, this, this.M, this.o);
    }

    @Override // X.InterfaceC1330760kcp
    public final boolean T1() {
        return this.f8861J.get(this.d, true);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.K.get(this.d, true);
    }

    public C0NQ8 BV() {
        return new C0NQ8((int) UIUtils.dip2Px(getContext(), 1.0f));
    }

    @Override // X.InterfaceC1330760kcp
    public final void K8() {
        if (isViewValid() && this.o.getChildCount() > 0) {
            this.o.smoothScrollToPosition(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        BaseListPresenter baseListPresenter = this.g;
        if (baseListPresenter != null) {
            baseListPresenter.unBindView();
        }
        this.r.LLLLZLLLI();
        C1332540kfh c1332540kfh = this.f8863t;
        if (c1332540kfh != null) {
            c1332540kfh.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C1332540kfh c1332540kfh;
        super.onResume();
        if (getUserVisibleHint() && (c1332540kfh = this.f8863t) != null) {
            c1332540kfh.LIZ(false, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void AV() {
        RecyclerView.ViewHolder childViewHolder;
        if (this.o != null && isViewValid()) {
            int childCount = this.o.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.o, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = this.o.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != 0 && childViewHolder.getItemViewType() == 0) {
                    ((InterfaceC1332560kfj) childViewHolder).w0();
                }
            }
        }
    }

    public final String HV() {
        int i = this.d;
        if (i != 0 && i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i != 15) {
                        if (i != 20) {
                            return null;
                        }
                        return "mv_page";
                    }
                    return "prop_page";
                }
                return "poi_page";
            }
            return "challenge";
        }
        return "single_song";
    }

    @Override // X.InterfaceC1330760kcp
    public final void LLLLZLL() {
        if (!isViewValid()) {
            return;
        }
        if (getUserVisibleHint() && DynamicCoverSettings.shouldUseDynamicCover(getContext()) && NetworkUtils.isNetworkAvailable(getActivity())) {
            C1332540kfh c1332540kfh = this.f8863t;
            if (c1332540kfh != null) {
                c1332540kfh.LIZ(false, false);
                return;
            }
            return;
        }
        C1332540kfh c1332540kfh2 = this.f8863t;
        if (c1332540kfh2 == null) {
            return;
        }
        c1332540kfh2.LIZIZ();
    }

    public View createEmptyView() {
        int i;
        int i2 = this.d;
        if (i2 == 4) {
            return LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0b12, (ViewGroup) null);
        }
        if (i2 != 15 && i2 != 0 && i2 != 20) {
            i = R.string.__res_0x7f112b53;
        } else {
            i = R.string.__res_0x7f112b54;
        }
        return xV(i);
    }

    @Override // X.AbstractC1330810kcu, X.InterfaceC1330980kdB
    public final JSONObject getRequestId() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String requestId = "";
            T model = this.g.getModel();
            if (model instanceof InterfaceC1331780keT) {
                requestId = ((InterfaceC1331780keT) model).getRequestId();
            }
            jSONObject.put("request_id", requestId);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.det10", "greid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        C1332540kfh c1332540kfh;
        super.onPause();
        if (getUserVisibleHint() && (c1332540kfh = this.f8863t) != null) {
            c1332540kfh.LIZIZ();
        }
        try {
            AV();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.det10", "opau", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        C1332540kfh c1332540kfh;
        try {
            AV();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.det10", "osto", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        super.onStop();
        if (getUserVisibleHint() && (c1332540kfh = this.f8863t) != null) {
            c1332540kfh.LIZIZ();
        }
    }

    @Override // X.InterfaceC1330760kcp
    public final void refresh() {
        if (!isViewValid()) {
            return;
        }
        InterfaceC1331790keU interfaceC1331790keU = this.w;
        boolean z = true;
        if (interfaceC1331790keU != null) {
            C1331740keP c1331740keP = (C1331740keP) interfaceC1331790keU;
            c1331740keP.LIZ = System.currentTimeMillis();
            c1331740keP.LIZIZ = 1;
            C1338580kpR.LJ().step("prop_page", "aweme_start");
        }
        if ((this.p.isLoading() || this.p.hasLoadSuccess()) && !T1()) {
            z = false;
        }
        MV(z);
    }

    public final void showCover() throws JSONException {
        RecyclerView recyclerView;
        C1331690keK c1331690keK = this.r;
        if (isViewValid() && (recyclerView = this.o) != null && this.r != null && !c1331690keK.G) {
            c1331690keK.G = true;
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.o.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1331620keD) {
                    AbstractC1331620keD abstractC1331620keD = (AbstractC1331620keD) viewHolderFindViewHolderForAdapterPosition;
                    abstractC1331620keD.q2();
                    LJFF(abstractC1331620keD);
                }
            }
        }
    }

    public final void IV() {
        View viewXV;
        if (this.d == 4) {
            viewXV = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0b13, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewXV, R.id.y1a), new ACListenerS65S0100000_28(this, 8));
        } else {
            viewXV = xV(R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewXV, new ACListenerS65S0100000_28(this, 10));
        }
        DmtStatusView dmtStatusView = this.p;
        DmtStatusView.Builder builderEV = EV();
        builderEV.setEmptyView(createEmptyView());
        builderEV.setErrorView(viewXV);
        dmtStatusView.setBuilder(builderEV);
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        boolean zSendRequest;
        InterfaceC1331790keU interfaceC1331790keU;
        this.u = this.d;
        if (this.g != null && !TextUtils.isEmpty(this.f)) {
            DetailAwemeListProvider detailAwemeListProvider = this.M;
            if (detailAwemeListProvider != null && detailAwemeListProvider.sendCustomRequest(this.g, 4)) {
                return;
            }
            if (this.f8862m && !TextUtils.isEmpty(this.x)) {
                zSendRequest = this.g.sendRequest(4, this.x, Integer.valueOf(this.u), Boolean.TRUE, this.F, Long.valueOf(this.G));
            } else {
                zSendRequest = this.g.sendRequest(4, this.f, Integer.valueOf(this.u), Boolean.FALSE, this.F, Long.valueOf(this.G));
            }
            if (zSendRequest && (interfaceC1331790keU = this.w) != null) {
                C1331740keP c1331740keP = (C1331740keP) interfaceC1331790keU;
                c1331740keP.LIZ = System.currentTimeMillis();
                c1331740keP.LIZIZ = 4;
                C1338580kpR.LJ().step("prop_page", "aweme_start");
            }
        }
    }

    public void initData() {
        boolean z;
        C1332540kfh c1332540kfh;
        View viewOnCreateHeaderView;
        IV();
        WrapGridLayoutManager wrapGridLayoutManagerCV = CV();
        this.s = wrapGridLayoutManagerCV;
        this.o.setLayoutManager(wrapGridLayoutManagerCV);
        this.o.setOverScrollMode(2);
        C0NQ8 c0nq8BV = BV();
        this.B = c0nq8BV;
        if (c0nq8BV != null) {
            this.o.addItemDecoration(c0nq8BV);
        }
        this.o.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0keJ
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z2) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                String str;
                String str2;
                String str3;
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        DetailAwemeListFragment detailAwemeListFragment = this.a;
                        float y = motionEvent.getY();
                        DetailAwemeListFragment detailAwemeListFragment2 = this.a;
                        detailAwemeListFragment.n = y - detailAwemeListFragment2.n;
                        if (TextUtils.equals("challenge", detailAwemeListFragment2.HV()) || TextUtils.equals("single_song", this.a.HV())) {
                            if (TextUtils.equals("single_song", this.a.HV())) {
                                str = "music_id";
                                str2 = "music_detail_slide_up";
                                str3 = "music_detail_slide_down";
                            } else {
                                str = "";
                                str2 = "";
                                str3 = "";
                            }
                            if (!TextUtils.isEmpty(str)) {
                                float f = this.a.n;
                                if (f > 10.0f) {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("process_id", this.a.l);
                                    eventMapBuilderNewBuilder.appendParam(str, this.a.f);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment", "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment$1", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "0");
                                    return false;
                                }
                                if (f >= -10.0f) {
                                    return false;
                                }
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("process_id", this.a.l);
                                eventMapBuilderNewBuilder2.appendParam(str, this.a.f);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment", "com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment$1", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "0");
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                this.a.n = motionEvent.getY();
                return false;
            }
        });
        C1332570kfk c1332570kfk = null;
        if (!C464000I1j.LIZIZ()) {
            c1332570kfk = new C1332570kfk();
            this.o.addOnScrollListener(c1332570kfk);
        }
        RecyclerView recyclerView = this.o;
        this.f8863t = new C1332540kfh(recyclerView, c1332570kfk);
        boolean z2 = true;
        C1315180kDh.LIZIZ(recyclerView, this, 2, true);
        this.o = recyclerView;
        if (this.k.isInDialog) {
            int iDp2px = UnitUtils.dp2px(16.0d);
            RecyclerView recyclerView2 = this.o;
            recyclerView2.setPadding(iDp2px, recyclerView2.getPaddingTop(), iDp2px, this.o.getPaddingBottom());
        }
        RecyclerView recyclerView3 = this.o;
        if (recyclerView3 instanceof FpsRecyclerView) {
            ((FpsRecyclerView) recyclerView3).setLabel("detail_list");
        }
        FpsMonitorFactory.LIZ(this.e).startRecyclerView(this.o);
        BaseListPresenter baseListPresenter = this.H.get(this.d);
        this.g = baseListPresenter;
        if (baseListPresenter == null) {
            z = true;
        } else {
            z = false;
        }
        DetailAwemeListProvider detailAwemeListProvider = this.M;
        if (detailAwemeListProvider != null) {
            this.g = detailAwemeListProvider.getPresenter(this.d, getActivity());
        }
        BaseListPresenter baseListPresenter2 = this.g;
        if (baseListPresenter2 != null) {
            baseListPresenter2.LJJ(new C0XH9<Aweme>() { // from class: X.0keI
                public final int a;

                @Override // X.C0XH9
                public final void onLoadLatestResult(List<Aweme> list, boolean z3) {
                }

                @Override // X.C0XH9
                public final void showLoadLatestError(Exception exc) {
                }

                @Override // X.C0XH9
                public final void showLoadLatestLoading() {
                }

                public final DmtStatusView LIZ() {
                    if (!this.b.isViewValid()) {
                        return null;
                    }
                    DetailAwemeListFragment detailAwemeListFragment = this.b;
                    if (detailAwemeListFragment.q == null) {
                        return detailAwemeListFragment.p;
                    }
                    return detailAwemeListFragment.L.get(this.a);
                }

                @Override // X.C0XH9
                public final void showLoadMoreLoading() {
                    C1331690keK c1331690keK = this.b.I.get(this.a);
                    if (c1331690keK != null) {
                        c1331690keK.showLoadMoreLoading();
                    }
                }

                @Override // X.C0XH9
                public final void showLoading() {
                    DmtStatusView dmtStatusViewLIZ = LIZ();
                    if (dmtStatusViewLIZ != null && !dmtStatusViewLIZ.hasLoadSuccess()) {
                        this.b.getClass();
                        dmtStatusViewLIZ.showLoading();
                    }
                }

                @Override // X.C0XH9
                public final void showLoadEmpty() {
                    DmtStatusView dmtStatusViewLIZ = LIZ();
                    if (this.b.isViewValid()) {
                        if (dmtStatusViewLIZ != null && dmtStatusViewLIZ.hasLoadSuccess()) {
                            return;
                        }
                        this.b.getClass();
                        if (dmtStatusViewLIZ != null) {
                            this.b.getClass();
                            dmtStatusViewLIZ.showEmpty();
                        }
                        DetailAwemeListFragment detailAwemeListFragment = this.b;
                        InterfaceC1331770keS interfaceC1331770keS = detailAwemeListFragment.v;
                        if (interfaceC1331770keS != null && detailAwemeListFragment.d == this.a) {
                            interfaceC1331770keS.onLoadResult(detailAwemeListFragment.T1(), 1);
                            if (this.b.T1()) {
                                this.b.v.onFirstLoadCount(0);
                            }
                        }
                        InterfaceC1331790keU interfaceC1331790keU = this.b.w;
                        if (interfaceC1331790keU != null) {
                            interfaceC1331790keU.getClass();
                        }
                        this.b.f8861J.put(this.a, false);
                        if (!this.b.zV()) {
                            return;
                        }
                        this.b.K.put(this.a, false);
                    }
                }

                {
                    this.a = this.b.d;
                }

                @Override // X.C0XH9
                public final void showLoadMoreError(Exception exc) {
                    C1331690keK c1331690keK = this.b.I.get(this.a);
                    if (c1331690keK != null) {
                        c1331690keK.showLoadMoreError();
                    }
                    InterfaceC1331790keU interfaceC1331790keU = this.b.w;
                    if (interfaceC1331790keU != null && exc != null) {
                        ((C1331740keP) interfaceC1331790keU).LIZ(exc);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0XH9
                public final void showLoadError(Exception exc) {
                    DmtStatusView dmtStatusViewLIZ = LIZ();
                    if (this.b.isViewValid()) {
                        if (dmtStatusViewLIZ != null && dmtStatusViewLIZ.hasLoadSuccess()) {
                            return;
                        }
                        if (dmtStatusViewLIZ != null) {
                            T model = this.b.g.getModel();
                            if (!(model instanceof AbstractC1023460cdB) || CollectionUtils.isEmpty(((AbstractC1023460cdB) model).getItems())) {
                                this.b.getClass();
                                dmtStatusViewLIZ.showError();
                            }
                        }
                        DetailAwemeListFragment detailAwemeListFragment = this.b;
                        InterfaceC1331770keS interfaceC1331770keS = detailAwemeListFragment.v;
                        if (interfaceC1331770keS != null && detailAwemeListFragment.d == this.a) {
                            interfaceC1331770keS.onLoadResult(detailAwemeListFragment.T1(), 2);
                            if (this.b.T1()) {
                                this.b.v.onFirstLoadCount(0);
                            }
                        }
                        InterfaceC1331790keU interfaceC1331790keU = this.b.w;
                        if (interfaceC1331790keU != null && exc != null) {
                            ((C1331740keP) interfaceC1331790keU).LIZ(exc);
                        }
                        this.b.f8861J.put(this.a, false);
                        if (!this.b.zV()) {
                            return;
                        }
                        this.b.K.put(this.a, false);
                    }
                }

                @Override // X.C0XH9
                public final void onLoadMoreResult(List<Aweme> list, boolean z3) {
                    if (!this.b.isViewValid()) {
                        return;
                    }
                    InterfaceC1331790keU interfaceC1331790keU = this.b.w;
                    if (interfaceC1331790keU != null) {
                        ((C1331740keP) interfaceC1331790keU).LIZIZ();
                    }
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    C1331690keK c1331690keK = this.b.I.get(this.a);
                    DmtStatusView dmtStatusViewLIZ = LIZ();
                    if (c1331690keK != null && dmtStatusViewLIZ != null) {
                        c1331690keK.resetLoadMoreState();
                        if (CollectionUtils.isEmpty(list) && z3) {
                            DetailAwemeListFragment detailAwemeListFragment = this.b;
                            if (detailAwemeListFragment.d == this.a) {
                                detailAwemeListFragment.loadMore();
                                return;
                            }
                            return;
                        }
                        List<T> list2 = c1331690keK.mItems;
                        if (list2 == 0 || list2.size() != list.size() || !list2.containsAll(list)) {
                            this.b.getClass();
                            List listGV = DetailAwemeListFragment.GV(list);
                            this.b.getClass();
                            c1331690keK.LLLLZI(listGV);
                        }
                        dmtStatusViewLIZ.setVisibility(4);
                        this.b.K.put(this.a, z3);
                        this.b.handleHasMore(z3);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0XH9
                public final void onRefreshResult(List<Aweme> list, boolean z3) {
                    C1332540kfh c1332540kfh2;
                    int size;
                    if (!this.b.isViewValid()) {
                        return;
                    }
                    C1331690keK c1331690keK = this.b.I.get(this.a);
                    DmtStatusView dmtStatusViewLIZ = LIZ();
                    if (c1331690keK != null && dmtStatusViewLIZ != null) {
                        c1331690keK.resetLoadMoreState();
                        this.b.getClass();
                        c1331690keK.setData(DetailAwemeListFragment.GV(list));
                        this.b.getClass();
                        if (!CollectionUtils.isEmpty(list)) {
                            dmtStatusViewLIZ.setLoadSucceed();
                        }
                        dmtStatusViewLIZ.setVisibility(4);
                        if (!z3) {
                            if (this.b.d == 4) {
                                c1331690keK.setShowFooter(true);
                                c1331690keK.LLLLLLLLLL();
                            } else {
                                c1331690keK.setShowFooter(false);
                            }
                            c1331690keK.LLLLLL(null);
                        }
                    }
                    this.b.K.put(this.a, z3);
                    DetailAwemeListFragment detailAwemeListFragment = this.b;
                    InterfaceC1331770keS interfaceC1331770keS = detailAwemeListFragment.v;
                    if (interfaceC1331770keS != null && detailAwemeListFragment.d == this.a) {
                        interfaceC1331770keS.onLoadResult(detailAwemeListFragment.T1(), 0);
                        if (this.b.T1()) {
                            InterfaceC1331770keS interfaceC1331770keS2 = this.b.v;
                            if (list == null) {
                                size = 0;
                            } else {
                                size = list.size();
                            }
                            interfaceC1331770keS2.onFirstLoadCount(size);
                        }
                    }
                    InterfaceC1331790keU interfaceC1331790keU = this.b.w;
                    if (interfaceC1331790keU != null) {
                        ((C1331740keP) interfaceC1331790keU).LIZIZ();
                    }
                    this.b.f8861J.put(this.a, false);
                    if (this.b.getUserVisibleHint()) {
                        DetailAwemeListFragment detailAwemeListFragment2 = this.b;
                        if (detailAwemeListFragment2.d == this.a && (c1332540kfh2 = detailAwemeListFragment2.f8863t) != null) {
                            c1332540kfh2.LIZ(false, false);
                        }
                    }
                    if (this.b.d == 4) {
                        PoiMobServiceImpl.LJJIJIL().LJJIJ((AbstractC1023460cdB) this.b.g.getModel(), this.b.e);
                    }
                }
            });
            this.g.LJJJJL(this);
            this.H.put(this.d, this.g);
        }
        C1331690keK c1331690keK = this.I.get(this.d);
        this.r = c1331690keK;
        if (c1331690keK == null) {
            C1331690keK c1331690keKFV = FV();
            this.r = c1331690keKFV;
            c1331690keKFV.o = this;
            c1331690keKFV.j = "detail_list";
            c1331690keKFV.G = this.D;
            this.I.put(this.d, c1331690keKFV);
        } else {
            z2 = z;
        }
        DetailAwemeListProvider detailAwemeListProvider2 = this.M;
        if (detailAwemeListProvider2 != null && (viewOnCreateHeaderView = detailAwemeListProvider2.onCreateHeaderView(this.o)) != null) {
            this.r.LLLZ(viewOnCreateHeaderView);
            this.r.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0keR
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.r.LLLLZIL() && i == 0) {
                        return this.LIZ.c;
                    }
                    return 1;
                }
            };
        }
        if (this.M.getSpanSize() != null || this.M.getSpanIndex() != null || this.M.getSpanGroupIndex() != null) {
            this.r.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0keM
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.M.getSpanSize() == null) {
                        if (this.LIZ.r.LLLLZIL() && i == 0) {
                            return this.LIZ.c;
                        }
                        return 1;
                    }
                    return this.LIZ.M.getSpanSize().invoke(Integer.valueOf(this.LIZ.r.getBasicItemViewType(i))).intValue();
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanGroupIndex(int i, int i2) {
                    if (this.LIZ.M.getSpanGroupIndex() == null) {
                        return super.getSpanGroupIndex(i, i2);
                    }
                    return this.LIZ.M.getSpanGroupIndex().invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.LIZ.r.getBasicItemViewType(i)), Boolean.valueOf(this.LIZ.r.LLLLZIL()), Boolean.valueOf(this.LIZ.r.isShowFooter())).intValue();
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanIndex(int i, int i2) {
                    if (this.LIZ.M.getSpanIndex() == null) {
                        return super.getSpanIndex(i, i2);
                    }
                    return this.LIZ.M.getSpanIndex().invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.LIZ.r.getBasicItemViewType(i)), Boolean.valueOf(this.LIZ.r.LLLLZIL()), Boolean.valueOf(this.LIZ.r.isShowFooter())).intValue();
                }
            };
        }
        this.o.setAdapter(this.r);
        this.r.G = this.D;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
        } else if (!this.E && z2) {
            refresh();
        } else if (getUserVisibleHint() && T1()) {
            refresh();
        } else if (getUserVisibleHint() && (c1332540kfh = this.f8863t) != null) {
            c1332540kfh.LIZ(false, false);
        }
        if (this.q != null) {
            if (this.L.size() == 0) {
                this.L.put(this.d, this.p);
            } else {
                DmtStatusView dmtStatusView = this.p;
                if (dmtStatusView != null) {
                    dmtStatusView.setAlpha(0.0f);
                }
                DmtStatusView dmtStatusView2 = this.L.get(this.d);
                this.p = dmtStatusView2;
                if (dmtStatusView2 == null) {
                    this.p = new DmtStatusView(this.q.getContext());
                    IV();
                    this.q.addView(this.p, new FrameLayout.LayoutParams(-1, -1));
                    this.L.put(this.d, this.p);
                } else {
                    dmtStatusView2.setAlpha(1.0f);
                }
            }
        }
        uV(this.o);
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    @Override // X.InterfaceC1330760kcp
    public final void r6(String str) {
        this.f = str;
        this.f8862m = false;
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        C1331690keK c1331690keK = this.r;
        if (!z) {
            c1331690keK.LLLLLL(null);
            c1331690keK.setShowFooter(true);
            c1331690keK.LLLLLLLLLL();
        }
    }

    public void onBlockUserEvent(C1050920dLT c1050920dLT) {
        if (c1050920dLT.LIZJ == 1) {
            refresh();
        }
    }

    @Subscribe
    public void onFollowStatusUpdate(FollowStatus followStatus) {
        C1331690keK c1331690keK;
        if (isViewValid() && (c1331690keK = this.r) != null) {
            c1331690keK.LLLZIIL(followStatus);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) throws JSONException {
        super.setUserVisibleHint(z);
        if (z) {
            showCover();
        }
    }

    public final void JV(int i) {
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dmtStatusView.getLayoutParams();
            marginLayoutParams.topMargin = (i / 2) - ((int) UIUtils.dip2Px(getContext(), 72.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, marginLayoutParams);
        }
    }

    @Subscribe
    public void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        String str = c2263631Dc6.LIZ;
        if (str != null) {
            if (str.contains("/aweme/v1/challenge/aweme/?") || str.contains("/aweme/v1/music/fresh/aweme/?")) {
                EventBusWrapper.cancelEventDelivery(c2263631Dc6);
                refresh();
            }
        }
    }

    @Subscribe
    public void onDynamicEvent(C10T4 c10t4) {
        if (c10t4.LIZ == 0) {
            C1332540kfh c1332540kfh = this.f8863t;
            if (c1332540kfh != null) {
                c1332540kfh.LIZ(true, false);
                return;
            }
            return;
        }
        C1332540kfh c1332540kfh2 = this.f8863t;
        if (c1332540kfh2 == null) {
            return;
        }
        c1332540kfh2.LIZIZ();
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        this.r.notifyItemRemoved(i);
        if (this.r.getBasicItemCount() == 0) {
            this.p.setVisibility(0);
            this.p.showEmpty();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null && NV()) {
            bundle.putSerializable("provider", this.M);
        }
    }

    public static List GV(List list) {
        ArrayList arrayList = new ArrayList();
        if (CollectionUtils.isEmpty(list)) {
            return arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme != null && !aweme.isAd()) {
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }

    public final DmtTextView xV(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0616f0));
        dmtTextView.setText(i);
        if (this.A) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse3));
        }
        return dmtTextView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC869940Xxl
    /* renamed from: KV, reason: merged with bridge method [inline-methods] */
    public void LJFF(AbstractC1331410kds abstractC1331410kds) throws JSONException {
        int i;
        String strHV = HV();
        if (abstractC1331410kds != null && abstractC1331410kds.a != 0) {
            boolean z = true;
            if (StringUtils.equal(strHV, "single_song")) {
                i = this.d + ReportExperiment.REPORT_RANDOM_MAX;
            } else if (StringUtils.equal(strHV, "prop_page")) {
                i = this.d + 10000;
            } else {
                if (StringUtils.equal(strHV, "mv_page")) {
                    i = this.d + 11000;
                } else if (StringUtils.equal(strHV, "poi_page")) {
                    i = 10;
                } else {
                    i = this.d + 3000;
                }
                z = false;
            }
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(i, (Aweme) abstractC1331410kds.a);
            if (z) {
                try {
                    jSONObjectLIZ.put("enter_from", strHV);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.det10", "ovatt1twi", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            MobClickHelper.onEvent(getContext(), "show", strHV, ((Aweme) abstractC1331410kds.a).getAid(), this.f, jSONObjectLIZ);
        }
    }

    public void MV(boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.f8861J.put(this.d, false);
        this.u = this.d;
        if (this.g != null && !TextUtils.isEmpty(this.f)) {
            DetailAwemeListProvider detailAwemeListProvider = this.M;
            if (detailAwemeListProvider == null || !detailAwemeListProvider.sendCustomRequest(this.g, 1)) {
                this.g.sendRequest(1, this.f, Integer.valueOf(this.u), Boolean.valueOf(this.f8862m), this.F, Long.valueOf(this.G));
            }
            if (z) {
                this.p.showLoading();
            }
        }
    }

    public void initArguments(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.d = bundle.getInt("detail_aweme_list_type", 0);
        this.e = bundle.getString("event_label", "");
        this.f = bundle.getString("detail_id", "");
        DetailAwemeListConfig detailAwemeListConfig = (DetailAwemeListConfig) bundle.getSerializable("detail_config");
        this.k = detailAwemeListConfig;
        if (detailAwemeListConfig == null) {
            this.k = new DetailAwemeListConfig();
        }
        this.h = bundle.getString("detail_aweme_from", "");
        this.j = bundle.getString("tab_name", "");
        this.l = bundle.getString("process_id", "");
        this.f8862m = bundle.getBoolean("extra_challenge_is_hashtag", false);
        this.x = bundle.getString("extra_challenge_hashtag_name", "");
        this.A = bundle.getBoolean("is_bottomsheet_style", false);
        this.y = bundle.getString("track_params");
        this.z = bundle.getString("search_params");
        this.F = Boolean.valueOf(bundle.getBoolean("need_music_backup"));
        this.G = bundle.getLong("ug_id", 0L);
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        Aweme aweme;
        List<T> list;
        int i = c21629419e5.LIZ;
        if (i == 2) {
            this.g.LJJJJLL(AwemeService.LJIJI().getAwemeById((String) c21629419e5.LIZIZ));
            return;
        }
        if (i != 13) {
            return;
        }
        Object obj = c21629419e5.LIZIZ;
        if (!(obj instanceof String)) {
            return;
        }
        C1331690keK c1331690keK = this.r;
        String str = (String) obj;
        if (c1331690keK.mItems == null) {
            return;
        }
        for (int i2 = 0; i2 < c1331690keK.mItems.size(); i2++) {
            Aweme aweme2 = (Aweme) c1331690keK.mItems.get(i2);
            if (aweme2 != null && TextUtils.equals(aweme2.getAid(), str)) {
                if (i2 < 0) {
                    return;
                }
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
                Object objFindViewHolderForAdapterPosition = null;
                if (i2 < c1331690keK.getBasicItemCount() && (list = c1331690keK.mItems) != 0) {
                    aweme = (Aweme) list.get(i2);
                } else {
                    aweme = null;
                }
                if (awemeById == null || aweme == null) {
                    return;
                }
                aweme.setUserDigg(awemeById.getUserDigg());
                aweme.setStatistics(awemeById.getStatistics());
                Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(c1331690keK.F);
                if (!CollectionUtils.isEmpty(c1331690keK.mItems)) {
                    int iIntValue = pairLIZIZ.first.intValue();
                    while (true) {
                        if (iIntValue >= pairLIZIZ.second.intValue()) {
                            break;
                        }
                        Aweme aweme3 = (Aweme) c1331690keK.mItems.get(iIntValue);
                        if (aweme3 != null && aweme3.getAid() != null && aweme3.getAid().equals(awemeById.getAid())) {
                            objFindViewHolderForAdapterPosition = c1331690keK.F.findViewHolderForAdapterPosition(iIntValue);
                            break;
                        }
                        iIntValue++;
                    }
                }
                if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC1331550ke6)) {
                    return;
                }
                ((InterfaceC1331550ke6) objFindViewHolderForAdapterPosition).LLLLLLJ(awemeById);
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        this.mUnBinder = new DetailAwemeListFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        DetailAwemeListProvider detailAwemeListProviderVV = vV();
        if (detailAwemeListProviderVV != null) {
            this.M = detailAwemeListProviderVV;
        }
        if (this.M == null && bundle != null && (serializable = bundle.getSerializable("provider")) != null && (serializable instanceof DetailAwemeListProvider)) {
            this.M = (DetailAwemeListProvider) serializable;
        }
        initData();
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new AObjectS319S0100000_28(this, 1)), new AObjectS165S0100000_28(this, 14));
    }

    public SmartRoute wV(C1331750keQ c1331750keQ, Aweme aweme) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "aweme://aweme/detail/");
        smartRouteBuildRoute.withParam("id", aweme.getAid());
        smartRouteBuildRoute.withParam("refer", c1331750keQ.LIZJ);
        smartRouteBuildRoute.withParam("previous_page", this.h);
        String str = "";
        smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "");
        smartRouteBuildRoute.withParam("video_from", c1331750keQ.LIZ);
        int i = this.d;
        if (i == 3 || i == 2) {
            str = this.h;
        }
        smartRouteBuildRoute.withParam("video_challenge_profile_from", str);
        smartRouteBuildRoute.withParam("video_type", this.d);
        smartRouteBuildRoute.withParam("profile_enterprise_type", aweme.getEnterpriseType());
        smartRouteBuildRoute.withParam("process_id", this.l);
        smartRouteBuildRoute.withParam(c1331750keQ.LIZIZ, this.f);
        smartRouteBuildRoute.withParam("tab_name", this.j);
        smartRouteBuildRoute.withParam("structure_enter_method", c1331750keQ.LJI);
        smartRouteBuildRoute.withParam("extra_sticker_from", c1331750keQ.LJIIIIZZ);
        smartRouteBuildRoute.withParam("poi_feed_param", c1331750keQ.LJ);
        smartRouteBuildRoute.withParam("from_group_id", c1331750keQ.LJFF);
        smartRouteBuildRoute.withParam("track_params", this.y);
        smartRouteBuildRoute.withParam("challenge_task_key", (String) null);
        smartRouteBuildRoute.withParam("prop_search_params", c1331750keQ.LJII);
        smartRouteBuildRoute.withParam("search_params", this.z);
        return smartRouteBuildRoute;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0afe, viewGroup, false);
        initArguments(getArguments());
        if (this.A && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ihw)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = -1;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onClick(View view, Aweme aweme, String str) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        VideoCutDiversionTraceUtil.needContinueRecodeOnExitMiddlePage();
        if (aweme != null && getActivity() != null) {
            C1331750keQ c1331750keQ = new C1331750keQ();
            c1331750keQ.LIZJ = str;
            if ("vs_player_detail".equals(this.h)) {
                c1331750keQ.LIZJ = "vs_player_challenge";
            }
            if (TextUtils.equals("single_song", HV())) {
                c1331750keQ.LIZLLL = this.l;
            }
            C1331750keQ jumpToVideoParam = this.M.getJumpToVideoParam(c1331750keQ, aweme);
            if (this.g.getModel() != 0) {
                List<Aweme> items = ((AbstractC1023460cdB) this.g.getModel()).getItems();
                if (items != null) {
                    for (Aweme aweme2 : items) {
                        if (aweme2 != null) {
                            aweme2.setFromRawChallenge(this.C);
                        }
                    }
                    if (!CollectionUtils.isEmpty(items) && ((Aweme) items.get(0)).isTalentAweme()) {
                        items.remove(0);
                    }
                    ((AbstractC1023460cdB) this.g.getModel()).setItems(items);
                }
                C562600LvD.LIZ = (AbstractC1023460cdB) this.g.getModel();
            }
            if (C554210Lhg.LIZ && (view.getContext() instanceof Activity)) {
                DetailFeedManager.LIZJ((Activity) view.getContext());
            }
            C20123413hl.LJ(str);
            SmartRoute smartRouteWV = wV(jumpToVideoParam, aweme);
            boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_reuse_external_image", 31744, false);
            if (view != null && (booleanValue || this.A)) {
                smartRouteWV.withBundleAnimation(ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
            }
            smartRouteWV.withParam("author_id", aweme.getAuthorUid());
            smartRouteWV.withParam("diversion_enter_from", getActivity().getIntent().getStringExtra("diversion_enter_from"));
            smartRouteWV.withParam("from_entrance", getActivity().getIntent().getStringExtra("from_entrance"));
            this.M.onJumpToDetail(aweme);
            smartRouteWV.open(10086);
            VideoPreLoadHelper.LIZ(aweme);
            C19893212lj.LJI(str);
        }
    }
}
