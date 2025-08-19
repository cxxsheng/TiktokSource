package com.bytedance.android.livesdk.livecommerce.promotionlist;

import X.AbstractC2345681Gl9;
import X.AbstractC623910OSk;
import X.C0D23;
import X.C0D25;
import X.C0ISU;
import X.C0OGA;
import X.C0OGQ;
import X.C0OP7;
import X.C0OQB;
import X.C0OR7;
import X.C0OV6;
import X.C0OWD;
import X.C0OWF;
import X.C0OWG;
import X.C0OWH;
import X.C0OWI;
import X.C0OWO;
import X.C1E84;
import X.C1E85;
import X.C2214481Bf1;
import X.C2219541BnB;
import X.C2330211G3c;
import X.C2344151Gig;
import X.C2344771Gjg;
import X.C2344831Gjm;
import X.C2344881Gjr;
import X.C2344891Gjs;
import X.C2344931Gjw;
import X.C2345211GkO;
import X.C2345311GkY;
import X.C2345381Gkf;
import X.C2345631Gl4;
import X.C2346031Gli;
import X.C2346311GmA;
import X.C2346321GmB;
import X.C2346401GmJ;
import X.C2346411GmK;
import X.C329020CoL;
import X.C334150Cwc;
import X.C334640CxP;
import X.C350570Di0;
import X.C415710GBq;
import X.C622130OLo;
import X.C622230OLy;
import X.C623950OSo;
import X.InterfaceC20601415cf;
import X.InterfaceC2344971Gk0;
import X.InterfaceC2346131Gls;
import X.RunnableC334060CwT;
import X.RunnableC352210Dke;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.arch.viewmodel.FragmentViewModelLazyKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.live.LiveClearScreenMode;
import com.bytedance.android.ec.model.live.LiveScreenMoveMode;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RoomTagOfflineInfo;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.module.LivePromotionListRootModule;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.ECLottieAnimationView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListJumpToOtherPageEventData;
import com.bytedance.apm.ApmAgent;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LivePromotionListFragment extends PrerenderDialogFragment implements QViewModelOwner, C0OWG, InterfaceC20601415cf, C0OGQ {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public ViewGroup f;
    public Function0<? extends View> j;
    public InterfaceC2346131Gls l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6838m;
    public Map<String, String> n;
    public LiveRoomParams o;
    public ILiveRoomInfo p;
    public RunnableC352210Dke q;
    public C0OV6 r;
    public String s;
    public AbstractC623910OSk v;
    public long w;
    public boolean x;
    public long z;
    public final /* synthetic */ C0OGA c = new C0OGA();
    public final Lazy d = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(LivePromotionListViewModel.class), new ALambdaS873S0100000_42((Function0) new ALambdaS882S0100000_51((Fragment) this, 80), 6), new ALambdaS882S0100000_51(this, 81));
    public final QUIManager e = new QUIManager();
    public final String g = "com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListFragment";
    public final List<ECLottieAnimationView> h = new ArrayList();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 79));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6839t = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(112));
    public final String u = "live_list_pop";
    public boolean y = true;
    public final C2345381Gkf B = new C2345381Gkf(new C0OQB() { // from class: X.1Glp
        @Override // X.C0OQB
        public final Context getContext() {
            return this.LIZ.getContext();
        }

        @Override // X.C0OQB
        public final LivePromotionListViewModel getViewModel() {
            return this.LIZ.xV();
        }

        @Override // X.C0OQB
        public final ViewGroup getRootView() {
            ViewGroup viewGroup = this.LIZ.f;
            if (viewGroup == null) {
                return null;
            }
            return viewGroup;
        }
    });

    @Override // X.C0OGQ
    public final void LJLLILLLL() {
        this.c.LJLLILLLL();
    }

    @Override // X.C0OGQ
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/promotionlist/LivePromotionListFragment";
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LivePromotionListFragment";
    }

    @Override // X.C0OWG
    public final void switchFlashConfig(boolean z) {
    }

    @Override // X.InterfaceC20601415cf
    public final void onLiveEnd() {
        dismissAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // X.C0OWG
    public final boolean isDialogShowing() {
        return isShowing();
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(LivePromotionListFragment.class, "a1.b0715", true);
    }

    @Override // X.C0OWG
    public final String TG() {
        return wV().getExtraEntranceInfo();
    }

    @Override // X.C0OWG
    public final String gS() {
        return wV().getLiveListChannel();
    }

    @Override // X.C0OWG
    public final Map<String, String> getReportParams() {
        Map<String, String> map = this.n;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public final boolean needAdaptTranslucent() {
        if (EComABUtils.liveListPageAdaptTranslucent() == 1) {
            return true;
        }
        return false;
    }

    public final LivePromotionListParams wV() {
        return (LivePromotionListParams) this.k.getValue();
    }

    public final LivePromotionListViewModel xV() {
        return (LivePromotionListViewModel) this.d.getValue();
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public final void dismissAllowingStateLoss() {
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment dismissAllowingStateLoss");
        super.dismissAllowingStateLoss();
    }

    @Override // X.C0OWG
    public final void doPromotionListCartEntryIconMotion() {
        for (ECLottieAnimationView eCLottieAnimationView : this.h) {
            eCLottieAnimationView.clearAnimation();
            eCLottieAnimationView.playAnimation();
        }
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public final Integer getDialogStyle() {
        int i;
        if (EComABUtils.enableLiveListNewWindowStyle()) {
            i = R.style.__res_0x7f12045d;
        } else {
            i = R.style.__res_0x7f12045e;
        }
        return Integer.valueOf(i);
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public final void show() {
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment show");
        super.show();
    }

    @Override // X.C0OWG
    public final View Z9() {
        View viewInvoke;
        Function0<? extends View> function0 = this.j;
        if (function0 == null || (viewInvoke = function0.invoke()) == null) {
            ArrayList arrayList = (ArrayList) this.h;
            if (arrayList.size() <= xV().H) {
                return null;
            }
            return (View) arrayList.get(xV().H);
        }
        return viewInvoke;
    }

    public final int vV() {
        String roomUniqueKey;
        Context context = getContext();
        String roomId = wV().getRoomId();
        LiveRoomParams liveRoomParams = this.o;
        if (liveRoomParams != null) {
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomUniqueKey = null;
        }
        return (int) (ECDisplayUtils.LIZ(context) * (C0OWH.LIZ(roomId, roomUniqueKey) / 100.0f));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onPause()");
        super.onPause();
        TransmitHandler transmitHandler = C0OP7.LIZ;
        this.z = SystemClock.elapsedRealtime();
        ApmAgent.removePerfTag("e_commerce", "ec_live_promotion_list");
        HashMap map = new HashMap();
        map.put("e_commerce", "e_commerce_exit");
        Npth.addTags(map);
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_ADAPTATION() != 1) {
            InterfaceC2346131Gls interfaceC2346131Gls = this.l;
            if (interfaceC2346131Gls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listService");
                interfaceC2346131Gls = null;
            }
            interfaceC2346131Gls.fullDialogHoverStateChange(uV(0));
        }
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, com.bytedance.android.ec.opt.prerender.PrerenderDialog.ShowListener
    public final void onPreShow() {
        RealRoomController realRoomControllerLJJIIJ;
        PromotionListController promotionListControllerLJJIJL;
        C1E84 c1e84LJJLIIJ;
        LiveClearScreenMode liveClearScreenMode;
        LiveScreenMoveMode liveScreenMoveMode;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_ENABLE_CARD_ADAPTATION() == 1) {
            C0OV6 c0ov6 = this.r;
            if (c0ov6 != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (promotionListControllerLJJIJL = realRoomControllerLJJIIJ.LJJIJL()) != null && (c1e84LJJLIIJ = promotionListControllerLJJIJL.LJJLIIJ()) != null) {
                if (!eCLiveABUtils.getLIST_FPS_OPT_CONFIG().getEnableClearFullScreen()) {
                    liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_HALF;
                } else {
                    liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
                }
                if (C1E85.LIZ()) {
                    liveScreenMoveMode = LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
                } else {
                    liveScreenMoveMode = LiveScreenMoveMode.LIVE_SCREEN_MOVE_NONE;
                }
                c1e84LJJLIIJ.LIZJ(this, liveClearScreenMode, liveScreenMoveMode);
                return;
            }
            return;
        }
        zV(this, true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        AppCompatDialog dialog;
        Window window;
        C623950OSo c623950OSo;
        Window window2;
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onStart()");
        AppCompatDialog dialog2 = getDialog();
        Window window3 = null;
        if (dialog2 != null && this.f6838m && (window2 = dialog2.getWindow()) != null) {
            window2.setWindowAnimations(R.style.__res_0x7f120219);
        }
        super.onStart();
        AbstractC623910OSk abstractC623910OSk = this.v;
        if (!(abstractC623910OSk instanceof C623950OSo) || (c623950OSo = (C623950OSo) abstractC623910OSk) == null || !c623950OSo.LIZIZ) {
            InterfaceC2346131Gls interfaceC2346131Gls = this.l;
            if (interfaceC2346131Gls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listService");
                interfaceC2346131Gls = null;
            }
            FragmentActivity activity = getActivity();
            String str = this.g;
            AppCompatDialog dialog3 = getDialog();
            if (dialog3 != null) {
                window3 = dialog3.getWindow();
            }
            interfaceC2346131Gls.LIZIZ(activity, str, window3, new ALambdaS987S0100000_51(this, 21));
        }
        if (EComABUtils.enableLiveListNewWindowStyle() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        C623950OSo c623950OSo;
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onStop()");
        super.onStop();
        this.f6838m = true;
        AbstractC623910OSk abstractC623910OSk = this.v;
        Window window = null;
        if ((abstractC623910OSk instanceof C623950OSo) && (c623950OSo = (C623950OSo) abstractC623910OSk) != null && c623950OSo.LIZIZ) {
            return;
        }
        InterfaceC2346131Gls interfaceC2346131Gls = this.l;
        if (interfaceC2346131Gls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listService");
            interfaceC2346131Gls = null;
        }
        FragmentActivity activity = getActivity();
        String str = this.g;
        AppCompatDialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        }
        interfaceC2346131Gls.LIZ(activity, str, window);
    }

    @Override // X.C0OWG
    public final int zQ() {
        String roomUniqueKey;
        int iLiveListPanelHeight;
        String couponId = wV().getCouponId();
        if (couponId != null && couponId.length() != 0) {
            iLiveListPanelHeight = 73;
        } else {
            boolean z = EntryController.T1;
            String roomId = wV().getRoomId();
            LiveRoomParams liveRoomParams = this.o;
            if (liveRoomParams != null) {
                roomUniqueKey = liveRoomParams.getRoomUniqueKey();
            } else {
                roomUniqueKey = null;
            }
            if (ControllerCenter.LJ(roomId, roomUniqueKey).LJJLIIIIJ() == 1) {
                iLiveListPanelHeight = EComABUtils.liveListPanelHeightInstant();
            } else {
                iLiveListPanelHeight = EComABUtils.liveListPanelHeight();
            }
        }
        return RangesKt___RangesKt.coerceIn(iLiveListPanelHeight, 0, 100);
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        RealRoomController realRoomControllerLJJIIJ;
        PromotionListController promotionListControllerLJJIJL;
        C1E84 c1e84LJJLIIJ;
        LiveClearScreenMode liveClearScreenMode;
        LiveScreenMoveMode liveScreenMoveMode;
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onDestroyView()");
        C2344151Gig.LIZJ(this.r, wV().getRoomId()).LJJIIJ().LJJIIJZLJL().LJJLIIIJLLLLLLLZ().LIZJ(false);
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_ENABLE_CARD_ADAPTATION() == 1) {
            C0OV6 c0ov6 = this.r;
            if (c0ov6 != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (promotionListControllerLJJIJL = realRoomControllerLJJIIJ.LJJIJL()) != null && (c1e84LJJLIIJ = promotionListControllerLJJIJL.LJJLIIJ()) != null) {
                if (!eCLiveABUtils.getLIST_FPS_OPT_CONFIG().getEnableClearFullScreen()) {
                    liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_HALF;
                } else {
                    liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
                }
                if (C1E85.LIZ()) {
                    liveScreenMoveMode = LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
                } else {
                    liveScreenMoveMode = LiveScreenMoveMode.LIVE_SCREEN_MOVE_NONE;
                }
                c1e84LJJLIIJ.LIZIZ(this, liveClearScreenMode, liveScreenMoveMode);
            }
        } else {
            zV(this, false);
        }
        C2219541BnB<?> c2219541BnB = xV().x;
        if (c2219541BnB != null) {
            c2219541BnB.sendEvent(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("close_list", null)));
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onResume()");
        super.onResume();
        C0OP7.LJIIIZ(4);
        ApmAgent.addPerfTag("e_commerce", "ec_live_promotion_list");
        HashMap map = new HashMap();
        map.put("e_commerce", "ec_live_promotion_list");
        Npth.addTags(map);
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ENABLE_CARD_ADAPTATION() != 1) {
            InterfaceC2346131Gls interfaceC2346131Gls = this.l;
            if (interfaceC2346131Gls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listService");
                interfaceC2346131Gls = null;
            }
            interfaceC2346131Gls.fullDialogHoverStateChange(uV(1));
        }
        LivePromotionListViewModel livePromotionListViewModelXV = xV();
        livePromotionListViewModelXV.e = true;
        Iterator<T> it = livePromotionListViewModelXV.Zk1().iterator();
        while (it.hasNext()) {
            ((AbstractC2345681Gl9) it.next()).b = true;
        }
        if (this.y) {
            this.y = false;
            return;
        }
        if (SystemClock.elapsedRealtime() - this.z <= 1000) {
            return;
        }
        xV().rl1(null, false);
        LivePromotionListViewModel livePromotionListViewModel = xV().f6848X;
        if (livePromotionListViewModel == null) {
            return;
        }
        livePromotionListViewModel.rl1(null, false);
    }

    @Override // X.C0OWG
    public final float[] xc() {
        String str;
        C2219541BnB<?> c2219541BnB = xV().x;
        float[] fArr = null;
        if (c2219541BnB != null && (str = (String) c2219541BnB.getGlobalProperty("cart_icon_loc")) != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                int height = 0;
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(0)).toString());
                Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString());
                if (intOrNull != null && intOrNull.intValue() >= 0 && intOrNull2 != null && intOrNull2.intValue() >= 0) {
                    float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity;
                    int[] iArr = new int[2];
                    View view = getView();
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    }
                    fArr = new float[2];
                    fArr[0] = intOrNull.intValue() * f;
                    int i = iArr[1];
                    View view2 = getView();
                    if (view2 != null) {
                        height = view2.getHeight();
                    }
                    fArr[1] = (i + height) - (intOrNull2.intValue() * f);
                }
            }
        }
        return fArr;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws JSONException {
        C623950OSo c623950OSo;
        RealRoomController realRoomControllerLJJIIJ;
        PromotionListController promotionListControllerLJJIJL;
        C1E84 c1e84LJJLIIJ;
        LiveClearScreenMode liveClearScreenMode;
        LiveScreenMoveMode liveScreenMoveMode;
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("LivePromotionListFragment").i("fragment onDestroy()");
        super.onDestroy();
        LJLLILLLL();
        xV().onCleared();
        C2345381Gkf c2345381Gkf = this.B;
        c2345381Gkf.getClass();
        eCLogService.tag("LivePromotionListSubscriberDelegate").d("unregisterJsEventSubscriber");
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.auction.panel_state", c2345381Gkf.LIZLLL);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.promotion_list.state", c2345381Gkf.LJ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.promotion_list.close", c2345381Gkf.LJFF);
        ECLiveHybridUtil.unregisterJsEventSubscriber("freshPromotionList", (C2345631Gl4) c2345381Gkf.LIZIZ.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("updateAddress", (C2346031Gli) c2345381Gkf.LIZJ.getValue());
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom_add_on_cart_product_update", c2345381Gkf.LJI);
        ECLiveHybridUtil.unregisterJsEventSubscriber("PromotionListClickBuyOrItem", c2345381Gkf.LJII);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.join_result", c2345381Gkf.LJIIIIZZ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.fans_club.exit_result", c2345381Gkf.LJIIIZ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("instant_list_store_switch", c2345381Gkf.LJIIJ);
        ECLiveHybridUtil.unregisterJsEventSubscriber("update_shop_cart_list", c2345381Gkf.LJIIJJI);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.promotion_list.addon_floor_change", c2345381Gkf.LJIIL);
        if (!wV().isFromLiveRoom()) {
            C0OWD c0owd = C0OR7.LIZ;
            if (!c0owd.c.booleanValue()) {
                c0owd.LIZ();
            }
        }
        Window window = null;
        C622130OLo.LIZ = null;
        this.e.unbind(LivePromotionListRootModule.class);
        if (this.l != null) {
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getEC_LIVE_ENABLE_CARD_ADAPTATION() == 1) {
                C0OV6 c0ov6 = this.r;
                if (c0ov6 != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null && (promotionListControllerLJJIJL = realRoomControllerLJJIIJ.LJJIJL()) != null && (c1e84LJJLIIJ = promotionListControllerLJJIJL.LJJLIIJ()) != null) {
                    if (!eCLiveABUtils.getLIST_FPS_OPT_CONFIG().getEnableClearFullScreen()) {
                        liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_HALF;
                    } else {
                        liveClearScreenMode = LiveClearScreenMode.CLEAR_SCREEN_MODE_FULL;
                    }
                    if (C1E85.LIZ()) {
                        liveScreenMoveMode = LiveScreenMoveMode.LIVE_SCREEN_MOVE_UP;
                    } else {
                        liveScreenMoveMode = LiveScreenMoveMode.LIVE_SCREEN_MOVE_NONE;
                    }
                    c1e84LJJLIIJ.LIZIZ(this, liveClearScreenMode, liveScreenMoveMode);
                }
            } else {
                InterfaceC2346131Gls interfaceC2346131Gls = this.l;
                if (interfaceC2346131Gls == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listService");
                    interfaceC2346131Gls = null;
                }
                interfaceC2346131Gls.fullDialogHoverStateChange(uV(0));
            }
            AbstractC623910OSk abstractC623910OSk = this.v;
            if (!(abstractC623910OSk instanceof C623950OSo) || (c623950OSo = (C623950OSo) abstractC623910OSk) == null || !c623950OSo.LIZIZ) {
                InterfaceC2346131Gls interfaceC2346131Gls2 = this.l;
                if (interfaceC2346131Gls2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listService");
                    interfaceC2346131Gls2 = null;
                }
                FragmentActivity activity = getActivity();
                String str = this.g;
                AppCompatDialog dialog = getDialog();
                if (dialog != null) {
                    window = dialog.getWindow();
                }
                interfaceC2346131Gls2.LIZ(activity, str, window);
            }
        }
        C2344151Gig.LIZJ(this.r, wV().getRoomId()).LJJIIJ().LJJJLZIJ(this);
        RunnableC352210Dke runnableC352210Dke = this.q;
        if (runnableC352210Dke != null) {
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnableC352210Dke);
        }
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment
    public final void ensureNotReachHere(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ECExceptionMonitor.ensureNotReachHere(e);
    }

    @Override // X.C0OWG
    public final void JA(boolean z) {
        View view;
        if (z) {
            if (EComABUtils.useLiveListHoverMode() && (view = getView()) != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    @Override // X.C0OWG
    public final void iw(PromotionCategory promotionCategory) {
        LivePromotionListViewModel livePromotionListViewModelXV = xV();
        livePromotionListViewModelXV.getClass();
        if (promotionCategory == null) {
            promotionCategory = livePromotionListViewModelXV.p.LJIILLIIL();
        }
        C2330211G3c.LIZLLL(livePromotionListViewModelXV, new C2344831Gjm(promotionCategory));
    }

    @Override // X.C0OWG
    public final void kv(ECV2RoomTagOfflineInfo roomTagOfflineInfo) {
        Intrinsics.checkNotNullParameter(roomTagOfflineInfo, "roomTagOfflineInfo");
        if (isShowing()) {
            LivePromotionListViewModel.nl1(xV(), 1, null, null, null, true, true, false, roomTagOfflineInfo.userToast, true, 78);
        }
    }

    @Override // X.C0OWG
    public final void vA(boolean z) throws JSONException {
        if (z) {
            xV().ol1();
            return;
        }
        xV().rl1(null, false);
        LivePromotionListViewModel livePromotionListViewModel = xV().f6848X;
        if (livePromotionListViewModel == null) {
            return;
        }
        livePromotionListViewModel.rl1(null, false);
    }

    public static int uV(int i) {
        if (i != 0) {
            if (i == 1) {
                if (!ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableClearFullScreen()) {
                    return 1;
                }
                return 6;
            }
            return 4;
        }
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableClearFullScreen()) {
            return 5;
        }
        return 4;
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        C623950OSo c623950OSo;
        AppCompatDialog dialog;
        Window window;
        WindowManager.LayoutParams attributes;
        AppCompatDialog dialog2;
        Intrinsics.checkNotNullParameter(context, "context");
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onAttach()");
        super.onAttach(context);
        if (needAdaptTranslucent() && (dialog2 = getDialog()) != null) {
            dialog2.supportRequestWindowFeature(1);
            Window window2 = dialog2.getWindow();
            if (window2 != null) {
                if (!OSUtils.isEMUI3_x()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
                    window2.setStatusBarColor(0);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 67108864);
                }
            }
        }
        AbstractC623910OSk abstractC623910OSk = this.v;
        if ((abstractC623910OSk instanceof C623950OSo) && (c623950OSo = (C623950OSo) abstractC623910OSk) != null && c623950OSo.LIZIZ && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.type = 1;
        }
    }

    @Override // X.C0OWG
    public final Pair ZO(String productId) {
        Pair<float[], float[]> pairInvoke;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Function1<? super String, Pair<float[], float[]>> function1 = xV().V;
        if (function1 != null && (pairInvoke = function1.invoke(productId)) != null) {
            float[] first = pairInvoke.getFirst();
            float[] second = pairInvoke.getSecond();
            Float fValueOf = Float.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity);
            if (fValueOf.floatValue() > 0.0f) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            try {
                ArrayList arrayList = new ArrayList(first.length);
                for (float f : first) {
                    arrayList.add(Float.valueOf(f / fFloatValue));
                }
                float[] floatArray = CollectionsKt___CollectionsKt.toFloatArray(arrayList);
                ArrayList arrayList2 = new ArrayList(second.length);
                for (float f2 : second) {
                    arrayList2.add(Float.valueOf(f2 / fFloatValue));
                }
                return new Pair(floatArray, CollectionsKt___CollectionsKt.toFloatArray(arrayList2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.LivePromotionListFragment", "getPromotionCardLoc", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) throws JSONException {
        C0OWD c0owd;
        C0OWF c0owf;
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("LivePromotionListFragment").i("fragment onActivityCreated()");
        super.onActivityCreated(bundle);
        C2330211G3c.LIZJ(xV(), this, Reflection.getOrCreateKotlinClass(C2345311GkY.class), new ALambdaS935S0100000_51(this, 56));
        C2330211G3c.LIZJ(xV(), this, Reflection.getOrCreateKotlinClass(C2346321GmB.class), new LivePromotionListFragment$observeData$2(this));
        C2330211G3c.LIZJ(xV(), this, Reflection.getOrCreateKotlinClass(C2344891Gjs.class), new ALambdaS935S0100000_51(this, 57));
        C2330211G3c.LIZJ(xV(), this, Reflection.getOrCreateKotlinClass(C2344771Gjg.class), new ALambdaS935S0100000_51(this, 58));
        C2330211G3c.LIZJ(xV(), this, Reflection.getOrCreateKotlinClass(C2346401GmJ.class), new ALambdaS935S0100000_51(this, 59));
        C2330211G3c.LIZJ(xV(), this, Reflection.getOrCreateKotlinClass(C2344931Gjw.class), new ALambdaS898S0100000_14(this, 149));
        C2344151Gig.LIZJ(this.r, wV().getRoomId()).LJJIIJ().LJJJJZ(this);
        AppCompatDialog dialog = getDialog();
        if (!(dialog instanceof AppCompatDialog)) {
            dialog = null;
        }
        if (dialog != null) {
            dialog.supportRequestWindowFeature(1);
        }
        C2345381Gkf c2345381Gkf = this.B;
        c2345381Gkf.getClass();
        eCLogService.tag("LivePromotionListSubscriberDelegate").d("registerJsEventSubscriber");
        ECLiveHybridUtil.registerJsEventSubscriber("freshPromotionList", (C2345631Gl4) c2345381Gkf.LIZIZ.getValue());
        ECLiveHybridUtil.registerJsEventSubscriber("updateAddress", (C2346031Gli) c2345381Gkf.LIZJ.getValue());
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.auction.panel_state", c2345381Gkf.LIZLLL);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.promotion_list.state", c2345381Gkf.LJ);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.promotion_list.close", c2345381Gkf.LJFF);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom_add_on_cart_product_update", c2345381Gkf.LJI);
        ECLiveHybridUtil.registerJsEventSubscriber("PromotionListClickBuyOrItem", c2345381Gkf.LJII);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.fans_club.join_result", c2345381Gkf.LJIIIIZZ);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.fans_club.exit_result", c2345381Gkf.LJIIIZ);
        ECLiveHybridUtil.registerJsEventSubscriber("instant_list_store_switch", c2345381Gkf.LJIIJ);
        ECLiveHybridUtil.registerJsEventSubscriber("update_shop_cart_list", c2345381Gkf.LJIIJJI);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.promotion_list.addon_floor_change", c2345381Gkf.LJIIL);
        this.w = System.currentTimeMillis();
        JSONObject jSONObjectPut = new JSONObject().put("is_show", true).put("room_id", wV().getRoomId());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        ECLiveHybridUtil.enqueueEvent("ecom.goodsList.state", jSONObjectPut);
        if (!wV().isFromLiveRoom() && ((c0owf = (c0owd = C0OR7.LIZ).b) == null || !c0owf.LIZIZ())) {
            c0owd.c = Boolean.FALSE;
            ((CopyOnWriteArrayList) c0owd.a).clear();
            C0OWF c0owf2 = new C0OWF(c0owd);
            c0owd.b = c0owf2;
            synchronized (c0owf2) {
                c0owf2.a = false;
                c0owf2.b = true;
                C0ISU c0isu = c0owf2.c;
                c0isu.sendMessage(c0isu.obtainMessage(1));
            }
        }
        C622130OLo.LIZ = wV().getExtraEntranceInfo();
        if (((Boolean) this.f6839t.getValue()).booleanValue()) {
            UtilityKotlinExtentionsKt.LJI(2000L, new ALambdaS853S0100000_22(this, 396), 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String string;
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onCreate()");
        C0D25 c0d25 = C0D25.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c0d25.getClass();
        C0D23.LIZ.getClass();
        if (C0D23.LIZ().LJ()) {
            long j = C0D25.LIZIZ;
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService != null) {
                iShoppingPerfOptService.requestBlockGc(contextRequireContext, j);
            }
        }
        C329020CoL.LIZ.getClass();
        if (C334150Cwc.LIZ().LJ()) {
            long jLIZIZ = C334150Cwc.LIZ().LIZIZ();
            if (jLIZIZ > 0) {
                C329020CoL.LIZ(true);
                C329020CoL.LIZIZ.postDelayed(RunnableC334060CwT.a, jLIZIZ);
            }
        }
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("source_btm_token");
        } else {
            string = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b0715", string);
        int dimensionPixelSize = 0;
        if (wV().getRoomId().length() == 0 || wV().getAnchorId().length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("分佣参数 room_id: ");
            sb.append(wV().getRoomId());
            sb.append("，author_id: ");
            sb.append(wV().getAnchorId());
            sb.append(" 不能为空");
            String strRelease = StringBuilderCache.release(sb);
            ECLocalError.INSTANCE.e("LivePromotionListFragment", strRelease, null, null);
            ECExceptionMonitor.ensureNotReachHere(new RuntimeException(strRelease));
        }
        BcmSDK bcmSDK = BcmSDK.LIZIZ;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("room_id", wV().getRoomId());
        bcmParams.put("author_id", wV().getAnchorId());
        bcmSDK.getClass();
        BcmSDK.LIZIZ(pageFinderVia, bcmParams, true);
        if (this.l == null) {
            this.l = new C0OWO(wV().getRoomId(), this.r);
        }
        if (needAdaptTranslucent()) {
            setContentHeight(-1);
        } else {
            int iLIZ = ECDisplayUtils.LIZ(getContext());
            Context contextRequireContext2 = requireContext();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(contextRequireContext2.getResources(), "status_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                dimensionPixelSize = contextRequireContext2.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
            setContentHeight(iLIZ - dimensionPixelSize);
        }
        setWindowAnimation(R.style.__res_0x7f120218, 300L);
        IECWeakNetService iECWeakNetServiceLIZ = C334640CxP.LIZ();
        if (iECWeakNetServiceLIZ != null) {
            iECWeakNetServiceLIZ.tryOpenECWeakNetOpt();
        }
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415710GBq.LIZ, null);
        }
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_LIST_ACCESS_ENABLE()) {
            if (eCLiveABUtils.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
                Single.fromCallable(new Callable() { // from class: X.0OFJ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return Boolean.valueOf(ECPreloadGeckoChannelUtil.LIZIZ(2, ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_ACCESS_CHANNELS()));
                    }
                }).subscribeOn(Schedulers.io()).subscribe();
            } else {
                ECPreloadGeckoChannelUtil.LIZIZ(2, eCLiveABUtils.getEC_LIVE_LIST_ACCESS_CHANNELS());
            }
        }
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) throws JSONException {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC2344971Gk0 interfaceC2344971Gk0LJJLIIIJJIZ = C2344151Gig.LIZJ(this.r, wV().getRoomId()).LJJIIJ().LJJIJL().LJJLIIIJJIZ();
        if (interfaceC2344971Gk0LJJLIIIJJIZ != null) {
            interfaceC2344971Gk0LJJLIIIJJIZ.stopTask();
        }
        if (xV().j != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C622230OLy c622230OLy = new C622230OLy("livesdk_live_list_show_duration", xV().hl1());
            c622230OLy.LIZJ("duration", String.valueOf(System.currentTimeMillis() - this.w));
            String liveListChannel = wV().getLiveListChannel();
            if (liveListChannel == null) {
                liveListChannel = "";
            }
            c622230OLy.LIZJ("live_list_channel", liveListChannel);
            String openMethod = wV().getOpenMethod();
            if (openMethod == null) {
                openMethod = "";
            }
            c622230OLy.LIZJ("open_method", openMethod);
            c622230OLy.LJII(null);
        }
        JSONObject jSONObjectPut = new JSONObject().put("is_show", false).put("room_id", wV().getRoomId());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        ECLiveHybridUtil.enqueueEvent("ecom.goodsList.state", jSONObjectPut);
        C2346411GmK c2346411GmKLJIILLIIL = C2344151Gig.LIZJ(this.r, wV().getRoomId()).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (!c2346411GmKLJIILLIIL.isCleared())) {
            c2346411GmKLJIILLIIL.wl1().setValue(Boolean.FALSE);
            ECLivePerformanceMonitor value = c2346411GmKLJIILLIIL.el1().getValue();
            if (StringUtilKt.isNotNullOrEmpty(value.LJIILL)) {
                value.LJIILL = null;
            }
            value.LIZJ = "";
            value.LIZIZ = false;
        }
        ECLivePerformanceMonitor eCLivePerformanceMonitorLIZ = C0OWI.LIZ();
        if (eCLivePerformanceMonitorLIZ != null) {
            eCLivePerformanceMonitorLIZ.LJIILJJIL(1, false);
        }
        this.x = false;
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Live").LJIIIIZZ("good_list", "good_list");
        if (((Boolean) this.f6839t.getValue()).booleanValue() && (str = this.s) != null) {
            String reason = this.u;
            Intrinsics.checkNotNullParameter(reason, "reason");
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null) {
                currentClient.switchResolution(str, reason, null);
            }
        }
    }

    public static void zV(LivePromotionListFragment livePromotionListFragment, boolean z) {
        C623950OSo c623950OSo;
        Object liveSettingValue = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_sync_notify", Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        boolean zBooleanValue = ((Boolean) liveSettingValue).booleanValue();
        livePromotionListFragment.getClass();
        if (C1E85.LIZ()) {
            AbstractC623910OSk abstractC623910OSk = livePromotionListFragment.v;
            InterfaceC2346131Gls interfaceC2346131Gls = null;
            if ((abstractC623910OSk instanceof C623950OSo) && (c623950OSo = (C623950OSo) abstractC623910OSk) != null && c623950OSo.LIZ) {
                return;
            }
            InterfaceC2346131Gls interfaceC2346131Gls2 = livePromotionListFragment.l;
            if (interfaceC2346131Gls2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listService");
            } else {
                interfaceC2346131Gls = interfaceC2346131Gls2;
            }
            int iVV = livePromotionListFragment.vV();
            Object liveSettingValue2 = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_open_animator_duration", 300L);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue2, "getLiveSettingValue(...)");
            long jLongValue = ((Number) liveSettingValue2).longValue();
            Object liveSettingValue3 = EComABUtils.getLiveSettingValue("ec_live_list_panel_event_close_animator_duration", 200L);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue3, "getLiveSettingValue(...)");
            interfaceC2346131Gls.notifyPanelEventByLiveList(z, iVV, jLongValue, ((Number) liveSettingValue3).longValue(), zBooleanValue);
        }
    }

    @Override // X.C0OWG
    public final float[] SF(int i, float[] srcLoc) {
        Intrinsics.checkNotNullParameter(srcLoc, "srcLoc");
        float[] fArr = null;
        if (srcLoc.length != 2) {
            return null;
        }
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity;
        int height = 0;
        if (i != 0) {
            if (i == 1) {
                int[] iArr = new int[2];
                View view = getView();
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                }
                fArr = new float[2];
                fArr[0] = srcLoc[0] * f;
                int i2 = iArr[1];
                View view2 = getView();
                if (view2 != null) {
                    height = view2.getHeight();
                }
                fArr[1] = (i2 + height) - (srcLoc[1] * f);
            }
            return fArr;
        }
        return new float[]{srcLoc[0] * f, srcLoc[1] * f};
    }

    @Override // com.bytedance.android.ec.opt.prerender.PrerenderDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onViewCreated()");
        if (!this.A) {
            this.A = true;
            super.onViewCreated(view, bundle);
        }
        LivePromotionListViewModel livePromotionListViewModelXV = xV();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LivePromotionListParams livePromotionListParamsWV = wV();
        InterfaceC2346131Gls interfaceC2346131Gls = this.l;
        ViewGroup viewGroup = null;
        if (interfaceC2346131Gls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listService");
            interfaceC2346131Gls = null;
        }
        LiveRoomParams liveRoomParams = this.o;
        String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this));
        boolean z = this.x;
        AbstractC623910OSk abstractC623910OSk = this.v;
        C0OV6 c0ov6LIZLLL = this.r;
        if (c0ov6LIZLLL == null) {
            c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
        }
        livePromotionListViewModelXV.kl1(contextRequireContext, livePromotionListParamsWV, interfaceC2346131Gls, liveRoomParams, pageId, z, abstractC623910OSk, c0ov6LIZLLL);
        ILiveRoomInfo iLiveRoomInfo = this.p;
        if (iLiveRoomInfo != null) {
            C2330211G3c.LJ(xV(), new C2346311GmA(iLiveRoomInfo));
        }
        this.e.bind(LivePromotionListRootModule.class, null);
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup = viewGroup2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS41S0100000_3(this, 202));
    }

    @Override // X.C0OWG
    public final void IN(String component, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(component, "component");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LivePromotionListFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change ");
        sb.append(component);
        sb.append(" visibility to ");
        sb.append(z);
        sb.append(", needResetState=");
        sb.append(z2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        C2330211G3c.LIZLLL(xV(), new C2345211GkO(component, z, z2));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ECLogService.INSTANCE.tag("LivePromotionListFragment").i("fragment onCreateView()");
        ApmAgent.addPerfTag("e_commerce", "ec_live_promotion_list");
        HashMap map = new HashMap();
        map.put("e_commerce", "ec_live_promotion_list");
        Npth.addTags(map);
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ShoppingAsyncInflater shoppingAsyncInflater = companion.get(fragmentActivityRequireActivity);
        this.x = shoppingAsyncInflater.hasView(R.layout.__res_0x7f0d342a);
        View view = shoppingAsyncInflater.getView(R.layout.__res_0x7f0d342a, viewGroup, false);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) view;
        this.f = viewGroup2;
        ViewGroup viewGroup3 = null;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.u39);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._418_res_0x7f0ac917);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = vV();
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
            layoutParams.height = vV();
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClickable(true);
        QUIManager qUIManager = this.e;
        ViewGroup viewGroup4 = this.f;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            viewGroup3 = viewGroup4;
        }
        LivePromotionListRootModule livePromotionListRootModule = new LivePromotionListRootModule(this, viewGroup3);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init((QUIModule) livePromotionListRootModule, contextRequireContext, true);
        this.e.setFragment(this);
        return this.e.rootView();
    }
}
