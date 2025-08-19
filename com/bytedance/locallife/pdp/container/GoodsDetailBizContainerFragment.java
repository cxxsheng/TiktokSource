package com.bytedance.locallife.pdp.container;

import X.AnonymousClass0968;
import X.C028N;
import X.C02A7;
import X.C02A8;
import X.C096R;
import X.C0HJJ;
import X.C0UVD;
import X.C1001440c3f;
import X.C1022990ccQ;
import X.C1361670lQg;
import X.C1489640ol5;
import X.C1501880p4p;
import X.C1508910pGA;
import X.C15C7;
import X.C15OM;
import X.C161Z;
import X.C166J;
import X.C16GP;
import X.C16MD;
import X.C16ME;
import X.C16MP;
import X.C16O8;
import X.C16PC;
import X.C16PI;
import X.C16PK;
import X.C16PT;
import X.C16PX;
import X.C16Q5;
import X.C16QG;
import X.C16QI;
import X.C16QK;
import X.C16QM;
import X.C16RG;
import X.C16RK;
import X.C16T2;
import X.C16TP;
import X.C16VJ;
import X.C16WJ;
import X.C1828860xaD;
import X.C1903150zW2;
import X.C1903330zWK;
import X.C1905980zab;
import X.C1906080zal;
import X.C1906350zbC;
import X.C1907370zcq;
import X.C1908140ze5;
import X.C1908320zeN;
import X.C1908520zeh;
import X.C1908940zfN;
import X.C1909660zgX;
import X.C1909880zgt;
import X.C1909900zgv;
import X.C1910330zhc;
import X.C1910780ziL;
import X.C1912220zkf;
import X.C1912290zkm;
import X.C1915940zqf;
import X.C1916570zrg;
import X.C1916690zrs;
import X.C1916750zry;
import X.C1918130zuC;
import X.C1918160zuF;
import X.C1EB4;
import X.C20271314Dk;
import X.C20625715ga;
import X.C20626115ge;
import X.C20626215gf;
import X.C207611165u;
import X.C20803116Ly;
import X.C20810216Or;
import X.C20812716Pq;
import X.C20813316Pw;
import X.C20813716Qa;
import X.C20814316Qg;
import X.C20814516Qi;
import X.C20814616Qj;
import X.C20814816Ql;
import X.C20825216Ul;
import X.C320230CaA;
import X.C408290Fsu;
import X.C830980Wc1;
import X.C966620b9V;
import X.C966660b9Z;
import X.C966860b9t;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1361680lQh;
import X.InterfaceC1493080oqd;
import X.InterfaceC1494020os9;
import X.InterfaceC1908820zfB;
import X.InterfaceC1910380zhh;
import X.InterfaceC1912040zkN;
import X.InterfaceC1912080zkR;
import X.InterfaceC1912620zlJ;
import X.InterfaceC1913150zmA;
import X.InterfaceC1914290zo0;
import X.InterfaceC1914300zo1;
import X.InterfaceC1914350zo6;
import X.InterfaceC1915280zpb;
import X.InterfaceC1916590zri;
import X.InterfaceC1916730zrw;
import X.InterfaceC1916910zsE;
import X.InterfaceC1918250zuO;
import X.InterfaceC19513711Ga;
import X.InterfaceC20787516Fy;
import X.InterfaceC20810416Ot;
import X.InterfaceC20811816Ph;
import X.InterfaceC20812516Po;
import X.InterfaceC20814016Qd;
import X.InterfaceC20822716Tm;
import X.InterfaceC2177708Yi;
import X.ViewTreeObserverOnGlobalLayoutListenerC1918300zuT;
import Y.ACListenerS42S0100000_4;
import Y.AComparatorS72S0000000_19;
import Y.AConsumerS129S0100000_42;
import Y.AObjectS149S0100000_9;
import Y.AObserverS237S0100000_3;
import Y.AObserverS259S0100000_29;
import Y.AObserverS267S0100000_37;
import Y.AObserverS271S0100000_42;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.experiment.LifeLynxOptExperiment;
import com.bytedance.locallife.biz.plugin.AbsBizDitoPlugin;
import com.bytedance.locallife.biz.plugin.JatoHardwareBoostPlugin;
import com.bytedance.locallife.biz.plugin.LynxTemplateDecodePlugin;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.cube.api.model.PublishEventKt;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.common.DefaultDitoFragment;
import com.bytedance.locallife.dito.common.data.DitoPageStatusData;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DialogWithWindowVisibility;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.DitoScrollConfig;
import com.bytedance.locallife.dito.core.LoadingOrderStrategy;
import com.bytedance.locallife.dito.core.manager.DitoActionManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.data.LayoutTypology;
import com.bytedance.locallife.dito.event.DitoEventBus;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.view.DitoFloatLayout;
import com.bytedance.locallife.model.album.PoiAlbumParams;
import com.bytedance.locallife.pdp.action.GoodsDetailBizContainerActionProvider;
import com.bytedance.locallife.pdp.aheadload.AheadLoadLynxManager;
import com.bytedance.locallife.pdp.album.CustomAlbumActivity;
import com.bytedance.locallife.pdp.biz.common.plugin.GoodsDetailLifecyclePlugin;
import com.bytedance.locallife.pdp.biz.common.plugin.GoodsParamsValidatorPlugin;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.GoodsDetailInternalPopupController;
import com.bytedance.locallife.pdp.container.api.GoodsDetailAbsBizDitoPlugin;
import com.bytedance.locallife.pdp.container.api.PreloadScene;
import com.bytedance.locallife.pdp.container.view.DefaultViewVisibilityDirector;
import com.bytedance.locallife.pdp.container.view.DmtLoadingDialog;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher;
import com.bytedance.locallife.pdp.mob.GoodsDetailNoActionPlugin;
import com.bytedance.locallife.pdp.mob.GoodsDetailStayTimePlugin;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
import com.bytedance.locallife.pdp.plugin.GoodsDetailAsyncInflaterPlugin;
import com.bytedance.locallife.pdp.plugin.GoodsFmpPlugin;
import com.bytedance.locallife.pdp.plugin.ShowFloatWindowPlugin;
import com.bytedance.locallife.pdp.rv.NestedParentRecyclerView;
import com.bytedance.locallife.pdp.view.GoodsDetailInternalPopupView;
import com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld;
import com.bytedance.locallife.pdp.view.NewGoodsDetailStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS354S0300000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class GoodsDetailBizContainerFragment extends DefaultDitoFragment implements C16RG, InterfaceC1916910zsE, InterfaceC20810416Ot, InterfaceC19513711Ga, InterfaceC1913150zmA, InterfaceC20822716Tm, InterfaceC20787516Fy {
    public static final List<String> V4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"goods_detail_open_secondary_page", "goods_detail_close_secondary_page", "goods_detail_show_footer_mask", "goods_detail_hide_footer_mask"});
    public LynxLoadDispatcher A4;
    public final DefaultViewVisibilityDirector B4;
    public DmtLoadingDialog C1;
    public boolean C2;
    public final List<String> C3;
    public final C20813316Pw C4;
    public final C16RK D4;
    public NewGoodsDetailStatusView E4;
    public GoodsDetailInternalPopupView F4;
    public final TransmitHandler G2;
    public volatile boolean G3;
    public GoodsDetailInternalPopupView G4;
    public boolean H0;
    public boolean H1;
    public InterfaceC1361680lQh<View> H2;
    public final AtomicInteger H3;
    public final List<C16QM> H4;
    public boolean I4;
    public boolean J4;
    public C16O8 K4;
    public boolean L0;
    public RecyclerView L1;
    public volatile DitoPage L4;
    public final List<PublishEvent> M4;
    public View N4;
    public GoodsDetailInternalPopupController O4;
    public Disposable P1;
    public C16ME P2;
    public final ConcurrentHashMap<String, Object> P3;
    public final ViewTreeObserverOnGlobalLayoutListenerC1918300zuT P4;
    public C20814316Qg Q4;
    public C20814516Qi R4;
    public AnonymousClass0968 S4;
    public boolean T1;
    public boolean T2;
    public final C1361670lQg T4;
    public final AheadLoadLynxManager U4;
    public Integer V0;
    public boolean V1;
    public boolean V2;
    public final Lazy V3;

    /* renamed from: Y, reason: collision with root package name */
    public Uri f8025Y;
    public InterfaceC1914290zo0 Z;
    public String b1;
    public boolean b2;
    public final Lazy b4;
    public Map<String, String> g1;
    public C16TP g2;
    public final Lazy k4;
    public String l4;
    public String m4;
    public String n4;
    public boolean o3;
    public final C20810216Or o4;
    public boolean p1;
    public C16TP p2;
    public InterfaceC20810416Ot p4;
    public InterfaceC1916730zrw q4;
    public InterfaceC20812516Po r4;
    public InterfaceC20811816Ph s4;
    public C16PC t4;
    public final Map<String, String> u1;
    public long u2;
    public InterfaceC1916590zri u4;
    public final Map<String, String> v1;
    public String v2;
    public InterfaceC2177708Yi v4;
    public C16PT w4;
    public final Map<String, String> x1;
    public Integer x2;
    public InterfaceC1912040zkN x4;
    public String y1;
    public long y2;
    public C16MP y4;
    public InterfaceC1918250zuO z4;

    /* renamed from: X, reason: collision with root package name */
    public String f8024X = "";
    public String P0 = "";

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC1916910zsE
    public final GoodsDetailBizContainerFragment X3() {
        return this;
    }

    @Override // X.InterfaceC1916910zsE
    public final GoodsDetailBizContainerFragment g1() {
        return this;
    }

    @Override // X.C16RG
    public final DitoFragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC1916910zsE
    public final GoodsDetailBizContainerFragment getInfo() {
        return this;
    }

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/pdp/container/GoodsDetailBizContainerFragment";
    }

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsDetailBizContainerFragment";
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // X.InterfaceC1916910zsE
    public final GoodsDetailBizContainerFragment r0() {
        return this;
    }

    @Override // X.C16RG
    public final C16TP E5() {
        return this.g2;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final boolean HV() {
        return this.L0;
    }

    @Override // X.C16RG
    public final Integer L6() {
        return this.V0;
    }

    @Override // X.C16RG
    public final Map Qc() {
        return this.P3;
    }

    @Override // X.C16RG
    public final C16RK Se() {
        return this.D4;
    }

    @Override // X.C16RG
    public final InterfaceC1914290zo0 ih() {
        return this.Z;
    }

    @Override // X.C16RG
    public final RecyclerView rc() {
        return this.L1;
    }

    @Override // X.C16RG
    public final LynxLoadDispatcher w7() {
        return this.A4;
    }

    @Override // X.C16RG
    public final C16TP yd() {
        return this.p2;
    }

    public final String RW() {
        String str = this.m4;
        if (str == null) {
            return this.n4;
        }
        return str;
    }

    @Override // X.InterfaceC20822716Tm
    public final int a1() {
        return TW();
    }

    @Override // X.InterfaceC1916910zsE
    public final DitoViewModel i() {
        return eW();
    }

    @Override // X.C16RG
    public final LayoutTypology P5() {
        return PV().LJJJJLI().getValue();
    }

    public final String QW() {
        String str = this.v2;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonitorUUID");
            return null;
        }
        return str;
    }

    @Override // X.C16RG
    public final C16MD X2() {
        return (C16MD) this.b4.getValue();
    }

    @Override // X.C16RG
    public final C16PX z4() {
        return (C16PX) this.V3.getValue();
    }

    @Override // X.C16RG
    public final long Ca() {
        C16PI c16pi = C16PK.LIZ;
        C16PI c16pi2 = C16PK.LIZ;
        if (c16pi2 != null && Intrinsics.areEqual(c16pi2.LJJJJZ(), Boolean.TRUE)) {
            long j = this.u2;
            if (j != 0) {
                return j;
            }
        }
        return SystemClock.elapsedRealtime();
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC20811816Ph E3() {
        InterfaceC20811816Ph interfaceC20811816Ph = this.s4;
        if (interfaceC20811816Ph != null) {
            return interfaceC20811816Ph;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        InterfaceC20811816Ph interfaceC20811816PhE3 = interfaceC20810416Ot.E3();
        this.s4 = interfaceC20811816PhE3;
        return interfaceC20811816PhE3;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final boolean IV() {
        boolean zBooleanValue;
        Boolean boolLJIJJ;
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (boolLJIJJ = c16pi.LJIJJ()) != null) {
            zBooleanValue = boolLJIJJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return !zBooleanValue;
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC2177708Yi J3() {
        InterfaceC2177708Yi interfaceC2177708Yi = this.v4;
        if (interfaceC2177708Yi != null) {
            return interfaceC2177708Yi;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        InterfaceC2177708Yi interfaceC2177708YiJ3 = interfaceC20810416Ot.J3();
        this.v4 = interfaceC2177708YiJ3;
        return interfaceC2177708YiJ3;
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC1916590zri L3() {
        InterfaceC1916590zri interfaceC1916590zri = this.u4;
        if (interfaceC1916590zri != null) {
            return interfaceC1916590zri;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        InterfaceC1916590zri interfaceC1916590zriL3 = interfaceC20810416Ot.L3();
        this.u4 = interfaceC1916590zriL3;
        return interfaceC1916590zriL3;
    }

    @Override // X.InterfaceC20810416Ot
    public final C16MP LLLLLLJ() {
        C16MP c16mp = this.y4;
        if (c16mp != null) {
            return c16mp;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        C16MP c16mpLLLLLLJ = interfaceC20810416Ot.LLLLLLJ();
        this.y4 = c16mpLLLLLLJ;
        return c16mpLLLLLLJ;
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC20812516Po LLLZZIL() {
        InterfaceC20812516Po interfaceC20812516Po = this.r4;
        if (interfaceC20812516Po != null) {
            return interfaceC20812516Po;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = interfaceC20810416Ot.LLLZZIL();
        this.r4 = interfaceC20812516PoLLLZZIL;
        return interfaceC20812516PoLLLZZIL;
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC1918250zuO U() {
        InterfaceC1918250zuO interfaceC1918250zuO = this.z4;
        if (interfaceC1918250zuO != null) {
            return interfaceC1918250zuO;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        InterfaceC1918250zuO interfaceC1918250zuOU = interfaceC20810416Ot.U();
        this.z4 = interfaceC1918250zuOU;
        return interfaceC1918250zuOU;
    }

    @Override // X.InterfaceC20810416Ot
    public final C16PC Y() {
        C16PC c16pc = this.t4;
        if (c16pc != null) {
            return c16pc;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        C16PC c16pcY = interfaceC20810416Ot.Y();
        this.t4 = c16pcY;
        return c16pcY;
    }

    @Override // X.C16RG
    public final String getTraceSessionId() {
        String str = eW().z.get("dito_trace_session_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C16RG
    public final String i7() {
        CustomBottomBehavior customBottomBehaviorLLIIJLIL;
        InterfaceC1361680lQh<View> interfaceC1361680lQh = this.H2;
        if (interfaceC1361680lQh != null && (customBottomBehaviorLLIIJLIL = interfaceC1361680lQh.LLIIJLIL()) != null && !C16GP.LJFF(customBottomBehaviorLLIIJLIL.c)) {
            return "75";
        }
        return "full";
    }

    public final void iX() {
        ViewParent parent;
        View view = this.N4;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void initDataCenter() {
        super.initDataCenter();
        eW().g.LJJJJZI(1, "dialog_state_event").observe(this, new AObserverS259S0100000_29(this, 13));
    }

    @Override // X.InterfaceC20810416Ot
    public final C16PT k3() {
        C16PT c16pt = this.w4;
        if (c16pt != null) {
            return c16pt;
        }
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        C16PT c16ptK3 = interfaceC20810416Ot.k3();
        this.w4 = c16ptK3;
        return c16ptK3;
    }

    @Override // X.C16RG
    public final boolean mc() {
        GoodsDetailInternalPopupController goodsDetailInternalPopupController = this.O4;
        if (goodsDetailInternalPopupController != null && goodsDetailInternalPopupController.LJIIL) {
            goodsDetailInternalPopupController.LIZ();
            iX();
            return true;
        }
        if (!nX()) {
            return false;
        }
        C20814316Qg c20814316Qg = this.Q4;
        if (c20814316Qg != null) {
            c20814316Qg.LIZIZ();
        }
        return true;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void BV() {
        DitoViewModel ditoViewModelEW = eW();
        DitoPage ditoPageRV = RV();
        if (ditoPageRV != null) {
            this.J4 = true;
            if (this.H0) {
                try {
                    mX();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.goo4", "defv", "java/lang/Exception", ProfileManager.VERSION);
                    HostServiceUtilsKt.LIZ().LIZIZ(e);
                }
            }
        } else {
            ditoPageRV = null;
        }
        ditoViewModelEW.LIZJ(ditoPageRV);
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC1916730zrw C2() {
        InterfaceC1916730zrw interfaceC1916730zrw = this.q4;
        if (interfaceC1916730zrw != null) {
            return interfaceC1916730zrw;
        }
        HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
        InterfaceC20810416Ot interfaceC20810416Ot = this.p4;
        if (interfaceC20810416Ot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            interfaceC20810416Ot = null;
        }
        InterfaceC1916730zrw interfaceC1916730zrwC2 = interfaceC20810416Ot.C2();
        this.q4 = interfaceC1916730zrwC2;
        return interfaceC1916730zrwC2;
    }

    public final boolean LW() {
        if (HostServiceUtilsKt.LJIJJ().LIZ("trade_large_screen_compat", 0) != 1 || (!HostServiceUtilsKt.LJIJ().isFoldDevice() && !HostServiceUtilsKt.LJIJ().isPad())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final int MV() {
        LayoutTypology layoutTypology;
        if (eW().LJIIJ()) {
            C1915940zqf<LayoutTypology> c1915940zqfLJJJJLI = PV().LJJJJLI();
            if (this.L0) {
                layoutTypology = LayoutTypology.FULL_PAGE_AS_POPUP;
            } else {
                layoutTypology = LayoutTypology.BODY_AS_POPUP;
            }
            c1915940zqfLJJJJLI.setValue(layoutTypology);
            return R.layout.__res_0x7f0d2d62;
        }
        if (this.L0) {
            return R.layout.__res_0x7f0d2d61;
        }
        return R.layout.__res_0x7f0d2d60;
    }

    public final boolean MW() {
        boolean z;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_split_page");
        } else {
            z = false;
        }
        if (HostServiceUtilsKt.LJIJJ().LIZ("trade_large_screen_compat", 0) != 1 || !z || (!HostServiceUtilsKt.LJIJ().isFoldDevice() && !HostServiceUtilsKt.LJIJ().isPad())) {
            return false;
        }
        return true;
    }

    public final Map<String, String> PW() {
        Object obj;
        Pair[] pairArr = new Pair[2];
        C16O8 c16o8 = this.K4;
        String str = ProfileManager.VERSION;
        if (c16o8 == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("has_render_by_cache", obj);
        C16O8 c16o82 = this.K4;
        if (c16o82 == null || !c16o82.LIZIZ) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("has_render_by_cache_hook_lynx_lifecycle", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void aX() {
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
        String traceSessionId = getTraceSessionId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.g1;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        C1022990ccQ.LIZLLL(linkedHashMap, "is_pop", this.f8024X);
        C1022990ccQ.LIZLLL(linkedHashMap, "page", cW().LIZ);
        linkedHashMap.put("project_enter_id", getTraceSessionId());
        linkedHashMap.putAll(PW());
        interfaceC20812516PoLLLZZIL.LJII(traceSessionId, linkedHashMap, this.x1);
    }

    public final boolean bX() {
        Integer numLJIIIZ;
        if (!HostServiceUtilsKt.LJI().isLogin()) {
            return false;
        }
        C16PI c16pi = C16PK.LIZ;
        C16PI c16pi2 = C16PK.LIZ;
        if ((c16pi2 != null && (numLJIIIZ = c16pi2.LJIIIZ()) != null && numLJIIIZ.intValue() != 1) || !LLLLLLJ().LJFF(this)) {
            return false;
        }
        return true;
    }

    public final boolean cX() {
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("goods_detail_loading_ab", Integer.TYPE, 0);
        if ((num == null || num.intValue() != 1) && ZW() == NewGoodsDetailStatusView.SkeletonViewType.NONE) {
            return false;
        }
        return true;
    }

    public final void fX() {
        if (this.y2 > 0) {
            InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.y2)));
            mapMutableMapOf.putAll(WW());
            interfaceC20812516PoLLLZZIL.LIZIZ("project_detail_duration", mapMutableMapOf);
            this.o3 = false;
        }
    }

    public final void initData() {
        String str;
        Map<String, String> map = this.g1;
        String str2 = null;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("activity_id");
        } else {
            str = null;
        }
        this.P0 = str;
        Map<String, String> map2 = this.g1;
        if (map2 != null) {
            str2 = (String) ((LinkedHashMap) map2).get("poi_id");
        }
        this.y1 = str2;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void initView() {
        int iIntValue;
        Integer numLJJI;
        super.initView();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            C16PI c16pi = C16PK.LIZ;
            C16PI c16pi2 = C16PK.LIZ;
            if (c16pi2 != null && (numLJJI = c16pi2.LJJI()) != null) {
                iIntValue = numLJJI.intValue();
            } else {
                iIntValue = 5;
            }
            recyclerView.setItemViewCacheSize(iIntValue);
        }
        U().init();
    }

    public final void mX() {
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.autoDarkModeEnable(false);
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.fitsSystemWindows(false);
            immersionBarWith.init();
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Integer numLJJJLIIL;
        super.onResume();
        if (this.T1) {
            C16PI c16pi = C16PK.LIZ;
            C16PI c16pi2 = C16PK.LIZ;
            if (c16pi2 != null && (numLJJJLIIL = c16pi2.LJJJLIIL()) != null && numLJJJLIIL.intValue() == 1) {
                yW();
            }
        }
        this.T1 = true;
        Integer num = this.x2;
        if (num != null) {
            kX(Integer.valueOf(num.intValue()));
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final LoadingOrderStrategy pW() {
        InterfaceC1494020os9 interfaceC1494020os9LJIJJ = HostServiceUtilsKt.LJIJJ();
        Class cls = Integer.TYPE;
        Integer num = (Integer) interfaceC1494020os9LJIJJ.LIZJ("goods_detail_update_body_first", cls, 0);
        if (num != null && num.intValue() == 0) {
            return null;
        }
        Integer num2 = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("goods_detail_update_body_first", cls, 0);
        if (num2 != null && num2.intValue() == 2) {
            return LoadingOrderStrategy.BODYFIRST;
        }
        return LoadingOrderStrategy.FOOTERBODYFIRST;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld VW() {
        /*
            r13 = this;
            r4 = r13
            X.16Ph r0 = r4.E3()
            X.16P5 r2 = r0.LIZIZ()
            com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld r3 = new com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld
            kotlin.jvm.internal.ALambdaS926S0100000_42 r5 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 131(0x83, float:1.84E-43)
            r5.<init>(r4, r0)
            X.16QK r6 = new X.16QK
            X.16PC r0 = r4.Y()
            r6.<init>(r0)
            X.16TH r8 = new X.16TH
            X.16Po r1 = r4.LLLZZIL()
            r0 = 0
            r8.<init>(r1, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r9 = r4.P3
            java.lang.Boolean r0 = r2.LIZLLL()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            X.16Ph r0 = r4.E3()
            java.util.List r0 = r0.LIZJ()
            if (r0 == 0) goto L57
            boolean r0 = r0.isEmpty()
            r11 = 1
            r0 = r0 ^ 1
            if (r0 != r11) goto L57
        L44:
            java.lang.Boolean r0 = r2.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L55
            com.bytedance.locallife.pdp.container.view.DefaultViewVisibilityDirector r12 = r4.B4
        L50:
            r7 = r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r3
        L55:
            r12 = 0
            goto L50
        L57:
            r11 = 0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment.VW():com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld");
    }

    public final Map<String, String> WW() {
        Object obj;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1908940zfN value = PV().LJJ().getValue();
        String str2 = ProfileManager.VERSION;
        if (value == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("has_fill_content_start", obj);
        if (!this.o3) {
            str2 = "0";
        }
        linkedHashMap.put("has_fmp_complete", str2);
        C1908520zeh value2 = PV().LJJIJIIJI().getValue();
        if (value2 == null || (str = value2.LIZ) == null) {
            str = "";
        }
        linkedHashMap.put("data_request_process", str);
        return linkedHashMap;
    }

    public final NewGoodsDetailStatusView.SkeletonViewType ZW() {
        String str;
        Integer numLJJJLZIJ;
        Integer numLJJJLL;
        if (this.p1) {
            return NewGoodsDetailStatusView.SkeletonViewType.NONE;
        }
        Map<String, String> map = this.g1;
        String str2 = null;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("skeleton_head_img_url");
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            C16PI c16pi = C16PK.LIZ;
            C16PI c16pi2 = C16PK.LIZ;
            if ((c16pi2 == null || (numLJJJLL = c16pi2.LJJJLL()) == null || numLJJJLL.intValue() == 1) && HostServiceUtilsKt.LJI().isLogin()) {
                return NewGoodsDetailStatusView.SkeletonViewType.NATIVE;
            }
        }
        Map<String, String> map2 = this.g1;
        if (map2 != null) {
            str2 = (String) ((LinkedHashMap) map2).get("image_url");
        }
        if (!TextUtils.isEmpty(str2)) {
            C16PI c16pi3 = C16PK.LIZ;
            C16PI c16pi4 = C16PK.LIZ;
            if (c16pi4 == null || (numLJJJLZIJ = c16pi4.LJJJLZIJ()) == null || numLJJJLZIJ.intValue() == 1) {
                return NewGoodsDetailStatusView.SkeletonViewType.LYNX;
            }
        }
        return NewGoodsDetailStatusView.SkeletonViewType.NONE;
    }

    public final void qX() throws Throwable {
        String str;
        String str2;
        if (HostServiceUtilsKt.LJI().isLogin()) {
            oX();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C166J c166jLJI = HostServiceUtilsKt.LJI();
        Map<String, String> map = this.g1;
        String str3 = "";
        if (map == null || (str = (String) ((LinkedHashMap) map).get("enter_from")) == null) {
            str = "";
        }
        Map<String, String> map2 = this.g1;
        if (map2 != null && (str2 = (String) ((LinkedHashMap) map2).get("enter_method")) != null) {
            str3 = str2;
        }
        c166jLJI.LIZ(activity, str, str3, new C161Z() { // from class: X.16QJ
            @Override // X.C161Z
            public final void LIZ() {
            }

            @Override // X.C161Z
            public final void onResultOK() throws Throwable {
                this.LIZ.oX();
            }
        });
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void sW() {
        FragmentActivity activity;
        if (nX()) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.i("GDMainContainer", "onBackClientEvent intercepted");
            }
            C20814316Qg c20814316Qg = this.Q4;
            if (c20814316Qg != null) {
                c20814316Qg.LIZIZ();
                return;
            }
            return;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ2 != null) {
            interfaceC1912620zlJLJIIIIZZ2.i("GDMainContainer", "onBackClientEvent not intercept");
        }
        X2().a.setValue(Boolean.TRUE);
        if (!MW() || (activity = getActivity()) == null) {
            return;
        }
        HostServiceUtilsKt.LJIJ().LIZJ(activity, true, "click_return", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0zuT] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0lQg] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.16Pw, java.lang.Object] */
    public GoodsDetailBizContainerFragment() {
        new Object() { // from class: X.16QZ
        };
        this.u1 = new LinkedHashMap();
        this.v1 = new LinkedHashMap();
        this.x1 = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoodsDetailBizContainerFragment_<init>_mainThreadHandler");
        this.G2 = transmitHandler;
        this.V2 = true;
        this.C3 = new ArrayList();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.H3 = atomicInteger;
        this.P3 = new ConcurrentHashMap<>();
        this.V3 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 95));
        this.b4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 83));
        this.k4 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 195));
        this.o4 = C20810216Or.LIZ;
        this.A4 = new C20825216Ul();
        this.B4 = new DefaultViewVisibilityDirector(0);
        ?? r2 = new InterfaceC20814016Qd() { // from class: X.16Pw
            @Override // X.InterfaceC20814016Qd
            public final void onLoadSuccess(final String str) throws JSONException {
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    this.LIZ.eX(str);
                } else {
                    final GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.LIZ;
                    goodsDetailBizContainerFragment.G2.post(new Runnable() { // from class: X.16QC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            goodsDetailBizContainerFragment.eX(str);
                        }
                    });
                }
            }
        };
        this.C4 = r2;
        C16RK c16rk = new C16RK();
        c16rk.LIZJ.addIfAbsent(r2);
        this.D4 = c16rk;
        this.H4 = new ArrayList();
        this.M4 = new ArrayList();
        this.P4 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zuT
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int iIntValue;
                RecyclerView recyclerView;
                Integer numValueOf;
                Integer numLJJLIIIJL;
                int height = this.a.WV().getHeight();
                float f = height;
                Context context = this.a.getContext();
                C16PI c16pi = C16PK.LIZ;
                C16PI c16pi2 = C16PK.LIZ;
                if (c16pi2 != null && (numLJJLIIIJL = c16pi2.LJJLIIIJL()) != null) {
                    iIntValue = numLJJLIIIJL.intValue();
                } else {
                    iIntValue = 20;
                }
                if (f >= C1878450ysC.LIZ(context, iIntValue)) {
                    RecyclerView recyclerView2 = this.a.L1;
                    if ((recyclerView2 == null || (numValueOf = Integer.valueOf(recyclerView2.getPaddingBottom())) == null || numValueOf.intValue() != height) && (recyclerView = this.a.L1) != null) {
                        recyclerView.setPadding(0, 0, 0, height);
                    }
                }
            }
        };
        this.T4 = new JsEventSubscriber() { // from class: X.0lQg
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String strOptString;
                String strLIZ;
                Integer numValueOf;
                int height;
                int height2;
                String strOptString2;
                String strOptString3;
                CustomBottomBehavior customBottomBehaviorLLIIJLIL;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String strLIZ2 = null;
                if (params != null) {
                    strOptString = XCollectionsKt.optString(params, "trace_session_id", "");
                } else {
                    strOptString = null;
                }
                if (!Intrinsics.areEqual(strOptString, this.a.getTraceSessionId())) {
                }
                String eventName = jsEvent.getEventName();
                switch (eventName.hashCode()) {
                    case 41109779:
                        if (eventName.equals("goods_detail_show_footer_mask")) {
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.a;
                            View view = goodsDetailBizContainerFragment.N4;
                            if (view == null) {
                                view = new View(this.a.getContext());
                                GoodsDetailBizContainerFragment goodsDetailBizContainerFragment2 = this.a;
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F000000"));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(goodsDetailBizContainerFragment2, 101));
                            }
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment3 = this.a;
                            goodsDetailBizContainerFragment3.iX();
                            boolean z = C1910470zhq.LIZ;
                            ViewGroup viewGroupLIZLLL = C1910470zhq.LIZLLL(goodsDetailBizContainerFragment3.WV());
                            if (viewGroupLIZLLL != null) {
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, goodsDetailBizContainerFragment3.WV().getHeight());
                                layoutParams.gravity = 80;
                                viewGroupLIZLLL.addView(view, layoutParams);
                            }
                            goodsDetailBizContainerFragment.N4 = view;
                            break;
                        }
                        break;
                    case 741538150:
                        if (eventName.equals("goods_detail_close_secondary_page")) {
                            GoodsDetailInternalPopupController goodsDetailInternalPopupController = this.a.O4;
                            if (goodsDetailInternalPopupController != null) {
                                goodsDetailInternalPopupController.LIZ();
                            }
                            this.a.iX();
                            break;
                        }
                        break;
                    case 827067352:
                        if (eventName.equals("goods_detail_hide_footer_mask")) {
                            this.a.iX();
                            break;
                        }
                        break;
                    case 1549216426:
                        if (eventName.equals("goods_detail_open_secondary_page")) {
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment4 = this.a;
                            GoodsDetailInternalPopupController goodsDetailInternalPopupController2 = goodsDetailBizContainerFragment4.O4;
                            final int height3 = 0;
                            if (goodsDetailInternalPopupController2 == null || !goodsDetailInternalPopupController2.LJIIL) {
                                InterfaceC1361680lQh<View> interfaceC1361680lQh = goodsDetailBizContainerFragment4.H2;
                                if (interfaceC1361680lQh != null && (customBottomBehaviorLLIIJLIL = interfaceC1361680lQh.LLIIJLIL()) != null) {
                                    customBottomBehaviorLLIIJLIL.setState(6);
                                }
                                GoodsDetailInternalPopupController goodsDetailInternalPopupController3 = goodsDetailBizContainerFragment4.O4;
                                if (goodsDetailInternalPopupController3 != null) {
                                    goodsDetailInternalPopupController3.LIZLLL();
                                }
                                GoodsDetailInternalPopupView goodsDetailInternalPopupView = goodsDetailBizContainerFragment4.F4;
                                GoodsDetailInternalPopupView goodsDetailInternalPopupView2 = goodsDetailBizContainerFragment4.G4;
                                RoundLinearLayout roundLinearLayoutYV = goodsDetailBizContainerFragment4.YV();
                                RoundLinearLayout roundLinearLayoutWV = goodsDetailBizContainerFragment4.WV();
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(goodsDetailBizContainerFragment4.YV(), R.id.j6z);
                                XReadableMap params2 = jsEvent.getParams();
                                if (params2 != null && (strOptString3 = XCollectionsKt.optString(params2, "header_url", "")) != null) {
                                    strLIZ = C028D.LIZ(strOptString3, goodsDetailBizContainerFragment4.getTraceSessionId());
                                } else {
                                    strLIZ = null;
                                }
                                XReadableMap params3 = jsEvent.getParams();
                                if (params3 != null && (strOptString2 = XCollectionsKt.optString(params3, "body_url", "")) != null) {
                                    strLIZ2 = C028D.LIZ(strOptString2, goodsDetailBizContainerFragment4.getTraceSessionId());
                                }
                                final GoodsDetailInternalPopupController goodsDetailInternalPopupController4 = new GoodsDetailInternalPopupController(goodsDetailBizContainerFragment4, goodsDetailInternalPopupView, goodsDetailInternalPopupView2, roundLinearLayoutYV, roundLinearLayoutWV, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZ, strLIZ2);
                                goodsDetailInternalPopupController4.LJIIL = true;
                                View view2 = goodsDetailInternalPopupController4.LJFF;
                                if (view2 != null) {
                                    numValueOf = Integer.valueOf(view2.getVisibility());
                                } else {
                                    numValueOf = null;
                                }
                                goodsDetailInternalPopupController4.LJIIJJI = numValueOf;
                                View view3 = goodsDetailInternalPopupController4.LIZLLL;
                                if (view3 != null) {
                                    height = view3.getHeight();
                                } else {
                                    height = 0;
                                }
                                View view4 = goodsDetailInternalPopupController4.LJFF;
                                if (view4 != null) {
                                    height2 = view4.getHeight();
                                } else {
                                    height2 = 0;
                                }
                                final int i = height - height2;
                                View view5 = goodsDetailInternalPopupController4.LJ;
                                if (view5 != null) {
                                    height3 = view5.getHeight();
                                }
                                final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                valueAnimatorOfFloat.setDuration(300L);
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(goodsDetailInternalPopupController4, 31));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lQY
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams;
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        GoodsDetailInternalPopupController goodsDetailInternalPopupController5 = goodsDetailInternalPopupController4;
                                        FrameLayout frameLayout = goodsDetailInternalPopupController5.LIZJ;
                                        if (frameLayout != null) {
                                            int i2 = i;
                                            int i3 = height3;
                                            goodsDetailInternalPopupController5.LIZJ(goodsDetailInternalPopupController5.LJII, frameLayout);
                                            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                                            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i2, marginLayoutParams.rightMargin, i3);
                                                marginLayoutParams2 = marginLayoutParams;
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
                                            frameLayout.setTranslationX(C1878450ysC.LIZIZ(frameLayout.getContext()));
                                            frameLayout.setVisibility(0);
                                            frameLayout.setBackgroundColor(GoodsDetailInternalPopupController.LIZIZ(goodsDetailInternalPopupController5.LJII));
                                            goodsDetailInternalPopupController5.LJIIIIZZ.add(frameLayout);
                                        }
                                    }
                                });
                                goodsDetailInternalPopupController4.LJIIIZ.add(valueAnimatorOfFloat);
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setDuration(300L);
                                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(goodsDetailInternalPopupController4, 30));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lQZ
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        ValueAnimator valueAnimator = valueAnimatorOfFloat;
                                        if (valueAnimator != null) {
                                            valueAnimator.start();
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                        Intrinsics.checkNotNullParameter(animator, "animator");
                                        GoodsDetailInternalPopupController goodsDetailInternalPopupController5 = goodsDetailInternalPopupController4;
                                        FrameLayout frameLayout = goodsDetailInternalPopupController5.LIZIZ;
                                        if (frameLayout != null) {
                                            int i2 = i;
                                            goodsDetailInternalPopupController5.LIZJ(goodsDetailInternalPopupController5.LJI, frameLayout);
                                            frameLayout.setAlpha(1.0f);
                                            frameLayout.getLayoutParams().height = i2;
                                            frameLayout.setVisibility(0);
                                            frameLayout.setBackgroundColor(GoodsDetailInternalPopupController.LIZIZ(goodsDetailInternalPopupController5.LJI));
                                            goodsDetailInternalPopupController5.LJIIIIZZ.add(frameLayout);
                                        }
                                        View view6 = goodsDetailInternalPopupController4.LJFF;
                                        if (view6 != null) {
                                            view6.setVisibility(8);
                                        }
                                    }
                                });
                                goodsDetailInternalPopupController4.LJIIIZ.add(valueAnimatorOfFloat2);
                                valueAnimatorOfFloat2.start();
                                goodsDetailBizContainerFragment4.O4 = goodsDetailInternalPopupController4;
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.U4 = new AheadLoadLynxManager(atomicInteger, this, this);
    }

    public final void initBehavior() {
        CustomBottomBehavior<View> customBottomBehaviorLLIIJLIL;
        DitoFloatLayout ditoFloatLayout;
        CoordinatorLayout.LayoutParams layoutParams;
        InterfaceC1361680lQh<View> interfaceC1361680lQh;
        NewGoodsDetailStatusView newGoodsDetailStatusView;
        InterfaceC1361680lQh<View> interfaceC1361680lQh2;
        CustomBottomBehavior customBottomBehaviorS0;
        InterfaceC1361680lQh<View> interfaceC1361680lQh3 = this.H2;
        if (interfaceC1361680lQh3 != null && (customBottomBehaviorLLIIJLIL = interfaceC1361680lQh3.LLIIJLIL()) != null) {
            FrameLayout frameLayoutNV = NV();
            NewGoodsDetailStatusView.SkeletonViewType skeletonViewType = null;
            if (frameLayoutNV != null) {
                ViewGroup.LayoutParams layoutParams2 = frameLayoutNV.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null && (interfaceC1361680lQh = this.H2) != null) {
                    interfaceC1361680lQh.LL();
                    C16PI c16pi = C16PK.LIZ;
                    if (c16pi == null || !Intrinsics.areEqual(c16pi.LJIILJJIL(), Boolean.TRUE)) {
                        NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.E4;
                        if (newGoodsDetailStatusView2 != null) {
                            skeletonViewType = newGoodsDetailStatusView2.getSkeletonViewType();
                        }
                        if (skeletonViewType == NewGoodsDetailStatusView.SkeletonViewType.NATIVE && (newGoodsDetailStatusView = this.E4) != null && !newGoodsDetailStatusView.getDismissed() && (interfaceC1361680lQh2 = this.H2) != null && (customBottomBehaviorS0 = interfaceC1361680lQh2.S0()) != null) {
                            customBottomBehaviorS0.d = 3;
                        }
                        Pair<Integer, Integer> value = PV().LJJLL().getValue();
                        if (value != null && value.getFirst().intValue() == 0) {
                            if (c16pi == null || (!Intrinsics.areEqual(c16pi.LJIIJJI(), Boolean.FALSE))) {
                                customBottomBehaviorLLIIJLIL.P = true;
                            }
                            customBottomBehaviorLLIIJLIL.d = 3;
                            PV().LJJLL().observe(this, new AObserverS259S0100000_29(this, 14));
                        }
                    }
                    customBottomBehaviorLLIIJLIL.LJFF(new C1EB4() { // from class: X.0zuR
                        public int LIZ = 4;

                        @Override // X.C1EB4
                        public final void LIZ(int i) {
                        }

                        @Override // X.C1EB4
                        public final void LIZIZ(int i) {
                        }

                        @Override // X.C1EB4
                        public final void LJ(int i, View bottomSheet) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // X.C1EB4
                        public final void LJI() {
                            if (this.LIZIZ.eW().LJIIJ()) {
                                this.LIZIZ.PV().LJJJJJ().setValue(1);
                            }
                        }

                        @Override // X.C1EB4
                        public final void LJFF() {
                            if (this.LIZIZ.eW().LJIIJ()) {
                                this.LIZIZ.PV().LJJJJIZL().setValue(1);
                            }
                            this.LIZIZ.WV().setVisibility(8);
                        }

                        @Override // X.C1EB4
                        public final void LJII(View bottomSheet, int i) {
                            Window window;
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (C16GP.LJFF(i) || i == 4) {
                                if (C16GP.LJFF(i) && this.LIZ == 4) {
                                    this.LIZIZ.LLLZZIL().LIZIZ("project_detail_slide_to_full_75", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("direction", "full")));
                                } else if (C16GP.LJFF(this.LIZ) && i == 4) {
                                    this.LIZIZ.LLLZZIL().LIZIZ("project_detail_slide_to_full_75", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("direction", "75")));
                                }
                                this.LIZ = i;
                            }
                            if (C16GP.LJFF(i) && (window = this.LIZIZ.getWindow()) != null) {
                                C0HJJ.LIZ(window);
                            }
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.LIZIZ;
                            if (i == 2) {
                                goodsDetailBizContainerFragment.T2 = true;
                            } else {
                                goodsDetailBizContainerFragment.getClass();
                                if (C16GP.LJFF(i) || i == 4) {
                                    goodsDetailBizContainerFragment.T2 = false;
                                    if (C16GP.LJFF(i)) {
                                        goodsDetailBizContainerFragment.V2 = false;
                                    } else if (i == 4) {
                                        goodsDetailBizContainerFragment.V2 = true;
                                    }
                                }
                            }
                            this.LIZIZ.PV().LJJJJI().setValue(Integer.valueOf(i));
                        }
                    });
                    layoutParams.setBehavior(customBottomBehaviorLLIIJLIL);
                }
            }
            FrameLayout frameLayoutVV = VV();
            if ((frameLayoutVV instanceof DitoFloatLayout) && (ditoFloatLayout = (DitoFloatLayout) frameLayoutVV) != null) {
                ditoFloatLayout.LIZIZ(customBottomBehaviorLLIIJLIL, PV().LJJJJLI().getValue());
            }
        }
    }

    public final boolean nX() {
        boolean z;
        boolean z2;
        C20814316Qg c20814316Qg = this.Q4;
        if (c20814316Qg != null) {
            ArrayList<C20814816Ql> arrayList = c20814316Qg.LIZIZ;
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(82));
            }
            Iterator<C20814816Ql> it = c20814316Qg.LIZIZ.iterator();
            C20814816Ql c20814816Ql = null;
            z = false;
            while (it.hasNext()) {
                C20814816Ql next = it.next();
                if (!z) {
                    next.getClass();
                    InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                    if (interfaceC1912620zlJLJIIIIZZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("InterceptControl [");
                        sb.append(next.LIZIZ);
                        sb.append("] priority=");
                        sb.append(next.LIZLLL);
                        sb.append(", shouldIntercept=");
                        sb.append(next.LJ);
                        interfaceC1912620zlJLJIIIIZZ.i("BackInterceptManager", StringBuilderCache.release(sb));
                    }
                    z = next.LJ;
                    if (z) {
                        c20814816Ql = next;
                    }
                }
            }
            c20814316Qg.LIZJ = c20814816Ql;
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("shouldIntercept call, controlList size=");
                sb2.append(c20814316Qg.LIZIZ.size());
                sb2.append(", intercept=");
                sb2.append(z);
                sb2.append(", has interceptControl=");
                if (c20814816Ql != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb2.append(z2);
                interfaceC1912620zlJLJIIIIZZ2.i("BackInterceptManager", StringBuilderCache.release(sb2));
            }
        } else {
            z = false;
        }
        if (!C16PK.LIZJ() && z) {
            return true;
        }
        return false;
    }

    public final void oX() throws Throwable {
        GoodsDetailRequestApi goodsDetailRequestApiLIZJ;
        GoodsDetailRequestApi goodsDetailRequestApiLIZJ2;
        Map<String, String> headerDatas = HostServiceUtilsKt.LJJIJLIJ().LJIIJJI(this.f8025Y);
        final C16PX c16pxZ4 = z4();
        c16pxZ4.getClass();
        Intrinsics.checkNotNullParameter(headerDatas, "headerDatas");
        if (headerDatas.isEmpty()) {
            goodsDetailRequestApiLIZJ = GoodsDetailRequestApi.LIZ.LIZ();
        } else {
            GoodsDetailRequestApi.LIZ.getClass();
            goodsDetailRequestApiLIZJ = C1908320zeN.LIZJ(headerDatas);
        }
        goodsDetailRequestApiLIZJ.checkConfirmAgreement().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C408290Fsu>() { // from class: X.16PY
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                c16pxZ4.d.add(d);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = c16pxZ4.f;
                if (function3 != null) {
                    function3.invoke("request_common_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/namek/user/goods/agreement/info/"), TuplesKt.to("request_params", ""), TuplesKt.to("response_body", C02A9.LIZJ(e))), Log.getStackTraceString(e));
                }
                HostServiceUtilsKt.LJIIZILJ().LIZJ();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C408290Fsu c408290Fsu) {
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3;
                C408290Fsu t2 = c408290Fsu;
                Intrinsics.checkNotNullParameter(t2, "t");
                c16pxZ4.c.postValue(t2);
                Integer numLIZ = t2.LIZ();
                if ((numLIZ == null || numLIZ.intValue() != 0) && (function3 = c16pxZ4.f) != null) {
                    function3.invoke("request_biz_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/namek/user/goods/agreement/info/"), TuplesKt.to("status_code", String.valueOf(t2.LIZ())), TuplesKt.to("status_msg", t2.LIZIZ()), TuplesKt.to("request_params", ""), TuplesKt.to("response_body", C02A9.LIZJ(t2))), null);
                }
            }
        });
        if (C028N.LIZ(this.P0)) {
            final C16PX c16pxZ42 = z4();
            String productId = this.P0;
            Intrinsics.checkNotNull(productId);
            c16pxZ42.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            final C16QG c16qg = new C16QG(productId, 0);
            if (headerDatas.isEmpty()) {
                goodsDetailRequestApiLIZJ2 = GoodsDetailRequestApi.LIZ.LIZ();
            } else {
                GoodsDetailRequestApi.LIZ.getClass();
                goodsDetailRequestApiLIZJ2 = C1908320zeN.LIZJ(headerDatas);
            }
            goodsDetailRequestApiLIZJ2.uploadHasSeenData(c16qg).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1903150zW2>() { // from class: X.16Pc
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    c16pxZ42.d.add(d);
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = c16pxZ42.f;
                    if (function3 != null) {
                        function3.invoke("request_common_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/poi/user/trade/product/decision/update/"), TuplesKt.to("request_params", C02A9.LIZJ(c16qg)), TuplesKt.to("response_body", C02A9.LIZJ(e))), Log.getStackTraceString(e));
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C1903150zW2 c1903150zW2) {
                    Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3;
                    C1903150zW2 t2 = c1903150zW2;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.LIZ() != 0 && (function3 = c16pxZ42.f) != null) {
                        function3.invoke("request_biz_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/poi/user/trade/product/decision/update/"), TuplesKt.to("status_code", String.valueOf(t2.LIZ())), TuplesKt.to("status_msg", t2.LIZIZ()), TuplesKt.to("request_params", C02A9.LIZJ(c16qg)), TuplesKt.to("response_body", C02A9.LIZJ(t2))), null);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Boolean boolLJIIL;
        super.onDestroyView();
        HostServiceUtilsKt.LJJJJL().LIZIZ(getTraceSessionId());
        C20803116Ly.LIZLLL(getTraceSessionId());
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (boolLJIIL = c16pi.LJIIL()) == null || boolLJIIL.booleanValue()) {
            Iterator it = ((ArrayList) this.C3).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                HostServiceUtilsKt.LJJJJL().LIZIZ(str);
                C20803116Ly.LIZLLL(str);
            }
        }
        C207611165u.LIZJ(this);
        Iterator<T> it2 = V4.iterator();
        while (it2.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it2.next(), this.T4);
        }
        ViewTreeObserver viewTreeObserver = WV().getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.P4);
        }
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        ((C16QI) LifeServiceManager.LIZ(C16QI.class)).release();
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void yW() {
        boolean z;
        List<String> listLJJJJJL;
        String str = this.P0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = null;
        if (!z) {
            super.yW();
            C16PC c16pcY = Y();
            String str3 = this.v2;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonitorUUID");
            } else {
                str2 = str3;
            }
            c16pcY.LIZJ(this, str2, getTraceSessionId(), LLLZZIL().LIZ(), new GoodsDetailBizContainerFragment$request$1(this));
            C16PI c16pi = C16PK.LIZ;
            if (c16pi != null && (listLJJJJJL = c16pi.LJJJJJL()) != null) {
                for (String str4 : listLJJJJJL) {
                    if (str4 != null && str4.length() != 0) {
                        this.P3.put(str4, HostServiceUtilsKt.LJJJJZ().LIZLLL(str4));
                    }
                }
                return;
            }
            return;
        }
        LLLZZIL().LJFF("no_productid", null, null);
        PV().LJJLL().setValue(new Pair<>(2, 0));
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final DitoPage RV() {
        Map mapLJIJ;
        Map<String, Object> trackParams;
        String bizCode = null;
        if (this.p1) {
            return null;
        }
        C16O8 c16o8 = this.K4;
        if (c16o8 == null) {
            if (this.I4) {
                return null;
            }
            if (!bX()) {
                this.I4 = true;
                return null;
            }
            C16O8 c16o8LIZLLL = LLLLLLJ().LIZLLL(this);
            if (c16o8LIZLLL == null) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    interfaceC1912620zlJLJIIIIZZ.d("GDMainContainer", "getDefaultViewDitoPage: return null ");
                }
                this.I4 = true;
                return null;
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get real ditoPage cache!,needHookLifeCycle:");
                sb.append(c16o8LIZLLL.LIZIZ);
                interfaceC1912620zlJLJIIIIZZ2.d("GDMainContainer", StringBuilderCache.release(sb));
            }
            this.I4 = true;
            DitoPage ditoPageCopy = c16o8LIZLLL.LIZ;
            Map<String, DitoNode> mapLIZ = C1912290zkm.LIZ(ditoPageCopy, X2());
            if (mapLIZ != null) {
                ditoPageCopy = ditoPageCopy.copy(ditoPageCopy.pageInfo, ditoPageCopy.layout, mapLIZ);
            }
            this.K4 = new C16O8(ditoPageCopy, c16o8LIZLLL.LIZIZ, c16o8LIZLLL.LIZJ, c16o8LIZLLL.LIZLLL);
            InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(PW());
            interfaceC20812516PoLLLZZIL.LIZLLL(linkedHashMap);
            PV().LJJJJZI(2, "gd_got_default_dito_page_info").setValue(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("cache_and_hook_life_cycle", Boolean.valueOf(c16o8LIZLLL.LIZIZ)), TuplesKt.to("cache_page_scene", c16o8LIZLLL.LIZJ), TuplesKt.to("cache_page_secondary_source", c16o8LIZLLL.LIZLLL))));
            z4().e.put("use_cache_dito_page", Boolean.TRUE);
            z4().e.put("cache_and_hook_life_cycle", Boolean.valueOf(c16o8LIZLLL.LIZIZ));
            if (!c16o8LIZLLL.LIZIZ) {
                InterfaceC20812516Po interfaceC20812516PoLLLZZIL2 = LLLZZIL();
                DitoPageInfo pageInfo = ditoPageCopy.getPageInfo();
                if (pageInfo != null && (trackParams = pageInfo.getTrackParams()) != null) {
                    mapLJIJ = C1912220zkf.LJIJ(trackParams);
                } else {
                    mapLJIJ = null;
                }
                DitoPageInfo pageInfo2 = ditoPageCopy.getPageInfo();
                if (pageInfo2 != null) {
                    bizCode = pageInfo2.getBizCode();
                }
                interfaceC20812516PoLLLZZIL2.LJI(bizCode, false, mapLJIJ, new HashMap());
            }
            HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
            HostServiceUtilsKt.LJIIZILJ().LIZLLL();
            return ditoPageCopy;
        }
        return c16o8.LIZ;
    }

    public final int TW() {
        String str;
        if (!LW()) {
            return 0;
        }
        InterfaceC1915280zpb interfaceC1915280zpbLJIJ = HostServiceUtilsKt.LJIJ();
        DuxWindowAdaptManager.INSTANCE.getClass();
        DuxWindowAdaptManager.LJI(null);
        DuxWindowAdaptManager.LJI(null);
        boolean zLJIL = interfaceC1915280zpbLJIJ.LJIL();
        Map<String, String> map = this.g1;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("native_enter_click_type");
        } else {
            str = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(str, "feed_anchor", false, 2, null) && !zLJIL) {
            return 0;
        }
        if (MW()) {
            return HostServiceUtilsKt.LJIJ().LIZ();
        }
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(new BreakPointConfig(getContext()));
        if (HostServiceUtilsKt.LJIJ().isFoldDevice()) {
            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL)) {
                if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ)) {
                    return C1906080zal.LIZIZ(375);
                }
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                    return C1906080zal.LIZIZ(390);
                }
                return C1906080zal.LIZIZ(390);
            }
            return DuxWindowAdaptManager.LJI(null).LIZJ;
        }
        if (!HostServiceUtilsKt.LJIJ().isPad()) {
            return 0;
        }
        if (!HostServiceUtilsKt.LJIJ().LIZIZ()) {
            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ)) {
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                    return C1906080zal.LIZIZ(540);
                }
                return C1906080zal.LIZIZ(620);
            }
            return C1906080zal.LIZIZ(540);
        }
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ)) {
            if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                return C1906080zal.LIZIZ(540);
            }
            return C1906080zal.LIZIZ(390);
        }
        return C1906080zal.LIZIZ(390);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final List<AbsDitoPlugin> jW() throws JSONException {
        C0UVD c0uvdLJIL;
        C0UVD c0uvdLJIL2;
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 102);
        int iLIZIZ = 0;
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GoodsFmpPlugin(aLambdaS873S0100000_42, new ALambdaS873S0100000_42(this, 101)), new JatoHardwareBoostPlugin(), new LynxTemplateDecodePlugin(LifeLynxOptExperiment.LIZ().LIZJ()), new GoodsDetailLifecyclePlugin(), new GoodsDetailAsyncInflaterPlugin());
        String string = null;
        List<AbsDitoPlugin> listLIZ = HostServiceUtilsKt.LJJJZ().LIZ(Boolean.valueOf(this.H0), null);
        if (listLIZ != null) {
            listMutableListOf.addAll(listLIZ);
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("is_full")) {
            listMutableListOf.add(new ShowFloatWindowPlugin(getArguments()));
        }
        MutableLiveData mutableLiveDataLJJJJZI = PV().LJJJJZI(1, "dito_fmp_biz_code");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz_code", this.l4);
        mutableLiveDataLJJJJZI.setValue(jSONObject);
        MutableLiveData mutableLiveDataLJJJJZI2 = PV().LJJJJZI(1, "dito_fmp_router_mode");
        JSONObject jSONObject2 = new JSONObject();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("router_mode");
        }
        jSONObject2.put("router_mode", string);
        mutableLiveDataLJJJJZI2.setValue(jSONObject2);
        if (C16PK.LJFF()) {
            listMutableListOf.add(new GoodsDetailNoActionPlugin(aLambdaS873S0100000_42, new ALambdaS915S0100000_31(this, 115)));
        }
        List<AbsDitoPlugin> listLIZIZ = k3().LIZIZ(this);
        if (listLIZIZ != null) {
            for (AbsDitoPlugin absDitoPlugin : listLIZIZ) {
                if (absDitoPlugin instanceof AbsBizDitoPlugin) {
                    absDitoPlugin.getClass();
                }
                if (absDitoPlugin instanceof GoodsDetailAbsBizDitoPlugin) {
                    absDitoPlugin.getClass();
                }
            }
            listMutableListOf.addAll(listLIZIZ);
        }
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (c0uvdLJIL = c16pi.LJIL()) != null && Intrinsics.areEqual(c0uvdLJIL.LIZ(), Boolean.TRUE)) {
            if (c16pi != null && (c0uvdLJIL2 = c16pi.LJIL()) != null) {
                iLIZIZ = c0uvdLJIL2.LIZIZ();
            }
            if (new SecureRandom().nextInt(100) > iLIZIZ) {
                listMutableListOf.add(new GoodsParamsValidatorPlugin(getArguments()));
            }
        }
        listMutableListOf.add(new GoodsDetailStayTimePlugin(LLLZZIL()));
        return listMutableListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final Map<String, String> XW() {
        C20814516Qi c20814516Qi;
        ?? EmptyMap;
        boolean z;
        Map<String, String> map = (Map) HostServiceUtilsKt.LJJIJLIJ().LJIILIIL(this.g1);
        if (map != null) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预请求map: ");
            sb.append(GsonProtectorUtils.toJson(C02A8.LIZIZ(), map));
            interfaceC1912620zlJLJIIIIZZ.i("预请求-", StringBuilderCache.release(sb));
            return map;
        }
        Map<String, String> mapLIZ = C1501880p4p.LIZ(this.g1, new ALambdaS926S0100000_42(this, 132));
        if (!C16PK.LIZJ() && (c20814516Qi = this.R4) != null) {
            if (!c20814516Qi.LIZJ.isEmpty()) {
                ArrayList<C20814616Qj> arrayList = c20814516Qi.LIZJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<C20814616Qj> it = arrayList.iterator();
                while (it.hasNext()) {
                    C20814616Qj next = it.next();
                    int i = next.LIZLLL;
                    Map<String, ? extends Object> map2 = next.LJ;
                    if (map2 != null) {
                        for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (key.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z && value != null) {
                                Pair pair = (Pair) linkedHashMap.get(key);
                                if (pair == null) {
                                    linkedHashMap.put(key, TuplesKt.to(Integer.valueOf(i), value));
                                } else if (((Number) pair.getFirst()).intValue() > i) {
                                    linkedHashMap.put(key, TuplesKt.to(Integer.valueOf(i), value));
                                } else if (((Number) pair.getFirst()).intValue() == i) {
                                    HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
                                    if (c20814516Qi.LIZLLL == null) {
                                        c20814516Qi.LIZLLL = new C1907370zcq();
                                    }
                                    C1907370zcq c1907370zcq = c20814516Qi.LIZLLL;
                                    if (c1907370zcq != null) {
                                        c1907370zcq.LIZ("request_params_merge_conflict", "", MapsKt__MapsKt.mapOf(TuplesKt.to("product_id", c20814516Qi.LIZ), TuplesKt.to("key", key), TuplesKt.to("priority", String.valueOf(next.LIZLLL)), TuplesKt.to("component_id", next.LIZIZ)));
                                    }
                                }
                            }
                        }
                    }
                }
                EmptyMap = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    EmptyMap.put(entry2.getKey(), ((Pair) entry2.getValue()).getSecond());
                }
            } else {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
            if (EmptyMap != 0) {
                Iterator it2 = EmptyMap.entrySet().iterator();
                while (it2.hasNext()) {
                    String str = (String) ((Map.Entry) it2.next()).getKey();
                    C1022990ccQ.LIZJ(str, C1022990ccQ.LIZ(EmptyMap, str), mapLIZ);
                }
            }
        }
        for (Map.Entry entry3 : ((LinkedHashMap) this.v1).entrySet()) {
            C1022990ccQ.LIZJ((String) entry3.getKey(), (String) entry3.getValue(), mapLIZ);
        }
        if (!C16PK.LIZJ() && C966860b9t.LIZ()) {
            C16VJ.LIZ(getTraceSessionId(), mapLIZ);
        }
        String str2 = (String) ((LinkedHashMap) mapLIZ).get("request_params");
        if (str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                for (Map.Entry entry4 : ((LinkedHashMap) this.u1).entrySet()) {
                    C1022990ccQ.LIZIZ((String) entry4.getKey(), entry4.getValue(), jSONObject);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "requestParams.toString()");
                mapLIZ.put("request_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return mapLIZ;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.goo4", "grep", "org/json/JSONException", ProfileManager.VERSION);
                new C1907370zcq().LIZ("request_params_append_error", Log.getStackTraceString(e), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", e.getMessage())));
            }
        }
        return mapLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final C1909880zgt wV() {
        String str;
        boolean z;
        long jElapsedRealtime;
        Pair pair;
        boolean z2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String strLIZ;
        Object obj6;
        String string;
        C16Q5 c16q5Remove;
        Map<String, String> map = this.g1;
        Uri uri = null;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("hide_nav_bar");
        } else {
            str = null;
        }
        boolean zEquals = TextUtils.equals(str, ProfileManager.VERSION);
        if (!this.H0 && zEquals) {
            z = false;
        } else {
            z = true;
        }
        this.H1 = z;
        boolean z3 = !LW();
        String str2 = this.v2;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonitorUUID");
            str2 = null;
        }
        long jCa = Ca();
        if (this.u2 == 0) {
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.u2;
        }
        C1906350zbC c1906350zbC = new C1906350zbC(str2, jCa, jElapsedRealtime, 0L, 8);
        C1916690zrs c1916690zrsUW = UW(null);
        DitoScrollConfig ditoScrollConfig = DitoScrollConfig.HEADER_FOOTER;
        if (cX()) {
            pair = null;
        } else {
            pair = new Pair("goods_detail_status_view", new DitoPageStatusData(true, "", "", "", "", Boolean.FALSE, 0, 0, true));
        }
        C1909900zgv c1909900zgv = new C1909900zgv(pair, null, null, z3, true, true, 606);
        if (HostServiceUtilsKt.LJIJJ().LIZ("goods_detail_disable_post_body", 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1909880zgt c1909880zgt = new C1909880zgt("goods_detail_page", c1916690zrsUW, null, null, null, c1906350zbC, ditoScrollConfig, c1909900zgv, false, false, !z2, false, 228572);
        ConcurrentHashMap<String, String> concurrentHashMap = c1909880zgt.LJIIJ;
        Map<String, String> map2 = this.g1;
        String str3 = "";
        if (map2 == null || (obj = ((LinkedHashMap) map2).get("enter_from")) == null) {
            obj = "";
        }
        concurrentHashMap.put("enter_from", obj);
        ConcurrentHashMap<String, String> concurrentHashMap2 = c1909880zgt.LJIIJ;
        Map<String, String> map3 = this.g1;
        if (map3 == null || (obj2 = ((LinkedHashMap) map3).get("detail_enter_page")) == null) {
            obj2 = "";
        }
        concurrentHashMap2.put("detail_enter_page", obj2);
        ConcurrentHashMap<String, String> concurrentHashMap3 = c1909880zgt.LJIIJ;
        Map<String, String> map4 = this.g1;
        if (map4 == null || (obj3 = ((LinkedHashMap) map4).get("detail_enter_method")) == null) {
            obj3 = "";
        }
        concurrentHashMap3.put("detail_enter_method", obj3);
        ConcurrentHashMap<String, String> concurrentHashMap4 = c1909880zgt.LJIIJ;
        Map<String, String> map5 = this.g1;
        if (map5 == null || (obj4 = ((LinkedHashMap) map5).get("activity_id")) == null) {
            obj4 = "";
        }
        concurrentHashMap4.put("product_id", obj4);
        ConcurrentHashMap<String, String> concurrentHashMap5 = c1909880zgt.LJIIJ;
        Map<String, String> map6 = this.g1;
        if (map6 == null || (obj5 = ((LinkedHashMap) map6).get("poi_id")) == null) {
            obj5 = "";
        }
        concurrentHashMap5.put("poi_id", obj5);
        c1909880zgt.LJIIJ.put("is_pop", this.f8024X);
        Bundle arguments = getArguments();
        if (arguments == null || (strLIZ = arguments.getString("dito_trace_session_id")) == null) {
            strLIZ = HostServiceUtilsKt.LJJJJL().LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(strLIZ, "arguments?.getString(Dit…ionService().generateId()");
        c1909880zgt.LJIIJ.put("dito_trace_session_id", strLIZ);
        ConcurrentHashMap<String, String> concurrentHashMap6 = c1909880zgt.LJIIJ;
        Map<String, String> map7 = this.g1;
        if (map7 == null || (obj6 = ((LinkedHashMap) map7).get("life_mall_sub_page")) == null) {
            obj6 = "";
        }
        concurrentHashMap6.put("life_mall_sub_page", obj6);
        z4().f = new ALambdaS1026S0100000_42(this, 5);
        Map<String, String> map8 = this.g1;
        if (map8 != null) {
            for (Map.Entry entry : ((LinkedHashMap) map8).entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    c1909880zgt.LJIIL.put(entry.getKey(), value);
                }
            }
        }
        if (!C16PK.LIZJ() && (c16q5Remove = C16VJ.LIZ.remove(strLIZ)) != null) {
            String str4 = c16q5Remove.LIZIZ;
            if (str4 != null && str4.length() != 0) {
                eW().B.put("cj_duration", str4);
            }
            String str5 = c16q5Remove.LIZ;
            if (str5 != null && str5.length() != 0) {
                eW().B.put("cj_error", str5);
            }
        }
        Map<String, String> map9 = this.g1;
        if (map9 != null) {
            c1909880zgt.LJIIJJI.put("goods_detail_schema_params", map9);
        }
        c1909880zgt.LJIIJJI.put("goods_detail_net_viewmodel", z4());
        c1909880zgt.LJIIJJI.put("view_screen_is_full", Boolean.valueOf(this.H0));
        c1909880zgt.LJIIJJI.put("view_screen_include_full_in_popup", Boolean.valueOf(this.L0));
        ConcurrentHashMap<String, Object> concurrentHashMap7 = c1909880zgt.LJIIJJI;
        String str6 = this.l4;
        if (str6 == null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("router_uri")) != null) {
                uri = Uri.parse(string);
            }
            String strLIZIZ = C16GP.LIZIZ(uri);
            if (strLIZIZ != null) {
                str3 = strLIZIZ;
            }
        } else {
            str3 = str6;
        }
        concurrentHashMap7.put("dito_biz_code", str3);
        C16PT c16ptK3 = k3();
        c16ptK3.LIZ(this);
        GoodsDetailBizContainerActionProvider goodsDetailBizContainerActionProviderLIZJ = c16ptK3.LIZJ(this);
        if (goodsDetailBizContainerActionProviderLIZJ != null) {
            this.x4 = goodsDetailBizContainerActionProviderLIZJ;
            c1909880zgt.LJII.add(goodsDetailBizContainerActionProviderLIZJ);
        }
        List<InterfaceC1908820zfB> list = c1909880zgt.LIZJ;
        final C16RK c16rk = this.D4;
        list.add(new InterfaceC1908820zfB(this, c16rk) { // from class: X.16P7
            public final Map<String, C1906260zb3> LIZ;

            @Override // X.InterfaceC1908820zfB
            public final Map<String, C1906260zb3> LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1908820zfB
            public final BaseDitoModel<?> LIZJ(DitoViewModel ditoViewModel, C1910330zhc c1910330zhc) {
                return C1908930zfM.LIZ(ditoViewModel, c1910330zhc, this);
            }

            {
                Map<String, C1906260zb3> mapLIZIZ;
                Intrinsics.checkNotNullParameter(this, "goodsDetailContext");
                Intrinsics.checkNotNullParameter(c16rk, "renderStateManager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("navigationBar", new C1906260zb3(new ALambdaS979S0100000_42(this, 16), AFLambdaS457S0000000_42.get$arr$(9)));
                linkedHashMap.put("navigationBar-menu", new C1906260zb3(new ALambdaS979S0100000_42(this, 17), AFLambdaS457S0000000_42.get$arr$(10)));
                linkedHashMap.put("nativeDetailPayFooter", new C1906260zb3(new ALambdaS941S0100000_4(this, 10), AFLambdaS457S0000000_42.get$arr$(11)));
                linkedHashMap.put("lynx", new C1906260zb3(new ALambdaS354S0300000_42(this, this, c16rk, 1), AFLambdaS457S0000000_42.get$arr$(12)));
                linkedHashMap.put("goods_detail_status_view", new C1906260zb3(new ALambdaS979S0100000_42(this, 18), AFLambdaS450S0000000_37.get$arr$(20)));
                linkedHashMap.put("card_wrapper", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(22), AFLambdaS436S0000000_23.get$arr$(14)));
                linkedHashMap.put("groupon_detail_content_header", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(23), AFLambdaS436S0000000_23.get$arr$(15)));
                linkedHashMap.put("groupon_detail_title", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(24), AFLambdaS436S0000000_23.get$arr$(16)));
                linkedHashMap.put("groupon_detail_common_content", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(25), AFLambdaS436S0000000_23.get$arr$(17)));
                linkedHashMap.put("groupon_detail_image", new C1906260zb3(AFLambdaS417S0000000_4.get$arr$(26), AFLambdaS436S0000000_23.get$arr$(18)));
                linkedHashMap.put("nativeHeadImage", new C1906260zb3(new ALambdaS960S0100000_23(this, 9), AFLambdaS436S0000000_23.get$arr$(19)));
                C16KB c16kbLJJJZ = HostServiceUtilsKt.LJJJZ();
                if (c16kbLJJJZ != null && (mapLIZIZ = c16kbLJJJZ.LIZIZ()) != null) {
                    linkedHashMap.putAll(mapLIZIZ);
                }
                this.LIZ = linkedHashMap;
            }

            @Override // X.InterfaceC1908820zfB
            public final BaseDitoView<?> LIZIZ(Context context, C1910330zhc treeNode, DitoViewModel viewModel, BaseDitoModel<?> model) {
                Integer num;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(model, "model");
                BaseDitoView<?> baseDitoViewLIZIZ = C1908930zfM.LIZIZ(this, context, treeNode, viewModel, model);
                if (model instanceof C20807116Nm) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) LynxDitoModel.LJIIJJI((LynxDitoModel) model), (CharSequence) "fmp_invalid", false, 2, (Object) null) && baseDitoViewLIZIZ != null) {
                        baseDitoViewLIZIZ.setTag(C1907580zdB.LIZIZ, Boolean.TRUE);
                    }
                } else if ((model instanceof C1018730cVY) && (num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("goodsdetail_head_image_fmp_invalid", Integer.TYPE, 0)) != null && num.intValue() == 1 && baseDitoViewLIZIZ != null) {
                    baseDitoViewLIZIZ.setTag(C1907580zdB.LIZIZ, Boolean.TRUE);
                    return baseDitoViewLIZIZ;
                }
                return baseDitoViewLIZIZ;
            }
        });
        c1909880zgt.LJI.add(new InterfaceC1910380zhh() { // from class: X.15uN
            public final List<DitoEventBus> LIZ = HostServiceUtilsKt.LJJJJLL().LJJIJIIJIL();

            @Override // X.InterfaceC1910380zhh
            public final void LIZ(DitoViewModel viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                for (DitoEventBus ditoEventBus : this.LIZ) {
                    ditoEventBus.getClass();
                    ditoEventBus.LIZ = viewModel;
                    EventBus.getDefault().register(ditoEventBus);
                    viewModel.g.LJJLIIIIJ().observeForever((Observer) ditoEventBus.LIZIZ.getValue());
                }
            }
        });
        return c1909880zgt;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0298 A[Catch: Exception -> 0x02b3, TryCatch #4 {Exception -> 0x02b3, blocks: (B:107:0x0292, B:109:0x0298, B:110:0x029d, B:111:0x02a3, B:113:0x02a9), top: B:188:0x0292 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a9 A[Catch: Exception -> 0x02b3, LOOP:3: B:111:0x02a3->B:113:0x02a9, LOOP_END, TRY_LEAVE, TryCatch #4 {Exception -> 0x02b3, blocks: (B:107:0x0292, B:109:0x0298, B:110:0x029d, B:111:0x02a3, B:113:0x02a9), top: B:188:0x0292 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03a4 A[Catch: Exception -> 0x03c5, TryCatch #2 {Exception -> 0x03c5, blocks: (B:154:0x039e, B:156:0x03a4, B:157:0x03a9, B:158:0x03af, B:160:0x03b5, B:161:0x03bf), top: B:184:0x039e }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03b5 A[Catch: Exception -> 0x03c5, LOOP:6: B:158:0x03af->B:160:0x03b5, LOOP_END, TryCatch #2 {Exception -> 0x03c5, blocks: (B:154:0x039e, B:156:0x03a4, B:157:0x03a9, B:158:0x03af, B:160:0x03b5, B:161:0x03bf), top: B:184:0x039e }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d0 A[PHI: r1
      0x01d0: PHI (r1v10 java.lang.String) = (r1v7 java.lang.String), (r1v11 java.lang.String) binds: [B:67:0x01ce, B:65:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da A[PHI: r1
      0x01da: PHI (r1v8 java.lang.String) = (r1v7 java.lang.String), (r1v10 java.lang.String) binds: [B:67:0x01ce, B:69:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment.onDestroy():void");
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC19513711Ga
    public final boolean LJJIJIIJI(String str) {
        return E3().LJJIJIIJI(str);
    }

    @Override // X.InterfaceC20822716Tm
    public final void Ty(final C16QM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C830980Wc1.LIZJ(new Runnable() { // from class: X.16Q1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!((ArrayList) this.a.H4).contains(listener)) {
                    ((ArrayList) this.a.H4).add(listener);
                }
            }
        });
    }

    @Override // X.InterfaceC20822716Tm
    public final void Xf(final C16QM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C830980Wc1.LIZJ(new Runnable() { // from class: X.16Q4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((ArrayList) this.a.H4).remove(listener);
            }
        });
    }

    @Override // X.C16RG
    public final void ag(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.U4;
        aheadLoadLynxManager.getClass();
        aheadLoadLynxManager.LJII.add(nodeTag);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final boolean FV(String apiPath) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        DitoViewModel.LJIJJ(eW(), UW(new C1916750zry(apiPath)), null, null, null, 30);
        return true;
    }

    @Override // X.C16RG
    public final IPoiLynxKitDelegate g9(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.U4;
        aheadLoadLynxManager.getClass();
        return aheadLoadLynxManager.LIZLLL.get(nodeTag);
    }

    @Override // X.C16RG
    public final boolean l9(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.U4;
        aheadLoadLynxManager.getClass();
        if (aheadLoadLynxManager.LIZ.get() > 1 || !aheadLoadLynxManager.LJI.contains(nodeTag)) {
            return false;
        }
        return true;
    }

    @Override // X.C16RG
    public final C1910780ziL ni(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.U4;
        aheadLoadLynxManager.getClass();
        return aheadLoadLynxManager.LJFF.get(nodeTag);
    }

    @Override // X.C16RG
    public final boolean ud(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.U4;
        aheadLoadLynxManager.getClass();
        return aheadLoadLynxManager.LJII.contains(nodeTag);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final String zW(String recoveryH5Url) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(recoveryH5Url, "recoveryH5Url");
        Uri uri = this.f8025Y;
        if (uri != null && (strLIZ = C1489640ol5.LIZ(uri, recoveryH5Url)) != null && C028N.LIZ(strLIZ)) {
            return strLIZ;
        }
        return recoveryH5Url;
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void GW(C1909660zgX requestBean) {
        Integer numLJJLIIIJILLIZJL;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        C16PI c16pi = C16PK.LIZ;
        C16PI c16pi2 = C16PK.LIZ;
        if (c16pi2 != null && (numLJJLIIIJILLIZJL = c16pi2.LJJLIIIJILLIZJL()) != null && numLJJLIIIJILLIZJL.intValue() == 1) {
            RecyclerView recyclerView2 = this.l;
            if ((recyclerView2 == null || recyclerView2.getLayoutManager() == null) && (recyclerView = this.l) != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                return;
            }
            return;
        }
        super.GW(requestBean);
    }

    public final C1916690zrs UW(C1916750zry c1916750zry) {
        return new C1916690zrs(C2(), LLLZZIL(), this, new GoodsDetailBizContainerFragment$getIDitoApiRequest$1(this), X2(), new ALambdaS515S0200000_42(this, c1916750zry, 27), new ALambdaS926S0100000_42(this, 130), c1916750zry);
    }

    public final void jX(DitoPage ditoPage) {
        String bizCode;
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
        Pair[] pairArr = new Pair[2];
        String str = this.m4;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("biz_code_in_schema", str);
        DitoPageInfo pageInfo = ditoPage.getPageInfo();
        if (pageInfo != null && (bizCode = pageInfo.getBizCode()) != null) {
            str2 = bizCode;
        }
        pairArr[1] = TuplesKt.to("biz_code_in_dito_response", str2);
        interfaceC20812516PoLLLZZIL.LJFF("goods_detail_biz_code_diff", null, MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        InterfaceC1914300zo1 interfaceC1914300zo1LJIIJ = HostServiceUtilsKt.LJIIJ();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        C20271314Dk c20271314DkLIZ = interfaceC1914300zo1LJIIJ.LIZ(fragmentActivityRequireActivity);
        this.Z = c20271314DkLIZ;
        if (c20271314DkLIZ != null) {
            c20271314DkLIZ.LIZJ(R.layout.__res_0x7f0d2d58);
            c20271314DkLIZ.LIZJ(R.layout.__res_0x7f0d2d59);
            c20271314DkLIZ.LIZJ(R.layout.__res_0x7f0d2d24);
            c20271314DkLIZ.LIZJ(R.layout.__res_0x7f0d2d26);
        }
    }

    @Override // com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Uri uri;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null && (string = arguments.getString("router_uri")) != null) {
            uri = Uri.parse(string);
        } else {
            uri = null;
        }
        String strLIZIZ = C16GP.LIZIZ(uri);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("biz_code_from_independent_request");
        }
        this.m4 = strLIZIZ;
        if (strLIZIZ == null) {
            strLIZIZ = string2;
        }
        this.l4 = strLIZIZ;
        this.n4 = string2;
        this.p4 = this.o4.LIZ(strLIZIZ);
        super.onAttach(context);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void wW(C1910330zhc ditoTreeNode) {
        Intrinsics.checkNotNullParameter(ditoTreeNode, "ditoTreeNode");
        DitoNode ditoNode = ditoTreeNode.LIZ;
        if (ditoNode != null) {
            Map<String, String> template = ditoNode.getTemplate();
            if (template != null && template.containsKey("priority")) {
                return;
            }
            Map<String, String> template2 = ditoNode.getTemplate();
            if (template2 == null) {
                template2 = MapsKt__MapsKt.emptyMap();
            }
            ditoNode.setTemplate(MapsKt__MapsKt.plus(template2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("priority", String.valueOf(LynxViewPriorityLoaderOld.LJIILLIIL)))));
        }
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C028N.LIZ(event.LIZ)) {
            X2().g.setValue(new C15OM("others", i7(), 3));
        }
        X2().a.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void AW(LayoutTypology layoutTypology) {
        if (this.H3.get() > 1) {
            return;
        }
        FrameLayout frameLayoutNV = NV();
        if (frameLayoutNV != null) {
            frameLayoutNV.setBackground(null);
        }
        InterfaceC1361680lQh<View> interfaceC1361680lQh = this.H2;
        if (interfaceC1361680lQh != null) {
            interfaceC1361680lQh.resetBehavior();
        }
        FrameLayout frameLayoutNV2 = NV();
        if (frameLayoutNV2 != null) {
            frameLayoutNV2.setOutlineProvider(null);
        }
        super.AW(layoutTypology);
        FrameLayout frameLayoutNV3 = NV();
        if (frameLayoutNV3 != null) {
            frameLayoutNV3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayoutNV3.getContext(), R.color.__res_0x7f060167));
        }
        kX(this.x2);
        initBehavior();
    }

    public final void NW(PreloadScene preloadScene) {
        Object objCreateFailure;
        String str;
        try {
            if (getActivity() != null) {
                E3().LJI(preloadScene, this);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.pd.con.goo4", "dopre1cact", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("status_msg", thM1869exceptionOrNullimpl.getMessage());
            int i = C20812716Pq.LIZ[preloadScene.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "project_detail_show_5s";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "onFmpComplete";
                }
            } else {
                str = "preCreate";
            }
            pairArr[1] = TuplesKt.to("method", str);
            interfaceC20812516PoLLLZZIL.LJFF("fragment_not_attached_to_an_activity.", null, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public final void kX(Integer num) {
        Object obj;
        int iLIZIZ;
        Map<String, String> map = this.g1;
        if (map != null) {
            obj = ((LinkedHashMap) map).get("fix_height");
        } else {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, ProfileManager.VERSION);
        if (!this.H0 && zAreEqual) {
            iLIZIZ = C1906080zal.LIZIZ(Float.valueOf(12.0f));
        } else if ((num != null && num.intValue() == 6) || this.H1 || (num != null && num.intValue() == 7)) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = C1906080zal.LIZIZ(Float.valueOf(12.0f));
        }
        this.V0 = Integer.valueOf(iLIZIZ);
        FrameLayout frameLayoutNV = NV();
        if (frameLayoutNV != null) {
            frameLayoutNV.setOutlineProvider(new C1828860xaD(iLIZIZ));
        }
        FrameLayout frameLayoutNV2 = NV();
        if (frameLayoutNV2 != null) {
            frameLayoutNV2.setClipToOutline(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void tW(Bundle bundle) {
        String str;
        ThreadLocal<String> threadLocal = C1903330zWK.LIZIZ;
        String string = threadLocal.get();
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        }
        this.v2 = string;
        threadLocal.remove();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string2 = arguments.getString("router_uri");
            if (string2 != null) {
                Uri uri = Uri.parse(string2);
                this.f8025Y = uri;
                KW(uri, null);
            }
            this.H0 = arguments.getBoolean("is_full");
            this.L0 = arguments.getBoolean("behavior_influence_all_page");
            if (this.H0) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.f8024X = str;
            this.u2 = arguments.getLong("launch_timestamps");
        }
        NW(PreloadScene.ENTER_PAGE);
        for (Object ditoActionInterceptor : (List) this.k4.getValue()) {
            DitoActionManager ditoActionManager = eW().i;
            ditoActionManager.getClass();
            Intrinsics.checkNotNullParameter(ditoActionInterceptor, "ditoActionInterceptor");
            if (ditoActionManager.LIZLLL == null) {
                ditoActionManager.LIZLLL = new ArrayList();
            }
            List<InterfaceC1912080zkR> list = ditoActionManager.LIZLLL;
            if (list != 0) {
                list.add(ditoActionInterceptor);
            }
        }
        this.g2 = VW();
        this.p2 = new C16T2(new C16QK(Y()), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eX(String str) throws JSONException {
        Object obj;
        Boolean boolLJIIL;
        Boolean boolLJJIZ;
        Object lifeExtraInfo;
        Integer numLJIIJ;
        Map<String, Object> data;
        DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ(eW());
        if (ditoPageInfoLIZ != null && (data = ditoPageInfoLIZ.getData()) != null) {
            obj = data.get("forbidden_project_detail_show");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION) || this.V1) {
            return;
        }
        this.y2 = SystemClock.elapsedRealtime();
        this.V1 = true;
        DitoPage ditoPage = this.L4;
        if (ditoPage != null) {
            hX(ditoPage, false);
        }
        HashMap<String, String> inputParam = LLLZZIL().LIZ();
        if (str != null) {
            ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 15);
            Intrinsics.checkNotNullParameter(inputParam, "inputParam");
            C16PI c16pi = C16PK.LIZ;
            if (c16pi == null || (numLJIIJ = c16pi.LJIIJ()) == null || numLJIIJ.intValue() == 1) {
                inputParam.put("project_detail_res_from", str);
                aLambdaS979S0100000_42.invoke("project_detail_res_from", str);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("project_detail_res_from", str);
                String str2 = (String) inputParam.get("life_extra_info");
                if (str2 != 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        ExtKt.merge(jSONObject2, jSONObject, true);
                        lifeExtraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Result.m1866constructorimpl(lifeExtraInfo);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.pd.ut.goo59", "injpne", "java/lang/Throwable", ProfileManager.VERSION);
                        lifeExtraInfo = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(lifeExtraInfo);
                    }
                    if (Result.m1872isFailureimpl(lifeExtraInfo) || lifeExtraInfo == null) {
                        jSONObject = str2;
                        lifeExtraInfo = jSONObject.toString();
                    }
                    Intrinsics.checkNotNullExpressionValue(lifeExtraInfo, "lifeExtraInfo");
                    inputParam.put("life_extra_info", lifeExtraInfo);
                    aLambdaS979S0100000_42.invoke("life_extra_info", lifeExtraInfo);
                } else {
                    lifeExtraInfo = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(lifeExtraInfo, "lifeExtraInfo");
                    inputParam.put("life_extra_info", lifeExtraInfo);
                    aLambdaS979S0100000_42.invoke("life_extra_info", lifeExtraInfo);
                }
            }
        }
        C1909880zgt c1909880zgtCW = cW();
        C1022990ccQ.LIZLLL(inputParam, "page", c1909880zgtCW.LIZ);
        for (Map.Entry<String, String> entry : c1909880zgtCW.LJIIJ.entrySet()) {
            C1022990ccQ.LIZLLL(inputParam, entry.getKey(), entry.getValue());
        }
        C1022990ccQ.LIZLLL(inputParam, "total_duration", String.valueOf(SystemClock.elapsedRealtime() - c1909880zgtCW.LJFF.LIZIZ));
        C16PI c16pi2 = C16PK.LIZ;
        if (c16pi2 == null || (boolLJJIZ = c16pi2.LJJIZ()) == null || boolLJJIZ.booleanValue()) {
            InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
            String str3 = this.b1;
            if (str3 == null || TextUtils.isEmpty(str3)) {
                str3 = "project_detail_show";
            }
            interfaceC20812516PoLLLZZIL.LJIIIIZZ(str3, inputParam, new ALambdaS921S0100000_37(this, 259));
            if (c16pi2 == null || (boolLJIIL = c16pi2.LJIIL()) == null || boolLJIIL.booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("project_detail_show_params_");
                sb.append(getTraceSessionId());
                String strRelease = StringBuilderCache.release(sb);
                ((ArrayList) this.C3).add(strRelease);
                HostServiceUtilsKt.LJJJJL().LJI(strRelease, inputParam, null);
                C207611165u.LIZ(new C20813716Qa(getTraceSessionId()));
            }
            InterfaceC20812516Po interfaceC20812516PoLLLZZIL2 = LLLZZIL();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("event_type", "oto_stay_time");
            interfaceC20812516PoLLLZZIL2.LIZJ("groupon_detail_show", "groupon_payment", jSONObject3);
            this.P1 = Observable.just("").delay(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS129S0100000_42(this, 32), new Consumer() { // from class: X.04Ys
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj2) {
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OW(PublishEvent publishEvent) {
        boolean z;
        HashMap map;
        Map<String, Object> map2;
        Object obj;
        Object obj2;
        Map<String, Object> map3;
        Map<String, Object> map4;
        AheadLoadLynxManager aheadLoadLynxManager = this.U4;
        Iterator<String> it = aheadLoadLynxManager.LJI.iterator();
        while (it.hasNext()) {
            String next = it.next();
            IPoiLynxKitDelegate iPoiLynxKitDelegate = aheadLoadLynxManager.LIZLLL.get(next);
            List<ICubeListener> list = aheadLoadLynxManager.LJ.get(next);
            if (list != null) {
                for (ICubeListener iCubeListener : list) {
                    if (iPoiLynxKitDelegate != null) {
                        iPoiLynxKitDelegate.removeCubeListener(iCubeListener);
                    }
                }
            }
        }
        PV().LJJJJZI(1, "refreshGoodsDetail").setValue(new JSONObject());
        Map<String, Object> mapParams = publishEvent.params();
        if (mapParams != null && (map4 = PublishEventKt.getMap(mapParams, "request_addition_params")) != null) {
            ((LinkedHashMap) this.v1).clear();
            Iterator<Map.Entry<String, Object>> it2 = map4.entrySet().iterator();
            while (it2.hasNext()) {
                String key = it2.next().getKey();
                C1022990ccQ.LIZJ(key, C1022990ccQ.LIZ(map4, key), this.v1);
            }
        }
        Map<String, Object> mapParams2 = publishEvent.params();
        String str = "";
        if (mapParams2 != null && (map2 = PublishEventKt.getMap(mapParams2, "session_addition_params")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ((LinkedHashMap) this.x1).clear();
            Iterator<Map.Entry<String, Object>> it3 = map2.entrySet().iterator();
            while (it3.hasNext()) {
                String key2 = it3.next().getKey();
                C1022990ccQ.LIZJ(key2, C1022990ccQ.LIZ(map2, key2), linkedHashMap);
                C1022990ccQ.LIZJ(key2, C1022990ccQ.LIZ(map2, key2), this.x1);
            }
            KW(this.f8025Y, linkedHashMap);
            InterfaceC1493080oqd interfaceC1493080oqdLJJJJL = HostServiceUtilsKt.LJJJJL();
            String traceSessionId = getTraceSessionId();
            Map<String, Object> mapParams3 = publishEvent.params();
            if (mapParams3 != null && (map3 = PublishEventKt.getMap(mapParams3, "session_addition_params")) != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, Object> entry : map3.entrySet()) {
                    Pair pair = TuplesKt.to(entry.getKey(), entry.getValue().toString());
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                MapsKt.toMap(arrayList, new HashMap());
            } else {
                new HashMap();
            }
            interfaceC1493080oqdLJJJJL.LJFF(traceSessionId, "refresh_goods_detail");
            ConcurrentHashMap<String, String> concurrentHashMap = eW().z;
            Map<String, String> map5 = this.g1;
            if (map5 == null || (obj = ((LinkedHashMap) map5).get("enter_from")) == null) {
                obj = "";
            }
            concurrentHashMap.put("enter_from", obj);
            ConcurrentHashMap<String, String> concurrentHashMap2 = eW().z;
            Map<String, String> map6 = this.g1;
            if (map6 == null || (obj2 = ((LinkedHashMap) map6).get("activity_id")) == null) {
                obj2 = "";
            }
            concurrentHashMap2.put("product_id", obj2);
            z = true;
        } else {
            z = false;
        }
        this.B4.e = true;
        Map<String, Object> mapParams4 = publishEvent.params();
        if (mapParams4 != null && PublishEventKt.getBoolean(mapParams4, "is_new_goods_detail", false)) {
            HostServiceUtilsKt.LJJJJL().LIZIZ(getTraceSessionId());
            C20803116Ly.LIZLLL(getTraceSessionId());
            eW().z.put("dito_trace_session_id", HostServiceUtilsKt.LJJJJL().LIZ());
            eW().B.clear();
            Map<String, String> map7 = this.g1;
            if (map7 != null) {
                for (Map.Entry entry2 : ((LinkedHashMap) map7).entrySet()) {
                    Object value = entry2.getValue();
                    if (value != null) {
                        eW().B.put(entry2.getKey(), value);
                    }
                }
            }
            String str2 = eW().z.get("dito_trace_session_id");
            if (str2 != null) {
                str = str2;
            }
            C20803116Ly.LIZJ(str);
            Map<String, String> map8 = this.g1;
            if (map8 != null) {
                map = new HashMap(map8);
            } else {
                map = new HashMap();
            }
            C20803116Ly.LJI(str, map);
            C16TP c16tp = this.g2;
            if (c16tp != null) {
                c16tp.reset();
            }
            this.g2 = VW();
            this.A4.reset();
            this.A4 = new C20825216Ul();
            fX();
            this.y2 = 0L;
            this.V1 = false;
            this.b2 = false;
        }
        if (z) {
            initData();
            aX();
        }
        yW();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) throws Throwable {
        String strLIZ;
        String strName;
        Map<String, Object> mapParams;
        Map<String, Object> map;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        int i;
        Object obj;
        String string10;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        NestedParentRecyclerView nestedParentRecyclerView;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapParams2 = event.params();
        Object obj11 = null;
        if (mapParams2 != null) {
            strLIZ = C1022990ccQ.LIZ(mapParams2, "trace_session_id");
        } else {
            strLIZ = null;
        }
        if (!Intrinsics.areEqual(strLIZ, getTraceSessionId()) || (strName = event.name()) == null) {
            return;
        }
        switch (strName.hashCode()) {
            case -1558363074:
                if (strName.equals("refresh_goods_detail")) {
                    if (this.K4 != null && !this.G3) {
                        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                        if (interfaceC1912620zlJLJIIIIZZ != null) {
                            interfaceC1912620zlJLJIIIIZZ.w("GDMainContainer", "receive refreshGoodsDetail request,but in default view state");
                        }
                        ((ArrayList) this.M4).add(event);
                        break;
                    } else {
                        OW(event);
                        break;
                    }
                }
                break;
            case -34955007:
                if (strName.equals("append_params_into_request_params") && (mapParams = event.params()) != null && (map = PublishEventKt.getMap(mapParams, "append_params")) != null) {
                    Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        C1022990ccQ.LIZJ(key, C1022990ccQ.LIZ(map, key), this.u1);
                    }
                    break;
                }
                break;
            case 1048157009:
                if (strName.equals("jump_to_goods_detail_album_page")) {
                    Map<String, Object> mapParams3 = event.params();
                    String str = "";
                    if (mapParams3 == null || (obj10 = mapParams3.get("poi_id")) == null || (string = obj10.toString()) == null) {
                        string = "";
                    }
                    Map<String, Object> mapParams4 = event.params();
                    if (mapParams4 == null || (obj9 = mapParams4.get("poi_name")) == null || (string2 = obj9.toString()) == null) {
                        string2 = "";
                    }
                    Map<String, Object> mapParams5 = event.params();
                    if (mapParams5 == null || (obj8 = mapParams5.get("poi_backend_type")) == null || (string3 = obj8.toString()) == null) {
                        string3 = "";
                    }
                    Map<String, Object> mapParams6 = event.params();
                    if (mapParams6 == null || (obj7 = mapParams6.get("product_id")) == null || (string4 = obj7.toString()) == null) {
                        string4 = "";
                    }
                    Map<String, Object> mapParams7 = event.params();
                    if (mapParams7 == null || (obj6 = mapParams7.get("trace_session_id")) == null || (string5 = obj6.toString()) == null) {
                        string5 = "";
                    }
                    Map<String, Object> mapParams8 = event.params();
                    if (mapParams8 == null || (obj5 = mapParams8.get("enter_from")) == null || (string6 = obj5.toString()) == null) {
                        string6 = "";
                    }
                    Map<String, Object> mapParams9 = event.params();
                    if (mapParams9 == null || (obj4 = mapParams9.get("enter_method")) == null || (string7 = obj4.toString()) == null) {
                        string7 = "";
                    }
                    Map<String, Object> mapParams10 = event.params();
                    if (mapParams10 == null || (obj3 = mapParams10.get("anchor_tab")) == null || (string8 = obj3.toString()) == null) {
                        string8 = "";
                    }
                    Map<String, Object> mapParams11 = event.params();
                    if (mapParams11 == null || (obj2 = mapParams11.get("anchor_index")) == null || (string9 = obj2.toString()) == null) {
                        string9 = "";
                    }
                    Map<String, Object> mapParams12 = event.params();
                    if (mapParams12 != null && (obj = mapParams12.get("extra_params")) != null && (string10 = obj.toString()) != null) {
                        str = string10;
                    }
                    try {
                        i = Integer.parseInt(string9);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.goo4", "opube", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        i = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("enter_from", "project_detail_page");
                    jSONObject.put("enter_method", "click_pic_tab");
                    jSONObject.put("product_id", string4);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
                    PoiAlbumParams poiAlbumParams = new PoiAlbumParams(string, string2, string6, string7, string3, string4, string5, 0, "", false, null, string8, false, i, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "", null, false, false, false, false, UGCMonitor.TYPE_PHOTO, null);
                    Context context = getContext();
                    Intent intent = new Intent(context, (Class<?>) CustomAlbumActivity.class);
                    intent.putExtra("custom_album_params", poiAlbumParams);
                    if (context != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        break;
                    }
                }
                break;
            case 1254865542:
                if (strName.equals("check_agreement_goods_detail")) {
                    qX();
                    break;
                }
                break;
            case 1362866241:
                if (strName.equals("close_goods_detail")) {
                    Map<String, Object> mapParams13 = event.params();
                    if (mapParams13 != null && PublishEventKt.getBoolean(mapParams13, "only_trigger_back_pressed", false)) {
                        C16ME c16me = this.P2;
                        if (c16me != null) {
                            c16me.LLIL();
                            break;
                        }
                    } else {
                        X2().a.setValue(Boolean.TRUE);
                        break;
                    }
                }
                break;
            case 1841344346:
                if (strName.equals("poi_add_recommend_expose") && (this.L1 instanceof NestedParentRecyclerView)) {
                    Map<String, Object> mapParams14 = event.params();
                    if (mapParams14 != null) {
                        obj11 = mapParams14.get("expose_config");
                    }
                    if (obj11 instanceof ArrayList) {
                        C20626215gf c20626215gf = new C20626215gf();
                        for (Object obj12 : (Iterable) obj11) {
                            if (obj12 != null && (obj12 instanceof HashMap)) {
                                Map map2 = (Map) obj12;
                                Object obj13 = map2.get("rate");
                                Object obj14 = map2.get("notice_name");
                                if ((obj13 instanceof Double) && (obj14 instanceof String)) {
                                    double dDoubleValue = ((Number) obj13).doubleValue();
                                    String noticeName = (String) obj14;
                                    Intrinsics.checkNotNullParameter(noticeName, "noticeName");
                                    ((ArrayList) c20626215gf.LIZ).add(new C20625715ga(dDoubleValue, noticeName));
                                }
                            }
                        }
                        RecyclerView recyclerView = this.L1;
                        if ((recyclerView instanceof NestedParentRecyclerView) && (nestedParentRecyclerView = (NestedParentRecyclerView) recyclerView) != null) {
                            ((ArrayList) c20626215gf.LIZ).add(new C20625715ga(0.0d, "poi_nested_scroll_pingback"));
                            nestedParentRecyclerView.setNestedBuilder(new C20626115ge(c20626215gf));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.C16RG
    public final IPoiLynxKitDelegate EK(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        return E3().LJII(this, cubeInternalSchemaModel, function1);
    }

    @Override // X.InterfaceC19513711Ga
    public final void LJJIZ(String str, Map<String, ? extends Object> rawDataWrapper) {
        Intrinsics.checkNotNullParameter(rawDataWrapper, "rawDataWrapper");
        E3().LJJIZ(str, rawDataWrapper);
    }

    @Override // X.C16RG
    public final IPoiLynxKitDelegate PO(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        return E3().LJFF(this, cubeInternalSchemaModel, function1);
    }

    @Override // X.InterfaceC1913150zmA
    public final void M2(Map traceDataMap, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(traceDataMap, "traceDataMap");
        traceDataMap.put("product_id", this.P0);
    }

    public final void KW(Uri uri, Map<String, String> map) {
        Map<String, String> mapLIZ = C16GP.LIZ(uri, map);
        this.g1 = mapLIZ;
        String str = (String) ((LinkedHashMap) mapLIZ).get("request_params");
        if (str == null) {
            str = "{}";
        }
        try {
            if (Intrinsics.areEqual(new JSONObject(str).optString("jump_to_middle_page"), ProfileManager.VERSION)) {
                this.p1 = true;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.goo4", "bupasp", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (this.p1) {
            mX();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void lX(int r5, android.view.ViewGroup r6) {
        /*
            r4 = this;
            if (r5 <= 0) goto L26
            r3 = 0
            if (r6 == 0) goto L27
            r0 = 2131373149(0x7f0a2c5d, float:1.8366381E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            if (r2 == 0) goto L28
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
        L12:
            boolean r0 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            if (r0 == 0) goto L21
            r3 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r3
            if (r3 == 0) goto L21
            r0 = 17
            r3.gravity = r0
            r3.width = r5
        L21:
            if (r2 == 0) goto L26
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r3)
        L26:
            return
        L27:
            r2 = r3
        L28:
            r1 = r3
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment.lX(int, android.view.ViewGroup):void");
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String eventName, JSONObject params) {
        NewGoodsDetailStatusView newGoodsDetailStatusView;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(params.optString("trace_session_id"), getTraceSessionId())) {
            return;
        }
        if (Intrinsics.areEqual(eventName, "poi_close_goods_detail")) {
            X2().a.setValue(Boolean.TRUE);
            return;
        }
        if (!Intrinsics.areEqual(eventName, "load_main_info_image_success") || (newGoodsDetailStatusView = this.E4) == null) {
            return;
        }
        newGoodsDetailStatusView.f8031J = true;
        if (newGoodsDetailStatusView.B != NewGoodsDetailStatusView.HideLoadingViewType.LYNX_SEND_BROADCAST || newGoodsDetailStatusView.H == 0) {
            return;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onComponentDidUpdate renderFinish=:");
            sb.append(System.currentTimeMillis() - newGoodsDetailStatusView.H);
            interfaceC1912620zlJLJIIIIZZ.d("NewGDSV", StringBuilderCache.release(sb));
        }
        newGoodsDetailStatusView.LJJJJIZL();
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final boolean oW(BaseDitoView<?> ditoView, BaseDitoModel<?> baseDitoModel) {
        String str;
        boolean zContains;
        List<String> listLJJJJL;
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        if (baseDitoModel != null) {
            str = baseDitoModel.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        String strLIZLLL = C1912220zkf.LIZLLL(eW());
        if (Intrinsics.areEqual(strLIZLLL, PoiBizCode.TRIP.bizCode)) {
            C966660b9Z c966660b9Z = C966620b9V.LIZJ;
            if (!c966660b9Z.LIZ.isEmpty()) {
                return CollectionsKt___CollectionsKt.contains(c966660b9Z.LIZ, str);
            }
            if (CollectionsKt___CollectionsKt.contains(c966660b9Z.LIZIZ, str)) {
                return false;
            }
            return true;
        }
        if (Intrinsics.areEqual(strLIZLLL, PoiBizCode.FOOD.bizCode)) {
            C16PI c16pi = C16PK.LIZ;
            if (c16pi == null || (listLJJJJL = c16pi.LJJJJL()) == null) {
                listLJJJJL = C16PK.LJII;
            }
            zContains = listLJJJJL.contains(str);
        } else {
            if (!Intrinsics.areEqual(strLIZLLL, PoiBizCode.DELIVER.bizCode)) {
                return true;
            }
            C1918130zuC c1918130zuC = C1918160zuF.LIZ;
            if (c1918130zuC.LIZ() == 1) {
                List<String> listLIZJ = c1918130zuC.LIZJ();
                if (listLIZJ == null) {
                    return false;
                }
                return listLIZJ.contains(str);
            }
            if (c1918130zuC.LIZ() != 2) {
                return false;
            }
            List<String> listLIZIZ = c1918130zuC.LIZIZ();
            if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                return true;
            }
            zContains = c1918130zuC.LIZIZ().contains(str);
        }
        return !zContains;
    }

    public final void hX(DitoPage ditoPage, boolean z) {
        String bizCode;
        String strJoinToString$default;
        Map<String, String> map;
        Context context;
        InterfaceC1914350zo6 interfaceC1914350zo6LJJJIL;
        Map<String, Object> trackParams;
        if (this.b2) {
            return;
        }
        this.b2 = true;
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = LLLZZIL();
        DitoPageInfo pageInfo = ditoPage.getPageInfo();
        Map mapLJIJ = null;
        if (pageInfo != null && (trackParams = pageInfo.getTrackParams()) != null) {
            mapLJIJ = C1912220zkf.LJIJ(trackParams);
        }
        DitoPageInfo pageInfo2 = ditoPage.getPageInfo();
        if (pageInfo2 == null || (bizCode = pageInfo2.getBizCode()) == null) {
            bizCode = this.l4;
        }
        interfaceC20812516PoLLLZZIL.LJI(bizCode, z, mapLJIJ, new HashMap(this.x1));
        J3().LJ(LLLZZIL());
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL2 = LLLZZIL();
        C15C7 c15c7LJIIIZ = interfaceC20812516PoLLLZZIL2.LJIIIZ();
        if (c15c7LJIIIZ != null) {
            List<C320230CaA> list = c15c7LJIIIZ.LIZ;
            List<C320230CaA> list2 = c15c7LJIIIZ.LIZIZ;
            if ((!list.isEmpty()) && (((map = this.g1) == null || ((LinkedHashMap) map).get("goods_mock_debug_label") == null) && (context = getContext()) != null && (interfaceC1914350zo6LJJJIL = HostServiceUtilsKt.LJJJIL()) != null)) {
                interfaceC1914350zo6LJJJIL.LIZLLL(context);
            }
            if (!list.isEmpty()) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("page", "goods_detail_page");
                String strJoinToString$default2 = "";
                if (list.isEmpty()) {
                    strJoinToString$default = "";
                } else {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C320230CaA) it.next()).LIZ());
                    }
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                pairArr[1] = TuplesKt.to("diffValKeyList", strJoinToString$default);
                if (!list2.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C320230CaA) it2.next()).LIZ());
                    }
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                pairArr[2] = TuplesKt.to("diffValKeyInBlackList", strJoinToString$default2);
                interfaceC20812516PoLLLZZIL2.LIZIZ("trackParamsConflictHappen", MapsKt__MapsKt.mapOf(pairArr));
            }
            if (!list2.isEmpty()) {
                Pair[] pairArr2 = new Pair[2];
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((C320230CaA) it3.next()).LIZ());
                }
                pairArr2[0] = TuplesKt.to("keyList", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                pairArr2[1] = TuplesKt.to("conflictDetail", C02A7.LIZIZ(list2));
                interfaceC20812516PoLLLZZIL2.LJFF("trackParamsInBlackListConflictHappen", null, MapsKt__MapsKt.mapOf(pairArr2));
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        ViewTreeObserver viewTreeObserver;
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif;
        DialogWithWindowVisibility dialog;
        Context context;
        int iIntValue;
        ViewGroup viewGroup;
        Integer numLJJIJLIJ;
        RecyclerView recyclerView;
        Window window;
        NestedParentRecyclerView nestedParentRecyclerView;
        Integer numLJIILIIL;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(view, "view");
        this.L1 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f91);
        this.F4 = (GoodsDetailInternalPopupView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6y);
        this.G4 = (GoodsDetailInternalPopupView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6x);
        FrameLayout frameLayoutNV = NV();
        if (frameLayoutNV != null) {
            frameLayoutNV.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060167));
        }
        RecyclerView recyclerView2 = this.L1;
        NewGoodsDetailStatusView.SkeletonViewType skeletonViewType = null;
        if (recyclerView2 != null) {
            Integer num = (Integer) HostServiceUtilsKt.LJJJJLI().LIZ(Integer.TYPE, null, "goods_detail_default_padding");
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            recyclerView2.setPadding(0, 0, 0, iIntValue2);
        }
        C16PI c16pi = C16PK.LIZ;
        if ((c16pi == null || (numLJIILIIL = c16pi.LJIILIIL()) == null || numLJIILIIL.intValue() == 1) && (viewTreeObserver = WV().getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.P4);
        }
        RecyclerView recyclerView3 = this.L1;
        if (recyclerView3 instanceof NestedParentRecyclerView) {
            C16WJ c16wj = (C16WJ) recyclerView3;
            if (c16wj != null) {
                c16wj.setTrackException(new ALambdaS1026S0100000_42(this, 6));
            }
            RecyclerView recyclerView4 = this.L1;
            if ((recyclerView4 instanceof NestedParentRecyclerView) && (nestedParentRecyclerView = (NestedParentRecyclerView) recyclerView4) != null) {
                C20626215gf c20626215gf = new C20626215gf();
                ((ArrayList) c20626215gf.LIZ).add(new C20625715ga(0.0d, "poi_nested_scroll_pingback"));
                nestedParentRecyclerView.setNestedBuilder(new C20626115ge(c20626215gf));
            }
        }
        if (this.H0) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            C0HJJ.LIZ(window);
        }
        aX();
        Boolean boolLIZ = E3().LIZIZ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && (recyclerView = this.L1) != null) {
            DefaultViewVisibilityDirector defaultViewVisibilityDirector = this.B4;
            if ((defaultViewVisibilityDirector instanceof DefaultViewVisibilityDirector) && defaultViewVisibilityDirector != null) {
                defaultViewVisibilityDirector.LIZJ(recyclerView);
            }
        }
        super.onViewCreated(view, bundle);
        kX(this.x2);
        X2().e.observe(this, new AObserverS259S0100000_29(this, 15));
        X2().f.observe(this, new AObserverS271S0100000_42(this, 8));
        z4().c.observe(this, new AObjectS149S0100000_9(this, 1));
        z4().a.observe(this, new AObserverS237S0100000_3(this, 27));
        eW().g.LJJLL().observe(this, new AObserverS271S0100000_42(this, 9));
        PV().LJJJJZI(1, "onOuterSpaceClick").observeForever(new AObserverS271S0100000_42(this, 10));
        PV().LJJLL().observe(this, new AObserverS259S0100000_29(this, 16));
        C1908140ze5.LIZ(PV(), "is_pop", this.f8024X);
        C1908140ze5.LIZ(PV(), "biz_code", this.l4);
        if (c16pi == null || !Intrinsics.areEqual(c16pi.LJJJ(), bool)) {
            qX();
        }
        initBehavior();
        if (cX() && !this.J4 && (context = getContext()) != null) {
            HostServiceUtilsKt.LJIIZILJ().LIZLLL();
            C16RK c16rk = this.D4;
            DitoPageStatusData ditoPageStatusData = new DitoPageStatusData(true, "", "", "", "", Boolean.FALSE, 0, 0, true);
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 103);
            Integer num2 = this.V0;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            NewGoodsDetailStatusView.SkeletonViewType skeletonViewTypeZW = ZW();
            NewGoodsDetailStatusView.HideLoadingViewType hideLoadingViewType = NewGoodsDetailStatusView.HideLoadingViewType.LYNX_REND_FINISH;
            if (ZW() != NewGoodsDetailStatusView.SkeletonViewType.NONE && c16pi != null && (numLJJIJLIJ = c16pi.LJJIJLIJ()) != null && numLJJIJLIJ.intValue() == 1) {
                hideLoadingViewType = NewGoodsDetailStatusView.HideLoadingViewType.LYNX_SEND_BROADCAST;
            }
            NewGoodsDetailStatusView newGoodsDetailStatusView = new NewGoodsDetailStatusView(context, this, c16rk, ditoPageStatusData, aLambdaS873S0100000_42, iIntValue, skeletonViewTypeZW, hideLoadingViewType, this);
            this.E4 = newGoodsDetailStatusView;
            newGoodsDetailStatusView.LJJJJI(eW(), null);
            NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.E4;
            if (newGoodsDetailStatusView2 != null) {
                skeletonViewType = newGoodsDetailStatusView2.getSkeletonViewType();
            }
            if (skeletonViewType == NewGoodsDetailStatusView.SkeletonViewType.NATIVE) {
                View view2 = getView();
                if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                    viewGroup.addView(this.E4);
                }
                NewGoodsDetailStatusView newGoodsDetailStatusView3 = this.E4;
                if (newGoodsDetailStatusView3 != null) {
                    newGoodsDetailStatusView3.setDismissCallback(new Runnable() { // from class: X.0lQi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CustomBottomBehavior customBottomBehaviorS0;
                            InterfaceC1361680lQh<View> interfaceC1361680lQh = this.a.H2;
                            if (interfaceC1361680lQh != null && (customBottomBehaviorS0 = interfaceC1361680lQh.S0()) != null) {
                                customBottomBehaviorS0.d = 1;
                            }
                        }
                    });
                }
            } else {
                FrameLayout frameLayoutSV = SV();
                if (frameLayoutSV != null) {
                    frameLayoutSV.addView(this.E4);
                }
            }
        }
        if (!this.H0 && (dialogInterfaceOnCancelListenerC1334380kif = this.M) != null && (dialog = dialogInterfaceOnCancelListenerC1334380kif.getDialog()) != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.16Pj
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    CustomBottomBehavior customBottomBehaviorLLIIJLIL;
                    if (i == 4 && keyEvent != null && keyEvent.getAction() == 0) {
                        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.a;
                        GoodsDetailInternalPopupController goodsDetailInternalPopupController = goodsDetailBizContainerFragment.O4;
                        if (goodsDetailInternalPopupController != null && goodsDetailInternalPopupController.LJIIL) {
                            goodsDetailInternalPopupController.LIZ();
                            this.a.iX();
                            return true;
                        }
                        InterfaceC1361680lQh<View> interfaceC1361680lQh = goodsDetailBizContainerFragment.H2;
                        if (interfaceC1361680lQh != null && (customBottomBehaviorLLIIJLIL = interfaceC1361680lQh.LLIIJLIL()) != null) {
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment2 = this.a;
                            if (goodsDetailBizContainerFragment2.nX()) {
                                C20814316Qg c20814316Qg = goodsDetailBizContainerFragment2.Q4;
                                if (c20814316Qg != null) {
                                    c20814316Qg.LIZIZ();
                                }
                                return true;
                            }
                            goodsDetailBizContainerFragment2.X2().g.setValue(new C15OM("others", goodsDetailBizContainerFragment2.i7(), 1));
                            customBottomBehaviorLLIIJLIL.setState(5);
                            return true;
                        }
                    }
                    return false;
                }
            });
        }
        if (!C16PK.LIZJ()) {
            this.Q4 = new C20814316Qg(getTraceSessionId());
            C20814316Qg c20814316Qg = this.Q4;
            if (c20814316Qg != null) {
                C1508910pGA.LJFF(c20814316Qg.LIZ, c20814316Qg, false);
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("subscribeDomain ");
                    sb.append(c20814316Qg.LIZ);
                    interfaceC1912620zlJLJIIIIZZ.i("BackInterceptManager", StringBuilderCache.release(sb));
                }
            }
            this.R4 = new C20814516Qi(getTraceSessionId(), this.P0);
            C20814516Qi c20814516Qi = this.R4;
            if (c20814516Qi != null) {
                C1508910pGA.LJFF(c20814516Qi.LIZIZ, c20814516Qi, false);
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("subscribeDomain ");
                    sb2.append(c20814516Qi.LIZIZ);
                    interfaceC1912620zlJLJIIIIZZ2.i("RefreshParamsManager", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment
    public final void uV(List ids, DitoViewModel viewModel, BaseDitoView ditoView) {
        String string;
        Map<String, Object> globalTrackParams;
        Object obj;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        if (Intrinsics.areEqual(C1912220zkf.LIZLLL(viewModel), PoiBizCode.TRIP.bizCode)) {
            DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ(viewModel);
            if (ditoPageInfoLIZ != null && (globalTrackParams = ditoPageInfoLIZ.getGlobalTrackParams()) != null && (obj = globalTrackParams.get("industry_biz_type")) != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            if (C028N.LIZ(string)) {
                ids.add(string);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, final ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C207611165u.LIZIZ(this);
        Iterator<T> it = V4.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.T4);
        }
        C207611165u.LIZ(new C1905980zab(this.y1, true));
        AnonymousClass0968 anonymousClass0968LJIJI = HostServiceUtilsKt.LJIJI();
        this.S4 = anonymousClass0968LJIJI;
        if (anonymousClass0968LJIJI != null) {
            anonymousClass0968LJIJI.LIZIZ(this);
        }
        eW().g.LJJIFFI().observe(this, new AObserverS267S0100000_37(this, 104));
        initData();
        if (LW()) {
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.16Q7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lX(this.a.TW(), viewGroup);
                    }
                });
            }
            FragmentActivity activity = getActivity();
            if (!(activity instanceof Context)) {
                activity = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((Context) activity);
            breakPointConfig.setOrientation(1);
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            ((C16QI) LifeServiceManager.LIZ(C16QI.class)).LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.16Pm
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    String str;
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    if (breakPointUpdate.LIZ == 1) {
                        Map<String, String> map = this.a.g1;
                        if (map != null) {
                            str = (String) ((LinkedHashMap) map).get("native_enter_click_type");
                        } else {
                            str = null;
                        }
                        if (StringsKt__StringsJVMKt.equals$default(str, "feed_anchor", false, 2, null)) {
                            this.a.X2().a.setValue(Boolean.TRUE);
                        }
                        final ViewGroup viewGroup2 = viewGroup;
                        if (viewGroup2 != null) {
                            final GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.a;
                            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.16Pv
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int iTW = goodsDetailBizContainerFragment.TW();
                                    goodsDetailBizContainerFragment.lX(iTW, viewGroup2);
                                    Iterator<C16QM> it2 = goodsDetailBizContainerFragment.H4.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().LIZIZ(iTW);
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    public final void JW(String str, C1916570zrg c1916570zrg, String str2, Map<String, String> map) {
        String str3;
        String str4;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("api_path", "/aweme/v2/poi/user/trade/product/info/");
        String str5 = null;
        if (c1916570zrg != null) {
            str3 = c1916570zrg.LIZLLL;
        } else {
            str3 = null;
        }
        pairArr[1] = TuplesKt.to("api_log_id", str3);
        if (c1916570zrg != null) {
            str4 = c1916570zrg.LIZ;
        } else {
            str4 = null;
        }
        pairArr[2] = TuplesKt.to("status_code", str4);
        if (c1916570zrg != null) {
            str5 = c1916570zrg.LIZIZ;
        }
        pairArr[3] = TuplesKt.to("status_msg", str5);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapMutableMapOf.put(entry.getKey(), entry.getValue());
            }
        }
        LLLZZIL().LJFF(str, str2, mapMutableMapOf);
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
    }
}
