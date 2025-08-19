package com.bytedance.android.shopping.store.hybrid;

import X.C0NS5;
import X.C0NSF;
import X.C0NSL;
import X.C0NVU;
import X.C0NXQ;
import X.C0NYQ;
import X.C363000E4x;
import X.C599400NWd;
import X.C599500NWn;
import X.C602430NdG;
import Y.AObjectS141S0100000_1;
import Y.AObjectS147S0100000_7;
import Y.AObjectS152S0100000_14;
import Y.ASListenerS1S0101000_14;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.store.monitor.ErrorCode;
import com.bytedance.android.ec.store.monitor.ErrorDomain;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.home.entity.StoreUITheme;
import com.bytedance.android.shopping.store.hybrid.entity.ComponentsWrapper;
import com.bytedance.android.shopping.store.hybrid.jsbcheck.StorePreviewPerfChecker;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECStoreHybridTabPresenter extends QFragmentPresenter implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int x = 0;
    public final StoreTabConfig a;
    public final ECStoreViewModel b;
    public C0NS5 c;
    public ViewGroup d;
    public List<? extends HashMap<String, Object>> e;
    public JSONArray f;
    public ComponentsWrapper g;
    public String h;
    public IECLiveHybridComponent i;
    public boolean j;
    public final float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7253m;
    public StorePreviewPerfChecker n;
    public final Lazy o;
    public final Lazy p;
    public final Function3<String, String, String, Unit> q;
    public final Lazy r;
    public final Map<String, BaseStatelessMethod<?, ?>> s;

    /* renamed from: t, reason: collision with root package name */
    public final C0NSF f7254t;
    public final PthreadTimer u;
    public final C0NSL v;
    public final AObjectS152S0100000_14 w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final LifecycleOwner LLJZIJLIL() {
        return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LLJZIJLIL().getLifecycle().removeObserver(this);
    }

    public final boolean LLJZ() {
        Integer containerType = this.a.getContainerType();
        if (containerType != null && containerType.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final void LLL() {
        IECLiveHybridComponent iECLiveHybridComponent = this.i;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("ecStorePagePatternChanged", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pagePattern", LLJL())));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.hybrid_tab_page_finish", this.f7254t);
        this.u.cancel();
        C0NS5 c0ns5 = this.c;
        if (c0ns5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0ns5 = null;
        }
        c0ns5.j.removeObserver(this.w);
    }

    public final String LLJL() {
        Integer value;
        ECStoreViewModel eCStoreViewModel = this.b;
        boolean z = false;
        if (eCStoreViewModel != null && eCStoreViewModel.i) {
            z = true;
        }
        if (!z || (value = eCStoreViewModel.k4.getValue()) == null || value.intValue() != 1) {
            return "full";
        }
        return "cropped";
    }

    public final void LLJLIL() {
        ViewGroup viewGroup = this.d;
        C0NS5 c0ns5 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup = null;
        }
        viewGroup.setVisibility(4);
        IECLiveHybridComponent iECLiveHybridComponent = this.i;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        ErrorDomain.CONTAINER.getCode();
        ErrorCode.ERROR_CODE_LOAD_SCHEMA.getCode();
        LLJLLL(null, null);
        C0NS5 c0ns52 = this.c;
        if (c0ns52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0ns5 = c0ns52;
        }
        c0ns5.h.setValue(LoadStatus.InitializeError);
    }

    public final void LLJLILLLLZIIL() {
        ViewGroup viewGroup = this.d;
        C0NS5 c0ns5 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup = null;
        }
        viewGroup.setVisibility(0);
        C0NS5 c0ns52 = this.c;
        if (c0ns52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0ns5 = c0ns52;
        }
        c0ns5.h.setValue(LoadStatus.InitializeSuccess);
    }

    public final Map<String, Object> LLLFFI() {
        JSONObject jSONObjectBlockJSONObject;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("components", GsonProtectorUtils.toJson(GsonHelper.get(), this.e));
        pairArr[1] = TuplesKt.to("metaInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) this.o.getValue()));
        pairArr[2] = TuplesKt.to("rawData", this.h);
        ComponentsWrapper componentsWrapper = this.g;
        if (componentsWrapper != null) {
            jSONObjectBlockJSONObject = componentsWrapper.blockJSONObject();
        } else {
            jSONObjectBlockJSONObject = null;
        }
        pairArr[3] = TuplesKt.to("block", jSONObjectBlockJSONObject);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LLJJL() {
        Integer numLJ;
        C602430NdG<Integer> c602430NdG;
        C602430NdG<Boolean> c602430NdG2;
        C602430NdG<Integer> c602430NdG3;
        Integer value;
        C602430NdG<C0NXQ> c602430NdG4;
        C0NXQ value2;
        C0NYQ c0nyq;
        View view = getQuery().find(R.id.g_g).view();
        ECStoreViewModel eCStoreViewModel = this.b;
        if (eCStoreViewModel != null && (c602430NdG4 = eCStoreViewModel.f7288m) != null && (value2 = c602430NdG4.getValue()) != null && (c0nyq = value2.LJII) != null) {
            numLJ = c0nyq.LJ();
        } else {
            numLJ = null;
        }
        if (this.a.getTabType() == TabEnum.BIGSALE_TAB.getType()) {
            int iOrdinal = StoreUITheme.OLD.ordinal();
            if (numLJ != null && numLJ.intValue() == iOrdinal) {
                ECStoreViewModel eCStoreViewModel2 = this.b;
                if (eCStoreViewModel2 != null && (c602430NdG3 = eCStoreViewModel2.y) != null && (value = c602430NdG3.getValue()) != null) {
                    int iIntValue = value.intValue();
                    view.setVisibility(0);
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iIntValue, 16777215 & iIntValue});
                    int i = C363000E4x.LIZ;
                    view.setBackground(gradientDrawable);
                } else {
                    ECStoreViewModel eCStoreViewModel3 = this.b;
                    if (eCStoreViewModel3 != null && (c602430NdG = eCStoreViewModel3.y) != null) {
                        c602430NdG.LIZIZ(LLJZIJLIL(), new AObjectS147S0100000_7(view, 148), false);
                    }
                }
                ECStoreViewModel eCStoreViewModel4 = this.b;
                if (eCStoreViewModel4 != null && (c602430NdG2 = eCStoreViewModel4.s4) != null) {
                    c602430NdG2.LIZIZ(LLJZIJLIL(), new AObjectS141S0100000_1(view, 9), false);
                    return;
                }
                return;
            }
        }
        view.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013f  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybrid.ECStoreHybridTabPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void LLLFF(int i, View view) {
        if (i <= 6 && (view instanceof ViewGroup)) {
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).addOnScrollListener(new ASListenerS1S0101000_14(this, 0));
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                LLLFF(i + 1, childAt);
            }
        }
    }

    public final void LLJLLL(JSONObject jSONObject, JSONObject jSONObject2) {
        C599400NWd c599400NWd;
        if (!this.j && this.b != null) {
            this.j = true;
            C0NS5 c0ns5 = this.c;
            if (c0ns5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0ns5 = null;
            }
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(c0ns5.Zk1().getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                ECStoreViewModel eCStoreViewModel = this.b;
                c599500NWnLIZ.LJJIJLIJ(eCStoreViewModel, this.a, eCStoreViewModel.f, jSONObject, jSONObject2, false);
            }
            ECStorePerfMonitor eCStorePerfMonitor = this.b.L4;
            if (eCStorePerfMonitor != null && (c599400NWd = eCStorePerfMonitor.LJIIJ) != null) {
                c599400NWd.LIZJ(100, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0NSF] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0NSL] */
    public ECStoreHybridTabPresenter(Fragment fragment, StoreTabConfig tabConfig, ECStoreViewModel eCStoreViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        this.a = tabConfig;
        this.b = eCStoreViewModel;
        this.k = 0.9f;
        this.f7253m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 441));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 443));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 442));
        this.q = new ALambdaS1001S0100000_14(this, 8);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 440));
        this.s = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecStoreRequestPagePattern", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.08Cf
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, org.json.JSONObject] */
            /* JADX WARN: Type inference failed for: r2v5 */
            /* JADX WARN: Type inference failed for: r2v6 */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final JSONObject invoke(JSONObject params, CallContext context) {
                ?? r2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pagePattern", this.a.LLJL()));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    if (mapMapOf != null) {
                        jSONObject.put("data", new JSONObject(mapMapOf));
                    }
                    Result.m1866constructorimpl(jSONObject);
                    r2 = jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.ecs91", "su", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    r2 = objCreateFailure;
                }
                if (Result.m1872isFailureimpl(r2)) {
                    return null;
                }
                return r2;
            }
        }));
        this.f7254t = new IECJsEventSubscriber() { // from class: X.0NSF
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.optBoolean("success")) {
                    this.LIZ.LLJLILLLLZIIL();
                }
            }
        };
        this.u = new PthreadTimer("ECStoreHybridTabPresenter");
        this.v = new TransmitTimerTask() { // from class: X.0NSL
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    C0NS5 c0ns5 = this.b.c;
                    C0NS5 c0ns52 = null;
                    if (c0ns5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c0ns5 = null;
                    }
                    if (c0ns5.h.getValue() == LoadStatus.Initialize) {
                        C0NS5 c0ns53 = this.b.c;
                        if (c0ns53 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            c0ns52 = c0ns53;
                        }
                        c0ns52.h.postValue(LoadStatus.InitializeSuccess);
                    }
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
        this.w = new AObjectS152S0100000_14(this, 215);
    }
}
