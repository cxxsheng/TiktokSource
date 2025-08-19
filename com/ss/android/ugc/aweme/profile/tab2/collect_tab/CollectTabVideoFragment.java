package com.ss.android.ugc.aweme.profile.tab2.collect_tab;

import X.AbstractC1040360d4R;
import X.AbstractC2244771Cmm;
import X.AbstractC2262411Da8;
import X.C018S;
import X.C01AW;
import X.C0M4D;
import X.C0XZV;
import X.C10JW;
import X.C10K4;
import X.C10OS;
import X.C10P5;
import X.C10QY;
import X.C10RI;
import X.C10UV;
import X.C1233740i6L;
import X.C1296580jjh;
import X.C1296850jk8;
import X.C1332540kfh;
import X.C1341480ku7;
import X.C143Q;
import X.C143R;
import X.C14F5;
import X.C14F6;
import X.C14HE;
import X.C1672530tW4;
import X.C1758090vk4;
import X.C19274310Ly;
import X.C19275810Mn;
import X.C19279310Nw;
import X.C19286210Qn;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19290810Sh;
import X.C19292310Sw;
import X.C19293210Tf;
import X.C19294910Tw;
import X.C19348110g0;
import X.C19361010i5;
import X.C19361310i8;
import X.C1DXR;
import X.C1DZ7;
import X.C1DZQ;
import X.C1DZU;
import X.C1DZW;
import X.C20210913vs;
import X.C21629419e5;
import X.C21629519e6;
import X.C221600mZ;
import X.C2244751Cmk;
import X.C2261681DXn;
import X.C2261691DXo;
import X.C2262441DaB;
import X.C2262491DaG;
import X.C2262561DaN;
import X.C2262721Dad;
import X.C2262751Dag;
import X.C2262921Dax;
import X.C2263111DbG;
import X.C2263311Dba;
import X.C2263411Dbk;
import X.C2263631Dc6;
import X.C2263821DcP;
import X.C3122012v;
import X.C407650Frs;
import X.C411350Fxq;
import X.C411660FyL;
import X.C415090G9g;
import X.C415500GAv;
import X.C566650M4e;
import X.C566820M4v;
import X.C567680M8d;
import X.C920003bv;
import X.InterfaceC19288210Rh;
import X.InterfaceC19450710wY;
import X.ViewOnClickListenerC1242204mn;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS50S0100000_13;
import Y.ACallableS1S1000100_10;
import Y.AConsumerS135S0100000_48;
import Y.AOSubscribeS783S0100000_48;
import Y.ASListenerS34S0100000_48;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.experiment.DetailRebuildOptAB;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileBugMonitorSettings;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileItemShowOptSettings;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.MockProfileSetting;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectGifMemoryCacheComponent;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectScrollRecorderComponent;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectTabDynamicCoverComponent;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectTabFolderComponent;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectVideoTabComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.ProfilePostRunnableComponent;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileSerialGradientView;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class CollectTabVideoFragment extends AbstractC2262411Da8 implements C10OS, IProfileSubTabVisibleListener {
    public C2262441DaB A;
    public InterfaceC19288210Rh B;
    public boolean C;
    public DmtStatusView.Builder D;
    public boolean E;
    public boolean F;
    public String G;
    public final String H;
    public String H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public JSONObject f11859J;
    public final int K;
    public boolean L;
    public final Lazy L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11860O;
    public String P;
    public Observer<BreakPointUpdate> P0;
    public C143Q Q;
    public C1296850jk8 R;
    public final TransmitHandler S;
    public int T;
    public int U;
    public final int V;
    public View V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public C2261681DXn f11861X;

    /* renamed from: Y, reason: collision with root package name */
    public final C2244751Cmk f11862Y;
    public CollectTabMonitorProxy Z;
    public boolean b1;
    public C10UV g1;
    public int p1;
    public final String q;
    public final String r;
    public C10P5 s;

    /* renamed from: t, reason: collision with root package name */
    public User f11863t;
    public String u;
    public int u1;
    public String v;
    public C1332540kfh v1;
    public boolean w;
    public int x;
    public boolean x1;
    public RecyclerView.LayoutManager y;
    public final C2262491DaG z;

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void LJIJJ(Aweme aweme) {
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/collect_tab/CollectTabVideoFragment";
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectTabVideoFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final void hh() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC19280410Oh
    public final void yf() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.C;
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.x1;
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return LJJI();
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        return DuxUnitExtensionKt.dp2px(CameraPositionSearchWaitTime.DEFAULT);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1512505pI
    public final void loadMore() {
        loadMore(3);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final void preload() {
        loadMore(1);
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        tryRefreshList();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_STOP, null, null);
        }
    }

    @Override // X.InterfaceC2262781Daj
    public final void LLIFFJFJJ() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (isViewValid() && (recyclerView = this.o) != null) {
            Intrinsics.checkNotNull(recyclerView);
            if (recyclerView.getChildCount() > 0 && (recyclerView2 = this.o) != null) {
                recyclerView2.scrollToPosition(0);
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C2261681DXn c2261681DXn;
        if (!isViewValid() || (c2261681DXn = this.f11861X) == null) {
            return false;
        }
        Intrinsics.checkNotNull(c2261681DXn);
        if (c2261681DXn.getItemCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        CollectTabMonitorProxy collectTabMonitorProxy = this.Z;
        if (collectTabMonitorProxy != null) {
            CollectTabVideoFragment collectTabVideoFragment = collectTabMonitorProxy.b;
            boolean z = collectTabVideoFragment.L;
            int i = collectTabVideoFragment.K;
            C14F5.LIZJ(i, z);
            C14F6.LIZIZ(i, z);
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_PAUSE, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn != null) {
            c2261681DXn.showLoadMoreLoading();
        }
        C14F5.LJFF(this.K, 4, this.L);
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        onShowLoading();
        C14F5.LJFF(this.K, 1, this.L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String AT0() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        String str = (String) callScope.getCallResult().value;
        if (str != null) {
            return str;
        }
        if (this.L) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    public final void KV() {
        C2262441DaB c2262441DaB;
        C2262491DaG c2262491DaG = this.z;
        if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null) {
            Intrinsics.checkNotNull(c2262441DaB);
            if (c2262441DaB.LJJIJL()) {
                C2262441DaB c2262441DaB2 = this.z.b;
                Intrinsics.checkNotNull(c2262441DaB2);
                String strLJJIIJ = c2262441DaB2.LJJIIJ();
                if (TextUtils.isEmpty(strLJJIIJ)) {
                    strLJJIIJ = getString(R.string.__res_0x7f116ebb);
                }
                C2261681DXn c2261681DXn = this.f11861X;
                if (c2261681DXn != null) {
                    c2261681DXn.LLZILL(strLJJIIJ);
                }
                C2261681DXn c2261681DXn2 = this.f11861X;
                if (c2261681DXn2 != null) {
                    c2261681DXn2.setShowFooter(true);
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
        if (!isViewValid()) {
            return;
        }
        if (getUserVisibleHint()) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            RecyclerView recyclerView = this.o;
            c2261691DXo.getClass();
            C2261691DXo.LJIILL(recyclerView);
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.PAGE_CHANGED, null, null);
        }
    }

    public final void onShowLoading() {
        C10JW.LIZ("CollectTabVideoFragment onSuccess");
        if (WeakNetUISwitchABNew.LIZ()) {
            this.S.postDelayed(new Runnable() { // from class: X.0i4r
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.l != null) {
                        C20175513qA.LIZ().LIZJ(C13Q2.LIZ().LIZIZ, TTNetInit.getEffectiveConnectionType(), 4, C13Q2.LIZ().LIZ);
                    }
                }
            }, this.V);
        }
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn != null) {
            Intrinsics.checkNotNull(c2261681DXn);
            if (c2261681DXn.getItemCount() != 0) {
                C2261681DXn c2261681DXn2 = this.f11861X;
                if (c2261681DXn2 != null) {
                    Intrinsics.checkNotNull(c2261681DXn2);
                    if (!c2261681DXn2.R) {
                        return;
                    }
                } else {
                    return;
                }
            }
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        try {
            C2261681DXn c2261681DXn = this.f11861X;
            if (c2261681DXn != null) {
                c2261681DXn.notifyDataSetChanged();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col3", "ost", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("onStart notifyDataSetChanged exception e=" + e);
        }
    }

    public final void showEmptyView() {
        double d;
        if (this.l == null) {
            return;
        }
        C10JW.LIZ("CollectTabVideoFragment showEmptyView");
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
        }
        DmtStatusView dmtStatusView2 = this.l;
        if (dmtStatusView2 != null) {
            if (ProfileEmptyStatusUIOptExp.LIZ()) {
                d = 56.0d;
            } else {
                d = 60.0d;
            }
            LayoutParamExtensionsKt.LJII(UnitUtils.dp2px(d), dmtStatusView2);
        }
        DmtStatusView dmtStatusView3 = this.l;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showEmpty();
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_EMPTY, null, null);
        }
    }

    public CollectTabVideoFragment() {
        UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 124.0f);
        this.q = "AwemeHolderClick";
        this.r = "视频";
        this.z = new C2262491DaG(new ALambdaS879S0100000_48(this, 459));
        this.C = true;
        this.F = true;
        this.H = "SHOW_COLLECT_CATEGORY_CARD";
        this.K = 16;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CollectTabVideoFragment_<init>_mHandlerCollect");
        this.S = transmitHandler;
        this.T = -1;
        this.U = -1;
        this.V = 3000;
        this.f11862Y = new C2244751Cmk(new AbstractC2244771Cmm() { // from class: X.1DZH
            @Override // X.AbstractC2244771Cmm
            public final void LIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                CollectVideoTabComponent collectVideoTabComponent = new CollectVideoTabComponent();
                AbstractC2244771Cmm.LIZIZ(C10RM.class, collectVideoTabComponent, fragment);
                LIZJ(collectVideoTabComponent);
                LIZJ(new CollectGifMemoryCacheComponent());
                CollectTabDynamicCoverComponent collectTabDynamicCoverComponent = new CollectTabDynamicCoverComponent();
                LIZJ(collectTabDynamicCoverComponent);
                AbstractC2244771Cmm.LIZIZ(C1DZQ.class, collectTabDynamicCoverComponent, fragment);
                if (!C221600mZ.LIZ) {
                    CollectTabFolderComponent collectTabFolderComponent = new CollectTabFolderComponent();
                    LIZJ(collectTabFolderComponent);
                    AbstractC2244771Cmm.LIZIZ(C1DZU.class, collectTabFolderComponent, fragment);
                }
                LIZJ(new ProfilePostRunnableComponent());
                if (((C1DZL) ProfileItemShowOptSettings.LIZIZ.getValue()).LIZ()) {
                    LIZJ(new CollectScrollRecorderComponent());
                }
            }
        });
        this.H0 = "";
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(595));
        this.p1 = -1;
        this.u1 = -1;
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        DmtStatusView dmtStatusView;
        C2262441DaB c2262441DaB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectTabVideoFragment clearData type=");
        sb.append(this.K);
        sb.append(" mAwemeAdapter=");
        sb.append(this.f11861X);
        C10JW.LIZ(StringBuilderCache.release(sb));
        if (this.f11861X == null) {
            return;
        }
        C2262491DaG c2262491DaG = this.z;
        if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null) {
            c2262441DaB.LJIILIIL();
        }
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn != null) {
            c2261681DXn.resetLoadMoreState();
        }
        C2261681DXn c2261681DXn2 = this.f11861X;
        if (c2261681DXn2 != null) {
            c2261681DXn2.clearData();
        }
        this.C = true;
        C143Q c143q = this.Q;
        if (c143q != null) {
            c143q.LIZ();
        }
        this.z.c = null;
        DmtStatusView dmtStatusView2 = this.l;
        if ((dmtStatusView2 != null && dmtStatusView2.isReset()) || (dmtStatusView = this.l) == null) {
            return;
        }
        dmtStatusView.reset();
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn != null) {
            c2261681DXn.onDestroy();
        }
        CollectTabMonitorProxy collectTabMonitorProxy = this.Z;
        if (collectTabMonitorProxy != null) {
            CollectTabVideoFragment collectTabVideoFragment = collectTabMonitorProxy.b;
            C14F5.LJ(collectTabVideoFragment.K, collectTabVideoFragment.L);
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_DESTROY, null, null);
        }
        InterfaceC19450710wY interfaceC19450710wY = (InterfaceC19450710wY) this.L0.getValue();
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.clear();
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.P0;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.P0 = null;
        if (ProfileBugMonitorSettings.LIZ()) {
            QmiHandler.removeCallbacksAndMessages2(this.S, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2262491DaG c2262491DaG = this.z;
        if (c2262491DaG != null) {
            c2262491DaG.c = null;
            C2262441DaB c2262441DaB = c2262491DaG.b;
            if (c2262441DaB != null) {
                c2262441DaB.clearNotifyListener(c2262491DaG);
            }
            c2262491DaG.b = null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && DetailRebuildOptAB.LIZ()) {
            PandaLog.LIZLLL(this.q, "onDestroyView() 重建不清除数据");
        } else {
            C2261681DXn c2261681DXn = this.f11861X;
            if (c2261681DXn != null) {
                c2261681DXn.clearData();
            }
        }
        C2261681DXn c2261681DXn2 = this.f11861X;
        if (c2261681DXn2 != null) {
            c2261681DXn2.onDestroy();
        }
        C143Q c143q = this.Q;
        if (c143q != null) {
            c143q.dispose();
            this.Q = null;
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_DESTROY_VIEW, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C19290810Sh c19290810ShLIZIZ;
        PandaProfileMyPager pandaProfileMyPager;
        super.onResume();
        if (this.N) {
            tryRefreshList();
            this.N = false;
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_RESUME, null, null);
        }
        if (Intrinsics.areEqual(this.e, "homepage_line") && (c19290810ShLIZIZ = C19287610Rb.LIZIZ(this)) != null && (pandaProfileMyPager = (PandaProfileMyPager) c19290810ShLIZIZ.LIZIZ(PandaProfileMyPager.class)) != null) {
            pandaProfileMyPager.LJLIIL().setCanScrollUp(true);
            pandaProfileMyPager.LJLIIL().smoothScrollBy(0, pandaProfileMyPager.LJLIIL().Pl(0, 10000));
        }
        SD0("onResume");
    }

    public final void showErrorView() {
        String str;
        double d;
        if (this.l == null) {
            return;
        }
        C10JW.LIZ("CollectTabVideoFragment showErrorView");
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
        }
        DmtStatusView dmtStatusView2 = this.l;
        if (dmtStatusView2 != null) {
            if (ProfileNetworkErrorUIOptExp.LIZ()) {
                d = 32.0d;
            } else {
                d = 60.0d;
            }
            LayoutParamExtensionsKt.LJII(UnitUtils.dp2px(d), dmtStatusView2);
        }
        DmtStatusView dmtStatusView3 = this.l;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showError();
        }
        if (this.L) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C566820M4v.LIZIZ("homepage_net_error_show", str, null, "collection", "aweme");
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_ERROR, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadEmpty() {
        C2261681DXn c2261681DXn;
        if (!isViewValid()) {
            return;
        }
        C10JW.LIZ("CollectTabVideoFragment showLoadEmpty");
        C2262441DaB c2262441DaB = this.z.b;
        if (c2262441DaB != null && c2262441DaB.isHasMore()) {
            loadMore(3);
        }
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.setLoadSucceed();
        }
        if (c2262441DaB != null && !c2262441DaB.isHasMore()) {
            C2261681DXn c2261681DXn2 = this.f11861X;
            Intrinsics.checkNotNull(c2261681DXn2);
            if (!CollectionUtils.isEmpty(c2261681DXn2.mItems) && (c2261681DXn = this.f11861X) != null) {
                c2261681DXn.clearData();
            }
            showEmptyView();
            C2261681DXn c2261681DXn3 = this.f11861X;
            if (c2261681DXn3 != null) {
                c2261681DXn3.setShowFooter(false);
            }
            C2261681DXn c2261681DXn4 = this.f11861X;
            if (c2261681DXn4 != null) {
                c2261681DXn4.notifyDataSetChanged();
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.B;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(this.K, 0, true);
            }
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_EMPTY, null, null);
        }
    }

    public final void initArguments() {
        String string;
        String string2;
        Bundle arguments = getArguments();
        JSONObject jSONObject = null;
        if (arguments != null) {
            string = arguments.getString("uid");
            string2 = arguments.getString("sec_user_id");
            this.I = arguments.getString("event_map_json");
            this.E = arguments.getBoolean("should_refresh_on_init_data", false);
            boolean z = arguments.getBoolean("is_as_profile_sub_tab", false);
            this.f11860O = z;
            if (z) {
                this.L = arguments.getBoolean("is_my_profile", false);
            }
        } else {
            string = null;
            string2 = null;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BasePandaFragment) {
            BasePandaFragment basePandaFragment = (BasePandaFragment) parentFragment;
            if (basePandaFragment != null) {
                jSONObject = basePandaFragment.e;
            }
            this.f11859J = jSONObject;
        }
        JSONObject jSONObject2 = this.f11859J;
        if ((jSONObject2 == null || jSONObject2.length() == 0) && !TextUtils.isEmpty(this.I)) {
            try {
                this.f11859J = new JSONObject(this.I);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col3", "inarg1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(string)) {
            this.u = string;
        }
        if (!TextUtils.isEmpty(string2)) {
            this.v = string2;
        }
    }

    public final void syncData() {
        C2262491DaG c2262491DaG = this.z;
        List<Aweme> items = null;
        if (c2262491DaG != null && c2262491DaG.b != null) {
            C2262441DaB c2262441DaB = c2262491DaG.b;
            if (c2262441DaB != null) {
                items = c2262441DaB.getItems();
            }
            HashSet hashSet = new HashSet();
            if (items != null && items.size() > 0) {
                Iterator<Aweme> it = items.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Aweme next = it.next();
                    if (next == null || !next.isCollected()) {
                        it.remove();
                        z = true;
                    }
                }
                if (z && this.f11861X != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notifyDataSetChanged() called in syncData(), removed aids = ");
                    sb.append(hashSet);
                    C1DZ7.LIZ(StringBuilderCache.release(sb));
                    C2261681DXn c2261681DXn = this.f11861X;
                    Intrinsics.checkNotNull(c2261681DXn);
                    c2261681DXn.notifyDataSetChanged();
                }
            }
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView == null || !dmtStatusView.isShowingError()) {
                if (isEmpty()) {
                    showLoadEmpty();
                }
                if (!CollectionUtils.isEmpty(items)) {
                    this.z.onSuccess();
                    return;
                }
                return;
            }
            return;
        }
        CrashlyticsWrapper.log(5, "AwemeListFragment", "syncData() NOT executed");
    }

    @Override // X.AbstractC2262411Da8, X.C10S6
    public final boolean tryRefreshList() {
        C1DZU c1dzu;
        if (!isViewValid()) {
            return false;
        }
        onShowLoading();
        if (!NetworkStateManager.getInstance().LIZ()) {
            ALog.d("Net_Diag", "Collect Tab show net error toast.");
            if (!ProfileNetworkErrorUIOptExp.LIZ()) {
                DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
            }
            RecyclerView recyclerView = this.o;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1Dbb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.showErrorView();
                    }
                });
            }
            this.C = true;
            return false;
        }
        boolean z = !this.z.isLoading();
        if (this.L) {
            if (TextUtils.isEmpty(this.u)) {
                this.u = AccountProxyService.userService().getCurUserId();
            }
            if (TextUtils.isEmpty(this.v)) {
                this.v = AccountProxyService.userService().getCurSecUserId();
            }
        }
        CollectTabMonitorProxy collectTabMonitorProxy = this.Z;
        if (collectTabMonitorProxy != null) {
            CollectTabVideoFragment collectTabVideoFragment = collectTabMonitorProxy.b;
            boolean z2 = collectTabVideoFragment.L;
            int i = collectTabVideoFragment.K;
            String str = collectTabVideoFragment.u;
            if (z2) {
                C566650M4e.LIZJ(i, 0, false);
            }
            C566650M4e.LIZ(i, str);
            C14F6.LJ(i, android.R.bool.config_showDefaultEmergency, z2);
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = i;
            c2262751Dag.LIZIZ = 1;
            c2262751Dag.LJIIL = 12;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            C19293210Tf.LIZ(collectTabMonitorProxy.b, z2).LJIIL(c19361310i8LIZ);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z2);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LJII(c19361310i8LIZ);
            }
        }
        if (!TextUtils.isEmpty(this.u)) {
            JV(1);
            this.C = false;
            if (this.Q == null) {
                RecyclerView recyclerView2 = this.o;
                Intrinsics.checkNotNull(recyclerView2);
                C2261681DXn c2261681DXn = this.f11861X;
                Intrinsics.checkNotNull(c2261681DXn);
                C143Q c143qLIZ = C143R.LIZ(recyclerView2, c2261681DXn, 18);
                this.Q = c143qLIZ;
                C2261681DXn c2261681DXn2 = this.f11861X;
                if (c2261681DXn2 != null) {
                    c2261681DXn2.V = c143qLIZ;
                }
            }
            C143Q c143q = this.Q;
            if (c143q != null) {
                c143q.LIZLLL();
            }
            if (!C221600mZ.LIZ && (c1dzu = (C1DZU) uV(C1DZU.class)) != null) {
                c1dzu.tryRefreshList();
            }
        }
        return z;
    }

    @Override // X.AbstractC2262411Da8
    public final void HV(boolean z) {
        this.E = z;
    }

    @Subscribe
    public final void onUserCollectEvent(C1341480ku7 c1341480ku7) {
        this.N = true;
    }

    @Subscribe
    public final void onFollowStatusUpdate(FollowStatus followStatus) {
        C2261681DXn c2261681DXn;
        if (isViewValid() && (c2261681DXn = this.f11861X) != null) {
            c2261681DXn.LLLZIIL(followStatus);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void xv(C19286210Qn c19286210Qn) {
        if (this.g && c19286210Qn.LIZ) {
            syncData();
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null || viewHolder.getItemViewType() != 0) {
            return;
        }
        ((C1DZQ) uV(C1DZQ.class)).LJFF(viewHolder);
    }

    public final Fragment VW0(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (!(fragment instanceof BasePandaFragment)) {
            return VW0(fragment.getParentFragment());
        }
        return fragment;
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C2263821DcP.LIZIZ.LJIIJJI(event.LIZ)) {
            EventBusWrapper.cancelEventDelivery(event);
            tryRefreshList();
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemChanged(int i) {
        C2261681DXn c2261681DXn;
        if (isViewValid() && (c2261681DXn = this.f11861X) != null) {
            Intrinsics.checkNotNull(c2261681DXn);
            c2261681DXn.notifyItemChanged(c2261681DXn.LLLZIL() + i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWeakPostRefreshEvent(C415090G9g event) {
        C2261681DXn c2261681DXn;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.L && (c2261681DXn = this.f11861X) != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            List<C407650Frs> list = event.LIZ;
            int iLLLZIL = c2261681DXn.LLLZIL();
            c2261691DXo.getClass();
            C2261691DXo.LJIIZILJ(c2261681DXn, list, iLLLZIL);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            C2261681DXn c2261681DXn = this.f11861X;
            if (c2261681DXn != null) {
                c2261681DXn.o = null;
                c2261681DXn.LLLLLLLLLL();
            }
            C2261681DXn c2261681DXn2 = this.f11861X;
            if (c2261681DXn2 != null) {
                c2261681DXn2.setShowFooter(true);
            }
            KV();
            return;
        }
        C2261681DXn c2261681DXn3 = this.f11861X;
        if (c2261681DXn3 != null) {
            c2261681DXn3.o = this;
        }
        KV();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.R = C1296580jjh.LIZ(fragmentActivityRequireActivity);
        initArguments();
        CollectTabMonitorProxy collectTabMonitorProxy = new CollectTabMonitorProxy(this, this);
        this.Z = collectTabMonitorProxy;
        CollectTabVideoFragment collectTabVideoFragment = collectTabMonitorProxy.b;
        C14F6.LIZ(collectTabVideoFragment.K, collectTabVideoFragment.L);
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZJ(this, this, null);
        }
        C2244751Cmk c2244751Cmk2 = this.f11862Y;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_CREATE, bundle, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemDeleted(int i) {
        if (!isViewValid()) {
            return;
        }
        C2261681DXn c2261681DXn = this.f11861X;
        Intrinsics.checkNotNull(c2261681DXn);
        if (i > c2261681DXn.getItemCount() && i != 0) {
            return;
        }
        C2261681DXn c2261681DXn2 = this.f11861X;
        if (c2261681DXn2 != null) {
            c2261681DXn2.notifyItemRemoved(i);
        }
        C2261681DXn c2261681DXn3 = this.f11861X;
        Intrinsics.checkNotNull(c2261681DXn3);
        if (c2261681DXn3.getBasicItemCount() == 0) {
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(4);
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.B;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(this.K, 0, true);
            }
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadError(Exception exc) {
        C2261681DXn c2261681DXn;
        if (!isViewValid()) {
            return;
        }
        showErrorView();
        C2261681DXn c2261681DXn2 = this.f11861X;
        Intrinsics.checkNotNull(c2261681DXn2);
        if (!CollectionUtils.isEmpty(c2261681DXn2.mItems) && (c2261681DXn = this.f11861X) != null) {
            c2261681DXn.clearData();
        }
        this.C = true;
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_ERROR, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn == null || c2261681DXn.getItemCount() == 0) {
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            InterfaceC19288210Rh interfaceC19288210Rh = this.B;
            if (interfaceC19288210Rh != null) {
                interfaceC19288210Rh.LJ(this.K, 0, true);
            }
        }
        C2261681DXn c2261681DXn2 = this.f11861X;
        if (c2261681DXn2 != null) {
            c2261681DXn2.LLLLLLZZ();
        }
    }

    public final void SD0(String str) {
        String uid;
        User user;
        User user2;
        C2262441DaB c2262441DaB;
        FeedItemList data;
        if (!ProfileBugMonitorSettings.LIZ()) {
            return;
        }
        C2262491DaG c2262491DaG = this.z;
        String uid2 = null;
        if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null && (data = c2262441DaB.getData()) != null) {
            uid = data.getUid();
        } else {
            uid = null;
        }
        if (this.g) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this);
            if (c19290610SfLIZJ != null && (user2 = c19290610SfLIZJ.LJIIIIZZ) != null) {
                uid2 = user2.getUid();
            }
        } else {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this);
            if (c19290610SfLIZ != null && (user = c19290610SfLIZ.LJIIIIZZ) != null) {
                uid2 = user.getUid();
            }
        }
        final C2263411Dbk c2263411Dbk = new C2263411Dbk(uid2, uid, str, this.g, 16);
        this.S.postDelayed(new Runnable() { // from class: X.1Dbi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2263401Dbj.LIZ(c2263411Dbk);
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        this.f11863t = user;
        if (user != null) {
            if (!this.L && C10RI.LJIIL(user, this.u, this.v) && MockProfileSetting.LIZ()) {
                CrashlyticsWrapper.catchException(new RuntimeException("onLoadUserSuccess的user与userId不匹配"));
            }
            this.d = C19292310Sw.LIZJ(this.K, user);
            C2261681DXn c2261681DXn = this.f11861X;
            if (c2261681DXn != null && this.y != null) {
                Intrinsics.checkNotNull(c2261681DXn);
                c2261681DXn.Q = false;
                c2261681DXn.f4729Y = true;
                c2261681DXn.notifyDataSetChanged();
            }
        }
        SD0("loadFullUser");
    }

    public final void initBackgroundColor(boolean z) {
        if (!TiktokSkinHelper.isNightMode() && this.b1) {
            View view = this.V0;
            if (view != null) {
                view.setVisibility(0);
            }
            if (!z) {
                View view2 = this.V0;
                if (view2 != null) {
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061629));
                }
                ProfileSerialGradientView profileSerialGradientView = this.n;
                if (profileSerialGradientView != null) {
                    profileSerialGradientView.setVisibility(0);
                    return;
                }
                return;
            }
            View view3 = this.V0;
            if (view3 != null) {
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
            }
            ProfileSerialGradientView profileSerialGradientView2 = this.n;
            if (profileSerialGradientView2 == null) {
                return;
            }
            profileSerialGradientView2.setVisibility(8);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1334200kiN
    public final void loadMore(int i) {
        List<T> list;
        Fragment parentFragment = getParentFragment();
        int size = 0;
        if (parentFragment != null && !parentFragment.getUserVisibleHint()) {
            return;
        }
        CollectTabMonitorProxy collectTabMonitorProxy = this.Z;
        if (collectTabMonitorProxy != null) {
            CollectTabVideoFragment collectTabVideoFragment = collectTabMonitorProxy.b;
            boolean z = collectTabVideoFragment.L;
            int i2 = collectTabVideoFragment.K;
            C2261681DXn c2261681DXn = collectTabVideoFragment.f11861X;
            if (z) {
                if (c2261681DXn != null && (list = c2261681DXn.mItems) != 0) {
                    size = list.size();
                }
                C566650M4e.LIZJ(i2, size, true);
            }
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = i2;
            c2262751Dag.LIZIZ = 4;
            C19293210Tf.LIZ(collectTabMonitorProxy.b, z).LJIIL(c2262751Dag.LIZ());
        }
        this.W = i;
        JV(4);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) throws JSONException {
        super.onHiddenChanged(z);
        if (!this.f11860O) {
            return;
        }
        EventBusWrapper.post(new C1758090vk4(!z, this.L, "on_hidden_change"));
        if (z) {
            C14F5.LIZJ(this.K, this.L);
            C14F6.LIZIZ(this.K, this.L);
        } else {
            initArguments();
            if ((!C01AW.LIZ && (!C19274310Ly.LIZ() || !(getContext() instanceof ProfileIndividualCollectionActivity))) || this.N) {
                LLIFFJFJJ();
                tryRefreshList();
            }
            this.N = false;
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            RecyclerView recyclerView = this.o;
            c2261691DXo.getClass();
            C2261691DXo.LJIILL(recyclerView);
            String tabName = this.r;
            Intrinsics.checkNotNullParameter(tabName, "tabName");
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.HIDDEN_CHANGED, null, new C1DZW(Boolean.valueOf(z)));
        }
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        C2261681DXn c2261681DXn;
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        if (privateModelEvent.LIZIZ != null && (c2261681DXn = this.f11861X) != null && c2261681DXn.mItems != null) {
            Intrinsics.checkNotNull(c2261681DXn);
            Collection collection = c2261681DXn.mItems;
            Intrinsics.checkNotNull(collection);
            int size = collection.size();
            for (int i = 0; i < size; i++) {
                C2261681DXn c2261681DXn2 = this.f11861X;
                Intrinsics.checkNotNull(c2261681DXn2);
                List<T> list = c2261681DXn2.mItems;
                Intrinsics.checkNotNull(list);
                Aweme aweme = (Aweme) list.get(i);
                if (aweme.getAid() != null && Intrinsics.areEqual(aweme.getAid(), privateModelEvent.LIZIZ.getAid())) {
                    aweme.setStatus(privateModelEvent.LIZIZ.getStatus());
                    C2261681DXn c2261681DXn3 = this.f11861X;
                    if (c2261681DXn3 != null) {
                        c2261681DXn3.notifyItemChanged(i);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) throws JSONException {
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2;
        super.setUserVisibleHint(z);
        if (this.f11860O) {
            return;
        }
        initArguments();
        if (z) {
            if (!this.M && (recyclerView = this.o) != null && recyclerView.findViewHolderForAdapterPosition(1) != null) {
                RecyclerView recyclerView2 = this.o;
                if (recyclerView2 != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(1);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if (viewHolderFindViewHolderForAdapterPosition instanceof ViewOnClickListenerC1242204mn) {
                    RecyclerView recyclerView3 = this.o;
                    if (recyclerView3 != null) {
                        viewHolderFindViewHolderForAdapterPosition2 = recyclerView3.findViewHolderForAdapterPosition(1);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition2 = null;
                    }
                    boolean z2 = viewHolderFindViewHolderForAdapterPosition2 instanceof ViewOnClickListenerC1242204mn;
                    this.M = true;
                }
            }
        } else {
            this.M = false;
        }
        if (this.N) {
            tryRefreshList();
            this.N = false;
        }
        if (z) {
            this.S.postDelayed(new Runnable() { // from class: X.1DbE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2261681DXn c2261681DXn;
                    C2261681DXn c2261681DXn2 = this.a.f11861X;
                    if (c2261681DXn2 != null) {
                        Intrinsics.checkNotNull(c2261681DXn2);
                        if (c2261681DXn2.LLLZLZ() > 0) {
                            CollectTabVideoFragment collectTabVideoFragment = this.a;
                            if (collectTabVideoFragment.x1 && (c2261681DXn = collectTabVideoFragment.f11861X) != null) {
                                c2261681DXn.LLLZL();
                            }
                        }
                    }
                }
            }, 100L);
            SD0("setUserVisibleHint");
        }
        CollectTabMonitorProxy collectTabMonitorProxy = this.Z;
        if (collectTabMonitorProxy != null && !z) {
            CollectTabVideoFragment collectTabVideoFragment = collectTabMonitorProxy.b;
            boolean z3 = collectTabVideoFragment.L;
            int i = collectTabVideoFragment.K;
            C14F5.LIZJ(i, z3);
            C14F6.LIZIZ(i, z3);
        }
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn != null) {
            c2261681DXn.U = this.P;
        }
        if (z && c2261681DXn != null) {
            Intrinsics.checkNotNull(c2261681DXn);
            if (!c2261681DXn.R) {
                C2261681DXn c2261681DXn2 = this.f11861X;
                if (c2261681DXn2 != null) {
                    c2261681DXn2.R = false;
                    c2261681DXn2.f4729Y = true;
                    c2261681DXn2.notifyDataSetChanged();
                }
                C2261681DXn c2261681DXn3 = this.f11861X;
                if (c2261681DXn3 != null) {
                    c2261681DXn3.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.1Das
                        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                        public final int getSpanSize(int i2) {
                            C2261681DXn c2261681DXn4 = this.LIZ.f11861X;
                            if (c2261681DXn4 == null) {
                                return 0;
                            }
                            Intrinsics.checkNotNull(c2261681DXn4);
                            if (c2261681DXn4.getBasicItemViewType(i2) != 12) {
                                return 1;
                            }
                            RecyclerView.LayoutManager layoutManager = this.LIZ.y;
                            if (layoutManager instanceof GridLayoutManager) {
                                return ((GridLayoutManager) layoutManager).getSpanCount();
                            }
                            if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                                return 1;
                            }
                            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
                        }
                    };
                }
            }
        }
        EventBusWrapper.post(new C567680M8d(z));
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.USER_VISIBLE_HINT, null, new C19275810Mn(Boolean.valueOf(z), 2));
        }
    }

    public final void JV(int i) {
        FeedItemList data;
        long maxCursor;
        String str;
        String str2;
        C2262441DaB c2262441DaB;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String strRelease;
        String strRelease2;
        C2262441DaB c2262441DaB2 = this.A;
        boolean zBooleanValue = false;
        if (c2262441DaB2 != null && c2262441DaB2.isLoading()) {
            return;
        }
        C2262441DaB c2262441DaB3 = this.A;
        if (c2262441DaB3 != null) {
            c2262441DaB3.mListQueryType = i;
            c2262441DaB3.mIsLoading = true;
        }
        if (i == 4) {
            showLoadMoreLoading();
        } else {
            showLoading();
        }
        C415500GAv c415500GAv = new C415500GAv();
        String simpleName = "";
        if (C3122012v.LIZ) {
            int[] iArrLIZ = C10K4.LIZ(101);
            int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            Map<String, String> map = c415500GAv.LIZIZ;
            if (iArrLIZ == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append('_');
                sb.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb);
            }
            map.put("user_avatar_shrink", strRelease);
            Map<String, String> map2 = c415500GAv.LIZIZ;
            if (iArrLIZ2 == null) {
                strRelease2 = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ2[0]);
                sb2.append('_');
                sb2.append(iArrLIZ2[1]);
                strRelease2 = StringBuilderCache.release(sb2);
            }
            map2.put("video_cover_shrink", strRelease2);
        }
        c415500GAv.LIZIZ.put("need_time_list", "0");
        C2262441DaB c2262441DaB4 = this.A;
        String str8 = null;
        if (c2262441DaB4 != null) {
            data = c2262441DaB4.getData();
        } else {
            data = null;
        }
        Map<String, String> map3 = c415500GAv.LIZIZ;
        if (i != 1 && data != null) {
            maxCursor = data.getMaxCursor();
        } else {
            maxCursor = 0;
        }
        map3.put("cursor", String.valueOf(maxCursor));
        C2262441DaB c2262441DaB5 = this.A;
        if (c2262441DaB5 != null && (str6 = c2262441DaB5.f) != null && str6.length() != 0) {
            Map<String, String> map4 = c415500GAv.LIZIZ;
            C2262441DaB c2262441DaB6 = this.A;
            if (c2262441DaB6 == null || (str7 = c2262441DaB6.f) == null) {
                str7 = "";
            }
            map4.put("sec_user_id", str7);
        } else {
            Map<String, String> map5 = c415500GAv.LIZIZ;
            C2262441DaB c2262441DaB7 = this.A;
            if (c2262441DaB7 == null || (str = c2262441DaB7.e) == null) {
                str = "";
            }
            map5.put("user_id", str);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("collect , ");
        C2262441DaB c2262441DaB8 = this.A;
        if (c2262441DaB8 != null) {
            str8 = c2262441DaB8.e;
        }
        sb3.append(C2262561DaN.LIZ(str8));
        sb3.append(" , ");
        C2262441DaB c2262441DaB9 = this.A;
        if (c2262441DaB9 == null || (str2 = c2262441DaB9.f) == null) {
            str2 = "";
        }
        sb3.append(str2);
        PandaLog.LIZLLL("COMMON_PARAM", StringBuilderCache.release(sb3));
        C2262441DaB c2262441DaB10 = this.A;
        if ((c2262441DaB10 == null || (str5 = c2262441DaB10.e) == null || str5.length() == 0) && ((c2262441DaB = this.A) == null || (str3 = c2262441DaB.f) == null || str3.length() == 0)) {
            String str9 = this.P;
            if (str9 == null) {
                str9 = "";
            }
            String str10 = this.e;
            if (str10 == null) {
                str10 = "";
            }
            boolean z = this.L;
            Boolean boolLIZLLL = C19287610Rb.LIZLLL(this);
            if (boolLIZLLL != null) {
                zBooleanValue = boolLIZLLL.booleanValue();
            }
            User user = this.f11863t;
            BasePandaFragment basePandaFragmentLIZIZ = C2262561DaN.LIZIZ(this);
            if (basePandaFragmentLIZIZ != null) {
                simpleName = basePandaFragmentLIZIZ.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            }
            C2262561DaN.LIZJ(new C2262721Dad(16, str9, str10, z, zBooleanValue, user, simpleName));
        }
        c415500GAv.LIZIZ.put("count", String.valueOf(12));
        c415500GAv.LIZIZ.put("show_live_replay_strategy", String.valueOf(C1233740i6L.LIZ()));
        c415500GAv.LIZIZ.put("is_order_flow", String.valueOf(FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL()));
        c415500GAv.LIZIZ.put("page_from", "2");
        Map<String, String> map6 = c415500GAv.LIZIZ;
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        map6.put("location_permission", str4);
        c415500GAv.LIZIZ.put("familiar_collects", "0");
        c415500GAv.LIZIZ.put("locate_item_cursor", "0");
        PandaNetworkKt.LIZ(c415500GAv, PandaNetApi.CollectVideoTab, new ALambdaS511S0200000_38(c415500GAv, this, BuildConfig.VERSION_CODE));
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        C2261681DXn c2261681DXn;
        Collection collection;
        C2261681DXn c2261681DXn2;
        List<T> list;
        final String str;
        final String str2;
        C2261681DXn c2261681DXn3;
        final int iLJIJ;
        final RecyclerView recyclerView;
        C1DXR c1dxr;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if ((i != 2 && i != 21 && i != 74 && i != 75 && i != 13) || !isViewValid()) {
            return;
        }
        if (i != 2) {
            if (i != 13) {
                if (i != 21) {
                    if (i == 75 && this.K == event.LJI) {
                        Object obj = event.LIZIZ;
                        if ((obj instanceof String) && (str = (String) obj) != null && (str2 = event.LJJIIZI) != null && (c2261681DXn3 = this.f11861X) != null && (iLJIJ = c2261681DXn3.LJIJ(str)) >= 0 && (recyclerView = this.o) != null && !Intrinsics.areEqual(str2, this.H0)) {
                            this.H0 = str2;
                            if (recyclerView.getLayoutManager() instanceof C0M4D) {
                                C2261691DXo.LIZ.getClass();
                                if (C2261691DXo.LJIILLIIL(recyclerView, iLJIJ)) {
                                    EventBusWrapper.post(new C10QY(this.L));
                                    C0M4D c0m4d = (C0M4D) recyclerView.getLayoutManager();
                                    if (c0m4d != null) {
                                        c0m4d.scrollToPositionWithOffset(iLJIJ, 0);
                                    }
                                }
                            }
                            if (ViewCompat.isLaidOut(recyclerView) && !recyclerView.isLayoutRequested()) {
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJIJ);
                                if ((viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) && (c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class)) != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
                                    SlidesStaggerScaleAnimStore.LJII(str2, str, smartImageView, false, true, null);
                                    return;
                                }
                                return;
                            }
                            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10ws
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                    C1DXR c1dxr2;
                                    SmartImageView smartImageView2;
                                    view.removeOnLayoutChangeListener(this);
                                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(iLJIJ);
                                    if ((viewHolderFindViewHolderForAdapterPosition2 instanceof ProfileAwemeHolder) && (c1dxr2 = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition2).h2(C1DXR.class)) != null && (smartImageView2 = c1dxr2.LJIIIIZZ) != null) {
                                        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                                        SlidesStaggerScaleAnimStore.LJII(str2, str, smartImageView2, false, true, null);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                Object obj2 = event.LIZIZ;
                if (!(obj2 instanceof Aweme)) {
                    return;
                }
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj2;
                if (this.K != event.LJI) {
                    return;
                }
                C2261681DXn c2261681DXn4 = this.f11861X;
                Intrinsics.checkNotNull(c2261681DXn4);
                int iLJIJ2 = c2261681DXn4.LJIJ(aweme.getAid());
                if (iLJIJ2 == -1) {
                    return;
                }
                RecyclerView recyclerView2 = this.o;
                Intrinsics.checkNotNull(recyclerView2);
                if (!(recyclerView2.getLayoutManager() instanceof C0M4D)) {
                    return;
                }
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                RecyclerView recyclerView3 = this.o;
                Intrinsics.checkNotNull(recyclerView3);
                c2261691DXo.getClass();
                if (!C2261691DXo.LJIILLIIL(recyclerView3, iLJIJ2)) {
                    return;
                }
                EventBusWrapper.post(new C10QY(this.L));
                RecyclerView recyclerView4 = this.o;
                Intrinsics.checkNotNull(recyclerView4);
                C0M4D c0m4d2 = (C0M4D) recyclerView4.getLayoutManager();
                Intrinsics.checkNotNull(c0m4d2);
                c0m4d2.scrollToPositionWithOffset(iLJIJ2, 0);
                return;
            }
            if (!ProfileCoverDiggTintExp.LIZ()) {
                return;
            }
            Object obj3 = event.LIZIZ;
            if (!(obj3 instanceof String) || obj3 == null || (c2261681DXn = this.f11861X) == null || (collection = c2261681DXn.mItems) == null) {
                return;
            }
            for (Object obj4 : collection) {
                if (Intrinsics.areEqual(((Aweme) obj4).getAid(), obj3)) {
                    if (obj4 == null || (c2261681DXn2 = this.f11861X) == null || (list = c2261681DXn2.mItems) == 0) {
                        return;
                    }
                    int iIndexOf = list.indexOf(obj4);
                    C2261681DXn c2261681DXn5 = this.f11861X;
                    if (c2261681DXn5 == null) {
                        return;
                    }
                    c2261681DXn5.notifyItemChanged(iIndexOf + c2261681DXn5.LLLZIL());
                    return;
                }
            }
            return;
        }
        if (!this.L) {
            return;
        }
        Object obj5 = event.LIZIZ;
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj5;
        if (!isViewValid() || TextUtils.isEmpty(str3)) {
            return;
        }
        Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str3);
        C2262441DaB c2262441DaB = this.z.b;
        if (c2262441DaB == null) {
            return;
        }
        c2262441DaB.LJIJJ(awemeLJIIJJI, event.LJIILJJIL, event.LJIILIIL);
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        super.updateAweme(aweme, z);
        if (aweme != null) {
            qF0(aweme.getAuthorUid(), aweme.getSecAuthorUid());
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        EventBusWrapper.post(new C1758090vk4(z, this.L, "on_visible_change"));
        C19279310Nw c19279310Nw = new C19279310Nw(z, isViewValid(), changeType);
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SUB_TAB_VISIBLE_CHANGE, null, c19279310Nw);
        }
        InterfaceC19450710wY interfaceC19450710wY = (InterfaceC19450710wY) this.L0.getValue();
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.LJ(z);
        }
    }

    public final void IV(int i, boolean z) {
        if (i > 0 && i != this.U && IPadMultiScreenDelegate.INSTANCE.LJI(this)) {
            this.U = i;
            this.T = UnitUtils.px2dp(i);
            IPadUIService.LIZ.getInstance().LJIJ(this.o, false, Integer.valueOf(this.T));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemInserted(List<Aweme> list, int i) {
        if (!isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        C2261681DXn c2261681DXn = this.f11861X;
        Intrinsics.checkNotNull(c2261681DXn);
        if (c2261681DXn.LLLZLZ() == 0) {
            C2261681DXn c2261681DXn2 = this.f11861X;
            if (c2261681DXn2 != null) {
                c2261681DXn2.setData(list);
            }
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(4);
            }
        } else {
            C2261681DXn c2261681DXn3 = this.f11861X;
            if (c2261681DXn3 != null) {
                c2261681DXn3.notifyItemInserted(i);
            }
            RecyclerView recyclerView = this.o;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1Db8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView2 = this.a.o;
                        if (recyclerView2 != null) {
                            recyclerView2.scrollToPosition(0);
                        }
                        C1332540kfh c1332540kfh = this.a.v1;
                        if (c1332540kfh != null) {
                            c1332540kfh.LIZ(false, false);
                        }
                    }
                });
            }
        }
        DmtStatusView dmtStatusView2 = this.l;
        if (dmtStatusView2 != null) {
            dmtStatusView2.reset();
        }
        InterfaceC19288210Rh interfaceC19288210Rh = this.B;
        if (interfaceC19288210Rh != null) {
            interfaceC19288210Rh.LJ(this.K, 0, false);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void Zb(FeedItemList feedItemList, int i) {
        List<Aweme> items;
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        InterfaceC19288210Rh interfaceC19288210Rh;
        int size = 0;
        if (feedItemList != null) {
            List<Aweme> items2 = feedItemList.getItems();
            boolean zIsHasMore = feedItemList.isHasMore();
            if (isViewValid() && this.f11861X != null) {
                RecyclerView recyclerView = this.o;
                if (recyclerView != null) {
                    recyclerView.setChildDrawingOrderCallback(null);
                }
                C2261681DXn c2261681DXn = this.f11861X;
                if (c2261681DXn != null) {
                    c2261681DXn.resetLoadMoreState();
                }
                C2261681DXn c2261681DXn2 = this.f11861X;
                if (c2261681DXn2 != null) {
                    c2261681DXn2.LLZIL(zIsHasMore);
                }
                C2261681DXn c2261681DXn3 = this.f11861X;
                Intrinsics.checkNotNull(c2261681DXn3);
                if (c2261681DXn3.getItemCount() == 0) {
                    if (!CollectionUtils.isEmpty(items2)) {
                        InterfaceC19288210Rh interfaceC19288210Rh2 = this.B;
                        if (interfaceC19288210Rh2 != null) {
                            interfaceC19288210Rh2.LJ(this.K, 0, false);
                        }
                    } else if (!zIsHasMore && (interfaceC19288210Rh = this.B) != null) {
                        interfaceC19288210Rh.LJ(this.K, 0, true);
                    }
                }
                C2261681DXn c2261681DXn4 = this.f11861X;
                if (c2261681DXn4 != null) {
                    c2261681DXn4.LLLLZI(items2);
                }
                this.x1 = zIsHasMore;
                C2261681DXn c2261681DXn5 = this.f11861X;
                Intrinsics.checkNotNull(c2261681DXn5);
                if (c2261681DXn5.getBasicItemCount() == 0 && !zIsHasMore && (dmtStatusView2 = this.l) != null && dmtStatusView2.isLoading()) {
                    showEmptyView();
                } else if (CollectionUtils.isEmpty(items2) && zIsHasMore) {
                    loadMore(3);
                } else if (!CollectionUtils.isEmpty(items2) && (dmtStatusView = this.l) != null) {
                    dmtStatusView.reset(true);
                }
                handleHasMore(zIsHasMore);
            }
        }
        if (feedItemList != null) {
            List<Aweme> items3 = feedItemList.getItems();
            if (items3 != null) {
                size = items3.size();
            }
            items = feedItemList.getItems();
        } else {
            items = null;
        }
        C411350Fxq c411350Fxq = new C411350Fxq(feedItemList, size, items);
        if (feedItemList != null) {
            feedItemList.isHasMore();
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_LOAD_MORE_RESULT, null, c411350Fxq);
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        C2262491DaG c2262491DaG;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("uid", str);
        arguments.putString("sec_user_id", str2);
        try {
            setArguments(arguments);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col3", "sauid2bun", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("saveUid2Bundle setArguments exception e=" + e);
        }
        if ((!TextUtils.equals(this.u, str) && !TextUtils.equals(this.v, str2)) || ((c2262491DaG = this.z) != null && c2262491DaG.c == null)) {
            this.C = true;
            C2262491DaG c2262491DaG2 = this.z;
            C2262441DaB c2262441DaB = c2262491DaG2.b;
            if (c2262441DaB != null) {
                c2262441DaB.clearNotifyListener(c2262491DaG2);
            }
            c2262491DaG2.b = null;
            C2262441DaB c2262441DaB2 = new C2262441DaB(this.L, str, str2);
            this.A = c2262441DaB2;
            C2262491DaG c2262491DaG3 = this.z;
            c2262491DaG3.getClass();
            c2262491DaG3.b = c2262441DaB2;
            c2262441DaB2.addNotifyListener(c2262491DaG3);
            this.z.c = this.Z;
        }
        this.u = str;
        this.v = str2;
        C2261681DXn c2261681DXn = this.f11861X;
        if (c2261681DXn != null) {
            c2261681DXn.G = str;
            c2261681DXn.H = str2;
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        boolean z2;
        int i;
        InterfaceC19288210Rh interfaceC19288210Rh;
        String authorUid;
        Aweme aweme;
        User author;
        String str;
        String tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectTabVideoFragment onRefreshResult listSize=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" hashMore=");
        sb.append(z);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        initBackgroundColor(z2);
        if (isViewValid()) {
            C20210913vs.LIZIZ(PageSessionHandleDelay.DEFAULT);
            if (getTag() != null && (str = this.u) != null && Intrinsics.areEqual(str, C2263311Dba.LIZIZ) && (tag = getTag()) != null) {
                String string = Integer.toString(0);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(tag, string, false, 2, null)) {
                    long j = C2263311Dba.LIZ;
                    if (j > 0) {
                        Task.callInBackground(new ACallableS1S1000100_10(C2263311Dba.LIZJ, j, 1));
                        C2263311Dba.LIZ = 0L;
                        C2263311Dba.LIZIZ = null;
                        C2263311Dba.LIZJ = "";
                    }
                }
            }
            this.F = true;
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.reset(true);
            }
            C2261681DXn c2261681DXn = this.f11861X;
            if (c2261681DXn != null) {
                c2261681DXn.resetLoadMoreState();
            }
            C2261681DXn c2261681DXn2 = this.f11861X;
            if (c2261681DXn2 != null) {
                c2261681DXn2.LLZIL(z);
            }
            User user = this.f11863t;
            if (user != null) {
                i = user.newFriendType;
            } else {
                i = 0;
            }
            String str2 = this.u;
            if (list != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Aweme aweme2 = list.get(i2);
                    if (aweme2 != null && aweme2.getAuthor() != null) {
                        Aweme aweme3 = list.get(i2);
                        if (aweme3 != null) {
                            authorUid = aweme3.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        if (TextUtils.equals(authorUid, str2) && (aweme = list.get(i2)) != null && (author = aweme.getAuthor()) != null) {
                            author.newFriendType = i;
                        }
                    }
                }
            }
            C2261681DXn c2261681DXn3 = this.f11861X;
            Intrinsics.checkNotNull(c2261681DXn3);
            c2261681DXn3.setData(list);
            if (list != null && !list.isEmpty() && (interfaceC19288210Rh = this.B) != null) {
                interfaceC19288210Rh.LJ(this.K, 0, false);
            }
            this.x1 = z;
            handleHasMore(z);
        }
        if (!this.L) {
            VideoPlayOptKt.LIZJ(this.K, new ALambdaS879S0100000_48(this, 460));
        }
        C411660FyL c411660FyL = new C411660FyL(list, this.L);
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_REFRESH_RESULT, null, c411660FyL);
        }
        SD0("onRefreshResult");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0292  */
    /* JADX WARN: Type inference failed for: r0v80, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1477705jg
    public final void onClickDiggItem(View view, Aweme aweme, int i) {
        String str;
        C2262491DaG c2262491DaG = this.z;
        if (aweme != null) {
            if (c2262491DaG.a.invoke().booleanValue()) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            if (c2262491DaG.b != null) {
                Observable observableObserveOn = Observable.create(new AOSubscribeS783S0100000_48(new C2263111DbG(new C2262921Dax(str, aweme, i)), 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS172S1100000_48(str, aweme, 20), 79), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(495), 79));
                return;
            }
            return;
        }
        c2262491DaG.getClass();
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        String str;
        View view;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectTabVideoFragment initFragmentData initFragmentData_hashCode=");
        sb.append(hashCode());
        sb.append(" type=");
        sb.append(i);
        sb.append(" firstCreate=");
        sb.append(z);
        sb.append(" uid=");
        User user = data.LIZIZ;
        C10UV c10uv = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        C10JW.LIZ(StringBuilderCache.release(sb));
        super.vV(data, z, i);
        this.s = data;
        Object obj = data.LJIJ;
        if (obj instanceof C10UV) {
            c10uv = (C10UV) obj;
        }
        this.g1 = c10uv;
        if (data.LIZ) {
            if (z) {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                String curUserId = AccountProxyService.userService().getCurUserId();
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                Bundle bundle = new Bundle();
                c2261691DXo.getClass();
                C2261691DXo.LJIIL(this, i, curUserId, curSecUserId, true, bundle);
                this.L = true;
                int i2 = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getActivity();
                c14he.getClass();
                this.x = C14HE.LJ(activity);
                try {
                    if (this.f11861X != null) {
                        if (!TiktokSkinHelper.isNightMode() && getView() != null && (view = getView()) != null) {
                            view.setBackgroundResource(R.drawable.__res_0x7f084f67);
                        }
                    } else {
                        Bundle arguments = getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        arguments.putBoolean(this.H, true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col3", "infrd", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            InterfaceC19288210Rh interfaceC19288210Rh = data.LJIJI;
            Intrinsics.checkNotNull(interfaceC19288210Rh);
            this.B = interfaceC19288210Rh;
            if (C018S.LIZ) {
                this.w = true;
            } else {
                this.w = data.LJ;
            }
            this.d = data.LIZLLL;
            this.c = data.LJ;
        }
        String str2 = data.LJIIL;
        if (str2 == null) {
            str = data.LJIILIIL;
            if (str == null) {
                str = "";
            }
        } else {
            str = str2;
        }
        this.P = str2;
        this.e = str;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        FpsRecyclerView fpsRecyclerView;
        View viewLIZ;
        String strLIZJ;
        RecyclerView.ItemAnimator itemAnimator;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a99, this.L);
        if (viewLJII == null) {
            return null;
        }
        ViewTreeLifecycleOwner.LIZ(viewLJII, this);
        this.o = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.ihw);
        this.f4742m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.u0h);
        this.D = DmtStatusView.Builder.createDefaultBuilder(getContext());
        RecyclerView recyclerView = this.o;
        if (recyclerView instanceof FpsRecyclerView) {
            fpsRecyclerView = (FpsRecyclerView) recyclerView;
        } else {
            fpsRecyclerView = null;
        }
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setLabel("profile_list");
        }
        RecyclerView recyclerView2 = this.o;
        if (recyclerView2 != null && (itemAnimator = recyclerView2.getItemAnimator()) != null) {
            itemAnimator.setAddDuration(0L);
        }
        this.l = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.uje);
        this.n = (ProfileSerialGradientView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.u0g);
        this.V0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id._4sm_res_0x7f0ac798);
        Context context = getContext();
        if (context != null) {
            this.D = DmtStatusView.Builder.createDefaultBuilder(getContext());
            if (ProfileNetworkErrorUIOptExp.LIZ()) {
                int i = C0XZV.LIZ;
                viewLIZ = C0XZV.LIZLLL(context, new ACListenerS50S0100000_13(this, 231));
            } else {
                C2261691DXo.LIZ.getClass();
                viewLIZ = C2261691DXo.LIZ(context, R.string.__res_0x7f115413);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS41S0100000_3(this, 396));
            }
            DmtStatusView.Builder builder = this.D;
            if (builder != null) {
                builder.setErrorView(viewLIZ);
            }
            try {
                if (ProfileEmptyStatusUIOptExp.LIZ()) {
                    User user = this.f11863t;
                    if (user == null) {
                        C10P5 c10p5 = this.s;
                        if (c10p5 != null) {
                            user = c10p5.LIZIZ;
                        } else {
                            user = null;
                        }
                    }
                    if (!this.L) {
                        strLIZJ = C19294910Tw.LIZJ(user, false, false);
                    } else {
                        strLIZJ = "";
                    }
                    DmtStatusView.Builder builder2 = this.D;
                    if (builder2 != null) {
                        int i2 = C0XZV.LIZ;
                        String string = context.getString(R.string.__res_0x7f116dc0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZJ);
                        sb.append(context.getString(R.string.__res_0x7f116dbd));
                        builder2.LIZJ(C0XZV.LIZ(context, string, StringBuilderCache.release(sb), 0, false), new ViewGroup.LayoutParams(-1, -2));
                    }
                } else {
                    View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d2a3a, (ViewGroup) null);
                    DmtStatusView.Builder builder3 = this.D;
                    if (builder3 != null) {
                        builder3.setEmptyView(viewInflate);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col3", "sesta", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setEmptyView exception e=");
                sb2.append(e);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
            DmtStatusView dmtStatusView = this.l;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                DmtStatusView dmtStatusView2 = this.l;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.setBuilder(this.D);
                }
            }
        }
        RecyclerView recyclerView3 = this.o;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS34S0100000_48(this, 4));
        }
        C2244751Cmk c2244751Cmk = this.f11862Y;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_CREATE_VIEW, bundle, null);
        }
        return viewLJII;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Type inference failed for: r0v99, types: [T, kotlin.Unit] */
    @Override // X.AbstractC2262411Da8, X.InterfaceC1477705jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r19, com.ss.android.ugc.aweme.feed.model.Aweme r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment.onClick(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
        C2261681DXn c2261681DXn;
        if (this.x1 && (c2261681DXn = this.f11861X) != null) {
            c2261681DXn.LLLZL();
        }
    }
}
