package com.ss.android.ugc.aweme.profile.tab3.core;

import X.AbstractC1328450kZ6;
import X.AbstractC2244771Cmm;
import X.AbstractC2262411Da8;
import X.C012Y;
import X.C01AV;
import X.C039L;
import X.C098S;
import X.C0G2M;
import X.C0LQ7;
import X.C0LQ8;
import X.C0LQ9;
import X.C0LQE;
import X.C0LQF;
import X.C0LQG;
import X.C0M4D;
import X.C0XZ2;
import X.C10N4;
import X.C10OS;
import X.C10P5;
import X.C10QY;
import X.C10TZ;
import X.C10UV;
import X.C10Z4;
import X.C1289590jYQ;
import X.C1289670jYY;
import X.C1296580jjh;
import X.C1296850jk8;
import X.C1332540kfh;
import X.C1332570kfk;
import X.C1352070lBC;
import X.C14HE;
import X.C19275810Mn;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19291410Sn;
import X.C19893212lj;
import X.C1BGH;
import X.C1DZ7;
import X.C1DZL;
import X.C1DZW;
import X.C215400lZ;
import X.C21629419e5;
import X.C21629519e6;
import X.C21635919f8;
import X.C2244751Cmk;
import X.C2261671DXm;
import X.C2261691DXo;
import X.C2261911DYk;
import X.C2262231DZq;
import X.C2263011Db6;
import X.C2263411Dbk;
import X.C2263921DcZ;
import X.C411360Fxr;
import X.C411660FyL;
import X.C411790FyY;
import X.C464000I1j;
import X.C511460Juv;
import X.C547110LRa;
import X.C547370LSa;
import X.C565660M0j;
import X.C712250Rq0;
import X.C879430YVe;
import X.C920003bv;
import X.InterfaceC1512505pI;
import X.InterfaceC19450710wY;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263071DbC;
import X.InterfaceC2263161DbL;
import X.InterfaceC2263181DbN;
import X.InterfaceC2263621Dc5;
import X.InterfaceC2263781DcL;
import X.InterfaceC2263791DcM;
import X.InterfaceC561830Lty;
import Y.ASListenerS4S0110000_48;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.experiment.ProfileFavTabMyCompsOptExp;
import com.ss.android.ugc.aweme.experiment.ProfileFavTabUserCompsOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileBugMonitorSettings;
import com.ss.android.ugc.aweme.profile.experiment.ProfileItemShowOptSettings;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxAwemeClickComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonActionComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonMonitorComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonStatusComponent;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FireFoxAwemeListFragment extends AbstractC2262411Da8 implements C10OS, InterfaceC1512505pI, C10N4, IProfileSubTabVisibleListener {
    public C10UV A;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11880J;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public C2261671DXm f11881t;
    public C2244751Cmk w;
    public InterfaceC2262671DaY x;
    public C1332540kfh y;
    public C1296850jk8 z;
    public final C2263011Db6 q = new C2263011Db6();
    public int u = -1;
    public int v = -1;
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(598));
    public final Lazy D = LazyKt__LazyJVMKt.lazy((FireFoxAwemeListFragment$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FireFoxAwemeListFragment$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public int E = -1;
    public int F = -1;
    public final Lazy G = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 474));
    public final Lazy K = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 619));
    public boolean L = true;
    public final Lazy M = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 475));

    @Override // X.AbstractC2262411Da8
    public final void HV(boolean z) {
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab3/core/FireFoxAwemeListFragment";
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FireFoxAwemeListFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void yf() {
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return this.o;
    }

    @Override // X.C10N4
    public final int LJJJ() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null) {
            return interfaceC2262671DaY.LJJJ();
        }
        return 0;
    }

    public final InterfaceC2263071DbC MV() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY instanceof InterfaceC2263071DbC) {
            return (InterfaceC2263071DbC) interfaceC2262671DaY;
        }
        return null;
    }

    public final InterfaceC2263161DbL NV() {
        return (InterfaceC2263161DbL) this.M.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_DESTROY_VIEW, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_PAUSE, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_START, null, null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_STOP, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final void preload() {
        if (OV()) {
            return;
        }
        loadMore();
    }

    public final boolean JV() {
        Boolean boolValueOf = Boolean.valueOf(this.I);
        Boolean boolValueOf2 = Boolean.valueOf(this.q.LJFF);
        if (OV()) {
            boolValueOf = boolValueOf2;
        }
        return boolValueOf.booleanValue();
    }

    public final boolean KV() {
        Boolean boolValueOf = Boolean.valueOf(this.H);
        Boolean boolValueOf2 = Boolean.valueOf(this.q.LJ);
        if (OV()) {
            boolValueOf = boolValueOf2;
        }
        return boolValueOf.booleanValue();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void Mr() {
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.ON_PARENT_DESTROY_VIEW, null, null);
                return;
            }
            return;
        }
        gz0();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void cN() {
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.ON_PARENT_STOP, null, null);
                return;
            }
            return;
        }
        gz0();
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final boolean hasMore() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_RESUME, null, null);
        }
        if (OV()) {
            return;
        }
        SD0("onResume");
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadEmpty() {
        if (OV()) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.showEmptyView();
        }
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_EMPTY, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreLoading() {
        C2244751Cmk c2244751Cmk;
        if (!OV() && isViewValid() && this.f11881t != null && (c2244751Cmk = this.w) != null) {
            c2244751Cmk.LIZ(TabPageState.SHOW_LOAD_MORE_LOADING, null, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.C10S6
    public final boolean tryRefreshList() {
        if (OV()) {
            return NV().tryRefreshList();
        }
        if (!isViewValid()) {
            return false;
        }
        refreshData();
        return true;
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        if (OV()) {
            C2263011Db6 c2263011Db6 = this.q;
            if (c2263011Db6.LJII.LIZJ && !c2263011Db6.LJ && !c2263011Db6.LJFF) {
                return true;
            }
            return false;
        }
        if (this.L && !KV() && !JV()) {
            return true;
        }
        return false;
    }

    public final boolean OV() {
        if ((!this.g || ((Number) ProfileFavTabMyCompsOptExp.LIZ.getValue()).intValue() != 1) && (this.g || ((Number) ProfileFavTabUserCompsOptExp.LIZ.getValue()).intValue() != 1)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        if (OV()) {
            NV().LJIILLIIL();
            return;
        }
        if (this.g || !isViewValid()) {
            return;
        }
        if (!JV() && !KV()) {
            Boolean boolValueOf = Boolean.valueOf(this.f11880J);
            Boolean boolValueOf2 = Boolean.valueOf(this.q.LJI);
            if (OV()) {
                boolValueOf = boolValueOf2;
            }
            if (!boolValueOf.booleanValue()) {
                refreshData();
                return;
            }
            return;
        }
        showLoadEmpty();
    }

    public final void PV() {
        long j;
        int iLJJJIL;
        C0LQF c0lqf;
        String strLJJJJLL;
        C0LQG c0lqgLJJJJJL;
        if (!C01AV.LIZ) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            j = c0lqgLJJJJJL.LJFF;
        } else {
            j = -1;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.x;
        if (interfaceC2262671DaY2 != null) {
            iLJJJIL = interfaceC2262671DaY2.LJJJIL();
        } else {
            iLJJJIL = -1;
        }
        C565660M0j c565660M0jQq = qq();
        if (c565660M0jQq != null && (c0lqf = (C0LQF) c565660M0jQq.LIZIZ(C0LQF.class)) != null) {
            TriggerType triggerType = TriggerType.FAV_REQUEST;
            InterfaceC2262671DaY interfaceC2262671DaY3 = this.x;
            if (interfaceC2262671DaY3 != null) {
                strLJJJJLL = interfaceC2262671DaY3.LJJJJLL();
            } else {
                strLJJJJLL = null;
            }
            c0lqf.oi0(new C547110LRa(triggerType, new C547370LSa(strLJJJJLL, j, iLJJJIL)));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1512505pI
    public final void loadMore() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        boolean z;
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            if (!c0lqgLJJJJJL.LIZIZ && !c0lqgLJJJJJL.LIZJ) {
                z = false;
            } else {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.x;
        if (interfaceC2262671DaY2 != null) {
            interfaceC2262671DaY2.LJJJJZI();
        }
        showLoadMoreLoading();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0LQ8(CoroutineExceptionHandler.Key, this)), null, new FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2(this, null), 2, null);
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        RecyclerView recyclerView;
        super.onDestroy();
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.ON_DESTROY, null, null);
                return;
            }
            return;
        }
        if (C012Y.LIZ && (recyclerView = this.o) != null) {
            C21635919f8.LIZ.remove(Integer.valueOf(recyclerView.hashCode()));
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.onDestroy();
        }
        this.x = null;
        InterfaceC19450710wY interfaceC19450710wY = (InterfaceC19450710wY) this.C.getValue();
        if (interfaceC19450710wY != null) {
            interfaceC19450710wY.clear();
        }
        C2244751Cmk c2244751Cmk2 = this.w;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_DESTROY, null, null);
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.D.getValue(), null);
    }

    public final void refreshData() {
        String str = this.h;
        if (str != null && str.length() != 0) {
            InterfaceC2262671DaY interfaceC2262671DaY = this.x;
            if (interfaceC2262671DaY != null) {
                interfaceC2262671DaY.showLoading();
            }
            if (!NetworkStateManager.getInstance().LIZ()) {
                PandaLog.LIZLLL("FireFoxAwemeListFrag", "refreshData() Fav Tab show net error toast.");
                if (!ProfileNetworkErrorUIOptExp.LIZ()) {
                    DmtToast.makeNegativeToast(getActivity(), R.string.network_unavailable).show();
                }
                RecyclerView recyclerView = this.o;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Lf2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.showLoadError(new RuntimeException("network is not available"));
                        }
                    });
                }
                this.L = true;
                return;
            }
            this.L = false;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0LQ9(CoroutineExceptionHandler.Key, this)), null, new FireFoxAwemeListFragment$doRealRefreshRequestOpt$2(this, null), 2, null);
        }
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        boolean z;
        boolean z2;
        C19291410Sn c19291410SnLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData(), type is ");
        sb.append(LJJJ());
        sb.append(", fireFoxAdapter null is ");
        if (this.f11881t == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1DZ7.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clearData(), type is ");
        sb2.append(LJJJ());
        sb2.append(", fireFoxAdapter null is ");
        if (this.f11881t == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        PandaLog.LIZLLL("FireFoxAwemeListFrag", StringBuilderCache.release(sb2));
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.CLEAR_DATA, null, null);
                return;
            }
            return;
        }
        if (this.f11881t == null) {
            return;
        }
        gz0();
        C2261671DXm c2261671DXm = this.f11881t;
        if (c2261671DXm != null) {
            c2261671DXm.resetLoadMoreState();
        }
        C2261671DXm c2261671DXm2 = this.f11881t;
        if (c2261671DXm2 != null) {
            c2261671DXm2.clearData();
        }
        this.L = true;
        int iLJJJ = LJJJ();
        if (!OV() && !this.g && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(this)) != null) {
            c19291410SnLIZLLL.y4(iLJJJ, false);
        }
        RecyclerView recyclerView = this.o;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(-1);
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.clearData();
        }
        C2244751Cmk c2244751Cmk2 = this.w;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.CLEAR_DATA, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gz0() {
        /*
            r8 = this;
            int r0 = r8.u
            if (r0 < 0) goto Lbb
            X.1Dag r1 = new X.1Dag
            r1.<init>()
            int r0 = r8.LJJJ()
            r1.LIZ = r0
            int r0 = r8.u
            r1.LJI = r0
            int r0 = r8.v
            r4 = 0
            if (r0 > 0) goto L20
            X.1DXm r0 = r8.f11881t
            if (r0 == 0) goto Le2
            int r0 = r0.LLZ()
        L20:
            r1.LJII = r0
            r1.LJIIIIZZ = r4
            X.10i8 r1 = r1.LIZ()
            boolean r0 = r8.g
            X.10i6 r0 = X.C19293210Tf.LIZ(r8, r0)
            r0.LJIIJ(r1)
            X.1DaY r0 = r8.x
            r7 = 0
            if (r0 == 0) goto Lde
            X.1Dae r6 = r0.LJJJJ()
            if (r6 == 0) goto Ldf
            X.1DXm r0 = r6.getAdapter()
            if (r0 == 0) goto Ldf
            java.util.List<T> r0 = r0.mItems
            if (r0 == 0) goto Ldf
            int r5 = r0.size()
        L4a:
            X.1DaY r1 = r8.x
            boolean r0 = r1 instanceof X.InterfaceC2263121DbH
            if (r0 == 0) goto Ldb
            X.1DbH r1 = (X.InterfaceC2263121DbH) r1
            if (r1 == 0) goto Ldb
            int r0 = r1.LJII()
        L58:
            int r5 = r5 + r0
            if (r6 == 0) goto Ld9
            com.ss.android.ugc.aweme.profile.model.User r2 = r6.getUser()
        L5f:
            int r1 = r8.LJJJ()
            r0 = 2
            if (r1 != r0) goto L6c
            if (r2 == 0) goto L6c
            int r4 = r2.getFavoritingCount()
        L6c:
            X.1DXo r1 = X.C2261691DXo.LIZ
            int r0 = r8.LJJJ()
            r1.getClass()
            java.lang.String r3 = X.C2261691DXo.LJIIJ(r0)
            boolean r0 = r8.hasMore()
            if (r0 != 0) goto Lbe
            X.1DaY r0 = r8.x
            if (r0 == 0) goto Lbc
            X.0LQG r0 = r0.LJJJJJL()
            if (r0 == 0) goto Lbc
            boolean r0 = r0.LJ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L8f:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 != 0) goto Lbe
            X.10RI r2 = X.C10RI.LIZ
            if (r6 == 0) goto La1
            boolean r0 = r6.isMyProfile()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        La1:
            boolean r1 = X.C098S.LIZIZ(r7)
            r2.getClass()
            java.lang.String r0 = "finish_load_more"
            X.C10RI.LJJIIZ(r3, r0, r4, r5, r1)
        Lad:
            X.1DXm r0 = r8.f11881t
            if (r0 == 0) goto Lb8
            X.1DYJ r0 = r0.f4725Y
            if (r0 == 0) goto Lb8
            r0.LIZIZ()
        Lb8:
            r0 = -1
            r8.u = r0
        Lbb:
            return
        Lbc:
            r0 = r7
            goto L8f
        Lbe:
            if (r5 <= r4) goto Lad
            X.10RI r2 = X.C10RI.LIZ
            if (r6 == 0) goto Lcc
            boolean r0 = r6.isMyProfile()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        Lcc:
            boolean r1 = X.C098S.LIZIZ(r7)
            r2.getClass()
            java.lang.String r0 = "during_load_more"
            X.C10RI.LJJIIZ(r3, r0, r4, r5, r1)
            goto Lad
        Ld9:
            r2 = r7
            goto L5f
        Ldb:
            r0 = 0
            goto L58
        Lde:
            r6 = r7
        Ldf:
            r5 = 0
            goto L4a
        Le2:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment.gz0():void");
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1334200kiN
    @Deprecated(message = "see FireFoxListViewComponent")
    public final void loadMore(int i) {
        if (OV()) {
            return;
        }
        loadMore();
    }

    @Override // X.AbstractC19287710Rc
    public final void EV(boolean z) {
        if (OV()) {
            NV().LIZJ(z);
        } else {
            if (JV() == z) {
                return;
            }
            this.I = z;
            this.q.LJFF = z;
            showLoadEmpty();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void FV(boolean z) {
        if (OV()) {
            NV().LIZIZ(z);
        } else {
            if (KV() == z) {
                return;
            }
            this.H = z;
            this.q.LJ = z;
            showLoadEmpty();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void GV(boolean z) {
        if (OV()) {
            NV().LIZ(z);
        } else {
            this.f11880J = z;
            this.q.LJI = z;
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        C2244751Cmk c2244751Cmk;
        if (!OV() && (c2244751Cmk = this.w) != null) {
            c2244751Cmk.LIZ(TabPageState.ON_VIEW_ATTACHED_TO_WINDOW, null, new C0G2M(viewHolder));
        }
    }

    @Override // X.InterfaceC19280410Oh
    public final void LJIJJ(Aweme aweme) {
        if (OV()) {
            NV().LJIJJ(aweme);
            return;
        }
        C2261671DXm c2261671DXm = this.f11881t;
        if (c2261671DXm != null) {
            c2261671DXm.N = aweme;
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        super.W(user);
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.LOAD_FULL_USER, null, new C411360Fxr(user));
                return;
            }
            return;
        }
        SD0("loadFullUser");
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void i1(boolean z) {
        if (OV()) {
            NV().LIZLLL();
        } else {
            gz0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.HIDDEN_CHANGED, null, new C1DZW(Boolean.valueOf(z)));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadError(Exception exc) {
        if (OV()) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null) {
            interfaceC2262671DaY.showErrorView();
        }
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_ERROR, null, new C039L(exc));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        int iLLZ;
        if (OV()) {
            return;
        }
        if (!z) {
            C2261671DXm c2261671DXm = this.f11881t;
            if (c2261671DXm != null) {
                c2261671DXm.o = null;
                c2261671DXm.setShowFooter(true);
            }
            C2261671DXm c2261671DXm2 = this.f11881t;
            if (c2261671DXm2 != null) {
                c2261671DXm2.LLLLLLLLLL();
            }
        } else {
            C2261671DXm c2261671DXm3 = this.f11881t;
            if (c2261671DXm3 != null) {
                c2261671DXm3.o = this;
            }
        }
        C2261671DXm c2261671DXm4 = this.f11881t;
        if (c2261671DXm4 != null) {
            iLLZ = c2261671DXm4.LLZ();
        } else {
            iLLZ = 0;
        }
        this.v = iLLZ;
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.HANDLE_HAS_MORE, null, new C411790FyY(z));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemDeleted(int i) {
        C2261671DXm c2261671DXm;
        if (OV() || !isViewValid() || (c2261671DXm = this.f11881t) == null) {
            return;
        }
        if (i > c2261671DXm.getItemCount() && i != 0) {
            return;
        }
        c2261671DXm.notifyItemRemoved(i);
        if (c2261671DXm.getBasicItemCount() == 0) {
            showLoadEmpty();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        boolean userVisibleHint = getUserVisibleHint();
        super.setUserVisibleHint(z);
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.USER_VISIBLE_HINT, null, new C19275810Mn(Boolean.valueOf(z), Boolean.valueOf(userVisibleHint)));
                return;
            }
            return;
        }
        if (z) {
            SD0("setUserVisibleHint");
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (OV() || !isViewValid()) {
            return;
        }
        C2261671DXm c2261671DXm = this.f11881t;
        if (c2261671DXm != null) {
            c2261671DXm.getItemCount();
        }
        C2261671DXm c2261671DXm2 = this.f11881t;
        if (c2261671DXm2 != null) {
            c2261671DXm2.LLLLLLZZ();
        }
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_SHOW_LOAD_MORE_ERROR, null, new C039L(exc));
        }
    }

    public final void SD0(String str) {
        String strLJJJJLL;
        User user;
        User user2;
        if (!ProfileBugMonitorSettings.LIZ()) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        String uid = null;
        if (interfaceC2262671DaY != null) {
            strLJJJJLL = interfaceC2262671DaY.LJJJJLL();
        } else {
            strLJJJJLL = null;
        }
        if (this.g) {
            C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(this);
            if (c19290610SfLIZJ != null && (user2 = c19290610SfLIZJ.LJIIIIZZ) != null) {
                uid = user2.getUid();
            }
        } else {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this);
            if (c19290610SfLIZ != null && (user = c19290610SfLIZ.LJIIIIZZ) != null) {
                uid = user.getUid();
            }
        }
        final C2263411Dbk c2263411Dbk = new C2263411Dbk(uid, strLJJJJLL, str, this.g, LJJJ());
        ((Handler) this.D.getValue()).postDelayed(new Runnable() { // from class: X.1Dbm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2263401Dbj.LIZ(c2263411Dbk);
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        List<AbsTabComponent> listLJJJJLI;
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.z = C1296580jjh.LIZ(fragmentActivityRequireActivity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("uid");
            arguments.getString("sec_user_id");
        }
        AbstractC2244771Cmm abstractC2244771Cmm = new AbstractC2244771Cmm() { // from class: X.1Cmp
            @Override // X.AbstractC2244771Cmm
            public final void LIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        };
        if (OV()) {
            FireFoxListRvComponent fireFoxListRvComponent = new FireFoxListRvComponent();
            AbstractC2244771Cmm.LIZIZ(InterfaceC2262541DaL.class, fireFoxListRvComponent, this);
            abstractC2244771Cmm.LIZJ(fireFoxListRvComponent);
        } else {
            FireFoxListComponent fireFoxListComponent = new FireFoxListComponent();
            AbstractC2244771Cmm.LIZIZ(InterfaceC2263791DcM.class, fireFoxListComponent, this);
            abstractC2244771Cmm.LIZJ(fireFoxListComponent);
        }
        FireFoxHeaderComponent fireFoxHeaderComponent = new FireFoxHeaderComponent();
        AbstractC2244771Cmm.LIZIZ(InterfaceC2263781DcL.class, fireFoxHeaderComponent, this);
        abstractC2244771Cmm.LIZJ(fireFoxHeaderComponent);
        FireFoxEmptyComponent fireFoxEmptyComponent = new FireFoxEmptyComponent();
        AbstractC2244771Cmm.LIZIZ(InterfaceC561830Lty.class, fireFoxEmptyComponent, this);
        abstractC2244771Cmm.LIZJ(fireFoxEmptyComponent);
        if (OV()) {
            abstractC2244771Cmm.LIZJ(new FireFoxAwemeClickComponent());
            FireFoxCommonActionComponent fireFoxCommonActionComponent = new FireFoxCommonActionComponent();
            AbstractC2244771Cmm.LIZIZ(InterfaceC2262881Dat.class, fireFoxCommonActionComponent, this);
            abstractC2244771Cmm.LIZJ(fireFoxCommonActionComponent);
            FireFoxCommonDataComponent fireFoxCommonDataComponent = new FireFoxCommonDataComponent();
            AbstractC2244771Cmm.LIZIZ(C0LQE.class, fireFoxCommonDataComponent, this);
            abstractC2244771Cmm.LIZJ(fireFoxCommonDataComponent);
            FireFoxCommonMonitorComponent fireFoxCommonMonitorComponent = new FireFoxCommonMonitorComponent();
            AbstractC2244771Cmm.LIZIZ(InterfaceC2263621Dc5.class, fireFoxCommonMonitorComponent, this);
            abstractC2244771Cmm.LIZJ(fireFoxCommonMonitorComponent);
            FireFoxCommonStatusComponent fireFoxCommonStatusComponent = new FireFoxCommonStatusComponent();
            AbstractC2244771Cmm.LIZIZ(InterfaceC2263181DbN.class, fireFoxCommonStatusComponent, this);
            abstractC2244771Cmm.LIZJ(fireFoxCommonStatusComponent);
        }
        FireFoxSLOComponent fireFoxSLOComponent = new FireFoxSLOComponent();
        AbstractC2244771Cmm.LIZIZ(C0LQ7.class, fireFoxSLOComponent, this);
        abstractC2244771Cmm.LIZJ(fireFoxSLOComponent);
        if (((C1DZL) ProfileItemShowOptSettings.LIZIZ.getValue()).LIZIZ()) {
            abstractC2244771Cmm.LIZJ(new FireFoxScrollRecorderComponent());
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null && (listLJJJJLI = interfaceC2262671DaY.LJJJJLI(this)) != null) {
            Iterator<T> it = listLJJJJLI.iterator();
            while (it.hasNext()) {
                abstractC2244771Cmm.LIZJ((AbsTabComponent) it.next());
            }
        }
        C2244751Cmk c2244751Cmk = new C2244751Cmk(abstractC2244771Cmm);
        this.w = c2244751Cmk;
        c2244751Cmk.LIZJ(this, this, this.x);
        C2244751Cmk c2244751Cmk2 = this.w;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_CREATE, bundle, null);
        }
    }

    @Deprecated(message = "see EventBusComponent")
    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        List<T> list;
        int iLJIJ;
        C0M4D c0m4d;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if ((i != 2 && i != 21) || !isViewValid()) {
            return;
        }
        int i2 = -1;
        int i3 = 0;
        if (i != 2) {
            if (i == 21) {
                Object obj = event.LIZIZ;
                if (obj instanceof Aweme) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                    Aweme aweme = (Aweme) obj;
                    if (LJJJ() != event.LJI) {
                        return;
                    }
                    C2261671DXm c2261671DXm = this.f11881t;
                    if (c2261671DXm != null) {
                        iLJIJ = c2261671DXm.LJIJ(aweme.getAid());
                    } else {
                        iLJIJ = 0;
                    }
                    RecyclerView recyclerView = this.o;
                    if (recyclerView != null && iLJIJ != -1 && (recyclerView.getLayoutManager() instanceof C0M4D)) {
                        C2261691DXo.LIZ.getClass();
                        if (C2261691DXo.LJIILLIIL(recyclerView, iLJIJ)) {
                            EventBusWrapper.post(new C10QY(this.g));
                            Object layoutManager = recyclerView.getLayoutManager();
                            if ((layoutManager instanceof C0M4D) && (c0m4d = (C0M4D) layoutManager) != null) {
                                c0m4d.scrollToPositionWithOffset(iLJIJ, 0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!this.g) {
            return;
        }
        Object obj2 = event.LIZIZ;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        if (isViewValid() && !TextUtils.isEmpty(str)) {
            Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str);
            C2261671DXm c2261671DXm2 = this.f11881t;
            if (c2261671DXm2 != null && (list = c2261671DXm2.mItems) != 0) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), awemeLJIIJJI.getAid())) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                onItemDeleted(i2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        InterfaceC19450710wY interfaceC19450710wY;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        C2262231DZq c2262231DZq = new C2262231DZq(isViewValid(), z);
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_VISIBLE_CHANGE, null, c2262231DZq);
        }
        if (!OV() && (interfaceC19450710wY = (InterfaceC19450710wY) this.C.getValue()) != null) {
            interfaceC19450710wY.LJ(z);
        }
    }

    public final void IV(int i, boolean z) {
        if (i > 0 && i != this.F && IPadMultiScreenDelegate.INSTANCE.LJI(this)) {
            this.F = i;
            this.E = UnitUtils.px2dp(i);
            IPadUIService.LIZ.getInstance().LJIJ(this.o, z, Integer.valueOf(this.E));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj
    public final void onItemInserted(List<Aweme> list, int i) {
        if (OV() || !isViewValid() || CollectionUtils.isEmpty(list)) {
            return;
        }
        C2261671DXm c2261671DXm = this.f11881t;
        if (c2261671DXm != null && c2261671DXm.LLZ() == 0) {
            C2261671DXm c2261671DXm2 = this.f11881t;
            if (c2261671DXm2 != null) {
                c2261671DXm2.setData(list);
                return;
            }
            return;
        }
        C2261671DXm c2261671DXm3 = this.f11881t;
        if (c2261671DXm3 != null) {
            c2261671DXm3.notifyItemInserted(i);
        }
        RecyclerView recyclerView = this.o;
        if (recyclerView == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DZn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2 = this.a.o;
                if (recyclerView2 != null) {
                    recyclerView2.scrollToPosition(0);
                }
                C1332540kfh c1332540kfh = this.a.y;
                if (c1332540kfh != null) {
                    c1332540kfh.LIZ(false, false);
                }
            }
        });
    }

    @Override // X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (OV()) {
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.ON_VIEW_CREATED, bundle, null);
                return;
            }
            return;
        }
        if (this.g || this.c) {
            refreshData();
        }
        C2244751Cmk c2244751Cmk2 = this.w;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_VIEW_CREATED, bundle, null);
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String authorUid;
        String secAuthorUid;
        super.updateAweme(aweme, z);
        Aweme aweme2 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            authorUid = null;
            secAuthorUid = null;
        }
        this.h = authorUid;
        this.j = secAuthorUid;
        EV(false);
        FV(false);
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this);
        if (c19291410SnLIZLLL != null) {
            C10TZ c10tz = c19291410SnLIZLLL.a;
            c10tz.getClass();
            PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tz.LIZLLL(PandaProfileUserPager.class);
            if (pandaProfileUserPager != null) {
                aweme2 = pandaProfileUserPager.j;
            }
        }
        LJIJJ(aweme2);
    }

    public final void RV(Throwable th, boolean z) {
        long j;
        Boolean boolValueOf;
        String strLJJJJLL;
        int size;
        C0LQF c0lqf;
        AbstractC1328450kZ6 adapter;
        List<T> list;
        C0LQG c0lqgLJJJJJL;
        C0LQG c0lqgLJJJJJL2;
        if (!C01AV.LIZ) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL2 = interfaceC2262671DaY.LJJJJJL()) != null) {
            j = c0lqgLJJJJJL2.LJFF;
        } else {
            j = -1;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.x;
        if (interfaceC2262671DaY2 != null && (c0lqgLJJJJJL = interfaceC2262671DaY2.LJJJJJL()) != null) {
            boolValueOf = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
        } else {
            boolValueOf = null;
        }
        InterfaceC2262671DaY interfaceC2262671DaY3 = this.x;
        if (interfaceC2262671DaY3 == null || (strLJJJJLL = interfaceC2262671DaY3.LJJJJLL()) == null) {
            strLJJJJLL = "";
        }
        InterfaceC2262671DaY interfaceC2262671DaY4 = this.x;
        if (interfaceC2262671DaY4 != null && (adapter = interfaceC2262671DaY4.getAdapter()) != null && (list = adapter.mItems) != 0) {
            size = list.size();
        } else {
            size = -1;
        }
        C565660M0j c565660M0jQq = qq();
        if (c565660M0jQq != null && (c0lqf = (C0LQF) c565660M0jQq.LIZIZ(C0LQF.class)) != null) {
            c0lqf.oi0(new C547110LRa(TriggerType.FAV_RESPONSE, new C2263921DcZ(z, j, boolValueOf, size, strLJJJJLL, th)));
        }
    }

    @Override // X.AbstractC2262411Da8, X.InterfaceC2262781Daj, X.C0XH9
    @Deprecated(message = "see FireFoxCommonActionComponent")
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C0LQG c0lqgLJJJJJL;
        Boolean boolValueOf3;
        C2261671DXm c2261671DXm;
        C0LQG c0lqgLJJJJJL2;
        if (OV()) {
            return;
        }
        if (list != null) {
            boolValueOf = Boolean.valueOf(!list.isEmpty());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C2261671DXm c2261671DXm2 = this.f11881t;
            if (c2261671DXm2 != null) {
                c2261671DXm2.resetLoadMoreState();
            }
            C2261671DXm c2261671DXm3 = this.f11881t;
            if (c2261671DXm3 != null) {
                c2261671DXm3.V = true;
                if (!z || !c2261671DXm3.M) {
                    c2261671DXm3.M = z;
                } else {
                    c2261671DXm3.M = z;
                }
                c2261671DXm3.setData(list);
            }
        } else {
            InterfaceC2262671DaY interfaceC2262671DaY = this.x;
            if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
                boolValueOf2 = Boolean.valueOf(c0lqgLJJJJJL.LIZLLL);
            } else {
                boolValueOf2 = null;
            }
            if (C098S.LIZIZ(boolValueOf2)) {
                loadMore();
            }
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.x;
        if (interfaceC2262671DaY2 != null && (c0lqgLJJJJJL2 = interfaceC2262671DaY2.LJJJJJL()) != null) {
            boolValueOf3 = Boolean.valueOf(c0lqgLJJJJJL2.LIZLLL);
        } else {
            boolValueOf3 = null;
        }
        handleHasMore(C098S.LIZIZ(boolValueOf3));
        if (C712250Rq0.LIZLLL(getActivity()) && (c2261671DXm = this.f11881t) != null) {
            c2261671DXm.setShowFooter(true);
        }
        C411660FyL c411660FyL = new C411660FyL(list, this.g);
        C2244751Cmk c2244751Cmk = this.w;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_REFRESH_RESULT, null, c411660FyL);
        }
        SD0("onRefreshResult");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1DZm] */
    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        C10UV c10uv;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        Object obj = data.LJIJ;
        C10UV c10uv2 = null;
        if (obj instanceof C10UV) {
            c10uv = (C10UV) obj;
        } else {
            c10uv = null;
        }
        this.A = c10uv;
        this.c = data.LJ;
        if (data.LIZ) {
            if (!TextUtils.isEmpty(data.LJIIJJI) && C215400lZ.LIZ) {
                this.e = data.LJIIJJI;
            }
            if (!TextUtils.isEmpty(data.LIZLLL) && C215400lZ.LIZ) {
                this.d = data.LIZLLL;
            }
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.x;
        if (interfaceC2262671DaY != 0) {
            interfaceC2262671DaY.LJJJJIZL(new InterfaceC2262731Dae(this) { // from class: X.1DZm
                public final FireFoxAwemeListFragment LIZ;

                @Override // X.InterfaceC2262731Dae
                public final FireFoxAwemeListFragment getFragment() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC2262731Dae
                public final boolean LIZIZ() {
                    return this.LIZ.OV();
                }

                @Override // X.InterfaceC2262731Dae
                public final String LIZJ() {
                    return this.LIZ.h;
                }

                @Override // X.InterfaceC2262731Dae
                public final String LJ() {
                    return this.LIZ.j;
                }

                @Override // X.InterfaceC2262731Dae
                public final Context getContext() {
                    return this.LIZ.getContext();
                }

                @Override // X.InterfaceC2262731Dae
                public final boolean isMyProfile() {
                    return this.LIZ.g;
                }

                @Override // X.InterfaceC2262731Dae
                public final boolean isViewValid() {
                    return this.LIZ.isViewValid();
                }

                @Override // X.InterfaceC2262731Dae
                public final C2261671DXm getAdapter() {
                    if (LIZIZ()) {
                        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZ(InterfaceC2262541DaL.class);
                        if (interfaceC2262541DaL != null) {
                            return interfaceC2262541DaL.getAdapter();
                        }
                        return null;
                    }
                    return this.LIZ.f11881t;
                }

                @Override // X.InterfaceC2262731Dae
                public final RecyclerView getRecyclerView() {
                    if (LIZIZ()) {
                        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZ(InterfaceC2262541DaL.class);
                        if (interfaceC2262541DaL != null) {
                            return interfaceC2262541DaL.LJIJI();
                        }
                        return null;
                    }
                    return this.LIZ.o;
                }

                @Override // X.InterfaceC2262731Dae
                public final User getUser() {
                    FireFoxAwemeListFragment fireFoxAwemeListFragment = this.LIZ;
                    if (fireFoxAwemeListFragment.g) {
                        C19290610Sf c19290610SfLIZJ = C19287610Rb.LIZJ(fireFoxAwemeListFragment);
                        if (c19290610SfLIZJ != null) {
                            return c19290610SfLIZJ.LJIIIIZZ;
                        }
                        return null;
                    }
                    C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(fireFoxAwemeListFragment);
                    if (c19290610SfLIZ != null) {
                        return c19290610SfLIZ.LJIIIIZZ;
                    }
                    return null;
                }

                @Override // X.InterfaceC2262731Dae
                public final <T extends IAbility> T LIZ(Class<T> cls) {
                    return (T) this.LIZ.uV(cls);
                }

                {
                    Intrinsics.checkNotNullParameter(this, "fireFoxAwemeListFragment");
                    this.LIZ = this;
                }

                @Override // X.InterfaceC2262731Dae
                public final Fragment LIZLLL(Fragment fragment) {
                    if (fragment == null) {
                        return null;
                    }
                    if (!(fragment instanceof BasePandaFragment)) {
                        return LIZLLL(fragment.getParentFragment());
                    }
                    return fragment;
                }
            });
        }
        if (OV()) {
            C2263011Db6 c2263011Db6 = this.q;
            Object obj2 = data.LJIJ;
            if (obj2 instanceof C10UV) {
                c10uv2 = (C10UV) obj2;
            }
            c2263011Db6.LIZJ = c10uv2;
            c2263011Db6.LIZLLL = data.LJ;
            c2263011Db6.LIZIZ = this.e;
            c2263011Db6.LIZ = this.d;
        }
    }

    /* JADX WARN: Type inference failed for: r0v59, types: [T, kotlin.Unit] */
    @Override // X.AbstractC2262411Da8, X.InterfaceC1477705jg
    @Deprecated(message = "see FireFoxAwemeClickComponent")
    public final void onClick(View view, Aweme aweme, String str) {
        String aid;
        C19290610Sf c19290610SfLIZ;
        String str2;
        String strLJIIJ;
        String str3;
        String str4;
        String str5;
        Collection collection;
        String str6 = str;
        if (OV()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick label = ");
        sb.append(str6);
        sb.append(", aweme = ");
        Boolean bool = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        PandaLog.LIZLLL("FireFoxAwemeListFrag", StringBuilderCache.release(sb));
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            PandaLog.LIZLLL("FireFoxAwemeListFrag", "onClick isDoubleClick.");
            return;
        }
        if (aweme != null) {
            if (!NetworkStateManager.getInstance().LIZ()) {
                DmtToast.makeNeutralToast(requireContext(), R.string.network_unavailable).show();
                return;
            }
            Hive.INSTANCE.getClass();
            ISearchService iSearchService = (ISearchService) Hive.LIZIZ(ISearchService.class);
            if (iSearchService != null && iSearchService.LJLZ(getActivity(), view, aweme, this.h, ISearchService.HandleProfileCardClick4aiTab.FIRE_FOX)) {
                ALog.i("click", "PostTabFragment2 searchService.handleProfileCardClick4ai return");
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            C2261671DXm c2261671DXm = this.f11881t;
            if (c2261671DXm != null && (collection = c2261671DXm.mItems) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : collection) {
                    if (!TextUtils.isEmpty(((Aweme) obj).getAid())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb2.append(((Aweme) next).getAid());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    i = i2;
                }
            }
            if (this.g) {
                c19290610SfLIZ = C19287610Rb.LIZJ(this);
            } else {
                c19290610SfLIZ = C19288310Ri.LIZ(this);
            }
            if (this.g) {
                str2 = "personal_homepage";
            } else {
                str2 = "others_homepage";
            }
            FirefoxProfileDetailParam firefoxProfileDetailParam = new FirefoxProfileDetailParam();
            firefoxProfileDetailParam.setAid(aweme.getAid());
            firefoxProfileDetailParam.setIds(sb2.toString());
            firefoxProfileDetailParam.setEventType(str2);
            firefoxProfileDetailParam.setHomePageUserId(this.h);
            if (C712250Rq0.LIZJ(getActivity()) && C215400lZ.LIZ) {
                if (OV()) {
                    strLJIIJ = this.q.LIZ;
                } else {
                    strLJIIJ = this.d;
                }
            } else {
                C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                int iLJJJ = LJJJ();
                c2261691DXo.getClass();
                strLJIIJ = C2261691DXo.LJIIJ(iLJJJ);
            }
            firefoxProfileDetailParam.setTabName(strLJIIJ);
            firefoxProfileDetailParam.setMyProfile(this.g);
            if (this.g) {
                str3 = "from_profile_self";
            } else {
                str3 = "from_profile_other";
            }
            firefoxProfileDetailParam.setFrom(str3);
            firefoxProfileDetailParam.setVideoType(LJJJ());
            firefoxProfileDetailParam.setUid(this.h);
            firefoxProfileDetailParam.setSecUid(this.j);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                firefoxProfileDetailParam.setEventRefer(str6);
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            firefoxProfileDetailParam.setPreviousPage(this.e);
            firefoxProfileDetailParam.setToUserId(this.h);
            firefoxProfileDetailParam.setImToUserId(this.h);
            if (c19290610SfLIZ != null) {
                str4 = c19290610SfLIZ.LJIILIIL;
            } else {
                str4 = null;
            }
            firefoxProfileDetailParam.setFeedsAwemeId(str4);
            if (c19290610SfLIZ != null) {
                str5 = c19290610SfLIZ.LJIL;
            } else {
                str5 = null;
            }
            firefoxProfileDetailParam.setProfileEventMapJson(str5);
            InterfaceC2263071DbC interfaceC2263071DbCMV = MV();
            if (interfaceC2263071DbCMV != null) {
                interfaceC2263071DbCMV.LIZJ(aweme, firefoxProfileDetailParam);
            }
            InterfaceC2263071DbC interfaceC2263071DbCMV2 = MV();
            if (interfaceC2263071DbCMV2 != null) {
                interfaceC2263071DbCMV2.LJIILIIL(aweme, firefoxProfileDetailParam);
            }
            Bundle bundle = new Bundle();
            InterfaceC2263071DbC interfaceC2263071DbCMV3 = MV();
            if (interfaceC2263071DbCMV3 != null) {
                interfaceC2263071DbCMV3.LJ(bundle, aweme);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC2263071DbC interfaceC2263071DbCMV4 = MV();
            if (interfaceC2263071DbCMV4 != null) {
                interfaceC2263071DbCMV4.LJIIIIZZ(aweme, linkedHashMap);
            }
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DetailFeedManager.LIZJ(fragmentActivityRequireActivity);
            InterfaceC2263071DbC interfaceC2263071DbCMV5 = MV();
            if (interfaceC2263071DbCMV5 != null) {
                interfaceC2263071DbCMV5.LJIIIZ();
                bool = Boolean.FALSE;
            }
            if (C098S.LIZIZ(bool)) {
                InterfaceC2263071DbC interfaceC2263071DbCMV6 = MV();
                if (interfaceC2263071DbCMV6 != null) {
                    interfaceC2263071DbCMV6.LIZLLL(firefoxProfileDetailParam, bundle, linkedHashMap, aweme);
                }
            } else {
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(contextRequireContext);
                detailFeedRouterBuildRoute.feedParam(firefoxProfileDetailParam);
                detailFeedRouterBuildRoute.addDetailPageReporter(str6, firefoxProfileDetailParam.getFrom(), linkedHashMap);
                detailFeedRouterBuildRoute.mobExtension(FireFoxDetailMobExtension.class);
                detailFeedRouterBuildRoute.dataExtension(FireFoxDetailDataExtension.class, this.x);
                detailFeedRouterBuildRoute.listener((IDetailFeedListener) this.K.getValue(), getViewLifecycleOwner());
                C1BGH.LIZ(detailFeedRouterBuildRoute, aweme, view, new ALambdaS573S0200000_48(this, aweme, 80));
                C1BGH.LIZIZ(detailFeedRouterBuildRoute, aweme, new ALambdaS573S0200000_48(this, aweme, 81));
                detailFeedRouterBuildRoute.withParam(bundle);
                detailFeedRouterBuildRoute.open();
                C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.LIKE_VIDEO.getType());
            }
            C879430YVe.LIZ(aweme, str6, this.d);
            if (str6 == null) {
                str6 = "";
            }
            C19893212lj.LJI(str6);
            C1289590jYQ.LJIIIIZZ();
            PandaLog.LIZLLL("FireFoxAwemeListFrag", "onClick jump detail act SUCCESS");
        }
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        LiveData<C0XZ2> liveDataLJJI;
        C0XZ2 value;
        InterfaceC19450710wY interfaceC19450710wY;
        LiveData<C0XZ2> liveDataLJJI2;
        C1332570kfk c1332570kfk;
        int iLJ;
        RecyclerView.RecycledViewPool recycledViewPool;
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a97, false);
        final Context context = null;
        FrameLayout frameLayout2 = null;
        if (OV()) {
            if (viewLJII != null) {
                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.p7);
            } else {
                recyclerView = null;
            }
            this.o = recyclerView;
            if (viewLJII != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.p6);
            } else {
                frameLayout = null;
            }
            this.r = frameLayout;
            if (viewLJII != null) {
                frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.p5);
            }
            this.s = frameLayout2;
            C2244751Cmk c2244751Cmk = this.w;
            if (c2244751Cmk != null) {
                c2244751Cmk.LIZ(TabPageState.ON_CREATE_VIEW, bundle, new C10Z4(viewLJII));
            }
            return viewLJII;
        }
        C2244751Cmk c2244751Cmk2 = this.w;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_CREATE_VIEW, bundle, new C10Z4(viewLJII));
        }
        if (viewLJII != null) {
            if (!C464000I1j.LIZIZ()) {
                c1332570kfk = new C1332570kfk();
                RecyclerView recyclerView2 = this.o;
                if (recyclerView2 != null) {
                    recyclerView2.addOnScrollListener(c1332570kfk);
                }
            } else {
                c1332570kfk = null;
            }
            this.y = new C1332540kfh(this.o, c1332570kfk);
            this.o = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.p7);
            this.r = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.p6);
            this.s = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJII, R.id.p5);
            C1352070lBC.LIZ(this).b = this;
            C2261671DXm c2261671DXm = new C2261671DXm(this, getActivity(), this, this, this.h, this.j, this.g);
            this.f11881t = c2261671DXm;
            c2261671DXm.f4723O = this.A;
            c2261671DXm.o = this;
            c2261671DXm.f4722J = true;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            callScope.getCallResult();
            RecyclerView recyclerView3 = this.o;
            if (recyclerView3 != null) {
                recyclerView3.setOverScrollMode(2);
            }
            RecyclerView recyclerView4 = this.o;
            if (recyclerView4 != null) {
                recyclerView4.setItemAnimator(null);
            }
            RecyclerView recyclerView5 = this.o;
            if (recyclerView5 != null) {
                if (C012Y.LIZ) {
                    C21635919f8.LIZIZ(recyclerView5, this);
                } else {
                    C21635919f8.LIZ(recyclerView5, this);
                }
                this.o = recyclerView5;
                recyclerView5.setItemViewCacheSize(6);
                RecyclerView recyclerView6 = this.o;
                if (recyclerView6 != null && (recycledViewPool = recyclerView6.getRecycledViewPool()) != null) {
                    recycledViewPool.setMaxRecycledViews(0, 20);
                }
            }
            RecyclerView recyclerView7 = this.o;
            if (recyclerView7 != null) {
                context = recyclerView7.getContext();
            }
            WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(context) { // from class: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$createLayoutManager$1
                @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    C2261671DXm c2261671DXm2;
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onLayoutCompleted(state);
                    FireFoxAwemeListFragment fireFoxAwemeListFragment = this.c;
                    if (!fireFoxAwemeListFragment.OV()) {
                        C2261671DXm c2261671DXm3 = fireFoxAwemeListFragment.f11881t;
                        if (c2261671DXm3 != null && c2261671DXm3.LLZ() > 0 && fireFoxAwemeListFragment.hasMore() && (c2261671DXm2 = fireFoxAwemeListFragment.f11881t) != null) {
                            c2261671DXm2.LLZIL();
                        }
                        C2244751Cmk c2244751Cmk3 = fireFoxAwemeListFragment.w;
                        if (c2244751Cmk3 != null) {
                            c2244751Cmk3.LIZ(TabPageState.ON_RECYCLERVIEW_LAYOUT_COMPLETED, null, null);
                        }
                    }
                }
            };
            RecyclerView recyclerView8 = this.o;
            if (recyclerView8 != null) {
                recyclerView8.setLayoutManager(wrapGridLayoutManager);
            }
            C2261671DXm c2261671DXm2 = this.f11881t;
            if (c2261671DXm2 != null) {
                wrapGridLayoutManager.setSpanSizeLookup(new C2261911DYk(c2261671DXm2, wrapGridLayoutManager));
            }
            RecyclerView recyclerView9 = this.o;
            if (recyclerView9 != null) {
                recyclerView9.addItemDecoration((RecyclerView.ItemDecoration) this.B.getValue());
            }
            RecyclerView recyclerView10 = this.o;
            if (recyclerView10 != null) {
                recyclerView10.setAdapter(this.f11881t);
            }
            if (this.g) {
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getActivity();
                c14he.getClass();
                iLJ = C14HE.LJ(activity);
            } else {
                iLJ = 0;
            }
            RecyclerView recyclerView11 = this.o;
            if (recyclerView11 != null) {
                recyclerView11.setPadding(0, 0, 0, iLJ);
            }
            FpsMonitorFactory.Companion.create((String) this.G.getValue()).startRecyclerView(this.o);
            RecyclerView recyclerView12 = this.o;
            if (recyclerView12 != null) {
                recyclerView12.addOnScrollListener(new ASListenerS4S0110000_48(this, 2));
            }
        }
        InterfaceC561830Lty interfaceC561830Lty = (InterfaceC561830Lty) uV(InterfaceC561830Lty.class);
        if (interfaceC561830Lty != null) {
            interfaceC561830Lty.Wg1();
        }
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().LJIILJJIL()) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (liveDataLJJI2 = IPadMultiScreenDelegate.INSTANCE.LJJI(activity2)) != null) {
                liveDataLJJI2.observe(this, new C511460Juv(new ALambdaS932S0100000_48(this, 387)));
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1DZp
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    if (this.a.E != windowSizeWithPageSize.getHorizontalBreakPoint().LIZ) {
                        this.a.E = windowSizeWithPageSize.getHorizontalBreakPoint().LIZ;
                        IPadUIService.LIZ.getInstance().LIZLLL(this.a.o, true);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
            RecyclerView recyclerView13 = this.o;
            if (recyclerView13 != null && (interfaceC19450710wY = (InterfaceC19450710wY) this.C.getValue()) != null) {
                interfaceC19450710wY.LIZ(recyclerView13, new ALambdaS922S0100000_38(this, 756));
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && (liveDataLJJI = IPadMultiScreenDelegate.INSTANCE.LJJI(activity3)) != null && (value = liveDataLJJI.getValue()) != null) {
                IV(value.LIZ, false);
            }
            if (this.F <= 0) {
                companion.getInstance().LIZLLL(this.o, false);
            }
        }
        return viewLJII;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
        if (OV()) {
            NV().LLFF(i, i2, i3, i4);
        } else if (this.f11881t != null && hasMore()) {
            C2261671DXm c2261671DXm = this.f11881t;
            Intrinsics.checkNotNull(c2261671DXm);
            c2261671DXm.LLZIL();
        }
    }
}
