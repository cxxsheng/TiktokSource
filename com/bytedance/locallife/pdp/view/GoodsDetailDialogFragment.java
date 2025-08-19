package com.bytedance.locallife.pdp.view;

import X.AbstractC1914740zoj;
import X.C1488560ojL;
import X.C1511800pKp;
import X.C1511810pKq;
import X.C15OM;
import X.C16BM;
import X.C16M8;
import X.C16M9;
import X.C16MC;
import X.C16MD;
import X.C16ME;
import X.C16RG;
import X.C1911330zjE;
import X.C1914060znd;
import X.C1EB4;
import X.C207611165u;
import X.C305480BrT;
import X.C979500bUH;
import X.C980950bWc;
import X.DialogInterfaceOnCancelListenerC1334380kif;
import X.InterfaceC1361680lQh;
import X.InterfaceC1914010znY;
import Y.AObserverS259S0100000_29;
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
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.cube.api.model.PublishEventKt;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.DialogWithWindowVisibility;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class GoodsDetailDialogFragment extends DialogInterfaceOnCancelListenerC1334380kif implements InterfaceC1361680lQh<View>, C16ME {
    public final Lazy A;
    public final Lazy B;
    public int C;
    public int D;
    public int E;
    public CustomBottomBehavior<View> F;
    public long c;
    public int d;
    public boolean e;
    public Object f;
    public boolean g;
    public boolean h;
    public long j;
    public boolean k;
    public Uri l;

    /* renamed from: m, reason: collision with root package name */
    public String f8027m;
    public Map<String, String> n;
    public int o;
    public int p = this.o;
    public final TransmitHandler q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f8028t;
    public boolean u;
    public boolean v;
    public C16M9 w;
    public C16MC x;
    public InterfaceC1914010znY y;
    public C16RG z;

    @Override // X.InterfaceC1361680lQh
    public final void LL() {
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/pdp/view/GoodsDetailDialogFragment";
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GoodsDetailDialogFragment";
    }

    @Override // X.InterfaceC1361680lQh
    public final void resetBehavior() {
        this.F = null;
    }

    @Override // X.InterfaceC1361680lQh
    public final CustomBottomBehavior S0() {
        return this.F;
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1488560ojL.LIZ = false;
    }

    private final C16MD X2() {
        return (C16MD) this.A.getValue();
    }

    @Override // X.C16ME
    public final void LLIL() {
        CustomBottomBehavior<View> customBottomBehavior = this.F;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
        }
    }

    private final int getScreenHeight() {
        int i = getResources().getConfiguration().orientation;
        int iLIZIZ = C305480BrT.LIZIZ();
        int iLIZJ = C305480BrT.LIZJ();
        if (i == 2) {
            return Math.min(iLIZIZ, iLIZJ);
        }
        return Math.max(iLIZIZ, iLIZJ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        if (Intrinsics.areEqual(Boolean.TRUE, HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIJ())) {
            if (this.u) {
                this.v = true;
            }
            AV();
        }
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
        FragmentActivity activity = getActivity();
        DialogWithWindowVisibility mDialog = getMDialog();
        if (mDialog != null) {
            window = mDialog.getWindow();
        } else {
            window = null;
        }
        c16m8LJJLIIIJILLIZJL.LJI(activity, window);
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    public final void onStop() {
        Window window;
        super.onStop();
        C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
        FragmentActivity activity = getActivity();
        DialogWithWindowVisibility mDialog = getMDialog();
        if (mDialog != null) {
            window = mDialog.getWindow();
        } else {
            window = null;
        }
        c16m8LJJLIIIJILLIZJL.LJ(activity, window);
    }

    public final int uV() {
        C15OM value = X2().g.getValue();
        if (value == null) {
            return -1;
        }
        return value.LIZJ;
    }

    public final void wV() {
        int iHashCode;
        if (isAdded()) {
            dismissAllowingStateLoss();
        }
        C16BM c16bmLIZIZ = HostServiceUtilsKt.LIZIZ();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        c16bmLIZIZ.LJ(iHashCode, false);
    }

    public GoodsDetailDialogFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoodsDetailDialogFragment_<init>_handler");
        this.q = transmitHandler;
        this.s = true;
        this.f8028t = "";
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 85));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 84));
        this.C = -1;
    }

    public final void AV() {
        Object obj;
        final FrameLayout frameLayout;
        Map<String, String> map = this.n;
        View rootView = null;
        if (map != null) {
            obj = ((LinkedHashMap) map).get("enter_from");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, "livebroadcasting") && this.u && !this.h) {
            View view = getView();
            if (view != null) {
                rootView = view.getRootView();
            }
            if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
                this.q.post(new Runnable() { // from class: X.14Xa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                        if (c16m8LJJLIIIJILLIZJL != null) {
                            c16m8LJJLIIIJILLIZJL.LJIIL(frameLayout, this.a);
                        }
                    }
                });
            }
            this.u = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        String str;
        super.onResume();
        if (this.v) {
            this.v = false;
            zV();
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
    }

    public final void xV() {
        int screenHeight;
        this.E = (getScreenHeight() * this.d) / 100;
        C16MD c16mdX2 = X2();
        if (this.h) {
            screenHeight = 0;
        } else {
            screenHeight = getScreenHeight() - this.E;
        }
        c16mdX2.c = screenHeight;
        C16MD c16mdX22 = X2();
        int i = this.E;
        c16mdX22.d = i;
        CustomBottomBehavior<View> customBottomBehavior = this.F;
        if (customBottomBehavior != null) {
            customBottomBehavior.LJIJ(i, false);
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
        if (Intrinsics.areEqual(obj, "livebroadcasting") && !this.u && !this.h) {
            View view = getView();
            if (view != null) {
                rootView = view.getRootView();
            }
            if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
                this.q.post(new Runnable() { // from class: X.14XZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        HostServiceUtilsKt.LJJLIIIJILLIZJL().LIZ(this.a, frameLayout, new HashMap<>());
                    }
                });
            }
            this.u = true;
        }
    }

    @Override // X.InterfaceC1361680lQh
    public final CustomBottomBehavior LLIIJLIL() throws JSONException {
        CustomBottomBehavior<View> customBottomBehaviorLIZ;
        CustomBottomBehavior<View> customBottomBehavior = this.F;
        if (customBottomBehavior != null) {
            return customBottomBehavior;
        }
        Context context = getContext();
        if (context == null) {
            return null;
        }
        if (this.g) {
            C1911330zjE c1911330zjE = new C1911330zjE(context);
            c1911330zjE.LIZJ = false;
            c1911330zjE.LJFF = true;
            c1911330zjE.LIZLLL = false;
            customBottomBehaviorLIZ = c1911330zjE.LIZ();
        } else {
            C1911330zjE c1911330zjE2 = new C1911330zjE(context);
            c1911330zjE2.LIZIZ = this.s;
            c1911330zjE2.LIZJ = true;
            c1911330zjE2.LJFF = false;
            c1911330zjE2.LIZLLL = true;
            customBottomBehaviorLIZ = c1911330zjE2.LIZ();
        }
        customBottomBehaviorLIZ.f7986Y = true;
        this.F = customBottomBehaviorLIZ;
        customBottomBehaviorLIZ.LJIIZILJ(0);
        customBottomBehaviorLIZ.k = 0;
        vV(customBottomBehaviorLIZ.c);
        customBottomBehaviorLIZ.setState(4);
        xV();
        customBottomBehaviorLIZ.LJFF(new C1EB4() { // from class: X.16M6
            @Override // X.C1EB4
            public final void LIZ(int i) {
            }

            @Override // X.C1EB4
            public final void LIZIZ(int i) {
            }

            @Override // X.C1EB4
            public final void LJFF() {
            }

            @Override // X.C1EB4
            public final void LJI() {
            }

            @Override // X.C1EB4
            public final void LJ(int i, View bottomSheet) throws JSONException {
                DitoFragment fragment;
                String traceSessionId;
                MutableLiveData mutableLiveDataLJJJJZI;
                C1915930zqe<Integer> c1915930zqeLJJJJ;
                DitoFragment fragment2;
                RoundFrameLayout roundFrameLayoutAW;
                Integer numValueOf;
                C16M9 c16m9;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                GoodsDetailDialogFragment goodsDetailDialogFragment = this.LIZ;
                if (goodsDetailDialogFragment.C == -1) {
                    if (goodsDetailDialogFragment.h) {
                        goodsDetailDialogFragment.D = i;
                        goodsDetailDialogFragment.C = 0;
                    } else {
                        goodsDetailDialogFragment.C = i;
                    }
                }
                if (goodsDetailDialogFragment.h) {
                    i -= goodsDetailDialogFragment.D;
                }
                if (i == 0) {
                    goodsDetailDialogFragment.zV();
                } else {
                    goodsDetailDialogFragment.AV();
                }
                C16RG c16rg = this.LIZ.z;
                DitoFragment fragment3 = null;
                if (c16rg != null && (fragment2 = c16rg.getFragment()) != null && (roundFrameLayoutAW = fragment2.aW()) != null && (numValueOf = Integer.valueOf(roundFrameLayoutAW.getHeight())) != null && (c16m9 = this.LIZ.w) != null) {
                    c16m9.LIZ(numValueOf.intValue() - i, this.LIZ.E);
                }
                C979500bUH c979500bUH = (C979500bUH) this.LIZ.B.getValue();
                C16RG c16rg2 = this.LIZ.z;
                if (c16rg2 != null) {
                    fragment = c16rg2.getFragment();
                } else {
                    fragment = null;
                }
                DitoDataCenter ditoDataCenterYk1 = c979500bUH.Yk1(fragment);
                if (ditoDataCenterYk1 != null && (c1915930zqeLJJJJ = ditoDataCenterYk1.LJJJJ()) != null) {
                    c1915930zqeLJJJJ.setValue(Integer.valueOf(i));
                }
                JSONObject jSONObject = new JSONObject();
                GoodsDetailDialogFragment goodsDetailDialogFragment2 = this.LIZ;
                jSONObject.put("origin_distance_to_top", goodsDetailDialogFragment2.C);
                jSONObject.put("current_distance_to_top", i);
                jSONObject.put("origin_height", goodsDetailDialogFragment2.E);
                C16RG c16rg3 = goodsDetailDialogFragment2.z;
                if (c16rg3 != null) {
                    traceSessionId = c16rg3.getTraceSessionId();
                } else {
                    traceSessionId = null;
                }
                jSONObject.put("trace_session_id", traceSessionId);
                C979500bUH c979500bUH2 = (C979500bUH) this.LIZ.B.getValue();
                C16RG c16rg4 = this.LIZ.z;
                if (c16rg4 != null) {
                    fragment3 = c16rg4.getFragment();
                }
                DitoDataCenter ditoDataCenterYk12 = c979500bUH2.Yk1(fragment3);
                if (ditoDataCenterYk12 != null && (mutableLiveDataLJJJJZI = ditoDataCenterYk12.LJJJJZI(1, "dialog_top_event")) != null) {
                    mutableLiveDataLJJJJZI.setValue(jSONObject);
                }
                C207611165u.LIZ(new C1906300zb7(jSONObject));
            }

            @Override // X.C1EB4
            public final void LJII(View bottomSheet, int i) throws JSONException {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                GoodsDetailDialogFragment goodsDetailDialogFragment = this.LIZ;
                goodsDetailDialogFragment.o = i;
                Window window = null;
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6 || i == 7) {
                            C16M9 c16m9 = goodsDetailDialogFragment.w;
                            if (c16m9 != null) {
                                c16m9.LIZJ();
                            }
                            this.LIZ.p = i;
                            C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                            if (c16m8LJJLIIIJILLIZJL != null) {
                                c16m8LJJLIIIJILLIZJL.LIZJ(2);
                            }
                            C16M8 c16m8LJJLIIIJILLIZJL2 = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                            FragmentActivity activity = this.LIZ.getActivity();
                            DialogWithWindowVisibility mDialog = this.LIZ.getMDialog();
                            if (mDialog != null) {
                                window = mDialog.getWindow();
                            }
                            c16m8LJJLIIIJILLIZJL2.LIZLLL(activity, window);
                        }
                    } else if (!TextUtils.isEmpty(goodsDetailDialogFragment.f8028t)) {
                        return;
                    } else {
                        this.LIZ.wV();
                    }
                } else {
                    C16M9 c16m92 = goodsDetailDialogFragment.w;
                    if (c16m92 != null) {
                        c16m92.LIZIZ();
                    }
                    this.LIZ.p = i;
                    C16M8 c16m8LJJLIIIJILLIZJL3 = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                    if (c16m8LJJLIIIJILLIZJL3 != null) {
                        c16m8LJJLIIIJILLIZJL3.LIZJ(3);
                    }
                    C16M8 c16m8LJJLIIIJILLIZJL4 = HostServiceUtilsKt.LJJLIIIJILLIZJL();
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    DialogWithWindowVisibility mDialog2 = this.LIZ.getMDialog();
                    if (mDialog2 != null) {
                        window = mDialog2.getWindow();
                    }
                    c16m8LJJLIIIJILLIZJL4.LJIIIIZZ(activity2, window);
                }
                this.LIZ.vV(i);
            }
        });
        customBottomBehaviorLIZ.f = new AbstractC1914740zoj() { // from class: X.16M5
            @Override // X.AbstractC1914740zoj
            public final void LIZ(Function0<Unit> closeFunc) {
                C16RG c16rg;
                Boolean boolLJIJJLI;
                Intrinsics.checkNotNullParameter(closeFunc, "closeFunc");
                if (HostServiceUtilsKt.LIZIZ().LJJIL(closeFunc)) {
                    return;
                }
                C16PI c16pi = C16PK.LIZ;
                if ((c16pi == null || (boolLJIJJLI = c16pi.LJIJJLI()) == null || boolLJIJJLI.booleanValue()) && (c16rg = this.LIZ.z) != null && true == c16rg.mc()) {
                    return;
                }
                closeFunc.invoke();
            }
        };
        return customBottomBehaviorLIZ;
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    public final void onDestroy() {
        String str;
        String localClassName;
        String localClassName2;
        C16MC c16mc;
        super.onDestroy();
        Map<String, String> map = this.n;
        if (map != null) {
            str = (String) ((LinkedHashMap) map).get("enter_from_flag");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "trade_anchor") && (c16mc = this.x) != null) {
            c16mc.onClose();
        }
        C16M9 c16m9 = this.w;
        if (c16m9 != null) {
            c16m9.onDestroy();
        }
        C207611165u.LIZJ(this);
        if (this.p == 4) {
            C16M8 c16m8LJJLIIIJILLIZJL = HostServiceUtilsKt.LJJLIIIJILLIZJL();
            if (c16m8LJJLIIIJILLIZJL != null) {
                c16m8LJJLIIIJILLIZJL.LIZJ(4);
            }
        } else {
            C16M8 c16m8LJJLIIIJILLIZJL2 = HostServiceUtilsKt.LJJLIIIJILLIZJL();
            if (c16m8LJJLIIIJILLIZJL2 != null) {
                c16m8LJJLIIIJILLIZJL2.LIZJ(5);
            }
        }
        if (this.k) {
            HostServiceUtilsKt.LJJIJL().N6(this.j, false);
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
        C207611165u.LIZ(new C980950bWc(localClassName, goodsDialogState));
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
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveCloseLiveAdLandingPageEvent(C1914060znd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CustomBottomBehavior<View> customBottomBehavior = this.F;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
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
            C16RG c16rg = this.z;
            if (c16rg != null) {
                traceSessionId = c16rg.getTraceSessionId();
            }
            if (Intrinsics.areEqual(string, traceSessionId) && (customBottomBehavior = this.F) != null) {
                customBottomBehavior.setState(6);
            }
        }
    }

    public final void vV(int i) throws JSONException {
        MutableLiveData mutableLiveDataLJJJJZI;
        C979500bUH c979500bUH = (C979500bUH) this.B.getValue();
        C16RG c16rg = this.z;
        DitoFragment fragment = null;
        if (c16rg != null) {
            fragment = c16rg.getFragment();
        }
        DitoDataCenter ditoDataCenterYk1 = c979500bUH.Yk1(fragment);
        if (ditoDataCenterYk1 != null && (mutableLiveDataLJJJJZI = ditoDataCenterYk1.LJJJJZI(1, "dialog_state_event")) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", i);
            mutableLiveDataLJJJJZI.setValue(jSONObject);
        }
    }

    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ActivityResultCaller activityResultCaller = (DitoFragment) getChildFragmentManager().findFragmentByTag("com.bytedance.locallife.pdp.GoodsDetailPage");
        if (activityResultCaller instanceof C16RG) {
            this.z = (C16RG) activityResultCaller;
        }
        if (this.z == null) {
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentLIZ = C1511800pKp.LIZ(new C1511810pKq(this.c, false, this.h, this.l, this, this, this, this.f8027m, null, 256));
            this.z = goodsDetailBizContainerFragmentLIZ;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.tzy, goodsDetailBizContainerFragmentLIZ, "com.bytedance.locallife.pdp.GoodsDetailPage");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        X2().a.observe(this, new AObserverS259S0100000_29(this, 17));
        X2().b = this.l;
        X2().e.observe(this, new AObserverS259S0100000_29(this, 18));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165  */
    @Override // X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d1e, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            C16M9 c16m9 = this.w;
            if ((c16m9 != null && c16m9.LIZLLL()) || this.r) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
