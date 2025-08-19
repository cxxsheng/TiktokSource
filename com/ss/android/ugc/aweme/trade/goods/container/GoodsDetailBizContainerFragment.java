package com.ss.android.ugc.aweme.trade.goods.container;

import X.C01BF;
import X.C01YF;
import X.C02NN;
import X.C041T;
import X.C08JZ;
import X.C0HJI;
import X.C1001440c3f;
import X.C1022980ccP;
import X.C1180380giH;
import X.C1180390giI;
import X.C1489630ol4;
import X.C1501900p4r;
import X.C15C7;
import X.C15ON;
import X.C167H;
import X.C16GN;
import X.C16MR;
import X.C16MT;
import X.C16O9;
import X.C16OO;
import X.C16OP;
import X.C16PI;
import X.C16PJ;
import X.C16PL;
import X.C16Q2;
import X.C16Q6;
import X.C16QH;
import X.C16QL;
import X.C16QN;
import X.C16RF;
import X.C16RH;
import X.C16T3;
import X.C16TR;
import X.C16VK;
import X.C16WK;
import X.C1903170zW4;
import X.C1903340zWL;
import X.C1905980zab;
import X.C1906420zbJ;
import X.C1908530zei;
import X.C1908580zen;
import X.C1908960zfP;
import X.C1909670zgY;
import X.C1909870zgs;
import X.C1909890zgu;
import X.C1910770ziK;
import X.C1912300zkn;
import X.C1915910zqc;
import X.C1916580zrh;
import X.C1916760zrz;
import X.C1EBG;
import X.C20625515gY;
import X.C20626415gh;
import X.C20626515gi;
import X.C20802816Lv;
import X.C20811116Pa;
import X.C20812916Ps;
import X.C20813516Py;
import X.C20813716Qa;
import X.C20814216Qf;
import X.C20814416Qh;
import X.C20814716Qk;
import X.C20814916Qm;
import X.C20825316Um;
import X.C2157808Qr;
import X.C2283108qI;
import X.C2321981Fo1;
import X.C2401111IsM;
import X.C320230CaA;
import X.C408300Fsv;
import X.C518790KGc;
import X.C605302Ho;
import X.C673850QOm;
import X.C807920Vfv;
import X.C817760Vvn;
import X.C895903Vi;
import X.C966870b9u;
import X.DialogInterfaceOnCancelListenerC1334350kic;
import X.InterfaceC1909760zgh;
import X.InterfaceC1912070zkQ;
import X.InterfaceC1913830znG;
import X.InterfaceC1916600zrj;
import X.InterfaceC1916740zrx;
import X.InterfaceC1917900ztp;
import X.InterfaceC1918100zu9;
import X.InterfaceC19513911Gc;
import X.InterfaceC20802716Lu;
import X.InterfaceC20806616Nh;
import X.InterfaceC20811916Pi;
import X.InterfaceC20812616Pp;
import X.InterfaceC20813116Pu;
import X.InterfaceC20814116Qe;
import X.InterfaceC20822816Tn;
import X.InterfaceC2178208Yn;
import X.InterfaceC944803fv;
import X.ViewTreeObserverOnGlobalLayoutListenerC1918290zuS;
import Y.ACListenerS42S0100000_4;
import Y.AComparatorS72S0000000_19;
import Y.AConsumerS110S0100000_23;
import Y.AObjectS149S0100000_9;
import Y.AUListenerS192S0100000_4;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DialogWithWindowVisibility;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.DitoScrollConfig;
import com.bytedance.ies.ugc.aweme.dito.core.LoadingOrderStrategy;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoActionManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageStatusData;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.bytedance.ies.ugc.aweme.dito.event.DitoEventBus;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.dito.view.DitoFloatLayout;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.poi.album.CustomAlbumActivity;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.trade.goods.aheadload.AheadLoadLynxManager;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailInternalPopupController;
import com.ss.android.ugc.aweme.trade.goods.container.api.PreloadScene;
import com.ss.android.ugc.aweme.trade.goods.container.view.DefaultViewVisibilityDirector;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView;
import com.ss.android.ugc.aweme.trade.goods.view.NewGoodsDetailStatusView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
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
import kotlin.ExceptionsKt__ExceptionsKt;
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
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS354S0300000_42;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class GoodsDetailBizContainerFragment extends DefaultDitoFragment implements C16RH, InterfaceC1918100zu9, C16OO, InterfaceC19513911Gc, InterfaceC1913830znG, InterfaceC20822816Tn {
    public static final List<String> R4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"goods_detail_open_secondary_page", "goods_detail_close_secondary_page", "goods_detail_show_footer_mask", "goods_detail_hide_footer_mask"});
    public LynxLoadDispatcher A4;
    public final DefaultViewVisibilityDirector B4;
    public boolean C1;
    public final TransmitHandler C2;
    public volatile boolean C3;
    public final C20813516Py C4;
    public final C16RF D4;
    public NewGoodsDetailStatusView E4;
    public boolean F4;
    public C16Q2<View> G2;
    public final AtomicInteger G3;
    public boolean G4;
    public boolean H0;
    public RecyclerView H1;
    public InterfaceC20802716Lu H2;
    public final ConcurrentHashMap<String, Object> H3;
    public C16O9 H4;
    public volatile DitoPage I4;
    public final List<PublishEvent> J4;
    public View K4;
    public Disposable L1;
    public GoodsDetailInternalPopupController L4;
    public final ViewTreeObserverOnGlobalLayoutListenerC1918290zuS M4;
    public C20814416Qh N4;
    public C20814216Qf O4;
    public Integer P0;
    public boolean P1;
    public boolean P2;
    public Observer<BreakPointUpdate> P3;
    public final C2157808Qr P4;
    public final AheadLoadLynxManager Q4;
    public boolean T1;
    public boolean T2;
    public String V0;
    public boolean V1;
    public boolean V2;
    public final List<C16QN> V3;

    /* renamed from: X, reason: collision with root package name */
    public Uri f13640X;

    /* renamed from: Y, reason: collision with root package name */
    public C1180380giH f13641Y;
    public boolean Z;
    public Map<String, String> b1;
    public C16TR b2;
    public final Lazy b4;
    public boolean g1;
    public C16TR g2;
    public final Lazy k4;
    public final Lazy l4;
    public String m4;
    public String n4;
    public final List<String> o3;
    public String o4;
    public final Map<String, String> p1;
    public long p2;
    public final C16OP p4;
    public C16OO q4;
    public InterfaceC1916740zrx r4;
    public InterfaceC20812616Pp s4;
    public InterfaceC20811916Pi t4;
    public final Map<String, String> u1;
    public String u2;
    public InterfaceC20813116Pu u4;
    public final Map<String, String> v1;
    public Integer v2;
    public InterfaceC1916600zrj v4;
    public InterfaceC2178208Yn w4;
    public String x1;
    public long x2;
    public C16PL x4;
    public DmtLoadingDialog y1;
    public boolean y2;
    public C16MR y4;
    public InterfaceC20806616Nh z4;
    public Map<Integer, View> V = new LinkedHashMap();
    public String W = "";
    public String L0 = "";

    @Override // X.InterfaceC1918100zu9
    public final GoodsDetailBizContainerFragment X3() {
        return this;
    }

    @Override // X.InterfaceC1918100zu9
    public final GoodsDetailBizContainerFragment g1() {
        return this;
    }

    @Override // X.C16RH
    public final DitoFragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC1918100zu9
    public final GoodsDetailBizContainerFragment getInfo() {
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/trade/goods/container/GoodsDetailBizContainerFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsDetailBizContainerFragment";
    }

    @Override // X.InterfaceC1918100zu9
    public final GoodsDetailBizContainerFragment r0() {
        return this;
    }

    @Override // X.C16RH
    public final C16TR E5() {
        return this.b2;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final boolean GV() {
        return this.H0;
    }

    @Override // X.C16RH
    public final Integer L6() {
        return this.P0;
    }

    @Override // X.C16RH
    public final Map Qc() {
        return this.H3;
    }

    @Override // X.C16RH
    public final C16RF Se() {
        return this.D4;
    }

    @Override // X.C16RH
    public final C1180380giH ih() {
        return this.f13641Y;
    }

    @Override // X.C16RH
    public final RecyclerView rc() {
        return this.H1;
    }

    @Override // X.C16RH
    public final LynxLoadDispatcher w7() {
        return this.A4;
    }

    @Override // X.C16RH
    public final C16TR yd() {
        return this.g2;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final boolean HV() {
        return !C16PJ.LIZLLL();
    }

    public final String OW() {
        String str = this.n4;
        if (str == null) {
            return this.o4;
        }
        return str;
    }

    @Override // X.InterfaceC20822816Tn
    public final int a1() {
        return PW();
    }

    @Override // X.InterfaceC1918100zu9
    public final DitoViewModel i() {
        return cW();
    }

    public final String NW() {
        String str = this.u2;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonitorUUID");
            return null;
        }
        return str;
    }

    @Override // X.C16RH
    public final LayoutTypology P5() {
        return OV().LJJJJL().getValue();
    }

    @Override // X.C16RH
    public final C20802816Lv X2() {
        return (C20802816Lv) this.k4.getValue();
    }

    @Override // X.C16RH
    public final C20811116Pa z4() {
        return (C20811116Pa) this.b4.getValue();
    }

    @Override // X.C16OO
    public final InterfaceC1916740zrx C2() {
        InterfaceC1916740zrx interfaceC1916740zrx = this.r4;
        if (interfaceC1916740zrx != null) {
            return interfaceC1916740zrx;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC1916740zrx interfaceC1916740zrxC2 = c16oo.C2();
        this.r4 = interfaceC1916740zrxC2;
        return interfaceC1916740zrxC2;
    }

    @Override // X.C16OO
    public final InterfaceC20811916Pi E3() {
        InterfaceC20811916Pi interfaceC20811916Pi = this.t4;
        if (interfaceC20811916Pi != null) {
            return interfaceC20811916Pi;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC20811916Pi interfaceC20811916PiE3 = c16oo.E3();
        this.t4 = interfaceC20811916PiE3;
        return interfaceC20811916PiE3;
    }

    public final boolean IW() {
        if (C01YF.LIZ()) {
            if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C16OO
    public final InterfaceC2178208Yn J3() {
        InterfaceC2178208Yn interfaceC2178208Yn = this.w4;
        if (interfaceC2178208Yn != null) {
            return interfaceC2178208Yn;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC2178208Yn interfaceC2178208YnJ3 = c16oo.J3();
        this.w4 = interfaceC2178208YnJ3;
        return interfaceC2178208YnJ3;
    }

    @Override // X.C16OO
    public final InterfaceC1916600zrj L3() {
        InterfaceC1916600zrj interfaceC1916600zrj = this.v4;
        if (interfaceC1916600zrj != null) {
            return interfaceC1916600zrj;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC1916600zrj interfaceC1916600zrjL3 = c16oo.L3();
        this.v4 = interfaceC1916600zrjL3;
        return interfaceC1916600zrjL3;
    }

    @Override // X.C16OO
    public final C16MR LLLLLLJ() {
        C16MR c16mr = this.y4;
        if (c16mr != null) {
            return c16mr;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        C16MR c16mrLLLLLLJ = c16oo.LLLLLLJ();
        this.y4 = c16mrLLLLLLJ;
        return c16mrLLLLLLJ;
    }

    @Override // X.C16OO
    public final InterfaceC20812616Pp LLLZZIL() {
        InterfaceC20812616Pp interfaceC20812616Pp = this.s4;
        if (interfaceC20812616Pp != null) {
            return interfaceC20812616Pp;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = c16oo.LLLZZIL();
        this.s4 = interfaceC20812616PpLLLZZIL;
        return interfaceC20812616PpLLLZZIL;
    }

    @Override // X.C16OO
    public final InterfaceC20806616Nh U() {
        InterfaceC20806616Nh interfaceC20806616Nh = this.z4;
        if (interfaceC20806616Nh != null) {
            return interfaceC20806616Nh;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC20806616Nh interfaceC20806616NhU = c16oo.U();
        this.z4 = interfaceC20806616NhU;
        return interfaceC20806616NhU;
    }

    @Override // X.C16OO
    public final InterfaceC20813116Pu Y() {
        InterfaceC20813116Pu interfaceC20813116Pu = this.u4;
        if (interfaceC20813116Pu != null) {
            return interfaceC20813116Pu;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        InterfaceC20813116Pu interfaceC20813116PuY = c16oo.Y();
        this.u4 = interfaceC20813116PuY;
        return interfaceC20813116PuY;
    }

    public final boolean ZW() {
        if (ABManager.getInstance().getIntValue(true, "goods_detail_loading_ab", 31744, 0) == 1 || VW() != NewGoodsDetailStatusView.SkeletonViewType.NONE) {
            return true;
        }
        return false;
    }

    public final void eX() {
        ViewParent parent;
        View view = this.K4;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
    }

    @Override // X.C16RH
    public final String getTraceSessionId() {
        String str = cW().y.get("dito_trace_session_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C16RH
    public final String i7() {
        CustomBottomBehavior customBottomBehaviorLLIIJLIL;
        C16Q2<View> c16q2 = this.G2;
        if (c16q2 != null && (customBottomBehaviorLLIIJLIL = c16q2.LLIIJLIL()) != null && !C16GN.LJFF(customBottomBehaviorLLIIJLIL.c)) {
            return "75";
        }
        return "full";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void initDataCenter() {
        super.initDataCenter();
        cW().g.LJJJJZ(1, "dialog_state_event").observe(this, new C2283108qI(new ALambdaS915S0100000_31(this, 202)));
    }

    @Override // X.C16OO
    public final C16PL k3() {
        C16PL c16pl = this.x4;
        if (c16pl != null) {
            return c16pl;
        }
        C16OO c16oo = this.q4;
        if (c16oo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bizAbility");
            c16oo = null;
        }
        C16PL c16plK3 = c16oo.k3();
        this.x4 = c16plK3;
        return c16plK3;
    }

    @Override // X.C16RH
    public final boolean mc() {
        GoodsDetailInternalPopupController goodsDetailInternalPopupController = this.L4;
        if (goodsDetailInternalPopupController != null && goodsDetailInternalPopupController.LJIIL) {
            goodsDetailInternalPopupController.LIZ();
            eX();
            return true;
        }
        if (!kX()) {
            return false;
        }
        C20814416Qh c20814416Qh = this.N4;
        if (c20814416Qh != null) {
            c20814416Qh.LIZIZ();
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void AV() {
        DitoViewModel ditoViewModelCW = cW();
        DitoPage ditoPagePV = PV();
        if (ditoPagePV != null) {
            this.G4 = true;
            if (this.Z) {
                try {
                    jX();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.goo4", "defv", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        } else {
            ditoPagePV = null;
        }
        ditoViewModelCW.LIZLLL(ditoPagePV);
    }

    @Override // X.C16RH
    public final long Ca() {
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && Intrinsics.areEqual(c16pi.LJJJJZ(), Boolean.TRUE)) {
            long j = this.p2;
            if (j != 0) {
                return j;
            }
        }
        return SystemClock.elapsedRealtime();
    }

    public final boolean JW() {
        boolean z;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_split_page");
        } else {
            z = false;
        }
        if (!C01YF.LIZ() || !z || (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.isPad())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final int KV() {
        LayoutTypology layoutTypology;
        if (cW().LJIIIIZZ()) {
            C1915910zqc<LayoutTypology> c1915910zqcLJJJJL = OV().LJJJJL();
            if (this.H0) {
                layoutTypology = LayoutTypology.FULL_PAGE_AS_POPUP;
            } else {
                layoutTypology = LayoutTypology.BODY_AS_POPUP;
            }
            c1915910zqcLJJJJL.setValue(layoutTypology);
            return R.layout.__res_0x7f0d377b;
        }
        if (this.H0) {
            return R.layout.__res_0x7f0d377a;
        }
        return R.layout.__res_0x7f0d3779;
    }

    public final Map<String, String> MW() {
        Object obj;
        Pair[] pairArr = new Pair[2];
        C16O9 c16o9 = this.H4;
        String str = ProfileManager.VERSION;
        if (c16o9 == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("has_render_by_cache", obj);
        C16O9 c16o92 = this.H4;
        if (c16o92 == null || !c16o92.LIZIZ) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("has_render_by_cache_hook_lynx_lifecycle", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void WW() {
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
        String traceSessionId = getTraceSessionId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.b1;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        C1022980ccP.LIZJ(linkedHashMap, "is_pop", this.W);
        C1022980ccP.LIZJ(linkedHashMap, "page", ZV().LIZ);
        linkedHashMap.put("project_enter_id", getTraceSessionId());
        linkedHashMap.putAll(MW());
        interfaceC20812616PpLLLZZIL.LJII(traceSessionId, linkedHashMap, this.v1);
    }

    public final boolean XW() {
        Integer numLJIIIZ;
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if ((c16pi != null && (numLJIIIZ = c16pi.LJIIIZ()) != null && numLJIIIZ.intValue() != 1) || !LLLLLLJ().LIZLLL(this)) {
            return false;
        }
        return true;
    }

    public final void bX() {
        if (this.x2 > 0) {
            InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.x2)));
            mapMutableMapOf.putAll(TW());
            interfaceC20812616PpLLLZZIL.LIZIZ("project_detail_duration", mapMutableMapOf);
            this.V2 = false;
        }
    }

    public final void initData() {
        String str;
        Map<String, String> map = this.b1;
        String str2 = null;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("activity_id");
        } else {
            str = null;
        }
        this.L0 = str;
        Map<String, String> map2 = this.b1;
        if (map2 != null) {
            str2 = (String) ((LinkedHashMap) map2).get("poi_id");
        }
        this.x1 = str2;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void initView() {
        int iIntValue;
        Integer numLJJI;
        super.initView();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi != null && (numLJJI = c16pi.LJJI()) != null) {
                iIntValue = numLJJI.intValue();
            } else {
                iIntValue = 5;
            }
            recyclerView.setItemViewCacheSize(iIntValue);
        }
        U().init();
    }

    public final void jX() {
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

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final LoadingOrderStrategy lW() {
        if (ABManager.getInstance().getIntValue(true, "goods_detail_update_body_first", 31744, 0) != 0) {
            if (ABManager.getInstance().getIntValue(true, "goods_detail_update_body_first", 31744, 0) == 2) {
                return LoadingOrderStrategy.BODYFIRST;
            }
            return LoadingOrderStrategy.FOOTERBODYFIRST;
        }
        return null;
    }

    public final void mX() throws Throwable {
        String str;
        String str2;
        if (AccountProxyService.userService().isLogin()) {
            lX();
            return;
        }
        FragmentActivity activity = getActivity();
        Map<String, String> map = this.b1;
        String str3 = "";
        if (map == null || (str = (String) ((LinkedHashMap) map).get("enter_from")) == null) {
            str = "";
        }
        Map<String, String> map2 = this.b1;
        if (map2 != null && (str2 = (String) ((LinkedHashMap) map2).get("enter_method")) != null) {
            str3 = str2;
        }
        AccountProxyService.showLogin(activity, str, str3, null, new AccountProxyService.OnLoginCallback() { // from class: X.16Q9
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() throws Throwable {
                this.a.lX();
            }
        });
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void nW() {
        FragmentActivity activity;
        if (kX()) {
            ALog.i("GDMainContainer", "onBackClientEvent intercepted");
            C20814416Qh c20814416Qh = this.N4;
            if (c20814416Qh != null) {
                c20814416Qh.LIZIZ();
                return;
            }
            return;
        }
        ALog.i("GDMainContainer", "onBackClientEvent not intercept");
        X2().a.setValue(Boolean.TRUE);
        if (!JW() || (activity = getActivity()) == null) {
            return;
        }
        IPadMultiScreenDelegate.INSTANCE.LIZJ(activity, true, "click_return", null);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Integer numLJJJLIIL;
        super.onResume();
        if (this.P1) {
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi != null && (numLJJJLIIL = c16pi.LJJJLIIL()) != null && numLJJJLIIL.intValue() == 1) {
                sW();
            }
        }
        this.P1 = true;
        Integer num = this.v2;
        if (num != null) {
            hX(Integer.valueOf(num.intValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld RW() {
        /*
            r13 = this;
            r4 = r13
            X.16Pi r0 = r4.E3()
            X.16P6 r2 = r0.LIZIZ()
            com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld r3 = new com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld
            kotlin.jvm.internal.ALambdaS926S0100000_42 r5 = new kotlin.jvm.internal.ALambdaS926S0100000_42
            r0 = 508(0x1fc, float:7.12E-43)
            r5.<init>(r4, r0)
            X.16QL r6 = new X.16QL
            X.16Pu r0 = r4.Y()
            r6.<init>(r0)
            X.16TI r8 = new X.16TI
            X.16Pp r1 = r4.LLLZZIL()
            r0 = 0
            r8.<init>(r1, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r9 = r4.H3
            java.lang.Boolean r0 = r2.LIZLLL()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            X.16Pi r0 = r4.E3()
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
            com.ss.android.ugc.aweme.trade.goods.container.view.DefaultViewVisibilityDirector r12 = r4.B4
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment.RW():com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld");
    }

    public final Map<String, String> TW() {
        Object obj;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1908960zfP value = OV().LJJ().getValue();
        String str2 = ProfileManager.VERSION;
        if (value == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("has_fill_content_start", obj);
        if (!this.V2) {
            str2 = "0";
        }
        linkedHashMap.put("has_fmp_complete", str2);
        C1908530zei value2 = OV().LJJIJIIJI().getValue();
        if (value2 == null || (str = value2.LIZ) == null) {
            str = "";
        }
        linkedHashMap.put("data_request_process", str);
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C167H.LJFF(getTraceSessionId());
        if (C16PJ.LJ()) {
            Iterator it = ((ArrayList) this.o3).iterator();
            while (it.hasNext()) {
                C167H.LJFF((String) it.next());
            }
        }
        EventBusWrapper.unregister(this);
        Iterator<T> it2 = R4.iterator();
        while (it2.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it2.next(), this.P4);
        }
        ViewTreeObserver viewTreeObserver = UV().getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.M4);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.P3;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.P3 = null;
        ((LinkedHashMap) this.V).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0zuS] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.08Qr] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.16Py, java.lang.Object] */
    public GoodsDetailBizContainerFragment() {
        new Object() { // from class: X.16Qb
        };
        this.p1 = new LinkedHashMap();
        this.u1 = new LinkedHashMap();
        this.v1 = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoodsDetailBizContainerFragment_<init>_mainThreadHandler");
        this.C2 = transmitHandler;
        this.T2 = true;
        this.o3 = new ArrayList();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.G3 = atomicInteger;
        this.H3 = new ConcurrentHashMap<>();
        this.V3 = new ArrayList();
        this.b4 = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 705));
        this.k4 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.l4 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.p4 = C16OP.LIZ;
        this.A4 = new C20825316Um();
        this.B4 = new DefaultViewVisibilityDirector(0);
        ?? r2 = new InterfaceC20814116Qe() { // from class: X.16Py
            @Override // X.InterfaceC20814116Qe
            public final void onLoadSuccess(final String str) throws JSONException {
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    this.LIZ.aX(str);
                } else {
                    final GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.LIZ;
                    goodsDetailBizContainerFragment.C2.post(new Runnable() { // from class: X.16QE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            goodsDetailBizContainerFragment.aX(str);
                        }
                    });
                }
            }
        };
        this.C4 = r2;
        C16RF c16rf = new C16RF();
        c16rf.LIZJ.addIfAbsent(r2);
        this.D4 = c16rf;
        this.J4 = new ArrayList();
        this.M4 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zuS
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int iIntValue;
                RecyclerView recyclerView;
                Integer numValueOf;
                Integer numLJJLIIIJL;
                int height = this.a.UV().getHeight();
                float f = height;
                Context context = this.a.getContext();
                String[] strArr = C16PJ.LIZ;
                C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi != null && (numLJJLIIIJL = c16pi.LJJLIIIJL()) != null) {
                    iIntValue = numLJJLIIIJL.intValue();
                } else {
                    iIntValue = 20;
                }
                if (f >= UIUtils.dip2Px(context, iIntValue)) {
                    RecyclerView recyclerView2 = this.a.H1;
                    if ((recyclerView2 == null || (numValueOf = Integer.valueOf(recyclerView2.getPaddingBottom())) == null || numValueOf.intValue() != height) && (recyclerView = this.a.H1) != null) {
                        recyclerView.setPadding(0, 0, 0, height);
                    }
                }
            }
        };
        this.P4 = new JsEventSubscriber() { // from class: X.08Qr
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
                            View view = goodsDetailBizContainerFragment.K4;
                            if (view == null) {
                                view = new View(this.a.getContext());
                                GoodsDetailBizContainerFragment goodsDetailBizContainerFragment2 = this.a;
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F000000"));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(goodsDetailBizContainerFragment2, 579));
                            }
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment3 = this.a;
                            goodsDetailBizContainerFragment3.eX();
                            DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
                            C2220671Bp0 c2220671Bp0UV = goodsDetailBizContainerFragment3.UV();
                            ditoUIUtils.getClass();
                            ViewGroup viewGroupLIZLLL = DitoUIUtils.LIZLLL(c2220671Bp0UV);
                            if (viewGroupLIZLLL != null) {
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, goodsDetailBizContainerFragment3.UV().getHeight());
                                layoutParams.gravity = 80;
                                viewGroupLIZLLL.addView(view, layoutParams);
                            }
                            goodsDetailBizContainerFragment.K4 = view;
                            break;
                        }
                        break;
                    case 741538150:
                        if (eventName.equals("goods_detail_close_secondary_page")) {
                            GoodsDetailInternalPopupController goodsDetailInternalPopupController = this.a.L4;
                            if (goodsDetailInternalPopupController != null) {
                                goodsDetailInternalPopupController.LIZ();
                            }
                            this.a.eX();
                            break;
                        }
                        break;
                    case 827067352:
                        if (eventName.equals("goods_detail_hide_footer_mask")) {
                            this.a.eX();
                            break;
                        }
                        break;
                    case 1549216426:
                        if (eventName.equals("goods_detail_open_secondary_page")) {
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment4 = this.a;
                            GoodsDetailInternalPopupController goodsDetailInternalPopupController2 = goodsDetailBizContainerFragment4.L4;
                            final int height3 = 0;
                            if (goodsDetailInternalPopupController2 == null || !goodsDetailInternalPopupController2.LJIIL) {
                                C16Q2<View> c16q2 = goodsDetailBizContainerFragment4.G2;
                                if (c16q2 != null && (customBottomBehaviorLLIIJLIL = c16q2.LLIIJLIL()) != null) {
                                    customBottomBehaviorLLIIJLIL.setState(6);
                                }
                                GoodsDetailInternalPopupController goodsDetailInternalPopupController3 = goodsDetailBizContainerFragment4.L4;
                                if (goodsDetailInternalPopupController3 != null) {
                                    goodsDetailInternalPopupController3.LIZLLL();
                                }
                                FrameLayout frameLayout = (FrameLayout) goodsDetailBizContainerFragment4._$_findCachedViewById(R.id.j6y);
                                FrameLayout frameLayout2 = (FrameLayout) goodsDetailBizContainerFragment4._$_findCachedViewById(R.id.j6x);
                                C2220671Bp0 c2220671Bp0WV = goodsDetailBizContainerFragment4.WV();
                                C2220671Bp0 c2220671Bp0UV2 = goodsDetailBizContainerFragment4.UV();
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(goodsDetailBizContainerFragment4.WV(), R.id.j6z);
                                XReadableMap params2 = jsEvent.getParams();
                                if (params2 != null && (strOptString3 = XCollectionsKt.optString(params2, "header_url", "")) != null) {
                                    strLIZ = C028E.LIZ(strOptString3, goodsDetailBizContainerFragment4.getTraceSessionId());
                                } else {
                                    strLIZ = null;
                                }
                                XReadableMap params3 = jsEvent.getParams();
                                if (params3 != null && (strOptString2 = XCollectionsKt.optString(params3, "body_url", "")) != null) {
                                    strLIZ2 = C028E.LIZ(strOptString2, goodsDetailBizContainerFragment4.getTraceSessionId());
                                }
                                final GoodsDetailInternalPopupController goodsDetailInternalPopupController4 = new GoodsDetailInternalPopupController(goodsDetailBizContainerFragment4, frameLayout, frameLayout2, c2220671Bp0WV, c2220671Bp0UV2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZ, strLIZ2);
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
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(goodsDetailInternalPopupController4, 187));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08IK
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
                                        FrameLayout frameLayout3 = goodsDetailInternalPopupController5.LIZJ;
                                        if (frameLayout3 != null) {
                                            int i2 = i;
                                            int i3 = height3;
                                            goodsDetailInternalPopupController5.LIZJ(goodsDetailInternalPopupController5.LJII, frameLayout3);
                                            ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
                                            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                                            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i2, marginLayoutParams.rightMargin, i3);
                                                marginLayoutParams2 = marginLayoutParams;
                                            }
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, marginLayoutParams2);
                                            frameLayout3.setTranslationX(UIUtils.getScreenWidth(frameLayout3.getContext()));
                                            frameLayout3.setVisibility(0);
                                            frameLayout3.setBackgroundColor(GoodsDetailInternalPopupController.LIZIZ(goodsDetailInternalPopupController5.LJII));
                                            goodsDetailInternalPopupController5.LJIIIIZZ.add(frameLayout3);
                                        }
                                    }
                                });
                                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                goodsDetailInternalPopupController4.LJIIIZ.add(valueAnimatorOfFloat);
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setDuration(300L);
                                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(goodsDetailInternalPopupController4, 186));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.08IL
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
                                        FrameLayout frameLayout3 = goodsDetailInternalPopupController5.LIZIZ;
                                        if (frameLayout3 != null) {
                                            int i2 = i;
                                            goodsDetailInternalPopupController5.LIZJ(goodsDetailInternalPopupController5.LJI, frameLayout3);
                                            frameLayout3.setAlpha(1.0f);
                                            frameLayout3.getLayoutParams().height = i2;
                                            frameLayout3.setVisibility(0);
                                            frameLayout3.setBackgroundColor(GoodsDetailInternalPopupController.LIZIZ(goodsDetailInternalPopupController5.LJI));
                                            goodsDetailInternalPopupController5.LJIIIIZZ.add(frameLayout3);
                                        }
                                        View view6 = goodsDetailInternalPopupController4.LJFF;
                                        if (view6 != null) {
                                            view6.setVisibility(8);
                                        }
                                    }
                                });
                                Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                                goodsDetailInternalPopupController4.LJIIIZ.add(valueAnimatorOfFloat2);
                                valueAnimatorOfFloat2.start();
                                goodsDetailBizContainerFragment4.L4 = goodsDetailInternalPopupController4;
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.Q4 = new AheadLoadLynxManager(atomicInteger, this, this);
        PoiContentSetting.LIZ.getClass();
        if (((Boolean) PoiContentSetting.LIZIZ.getValue()).booleanValue()) {
            cW().B.put("fragment_constructor_stacktrace", ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final DitoPage PV() {
        Map mapLJIJI;
        Map<String, Object> trackParams;
        String bizCode = null;
        if (this.g1) {
            return null;
        }
        C16O9 c16o9 = this.H4;
        if (c16o9 == null) {
            if (this.F4) {
                return null;
            }
            if (!XW()) {
                this.F4 = true;
                return null;
            }
            C16O9 c16o9LJI = LLLLLLJ().LJI(this);
            if (c16o9LJI == null) {
                ALog.d("GDMainContainer", "getDefaultViewDitoPage: return null ");
                this.F4 = true;
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get real ditoPage cache!,needHookLifeCycle:");
            sb.append(c16o9LJI.LIZIZ);
            ALog.d("GDMainContainer", StringBuilderCache.release(sb));
            this.F4 = true;
            DitoPage ditoPageCopy = c16o9LJI.LIZ;
            Map<String, DitoNode> mapLIZ = C1912300zkn.LIZ(ditoPageCopy, X2());
            if (mapLIZ != null) {
                ditoPageCopy = ditoPageCopy.copy(ditoPageCopy.pageInfo, ditoPageCopy.layout, mapLIZ);
            }
            this.H4 = new C16O9(ditoPageCopy, c16o9LJI.LIZIZ, c16o9LJI.LIZJ);
            InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(MW());
            interfaceC20812616PpLLLZZIL.LIZLLL(linkedHashMap);
            OV().LJJJJZ(2, "gd_got_default_dito_page_info").setValue(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("cache_and_hook_life_cycle", Boolean.valueOf(c16o9LJI.LIZIZ)), TuplesKt.to("cache_page_scene", c16o9LJI.LIZJ))));
            z4().e.put("use_cache_dito_page", Boolean.TRUE);
            z4().e.put("cache_and_hook_life_cycle", Boolean.valueOf(c16o9LJI.LIZIZ));
            if (!c16o9LJI.LIZIZ) {
                InterfaceC20812616Pp interfaceC20812616PpLLLZZIL2 = LLLZZIL();
                DitoPageInfo pageInfo = ditoPageCopy.getPageInfo();
                if (pageInfo != null && (trackParams = pageInfo.getTrackParams()) != null) {
                    mapLJIJI = DitoExtUtilsKt.LJIJI(trackParams);
                } else {
                    mapLJIJI = null;
                }
                DitoPageInfo pageInfo2 = ditoPageCopy.getPageInfo();
                if (pageInfo2 != null) {
                    bizCode = pageInfo2.getBizCode();
                }
                interfaceC20812616PpLLLZZIL2.LJI(bizCode, false, mapLJIJI, new HashMap());
            }
            return ditoPageCopy;
        }
        return c16o9.LIZ;
    }

    public final NewGoodsDetailStatusView.SkeletonViewType VW() {
        String str;
        String str2;
        Integer numLJJJLZIJ;
        Integer numLJJJLL;
        if (this.g1) {
            return NewGoodsDetailStatusView.SkeletonViewType.NONE;
        }
        Map<String, String> map = this.b1;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("skeleton_head_img_url");
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if ((c16pi == null || (numLJJJLL = c16pi.LJJJLL()) == null || numLJJJLL.intValue() == 1) && AccountProxyService.userService().isLogin()) {
                return NewGoodsDetailStatusView.SkeletonViewType.NATIVE;
            }
        }
        Map<String, String> map2 = this.b1;
        if (map2 != null) {
            str2 = (String) ((LinkedHashMap) map2).get("image_url");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            String[] strArr2 = C16PJ.LIZ;
            C16PI c16pi2 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi2 == null || (numLJJJLZIJ = c16pi2.LJJJLZIJ()) == null || numLJJJLZIJ.intValue() == 1) {
                return NewGoodsDetailStatusView.SkeletonViewType.LYNX;
            }
        }
        return NewGoodsDetailStatusView.SkeletonViewType.NONE;
    }

    public final void initBehavior() {
        CustomBottomBehavior<View> customBottomBehaviorLLIIJLIL;
        DitoFloatLayout ditoFloatLayout;
        CoordinatorLayout.LayoutParams layoutParams;
        C16Q2<View> c16q2;
        NewGoodsDetailStatusView.SkeletonViewType skeletonViewType;
        NewGoodsDetailStatusView newGoodsDetailStatusView;
        C16Q2<View> c16q22;
        CustomBottomBehavior customBottomBehaviorS0;
        C16Q2<View> c16q23 = this.G2;
        if (c16q23 != null && (customBottomBehaviorLLIIJLIL = c16q23.LLIIJLIL()) != null) {
            FrameLayout frameLayoutMV = MV();
            if (frameLayoutMV != null) {
                ViewGroup.LayoutParams layoutParams2 = frameLayoutMV.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null && (c16q2 = this.G2) != null) {
                    c16q2.LL();
                    String[] strArr = C16PJ.LIZ;
                    C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                    if (c16pi == null || !Intrinsics.areEqual(c16pi.LJIILJJIL(), Boolean.TRUE)) {
                        NewGoodsDetailStatusView newGoodsDetailStatusView2 = this.E4;
                        if (newGoodsDetailStatusView2 != null) {
                            skeletonViewType = newGoodsDetailStatusView2.getSkeletonViewType();
                        } else {
                            skeletonViewType = null;
                        }
                        if (skeletonViewType == NewGoodsDetailStatusView.SkeletonViewType.NATIVE && (newGoodsDetailStatusView = this.E4) != null && !newGoodsDetailStatusView.getDismissed() && (c16q22 = this.G2) != null && (customBottomBehaviorS0 = c16q22.S0()) != null) {
                            customBottomBehaviorS0.d = 3;
                        }
                        Pair<Integer, Integer> value = OV().LJJLJLI().getValue();
                        if (value != null && value.getFirst().intValue() == 0) {
                            if (((C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null)) == null || (!Intrinsics.areEqual(r0.LJIIJJI(), Boolean.FALSE))) {
                                customBottomBehaviorLLIIJLIL.f7665O = true;
                            }
                            customBottomBehaviorLLIIJLIL.d = 3;
                            OV().LJJLJLI().observe(this, new C2283108qI(new ALambdaS926S0100000_42(this, 505)));
                        }
                    }
                    customBottomBehaviorLLIIJLIL.LJFF(new C1EBG() { // from class: X.0zuQ
                        public int LIZ = 4;

                        @Override // X.C1EBG
                        public final void LIZ(int i) {
                        }

                        @Override // X.C1EBG
                        public final void LIZIZ(int i) {
                        }

                        @Override // X.C1EBG
                        public final void LIZLLL(int i, View bottomSheet) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // X.C1EBG
                        public final void LJFF() {
                            if (this.LIZIZ.cW().LJIIIIZZ()) {
                                this.LIZIZ.OV().LJJJJIZL().setValue(1);
                            }
                        }

                        @Override // X.C1EBG
                        public final void LJ() {
                            if (this.LIZIZ.cW().LJIIIIZZ()) {
                                this.LIZIZ.OV().LJJJJI().setValue(1);
                            }
                            this.LIZIZ.UV().setVisibility(8);
                        }

                        @Override // X.C1EBG
                        public final void LJI(View bottomSheet, int i) {
                            Window window;
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (C16GN.LJFF(i) || i == 4) {
                                if (C16GN.LJFF(i) && this.LIZ == 4) {
                                    this.LIZIZ.LLLZZIL().LIZIZ("project_detail_slide_to_full_75", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("direction", "full")));
                                } else if (C16GN.LJFF(this.LIZ) && i == 4) {
                                    this.LIZIZ.LLLZZIL().LIZIZ("project_detail_slide_to_full_75", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("direction", "75")));
                                }
                                this.LIZ = i;
                            }
                            if (C16GN.LJFF(i) && (window = this.LIZIZ.getWindow()) != null) {
                                C0HJI.LIZ(window);
                            }
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.LIZIZ;
                            if (i == 2) {
                                goodsDetailBizContainerFragment.P2 = true;
                                return;
                            }
                            goodsDetailBizContainerFragment.getClass();
                            if (!C16GN.LJFF(i) && i != 4) {
                                return;
                            }
                            goodsDetailBizContainerFragment.P2 = false;
                            if (C16GN.LJFF(i)) {
                                goodsDetailBizContainerFragment.T2 = false;
                            } else {
                                if (i != 4) {
                                    return;
                                }
                                goodsDetailBizContainerFragment.T2 = true;
                            }
                        }
                    });
                    layoutParams.setBehavior(customBottomBehaviorLLIIJLIL);
                }
            }
            FrameLayout frameLayoutTV = TV();
            if ((frameLayoutTV instanceof DitoFloatLayout) && (ditoFloatLayout = (DitoFloatLayout) frameLayoutTV) != null) {
                ditoFloatLayout.LIZIZ(customBottomBehaviorLLIIJLIL, OV().LJJJJL().getValue());
            }
        }
    }

    public final boolean kX() {
        boolean z;
        boolean z2;
        C20814416Qh c20814416Qh = this.N4;
        if (c20814416Qh != null) {
            ArrayList<C20814916Qm> arrayList = c20814416Qh.LIZIZ;
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(68));
            }
            Iterator<C20814916Qm> it = c20814416Qh.LIZIZ.iterator();
            C20814916Qm c20814916Qm = null;
            z = false;
            while (it.hasNext()) {
                C20814916Qm next = it.next();
                if (!z) {
                    next.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InterceptControl [");
                    sb.append(next.LIZIZ);
                    sb.append("] priority=");
                    sb.append(next.LIZLLL);
                    sb.append(", shouldIntercept=");
                    sb.append(next.LJ);
                    ALog.i("BackInterceptManager", StringBuilderCache.release(sb));
                    z = next.LJ;
                    if (z) {
                        c20814916Qm = next;
                    }
                }
            }
            c20814416Qh.LIZJ = c20814916Qm;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldIntercept call, controlList size=");
            sb2.append(c20814416Qh.LIZIZ.size());
            sb2.append(", intercept=");
            sb2.append(z);
            sb2.append(", has interceptControl=");
            if (c20814916Qm != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            ALog.i("BackInterceptManager", StringBuilderCache.release(sb2));
        } else {
            z = false;
        }
        if (!C16PJ.LIZJ() && z) {
            return true;
        }
        return false;
    }

    public final void lX() throws Throwable {
        GoodsDetailRequestApi goodsDetailRequestApiLIZJ;
        GoodsDetailRequestApi goodsDetailRequestApiLIZJ2;
        Map headerDatas = C16MT.LIZIZ(this.f13640X);
        final C20811116Pa c20811116PaZ4 = z4();
        c20811116PaZ4.getClass();
        Intrinsics.checkNotNullParameter(headerDatas, "headerDatas");
        C1908580zen c1908580zen = GoodsDetailRequestApi.LIZ;
        if (headerDatas.isEmpty()) {
            goodsDetailRequestApiLIZJ = c1908580zen.LIZ();
        } else {
            c1908580zen.getClass();
            goodsDetailRequestApiLIZJ = C1908580zen.LIZJ(headerDatas);
        }
        goodsDetailRequestApiLIZJ.checkConfirmAgreement().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C408300Fsv>() { // from class: X.16PZ
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                c20811116PaZ4.d.add(d);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = c20811116PaZ4.f;
                if (function3 != null) {
                    function3.invoke("request_common_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/namek/user/goods/agreement/info/"), TuplesKt.to("request_params", ""), TuplesKt.to("response_body", C02A9.LIZJ(e))), Log.getStackTraceString(e));
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C408300Fsv c408300Fsv) {
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3;
                C408300Fsv t2 = c408300Fsv;
                Intrinsics.checkNotNullParameter(t2, "t");
                c20811116PaZ4.c.postValue(t2);
                Integer numLIZ = t2.LIZ();
                if ((numLIZ == null || numLIZ.intValue() != 0) && (function3 = c20811116PaZ4.f) != null) {
                    function3.invoke("request_biz_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/namek/user/goods/agreement/info/"), TuplesKt.to("status_code", String.valueOf(t2.LIZ())), TuplesKt.to("status_msg", t2.LIZIZ()), TuplesKt.to("request_params", ""), TuplesKt.to("response_body", C02A9.LIZJ(t2))), null);
                }
            }
        });
        if (C041T.LIZ(this.L0)) {
            final C20811116Pa c20811116PaZ42 = z4();
            String productId = this.L0;
            Intrinsics.checkNotNull(productId);
            c20811116PaZ42.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            final C16QH c16qh = new C16QH(productId, 0);
            if (headerDatas.isEmpty()) {
                goodsDetailRequestApiLIZJ2 = c1908580zen.LIZ();
            } else {
                c1908580zen.getClass();
                goodsDetailRequestApiLIZJ2 = C1908580zen.LIZJ(headerDatas);
            }
            goodsDetailRequestApiLIZJ2.uploadHasSeenData(c16qh).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1903170zW4>() { // from class: X.16Pd
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    c20811116PaZ42.d.add(d);
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = c20811116PaZ42.f;
                    if (function3 != null) {
                        function3.invoke("request_common_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/poi/user/trade/product/decision/update/"), TuplesKt.to("request_params", C02A9.LIZJ(c16qh)), TuplesKt.to("response_body", C02A9.LIZJ(e))), Log.getStackTraceString(e));
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C1903170zW4 c1903170zW4) {
                    Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3;
                    C1903170zW4 t2 = c1903170zW4;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.LIZ() != 0 && (function3 = c20811116PaZ42.f) != null) {
                        function3.invoke("request_biz_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/poi/user/trade/product/decision/update/"), TuplesKt.to("status_code", String.valueOf(t2.LIZ())), TuplesKt.to("status_msg", t2.LIZIZ()), TuplesKt.to("request_params", C02A9.LIZJ(c16qh)), TuplesKt.to("response_body", C02A9.LIZJ(t2))), null);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void sW() {
        boolean z;
        List<String> listLJJJJJL;
        String str = this.L0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            super.sW();
            InterfaceC20813116Pu interfaceC20813116PuY = Y();
            String str2 = this.u2;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMonitorUUID");
                str2 = null;
            }
            interfaceC20813116PuY.LIZJ(this, str2, getTraceSessionId(), LLLZZIL().LIZ(), new GoodsDetailBizContainerFragment$request$1(this));
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi != null && (listLJJJJJL = c16pi.LJJJJJL()) != null) {
                for (String str3 : listLJJJJJL) {
                    if (str3 != null && str3.length() != 0) {
                        this.H3.put(str3, C807920Vfv.LIZ.LIZ(str3, ""));
                    }
                }
                return;
            }
            return;
        }
        LLLZZIL().LJFF("no_productid", null, null);
        OV().LJJLJLI().setValue(new Pair<>(2, 0));
    }

    public final int PW() {
        String str;
        if (!IW()) {
            return 0;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        DuxWindowAdaptManager.INSTANCE.getClass();
        boolean zLIZLLL = iPadMultiScreenDelegate.LIZLLL(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
        Map<String, String> map = this.b1;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("native_enter_click_type");
        } else {
            str = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(str, "feed_anchor", false, 2, null) && !zLIZLLL) {
            return 0;
        }
        if (JW()) {
            return IECSplitService.LIZ.getInstance().LIZ();
        }
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(new BreakPointConfig(getContext()));
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL)) {
                if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ)) {
                    return DimensUtilKt.getDp(375);
                }
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                    return DimensUtilKt.getDp(390);
                }
                return DimensUtilKt.getDp(390);
            }
            return DuxWindowAdaptManager.LJI(null).LIZJ;
        }
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (!iPadCommonServiceDelegate.isPad()) {
            return 0;
        }
        if (!iPadCommonServiceDelegate.LIZIZ()) {
            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ)) {
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                    return DimensUtilKt.getDp(540);
                }
                return DimensUtilKt.getDp(620);
            }
            return DimensUtilKt.getDp(540);
        }
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ)) {
            if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                return DimensUtilKt.getDp(540);
            }
            return DimensUtilKt.getDp(390);
        }
        return DimensUtilKt.getDp(390);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d7  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin> fW() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment.fW():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final Map<String, String> UW() {
        C20814216Qf c20814216Qf;
        ?? EmptyMap;
        boolean z;
        String str;
        if (C01BF.LIZ()) {
            C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
            Map<String, String> map = this.b1;
            if (map != null) {
                str = (String) ((LinkedHashMap) map).get("prefetch_request_data_key");
            } else {
                str = null;
            }
            Map<String, String> map2 = (Map) PrefetchManager.LIZJ(str);
            if (map2 != null) {
                return map2;
            }
        }
        Map<String, String> mapLIZ = C1501900p4r.LIZ(this.b1, new ALambdaS926S0100000_42(this, 509));
        if (!C16PJ.LIZJ() && (c20814216Qf = this.O4) != null) {
            if (!c20814216Qf.LIZJ.isEmpty()) {
                ArrayList<C20814716Qk> arrayList = c20814216Qf.LIZJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<C20814716Qk> it = arrayList.iterator();
                while (it.hasNext()) {
                    C20814716Qk next = it.next();
                    int i = next.LIZLLL;
                    Map<String, ? extends Object> map3 = next.LJ;
                    if (map3 != null) {
                        for (Map.Entry<String, ? extends Object> entry : map3.entrySet()) {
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
                                    if (c20814216Qf.LIZLLL == null) {
                                        c20814216Qf.LIZLLL = new C605302Ho();
                                    }
                                    C605302Ho c605302Ho = c20814216Qf.LIZLLL;
                                    if (c605302Ho != null) {
                                        c605302Ho.LIZ("request_params_merge_conflict", "", MapsKt__MapsKt.mapOf(TuplesKt.to("product_id", c20814216Qf.LIZ), TuplesKt.to("key", key), TuplesKt.to("priority", String.valueOf(next.LIZLLL)), TuplesKt.to("component_id", next.LIZIZ)));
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
                    String str2 = (String) ((Map.Entry) it2.next()).getKey();
                    C1022980ccP.LIZIZ(str2, PublishEventKt.getString(EmptyMap, str2), mapLIZ);
                }
            }
        }
        for (Map.Entry entry3 : ((LinkedHashMap) this.u1).entrySet()) {
            C1022980ccP.LIZIZ((String) entry3.getKey(), (String) entry3.getValue(), mapLIZ);
        }
        if (!C16PJ.LIZJ() && C966870b9u.LIZ()) {
            C16VK.LIZ(getTraceSessionId(), mapLIZ);
        }
        String str3 = (String) ((LinkedHashMap) mapLIZ).get("request_params");
        if (str3 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                for (Map.Entry entry4 : ((LinkedHashMap) this.p1).entrySet()) {
                    C1022980ccP.LIZ((String) entry4.getKey(), entry4.getValue(), jSONObject);
                }
                mapLIZ.put("request_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return mapLIZ;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.goo4", "grep", "org/json/JSONException", ProfileManager.VERSION);
                new C605302Ho().LIZ("request_params_append_error", Log.getStackTraceString(e), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", e.getMessage())));
            }
        }
        return mapLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final C1909870zgs vV() {
        String str;
        boolean z;
        Pair pair;
        boolean z2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String traceSessionId;
        Object obj6;
        String string;
        Map<String, String> map = this.b1;
        Uri uri = null;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("hide_nav_bar");
        } else {
            str = null;
        }
        boolean zEquals = TextUtils.equals(str, ProfileManager.VERSION);
        if (!this.Z && zEquals) {
            z = false;
        } else {
            z = true;
        }
        this.C1 = z;
        boolean z3 = !IW();
        String str2 = this.u2;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMonitorUUID");
            str2 = null;
        }
        long jCa = Ca();
        long jElapsedRealtime = 0;
        if (this.p2 != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.p2;
        }
        C1906420zbJ c1906420zbJ = new C1906420zbJ(str2, jCa, jElapsedRealtime, 8);
        GoodsDetailIDitoApiRequestBizWrapper goodsDetailIDitoApiRequestBizWrapperQW = QW(null);
        DitoScrollConfig ditoScrollConfig = DitoScrollConfig.HEADER_FOOTER;
        if (ZW()) {
            pair = null;
        } else {
            pair = new Pair("goods_detail_status_view", new DitoPageStatusData(true, "", "", "", "", Boolean.FALSE, 0, 0, true));
        }
        C1909890zgu c1909890zgu = new C1909890zgu(pair, null, z3, true, true, 606);
        if (ABManager.getInstance().getIntValue(true, "goods_detail_disable_post_body", 31744, 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1909870zgs c1909870zgs = new C1909870zgs("goods_detail_page", goodsDetailIDitoApiRequestBizWrapperQW, null, null, null, c1906420zbJ, ditoScrollConfig, c1909890zgu, !z2, 228572);
        ConcurrentHashMap<String, String> concurrentHashMap = c1909870zgs.LJIIJ;
        Map<String, String> map2 = this.b1;
        String str3 = "";
        if (map2 == null || (obj = ((LinkedHashMap) map2).get("enter_from")) == null) {
            obj = "";
        }
        concurrentHashMap.put("enter_from", obj);
        ConcurrentHashMap<String, String> concurrentHashMap2 = c1909870zgs.LJIIJ;
        Map<String, String> map3 = this.b1;
        if (map3 == null || (obj2 = ((LinkedHashMap) map3).get("detail_enter_page")) == null) {
            obj2 = "";
        }
        concurrentHashMap2.put("detail_enter_page", obj2);
        ConcurrentHashMap<String, String> concurrentHashMap3 = c1909870zgs.LJIIJ;
        Map<String, String> map4 = this.b1;
        if (map4 == null || (obj3 = ((LinkedHashMap) map4).get("detail_enter_method")) == null) {
            obj3 = "";
        }
        concurrentHashMap3.put("detail_enter_method", obj3);
        ConcurrentHashMap<String, String> concurrentHashMap4 = c1909870zgs.LJIIJ;
        Map<String, String> map5 = this.b1;
        if (map5 == null || (obj4 = ((LinkedHashMap) map5).get("activity_id")) == null) {
            obj4 = "";
        }
        concurrentHashMap4.put("product_id", obj4);
        ConcurrentHashMap<String, String> concurrentHashMap5 = c1909870zgs.LJIIJ;
        Map<String, String> map6 = this.b1;
        if (map6 == null || (obj5 = ((LinkedHashMap) map6).get("poi_id")) == null) {
            obj5 = "";
        }
        concurrentHashMap5.put("poi_id", obj5);
        c1909870zgs.LJIIJ.put("is_pop", this.W);
        Bundle arguments = getArguments();
        if (arguments == null || (traceSessionId = arguments.getString("dito_trace_session_id")) == null) {
            traceSessionId = C167H.LIZJ();
        }
        c1909870zgs.LJIIJ.put("dito_trace_session_id", traceSessionId);
        ConcurrentHashMap<String, String> concurrentHashMap6 = c1909870zgs.LJIIJ;
        Map<String, String> map7 = this.b1;
        if (map7 == null || (obj6 = ((LinkedHashMap) map7).get("life_mall_sub_page")) == null) {
            obj6 = "";
        }
        concurrentHashMap6.put("life_mall_sub_page", obj6);
        z4().f = new ALambdaS1026S0100000_42(this, 13);
        Map<String, String> map8 = this.b1;
        if (map8 != null) {
            for (Map.Entry entry : ((LinkedHashMap) map8).entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    c1909870zgs.LJIIL.put(entry.getKey(), value);
                }
            }
        }
        if (!C16PJ.LIZJ()) {
            Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
            C16Q6 c16q6Remove = C16VK.LIZ.remove(traceSessionId);
            if (c16q6Remove != null) {
                String str4 = c16q6Remove.LIZIZ;
                if (str4 != null && str4.length() != 0) {
                    cW().A.put("cj_duration", str4);
                }
                String str5 = c16q6Remove.LIZ;
                if (str5 != null && str5.length() != 0) {
                    cW().A.put("cj_error", str5);
                }
            }
        }
        c1909870zgs.LJIIJJI.put("goods_detail_net_viewmodel", z4());
        c1909870zgs.LJIIJJI.put("view_screen_is_full", Boolean.valueOf(this.Z));
        c1909870zgs.LJIIJJI.put("view_screen_include_full_in_popup", Boolean.valueOf(this.H0));
        ConcurrentHashMap<String, Object> concurrentHashMap7 = c1909870zgs.LJIIJJI;
        String str6 = this.m4;
        if (str6 == null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("router_uri")) != null) {
                uri = Uri.parse(string);
            }
            String strLIZIZ = C16GN.LIZIZ(uri);
            if (strLIZIZ != null) {
                str3 = strLIZIZ;
            }
        } else {
            str3 = str6;
        }
        concurrentHashMap7.put("dito_biz_code", str3);
        C16PL c16plK3 = k3();
        c16plK3.LIZ(this);
        c16plK3.LIZJ(this);
        List<InterfaceC944803fv> list = c1909870zgs.LIZJ;
        final C16RF c16rf = this.D4;
        list.add(new InterfaceC944803fv(this, c16rf) { // from class: X.16Pb
            public final Map<String, C1906280zb5> LIZ;

            @Override // X.InterfaceC944803fv
            public final Map<String, C1906280zb5> LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC944803fv
            public final BaseDitoModel<?> LIZIZ(DitoViewModel ditoViewModel, C1910320zhb c1910320zhb) {
                return C1908950zfO.LIZ(ditoViewModel, c1910320zhb, this);
            }

            {
                Intrinsics.checkNotNullParameter(this, "goodsDetailContext");
                Intrinsics.checkNotNullParameter(c16rf, "renderStateManager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("navigationBar", new C1906280zb5(new ALambdaS979S0100000_42(this, 67), AFLambdaS457S0000000_42.get$arr$(31)));
                linkedHashMap.put("navigationBar-menu", new C1906280zb5(new ALambdaS979S0100000_42(this, 68), AFLambdaS457S0000000_42.get$arr$(32)));
                linkedHashMap.put("nativeDetailPayFooter", new C1906280zb5(new ALambdaS941S0100000_4(this, 108), AFLambdaS457S0000000_42.get$arr$(33)));
                linkedHashMap.put("lynx", new C1906280zb5(new ALambdaS354S0300000_42(this, this, c16rf, 3), AFLambdaS457S0000000_42.get$arr$(34)));
                linkedHashMap.put("goods_detail_status_view", new C1906280zb5(new ALambdaS979S0100000_42(this, 69), AFLambdaS414S0000000_1.get$arr$(113)));
                this.LIZ = linkedHashMap;
            }

            @Override // X.InterfaceC944803fv
            public final BaseDitoView<?> LIZJ(Context context, C1910320zhb c1910320zhb, DitoViewModel ditoViewModel, BaseDitoModel<?> baseDitoModel) {
                return C1908950zfO.LIZIZ(this, context, c1910320zhb, ditoViewModel, baseDitoModel);
            }
        });
        Object objLLLILZ = C2401111IsM.LIZIZ.LLLILZ();
        if (objLLLILZ instanceof InterfaceC944803fv) {
            c1909870zgs.LIZJ.add(objLLLILZ);
        }
        c1909870zgs.LJI.add(new InterfaceC1909760zgh() { // from class: X.15va
            public final List<DitoEventBus> LIZ;

            {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new DitoEventBus() { // from class: X.15vY
                    @Subscribe
                    public final void onEvent(ShareCompleteEvent event) throws JSONException {
                        Intrinsics.checkNotNullParameter(event, "event");
                        DitoViewModel ditoViewModel = this.LIZ;
                        if (ditoViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            ditoViewModel = null;
                        }
                        MutableLiveData mutableLiveDataLJJJJZ = ditoViewModel.g.LJJJJZ(1, "share_im_success");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("share_complete_event", event);
                        mutableLiveDataLJJJJZ.setValue(jSONObject);
                    }
                });
                arrayList.add(new DitoEventBus() { // from class: X.15vZ
                    @Subscribe
                    public final void onEvent(ChatRoomEvent event) throws JSONException {
                        Intrinsics.checkNotNullParameter(event, "event");
                        DitoViewModel ditoViewModel = this.LIZ;
                        if (ditoViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            ditoViewModel = null;
                        }
                        MutableLiveData mutableLiveDataLJJJJZ = ditoViewModel.g.LJJJJZ(1, "share_im_dialog_close_event");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("", event);
                        mutableLiveDataLJJJJZ.setValue(jSONObject);
                    }
                });
                this.LIZ = arrayList;
            }

            @Override // X.InterfaceC1909760zgh
            public final void LIZ(DitoViewModel viewModel) {
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Iterator it = ((ArrayList) this.LIZ).iterator();
                while (it.hasNext()) {
                    DitoEventBus ditoEventBus = (DitoEventBus) it.next();
                    ditoEventBus.getClass();
                    ditoEventBus.LIZ = viewModel;
                    EventBus.getDefault().register(ditoEventBus);
                    viewModel.g.LJJLI().observeForever((androidx.lifecycle.Observer) ditoEventBus.LIZIZ.getValue());
                }
            }
        });
        return c1909870zgs;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x028b A[Catch: Exception -> 0x0295, LOOP:3: B:105:0x0285->B:107:0x028b, LOOP_END, TRY_LEAVE, TryCatch #4 {Exception -> 0x0295, blocks: (B:104:0x027a, B:105:0x0285, B:107:0x028b), top: B:171:0x027a }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0380 A[Catch: Exception -> 0x0390, LOOP:6: B:145:0x037a->B:147:0x0380, LOOP_END, TryCatch #0 {Exception -> 0x0390, blocks: (B:144:0x036f, B:145:0x037a, B:147:0x0380, B:148:0x038a), top: B:163:0x036f }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cc A[PHI: r1
      0x01cc: PHI (r1v9 java.lang.String) = (r1v6 java.lang.String), (r1v10 java.lang.String) binds: [B:69:0x01ca, B:67:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d6 A[PHI: r1
      0x01d6: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v9 java.lang.String) binds: [B:69:0x01ca, B:71:0x01ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e2  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 1091
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment.onDestroy():void");
    }

    @Override // X.InterfaceC20822816Tn
    public final void GT(C16QN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.V3).remove(listener);
    }

    @Override // X.InterfaceC19513911Gc
    public final boolean LJJIJIIJI(String str) {
        return E3().LJJIJIIJI(str);
    }

    @Override // X.C16RH
    public final void ag(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.Q4;
        aheadLoadLynxManager.getClass();
        aheadLoadLynxManager.LJII.add(nodeTag);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final boolean EV(String apiPath) {
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        DitoViewModel.LJIJ(cW(), QW(new C1916760zrz(apiPath)), null, null, null, null, 30);
        return true;
    }

    @Override // X.InterfaceC20822816Tn
    public final void dz(C16QN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.V3).contains(listener)) {
            ((ArrayList) this.V3).add(listener);
        }
    }

    @Override // X.C16RH
    public final IPoiLynxKitDelegate g9(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.Q4;
        aheadLoadLynxManager.getClass();
        return aheadLoadLynxManager.LIZLLL.get(nodeTag);
    }

    @Override // X.C16RH
    public final boolean l9(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.Q4;
        aheadLoadLynxManager.getClass();
        if (aheadLoadLynxManager.LIZ.get() > 1 || !aheadLoadLynxManager.LJI.contains(nodeTag)) {
            return false;
        }
        return true;
    }

    @Override // X.C16RH
    public final C1910770ziK ni(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.Q4;
        aheadLoadLynxManager.getClass();
        return aheadLoadLynxManager.LJFF.get(nodeTag);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final String tW(String recoveryH5Url) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(recoveryH5Url, "recoveryH5Url");
        Uri uri = this.f13640X;
        if (uri != null && (strLIZ = C1489630ol4.LIZ(uri, recoveryH5Url)) != null && C041T.LIZ(strLIZ)) {
            return strLIZ;
        }
        return recoveryH5Url;
    }

    @Override // X.C16RH
    public final boolean ud(String nodeTag) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        AheadLoadLynxManager aheadLoadLynxManager = this.Q4;
        aheadLoadLynxManager.getClass();
        return aheadLoadLynxManager.LJII.contains(nodeTag);
    }

    public final GoodsDetailIDitoApiRequestBizWrapper QW(C1916760zrz c1916760zrz) {
        return new GoodsDetailIDitoApiRequestBizWrapper(C2(), LLLZZIL(), this, new GoodsDetailBizContainerFragment$getIDitoApiRequest$1(this), X2(), new ALambdaS926S0100000_42(this, 506), new ALambdaS926S0100000_42(this, 507), c1916760zrz);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.V == null) {
            this.V = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.V.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.V.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void fX(DitoPage ditoPage) {
        String bizCode;
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
        Pair[] pairArr = new Pair[2];
        String str = this.n4;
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
        interfaceC20812616PpLLLZZIL.LJFF("goods_detail_biz_code_diff", null, MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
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
        String strLIZIZ = C16GN.LIZIZ(uri);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("biz_code_from_independent_request");
        }
        this.n4 = strLIZIZ;
        if (strLIZIZ == null) {
            strLIZIZ = string2;
        }
        this.m4 = strLIZIZ;
        this.o4 = string2;
        this.q4 = this.p4.LIZ(strLIZIZ);
        super.onAttach(context);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseGoodsDetailPage(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C041T.LIZ(event.LIZ)) {
            X2().g.setValue(new C15ON("others", i7(), 3));
        }
        X2().a.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object obj;
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL;
        super.onCreate(bundle);
        Map<String, String> map = this.b1;
        if (map != null) {
            obj = ((LinkedHashMap) map).get("life_mall_sub_page");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION) && (interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL()) != null) {
            interfaceC1917900ztpLLJLL.Ff0(NearbyHalfType.GOODS_HALF);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void vW(LayoutTypology layoutTypology) {
        if (this.G3.get() > 1) {
            return;
        }
        FrameLayout frameLayoutMV = MV();
        if (frameLayoutMV != null) {
            frameLayoutMV.setBackground(null);
        }
        C16Q2<View> c16q2 = this.G2;
        if (c16q2 != null) {
            c16q2.resetBehavior();
        }
        FrameLayout frameLayoutMV2 = MV();
        if (frameLayoutMV2 != null) {
            frameLayoutMV2.setOutlineProvider(null);
        }
        super.vW(layoutTypology);
        FrameLayout frameLayoutMV3 = MV();
        if (frameLayoutMV3 != null) {
            frameLayoutMV3.setBackgroundColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060167));
        }
        hX(this.v2);
        initBehavior();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void BW(C1909670zgY requestBean) {
        Integer numLJJLIIIJILLIZJL;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (numLJJLIIIJILLIZJL = c16pi.LJJLIIIJILLIZJL()) != null && numLJJLIIIJILLIZJL.intValue() == 1) {
            RecyclerView recyclerView2 = this.l;
            if ((recyclerView2 == null || recyclerView2.getLayoutManager() == null) && (recyclerView = this.l) != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                return;
            }
            return;
        }
        super.BW(requestBean);
    }

    public final void KW(PreloadScene preloadScene) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.con.goo4", "dopre1cact", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("status_msg", thM1869exceptionOrNullimpl.getMessage());
            int i = C20812916Ps.LIZ[preloadScene.ordinal()];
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
            interfaceC20812616PpLLLZZIL.LJFF("fragment_not_attached_to_an_activity.", null, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public final void hX(Integer num) {
        Object obj;
        int dp;
        Map<String, String> map = this.b1;
        if (map != null) {
            obj = ((LinkedHashMap) map).get("fix_height");
        } else {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, ProfileManager.VERSION);
        if (!this.Z && zAreEqual) {
            dp = DimensUtilKt.getDp(Float.valueOf(12.0f));
        } else if ((num != null && num.intValue() == 6) || this.C1 || (num != null && num.intValue() == 7)) {
            dp = 0;
        } else {
            dp = DimensUtilKt.getDp(Float.valueOf(12.0f));
        }
        this.P0 = Integer.valueOf(dp);
        FrameLayout frameLayoutMV = MV();
        if (frameLayoutMV != null) {
            frameLayoutMV.setOutlineProvider(new C08JZ(dp));
        }
        FrameLayout frameLayoutMV2 = MV();
        if (frameLayoutMV2 != null) {
            frameLayoutMV2.setClipToOutline(true);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1180380giH c1180380giHLIZ = C1180390giI.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, fragmentActivityRequireActivity);
        C673850QOm c673850QOmLJ = c1180380giHLIZ.LJ();
        c673850QOmLJ.LIZ(R.layout.__res_0x7f0d29ae, 1);
        c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
        C673850QOm c673850QOmLJ2 = c1180380giHLIZ.LJ();
        c673850QOmLJ2.LIZ(R.layout.__res_0x7f0d29af, 1);
        c673850QOmLJ2.LIZIZ.LIZLLL(c673850QOmLJ2, 0L);
        C673850QOm c673850QOmLJ3 = c1180380giHLIZ.LJ();
        c673850QOmLJ3.LIZ(R.layout.__res_0x7f0d2906, 1);
        c673850QOmLJ3.LIZIZ.LIZLLL(c673850QOmLJ3, 0L);
        C673850QOm c673850QOmLJ4 = c1180380giHLIZ.LJ();
        c673850QOmLJ4.LIZ(R.layout.__res_0x7f0d2908, 1);
        c673850QOmLJ4.LIZIZ.LIZLLL(c673850QOmLJ4, 0L);
        this.f13641Y = c1180380giHLIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        NewGoodsDetailStatusView newGoodsDetailStatusView;
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("trace_session_id");
        } else {
            strOptString = null;
        }
        if (!Intrinsics.areEqual(strOptString, getTraceSessionId())) {
            return;
        }
        String strOptString2 = c895903Vi.LIZIZ.optString("eventName");
        if (TextUtils.equals("poi_close_goods_detail", strOptString2)) {
            X2().a.setValue(Boolean.TRUE);
            return;
        }
        if (!TextUtils.equals("load_main_info_image_success", strOptString2) || (newGoodsDetailStatusView = this.E4) == null) {
            return;
        }
        newGoodsDetailStatusView.K = true;
        if (newGoodsDetailStatusView.B != NewGoodsDetailStatusView.HideLoadingViewType.LYNX_SEND_BROADCAST || newGoodsDetailStatusView.I == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onComponentDidUpdate renderFinish=:");
        sb.append(System.currentTimeMillis() - newGoodsDetailStatusView.I);
        ALog.d("NewGDSV", StringBuilderCache.release(sb));
        newGoodsDetailStatusView.LJJJLIIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void oW(Bundle bundle) {
        String str;
        ThreadLocal<String> threadLocal = C1903340zWL.LIZIZ;
        String string = threadLocal.get();
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.u2 = string;
        threadLocal.remove();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string2 = arguments.getString("router_uri");
            if (string2 != null) {
                Uri uri = Uri.parse(string2);
                this.f13640X = uri;
                HW(uri, null);
            }
            this.Z = arguments.getBoolean("is_full");
            this.H0 = arguments.getBoolean("behavior_influence_all_page");
            if (this.Z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.W = str;
            this.p2 = arguments.getLong("launch_timestamps");
        }
        KW(PreloadScene.ENTER_PAGE);
        for (Object ditoActionInterceptor : (List) this.l4.getValue()) {
            DitoActionManager ditoActionManager = cW().i;
            ditoActionManager.getClass();
            Intrinsics.checkNotNullParameter(ditoActionInterceptor, "ditoActionInterceptor");
            if (ditoActionManager.LIZLLL == null) {
                ditoActionManager.LIZLLL = new ArrayList();
            }
            List<InterfaceC1912070zkQ> list = ditoActionManager.LIZLLL;
            if (list != 0) {
                list.add(ditoActionInterceptor);
            }
        }
        this.b2 = RW();
        this.g2 = new C16T3(new C16QL(Y()), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LW(PublishEvent publishEvent) {
        boolean z;
        Map<String, Object> map;
        Object obj;
        Object obj2;
        Map<String, Object> map2;
        AheadLoadLynxManager aheadLoadLynxManager = this.Q4;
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
        OV().LJJJJZ(1, "refreshGoodsDetail").setValue(new JSONObject());
        Map<String, Object> mapParams = publishEvent.params();
        if (mapParams != null && (map2 = PublishEventKt.getMap(mapParams, "request_addition_params")) != null) {
            ((LinkedHashMap) this.u1).clear();
            Iterator<Map.Entry<String, Object>> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                String key = it2.next().getKey();
                C1022980ccP.LIZIZ(key, PublishEventKt.getString(map2, key), this.u1);
            }
        }
        Map<String, Object> mapParams2 = publishEvent.params();
        if (mapParams2 != null && (map = PublishEventKt.getMap(mapParams2, "session_addition_params")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ((LinkedHashMap) this.v1).clear();
            Iterator<Map.Entry<String, Object>> it3 = map.entrySet().iterator();
            while (it3.hasNext()) {
                String key2 = it3.next().getKey();
                C1022980ccP.LIZIZ(key2, PublishEventKt.getString(map, key2), linkedHashMap);
                C1022980ccP.LIZIZ(key2, PublishEventKt.getString(map, key2), this.v1);
            }
            HW(this.f13640X, linkedHashMap);
            ConcurrentHashMap<String, String> concurrentHashMap = cW().y;
            Map<String, String> map3 = this.b1;
            String str = "";
            if (map3 == null || (obj = ((LinkedHashMap) map3).get("enter_from")) == null) {
                obj = "";
            }
            concurrentHashMap.put("enter_from", obj);
            ConcurrentHashMap<String, String> concurrentHashMap2 = cW().y;
            Map<String, String> map4 = this.b1;
            if (map4 != null && (obj2 = ((LinkedHashMap) map4).get("activity_id")) != 0) {
                str = obj2;
            }
            concurrentHashMap2.put("product_id", str);
            z = true;
        } else {
            z = false;
        }
        this.B4.e = true;
        Map<String, Object> mapParams3 = publishEvent.params();
        if (mapParams3 != null && PublishEventKt.getBoolean(mapParams3, "is_new_goods_detail", false)) {
            C167H.LJFF(getTraceSessionId());
            cW().y.put("dito_trace_session_id", C167H.LIZJ());
            cW().A.clear();
            Map<String, String> map5 = this.b1;
            if (map5 != null) {
                for (Map.Entry entry : ((LinkedHashMap) map5).entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        cW().A.put(entry.getKey(), value);
                    }
                }
            }
            C16TR c16tr = this.b2;
            if (c16tr != null) {
                c16tr.reset();
            }
            this.b2 = RW();
            this.A4.reset();
            this.A4 = new C20825316Um();
            bX();
            this.x2 = 0L;
            this.T1 = false;
            this.V1 = false;
        }
        if (z) {
            initData();
            WW();
        }
        sW();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aX(String str) throws JSONException {
        Object obj;
        Object objCreateFailure;
        Integer numLJIIJ;
        Map<String, Object> data;
        DitoPageInfo ditoPageInfoLIZIZ = DitoExtUtilsKt.LIZIZ(cW());
        if (ditoPageInfoLIZIZ != null && (data = ditoPageInfoLIZIZ.getData()) != null) {
            obj = data.get("forbidden_project_detail_show");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION) || this.T1) {
            return;
        }
        this.x2 = SystemClock.elapsedRealtime();
        this.T1 = true;
        DitoPage ditoPage = this.I4;
        if (ditoPage != null) {
            cX(ditoPage, false);
        }
        HashMap<String, String> inputParam = LLLZZIL().LIZ();
        if (str != null) {
            ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 66);
            Intrinsics.checkNotNullParameter(inputParam, "inputParam");
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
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
                        objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.ut.goo59", "injpne", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                        jSONObject = str2;
                        objCreateFailure = jSONObject.toString();
                    }
                    inputParam.put("life_extra_info", objCreateFailure);
                    aLambdaS979S0100000_42.invoke("life_extra_info", objCreateFailure);
                } else {
                    objCreateFailure = jSONObject.toString();
                    inputParam.put("life_extra_info", objCreateFailure);
                    aLambdaS979S0100000_42.invoke("life_extra_info", objCreateFailure);
                }
            }
        }
        C1909870zgs c1909870zgsZV = ZV();
        C1022980ccP.LIZJ(inputParam, "page", c1909870zgsZV.LIZ);
        for (Map.Entry<String, String> entry : c1909870zgsZV.LJIIJ.entrySet()) {
            C1022980ccP.LIZJ(inputParam, entry.getKey(), entry.getValue());
        }
        C1022980ccP.LIZJ(inputParam, "total_duration", String.valueOf(SystemClock.elapsedRealtime() - c1909870zgsZV.LJFF.LIZIZ));
        String[] strArr2 = C16PJ.LIZ;
        C16PI c16pi2 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi2 != null && Intrinsics.areEqual(c16pi2.LJJIZ(), Boolean.TRUE)) {
            InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
            String str3 = this.V0;
            if (str3 == null || TextUtils.isEmpty(str3)) {
                str3 = "project_detail_show";
            }
            interfaceC20812616PpLLLZZIL.LJIIIIZZ(str3, inputParam, new ALambdaS921S0100000_37(this, 586));
            if (C16PJ.LJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("project_detail_show_params_");
                sb.append(getTraceSessionId());
                String strRelease = StringBuilderCache.release(sb);
                ((ArrayList) this.o3).add(strRelease);
                C167H.LJII(strRelease, inputParam);
                EventBusWrapper.post(new C20813716Qa(getTraceSessionId()));
            }
            InterfaceC20812616Pp interfaceC20812616PpLLLZZIL2 = LLLZZIL();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("event_type", "oto_stay_time");
            interfaceC20812616PpLLLZZIL2.LIZJ("groupon_detail_show", "groupon_payment", jSONObject3);
            this.L1 = Observable.just("").delay(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS926S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 77), new AConsumerS110S0100000_23((Function1) AFLambdaS383S0000000_25.get$arr$(586), 77));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) throws Throwable {
        String string;
        String strName;
        Map<String, Object> mapParams;
        Map<String, Object> map;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        int i;
        Object obj;
        String string11;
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
            string = PublishEventKt.getString(mapParams2, "trace_session_id");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, getTraceSessionId()) || (strName = event.name()) == null) {
            return;
        }
        switch (strName.hashCode()) {
            case -1558363074:
                if (strName.equals("refresh_goods_detail")) {
                    if (this.H4 != null && !this.C3) {
                        ALog.w("GDMainContainer", "receive refreshGoodsDetail request,but in default view state");
                        ((ArrayList) this.J4).add(event);
                        break;
                    } else {
                        LW(event);
                        break;
                    }
                }
                break;
            case -34955007:
                if (strName.equals("append_params_into_request_params") && (mapParams = event.params()) != null && (map = PublishEventKt.getMap(mapParams, "append_params")) != null) {
                    Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        C1022980ccP.LIZIZ(key, PublishEventKt.getString(map, key), this.p1);
                    }
                    break;
                }
                break;
            case 1048157009:
                if (strName.equals("jump_to_goods_detail_album_page")) {
                    Map<String, Object> mapParams3 = event.params();
                    String str = "";
                    if (mapParams3 == null || (obj10 = mapParams3.get("poi_id")) == null || (string2 = obj10.toString()) == null) {
                        string2 = "";
                    }
                    Map<String, Object> mapParams4 = event.params();
                    if (mapParams4 == null || (obj9 = mapParams4.get("poi_name")) == null || (string3 = obj9.toString()) == null) {
                        string3 = "";
                    }
                    Map<String, Object> mapParams5 = event.params();
                    if (mapParams5 == null || (obj8 = mapParams5.get("poi_backend_type")) == null || (string4 = obj8.toString()) == null) {
                        string4 = "";
                    }
                    Map<String, Object> mapParams6 = event.params();
                    if (mapParams6 == null || (obj7 = mapParams6.get("product_id")) == null || (string5 = obj7.toString()) == null) {
                        string5 = "";
                    }
                    Map<String, Object> mapParams7 = event.params();
                    if (mapParams7 == null || (obj6 = mapParams7.get("trace_session_id")) == null || (string6 = obj6.toString()) == null) {
                        string6 = "";
                    }
                    Map<String, Object> mapParams8 = event.params();
                    if (mapParams8 == null || (obj5 = mapParams8.get("enter_from")) == null || (string7 = obj5.toString()) == null) {
                        string7 = "";
                    }
                    Map<String, Object> mapParams9 = event.params();
                    if (mapParams9 == null || (obj4 = mapParams9.get("enter_method")) == null || (string8 = obj4.toString()) == null) {
                        string8 = "";
                    }
                    Map<String, Object> mapParams10 = event.params();
                    if (mapParams10 == null || (obj3 = mapParams10.get("anchor_tab")) == null || (string9 = obj3.toString()) == null) {
                        string9 = "";
                    }
                    Map<String, Object> mapParams11 = event.params();
                    if (mapParams11 == null || (obj2 = mapParams11.get("anchor_index")) == null || (string10 = obj2.toString()) == null) {
                        string10 = "";
                    }
                    Map<String, Object> mapParams12 = event.params();
                    if (mapParams12 != null && (obj = mapParams12.get("extra_params")) != null && (string11 = obj.toString()) != null) {
                        str = string11;
                    }
                    try {
                        i = Integer.parseInt(string10);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.goo4", "opube", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        i = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("enter_from", "project_detail_page");
                    jSONObject.put("enter_method", "click_pic_tab");
                    jSONObject.put("product_id", string5);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    PoiAlbumParams poiAlbumParams = new PoiAlbumParams(string2, string3, string7, string8, string4, string5, string6, 0, "", false, null, null, string9, false, i, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, "", null, false, false, false, false, UGCMonitor.TYPE_PHOTO, null, false, false, false, "", true);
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
                    mX();
                    break;
                }
                break;
            case 1362866241:
                if (strName.equals("close_goods_detail")) {
                    Map<String, Object> mapParams13 = event.params();
                    if (mapParams13 != null && PublishEventKt.getBoolean(mapParams13, "only_trigger_back_pressed", false)) {
                        InterfaceC20802716Lu interfaceC20802716Lu = this.H2;
                        if (interfaceC20802716Lu != null) {
                            interfaceC20802716Lu.LLIL();
                            break;
                        }
                    } else {
                        X2().a.setValue(Boolean.TRUE);
                        break;
                    }
                }
                break;
            case 1841344346:
                if (strName.equals("poi_add_recommend_expose") && (this.H1 instanceof NestedParentRecyclerView)) {
                    Map<String, Object> mapParams14 = event.params();
                    if (mapParams14 != null) {
                        obj11 = mapParams14.get("expose_config");
                    }
                    if (obj11 instanceof ArrayList) {
                        C20626515gi c20626515gi = new C20626515gi();
                        for (Object obj12 : (Iterable) obj11) {
                            if (obj12 != null && (obj12 instanceof HashMap)) {
                                Map map2 = (Map) obj12;
                                Object obj13 = map2.get("rate");
                                Object obj14 = map2.get("notice_name");
                                if ((obj13 instanceof Double) && (obj14 instanceof String)) {
                                    double dDoubleValue = ((Number) obj13).doubleValue();
                                    String noticeName = (String) obj14;
                                    Intrinsics.checkNotNullParameter(noticeName, "noticeName");
                                    ((ArrayList) c20626515gi.LIZ).add(new C20625515gY(dDoubleValue, noticeName));
                                }
                            }
                        }
                        RecyclerView recyclerView = this.H1;
                        if ((recyclerView instanceof NestedParentRecyclerView) && (nestedParentRecyclerView = (NestedParentRecyclerView) recyclerView) != null) {
                            ((ArrayList) c20626515gi.LIZ).add(new C20625515gY(0.0d, "poi_nested_scroll_pingback"));
                            nestedParentRecyclerView.setNestedBuilder(new C20626415gh(c20626515gi));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // X.InterfaceC19513911Gc
    public final void LJJIZ(String str, Map<String, ? extends Object> rawDataWrapper) {
        Intrinsics.checkNotNullParameter(rawDataWrapper, "rawDataWrapper");
        E3().LJJIZ(str, rawDataWrapper);
    }

    @Override // X.C16RH
    public final IPoiLynxKitDelegate R40(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        return E3().LJFF(this, cubeInternalSchemaModel, function1);
    }

    @Override // X.C16RH
    public final IPoiLynxKitDelegate kZ(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1) {
        return E3().LJII(this, cubeInternalSchemaModel, function1);
    }

    @Override // X.InterfaceC1913830znG
    public final void LLLLZ(Map traceDataMap, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(traceDataMap, "traceDataMap");
        traceDataMap.put("product_id", this.L0);
    }

    public final void HW(Uri uri, Map<String, String> map) {
        Map<String, String> mapLIZ = C16GN.LIZ(uri, map);
        this.b1 = mapLIZ;
        String str = (String) ((LinkedHashMap) mapLIZ).get("request_params");
        if (str == null) {
            str = "{}";
        }
        try {
            if (Intrinsics.areEqual(new JSONObject(str).optString("jump_to_middle_page"), ProfileManager.VERSION)) {
                this.g1 = true;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.goo4", "bupasp", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (this.g1) {
            jX();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void iX(int r5, android.view.ViewGroup r6) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment.iX(int, android.view.ViewGroup):void");
    }

    public final void cX(DitoPage ditoPage, boolean z) {
        String bizCode;
        String strJoinToString$default;
        Map<String, String> map;
        Context context;
        Map<String, Object> trackParams;
        if (this.V1) {
            return;
        }
        this.V1 = true;
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = LLLZZIL();
        DitoPageInfo pageInfo = ditoPage.getPageInfo();
        Map mapLJIJI = null;
        if (pageInfo != null && (trackParams = pageInfo.getTrackParams()) != null) {
            mapLJIJI = DitoExtUtilsKt.LJIJI(trackParams);
        }
        DitoPageInfo pageInfo2 = ditoPage.getPageInfo();
        if (pageInfo2 == null || (bizCode = pageInfo2.getBizCode()) == null) {
            bizCode = this.m4;
        }
        interfaceC20812616PpLLLZZIL.LJI(bizCode, z, mapLJIJI, new HashMap(this.v1));
        J3().LJ(LLLZZIL());
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL2 = LLLZZIL();
        C15C7 c15c7LJIIIZ = interfaceC20812616PpLLLZZIL2.LJIIIZ();
        if (c15c7LJIIIZ != null) {
            List<C320230CaA> list = c15c7LJIIIZ.LIZ;
            List<C320230CaA> list2 = c15c7LJIIIZ.LIZIZ;
            if ((!list.isEmpty()) && (((map = this.b1) == null || ((LinkedHashMap) map).get("goods_mock_debug_label") == null) && (context = getContext()) != null)) {
                ((IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class)).getMobConflictWarningView(context);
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
                interfaceC20812616PpLLLZZIL2.LIZIZ("trackParamsConflictHappen", MapsKt__MapsKt.mapOf(pairArr));
            }
            if (!list2.isEmpty()) {
                Pair[] pairArr2 = new Pair[2];
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((C320230CaA) it3.next()).LIZ());
                }
                pairArr2[0] = TuplesKt.to("keyList", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                pairArr2[1] = TuplesKt.to("conflictDetail", FormatExtensionKtKt.toJSONString(list2));
                interfaceC20812616PpLLLZZIL2.LJFF("trackParamsInBlackListConflictHappen", null, MapsKt__MapsKt.mapOf(pairArr2));
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        ViewTreeObserver viewTreeObserver;
        DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic;
        DialogWithWindowVisibility dialog;
        Context context;
        int iIntValue;
        ViewGroup viewGroup;
        C16PI c16pi;
        Integer numLJJIJLIJ;
        RecyclerView recyclerView;
        Window window;
        NestedParentRecyclerView nestedParentRecyclerView;
        Integer numLJIILIIL;
        Intrinsics.checkNotNullParameter(view, "view");
        this.H1 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f91);
        FrameLayout frameLayoutMV = MV();
        if (frameLayoutMV != null) {
            frameLayoutMV.setBackgroundColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060167));
        }
        RecyclerView recyclerView2 = this.H1;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(0, 0, 0, SettingsManager.getInstance().getIntValue("goods_detail_default_padding", 0));
        }
        String[] strArr = C16PJ.LIZ;
        NewGoodsDetailStatusView.SkeletonViewType skeletonViewType = null;
        C16PI c16pi2 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if ((c16pi2 == null || (numLJIILIIL = c16pi2.LJIILIIL()) == null || numLJIILIIL.intValue() == 1) && (viewTreeObserver = UV().getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.M4);
        }
        RecyclerView recyclerView3 = this.H1;
        if (recyclerView3 instanceof NestedParentRecyclerView) {
            C16WK c16wk = (C16WK) recyclerView3;
            if (c16wk != null) {
                c16wk.setTrackException(new ALambdaS1026S0100000_42(this, 14));
            }
            RecyclerView recyclerView4 = this.H1;
            if ((recyclerView4 instanceof NestedParentRecyclerView) && (nestedParentRecyclerView = (NestedParentRecyclerView) recyclerView4) != null) {
                C20626515gi c20626515gi = new C20626515gi();
                ((ArrayList) c20626515gi.LIZ).add(new C20625515gY(0.0d, "poi_nested_scroll_pingback"));
                nestedParentRecyclerView.setNestedBuilder(new C20626415gh(c20626515gi));
            }
        }
        if (this.Z) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            C0HJI.LIZ(window);
        }
        WW();
        Boolean boolLIZ = E3().LIZIZ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && (recyclerView = this.H1) != null) {
            DefaultViewVisibilityDirector defaultViewVisibilityDirector = this.B4;
            if ((defaultViewVisibilityDirector instanceof DefaultViewVisibilityDirector) && defaultViewVisibilityDirector != null) {
                defaultViewVisibilityDirector.LIZJ(recyclerView);
            }
        }
        super.onViewCreated(view, bundle);
        hX(this.v2);
        X2().e.observe(this, new C2283108qI(new ALambdaS915S0100000_31(this, 203)));
        X2().f.observe(this, new C2283108qI(new ALambdaS926S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        z4().c.observe(this, new AObjectS149S0100000_9(this, 34));
        z4().a.observe(this, new C2283108qI(new ALambdaS907S0100000_23(this, 473)));
        cW().g.LJJLJLI().observe(this, new C2283108qI(new ALambdaS926S0100000_42(this, 512)));
        OV().LJJJJZ(1, "onOuterSpaceClick").observeForever(new C2283108qI(new ALambdaS926S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        OV().LJJLJLI().observe(this, new C2283108qI(new ALambdaS915S0100000_31(this, 204)));
        C518790KGc.LIZ(OV(), "is_pop", this.W);
        C518790KGc.LIZ(OV(), "biz_code", this.m4);
        C16PI c16pi3 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi3 == null || !Intrinsics.areEqual(c16pi3.LJJJ(), bool)) {
            mX();
        }
        initBehavior();
        if (ZW() && !this.G4 && (context = getContext()) != null) {
            C16RF c16rf = this.D4;
            DitoPageStatusData ditoPageStatusData = new DitoPageStatusData(true, "", "", "", "", Boolean.FALSE, 0, 0, true);
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 598);
            Integer num = this.P0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            NewGoodsDetailStatusView.SkeletonViewType skeletonViewTypeVW = VW();
            NewGoodsDetailStatusView.HideLoadingViewType hideLoadingViewType = NewGoodsDetailStatusView.HideLoadingViewType.LYNX_REND_FINISH;
            if (VW() != NewGoodsDetailStatusView.SkeletonViewType.NONE && (c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null)) != null && (numLJJIJLIJ = c16pi.LJJIJLIJ()) != null && numLJJIJLIJ.intValue() == 1) {
                hideLoadingViewType = NewGoodsDetailStatusView.HideLoadingViewType.LYNX_SEND_BROADCAST;
            }
            NewGoodsDetailStatusView newGoodsDetailStatusView = new NewGoodsDetailStatusView(context, this, c16rf, ditoPageStatusData, aLambdaS873S0100000_42, iIntValue, skeletonViewTypeVW, hideLoadingViewType, this);
            this.E4 = newGoodsDetailStatusView;
            newGoodsDetailStatusView.LJJJJLL(cW(), null);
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
                    newGoodsDetailStatusView3.setDismissCallback(new Runnable() { // from class: X.16Q0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CustomBottomBehavior customBottomBehaviorS0;
                            C16Q2<View> c16q2 = this.a.G2;
                            if (c16q2 != null && (customBottomBehaviorS0 = c16q2.S0()) != null) {
                                customBottomBehaviorS0.d = 1;
                            }
                        }
                    });
                }
            } else {
                FrameLayout frameLayoutRV = RV();
                if (frameLayoutRV != null) {
                    frameLayoutRV.addView(this.E4);
                }
            }
        }
        if (!this.Z && (dialogInterfaceOnCancelListenerC1334350kic = this.N) != null && (dialog = dialogInterfaceOnCancelListenerC1334350kic.getDialog()) != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.16Pk
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    CustomBottomBehavior customBottomBehaviorLLIIJLIL;
                    if (i == 4 && keyEvent != null && keyEvent.getAction() == 0) {
                        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = this.a;
                        GoodsDetailInternalPopupController goodsDetailInternalPopupController = goodsDetailBizContainerFragment.L4;
                        if (goodsDetailInternalPopupController != null && goodsDetailInternalPopupController.LJIIL) {
                            goodsDetailInternalPopupController.LIZ();
                            this.a.eX();
                            return true;
                        }
                        C16Q2<View> c16q2 = goodsDetailBizContainerFragment.G2;
                        if (c16q2 != null && (customBottomBehaviorLLIIJLIL = c16q2.LLIIJLIL()) != null) {
                            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment2 = this.a;
                            if (goodsDetailBizContainerFragment2.kX()) {
                                C20814416Qh c20814416Qh = goodsDetailBizContainerFragment2.N4;
                                if (c20814416Qh != null) {
                                    c20814416Qh.LIZIZ();
                                }
                                return true;
                            }
                            goodsDetailBizContainerFragment2.X2().g.setValue(new C15ON("others", goodsDetailBizContainerFragment2.i7(), 1));
                            customBottomBehaviorLLIIJLIL.setState(5);
                            return true;
                        }
                    }
                    return false;
                }
            });
        }
        if (!C16PJ.LIZJ()) {
            C20814416Qh c20814416Qh = new C20814416Qh(getTraceSessionId());
            this.N4 = c20814416Qh;
            ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
            if (iLifeDataBoardServiceLJIIJ != null) {
                iLifeDataBoardServiceLJIIJ.LIZLLL(c20814416Qh.LIZ, c20814416Qh, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("subscribeDomain ");
                sb.append(c20814416Qh.LIZ);
                ALog.i("BackInterceptManager", StringBuilderCache.release(sb));
            }
            C20814216Qf c20814216Qf = new C20814216Qf(getTraceSessionId(), this.L0);
            this.O4 = c20814216Qf;
            ILifeDataBoardService iLifeDataBoardServiceLJIIJ2 = LifeDataBoardServiceImpl.LJIIJ();
            if (iLifeDataBoardServiceLJIIJ2 != null) {
                iLifeDataBoardServiceLJIIJ2.LIZLLL(c20814216Qf.LIZIZ, c20814216Qf, false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("subscribeDomain ");
                sb2.append(c20814216Qf.LIZIZ);
                ALog.i("RefreshParamsManager", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, final ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        Iterator<T> it = R4.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.P4);
        }
        EventBusWrapper.post(new C1905980zab(this.x1, true));
        cW().g.LJJIFFI().observe(this, new C2283108qI(new ALambdaS921S0100000_37(this, 587)));
        initData();
        if (IW()) {
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.16Q8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.iX(this.a.PW(), viewGroup);
                    }
                });
            }
            FragmentActivity activity = getActivity();
            if (!(activity instanceof Context)) {
                activity = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((Context) activity);
            breakPointConfig.setOrientation(1);
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.16Pn
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    String str;
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    if (breakPointUpdate.LIZ == 1) {
                        Map<String, String> map = this.a.b1;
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
                            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.16Px
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int iPW = goodsDetailBizContainerFragment.PW();
                                    goodsDetailBizContainerFragment.iX(iPW, viewGroup2);
                                    Iterator<C16QN> it2 = goodsDetailBizContainerFragment.V3.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().LIZIZ(iPW);
                                    }
                                }
                            });
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.P3 = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    public final void GW(String str, C1916580zrh c1916580zrh, String str2, Map<String, String> map) {
        String str3;
        String str4;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("api_path", "/aweme/v2/poi/user/trade/product/info/");
        String str5 = null;
        if (c1916580zrh != null) {
            str3 = c1916580zrh.LIZJ;
        } else {
            str3 = null;
        }
        pairArr[1] = TuplesKt.to("api_log_id", str3);
        if (c1916580zrh != null) {
            str4 = c1916580zrh.LIZ;
        } else {
            str4 = null;
        }
        pairArr[2] = TuplesKt.to("status_code", str4);
        if (c1916580zrh != null) {
            str5 = c1916580zrh.LIZIZ;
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
}
