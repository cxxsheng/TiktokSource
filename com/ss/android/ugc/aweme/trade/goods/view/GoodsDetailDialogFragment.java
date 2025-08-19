package com.ss.android.ugc.aweme.trade.goods.view;

import X.AbstractC20802616Lt;
import X.C1001580c3t;
import X.C1488560ojL;
import X.C1511830pKs;
import X.C1511840pKt;
import X.C1511860pKv;
import X.C16BC;
import X.C16Q2;
import X.C16RH;
import X.C1911340zjF;
import X.C1914060znd;
import X.C1EBG;
import X.C20783316Ei;
import X.C20802816Lv;
import X.C2401111IsM;
import X.C513240Jxn;
import X.C979510bUI;
import X.C980950bWc;
import X.DialogInterfaceOnCancelListenerC1334350kic;
import X.InterfaceC1178070geY;
import X.InterfaceC1618660s7B;
import X.InterfaceC1914010znY;
import X.InterfaceC1917900ztp;
import X.InterfaceC20802716Lu;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.core.DialogWithWindowVisibility;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsDetailDialogFragment extends DialogInterfaceOnCancelListenerC1334350kic implements InterfaceC1618660s7B, IVideoFloatManager.AutoFloatEnable, C16Q2<View>, InterfaceC20802716Lu {
    public static final /* synthetic */ int F = 0;
    public int A;
    public int B;
    public int C;
    public CustomBottomBehavior<View> D;
    public InterfaceC1178070geY E;
    public long c;
    public int d;
    public boolean e;
    public VideoItemParams f;
    public boolean g;
    public boolean h;
    public long j;
    public boolean k;
    public Uri l;

    /* renamed from: m, reason: collision with root package name */
    public String f13643m;
    public Map<String, String> n;
    public int o;
    public int p = this.o;
    public final TransmitHandler q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13644t;
    public boolean u;
    public C20783316Ei v;
    public InterfaceC1914010znY w;
    public C16RH x;
    public final Lazy y;
    public final Lazy z;

    static {
        new C1511860pKv();
    }

    @Override // X.C16Q2
    public final void LL() {
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/trade/goods/view/GoodsDetailDialogFragment";
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GoodsDetailDialogFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // X.C16Q2
    public final void resetBehavior() {
        this.D = null;
    }

    @Override // X.InterfaceC20802716Lu
    public final void LLIL() {
        dismissPage();
    }

    @Override // X.C16Q2
    public final CustomBottomBehavior S0() {
        return this.D;
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1488560ojL.LIZ = false;
    }

    public final C20802816Lv X2() {
        return (C20802816Lv) this.y.getValue();
    }

    @Override // X.InterfaceC1618660s7B
    public final void dismissPage() {
        CustomBottomBehavior<View> customBottomBehavior = this.D;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
        CustomBottomBehavior<View> customBottomBehavior = this.D;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        String name = GoodsDetailDialogFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final void vV() {
        int iHashCode;
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
        PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
        PhotoScaleScene photoScaleScene = PhotoScaleScene.POI;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        photosScaleService.LJ(false, photoScaleScene, iHashCode);
    }

    public GoodsDetailDialogFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoodsDetailDialogFragment_<init>_handler");
        this.q = transmitHandler;
        this.s = true;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 606));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 362));
        this.A = -1;
    }

    public final int getScreenHeight() {
        int i = getResources().getConfiguration().orientation;
        ScreenUtil screenUtil = ScreenUtil.INSTANCE;
        int screenHeight = screenUtil.getScreenHeight();
        int screenWidth = screenUtil.getScreenWidth();
        if (i == 2) {
            return Math.min(screenHeight, screenWidth);
        }
        return Math.max(screenHeight, screenWidth);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        Boolean boolValueOf;
        super.onPause();
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            boolValueOf = Boolean.valueOf(iLiveVideoFloatWindowService.isFloatWindowShowing());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(Boolean.TRUE, boolValueOf)) {
            if (this.f13644t) {
                this.u = true;
            }
            zV();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        String str;
        super.onResume();
        if (this.u) {
            this.u = false;
            xV();
        }
        Map<String, String> map = this.n;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("enter_from_flag");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "trade_anchor")) {
            C1488560ojL.LIZ = true;
        }
        InterfaceC1178070geY interfaceC1178070geY = this.E;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onResume();
        }
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    public final void onStart() {
        ILiveLocalLifeService iLiveLocalLifeService;
        Window window;
        super.onStart();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            FragmentActivity activity = getActivity();
            DialogWithWindowVisibility mDialog = getMDialog();
            if (mDialog != null) {
                window = mDialog.getWindow();
            } else {
                window = null;
            }
            iLiveLocalLifeService.attachWindow(activity, "com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment", window, null);
        }
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    public final void onStop() {
        ILiveLocalLifeService iLiveLocalLifeService;
        Window window;
        super.onStop();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            FragmentActivity activity = getActivity();
            DialogWithWindowVisibility mDialog = getMDialog();
            if (mDialog != null) {
                window = mDialog.getWindow();
            } else {
                window = null;
            }
            iLiveLocalLifeService.detachWindow(activity, "com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment", window);
        }
    }

    public final void wV() {
        int screenHeight;
        this.C = (getScreenHeight() * this.d) / 100;
        C20802816Lv c20802816LvX2 = X2();
        if (this.h) {
            screenHeight = 0;
        } else {
            screenHeight = getScreenHeight() - this.C;
        }
        c20802816LvX2.c = screenHeight;
        C20802816Lv c20802816LvX22 = X2();
        int i = this.C;
        c20802816LvX22.d = i;
        CustomBottomBehavior<View> customBottomBehavior = this.D;
        if (customBottomBehavior != null) {
            customBottomBehavior.LJIIZILJ(i, false);
        }
    }

    public final void xV() {
        Object obj;
        final FrameLayout frameLayout;
        Map<String, String> map = this.n;
        View rootView = null;
        if (map != null) {
            obj = ((LinkedHashMap) map).get("enter_from");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "livebroadcasting") && !this.f13644t && !this.h) {
            View view = getView();
            if (view != null) {
                rootView = view.getRootView();
            }
            if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
                this.q.post(new Runnable() { // from class: X.0ajx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FloatWindowHelper.LJFF(this.a, frameLayout, new InnerContextEntity.InnerFloatExtra());
                    }
                });
            }
            this.f13644t = true;
        }
    }

    public final void zV() {
        Object obj;
        final FrameLayout frameLayout;
        Map<String, String> map = this.n;
        View rootView = null;
        if (map != null) {
            obj = ((LinkedHashMap) map).get("enter_from");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "livebroadcasting") && this.f13644t && !this.h) {
            View view = getView();
            if (view != null) {
                rootView = view.getRootView();
            }
            if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
                this.q.post(new Runnable() { // from class: X.0ajw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GoodsDetailDialogFragment fragment = this.a;
                        FrameLayout rootView2 = frameLayout;
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Intrinsics.checkNotNullParameter(rootView2, "rootView");
                        if (FloatWindowHelper.LIZIZ()) {
                            ((ILiveVideoFloatWindowService) ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class)).hideFloatWindow(fragment, rootView2);
                        }
                    }
                });
            }
            this.f13644t = false;
        }
    }

    @Override // X.C16Q2
    public final CustomBottomBehavior LLIIJLIL() throws JSONException {
        CustomBottomBehavior<View> customBottomBehaviorLIZ;
        CustomBottomBehavior<View> customBottomBehavior = this.D;
        if (customBottomBehavior != null) {
            return customBottomBehavior;
        }
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (this.g) {
            C1911340zjF c1911340zjF = new C1911340zjF(context);
            c1911340zjF.LIZJ = false;
            c1911340zjF.LJFF = true;
            c1911340zjF.LIZLLL = false;
            customBottomBehaviorLIZ = c1911340zjF.LIZ();
        } else {
            C1911340zjF c1911340zjF2 = new C1911340zjF(context);
            c1911340zjF2.LIZIZ = this.s;
            c1911340zjF2.LIZJ = true;
            c1911340zjF2.LJFF = false;
            c1911340zjF2.LIZLLL = true;
            customBottomBehaviorLIZ = c1911340zjF2.LIZ();
        }
        customBottomBehaviorLIZ.T = true;
        this.D = customBottomBehaviorLIZ;
        customBottomBehaviorLIZ.LJIILLIIL(0);
        customBottomBehaviorLIZ.k = 0;
        uV(customBottomBehaviorLIZ.c);
        customBottomBehaviorLIZ.setState(4);
        wV();
        customBottomBehaviorLIZ.LJFF(new C1EBG() { // from class: X.16Lp
            @Override // X.C1EBG
            public final void LIZ(int i) {
            }

            @Override // X.C1EBG
            public final void LIZIZ(int i) {
            }

            @Override // X.C1EBG
            public final void LJFF() {
            }

            @Override // X.C1EBG
            public final void LJ() {
                int i;
                TriggerCloseHalfType triggerCloseHalfType;
                GoodsDetailDialogFragment goodsDetailDialogFragment = this.LIZ;
                if (goodsDetailDialogFragment.E != null) {
                    C15ON value = goodsDetailDialogFragment.X2().g.getValue();
                    if (value == null) {
                        i = -1;
                    } else {
                        i = value.LIZJ;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    triggerCloseHalfType = TriggerCloseHalfType.OTHER_NORMAL;
                                } else {
                                    triggerCloseHalfType = TriggerCloseHalfType.CLICK_BACK;
                                }
                            } else {
                                triggerCloseHalfType = TriggerCloseHalfType.CLICK_MASK;
                            }
                        } else {
                            triggerCloseHalfType = TriggerCloseHalfType.KEY_BACK;
                        }
                    } else {
                        triggerCloseHalfType = TriggerCloseHalfType.CLICK_CLOSE;
                    }
                    GoodsDetailDialogFragment goodsDetailDialogFragment2 = this.LIZ;
                    InterfaceC1178070geY interfaceC1178070geY = goodsDetailDialogFragment2.E;
                    if (interfaceC1178070geY != null) {
                        interfaceC1178070geY.LIZJ(triggerCloseHalfType, C16GN.LJFF(goodsDetailDialogFragment2.o));
                    }
                }
            }

            @Override // X.C1EBG
            public final void LIZLLL(int i, View bottomSheet) throws JSONException {
                Integer numValueOf;
                DitoFragment fragment;
                String traceSessionId;
                C1915920zqd<Integer> c1915920zqdLJJJIL;
                C20783316Ei c20783316Ei;
                InterfaceC1914010znY interfaceC1914010znY;
                DitoFragment fragment2;
                RoundFrameLayout roundFrameLayoutYV;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                GoodsDetailDialogFragment goodsDetailDialogFragment = this.LIZ;
                boolean z = false;
                if (goodsDetailDialogFragment.A == -1) {
                    if (goodsDetailDialogFragment.h) {
                        goodsDetailDialogFragment.B = i;
                        goodsDetailDialogFragment.A = 0;
                    } else {
                        goodsDetailDialogFragment.A = i;
                    }
                }
                if (goodsDetailDialogFragment.h) {
                    i -= goodsDetailDialogFragment.B;
                }
                if (i == 0) {
                    goodsDetailDialogFragment.xV();
                } else {
                    goodsDetailDialogFragment.zV();
                }
                C16RH c16rh = this.LIZ.x;
                DitoFragment fragment3 = null;
                if (c16rh != null && (fragment2 = c16rh.getFragment()) != null && (roundFrameLayoutYV = fragment2.YV()) != null) {
                    numValueOf = Integer.valueOf(roundFrameLayoutYV.getHeight());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null && (c20783316Ei = this.LIZ.v) != null) {
                    float fIntValue = numValueOf.intValue() - i;
                    float f = this.LIZ.C;
                    if (fIntValue > f) {
                        z = true;
                    }
                    c20783316Ei.LJFF = z;
                    if (c20783316Ei.LIZ && (interfaceC1914010znY = c20783316Ei.LIZJ) != null) {
                        interfaceC1914010znY.onShowHeightChange(RangesKt___RangesKt.coerceAtMost(fIntValue, f), f);
                    }
                }
                C979510bUI c979510bUI = (C979510bUI) this.LIZ.z.getValue();
                C16RH c16rh2 = this.LIZ.x;
                if (c16rh2 != null) {
                    fragment = c16rh2.getFragment();
                } else {
                    fragment = null;
                }
                DitoDataCenter ditoDataCenterYk1 = c979510bUI.Yk1(fragment);
                if (ditoDataCenterYk1 != null && (c1915920zqdLJJJIL = ditoDataCenterYk1.LJJJIL()) != null) {
                    c1915920zqdLJJJIL.setValue(Integer.valueOf(i));
                }
                JSONObject jSONObject = new JSONObject();
                GoodsDetailDialogFragment goodsDetailDialogFragment2 = this.LIZ;
                jSONObject.put("origin_distance_to_top", goodsDetailDialogFragment2.A);
                jSONObject.put("current_distance_to_top", i);
                jSONObject.put("origin_height", goodsDetailDialogFragment2.C);
                C16RH c16rh3 = goodsDetailDialogFragment2.x;
                if (c16rh3 != null) {
                    traceSessionId = c16rh3.getTraceSessionId();
                } else {
                    traceSessionId = null;
                }
                jSONObject.put("trace_session_id", traceSessionId);
                C979510bUI c979510bUI2 = (C979510bUI) this.LIZ.z.getValue();
                C16RH c16rh4 = this.LIZ.x;
                if (c16rh4 != null) {
                    fragment3 = c16rh4.getFragment();
                }
                DitoDataCenter ditoDataCenterYk12 = c979510bUI2.Yk1(fragment3);
                if (ditoDataCenterYk12 != null) {
                    ditoDataCenterYk12.LJJJJZ(1, "dialog_top_event").setValue(jSONObject);
                }
                EventBusWrapper.post(new C1906300zb7(jSONObject));
            }

            @Override // X.C1EBG
            public final void LJI(View bottomSheet, int i) throws JSONException {
                ILiveLocalLifeService iLiveLocalLifeService;
                ILiveLocalLifeService iLiveLocalLifeService2;
                C16BC c16bc;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                GoodsDetailDialogFragment goodsDetailDialogFragment = this.LIZ;
                goodsDetailDialogFragment.o = i;
                Window window = null;
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6 || i == 7) {
                            InterfaceC1178070geY interfaceC1178070geY = goodsDetailDialogFragment.E;
                            if (interfaceC1178070geY != null) {
                                interfaceC1178070geY.LIZLLL();
                            }
                            C20783316Ei c20783316Ei = this.LIZ.v;
                            if (c20783316Ei != null && (c16bc = c20783316Ei.LIZLLL) != null) {
                                c16bc.LIZIZ();
                            }
                            this.LIZ.p = i;
                            PoiLiveServiceDelegate.LJIL().LJIJJ(2);
                            ILiveService liveService = TTLiveService.getLiveService();
                            if (liveService != null && (iLiveLocalLifeService2 = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                                FragmentActivity activity = this.LIZ.getActivity();
                                DialogWithWindowVisibility mDialog = this.LIZ.getMDialog();
                                if (mDialog != null) {
                                    window = mDialog.getWindow();
                                }
                                iLiveLocalLifeService2.toFullScreen(activity, "com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment", window);
                            }
                        }
                    } else if (goodsDetailDialogFragment.E != null) {
                        return;
                    } else {
                        goodsDetailDialogFragment.vV();
                    }
                } else {
                    C20783316Ei c20783316Ei2 = goodsDetailDialogFragment.v;
                    if (c20783316Ei2 != null && c20783316Ei2.LIZIZ) {
                        if (c20783316Ei2.LJ) {
                            C16BC c16bc2 = c20783316Ei2.LIZLLL;
                            if (c16bc2 != null) {
                                c16bc2.LIZJ();
                            }
                        } else {
                            C16BC c16bc3 = c20783316Ei2.LIZLLL;
                            if (c16bc3 != null) {
                                c16bc3.LIZIZ();
                            }
                        }
                    }
                    this.LIZ.p = i;
                    PoiLiveServiceDelegate.LJIL().LJIJJ(3);
                    ILiveService liveService2 = TTLiveService.getLiveService();
                    if (liveService2 != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService2.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                        FragmentActivity activity2 = this.LIZ.getActivity();
                        DialogWithWindowVisibility mDialog2 = this.LIZ.getMDialog();
                        if (mDialog2 != null) {
                            window = mDialog2.getWindow();
                        }
                        iLiveLocalLifeService.toHalfScreen(activity2, "com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment", window);
                    }
                }
                this.LIZ.uV(i);
            }
        });
        customBottomBehaviorLIZ.f = new AbstractC20802616Lt() { // from class: X.16Ls
            @Override // X.AbstractC20802616Lt
            public final void LIZ(Function0<Unit> closeFunc) {
                Intrinsics.checkNotNullParameter(closeFunc, "closeFunc");
                if (PhotosScaleService.INSTANCE.LJI(PhotoScaleScene.POI, closeFunc)) {
                    return;
                }
                closeFunc.invoke();
            }
        };
        return customBottomBehaviorLIZ;
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        String localClassName;
        String localClassName2;
        super.onDestroy();
        Map<String, String> map = this.n;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("enter_from_flag");
        } else {
            str = null;
        }
        TextUtils.equals(str, "trade_anchor");
        C20783316Ei c20783316Ei = this.v;
        if (c20783316Ei != null) {
            if (c20783316Ei.LJ) {
                C16BC c16bc = c20783316Ei.LIZLLL;
                if (c16bc != null) {
                    c16bc.LIZJ();
                }
            } else {
                C16BC c16bc2 = c20783316Ei.LIZLLL;
                if (c16bc2 != null) {
                    c16bc2.LIZIZ();
                }
            }
        }
        EventBusWrapper.unregister(this);
        if (this.p == 4) {
            PoiLiveServiceDelegate.LJIL().LJIJJ(4);
        } else {
            PoiLiveServiceDelegate.LJIL().LJIJJ(5);
        }
        if (this.k) {
            C2401111IsM.LIZIZ.LJJJLIIL(this.j, false, false);
        }
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.j51(NearbyHalfType.GOODS_HALF);
        }
        FragmentActivity activity = getActivity();
        String str2 = "";
        if (activity == null || (localClassName = activity.getLocalClassName()) == null) {
            localClassName = "";
        }
        GoodsDialogState goodsDialogState = GoodsDialogState.CLOSE;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("extra_json_str", "");
        }
        EventBusWrapper.post(new C980950bWc(localClassName, goodsDialogState));
        Event event = new Event("event_live_maybe_exit_to_preview", System.currentTimeMillis(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "open_goods_detail");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (localClassName2 = activity2.getLocalClassName()) != null) {
            str2 = localClassName2;
        }
        linkedHashMap.put("special_params", str2);
        event.setMapParams(linkedHashMap);
        EventCenter.enqueueEvent(event);
        InterfaceC1178070geY interfaceC1178070geY = this.E;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onClose();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveCloseLiveAdLandingPageEvent(C1914060znd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        dismissPage();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveOnEnterGrouponTabEvent(C1001580c3t event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1178070geY interfaceC1178070geY = this.E;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.LJFF();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) {
        String string;
        CustomBottomBehavior<View> customBottomBehavior;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.name(), "expand_goods_detail")) {
            Map<String, Object> mapParams = event.params();
            String traceSessionId = null;
            if (mapParams != null) {
                string = PublishEventKt.getString(mapParams, "trace_session_id");
            } else {
                string = null;
            }
            C16RH c16rh = this.x;
            if (c16rh != null) {
                traceSessionId = c16rh.getTraceSessionId();
            }
            if (Intrinsics.areEqual(string, traceSessionId) && (customBottomBehavior = this.D) != null) {
                customBottomBehavior.setState(6);
            }
        }
    }

    public final void uV(int i) throws JSONException {
        DitoFragment fragment;
        C979510bUI c979510bUI = (C979510bUI) this.z.getValue();
        C16RH c16rh = this.x;
        if (c16rh != null) {
            fragment = c16rh.getFragment();
        } else {
            fragment = null;
        }
        DitoDataCenter ditoDataCenterYk1 = c979510bUI.Yk1(fragment);
        if (ditoDataCenterYk1 != null) {
            MutableLiveData mutableLiveDataLJJJJZ = ditoDataCenterYk1.LJJJJZ(1, "dialog_state_event");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", i);
            mutableLiveDataLJJJJZ.setValue(jSONObject);
        }
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ActivityResultCaller activityResultCaller = (DitoFragment) getChildFragmentManager().findFragmentByTag("com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailPage");
        if (activityResultCaller instanceof C16RH) {
            this.x = (C16RH) activityResultCaller;
        }
        if (this.x == null) {
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentLIZ = C1511840pKt.LIZ(new C1511830pKs(this.c, false, this.h, this.l, this, this, this, this.f13643m, 256));
            this.x = goodsDetailBizContainerFragmentLIZ;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.tzy, goodsDetailBizContainerFragmentLIZ, "com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailPage");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        X2().a.observe(this, new C513240Jxn(new ALambdaS926S0100000_42(this, 524)));
        X2().b = this.l;
        X2().e.observe(this, new C513240Jxn(new ALambdaS926S0100000_42(this, 523)));
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a5  */
    @Override // X.DialogInterfaceOnCancelListenerC1334350kic, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1178070geY interfaceC1178070geY = this.E;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.LIZ();
        }
    }

    @Override // X.InterfaceC1618660s7B
    public final void show(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            show(supportFragmentManager, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        InterfaceC1178070geY interfaceC1178070geY = this.E;
        if (interfaceC1178070geY != null) {
            interfaceC1178070geY.onCreated();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28e1, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            C20783316Ei c20783316Ei = this.v;
            if ((c20783316Ei != null && c20783316Ei.LIZ) || this.r) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
