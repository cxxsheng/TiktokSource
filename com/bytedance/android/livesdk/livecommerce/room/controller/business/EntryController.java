package com.bytedance.android.livesdk.livecommerce.room.controller.business;

import X.AbstractC2343881GiF;
import X.AbstractC621950OKw;
import X.C0D23;
import X.C0IQ5;
import X.C0ISU;
import X.C0OMO;
import X.C0OMP;
import X.C0OP7;
import X.C0OR7;
import X.C0OSP;
import X.C0OTQ;
import X.C0OTU;
import X.C0OTY;
import X.C0OV6;
import X.C0OWD;
import X.C0OWF;
import X.C0OWI;
import X.C0OWM;
import X.C0OWP;
import X.C0OX1;
import X.C0OXB;
import X.C0OXC;
import X.C0OXI;
import X.C0OXR;
import X.C0OXW;
import X.C0OXX;
import X.C0OXY;
import X.C0OXZ;
import X.C0OYD;
import X.C0US7;
import X.C1354950lFq;
import X.C15ZT;
import X.C1878970yt2;
import X.C187Z;
import X.C1902510zV0;
import X.C19871112iA;
import X.C1E87;
import X.C1EM4;
import X.C20601615ch;
import X.C212740187b;
import X.C2214451Bey;
import X.C2214461Bez;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2214541Bf7;
import X.C2236491CYq;
import X.C2319208w7;
import X.C2344151Gig;
import X.C2345541Gkv;
import X.C2346271Gm6;
import X.C2346281Gm7;
import X.C2346411GmK;
import X.C2346421GmL;
import X.C2347071GnO;
import X.C2347201Gnb;
import X.C2347221Gnd;
import X.C2400341Ir7;
import X.C2406121J1b;
import X.C321390Cc2;
import X.C5804027z;
import X.C621860OKn;
import X.C622130OLo;
import X.C622230OLy;
import X.C622280OMd;
import X.C623350OQg;
import X.C623360OQh;
import X.C623390OQk;
import X.C623400OQl;
import X.C623480OQt;
import X.C623880OSh;
import X.C623930OSm;
import X.C624110OTe;
import X.C624480OUp;
import X.C624550OUw;
import X.C624970OWm;
import X.C625010OWq;
import X.C625110OXa;
import X.C625170OXg;
import X.C625280OXr;
import X.C625290OXs;
import X.C625310OXu;
import X.C625320OXv;
import X.C632010Ojs;
import X.C632020Ojt;
import X.C637440Osd;
import X.C637450Ose;
import X.C637460Osf;
import X.C637470Osg;
import X.C637480Osh;
import X.C637490Osi;
import X.C637500Osj;
import X.C980220bVR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1878940ysz;
import X.InterfaceC1902420zUr;
import X.InterfaceC2344371Gj2;
import X.InterfaceC2351731Guu;
import X.InterfaceC2408281J9j;
import X.InterfaceC2408381J9t;
import X.InterfaceC621790OKg;
import X.InterfaceC623030OPa;
import X.InterfaceC624230OTq;
import X.InterfaceC624660OVh;
import X.InterfaceC625260OXp;
import X.RunnableC1233840i6V;
import X.RunnableC2347191Gna;
import X.RunnableC625220OXl;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECDirectedFLashSaleEntrance;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECFloatingButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECHourRankEntrance;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECPublicScreenBottomWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarMain;
import com.bytedance.android.ec.adapter.api.logger.IECExternalRoomLogger;
import com.bytedance.android.ec.adapter.api.logger.IECLivePromotionActionListener;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.live.api.commerce.ICommerceEntranceData;
import com.bytedance.android.ec.live.api.commerce.event.ECHideAllLiveDialogFragmentEvent;
import com.bytedance.android.ec.live.api.commerce.event.ECShoppingCartTaskEvent;
import com.bytedance.android.ec.live.api.commerce.param.ICommerceInfoTracer;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.local.api.ErrorType;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.LoggerConsumer;
import com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.SlardarConsumer;
import com.bytedance.android.livesdk.livecommerce.actionrecord.consumer.TrackerConsumer;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.event.refactor.EntranceShowStatusByRoomState;
import com.bytedance.android.livesdk.livecommerce.event.refactor.ReportWhenEnter;
import com.bytedance.android.livesdk.livecommerce.event.refactor.RequestLivePromotions;
import com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator;
import com.bytedance.android.livesdk.livecommerce.network.response.ECEnterRequestData;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashResponse;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.LynxAnchorPromotionListUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$FromSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.RelatedInfoManager;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectInfo;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectPriority;
import com.bytedance.android.livesdk.livecommerce.room.utils.json.JSONDslUtilKt;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right.BottomRightWidgetV2;
import com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow.FloatWindowWidget;
import com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow.KMPFloatWindowWidget;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.PromotionCardLoadOptUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.publicscreen.PublicScreenBottomWidget;
import com.bytedance.android.livesdk.livecommerce.room.widgets.publicscreen.PublicScreenBottomWidgetV2;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ECToolbarHandler;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shoppingcart.ShoppingCart;
import com.bytedance.android.livesdk.livecommerce.room.widgets.shortcut.ShortCutWidget;
import com.bytedance.android.livesdk.livecommerce.router.ECLiveSchemaBuilder;
import com.bytedance.android.livesdk.livecommerce.utils.ECCartMonitor;
import com.bytedance.android.livesdk.livecommerce.utils.ECEnterRoomJumpLogUtils;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS476S0000000_14;
import kotlin.jvm.internal.ALambdaS127S0110000_14;
import kotlin.jvm.internal.ALambdaS33S1201000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class EntryController extends C0OXR implements ICommerceInfoTracer, InterfaceC2408381J9t {
    public static final boolean T1 = EComABUtils.enableOptCouponLoad();
    public static final boolean V1 = EComABUtils.enableEnterRoomInitAdjust();
    public View A;
    public InterfaceC2351731Guu B;
    public boolean C;
    public Boolean C1;
    public boolean D;
    public long E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean H0;
    public final Lazy H1;
    public C980220bVR I;

    /* renamed from: J, reason: collision with root package name */
    public String f6854J;
    public String K;
    public int L;
    public boolean L0;
    public final RunnableC1233840i6V L1;
    public String M;
    public Runnable N;

    /* renamed from: O, reason: collision with root package name */
    public String f6855O;
    public String P;
    public boolean P0;
    public boolean P1;
    public InterfaceC2408281J9j Q;
    public Runnable R;
    public final C0OXC S;
    public int T;
    public C0OXI U;
    public C0IQ5 V;
    public boolean V0;
    public Disposable W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f6856X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f6857Y;
    public boolean Z;
    public boolean b1;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean g1;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6858m;
    public boolean n;
    public Integer o;
    public boolean p;
    public boolean p1;
    public boolean q;
    public boolean r;
    public C15ZT s;

    /* renamed from: t, reason: collision with root package name */
    public ShoppingCart f6859t;
    public ShortCutWidget u;
    public boolean u1;
    public C0OXZ v;
    public boolean v1;
    public C0OX1 w;
    public boolean x;
    public InterfaceC623030OPa x1;
    public boolean y;
    public final CompositeDisposable y1;
    public boolean z;

    public static /* synthetic */ void LJJLIIIJJI() {
    }

    @Override // X.InterfaceC2408381J9t
    public void LIZIZ() {
        this.G = true;
    }

    public final C0OTY LJJJJLL() {
        return null;
    }

    public final void LLIIZ(C0OTY c0oty) {
    }

    public final String LJJJJI() {
        return this.f6855O;
    }

    public final String LJJJJIZL() {
        return this.P;
    }

    public final C0OX1 LJJJJJ() {
        return this.w;
    }

    public final C0OXC LJJJJJL() {
        return this.S;
    }

    public final boolean LJJJJL() {
        return this.n;
    }

    public final Disposable LJJJJLI() {
        return this.W;
    }

    public final InterfaceC623030OPa LJJJJZ() {
        return this.x1;
    }

    public final long LJJJJZI() {
        return this.l;
    }

    public final boolean LJJJLIIL() {
        return this.D;
    }

    public final boolean LJJJLL() {
        return this.C;
    }

    public final C0IQ5 LJJJZ() {
        return this.V;
    }

    public final C0OXI LJJL() {
        return this.U;
    }

    public final int LJJLIIIIJ() {
        return this.T;
    }

    public final Runnable LJJLIIIJILLIZJL() {
        return this.R;
    }

    public final Runnable LJJLIIIJJIZ() {
        return this.N;
    }

    public final InterfaceC2351731Guu LJJLIIIJL() {
        return this.B;
    }

    public final View LJJLIIIJLJLI() {
        return this.A;
    }

    public final ShoppingCart LJJLIIJ() {
        return this.f6859t;
    }

    public final String LJJLIL() {
        return this.M;
    }

    public final String LJJLJ() {
        return this.f6854J;
    }

    public final String LJJLJLI() {
        return this.K;
    }

    public final int LJJLL() {
        return this.L;
    }

    public final boolean LJLJI() {
        return this.H;
    }

    public final boolean LJLJL() {
        return this.f6858m;
    }

    public final boolean LJLJLLL() {
        return this.G;
    }

    @JvmStatic
    public static final EntryController LJJIZ() {
        return ControllerCenter.LJ(null, null);
    }

    private final void LJLIIIL() {
        if (!this.y) {
            this.y = true;
            LLJJJ();
        }
    }

    private final void LJLILLLLZI() {
        LJJII();
        LJJIII();
        LJJIIJZLJL();
    }

    private final void LLJJJ() {
        if (this.y && this.p) {
            LJLLJ();
        }
    }

    @Override // X.C0OXR
    public void LJJIJIIJI() {
        super.LJJIJIIJI();
        this.z = false;
        this.G = false;
    }

    public final C625320OXv LJJJJ() {
        return (C625320OXv) this.f6857Y.getValue();
    }

    public final InterfaceC624230OTq LJJLIIIJ() {
        return (InterfaceC624230OTq) this.f6856X.getValue();
    }

    public final RelatedInfoManager LJJLIIIJLLLLLLLZ() {
        return (RelatedInfoManager) this.H1.getValue();
    }

    public final void LJLLL() {
        LJJIIJ().LJJIII().LJJJJ();
    }

    private final void LJLLLLLL() {
        this.s = new C15ZT(LJIIIZ());
        InterfaceC2344371Gj2 interfaceC2344371Gj2LJJIJ = LJJIJ();
        C15ZT c15zt = this.s;
        if (c15zt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankEntry");
            c15zt = null;
        }
        interfaceC2344371Gj2LJJIJ.LJ(c15zt, ECHourRankEntrance.INSTANCE);
    }

    private final void LLJJJIL() {
        if (this.P0 && this.V0) {
            LJLLL();
        } else {
            if (!this.V0) {
                return;
            }
            UtilityKotlinExtentionsKt.LIZIZ.postDelayed(this.L1, 1000L);
        }
    }

    private final void LLJJJJJIL() {
        if (C1E87.LIZ() == 0) {
            LJJIIJ().LJJIJL().LLJLLIL("cart_entrance");
        }
    }

    public final boolean LJLJJL() {
        if (LJJ() && LJJIIZ().getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE")) {
            return true;
        }
        return false;
    }

    public final boolean LJLJLJ() {
        if (LJJIIZ().getExtra().getInt("EXTRA_INT_SHOW_CART") == 1) {
            return true;
        }
        return false;
    }

    public final void LL() {
        ECLiveEntranceMonitor.trace("call onCardLoadFinish", "EntryController", false);
        this.V0 = true;
        if (T1) {
            LLJJJIL();
            return;
        }
        boolean z = C0OXC.LJFF;
        if (!C0OXC.LJIILIIL) {
            return;
        }
        LJLLL();
    }

    public final void LLFZ() {
        if (!this.x) {
            LJIIJJI().el1().getValue().LJIIJJI();
            UtilityKotlinExtentionsKt.LIZIZ.post(new Runnable() { // from class: X.0OXh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECLivePerformanceMonitor value = this.a.LJIIJJI().el1().getValue();
                    value.getClass();
                    value.LJIJ(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_live_shopping_bag", "render_end");
                    String str = value.LJIIL;
                    if (str != null) {
                        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                        commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.RENDER_DURATION);
                        commerceMonitorManager.stopMetricDurationMonitor(str, MetricNames.DURATION);
                    }
                    EntryController entryController = this.a;
                    if (!entryController.x) {
                        entryController.x = true;
                        ECLivePerformanceMonitor value2 = entryController.LJIIJJI().el1().getValue();
                        value2.LJIJJ("ec_perf_duration_live_shopping_bag");
                        String str2 = value2.LJIIL;
                        if (str2 != null) {
                            CommerceMonitorManager.INSTANCE.reportAndRemoveDurationMonitor(str2);
                        }
                        value2.LJIIL = null;
                        this.a.LJJIIJ().LJJIJL().LLIIIILZ(SystemClock.elapsedRealtime());
                        C0OXL value3 = this.a.LJIIJJI().fl1().getValue();
                        value3.getClass();
                        value3.LIZ = SystemClock.elapsedRealtime();
                    }
                }
            });
        }
    }

    public final void LLJJIJIIJIL() {
        View viewSafe;
        ShoppingCart shoppingCart = this.f6859t;
        if (shoppingCart != null && (viewSafe = shoppingCart.getViewSafe()) != null) {
            LJJIIJ().LJJIJIL().LJJIJIL("shopping_cart", viewSafe);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onStart() {
        ShoppingCart shoppingCart;
        super.onStart();
        if (LJIL()) {
            LJLIIIL();
        }
        if (LJIJI() && (shoppingCart = this.f6859t) != null) {
            shoppingCart.updateContext(LJIIIZ());
        }
    }

    private final boolean LJJIJLIJ() {
        C2346411GmK c2346411GmKLJIIJJI = LJIIJJI();
        if (c2346411GmKLJIIJJI == null) {
            return false;
        }
        boolean z = c2346411GmKLJIIJJI.il1().getValue().getBoolean("EXTRA_BOOL_ROOM_HAS_CART_INFO", false);
        boolean z2 = c2346411GmKLJIIJJI.il1().getValue().getBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE");
        if (z || !z2) {
            return false;
        }
        return true;
    }

    private final void LJJJIL() {
        final String strLJJII = LJJII();
        String strLJJIII = LJJIII();
        final String strLJJIIJZLJL = LJJIIJZLJL();
        CoreRequests.LJIIIIZZ(strLJJII, strLJJIII, strLJJIIJZLJL, LJJIIZI(), new InterfaceC1902420zUr<ECPromotionList>() { // from class: X.0OXw
            @Override // X.InterfaceC1902420zUr
            public final void onError(Throwable th) {
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
            @Override // X.InterfaceC1902420zUr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList r4) {
                /*
                    r3 = this;
                    com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList r4 = (com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList) r4
                    com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r2 = r3.LIZ
                    if (r4 == 0) goto L36
                    int r1 = r4.p
                    r0 = 1
                    if (r1 != r0) goto L36
                Lb:
                    r2.LLILIL(r0)
                    com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r1 = r3.LIZ
                    boolean r0 = r1.LJJJLIIL()
                    r1.LLILL(r0)
                    com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r0 = r3.LIZ
                    boolean r0 = r0.LJJJLIIL()
                    if (r0 == 0) goto L35
                    com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r2 = r3.LIZ
                    com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C0OP7.LIZ
                    long r0 = android.os.SystemClock.elapsedRealtime()
                    r2.E = r0
                    X.1Gm6 r2 = new X.1Gm6
                    java.lang.String r1 = r2
                    java.lang.String r0 = r3
                    r2.<init>(r1, r0)
                    r2.LJII()
                L35:
                    return
                L36:
                    r0 = 0
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C625330OXw.onSuccess(java.lang.Object):void");
            }
        });
        CoreRequests.LJI(new InterfaceC1902420zUr<ECFlashResponse>() { // from class: X.1Gl3
            @Override // X.InterfaceC1902420zUr
            public final void onError(Throwable th) {
                this.LIZ.LLFFF(new C2347071GnO(0, false));
            }

            @Override // X.InterfaceC1902420zUr
            public final void onSuccess(ECFlashResponse eCFlashResponse) {
                ECFlashResponse eCFlashResponse2 = eCFlashResponse;
                if (eCFlashResponse2 != null) {
                    this.LIZ.LLFFF(new C2347071GnO(eCFlashResponse2.getHasAuth(), eCFlashResponse2.isOpen()));
                    this.LIZ.LJJIIJ().LJJIJ().LJJJLL(eCFlashResponse2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryFlashAuth res=");
                sb.append(ECLiveEntranceMonitor.getNullStr(eCFlashResponse2));
                ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), null, false);
            }
        });
    }

    private final boolean LJLJJLL() {
        C0D23.LIZ.getClass();
        if (C0D23.LIZ().LJIILIIL()) {
            Boolean bool = this.C1;
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean zIsEnableLiveOptSlot = EComABUtils.isEnableLiveOptSlot();
            this.C1 = Boolean.valueOf(zIsEnableLiveOptSlot);
            return zIsEnableLiveOptSlot;
        }
        return EComABUtils.isEnableLiveOptSlot();
    }

    private final void LLII() {
        if (LJJ() && LJIJI()) {
            ECRoomState eCRoomStateLJJIIZ = LJJIIZ();
            BuildersKt__Builders_commonKt.launch$default(LJIILL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EntryController$reportAdParams$1(this, eCRoomStateLJJIIZ.getReportParams(), eCRoomStateLJJIIZ, null), 2, null);
        }
    }

    private final void LLJJJJ() {
        InterfaceC2408281J9j floatWindowWidget;
        if (this.p && this.u1 && this.Q == null) {
            if (ECLiveABUtils.INSTANCE.getENABLE_KMP_POP_CARD()) {
                floatWindowWidget = new KMPFloatWindowWidget(LJIIIZ(), LJIIJJI(), LJJIJ());
            } else {
                floatWindowWidget = new FloatWindowWidget(LJIIIZ(), LJIIJJI(), LJJIJ());
            }
            this.Q = floatWindowWidget;
            floatWindowWidget.load();
        }
    }

    public final ShoppingCart LJJIL() {
        C2346411GmK c2346411GmKLJIIJJI;
        if (C625110OXa.LIZJ(Boolean.valueOf(LJIIZILJ())) || (c2346411GmKLJIIJJI = LJIIJJI()) == null) {
            return null;
        }
        return new ShoppingCart(LJIIIZ(), c2346411GmKLJIIJJI, this, LJJIIJ().LJJII());
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onActivityCreated() throws JSONException {
        super.onActivityCreated();
        boolean z = true;
        this.g = true;
        int i = PluginResourcesKt.pluginResources(LJIIIZ()).getConfiguration().orientation;
        Integer num = this.o;
        if (num == null || num.intValue() == i) {
            z = false;
        }
        this.n = z;
        this.o = Integer.valueOf(i);
        if (!LJIL()) {
            ECCartMonitor.LJ();
        }
        LLJJIJIL("onActivityCreated");
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onCreate() {
        super.onCreate();
        this.h = true;
        C2347201Gnb.LIZ = false;
        C2347201Gnb.LIZIZ = true;
        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, C2347201Gnb.LJ);
        C0OXC c0oxc = this.S;
        if (c0oxc != null) {
            c0oxc.LIZ = null;
            c0oxc.LIZIZ = false;
            c0oxc.LIZJ = false;
            c0oxc.LIZLLL = null;
            C0OXC.LJIILL = C0OXC.LJFF;
            C0OXC.LJIILLIIL = null;
        }
    }

    private final void LJJJ() {
        IECUserTrackerMarketingService marketingService;
        if (!this.Z && LJIJI()) {
            this.Z = true;
            ECSdk eCSdk = ECSdk.INSTANCE;
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null) {
                iECUserTrackerService.enterPage(new UserTrackerContext(LJIIIZ(), "live", false, null, null));
            }
            IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService2 != null && (marketingService = iECUserTrackerService2.getMarketingService()) != null) {
                marketingService.postAction("live_total_visit_seconds", PostActionType.START_DURATION, "live");
            }
            IECAPTService iECAPTService = (IECAPTService) eCSdk.getService(IECAPTService.class);
            if (iECAPTService != null) {
                iECAPTService.record(new C625310OXu(LJJIIZ()));
            }
            LLIIIJ(LJJIIZ());
            C0OTQ c0otqLJJIL = LJJIIJ().LJJII().LJJIL();
            C0OTU c0otu = new C0OTU() { // from class: X.0OTW
                @Override // X.C0OTU
                public final void LIZIZ(String productId, C0OTV productRecord) {
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    Intrinsics.checkNotNullParameter(productRecord, "productRecord");
                }

                @Override // X.C0OTU
                public final void LIZ(String productId, C0OTR product) {
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    Intrinsics.checkNotNullParameter(product, "product");
                    C0OTY c0otyLJJJJLL = this.LIZ.LJJJJLL();
                    if (c0otyLJJJJLL != null) {
                        c0otyLJJJJLL.LIZ();
                    }
                }
            };
            c0otqLJJIL.getClass();
            c0otqLJJIL.LJ.add(c0otu);
        }
    }

    private final Map<String, String> LJJJLZIJ() {
        String enterFromMerge;
        String enterMethod;
        String displayAnchorId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveRoomParams liveRoomParamsLJJJIL = C2344151Gig.LIZJ(LJJIIJ().LJJII(), LJIIJJI().pl1().getValue()).LJJJIL();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        String roomId = null;
        if (liveRoomParamsLJJJIL != null) {
            enterFromMerge = liveRoomParamsLJJJIL.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        if (liveRoomParamsLJJJIL != null) {
            enterMethod = liveRoomParamsLJJJIL.getEnterMethod();
        } else {
            enterMethod = null;
        }
        linkedHashMap.put("enter_method", enterMethod);
        if (liveRoomParamsLJJJIL != null) {
            displayAnchorId = liveRoomParamsLJJJIL.getDisplayAnchorId();
        } else {
            displayAnchorId = null;
        }
        linkedHashMap.put("anchor_id", displayAnchorId);
        if (liveRoomParamsLJJJIL != null) {
            roomId = liveRoomParamsLJJJIL.getRoomId();
        }
        linkedHashMap.put("room_id", roomId);
        return linkedHashMap;
    }

    private final void LJLL() {
        IECUserTrackerMarketingService marketingService;
        if (this.Z && LJIJI()) {
            this.Z = false;
            ECSdk eCSdk = ECSdk.INSTANCE;
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("live_total_visit_seconds", PostActionType.END_DURATION, "live");
            }
            IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService2 != null) {
                iECUserTrackerService2.leavePage(new UserTrackerContext(LJIIIZ(), "live", false, null, null));
            }
        }
    }

    private final void LJLLLL() {
        boolean zLJLJLJ;
        if (!this.L0 && EComABUtils.isEnableEnterRequest()) {
            this.L0 = true;
            if (LJJ()) {
                zLJLJLJ = LJLJLJ();
            } else {
                zLJLJLJ = false;
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("EntryController");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadEnterRoomInfo isRoomStateAttached: ");
            sb.append(LJJ());
            sb.append(" isEcom: ");
            sb.append(zLJLJLJ);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            UtilityKotlinExtentionsKt.LJFF(new ALambdaS127S0110000_14(this, zLJLJLJ, 0));
        }
    }

    private final void LLD() {
        C0OXZ c0oxz;
        C0OV6 contextControl = LJJIIJ().LJJII();
        Intrinsics.checkNotNullParameter(contextControl, "contextControl");
        C621860OKn.LIZ(false, contextControl);
        C980220bVR c980220bVR = this.I;
        if (c980220bVR != null) {
            c980220bVR.LIZ();
        }
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
        QmiHandler.removeCallbacks2(transmitHandler, C2347201Gnb.LJ);
        C15ZT c15zt = null;
        QmiHandler.removeCallbacksAndMessages2(ECCartMonitor.LJFF, null);
        if (this.s != null) {
            InterfaceC2344371Gj2 interfaceC2344371Gj2LJJIJ = LJJIJ();
            C15ZT c15zt2 = this.s;
            if (c15zt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rankEntry");
            } else {
                c15zt = c15zt2;
            }
            interfaceC2344371Gj2LJJIJ.LJII(c15zt);
        }
        if (!LJIIZILJ() && (c0oxz = this.v) != null) {
            RunnableC625220OXl runnableC625220OXl = c0oxz.f;
            if (runnableC625220OXl != null) {
                QmiHandler.removeCallbacks2(transmitHandler, runnableC625220OXl);
            }
            LJLZ(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void LLIFFJFJJ() {
        View viewSafe;
        ShoppingCart shoppingCart = this.f6859t;
        if (shoppingCart != null) {
            viewSafe = shoppingCart.getViewSafe();
        } else {
            viewSafe = null;
        }
        String strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(BtmUtilsKt.LIZLLL(PageFinder.via(viewSafe), "c9398.d8575"));
        LJJIIJ().LJJIJL().LLJLILLLLZIIL(LJIIIZ(), "live_shopping_cart", new C624110OTe("live_shopping_cart", true, false), new C2345541Gkv((String) null, false, (String) (0 == true ? 1 : 0), strCreateJumpSourceBtmToken, (C622280OMd) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), 111), true, null, null, null);
    }

    private final void LLJJIJI() {
        if (!this.g1 && LJJ() && !LJIIZILJ() && LJLJJL() && LJLJLJ() && LJIJI() && LJJIIZ().isLogin()) {
            this.g1 = true;
            InterfaceC624660OVh interfaceC624660OVhLJJJI = LJJIIJ().LJJIIZ().LJJJI();
            if (interfaceC624660OVhLJJJI != null) {
                interfaceC624660OVhLJJJI.LIZ(LJJIIJ().LJJII());
            }
        }
    }

    private final void LLJJL() {
        if ((!ECLiveABUtils.INSTANCE.getECOM_LIVE_ENABLE_RELATED_INFO_UPDATE_DEDUPLICATE().booleanValue() || !this.P1) && LJJ()) {
            RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
            IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource = IRelatedInfoManager$FromSource.ECOM_LIVE_PARAMS;
            if (relatedInfoManagerLJJLIIIJLLLLLLLZ.LIZ(iRelatedInfoManager$FromSource)) {
                String str = LJJIIZ().getEnterRoomParams().get("favorite_product_id");
                if (str != null) {
                    try {
                        RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ2 = LJJLIIIJLLLLLLLZ();
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("favorite_product_id", str));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        relatedInfoManagerLJJLIIIJLLLLLLLZ2.LJIIJJI(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, iRelatedInfoManager$FromSource);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ent4", "updateRelatedInfoOnce", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                } else {
                    RelatedInfoManager relatedInfoManagerLJJLIIIJLLLLLLLZ3 = LJJLIIIJLLLLLLLZ();
                    String str2 = LJIIL().get("related_info");
                    if (str2 == null) {
                        str2 = "";
                    }
                    relatedInfoManagerLJJLIIIJLLLLLLLZ3.LJIIJJI(str2, iRelatedInfoManager$FromSource);
                }
                this.P1 = true;
            }
        }
    }

    @Override // X.C0OXR
    public void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        if (this.D && this.E > 0) {
            String strLJJII = LJJII();
            String strLJJIIJZLJL = LJJIIJZLJL();
            if (LJIIZILJ()) {
                new C2346281Gm7(strLJJII, strLJJIIJZLJL).LJII();
                long j = this.E;
                TransmitHandler transmitHandler = C0OP7.LIZ;
                new C0OMP(strLJJII, strLJJIIJZLJL, SystemClock.elapsedRealtime() - j).LJII();
            } else {
                String strLJII = C622130OLo.LJII();
                long j2 = this.E;
                TransmitHandler transmitHandler2 = C0OP7.LIZ;
                new C0OMO(strLJJII, strLJJIIJZLJL, strLJII, SystemClock.elapsedRealtime() - j2).LJII();
            }
        }
        this.D = false;
        this.C = false;
        this.E = 0L;
        this.F = false;
        LJIIJJI().fl1().getValue().LIZLLL();
    }

    public final void LLIIIL() throws JSONException {
        if (this.B != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", LJJII());
                if (C624970OWm.LJ()) {
                    jSONObject.put("anchor_open_id", LJJII());
                }
                jSONObject.put("room_id", LJJIIJZLJL());
                jSONObject.put("action_type", C622130OLo.LJIIJJI("action_type"));
                jSONObject.put("enter_from_merge", C622130OLo.LJIIJJI("enter_from_merge"));
                jSONObject.put("enter_method", C622130OLo.LJIIJJI("enter_method"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ent4", "rent1clfdouplu1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            InterfaceC2351731Guu interfaceC2351731Guu = this.B;
            if (interfaceC2351731Guu != null) {
                interfaceC2351731Guu.onClickPromotion("live_ad", "slidecart_click", "", jSONObject);
            }
        }
    }

    public final void LLIIIZ() throws JSONException {
        if (this.B != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", LJJII());
                if (C624970OWm.LJ()) {
                    jSONObject.put("anchor_open_id", LJJII());
                }
                jSONObject.put("room_id", LJJIIJZLJL());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ent4", "saadme", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            InterfaceC2351731Guu interfaceC2351731Guu = this.B;
            Intrinsics.checkNotNull(interfaceC2351731Guu);
            interfaceC2351731Guu.onClickPromotion("live_ad", "slidecart_show", "", jSONObject);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() throws JSONException {
        super.onExitRoom();
        C0OR7.LIZ.LIZ();
        C623480OQt.LIZ.LIZ();
        this.f6859t = null;
        this.w = null;
        this.n = false;
        this.o = null;
        this.l = 0L;
        this.j = null;
        Disposable disposable = this.W;
        if (disposable != null) {
            disposable.dispose();
        }
        this.W = null;
        EventBusWrapper.unregister(this);
        if (LJIIZILJ()) {
            LynxAnchorPromotionListUtils.LIZ();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", LJJIIJZLJL());
        jSONObject.put("room_unique_key", LJJIIZI());
        ECLiveHybridUtil.enqueueEvent("ec.live.didLeaveRoom", jSONObject);
    }

    private final boolean LJJIJIL() {
        boolean z;
        this.c++;
        if (ECLiveABUtils.INSTANCE.getEnableLiveFixFunctionHandlerAttached()) {
            z = this.f;
        } else {
            z = true;
        }
        boolean z2 = this.d;
        if (z2 && this.e && this.g && this.h && z) {
            return true;
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("contextAttached", String.valueOf(z2)), TuplesKt.to("viewHandler", String.valueOf(this.e)), TuplesKt.to("activityCreated", String.valueOf(this.g)), TuplesKt.to("dataContextAvailable", String.valueOf(this.h)), TuplesKt.to("checkRoomStatusTimes", String.valueOf(this.c)), TuplesKt.to("functionHandlerAttached", String.valueOf(this.f)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRoomStatus roomId: ");
        sb.append(LJJIIJZLJL());
        sb.append(" checkRoomStatusTimes: ");
        sb.append(this.c);
        sb.append(" contextAttached: ");
        sb.append(this.d);
        sb.append(" viewHandlerAttached: ");
        sb.append(this.e);
        sb.append(" activityCreated: ");
        sb.append(this.g);
        sb.append(" dataContextAvailable: ");
        sb.append(this.h);
        sb.append(" functionHandlerAttached: ");
        sb.append(this.f);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
        new C20601615ch(mapMapOf, LJJIIJZLJL()).LJII();
        return false;
    }

    private final void LJLLJ() {
        C0OX1 bottomRightWidgetV2;
        if (LJJ() && LJJIIZ().isLogin() && !LJJIIZ().isAnchor() && this.w == null) {
            C2346411GmK c2346411GmKLJIIJJI = LJIIJJI();
            ECLivePerformanceMonitor value = c2346411GmKLJIIJJI.el1().getValue();
            value.getClass();
            value.LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_card", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_room_end", "enter_ec_room_end"}));
            value.LJIJI(Long.valueOf(SystemClock.elapsedRealtime()), "ec_perf_duration_shopping_related_card", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_room_end", "enter_ec_room_end"}));
            String str = value.LJIILIIL;
            if (str != null) {
                CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str, MetricNames.ENTER_ROOM_DURATION);
            }
            if (ECLiveABUtils.INSTANCE.getENABLE_KMP_POP_CARD()) {
                InterfaceC624660OVh interfaceC624660OVhLJJJI = LJJIIJ().LJJIIZ().LJJJI();
                if (interfaceC624660OVhLJJJI != null) {
                    bottomRightWidgetV2 = interfaceC624660OVhLJJJI.LIZJ(LJIIIZ(), LJJIJ(), c2346411GmKLJIIJJI, LJJIIJ().LJJII());
                } else {
                    bottomRightWidgetV2 = null;
                }
            } else {
                bottomRightWidgetV2 = new BottomRightWidgetV2(LJIIIZ(), c2346411GmKLJIIJJI, LJJIJ(), LJJIIJ().LJJII(), LJII());
            }
            this.w = bottomRightWidgetV2;
            if (bottomRightWidgetV2 != null) {
                bottomRightWidgetV2.load();
            }
        }
    }

    private final void LJZ() throws JSONException {
        final boolean z;
        boolean z2;
        boolean z3 = ECCartMonitor.LIZ;
        ECRoomState roomState = LJJIIZ();
        final boolean zLJLJJLL = LJLJJLL();
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        final boolean z4 = roomState.getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE");
        final String string = roomState.getExtra().getString("EXTRA_ROOM_ENTER_LOG_ID", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final boolean z5 = roomState.getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_CART_INFO");
        if (roomState.getExtra().getInt("EXTRA_INT_SHOW_CART") == 1) {
            z = true;
        } else {
            z = false;
        }
        final boolean z6 = roomState.getExtra().getBoolean("EXTRA_BOOL_IS_TOOLBAR_EQUAL_CART");
        ECCartMonitor.LIZ(new C187Z(string, zLJLJJLL, z4, z5, z, z6) { // from class: X.187c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("enter");
                Intrinsics.checkNotNullParameter(string, "logId");
                JSONObject jSONObject = this.LIZ;
                jSONObject.put("log_id", string);
                jSONObject.put("toolbar_control", zLJLJJLL ? 1 : 0);
                jSONObject.put("has_commerce_goods", z4 ? 1 : 0);
                jSONObject.put("room_cart", z5 ? 1 : 0);
                if (z5) {
                    jSONObject.put("room_cart.show_cart", z ? 1 : 0);
                }
                if (zLJLJJLL && z5) {
                    jSONObject.put("toolbar_equal_cart", z6 ? 1 : 0);
                }
            }
        });
        ECCartMonitor.LJI = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadToolbar isOptSlot=");
        sb.append(LJLJJLL());
        sb.append(" roomId=");
        sb.append(LJJIIJZLJL());
        sb.append(" isCommerce=");
        sb.append(LJLJJL());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
        if (LJLJJLL()) {
            boolean z7 = this.f6858m;
            if (z7 && LJLJJL()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.H = z2;
            if (!LJLJJL() || !z7) {
                LLFF(false, true);
            }
            LJLILLLLZI();
            return;
        }
        LLI();
    }

    private final void LLIIII() {
        String str;
        IECLocalService eCLocalService;
        Object obj;
        if (LJJ() && LJIJI() && !this.H0) {
            ECRoomState eCRoomStateLJJIIZ = LJJIIZ();
            final Map<String, String> enterRoomParams = eCRoomStateLJJIIZ.getEnterRoomParams();
            this.H0 = true;
            ECEventV3 eCEventV3 = new ECEventV3(enterRoomParams) { // from class: X.0OKi
                @Override // com.bytedance.android.livesdk.livecommerce.event.ECEventV3
                public final void LJII() {
                    String strLJFF;
                    C622160OLr c622160OLr = this.LIZJ;
                    String strLJFF2 = "";
                    if (c622160OLr == null) {
                        strLJFF = "";
                    } else {
                        strLJFF = c622160OLr.LJFF("enter_from_merge");
                    }
                    C622160OLr c622160OLr2 = this.LIZJ;
                    if (c622160OLr2 != null) {
                        strLJFF2 = c622160OLr2.LJFF("enter_method");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJFF);
                    sb.append("_temai_");
                    sb.append(strLJFF2);
                    LIZLLL("source_page", StringBuilderCache.release(sb));
                    super.LJII();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("livesdk_ec_room_enter_success");
                    Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
                    String str2 = (String) enterRoomParams.get("ec_room_enter");
                    LIZLLL("ec_room_enter", str2 == null ? "0" : str2);
                    if (Intrinsics.areEqual(ProfileManager.VERSION, enterRoomParams.get("is_ec_open"))) {
                        LIZLLL("is_ec_open", ProfileManager.VERSION);
                    } else {
                        LIZLLL("is_ec_open", "0");
                    }
                    Object obj2 = enterRoomParams.get("is_ec_open");
                    String str3 = (String) enterRoomParams.get("ec_room_enter_start_time");
                    if (Intrinsics.areEqual(ProfileManager.VERSION, obj2) && str3 != null) {
                        LIZJ(System.currentTimeMillis() - Long.parseLong(str3), "ec_room_enter_duration");
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.toJSONObject(enterRoomParams));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    LIZLLL("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            };
            String str2 = "click";
            if (C624480OUp.LIZ(eCRoomStateLJJIIZ)) {
                str = "click";
            } else {
                str = "draw";
            }
            eCEventV3.LIZLLL("action_type", str);
            eCEventV3.LJII();
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("enter_room_params", eCRoomStateLJJIIZ.getEnterRoomParams());
            pairArr[1] = TuplesKt.to("report_params", eCRoomStateLJJIIZ.getReportParams());
            if (!C624480OUp.LIZ(eCRoomStateLJJIIZ)) {
                str2 = "draw";
            }
            pairArr[2] = TuplesKt.to("action_type", str2);
            c2214471Bf0LIZ.LJIIIZ(MapsKt__MapsKt.mapOf(pairArr), "live_room", "live_room");
            String ecomVmsdkVerifyECRoomEnterCheck = VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyECRoomEnterCheck();
            if (ecomVmsdkVerifyECRoomEnterCheck != null) {
                String str3 = enterRoomParams.get("ec_room_enter_start_time");
                if (str3 != null) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) ECLiveSchemaBuilder.LJIIJJI;
                    obj = linkedHashMap.get(str3);
                    linkedHashMap.clear();
                } else {
                    ((LinkedHashMap) ECLiveSchemaBuilder.LJIIJJI).clear();
                    obj = null;
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("enter_before", obj).put("enter_after", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.toJSONObject(enterRoomParams))));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
                if (iMonitorService != null) {
                    iMonitorService.monitor(LJIIIZ(), "ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "", ecomVmsdkVerifyECRoomEnterCheck);
                }
            }
            String str4 = enterRoomParams.get("error_msg");
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && str4 != null && str4.length() != 0 && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null) {
                IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_VERIFY_ENTER_ROOM_PARAMS", str4, null, null, ErrorType.WARING, 12, null);
            }
        }
    }

    private final void LLIIIILZ() throws JSONException {
        Map<String, Object> mapGeneraInitialData;
        String pageId;
        View viewSafe;
        View viewSafe2;
        Observable<Boolean> observableObserveOn;
        Disposable disposableSubscribe;
        if (!this.F) {
            this.F = true;
            if (LJIIZILJ()) {
                if (LJJ()) {
                    Bundle extra = LJJIIZ().getExtra();
                    final boolean z = false;
                    if (extra != null) {
                        z = extra.getBoolean("EXTRA_BOOL_COMMODITY_NO_FILTER", false);
                    }
                    new ECEventV3(z) { // from class: X.15bc
                        {
                            super("livesdk_author_product_entrance_show");
                            LIZIZ(z ? 1 : 0, "product_nobeauty");
                        }
                    }.LJII();
                    return;
                }
                return;
            }
            String pageId2 = null;
            if (LJIL()) {
                Observable<Boolean> observablePreviewCompShowEvent = LJIILJJIL().previewCompShowEvent();
                if (observablePreviewCompShowEvent == null || (observableObserveOn = observablePreviewCompShowEvent.observeOn(Schedulers.io())) == null || (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS898S0100000_14(this, 195), 2))) == null) {
                    return;
                }
                this.y1.add(disposableSubscribe);
                return;
            }
            C623350OQg c623350OQg = new C623350OQg(LJJII(), LJJIIJZLJL());
            c623350OQg.LJIILJJIL(this.f6858m);
            LiveRoomParams liveRoomParamsLJJJIL = LJJIIJ().LJJII().LJJJIL();
            if (liveRoomParamsLJJJIL != null) {
                mapGeneraInitialData = liveRoomParamsLJJJIL.generaInitialData();
            } else {
                mapGeneraInitialData = null;
            }
            c623350OQg.LJIIJJI(mapGeneraInitialData);
            c623350OQg.LJIIL(LJJIIZ().getReportParams());
            ShoppingCart shoppingCart = this.f6859t;
            if (shoppingCart != null && (viewSafe2 = shoppingCart.getViewSafe()) != null) {
                pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewSafe2));
            } else {
                pageId = null;
            }
            c623350OQg.LJIIJ(pageId);
            c623350OQg.LIZJ.LIZJ("is_preview", String.valueOf(LJIL()));
            ShoppingCart shoppingCart2 = this.f6859t;
            if (shoppingCart2 != null && (viewSafe = shoppingCart2.getViewSafe()) != null) {
                pageId2 = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewSafe));
            }
            c623350OQg.LJIIIIZZ("c9398.d8575", pageId2);
            LLIIIZ();
        }
    }

    private final void LLJJIII() throws JSONException {
        C0OXC c0oxc;
        if (this.b1) {
            return;
        }
        this.b1 = true;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isSaas() && LJLJJL() && !LJIL()) {
            LJLIL();
        }
        if (V1) {
            if (LJLJJL() && !eCAppInfoService.isSaas() && !LJIL()) {
                LJLIL();
            }
            if (C624970OWm.LIZ() && !LJIL() && !LJIIZILJ() && LJLJJL() && LJLJLJ() && LJIJI() && LJJIIZ().isLogin() && (c0oxc = this.S) != null) {
                c0oxc.LIZIZ(LJIIIZ(), new C624550OUw(LJIIJJI(), LJJIIJ().LJJII()), LJIIJJI(), this.U, LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD));
            }
            this.i = true;
            LLJJIJIL("startInitOnEnterRoom");
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
        Runnable runnable = this.N;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(C0OP7.LIZ, runnable);
            this.N = null;
        }
        if (!LJIIZILJ()) {
            if (this.D && this.E > 0) {
                String strLJJII = LJJII();
                String strLJJIIJZLJL = LJJIIJZLJL();
                String strLJII = C622130OLo.LJII();
                long j = this.E;
                TransmitHandler transmitHandler = C0OP7.LIZ;
                new C0OMO(strLJJII, strLJJIIJZLJL, strLJII, SystemClock.elapsedRealtime() - j).LJII();
            }
            this.E = 0L;
        }
        this.p = false;
        this.q = false;
        this.r = false;
        this.y = false;
        this.x = false;
        this.c = 0;
        this.h = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = false;
        this.i = false;
        EventBusWrapper.unregister(this);
        if (LJIIZILJ()) {
            LynxAnchorPromotionListUtils.LIZ();
        }
        ECLivePerformanceMonitor value = LJIIJJI().el1().getValue();
        String str = value.LJIILIIL;
        if (str != null) {
            CommerceMonitorManager.INSTANCE.removeDurationMonitor(str);
        }
        value.LJIILIIL = null;
        String str2 = value.LJIIL;
        if (str2 != null) {
            CommerceMonitorManager.INSTANCE.removeDurationMonitor(str2);
        }
        value.LJIIL = null;
        LJIIJJI().fl1().getValue().LIZLLL();
        if (LJIL()) {
            this.y1.dispose();
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onEnterRoomPrepared() throws JSONException {
        super.onEnterRoomPrepared();
        this.i = true;
        if (!V1) {
            if (LJLJJL() && !ECAppInfoService.INSTANCE.isSaas()) {
                LJLIL();
            }
            if (C624970OWm.LIZ() && !LJIIZILJ() && LJLJJL() && LJLJLJ() && LJIJI()) {
                C0OXC c0oxc = this.S;
                if (c0oxc != null) {
                    C2346411GmK c2346411GmKLJIIJJI = LJIIJJI();
                    c0oxc.LIZIZ(LJIIIZ(), new C624550OUw(LJIIJJI(), LJJIIJ().LJJII()), c2346411GmKLJIIJJI, this.U, LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD));
                }
                HashMap<String, PromotionCardLoadOptUtils> map = PromotionCardLoadOptUtils.LJIILIIL;
                PromotionCardLoadOptUtils promotionCardLoadOptUtilsLIZIZ = PromotionCardLoadOptUtils.Companion.LIZIZ(LJJIIJZLJL());
                C2346411GmK c2346411GmKLJIIJJI2 = LJIIJJI();
                promotionCardLoadOptUtilsLIZIZ.LIZ(LJIIIZ(), new C624550OUw(LJIIJJI(), LJJIIJ().LJJII()), c2346411GmKLJIIJJI2, this.U, LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD));
            }
            LLJJIJIL("onEnterRoomPrepared");
        }
        LJII();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() throws JSONException {
        super.onWidgetLoadFinished();
        if (!this.q) {
            final Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "commerce_entrance"), TuplesKt.to("contextAttached", String.valueOf(this.d)), TuplesKt.to("viewHandler", String.valueOf(this.e)), TuplesKt.to("activityCreated", String.valueOf(this.g)), TuplesKt.to("dataContextAvailable", String.valueOf(this.h)));
            final String strLJJIIJZLJL = LJJIIJZLJL();
            new AbstractC621950OKw(mapMapOf, strLJJIIJZLJL) { // from class: X.0OJw
                {
                    super("livesdk_entrance_opt_show_error");
                    LJ(mapMapOf);
                    LIZLLL("room_id", strLJJIIJZLJL);
                }
            }.LJII();
            LJLIIL();
        }
        if (!LJIL()) {
            LJLIIIL();
        }
        if (!ECAppInfoService.INSTANCE.isSaas() && this.e) {
            if (ECLiveABUtils.INSTANCE.getENABLE_CONVERTER_OPT()) {
                LJJIJ().LJ(new PublicScreenBottomWidgetV2(LJIIIZ(), LJIIJJI(), LJJIJ()), ECPublicScreenBottomWidget.INSTANCE);
            } else {
                LJJIJ().LJ(new PublicScreenBottomWidget(LJIIIZ(), LJIIJJI(), LJJIJ()), ECPublicScreenBottomWidget.INSTANCE);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.0OXr, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0OXq, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    private final void LJLIIL() throws JSONException {
        boolean z;
        if (!LJJIJIL() || this.q) {
            return;
        }
        this.q = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCommerceWidget roomId: ");
        sb.append(LJJIIJZLJL());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
        if (this.k) {
            this.F = false;
        }
        if (this.j != null && TextUtils.equals(LJJIIJZLJL(), this.j)) {
            z = false;
        } else {
            z = true;
        }
        this.k = z;
        if (z) {
            TransmitHandler transmitHandler = C0OP7.LIZ;
            this.l = SystemClock.elapsedRealtime();
        }
        this.j = LJJIIJZLJL();
        C0OWD c0owd = C0OR7.LIZ;
        c0owd.LIZ();
        ((CopyOnWriteArrayList) c0owd.a).clear();
        C0OWF c0owf = new C0OWF(c0owd);
        c0owd.b = c0owf;
        synchronized (c0owf) {
            c0owf.a = false;
            c0owf.b = true;
            C0ISU c0isu = c0owf.c;
            c0isu.sendMessage(c0isu.obtainMessage(1));
        }
        C623400OQl c623400OQl = C623480OQt.LIZ;
        c623400OQl.LIZ();
        String strLJJIIJZLJL = LJJIIJZLJL();
        String strLJJII = LJJII();
        String strLJJIII = LJJIII();
        long j = this.l;
        boolean z2 = this.f6858m;
        C0OV6 c0ov6LJJII = LJJIIJ().LJJII();
        LiveRoomParams liveRoomParamsLJII = LJII();
        c623400OQl.LIZJ = strLJJIIJZLJL;
        c623400OQl.LIZLLL = c0ov6LJJII.LJJIIZI();
        c623400OQl.LJ = strLJJII;
        c623400OQl.LJFF = strLJJIII;
        c623400OQl.LIZ = z2;
        c623400OQl.LIZIZ = new C623390OQk(strLJJIIJZLJL, strLJJII, j, c0ov6LJJII, liveRoomParamsLJII);
        ((HashMap) C2236491CYq.LIZIZ).clear();
        C2236491CYq.LIZJ = false;
        ECSdk.INSTANCE.getService(IAdapterService.class, AFLambdaS411S0000000_51.get$arr$(34));
        final IECExternalRoomLogger logger = LJIILJJIL().getLogger(IECLivePromotionActionListener.class);
        this.B = new InterfaceC2351731Guu(logger) { // from class: X.1Gus
            public final Object LIZ;

            {
                Intrinsics.checkNotNullParameter(logger, "listener");
                this.LIZ = logger;
            }

            @Override // com.bytedance.android.ec.adapter.api.logger.IECLivePromotionActionListener
            public final void onClickPromotion(String str, String str2, String str3, JSONObject jSONObject) {
                Object obj = this.LIZ;
                if (obj instanceof IECLivePromotionActionListener) {
                    ((IECLivePromotionActionListener) obj).onClickPromotion(str, str2, str3, jSONObject);
                } else {
                    if (!(obj instanceof InterfaceC1617480s5H)) {
                        return;
                    }
                    ((InterfaceC1617480s5H) obj).onClickPromotion(str, str2, str3, jSONObject);
                }
            }
        };
        SystemClock.uptimeMillis();
        LJLLLLLL();
        LJZ();
        Runnable runnable = this.R;
        if (runnable != null) {
            runnable.run();
        }
        this.R = null;
        if (LJIIZILJ()) {
            boolean z3 = LynxAnchorPromotionListUtils.LIZ;
            LJIIIZ();
            final String roomId = LJJIIJZLJL();
            final String anchorId = LJJII();
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            if (LynxAnchorPromotionListUtils.LIZ) {
                C2214541Bf7.LIZ("isRegistered is true ,so return");
                return;
            }
            LynxAnchorPromotionListUtils.LIZ = true;
            C2214541Bf7.LIZ("registerLynxAnchorPromotionListEvent success");
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.anchor.pickedViewClose", (IECJsEventSubscriber) LynxAnchorPromotionListUtils.LIZIZ.getValue());
            C625280OXr c625280OXr = LynxAnchorPromotionListUtils.LIZJ;
            if (c625280OXr != null) {
                ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.anchor.open_coupon_panel", c625280OXr);
            }
            ?? r0 = new IECJsEventSubscriber(roomId, anchorId) { // from class: X.0OXr
                public final String LIZ;
                public final String LIZIZ;

                @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                public void onReceiveJsEvent(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C2214541Bf7.LIZ("receive event:ecom.anchor.open_coupon_panel");
                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                    if (currentActivity instanceof FragmentActivity) {
                        boolean z4 = LynxAnchorPromotionListUtils.LIZ;
                        FragmentManager supportFragmentManager = ((FragmentActivity) currentActivity).getSupportFragmentManager();
                        String str = this.LIZ;
                        String str2 = this.LIZIZ;
                        if (supportFragmentManager != null) {
                            LiveRoomCouponListFragment.newInstance(str, str2).show(supportFragmentManager, "live_coupon_list");
                        }
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    this.LIZ = roomId;
                    this.LIZIZ = anchorId;
                }
            };
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.anchor.open_coupon_panel", r0);
            LynxAnchorPromotionListUtils.LIZJ = r0;
            ?? r1 = new IECJsEventSubscriber() { // from class: X.0OXq
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                public void onReceiveJsEvent(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                    if (currentActivity instanceof Context) {
                        C2214541Bf7.LIZ("receive event:ecom.anchor.open_anchor_promotions_panel");
                        ControllerCenter.LJIIIIZZ(null, null).LLJLILLLLZIIL(currentActivity, "event", new IOpenPromotionListParams() { // from class: X.1GnR
                            @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                            public final String entryName() {
                                return "";
                            }

                            @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                            public final String getCouponId() {
                                return "";
                            }
                        }, new C2345541Gkv((String) null, false, (String) (0 == true ? 1 : 0), params.optString("source_btm_token"), (C622280OMd) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), 111), false, null, null, null);
                        return;
                    }
                    C2214541Bf7.LIZ("activity is not Context");
                }
            };
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.anchor.open_anchor_promotions_panel", r1);
            LynxAnchorPromotionListUtils.LIZLLL = r1;
            ECLiveHybridUtil.registerJsEventSubscriber("ecom.anchor.continue_push_stream", (IECJsEventSubscriber) LynxAnchorPromotionListUtils.LJ.getValue());
        }
    }

    private final void LJLIL() {
        ECLivePerformanceMonitor value = LJIIJJI().el1().getValue();
        value.LJ();
        String roomId = LJJIIJZLJL();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        value.LIZ("ec_perf_duration_live_shopping_bag", "room_id", roomId);
        String str = value.LJIIJJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        value.LIZ("ec_perf_duration_live_shopping_bag", "enter_room_type", str);
        String strLJFF = C622130OLo.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getEventEnterFromMerge(...)");
        value.LIZ("ec_perf_duration_live_shopping_bag", "enter_from_merge", strLJFF);
        String strLJI = C622130OLo.LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getEventEnterMethod(...)");
        value.LIZ("ec_perf_duration_live_shopping_bag", "enter_method", strLJI);
        value.LJIJI(value.LIZ, "ec_perf_duration_live_shopping_bag", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"initial", "enter_room_start", "enter_ec_room_start", "real_start"}));
        if (value.LJIIL == null) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_LIVE_SHOPPING_BAG_SHOW_DURATION, ECLivePerformanceMonitor.LJIJJ);
            value.LJIIL = strCreateDurationMonitor;
            String str3 = value.LJIIJJI;
            if (str3 != null) {
                str2 = str3;
            }
            commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_room_type", str2);
            String strLJFF2 = C622130OLo.LJFF();
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getEventEnterFromMerge(...)");
            commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_from_merge", strLJFF2);
            String strLJI2 = C622130OLo.LJI();
            Intrinsics.checkNotNullExpressionValue(strLJI2, "getEventEnterMethod(...)");
            commerceMonitorManager.setCategory(strCreateDurationMonitor, "enter_method", strLJI2);
            commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.DURATION, value.LIZ);
            commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.ENTER_ROOM_DURATION, value.LIZ);
            commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.LIVE_CART_REAL_SHOW_DURATION, value.LIZ);
            commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.LIVE_CART_NEXT_FRAME_SHOW_DURATION, value.LIZ);
        }
        value.LJIILLIIL(this.T, LJJIIJZLJL(), false);
        value.LJIIZILJ(this.T, false);
        if (EComABUtils.isArsEnable()) {
            C2346421GmL value2 = LJIIJJI().dl1().getValue();
            Map<String, String> mapLJJJLZIJ = LJJJLZIJ();
            List<InterfaceC1878940ysz> registerConsumers = CollectionsKt__CollectionsKt.mutableListOf(new LoggerConsumer(mapLJJJLZIJ), new SlardarConsumer(mapLJJJLZIJ), new TrackerConsumer(mapLJJJLZIJ));
            value2.getClass();
            Intrinsics.checkNotNullParameter(registerConsumers, "registerConsumers");
            if (EComABUtils.isArsEnable()) {
                List<String> arsConsumerWhitList = EComABUtils.getArsConsumerWhitList();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC1878940ysz interfaceC1878940ysz : registerConsumers) {
                    if (arsConsumerWhitList != null && arsConsumerWhitList.contains(interfaceC1878940ysz.LIZIZ())) {
                        arrayList.add(interfaceC1878940ysz);
                    }
                }
                if (!arrayList.isEmpty()) {
                    C1878970yt2 c1878970yt2 = value2.LIZ;
                    c1878970yt2.getClass();
                    ((ArrayList) c1878970yt2.LIZ).addAll(arrayList);
                }
            }
        }
    }

    @Override // X.C0OXR
    public void LJIIJ() {
        super.LJIIJ();
        C0OXZ c0oxz = this.v;
        if (c0oxz != null) {
            c0oxz.LIZJ();
        }
        this.v = null;
        C0OX1 c0ox1 = this.w;
        if (c0ox1 != null) {
            c0ox1.onDestroy();
        }
        this.w = null;
        this.f6859t = null;
        C980220bVR c980220bVR = this.I;
        if (c980220bVR != null) {
            c980220bVR.LIZ();
        }
        InterfaceC2408281J9j interfaceC2408281J9j = this.Q;
        if (interfaceC2408281J9j != null) {
            interfaceC2408281J9j.onDestroy();
        }
        this.Q = null;
        this.u1 = false;
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
        QmiHandler.removeCallbacks2(transmitHandler, C2347201Gnb.LJ);
        C0OXC c0oxc = this.S;
        if (c0oxc != null) {
            c0oxc.LIZ = null;
            c0oxc.LIZIZ = false;
            c0oxc.LIZJ = false;
            c0oxc.LIZLLL = null;
            C0OXC.LJIILL = C0OXC.LJFF;
            C0OXC.LJIILLIIL = null;
        }
        HashMap<String, PromotionCardLoadOptUtils> map = PromotionCardLoadOptUtils.LJIILIIL;
        String roomId = LJJIIJZLJL();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        PromotionCardLoadOptUtils promotionCardLoadOptUtilsRemove = PromotionCardLoadOptUtils.LJIILIIL.remove(roomId);
        if (promotionCardLoadOptUtilsRemove != null) {
            promotionCardLoadOptUtilsRemove.LJ = null;
            promotionCardLoadOptUtilsRemove.LJFF = null;
            promotionCardLoadOptUtilsRemove.LJI = null;
            promotionCardLoadOptUtilsRemove.LJII = false;
            promotionCardLoadOptUtilsRemove.LIZLLL = false;
            Disposable disposable = promotionCardLoadOptUtilsRemove.LJIIIIZZ;
            if (disposable != null) {
                disposable.dispose();
            }
            promotionCardLoadOptUtilsRemove.LJIIIIZZ = null;
            promotionCardLoadOptUtilsRemove.LJIIIZ = null;
            WeakReference<Context> weakReference = promotionCardLoadOptUtilsRemove.LJIIL;
            if (weakReference != null) {
                weakReference.clear();
            }
            promotionCardLoadOptUtilsRemove.LJIIL = null;
        }
        C0OXI c0oxi = this.U;
        if (c0oxi != null) {
            Disposable disposable2 = c0oxi.LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            c0oxi.LIZLLL = null;
            c0oxi.LJFF = null;
            c0oxi.LJI = null;
        }
        ECCartMonitor.LIZLLL = null;
        ((LinkedHashMap) ECCartMonitor.LJ).clear();
        ECCartMonitor.LJI = false;
        QmiHandler.removeCallbacksAndMessages2(ECCartMonitor.LJFF, null);
        if (LJIJI()) {
            ShoppingAsyncInflater.Companion.destroy(LJIIIZ());
            ShoppingAsyncCacheInflater.Companion.destroy(LJIIIZ());
        }
        LJLL();
        this.L0 = false;
        boolean z = C0OXB.LJIIIZ;
        String roomId2 = LJJIIJZLJL();
        Intrinsics.checkNotNullParameter(roomId2, "roomId");
        C0OXB c0oxbRemove = C0OXB.LJIILIIL.remove(roomId2);
        if (c0oxbRemove != null) {
            c0oxbRemove.LIZIZ = null;
            c0oxbRemove.LIZJ = null;
            c0oxbRemove.LIZLLL = null;
            Disposable disposable3 = c0oxbRemove.LJFF;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            c0oxbRemove.LJFF = null;
            c0oxbRemove.LJI = null;
            WeakReference<Context> weakReference2 = c0oxbRemove.LJIIIIZZ;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            c0oxbRemove.LJIIIIZZ = null;
        }
        QmiHandler.removeCallbacks2(transmitHandler, this.L1);
        this.P0 = false;
        this.V0 = false;
        this.b1 = false;
        this.g1 = false;
        this.p1 = false;
        LJJLIIIJLLLLLLLZ().LIZJ(true);
        InterfaceC623030OPa interfaceC623030OPa = this.x1;
        if (interfaceC623030OPa != null) {
            interfaceC623030OPa.release(LJJIIJZLJL());
        }
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_ENABLE_RELATED_INFO_UPDATE_DEDUPLICATE().booleanValue()) {
            this.P1 = false;
        }
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.LIZ();
        }
        C625320OXv c625320OXvLJJJJ = LJJJJ();
        c625320OXvLJJJJ.getClass();
        ECLogService.INSTANCE.tag("ActionTrack").d("clear all tracker");
        Map<Object, Object> mapSnapshot = c625320OXvLJJJJ.LIZ.LIZ.snapshot();
        if (mapSnapshot != null) {
            Iterator<Map.Entry<Object, Object>> it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                ((C0OXX) it.next().getKey()).LIZLLL(true);
            }
        }
        c625320OXvLJJJJ.LIZ.LIZ.evictAll();
    }

    private final void LLI() throws JSONException {
        boolean z;
        boolean z2;
        C625010OWq c625010OWq;
        EntranceShowStatusByRoomState entranceShowStatusByRoomState;
        Boolean boolLJ;
        boolean z3;
        final ECRoomState eCRoomStateLJJIIZ = LJJIIZ();
        boolean z4 = this.f6858m;
        boolean z5 = true;
        if (z4 && LJLJJL()) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        final String strLJJII = LJJII();
        String strLJJIII = LJJIII();
        final String strLJJIIJZLJL = LJJIIJZLJL();
        if (LJIIZILJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchor isCommerce=");
            sb.append(LJLJJL());
            sb.append(" roomId=");
            sb.append(strLJJIIJZLJL);
            ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
            if (LJLJJL() && z4) {
                z3 = true;
            } else {
                z3 = false;
            }
            onInfoTraced(new C2406121J1b(true, z3, false));
            if (LJLJJL() && z4) {
                CoreRequests.LJIIIIZZ(strLJJII, strLJJIII, strLJJIIJZLJL, LJJIIZI(), new InterfaceC1902420zUr<ECPromotionList>() { // from class: X.0OXx
                    @Override // X.InterfaceC1902420zUr
                    public final void onError(Throwable th) {
                    }

                    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
                    @Override // X.InterfaceC1902420zUr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList r4) {
                        /*
                            r3 = this;
                            com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList r4 = (com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList) r4
                            com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r2 = r3.LIZ
                            if (r4 == 0) goto L36
                            int r1 = r4.p
                            r0 = 1
                            if (r1 != r0) goto L36
                        Lb:
                            r2.LLILIL(r0)
                            com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r1 = r3.LIZ
                            boolean r0 = r1.LJJJLIIL()
                            r1.LLILL(r0)
                            com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r0 = r3.LIZ
                            boolean r0 = r0.LJJJLIIL()
                            if (r0 == 0) goto L35
                            com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r2 = r3.LIZ
                            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C0OP7.LIZ
                            long r0 = android.os.SystemClock.elapsedRealtime()
                            r2.E = r0
                            X.1Gm6 r2 = new X.1Gm6
                            java.lang.String r1 = r2
                            java.lang.String r0 = r3
                            r2.<init>(r1, r0)
                            r2.LJII()
                        L35:
                            return
                        L36:
                            r0 = 0
                            goto Lb
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C625340OXx.onSuccess(java.lang.Object):void");
                    }
                });
                CoreRequests.LJI(new InterfaceC1902420zUr<ECFlashResponse>() { // from class: X.1Gl5
                    @Override // X.InterfaceC1902420zUr
                    public final void onError(Throwable th) {
                        this.LIZ.LLFFF(new C2347071GnO(0, false));
                    }

                    @Override // X.InterfaceC1902420zUr
                    public final void onSuccess(ECFlashResponse eCFlashResponse) {
                        ECFlashResponse eCFlashResponse2 = eCFlashResponse;
                        if (eCFlashResponse2 != null) {
                            EntryController entryController = this.LIZ;
                            entryController.LLFFF(new C2347071GnO(eCFlashResponse2.getHasAuth(), eCFlashResponse2.isOpen()));
                            entryController.LJJIIJ().LJJIJ().LJJJLL(eCFlashResponse2);
                        }
                    }
                });
                return;
            }
            return;
        }
        boolean z6 = eCRoomStateLJJIIZ.getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_CART_INFO");
        boolean zLJLJLJ = LJLJLJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("audience isVs=");
        if (eCRoomStateLJJIIZ.getItemType() != 1 && eCRoomStateLJJIIZ.getItemType() != 3 && eCRoomStateLJJIIZ.getItemType() != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb2.append(z2);
        sb2.append(" isCommerce=");
        sb2.append(LJLJJL());
        sb2.append(" hasCartInfo=");
        sb2.append(z6);
        sb2.append(" isShowCart=");
        sb2.append(zLJLJLJ);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb2), "EntryController", false);
        if (LJLJJL() && z4) {
            if (!LJJIJLIJ() && ((c625010OWq = C624970OWm.LIZ.LIZ) == null || (boolLJ = c625010OWq.LJ()) == null || boolLJ.booleanValue())) {
                RoomCartIcons roomCartIcons = C2347221Gnd.LIZLLL;
                C0OXY.LJFF(C0OXY.LIZJ(eCRoomStateLJJIIZ.getExtra()), LJJIIJ().LJJII());
                if (!this.k) {
                    zLJLJLJ = this.C;
                } else {
                    this.C = zLJLJLJ;
                }
                if (!zLJLJLJ || !C0OXY.LIZ(eCRoomStateLJJIIZ)) {
                    z5 = false;
                }
                LJJJI(z5);
                if (z5) {
                    LLJJJJJIL();
                }
                C625170OXg c625170OXgLIZ = C632020Ojt.LIZ(new C632010Ojs(eCRoomStateLJJIIZ));
                c625170OXgLIZ.LIZIZ = new C637450Ose(eCRoomStateLJJIIZ);
                c625170OXgLIZ.LIZJ = new C637470Osg(eCRoomStateLJJIIZ);
                c625170OXgLIZ.LIZIZ(ReportWhenEnter.YES);
                c625170OXgLIZ.LJI = new C637460Osf(eCRoomStateLJJIIZ);
                c625170OXgLIZ.LJII = new C637480Osh(eCRoomStateLJJIIZ);
                c625170OXgLIZ.LIZJ(RequestLivePromotions.NO);
                c625170OXgLIZ.LJIIIZ = new C637490Osi(null);
                c625170OXgLIZ.LJIIJ = new C637500Osj(null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("fast entrance judge");
                sb3.append(C0OXY.LIZLLL(eCRoomStateLJJIIZ, zLJLJLJ));
                c625170OXgLIZ.LJ = new C637440Osd(StringBuilderCache.release(sb3));
                if (z5) {
                    entranceShowStatusByRoomState = EntranceShowStatusByRoomState.YES;
                } else {
                    entranceShowStatusByRoomState = EntranceShowStatusByRoomState.NO;
                }
                c625170OXgLIZ.LIZ(entranceShowStatusByRoomState);
                new C625290OXs(c625170OXgLIZ).LIZ();
                return;
            }
            CoreRequests.LJIIIIZZ(strLJJII, strLJJIII, strLJJIIJZLJL, LJJIIZI(), new InterfaceC1902420zUr<ECPromotionList>() { // from class: X.0OXT
                @Override // X.InterfaceC1902420zUr
                public final void onError(Throwable th) throws JSONException {
                    String string;
                    String string2;
                    boolean z7 = ECCartMonitor.LIZ;
                    if (th != null) {
                        string = th.toString();
                    } else {
                        string = null;
                    }
                    String str = "";
                    if (string == null) {
                        string = "";
                    }
                    ECCartMonitor.LIZ(new C212742187d(false, string));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("throwable = ");
                    if (th != null && (string2 = th.toString()) != null) {
                        str = string2;
                    }
                    sb4.append(str);
                    ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb4), "EntryController", false);
                    if (th != null) {
                        th.toString();
                    }
                    this.onInfoTraced(new C2406121J1b(true, false, false));
                    C625170OXg c625170OXgLIZ2 = C632020Ojt.LIZ(new C632010Ojs(eCRoomStateLJJIIZ));
                    c625170OXgLIZ2.LIZIZ = new C637450Ose(eCRoomStateLJJIIZ);
                    c625170OXgLIZ2.LIZJ = new C637470Osg(eCRoomStateLJJIIZ);
                    c625170OXgLIZ2.LIZIZ(ReportWhenEnter.YES);
                    c625170OXgLIZ2.LJI = new C637460Osf(eCRoomStateLJJIIZ);
                    c625170OXgLIZ2.LJII = new C637480Osh(eCRoomStateLJJIIZ);
                    c625170OXgLIZ2.LIZJ(RequestLivePromotions.YES);
                    c625170OXgLIZ2.LJIIIZ = new C637490Osi(null);
                    c625170OXgLIZ2.LJIIJ = new C637500Osj(null);
                    c625170OXgLIZ2.LJ = new C637440Osd("request error happened");
                    c625170OXgLIZ2.LIZ(EntranceShowStatusByRoomState.NO);
                    new C625290OXs(c625170OXgLIZ2).LIZ();
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x00e9  */
                @Override // X.InterfaceC1902420zUr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList r7) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 338
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0OXT.onSuccess(java.lang.Object):void");
                }
            });
        } else {
            onInfoTraced(new C2406121J1b(true, false, false));
            C625170OXg c625170OXgLIZ2 = C632020Ojt.LIZ(new C632010Ojs(eCRoomStateLJJIIZ));
            c625170OXgLIZ2.LIZIZ = new C637450Ose(eCRoomStateLJJIIZ);
            c625170OXgLIZ2.LIZJ = new C637470Osg(eCRoomStateLJJIIZ);
            c625170OXgLIZ2.LIZIZ(ReportWhenEnter.YES);
            c625170OXgLIZ2.LJI = new C637460Osf(eCRoomStateLJJIIZ);
            c625170OXgLIZ2.LJII = new C637480Osh(eCRoomStateLJJIIZ);
            c625170OXgLIZ2.LIZJ(RequestLivePromotions.NO);
            c625170OXgLIZ2.LJIIIZ = new C637490Osi(null);
            c625170OXgLIZ2.LJIIJ = new C637500Osj(null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[isCommerceLiveRoom() && canShowCommerceEntrance] -> false [canShowCommerceEntrance] -> ");
            sb4.append(z4);
            c625170OXgLIZ2.LJ = new C637440Osd(StringBuilderCache.release(sb4));
            c625170OXgLIZ2.LIZ(EntranceShowStatusByRoomState.NO);
            new C625290OXs(c625170OXgLIZ2).LIZ();
        }
        LLFFF(new C2347071GnO(0, false));
    }

    public final void LLIIJI(boolean z) {
        this.H = z;
    }

    public final void LLIILII(boolean z) {
        this.n = z;
    }

    public final void LLIILZL(Disposable disposable) {
        this.W = disposable;
    }

    public final void LLIL(InterfaceC623030OPa interfaceC623030OPa) {
        this.x1 = interfaceC623030OPa;
    }

    public final void LLILII(long j) {
        this.l = j;
    }

    public final void LLILIL(boolean z) {
        this.D = z;
    }

    public final void LLILL(boolean z) {
        this.C = z;
    }

    public final void LLILLIZIL(C0IQ5 c0iq5) {
        this.V = c0iq5;
    }

    public final void LLILLJJLI(C0OXI c0oxi) {
        this.U = c0oxi;
    }

    public final void LLILLL(int i) {
        this.T = i;
    }

    public final void LLILZ(boolean z) {
        this.f6858m = z;
    }

    public final void LLILZIL(Runnable runnable) {
        this.R = runnable;
    }

    public final void LLILZLL(Runnable runnable) {
        this.N = runnable;
    }

    public final void LLIZ(InterfaceC2351731Guu interfaceC2351731Guu) {
        this.B = interfaceC2351731Guu;
    }

    public final void LLIZLLLIL(View view) {
        this.A = view;
    }

    public final void LLJ(ShoppingCart shoppingCart) {
        this.f6859t = shoppingCart;
    }

    public final void LLJI(String str) {
        this.M = str;
    }

    public final void LLJIJIL(String str) {
        this.f6854J = str;
    }

    public final void LLJILJIL(String str) {
        this.K = str;
    }

    public final void LLJILJILJ(int i) {
        this.L = i;
    }

    public final void LLJILLL(boolean z) {
        this.G = z;
    }

    public final void LLIIJLIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f6855O = str;
    }

    public final void LLIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.P = str;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        this.d = true;
        EventBusWrapper.register(this);
    }

    private final void LJJZZIII(Map<String, String> map) {
        if (TextUtils.equals(map.get("show_law"), "0")) {
            C624970OWm.LIZIZ().LIZ();
        }
    }

    private final boolean LJLJJI(String str) {
        if (!Intrinsics.areEqual(str, "CommerceCart_More_Anchor") && !Intrinsics.areEqual(str, "CommerceCart_Toolbar_Anchor") && !Intrinsics.areEqual(str, "CommerceCart_Toolbar_Audience")) {
            return false;
        }
        return true;
    }

    private final void LJLZ(boolean z) {
        if (this.v == null) {
            C0OXZ c0oxz = new C0OXZ(LJIIJJI());
            this.v = c0oxz;
            c0oxz.LIZIZ(z);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        super.onSpecificViewAttached(viewClassName);
        if (T1 && Intrinsics.areEqual(viewClassName, "cmd_first_chat_view_loaded")) {
            this.P0 = true;
            LLJJJIL();
        }
    }

    private final C0OXI LJJLI(RelatedInfoManager relatedInfoManager) {
        ECLogService.INSTANCE.tag("LiveCardLoader").i("getInstantRoomPromotionCardLoader");
        return new C0OXI(relatedInfoManager, AFLambdaS476S0000000_14.get$arr$(2), new ALambdaS951S0100000_14(new ExplainCardRemoteDataSource(), 16));
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void LJ(C0OWP functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        super.LJ(functionHandler);
        this.f = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFunctionHandlerAttached roomId: ");
        sb.append(LJJIIJZLJL());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
    }

    public final void LJJJI(boolean z) throws JSONException {
        if (!z) {
            this.x = true;
        }
        LJIIJJI().el1().getValue().LJIIJ();
        this.D = z;
        if (z) {
            TransmitHandler transmitHandler = C0OP7.LIZ;
            this.E = SystemClock.elapsedRealtime();
            LLIIIILZ();
        }
        onInfoTraced(new C2406121J1b(true, z, false));
    }

    @Subscribe
    public final void afterAutoApplyCoupon(C0US7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLiveHybridUtil.enqueueEvent("ecom.coupon.setApplyCouponRespV2", JSONDslUtilKt.LIZ(JSONDslUtilKt.LIZJ("roomID", LJJIIJZLJL()), JSONDslUtilKt.LIZLLL("couponInfo", event.LIZ)));
    }

    @Override // com.bytedance.android.ec.live.api.commerce.param.ICommerceInfoTracer
    public void onAnchorPermissionChanged(boolean z) {
        LJIILJJIL().LIZ(!z);
        if (EComABUtils.isEnableLiveOptSlot()) {
            return;
        }
        if (z) {
            ShoppingCart shoppingCartLJJIL = LJJIL();
            if (shoppingCartLJJIL != null) {
                LJJIJ().LIZIZ(shoppingCartLJJIL, ECToolbarMain.INSTANCE);
                this.f6859t = shoppingCartLJJIL;
                return;
            }
            return;
        }
        ShoppingCart shoppingCart = this.f6859t;
        if (shoppingCart == null) {
            return;
        }
        LJJIJ().LIZJ(shoppingCart, ECToolbarMain.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0i6V] */
    public EntryController(InterfaceC625260OXp roomResources) {
        C0OXC c0oxc;
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.f6858m = true;
        this.f6855O = "";
        this.P = "";
        if (C624970OWm.LIZ()) {
            c0oxc = new C0OXC();
        } else {
            c0oxc = null;
        }
        this.S = c0oxc;
        this.f6856X = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(180));
        this.f6857Y = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(11));
        this.y1 = new CompositeDisposable();
        this.H1 = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(2));
        this.L1 = new Runnable() { // from class: X.0i6V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJLLL();
            }
        };
        C0OWM c0owmLIZ = C2400341Ir7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c0owmLIZ, "create(...)");
        c0owmLIZ.LJII.LIZIZ.getClass();
        LLIIZ(null);
    }

    private final void LLF(boolean z) {
        C2347201Gnb.LIZIZ = z;
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZIZ;
        RunnableC2347191Gna runnableC2347191Gna = C2347201Gnb.LJ;
        QmiHandler.removeCallbacks2(transmitHandler, runnableC2347191Gna);
        transmitHandler.postDelayed(runnableC2347191Gna, EComABUtils.getCheckCartStateDelay());
        ECCartMonitor.LJFF();
        C0OV6 contextControl = LJJIIJ().LJJII();
        Intrinsics.checkNotNullParameter(contextControl, "contextControl");
        C621860OKn.LIZ(true, contextControl);
        if (!LJIIZILJ()) {
            this.p = true;
            if (!z) {
                if (this.I == null) {
                    this.I = new C980220bVR();
                }
                C980220bVR c980220bVR = this.I;
                if (c980220bVR != null) {
                    c980220bVR.LIZJ("coupon", true, 1, new ALambdaS858S0100000_27(this, 6));
                }
            } else {
                if (!C0OXC.LJIILIIL && !T1) {
                    if (C0OXC.LJFF) {
                        transmitHandler.post(new Runnable() { // from class: X.0i6W
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LJLLL();
                            }
                        });
                    } else {
                        LJLLL();
                    }
                }
                LJLLLL();
                LLIIII();
                LLII();
            }
            LLJJJ();
            C0OXZ c0oxz = this.v;
            if (c0oxz != null) {
                c0oxz.LIZLLL(true);
            }
            LJLZ(true);
            LLJJJJ();
            LJJJ();
        }
    }

    private final void LLJJIJIL(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInitCommerceWidget roomId: ");
        sb.append(LJJIIJZLJL());
        sb.append(" callFrom: ");
        sb.append(str);
        sb.append(" loadToolbar=");
        sb.append(this.r);
        sb.append(" enterRoomPrepared=");
        sb.append(this.i);
        sb.append(" checkRoomStatus=");
        sb.append(LJJIJIL());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
        if (this.r && this.i) {
            LJLIIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Gj3] */
    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void LJI(InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LJI(handler);
        this.e = true;
        boolean zIsEnableLiveOptSlot = EComABUtils.isEnableLiveOptSlot();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHandlerAttached roomId: ");
        sb.append(LJJIIJZLJL());
        sb.append(" enableLiveOptSlot: ");
        sb.append(zIsEnableLiveOptSlot);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
        if (zIsEnableLiveOptSlot) {
            ECLiveEntranceMonitor.trace("onViewHandlerAttached", "EntryController", false);
            handler.LJI(new C0OXW(this));
            handler.LJIIIIZZ(new AbstractC2343881GiF() { // from class: X.1Gj3
                @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalButton, com.bytedance.android.livesdkapi.room.handler.viewinterface.IBaseExternalButton
                public final View getButtonViewInMore() {
                    ImageView imageView = new ImageView(this.a.LJIIIZ());
                    imageView.setImageResource(R.drawable.__res_0x7f081894);
                    return imageView;
                }
            });
        }
    }

    public final void LJJZZI(Map<String, ? extends Object> map) {
        Object obj;
        String str;
        JSONObject jSONObjectOrNull;
        String str2 = null;
        if (map != null) {
            obj = map.get("ecom_live_params");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str = (String) obj) != null && (jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(str)) != null) {
            Object obj2 = map.get("source_btm_token");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(jSONObjectOrNull.optString(next));
                if (strTakeIfNotEmpty != null) {
                    if (Intrinsics.areEqual(next, "jump_schema")) {
                        strTakeIfNotEmpty = C5804027z.LIZ(strTakeIfNotEmpty, "source_btm_token", str2);
                    }
                    linkedHashMap.put(next, strTakeIfNotEmpty);
                }
            }
            this.z = false;
            LJL(linkedHashMap, true);
        }
    }

    public final void LLJJI(String str) {
        int i = ECBaseHostService.INSTANCE.getIECSPService().getInt("ec_task_shopping_cart_popUp_show_times", 0);
        if (i < 1) {
            View viewInflate = LayoutInflater.from(LJIIIZ()).inflate(R.layout.__res_0x7f0d0ea3, (ViewGroup) null);
            C1EM4 c1em4 = new C1EM4(LJIIIZ());
            c1em4.c = viewInflate;
            c1em4.h = true;
            c1em4.d = false;
            c1em4.g = R.style.__res_0x7f1202b3;
            c1em4.LIZ();
            Context contextLJIIIZ = LJIIIZ();
            Intrinsics.checkNotNull(contextLJIIIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Lifecycle lifecycle = ((ComponentActivity) contextLJIIIZ).getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            LifecycleCoroutineScope coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
            C2319208w7.LIZ(600L, coroutineScope, new ALambdaS33S1201000_14(this, c1em4, i, str, 0));
            C2319208w7.LIZ(5600L, coroutineScope, new ALambdaS880S0100000_49(c1em4, 92));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void eCShoppingCartTaskEvent(ECShoppingCartTaskEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getTaskStatus() == 1) {
            if (event.getTaskScene() != 1 && event.getTaskScene() != 2) {
                if (event.getTaskScene() == 3) {
                    this.M = event.getPassThroughJson();
                }
            } else {
                this.f6854J = event.getTaskId();
                this.K = event.getTaskMetaId();
                this.L = event.getTaskScene();
            }
            if (!TextUtils.isEmpty(event.getTaskGuideMsg()) && this.L == 2) {
                LLJJI(event.getTaskGuideMsg());
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void ecHideAllLiveDialogFragement(ECHideAllLiveDialogFragmentEvent event) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Intrinsics.checkNotNullParameter(event, "event");
        Activity activity = PluginHelper.getActivity(LJIIIZ());
        if (!Intrinsics.areEqual(event.getRoomId(), LJJIIJZLJL()) && (activity instanceof FragmentActivity)) {
            try {
                if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && !fragments.isEmpty()) {
                    for (Fragment fragment : fragments) {
                        if (fragment instanceof DialogFragment) {
                            ((DialogFragment) fragment).dismissAllowingStateLoss();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.ent4", "echiallivdifra12", "java/lang/Throwable", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(String.valueOf(th.getMessage()));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddToShopCartSuccess(AddShopCartSuccessEvent event) {
        Object obj;
        Map map;
        Object obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIL()) {
            return;
        }
        Map<String, Object> supermarketPopExtraParams = event.getSupermarketPopExtraParams();
        if (supermarketPopExtraParams != null) {
            obj = supermarketPopExtraParams.get("buy_to_add");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null && (obj2 = map.get("next_action")) != null && !Intrinsics.areEqual(obj2, "ONLY_TOAST") && Intrinsics.areEqual(obj2, "ADD_CART_OPEN_PAGE_LIST")) {
            PromotionListController promotionListControllerLJJIJL = LJJIIJ().LJJIJL();
            Context contextLJIIIZ = LJIIIZ();
            IOpenPromotionListParams iOpenPromotionListParams = new IOpenPromotionListParams() { // from class: X.1GnS
                @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                public final String entryName() {
                    return "live_pop_card_buy_to_add";
                }

                @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                public final String getCouponId() {
                    return null;
                }
            };
            String productId = event.getProductId();
            if (productId == null) {
                productId = "";
            }
            promotionListControllerLJJIJL.LLJLILLLLZIIL(contextLJIIIZ, "live_pop_card_buy_to_add", iOpenPromotionListParams, null, false, new C623930OSm(productId, null), null, null);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onSpecificWidgetLoadFinished(String widgetClassName) throws JSONException {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        super.onSpecificWidgetLoadFinished(widgetClassName);
        int iHashCode = widgetClassName.hashCode();
        if (iHashCode != 49) {
            if (iHashCode != 51) {
                if (iHashCode == 52 && widgetClassName.equals("4")) {
                    this.u1 = true;
                    LLJJJJ();
                    return;
                }
                return;
            }
            if (!widgetClassName.equals("3") || LJIL()) {
                return;
            }
            LJLIIIL();
            return;
        }
        if (!widgetClassName.equals(ProfileManager.VERSION)) {
            return;
        }
        this.r = true;
        LLJJIJIL("onSpecificWidgetLoadFinished");
    }

    @Override // X.InterfaceC2408381J9t
    public void LIZ(boolean z) throws JSONException {
        String pageId;
        View viewSafe;
        String strLJJII = LJJII();
        String strLJJIIJZLJL = LJJIIJZLJL();
        if (!z) {
            if (this.D && this.E > 0) {
                if (LJIIZILJ()) {
                    new C2346281Gm7(strLJJII, strLJJIIJZLJL).LJII();
                    long j = this.E;
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    new C0OMP(strLJJII, strLJJIIJZLJL, SystemClock.elapsedRealtime() - j).LJII();
                } else {
                    String strLJII = C622130OLo.LJII();
                    long j2 = this.E;
                    TransmitHandler transmitHandler2 = C0OP7.LIZ;
                    new C0OMO(strLJJII, strLJJIIJZLJL, strLJII, SystemClock.elapsedRealtime() - j2).LJII();
                    if (ECLiveABUtils.INSTANCE.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
                        C622230OLy c622230OLy = new C622230OLy("livesdk_ecom_entrance_show_status", BaseParamsKt.orEmpty(C2344151Gig.LIZJ(LJJIIJ().LJJII(), LJIIJJI().pl1().getValue()).LJJJIL()));
                        c622230OLy.LIZJ("ecom_entrance_show_status", "no_cart");
                        ShoppingCart shoppingCart = this.f6859t;
                        if (shoppingCart == null || (viewSafe = shoppingCart.getViewSafe()) == null || (pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewSafe))) == null) {
                            pageId = "";
                        }
                        c622230OLy.LJIIIIZZ("c9398.d8575", pageId);
                    }
                }
            }
            this.F = false;
        } else {
            if (!this.D) {
                if (LJIIZILJ()) {
                    new C2346271Gm6(strLJJII, strLJJIIJZLJL).LJII();
                }
                TransmitHandler transmitHandler3 = C0OP7.LIZ;
                this.E = SystemClock.elapsedRealtime();
            }
            LLIIIILZ();
        }
        this.D = z;
    }

    public final void LLFFF(C2347071GnO c2347071GnO) {
        boolean z;
        C2346411GmK c2346411GmKLJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFlashTraced hasAuth=");
        boolean z2 = true;
        if (c2347071GnO.LIZ != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" isFlashOpen=");
        sb.append(c2347071GnO.LIZIZ);
        sb.append(" shortcut=");
        sb.append(ECLiveEntranceMonitor.getNullStr(this.u));
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
        if (!LJIIZILJ() || (c2346411GmKLJIIJJI = LJIIJJI()) == null) {
            return;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1 = c2346411GmKLJIIJJI.ll1();
        if (c2347071GnO.LIZ == 0) {
            z2 = false;
        }
        interfaceC1162204ZtLl1.setValue(Boolean.valueOf(z2));
        c2346411GmKLJIIJJI.tl1().setValue(Boolean.valueOf(c2347071GnO.LIZIZ));
        if (!C625110OXa.LIZJ(Boolean.valueOf(LJIIZILJ())) && this.u == null) {
            ShortCutWidget shortCutWidget = new ShortCutWidget(LJIIIZ(), LJJIJ(), c2346411GmKLJIIJJI, LJJIIJ().LJJII());
            this.u = shortCutWidget;
            LJJIJ().LJ(shortCutWidget, ECFloatingButton.INSTANCE);
            LJJIJ().LJ(new C15ZT(LJIIIZ()), ECDirectedFLashSaleEntrance.INSTANCE);
        }
    }

    public final void LLJJ(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        PageFinder pageFinderVia = PageFinder.via(view);
        BcmParams.Companion companion = BcmParams.Companion;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", LJJIIJZLJL());
        jSONObject.put("request_id", C622130OLo.LJIIJ(LJJIIJ().LJJII(), "request_id"));
        jSONObject.put("enter_from_merge", C622130OLo.LJIIJ(LJJIIJ().LJJII(), "enter_from_merge"));
        BcmSDK.setPageParams(pageFinderVia, "live_guide_mall", companion.fromJSON(jSONObject));
        PageFinder pageFinderVia2 = PageFinder.via(view);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("room_id", LJJIIJZLJL());
        jSONObject2.put("author_id", LJJII());
        BcmSDK.setPageParams(pageFinderVia2, "ecom_sec", companion.fromJSON(jSONObject2));
        String requestId = null;
        if (LJJ()) {
            PageFinder pageFinderVia3 = PageFinder.via(view);
            ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
            Map<String, String> reportParams = LJJIIZ().getReportParams();
            eCEventUtilsV2.getClass();
            BcmSDK.setPageParams(pageFinderVia3, "live_guide_info", companion.fromJSON(ECEventUtilsV2.LIZLLL(reportParams)));
        } else {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("EntryController");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shoppingCartViewAttached: isRoomStateAttached: ");
            sb.append(LJJ());
            sb.append(" generate live_guide_info error");
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        }
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia4 = PageFinder.via(view);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("room_id", LJJIIJZLJL());
        LiveRoomParams liveRoomParamsLJII = LJII();
        if (liveRoomParamsLJII != null) {
            requestId = liveRoomParamsLJII.getRequestId();
        }
        bcmParams.put("request_id", requestId);
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia4, bcmParams, false);
    }

    @Override // com.bytedance.android.ec.live.api.commerce.param.ICommerceInfoTracer
    public void onInfoTraced(ICommerceEntranceData commerceEntranceData) throws JSONException {
        Intrinsics.checkNotNullParameter(commerceEntranceData, "commerceEntranceData");
        C2346411GmK c2346411GmKLJIIJJI = LJIIJJI();
        if (c2346411GmKLJIIJJI != null) {
            if (!c2346411GmKLJIIJJI.isCleared()) {
                if (c2346411GmKLJIIJJI.sl1().getValue().booleanValue() && commerceEntranceData.isShowEntrance() && C2347201Gnb.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInfoTraced isCartShow=");
                    sb.append(c2346411GmKLJIIJJI.sl1().getValue().booleanValue());
                    sb.append(" isCartVisible=");
                    sb.append(C2347201Gnb.LIZ);
                    ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
                    return;
                }
                c2346411GmKLJIIJJI.sl1().setValue(Boolean.valueOf(commerceEntranceData.isShowEntrance()));
            } else {
                ECLiveEntranceMonitor.trace("onInfoTraced context cleard", "EntryController", false);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onInfoTraced isShowCart=");
        sb2.append(commerceEntranceData.isShowEntrance());
        sb2.append(" isFirstLoad=");
        sb2.append(commerceEntranceData.isCallOnEnterRoom());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb2), "EntryController", false);
        if (commerceEntranceData.isShowEntrance()) {
            ShoppingCart shoppingCartLJJIL = LJJIL();
            if (shoppingCartLJJIL != null) {
                LJJIJ().LIZIZ(shoppingCartLJJIL, ECToolbarMain.INSTANCE);
                this.f6859t = shoppingCartLJJIL;
            }
            LLF(commerceEntranceData.isCallOnEnterRoom());
        } else {
            ShoppingCart shoppingCart = this.f6859t;
            if (shoppingCart != null) {
                LJJIJ().LIZJ(shoppingCart, ECToolbarMain.INSTANCE);
            }
            LLD();
        }
        LJZL(commerceEntranceData.isShowEntrance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void LJZL(boolean z) throws JSONException {
        View viewSafe;
        if (LJIIZILJ()) {
            return;
        }
        final Map<String, String> mapLJIIL = LJIIL();
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = "LiveRoom";
        c2214451Bey.LIZIZ = "get_ecom_params";
        c2214451Bey.LIZJ = mapLJIIL;
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("EnterJump").LJ(4, c2214461BezLIZ);
        ECEnterRoomJumpLogUtils.LJ(c2214461BezLIZ);
        if (z) {
            if (!C624480OUp.LIZ(LJJIIZ())) {
                if (Intrinsics.areEqual(mapLJIIL.get("enter_request_allow_scroll"), ProfileManager.VERSION)) {
                    LJJZ(mapLJIIL);
                    return;
                }
                return;
            }
            boolean z2 = ECToolbarHandler.LIZIZ;
            boolean zAreEqual = false;
            ECToolbarHandler.LIZIZ = false;
            if (z2) {
                LLIFFJFJJ();
                return;
            }
            LJJZZIII(mapLJIIL);
            LJJZ(mapLJIIL);
            String str = mapLJIIL.get("params_version");
            if (str != null && str.length() != 0) {
                C2214451Bey c2214451Bey2 = new C2214451Bey();
                c2214451Bey2.LIZ = "LiveRoom";
                c2214451Bey2.LIZIZ = "get_params_version";
                c2214451Bey2.LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("params_version", str));
                C2214461Bez c2214461BezLIZ2 = c2214451Bey2.LIZ();
                C2214481Bf1.LIZ("EnterJump").LJ(4, c2214461BezLIZ2);
                ECEnterRoomJumpLogUtils.LJ(c2214461BezLIZ2);
            }
            if (Intrinsics.areEqual(mapLJIIL.get("params_version"), ProfileManager.VERSION)) {
                LJL(mapLJIIL, false);
                return;
            }
            ShoppingCart shoppingCart = this.f6859t;
            if (shoppingCart != null) {
                viewSafe = shoppingCart.getViewSafe();
            } else {
                viewSafe = null;
            }
            BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(viewSafe), "c366460.d75972");
            if (!TextUtils.equals("ecom_list_panel", mapLJIIL.get("pop_type"))) {
                return;
            }
            LJIIJJI().el1().getValue().LJIILL(LJJIIJZLJL());
            String str2 = mapLJIIL.get("should_not_show_panel");
            String str3 = mapLJIIL.get("should_show_panel");
            if (str3 != null) {
                zAreEqual = Intrinsics.areEqual(str3, ProfileManager.VERSION);
            } else {
                if (EComABUtils.getLiveParamsDeprecateShouldNotShow() == 0) {
                    zAreEqual = !Intrinsics.areEqual(str2, ProfileManager.VERSION);
                }
                ECExceptionMonitor eCExceptionMonitor = ECExceptionMonitor.INSTANCE;
                String liveParamsDeprecateShouldNotShowTip = EComABUtils.getLiveParamsDeprecateShouldNotShowTip();
                Intrinsics.checkNotNullExpressionValue(liveParamsDeprecateShouldNotShowTip, "getLiveParamsDeprecateShouldNotShowTip(...)");
                eCExceptionMonitor.showToast(liveParamsDeprecateShouldNotShowTip);
                AsyncTaskKt.asyncEventWithoutLibra("livesdk_ecom_live_params_log", new Runnable() { // from class: X.0OKF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.0OKG
                            {
                                LIZLLL("enter_from_merge", C622130OLo.LJIIJJI("enter_from_merge"));
                                LIZLLL("enter_method", C622130OLo.LJI());
                                LIZLLL("action_type", C622130OLo.LJIIJJI("action_type"));
                                LIZLLL("enter_from", "live");
                                LIZLLL("EVENT_ORIGIN_FEATURE", "TEMAI");
                            }
                        };
                        Map<String, String> params = mapLJIIL;
                        Intrinsics.checkNotNullParameter(params, "params");
                        for (Map.Entry<String, String> entry : params.entrySet()) {
                            eCEventV3.LIZLLL(entry.getKey(), entry.getValue());
                        }
                        eCEventV3.LJII();
                    }
                });
            }
            String str4 = mapLJIIL.get("pop_goods_detail");
            if (this.z) {
                return;
            }
            if (!zAreEqual) {
                if (!TextUtils.equals(str4, ProfileManager.VERSION)) {
                    return;
                }
                JSONObject jSONObjectLJIJ = C622130OLo.LJIJ(mapLJIIL);
                if (jSONObjectLJIJ == null) {
                    jSONObjectLJIJ = new JSONObject();
                }
                try {
                    if (!jSONObjectLJIJ.has("draw_order")) {
                        jSONObjectLJIJ.put("draw_order", LJJIIZ().getExtra().getInt("EXTRA_ROOM_DRAW_INDEX", -1));
                    }
                    if (jSONObjectLJIJ.has("outflow_order") && !jSONObjectLJIJ.has("click_order")) {
                        jSONObjectLJIJ.put("click_order", JSONObjectProtectorUtils.getString(jSONObjectLJIJ, "outflow_order"));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ent4", "obutstacha", "org/json/JSONException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                IronNavigator.LJFF(LJIIIZ(), LJJIIJZLJL(), null, mapLJIIL.get("product_id"), null, C622130OLo.LIZIZ(mapLJIIL), jSONObjectLJIJ, null, btmModelLIZLLL, LJIIJJI().cl1().getValue());
                this.z = true;
                return;
            }
            JSONObject jSONObjectLJIJ2 = C622130OLo.LJIJ(mapLJIIL);
            if (jSONObjectLJIJ2 == null) {
                jSONObjectLJIJ2 = new JSONObject();
            }
            LJJIIJ().LJJIJL().LLJLILLLLZIIL(LJIIIZ(), "schema", new C624110OTe(mapLJIIL.get("live_list_channel"), true, true), new C2345541Gkv(mapLJIIL.get("product_id"), false, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJ2), BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModelLIZLLL), (C622280OMd) null, (JSONObject) (0 == true ? 1 : 0), 104), false, null, new ALambdaS882S0100000_51(this, 128), null);
            this.z = true;
        }
    }

    private final void LLIIIJ(ECRoomState eCRoomState) {
        Object objCreateFailure;
        try {
            ECLocalService eCLocalService = ECLocalService.INSTANCE;
            IECLocalService eCLocalService2 = eCLocalService.getInstance();
            if (eCLocalService2 != null) {
                PageFinder.via(LJIIIZ());
                Pair[] pairArr = new Pair[13];
                pairArr[0] = TuplesKt.to("房间ID", eCRoomState.getRoomId());
                pairArr[1] = TuplesKt.to("主播ID", eCRoomState.getRoomAnchorId());
                pairArr[2] = TuplesKt.to("主播加密id", eCRoomState.getRoomAnchorSecId());
                pairArr[3] = TuplesKt.to("直播中台版本", String.valueOf(eCRoomState.getLiveSdkVersion()));
                pairArr[4] = TuplesKt.to("关注主播", String.valueOf(eCRoomState.isFollowed()));
                pairArr[5] = TuplesKt.to("开启回放", String.valueOf(eCRoomState.isReplayOpen()));
                pairArr[6] = TuplesKt.to("主播", String.valueOf(eCRoomState.isAnchor()));
                pairArr[7] = TuplesKt.to("竖屏", String.valueOf(eCRoomState.isPortrait()));
                Json json = Json.INSTANCE;
                String json2 = json.toJson(eCRoomState.getReportParams());
                String str = "";
                if (json2 == null) {
                    json2 = "";
                }
                pairArr[8] = TuplesKt.to("进房埋点 reportParams", json2);
                String json3 = json.toJson(eCRoomState.getExtra());
                if (json3 == null) {
                    json3 = "";
                }
                pairArr[9] = TuplesKt.to("临时额外变量 extra", json3);
                String json4 = json.toJson(eCRoomState.getEnterRoomParams());
                if (json4 == null) {
                    json4 = "";
                }
                pairArr[10] = TuplesKt.to("进房参数 enterRoomParams", json4);
                String json5 = json.toJson(eCRoomState.getCartIcon());
                if (json5 == null) {
                    json5 = "";
                }
                pairArr[11] = TuplesKt.to("购物车入口icon", json5);
                String json6 = json.toJson(C624970OWm.LIZIZ);
                if (json6 != null) {
                    str = json6;
                }
                pairArr[12] = TuplesKt.to("直播间异构配置表", str);
                eCLocalService2.LIZLLL(MapsKt__MapsKt.mapOf(pairArr));
            }
            IECLocalService eCLocalService3 = eCLocalService.getInstance();
            if (eCLocalService3 != null) {
                C19871112iA.LIZ.toJson(LJIIL());
                eCLocalService3.LIZIZ("ecom_live_params");
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.con2.bu.ent4", "rdei", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJJZ(Map<String, String> map) {
        String strOptString;
        ECMegaUrlDataUtils eCMegaUrlDataUtils = ECMegaUrlDataUtils.INSTANCE;
        JSONObject jSONObjectOrNull = eCMegaUrlDataUtils.toJSONObjectOrNull(map.get("enter_request"));
        LinkedHashMap linkedHashMap = null;
        String strOptString2 = null;
        if (jSONObjectOrNull != null) {
            strOptString = jSONObjectOrNull.optString("is_need_block_coupon");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "true")) {
            return;
        }
        if (!LJJIIZ().isLogin()) {
            if (!this.d) {
                return;
            }
            Context contextLJIIIZ = LJIIIZ();
            if (contextLJIIIZ instanceof Activity) {
                JSONObject jSONObjectOrNull2 = eCMegaUrlDataUtils.toJSONObjectOrNull(map.get("enter_request"));
                if (jSONObjectOrNull2 != null) {
                    strOptString2 = jSONObjectOrNull2.optString("auth_type");
                }
                if (StringUtilKt.isNotNullOrEmpty(strOptString2) && strOptString2 != null) {
                    ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(this, (EntryController) map, (Map<String, String>) 40);
                    switch (strOptString2.hashCode()) {
                        case 49:
                            if (strOptString2.equals(ProfileManager.VERSION)) {
                                ECUserService.INSTANCE.showLogin((Activity) contextLJIIIZ, "live_detail", "livesdk_click_product", new ALambdaS552S0200000_27(this, (EntryController) map, (Map<String, String>) 1), AFLambdaS351S0000000_53.get$arr$(14));
                                break;
                            }
                            break;
                        case 50:
                            if (strOptString2.equals("2")) {
                                aLambdaS539S0200000_14.invoke();
                                break;
                            }
                            break;
                        case 51:
                            if (strOptString2.equals("3")) {
                                ECUserService.INSTANCE.showLogin((Activity) contextLJIIIZ, "live_detail", "livesdk_click_product", new ALambdaS552S0200000_27(this, (EntryController) map, (Map<String, String>) 2), new ALambdaS846S0100000_15(aLambdaS539S0200000_14, (Function0<Unit>) 491));
                                break;
                            }
                            break;
                        case 52:
                            if (strOptString2.equals("4") && C624970OWm.LIZLLL()) {
                                ECALogService.INSTANCE.logDebug("lqmt", "coguide");
                                break;
                            }
                            break;
                    }
                    return;
                }
                return;
            }
            return;
        }
        JSONObject jSONObjectOrNull3 = eCMegaUrlDataUtils.toJSONObjectOrNull(map.get("enter_request"));
        boolean zLJ = CouponGrowProvider.Companion.LJ(jSONObjectOrNull3);
        if (C624970OWm.LIZLLL()) {
            if (!zLJ) {
                CouponGrowProvider.Companion.LIZ("rac");
                CouponGrowProvider.Companion.LJI(LJIIIZ(), jSONObjectOrNull3, LJJIIJZLJL(), false, null);
                return;
            }
            return;
        }
        if (zLJ) {
            CouponGrowProvider.Companion.LIZ("nrac");
            return;
        }
        if (jSONObjectOrNull3 == null) {
            return;
        }
        String strOptString3 = jSONObjectOrNull3.optString("host");
        if (!StringUtilKt.isNotNullOrEmpty(strOptString3) || strOptString3 == null) {
            strOptString3 = C0OYD.LIZ;
        }
        String strOptString4 = jSONObjectOrNull3.optString("api");
        if (strOptString4 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectOrNull3.optJSONObject("params");
        if (jSONObjectOptJSONObject != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(strOptString3);
        sb.append(strOptString4);
        CoreRequests.LIZLLL(StringBuilderCache.release(sb), LJJIIJZLJL(), linkedHashMap, new InterfaceC1902420zUr<C1902510zV0>() { // from class: X.1Glb
            @Override // X.InterfaceC1902420zUr
            public final void onError(Throwable th) {
            }

            @Override // X.InterfaceC1902420zUr
            public final void onSuccess(C1902510zV0 c1902510zV0) {
                ECEnterRequestData eCEnterRequestDataLIZ;
                String toast;
                C1902510zV0 c1902510zV02 = c1902510zV0;
                if (c1902510zV02 != null && (eCEnterRequestDataLIZ = c1902510zV02.LIZ()) != null && (toast = eCEnterRequestDataLIZ.getToast()) != null && StringUtilKt.isNotNullOrEmpty(toast)) {
                    ECHostUIService.INSTANCE.showToast(this.LIZ.LJIIIZ(), toast, false, false);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01b4  */
    @Override // X.C0OXR, X.InterfaceC2346611Gme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRoomStatusChanged(com.bytedance.android.ec.adapter.api.state.ECRoomState r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController.onRoomStatusChanged(com.bytedance.android.ec.adapter.api.state.ECRoomState):void");
    }

    @JvmStatic
    public static final EntryController LJZI(String str, String str2) {
        return ControllerCenter.LJ(str, str2);
    }

    public final void LLFII(final Context context, final View shoppingCartView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shoppingCartView, "shoppingCartView");
        final String strLJJII = LJJII();
        final String strLJJIIJZLJL = LJJIIJZLJL();
        C321390Cc2.LIZIZ(shoppingCartView, null, "bind_key_live_cart_card", new Function1<View, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController$onLoadShoppingCartView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) throws JSONException {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.LLIIIL();
                ShoppingCart shoppingCartLJJLIIJ = this.this$0.LJJLIIJ();
                if (shoppingCartLJJLIIJ != null) {
                    shoppingCartLJJLIIJ.hideNumber();
                }
                this.this$0.LJJIJL(context, strLJJII, strLJJIIJZLJL, shoppingCartView);
                return Unit.INSTANCE;
            }
        });
        final IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(shoppingCartView, new View.OnLongClickListener() { // from class: X.051Y
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C051Y.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C051Y c051y, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c051y.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.EntryController$onLoadShoppingCartView$2$1", "com_bytedance_android_livesdk_livecommerce_room_controller_business_EntryController$onLoadShoppingCartView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    eCLocalService.showDebugFloatWindow();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        this.A = shoppingCartView;
    }

    public final void LLJJJJLIIL(String str, LiveRoomRedirectPriority liveRoomRedirectPriority) {
        Lazy<ConcurrentHashMap<String, Map<String, String>>> lazy = LiveRoomRedirectInfo.LIZLLL;
        Map mapLIZ = C1354950lFq.LIZ(str);
        if (mapLIZ == null) {
            return;
        }
        C0OSP c0osp = new C0OSP("LiveBase", "redirect_api_path", new LiveRoomRedirectInfo(mapLIZ, liveRoomRedirectPriority, 0L));
        if (LJIJI()) {
            Lazy<LiveDynamicContext> lazy2 = LiveDynamicContext.LIZJ;
            C623880OSh.LIZ().LIZ().LIZ(LJIIIZ(), c0osp, LJJIIJ().LJJII(), null, null);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        C0OR7.LIZ.LIZ();
        C623480OQt.LIZ.LIZ();
        this.l = 0L;
        this.j = null;
        EventBusWrapper.unregister(this);
        if (LJIIZILJ()) {
            LynxAnchorPromotionListUtils.LIZ();
        }
    }

    public final void LLFF(boolean z, boolean z2) throws JSONException {
        WeakReference<Dialog> weakReference;
        Dialog dialog;
        ECLivePerformanceMonitor eCLivePerformanceMonitorLIZ;
        C2346411GmK c2346411GmKLJIIJJI = LJIIJJI();
        if (!c2346411GmKLJIIJJI.isCleared()) {
            if (c2346411GmKLJIIJJI.sl1().getValue().booleanValue() && z && C2347201Gnb.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCartStateChanged isCartShow=");
                sb.append(c2346411GmKLJIIJJI.sl1().getValue().booleanValue());
                sb.append(" isCartVisible=");
                sb.append(C2347201Gnb.LIZ);
                ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
                return;
            }
            c2346411GmKLJIIJJI.sl1().setValue(Boolean.valueOf(z));
            if (!LJIL() && (eCLivePerformanceMonitorLIZ = C0OWI.LIZ()) != null) {
                eCLivePerformanceMonitorLIZ.LJIILJJIL(0, z);
            }
            InterfaceC621790OKg interfaceC621790OKgLJJIJLIJ = LJJIIJ().LJJII().LJJIJLIJ();
            if (interfaceC621790OKgLJJIJLIJ != null) {
                interfaceC621790OKgLJJIJLIJ.LIZLLL(z);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCartStateChanged isShowCart=");
            sb2.append(z);
            sb2.append(" isFirstLoad=");
            sb2.append(z2);
            sb2.append(" isAnchor=");
            sb2.append(LJIIZILJ());
            sb2.append(" roomId=");
            sb2.append(LJJIIJZLJL());
            ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb2), "EntryController", false);
            if (z2) {
                LJLILLLLZI();
                this.D = z;
                if (z) {
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    this.E = SystemClock.elapsedRealtime();
                    LLIIIILZ();
                }
                if (LJIIZILJ()) {
                    if (z) {
                        LJJJIL();
                    }
                    LLD();
                }
                LJZL(z);
                if (LJIIZILJ() && z && z2) {
                    LLJJJJJIL();
                    return;
                }
                return;
            }
            if (!LJIIZILJ()) {
                C623400OQl c623400OQl = C623480OQt.LIZ;
                if (!z) {
                    C623390OQk c623390OQk = c623400OQl.LIZIZ;
                    if (c623390OQk != null && (weakReference = c623390OQk.LIZ) != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                        dialog.dismiss();
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("room_id", LJJIIJZLJL());
                    jSONObject.put("room_unique_key", LJJIIZI());
                    ECLiveHybridUtil.enqueueEvent("ec.live.didHideShopCart", jSONObject);
                } else {
                    c623400OQl.getClass();
                }
            }
            LIZ(z);
            if (z) {
                LLF(z2);
            } else {
                LLD();
            }
            LJZL(z);
            if (LJIIZILJ()) {
                return;
            } else {
                return;
            }
        }
        ECLiveEntranceMonitor.trace("onCartStateChanged context cleard", "EntryController", false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:9|10|(1:12)|13|(15:32|(1:34)|35|(19:37|21|(1:23)|24|(1:26)(1:41)|27|(1:29)(1:31)|30|146|42|(1:47)(1:46)|(3:49|144|50)|51|142|(3:53|143|(2:55|(2:57|(4:61|(1:63)(1:65)|64|66))(2:67|(2:69|70)))(2:71|(18:73|74|(1:78)(1:77)|79|138|(3:140|81|(2:83|(3:85|148|86)(1:91))(0))(0)|93|(1:(1:99)(1:98))|100|(1:102)(1:103)|104|(1:106)(1:107)|108|(1:112)|(2:114|116)(1:115)|117|118|119)))|122|(1:124)|125|126)|38|(11:40|24|(0)(0)|27|(0)(0)|30|146|42|(10:44|47|(0)|51|142|(0)|122|(0)|125|126)(0)|136|137)|41|27|(0)(0)|30|146|42|(0)(0)|136|137)(1:17)|18|(1:20)(13:35|(0)|38|(0)|41|27|(0)(0)|30|146|42|(0)(0)|136|137)|21|(11:38|(0)|41|27|(0)(0)|30|146|42|(0)(0)|136|137)(0)|24|(0)(0)|27|(0)(0)|30|146|42|(0)(0)|136|137) */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x025d, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[Catch: all -> 0x025f, TryCatch #7 {all -> 0x025f, blocks: (B:6:0x0016, B:9:0x0023, B:13:0x0037, B:15:0x0048, B:17:0x0050, B:18:0x0054, B:20:0x005c, B:21:0x0060, B:23:0x0068, B:24:0x006c, B:26:0x0074, B:27:0x0078, B:29:0x0088, B:30:0x008c), top: B:150:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: all -> 0x025f, TryCatch #7 {all -> 0x025f, blocks: (B:6:0x0016, B:9:0x0023, B:13:0x0037, B:15:0x0048, B:17:0x0050, B:18:0x0054, B:20:0x005c, B:21:0x0060, B:23:0x0068, B:24:0x006c, B:26:0x0074, B:27:0x0078, B:29:0x0088, B:30:0x008c), top: B:150:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088 A[Catch: all -> 0x025f, TryCatch #7 {all -> 0x025f, blocks: (B:6:0x0016, B:9:0x0023, B:13:0x0037, B:15:0x0048, B:17:0x0050, B:18:0x0054, B:20:0x005c, B:21:0x0060, B:23:0x0068, B:24:0x006c, B:26:0x0074, B:27:0x0078, B:29:0x0088, B:30:0x008c), top: B:150:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8 A[PHI: r21 r22 r23
      0x00a8: PHI (r21v3 java.lang.String) = (r21v2 java.lang.String), (r21v5 java.lang.String) binds: [B:39:0x00a5, B:25:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r22v2 java.lang.String) = (r22v1 java.lang.String), (r22v7 java.lang.String) binds: [B:39:0x00a5, B:25:0x0072] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v5 java.lang.String) binds: [B:39:0x00a5, B:25:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7 A[Catch: all -> 0x025d, TryCatch #5 {all -> 0x025d, blocks: (B:42:0x00ab, B:44:0x00b7, B:46:0x00bd, B:49:0x00c6), top: B:146:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6 A[Catch: all -> 0x025d, TRY_LEAVE, TryCatch #5 {all -> 0x025d, blocks: (B:42:0x00ab, B:44:0x00b7, B:46:0x00bd, B:49:0x00c6), top: B:146:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e1 A[Catch: all -> 0x025b, TryCatch #4 {all -> 0x025b, blocks: (B:50:0x00d4, B:51:0x00db, B:53:0x00e1), top: B:144:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LJL(java.util.Map<java.lang.String, java.lang.String> r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController.LJL(java.util.Map, boolean):void");
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        super.onSpecificBehaviorUnload(behaviorClassName, z, z2);
        if (LJLJJI(behaviorClassName)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpecificBehaviorUnload behaviorClassName=");
            sb.append(behaviorClassName);
            sb.append(" isFold=");
            sb.append(z);
            sb.append(" isFromMsg=");
            sb.append(z2);
            ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
            boolean z3 = !z2;
            LLFF(false, z3);
            boolean z4 = ECCartMonitor.LIZ;
            ECCartMonitor.LIZ(new C212740187b(false, z3));
        }
    }

    public final void LJLLI(String str, String str2, String str3, JSONObject adExtra) throws JSONException {
        Intrinsics.checkNotNullParameter(adExtra, "adExtra");
        if (this.B != null) {
            try {
                adExtra.put("anchor_id", LJJII());
                if (C624970OWm.LJ()) {
                    adExtra.put("anchor_open_id", LJJII());
                }
                adExtra.put("room_id", LJJIIJZLJL());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ent4", "livdouplu1e", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            InterfaceC2351731Guu interfaceC2351731Guu = this.B;
            Intrinsics.checkNotNull(interfaceC2351731Guu);
            interfaceC2351731Guu.onClickPromotion(str, str2, str3, adExtra);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onSpecificBehaviorLoad(String behaviorClassName, final boolean z, final boolean z2, String extraData) {
        String str;
        String strOptString;
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        super.onSpecificBehaviorLoad(behaviorClassName, z, z2, extraData);
        if (LJLJJI(behaviorClassName)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpecificBehaviorLoad behaviorClassName=");
            sb.append(behaviorClassName);
            sb.append(" isFold=");
            sb.append(z);
            sb.append(" isFromMsg=");
            sb.append(z2);
            sb.append(" initCommerceWidget=");
            sb.append(this.q);
            sb.append(" extra: ");
            sb.append(extraData);
            Runnable runnable = null;
            ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
            if (StringUtilKt.isNotNullOrEmpty(extraData) && !Intrinsics.areEqual(extraData, "null")) {
                JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(extraData);
                if (jSONObjectOrNull != null) {
                    strOptString = jSONObjectOrNull.optString("route_rule");
                } else {
                    strOptString = null;
                }
                LLJJJJLIIL(strOptString, LiveRoomRedirectPriority.TOOL_BAR_CONTROL_MESSAGE);
            }
            if (z2) {
                this.x = true;
                ECLivePerformanceMonitor value = LJIIJJI().el1().getValue();
                if (!value.LJIILJJIL && (str = value.LJIILIIL) != null) {
                    CommerceMonitorManager.INSTANCE.removeDurationMonitor(str);
                    value.LJIILIIL = null;
                }
            }
            boolean z3 = ECCartMonitor.LIZ;
            ECCartMonitor.LIZ(new C212740187b(true, !z2));
            Runnable runnable2 = new Runnable() { // from class: X.0i6T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!z) {
                        this.LLFF(true, !z2);
                    } else {
                        this.LLFF(false, true ^ z2);
                    }
                }
            };
            if (this.q) {
                runnable2.run();
            } else {
                runnable = runnable2;
            }
            this.R = runnable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJL(Context context, String str, String str2, View view) {
        String str3;
        String pageId;
        View viewSafe;
        String ifClearModeValueWithClick;
        View viewSafe2;
        boolean z = false;
        String pageId2 = null;
        ECLiveEntranceMonitor.trace("clickShoppingEntryView", "EntryController", false);
        if (TextUtils.equals(str2, LJJIIJZLJL()) && LJJ()) {
            Lazy lazy = EnterRequestHandler.LIZ;
            EnterRequestHandler.LIZ();
            String str4 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            C623360OQh c623360OQh = new C623360OQh(str, str2, "live_cart_tag", "not_report", null);
            String str5 = "0";
            if (this.f6858m) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c623360OQh.LIZLLL("screen_type", str3);
            c623360OQh.LJIIJJI(LJJIIZ().getReportParams());
            ShoppingCart shoppingCart = this.f6859t;
            if (shoppingCart != null && (viewSafe2 = shoppingCart.getViewSafe()) != null) {
                pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewSafe2));
            } else {
                pageId = null;
            }
            c623360OQh.LJIIJ(pageId);
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (ifClearModeValueWithClick = iAdapterService.getIfClearModeValueWithClick()) != null) {
                str5 = ifClearModeValueWithClick;
            }
            c623360OQh.LIZJ.LIZJ("if_clear_mode", str5);
            c623360OQh.LIZJ.LIZJ("is_preview", String.valueOf(LJIL()));
            ShoppingCart shoppingCart2 = this.f6859t;
            if (shoppingCart2 != null && (viewSafe = shoppingCart2.getViewSafe()) != null) {
                pageId2 = BtmSDK.INSTANCE.getPageId(PageFinder.via(viewSafe));
            }
            c623360OQh.LJIIIIZZ("c9398.d8575", pageId2);
            if (LJIL()) {
                LJIILJJIL().sendLogger("livesdk_preview_guide_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("module_name", "ecommerce_cart")));
                LJIILJJIL().sendLogger("livesdk_toolbar_icon_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("icon_type", "product"), TuplesKt.to("event_page", "live_window_interact_area")));
                Bundle bundle = new Bundle();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(view);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                bundle.putString("source_btm_token", btmSDK.createJumpSourceBtmToken("c9398.d8575", pageFinderVia, null));
                LJIILJJIL().LIZIZ("shopping_cart", bundle, "ecommerce_cart", new HashMap());
                return;
            }
            PromotionListController promotionListControllerLJJIJL = LJJIIJ().LJJIJL();
            C624110OTe c624110OTe = new C624110OTe("live_shopping_cart", false, false);
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            PageFinder pageFinderVia2 = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            promotionListControllerLJJIJL.LLJLILLLLZIIL(context, "live_shopping_cart", c624110OTe, new C2345541Gkv(str4, z, (String) (objArr3 == true ? 1 : 0), btmSDK2.createJumpSourceBtmToken("c9398.d8575", pageFinderVia2, null), (C622280OMd) (objArr2 == true ? 1 : 0), (JSONObject) (objArr == true ? 1 : 0), 111), true, null, null, new ALambdaS898S0100000_14(this, 193));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickShoppingEntryView roomId=");
        sb.append(str2);
        sb.append(" curRoomId=");
        sb.append(LJJIIJZLJL());
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "EntryController", false);
    }
}
