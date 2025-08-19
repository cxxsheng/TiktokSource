package com.bytedance.android.shopping.buynow.container;

import X.C0E6D;
import X.C337620D5h;
import X.C349920Dgx;
import X.C350080DhD;
import X.C350250DhU;
import X.C350410Dhk;
import X.C350460Dhp;
import X.C350500Dht;
import X.C351390DjK;
import X.C352350Dks;
import X.C352380Dkv;
import X.C352390Dkw;
import X.C352400Dkx;
import X.C352440Dl1;
import X.C352480Dl5;
import X.C352510Dl8;
import X.C352520Dl9;
import X.C352570DlE;
import X.C352740DlV;
import X.C352750DlW;
import X.C352840Dlf;
import X.C353390DmY;
import X.C353740Dn7;
import X.C355360Dpj;
import X.C358600Dux;
import X.C507801rd;
import X.InterfaceC291580BOf;
import X.InterfaceC351540DjZ;
import X.InterfaceC352450Dl2;
import X.InterfaceC357660DtR;
import X.InterfaceC363200E5r;
import X.InterpolatorC352610DlI;
import Y.AActionS408S0200000_7;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.buynow.BuyNowBizCode;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.jedi.ReflectViewModelFactory;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.buynow.components.SkeletonMode;
import com.bytedance.android.shopping.buynow.controller.BuyNowElevatorGuideController;
import com.bytedance.android.shopping.buynow.controller.CheckPayStatusController;
import com.bytedance.android.shopping.buynow.data.model.BuyNowPayType;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowApi;
import com.bytedance.android.shopping.buynow.data.remote.ContinuePayApi;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowFirstScreenNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.ultimate.data.remote.UltimateBuyNowApi;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyNowFragment extends Fragment implements JediView, ViewModelFactoryOwner<ReflectViewModelFactory>, IDisposableScope, InterfaceC291580BOf, SceneInterface {
    public static final /* synthetic */ int E = 0;
    public SkeletonMode A;
    public YataSliceRenderInfo B;
    public IOrderSchema C;
    public int D;
    public final /* synthetic */ DisposableScope c = new DisposableScope();
    public Map<Integer, View> d = new LinkedHashMap();
    public final ReflectViewModelFactory e = new ReflectViewModelFactory();
    public final lifecycleAwareLazy f;
    public InterfaceC352450Dl2 g;
    public C353390DmY h;
    public InterfaceC351540DjZ j;
    public C352400Dkx k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public BuyNowElevatorGuideController f7079m;
    public C352840Dlf n;
    public final Lazy o;
    public YaTaInstance p;
    public SlcRenderContext q;
    public C352740DlV r;
    public final Map<String, RecyclerView> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7080t;
    public C352750DlW u;
    public C350500Dht v;
    public C352570DlE w;
    public C352350Dks x;
    public Disposable y;
    public Disposable z;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.c.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.c.compositeDisposable();
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/buynow/container/BuyNowFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BuyNowFragment";
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.remove(disposable);
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07a4 A[PHI: r1
      0x07a4: PHI (r1v62 X.0DlJ) = (r1v58 X.0DlJ), (r1v64 X.0DlJ) binds: [B:256:0x07a2, B:252:0x0796] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x08ab A[PHI: r5
      0x08ab: PHI (r5v2 android.net.Uri) = (r5v4 android.net.Uri), (r5v4 android.net.Uri), (r5v6 android.net.Uri) binds: [B:284:0x0893, B:286:0x089b, B:282:0x088f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.0Dks, com.bytedance.android.ec.model.sku.IHalfPageFloatContainerListener] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r29, android.os.Bundle r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.container.BuyNowFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        xV().d.onStop();
    }

    public final BuyNowViewModel xV() {
        return (BuyNowViewModel) this.f.getValue();
    }

    public final boolean AV() {
        Boolean boolValueOf;
        YaTaInstance yaTaInstance = this.p;
        if (yaTaInstance != null) {
            boolValueOf = Boolean.valueOf(yaTaInstance.LJJIJIIJI());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            return true;
        }
        return C352390Dkw.LIZLLL(yaTaInstance);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        BuyNowLog.LIZLLL("BuyNowFragment", "onPause");
        xV().getClass();
    }

    public final BuyNowBizCode wV() {
        if (xV().a.LIZIZ()) {
            return BuyNowBizCode.YATA_SKUBUY;
        }
        if (xV().a.LIZ()) {
            return BuyNowBizCode.CONTINUE_PAY;
        }
        return BuyNowBizCode.BUY;
    }

    public BuyNowFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BuyNowViewModel.class);
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(orCreateKotlinClass, 492);
        this.f = new lifecycleAwareLazy(this, aLambdaS838S0100000_7, new ALambdaS128S0400000_7(this, aLambdaS838S0100000_7, orCreateKotlinClass, AFLambdaS420S0000000_7.get$arr$(8), 6));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS838S0100000_7(this, 487));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS838S0100000_7(this, 488));
        this.s = new LinkedHashMap();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        BuyNowLog.LIZLLL("BuyNowFragment", "onStart");
        xV().d.onStart();
        if (xV().a.LIZIZ() && ECSettingKeys.INSTANCE.getEC_SKU_BUY_PANEL_ANIM()) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            translateAnimation.setDuration(390L);
            translateAnimation.setInterpolator(new InterpolatorC352610DlI());
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.sy6);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.startAnimation(translateAnimation);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Context context = getContext();
        if (context != null) {
            xV().d.LJIIL(context, xV().b);
        }
        C352390Dkw.LIZJ(xV(), "others");
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZ(xV().a.LIZIZ);
        clearDisposable();
        YataSliceRenderInfo yataSliceRenderInfo = this.B;
        if (yataSliceRenderInfo != null) {
            yataSliceRenderInfo.release();
        }
        EventBusWrapper.unregister(this);
        C353390DmY c353390DmY = this.h;
        if (c353390DmY != null) {
            EventBusWrapper.unregister(c353390DmY);
            for (Map.Entry entry : ((HashMap) c353390DmY.LJIIIZ).entrySet()) {
                ECLiveHybridUtil.unregisterJsEventSubscriber((String) entry.getKey(), (IECJsEventSubscriber) entry.getValue());
            }
            c353390DmY.LJ.d.LIZLLL();
        }
        YaTaInstance yaTaInstance = this.p;
        if (yaTaInstance != null) {
            yaTaInstance.destroy();
        }
        C355360Dpj.LIZJ = null;
        InterfaceC352450Dl2 interfaceC352450Dl2LIZJ = C507801rd.LIZJ(xV().a.LIZIZ);
        if (interfaceC352450Dl2LIZJ != null) {
            interfaceC352450Dl2LIZJ.release();
        }
        String str = xV().a.LIZIZ;
        if (str != null && str.length() != 0) {
            C350500Dht.LIZLLL.remove(str);
        }
        ((LinkedHashMap) this.d).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Boolean bool;
        C352440Dl1 c352440Dl1;
        super.onResume();
        BuyNowLog.LIZLLL("BuyNowFragment", "onResume");
        xV().d.onResume();
        xV().getClass();
        xV().Yk1();
        CheckPayStatusController checkPayStatusController = (CheckPayStatusController) this.o.getValue();
        if (!checkPayStatusController.LJII) {
            C352440Dl1 c352440Dl12 = checkPayStatusController.LIZIZ.xV().n;
            if (c352440Dl12 != null) {
                bool = c352440Dl12.LJI;
            } else {
                bool = null;
            }
            if (C337620D5h.LJIIIIZZ(bool) && (c352440Dl1 = checkPayStatusController.LIZIZ.xV().n) != null) {
                Integer num = c352440Dl1.LIZJ;
                int type = BuyNowPayType.ALIPAY.getType();
                if (num != null && num.intValue() == type) {
                    checkPayStatusController.LJII = true;
                    return;
                }
            }
        }
        C352440Dl1 c352440Dl13 = checkPayStatusController.LIZIZ.xV().n;
        if (c352440Dl13 == null || !Intrinsics.areEqual(checkPayStatusController.LIZIZ.xV().h, "TTpay") || !Intrinsics.areEqual(c352440Dl13.LJFF, Boolean.TRUE)) {
            return;
        }
        checkPayStatusController.LIZIZ.xV().c.LIZLLL("page_visible");
        checkPayStatusController.LIZ(c352440Dl13.LIZ, c352440Dl13.LIZIZ, c352440Dl13.LIZLLL, c352440Dl13.LJ);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("LOAD_AGAIN", true);
    }

    public final void BV(C350250DhU nextData) {
        InterfaceC352450Dl2 interfaceC352450Dl2;
        Intrinsics.checkNotNullParameter(nextData, "nextData");
        Context context = getContext();
        if (context != null && (interfaceC352450Dl2 = this.g) != null) {
            interfaceC352450Dl2.LIZ(context, nextData);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final String vV(boolean z) {
        if (xV().a.LIZIZ()) {
            UltimateBuyNowApi.LIZ.getClass();
            if (z) {
                return "/order/component/confirmOrder/";
            }
            return "/order/component/confirmOrderEdit/";
        }
        if (xV().a.LIZ()) {
            ContinuePayApi.LIZ.getClass();
            if (z) {
                return "/order/yata/getPayMethod";
            }
            return "/order/yata/getPayMethodEdit";
        }
        BuyNowApi.LIZ.getClass();
        if (z) {
            return "/order/yata/confirmOrderRender";
        }
        return "/order/yata/confirmOrderEdit";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[PHI: r1
      0x0073: PHI (r1v9 X.0DlJ) = (r1v2 X.0DlJ), (r1v10 X.0DlJ) binds: [B:21:0x0071, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de A[PHI: r1
      0x00de: PHI (r1v6 X.0DlJ) = (r1v5 X.0DlJ), (r1v7 X.0DlJ) binds: [B:41:0x00dc, B:37:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zV(com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r7) {
        /*
            r6 = this;
            if (r7 == 0) goto Lf
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r0 = r0.LIZ()
            r7.setDisplayMetrics(r0)
        Lf:
            r5 = 1
            if (r7 == 0) goto L3e
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            r7.setEnableLynxTypeface(r5)
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            r7.setEnableHitSlop(r5)
            r0 = 0
            if (r7 == 0) goto L3e
            r7.setClickDebounceDefaultValue(r0)
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            r0 = 1000(0x3e8, float:1.401E-42)
            r7.setClickInterval(r0)
        L3e:
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getECOM_BUYNOW_NEW_KEYBOARD_MONITOR()
            if (r0 == 0) goto Led
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0Dl3 r0 = r0.a
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Led
            r2 = 1
        L5a:
            android.content.Context r1 = r6.getContext()
            boolean r0 = r1 instanceof X.InterfaceC352620DlJ
            r4 = 0
            if (r0 == 0) goto L67
            X.0DlJ r1 = (X.InterfaceC352620DlJ) r1
            if (r1 != 0) goto L73
        L67:
            androidx.fragment.app.Fragment r1 = r6.getParentFragment()
            boolean r0 = r1 instanceof X.InterfaceC352620DlJ
            if (r0 == 0) goto Leb
            X.0DlJ r1 = (X.InterfaceC352620DlJ) r1
            if (r1 == 0) goto Leb
        L73:
            android.view.View r3 = r1.getActivityDecorView()
        L77:
            if (r2 == 0) goto Lb5
            if (r3 == 0) goto Lb5
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            boolean r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getECOM_BUYNOW_NEW_KEYBOARD_MONITOR()
            if (r0 == 0) goto Lb3
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0Dl3 r0 = r0.a
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb3
        L96:
            if (r7 == 0) goto Lb2
            com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo r2 = new com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            boolean r1 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getECOM_BUYNOW_SLICE_ON_BLUR()
            X.0zM9 r0 = new X.0zM9
            r0.<init>()
            r2.<init>(r1, r3, r5, r0)
            r7.setOnBlurAdapterInfo(r2)
        Lb2:
            return
        Lb3:
            r5 = 0
            goto L96
        Lb5:
            if (r7 == 0) goto Lb2
            com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo r3 = new com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo
            com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel r0 = r6.xV()
            X.0DhB r0 = r0.u
            r0.getClass()
            boolean r2 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getECOM_BUYNOW_SLICE_ON_BLUR()
            android.content.Context r1 = r6.getContext()
            boolean r0 = r1 instanceof X.InterfaceC352620DlJ
            if (r0 == 0) goto Ld2
            X.0DlJ r1 = (X.InterfaceC352620DlJ) r1
            if (r1 != 0) goto Lde
        Ld2:
            androidx.fragment.app.Fragment r1 = r6.getParentFragment()
            boolean r0 = r1 instanceof X.InterfaceC352620DlJ
            if (r0 == 0) goto Le2
            X.0DlJ r1 = (X.InterfaceC352620DlJ) r1
            if (r1 == 0) goto Le2
        Lde:
            android.view.View r4 = r1.getDecorView()
        Le2:
            r0 = 12
            r3.<init>(r2, r4, r0)
            r7.setOnBlurAdapterInfo(r3)
            return
        Leb:
            r3 = r4
            goto L77
        Led:
            r2 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.container.BuyNowFragment.zV(com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f2  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 983
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.container.BuyNowFragment.onCreate(android.os.Bundle):void");
    }

    public final void uV(C352510Dl8 c352510Dl8) {
        Boolean boolValueOf;
        String logId;
        DownLinkData yataData;
        DownLinkData yataData2;
        C350460Dhp c350460Dhp;
        C350460Dhp c350460Dhp2;
        Integer statusCode;
        String statusMsg;
        String logId2;
        String queryParam;
        Context context;
        Serializable serializable;
        UltimateBuyParams ultimateBuyParams;
        Uri uri;
        String str;
        String str2;
        ISlcTemplateLoader slicePreloader;
        YataSliceRenderInfo yataSliceRenderInfo = this.B;
        if (yataSliceRenderInfo != null && (slicePreloader = yataSliceRenderInfo.getSlicePreloader()) != null) {
            slicePreloader.cancelPreRender();
        }
        if (c352510Dl8.LJI) {
            xV().a.LJIIIIZZ = true;
            C353740Dn7 c353740Dn7 = xV().c;
            Pair[] pairArr = new Pair[2];
            if (xV().a.LJIIIIZZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("has_used_cache", str);
            if (c352510Dl8.LJII) {
                str2 = "prefetch";
            } else {
                str2 = "twice_open";
            }
            pairArr[1] = TuplesKt.to("cache_type", str2);
            Map<String, ? extends Object> customParams = MapsKt__MapsKt.mapOf(pairArr);
            c353740Dn7.getClass();
            Intrinsics.checkNotNullParameter(customParams, "customParams");
            c353740Dn7.LJ.LIZ(customParams);
        }
        boolean z = c352510Dl8.LJI;
        boolean z2 = xV().a.LJIIIIZZ;
        String logId3 = null;
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && (context = getContext()) != null) {
            if (z) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.z2p);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setBackgroundColor(PluginResourcesKt.color(context, R.color.__res_0x7f060aaf));
                }
            } else {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z2p);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setBackgroundColor(PluginResourcesKt.color(context, R.color.__res_0x7f0605e1));
                }
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                serializable = arguments.getSerializable("ultimate_buy_params");
            } else {
                serializable = null;
            }
            if (serializable instanceof UltimateBuyParams) {
                ultimateBuyParams = (UltimateBuyParams) serializable;
            } else {
                ultimateBuyParams = null;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                uri = (Uri) arguments2.getParcelable("Schema");
            } else {
                uri = null;
            }
            String strLIZ = C350080DhD.LIZ(ultimateBuyParams, uri, z2, xV().a.LIZ);
            TextView textView = (TextView) _$_findCachedViewById(R.id.z2p);
            if (textView != null) {
                textView.setText(strLIZ);
            }
        }
        BuyNowLog.LIZLLL("BuyNowFragment", "bindResponseIfReady");
        if (!Intrinsics.areEqual(xV().a.LJI, "continuePay")) {
            JSONObject jSONObject = new JSONObject();
            IBuyNowQuery iBuyNowQuery = xV().a.LIZ;
            if (iBuyNowQuery != null) {
                queryParam = iBuyNowQuery.getQueryParam("pre_session_id");
            } else {
                queryParam = null;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "pre_session_id", queryParam);
            KtSafeMethodExtensionKt.safePut(jSONObject, "buynow_session_id", xV().a.LIZIZ);
            KtSafeMethodExtensionKt.safePut(jSONObject, "page_scene", Integer.valueOf(!Intrinsics.areEqual(xV().a.LJI, "buyNow") ? 1 : 0));
            ECLiveHybridUtil.enqueueEvent("ecom.buynow.show", jSONObject);
        }
        C350410Dhk c350410Dhk = c352510Dl8.LIZIZ;
        if (c350410Dhk != null) {
            boolValueOf = Boolean.valueOf(c350410Dhk.isSuccess());
        } else {
            boolValueOf = null;
        }
        if (C337620D5h.LJIIIIZZ(boolValueOf)) {
            if (c350410Dhk != null) {
                SkuCommonAbility skuCommonAbility = xV().d;
                C351390DjK c351390DjK = new C351390DjK(c350410Dhk.getYataData(), null);
                c351390DjK.setStatusCode(c350410Dhk.getStatusCode());
                c351390DjK.setStatusMsg(c350410Dhk.getStatusMsg());
                c351390DjK.setSuccessToast(c350410Dhk.getSuccessToast());
                skuCommonAbility.LJIJJ(c351390DjK);
            }
            xV().a.LIZJ = c352510Dl8.LIZ;
            xV().a.LJII = c352510Dl8.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle response isCache ");
            sb.append(c352510Dl8.LJI);
            sb.append(" isPrefetchCache ");
            sb.append(c352510Dl8.LJII);
            BuyNowLog.LIZ("BuyNowPrefetcher", StringBuilderCache.release(sb));
            if (c352510Dl8.LJI) {
                C350410Dhk c350410Dhk2 = c352510Dl8.LIZIZ;
                SlcRenderContext slcRenderContext = this.q;
                if (slcRenderContext != null) {
                    if (c350410Dhk2 == null || (logId2 = c350410Dhk2.getLogId()) == null) {
                        logId2 = "";
                    }
                    slcRenderContext.setCustomEventParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("log_id", logId2)));
                }
                SkuCommonAbility skuCommonAbility2 = xV().d;
                if (c350410Dhk2 != null) {
                    logId = c350410Dhk2.getLogId();
                } else {
                    logId = null;
                }
                C349920Dgx c349920DgxLIZJ = skuCommonAbility2.LIZJ();
                if (c349920DgxLIZJ != null) {
                    c349920DgxLIZJ.LIZ(logId);
                }
                Disposable disposable = this.y;
                if (disposable != null) {
                    disposable.dispose();
                }
                BuyNowViewModel buyNowViewModelXV = xV();
                if (c350410Dhk2 != null) {
                    yataData = c350410Dhk2.getYataData();
                } else {
                    yataData = null;
                }
                buyNowViewModelXV.Zk1(yataData, true);
                C350500Dht c350500Dht = this.v;
                if (c350500Dht != null && (c350460Dhp2 = c350500Dht.LIZ) != null) {
                    MonitorScenes scene = MonitorScenes.EC_PERF_PAGE_SHOW_BUY_NOW;
                    if (c350410Dhk2 != null) {
                        statusCode = c350410Dhk2.getStatusCode();
                    } else {
                        statusCode = null;
                    }
                    int iLJI = C337620D5h.LJI(statusCode);
                    if (c350410Dhk2 != null) {
                        statusMsg = c350410Dhk2.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    C337620D5h.LJIIIZ(statusMsg);
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (iLJI != 0) {
                        c350460Dhp2.LJI = true;
                    }
                    if (!c350460Dhp2.LJIIIIZZ) {
                        c350460Dhp2.LJIIIIZZ = true;
                    }
                }
                C350500Dht c350500Dht2 = this.v;
                if (c350500Dht2 != null && (c350460Dhp = c350500Dht2.LIZ) != null) {
                    c350460Dhp.LIZ(BuyNowFirstScreenNode.CACHE_RENDER_START, System.currentTimeMillis());
                }
                YaTaInstance yaTaInstance = this.p;
                if (yaTaInstance != null) {
                    if (c350410Dhk2 != null) {
                        yataData2 = c350410Dhk2.getYataData();
                    } else {
                        yataData2 = null;
                    }
                    C0E6D c0e6d = C0E6D.LIZIZ;
                    YataRefreshPerfMonitor yataRefreshPerfMonitor = new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_first_enter");
                    if (c350410Dhk2 != null) {
                        logId3 = c350410Dhk2.getLogId();
                    }
                    yaTaInstance.LJIJJLI(yataData2, c0e6d, yataRefreshPerfMonitor, logId3);
                }
                if (xV().a.LIZIZ()) {
                    View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.ez1);
                    if (view_$_findCachedViewById3 != null) {
                        view_$_findCachedViewById3.setVisibility(0);
                    }
                    View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.yhr);
                    if (view_$_findCachedViewById4 != null) {
                        view_$_findCachedViewById4.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            }
            CV(false, true, true, c352510Dl8.LIZJ, c352510Dl8.LIZIZ, new C352380Dkv(c352510Dl8.LJ, c352510Dl8.LIZLLL));
            return;
        }
        CV(false, false, true, c352510Dl8.LIZJ, c350410Dhk, new C352380Dkv(c352510Dl8.LJ, c352510Dl8.LIZLLL));
    }

    @Override // X.InterfaceC291580BOf
    public final void doEventTrack(String str, Map<String, Object> params) {
        InterfaceC363200E5r interfaceC363200E5rLJ;
        InterfaceC357660DtR interfaceC357660DtRLIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        YaTaInstance yaTaInstance = this.p;
        if (yaTaInstance != null && (interfaceC363200E5rLJ = yaTaInstance.LJ()) != null && (interfaceC357660DtRLIZLLL = interfaceC363200E5rLJ.LIZLLL()) != null) {
            interfaceC357660DtRLIZLLL.LIZ("gallery_viewer_module_show", params);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d05ee, viewGroup, false);
    }

    public final void EV(boolean z, boolean z2, C358600Dux c358600Dux) throws Throwable {
        String str;
        Object objLJIIIIZZ;
        Object obj;
        Integer num;
        String str2;
        Map map;
        boolean z3;
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRequestStart ");
        sb.append(z);
        sb.append(' ');
        sb.append(z2);
        BuyNowLog.LIZLLL("BuyNowFragment", StringBuilderCache.release(sb));
        String str3 = null;
        if (z2) {
            C352400Dkx c352400Dkx = this.k;
            if (c352400Dkx != null) {
                SkeletonMode skeletonMode = this.A;
                if (skeletonMode == SkeletonMode.NORMAL) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c352400Dkx.LIZIZ(new C352520Dl9(true, skeletonMode, z3, true, !xV().a.LIZIZ(), c358600Dux));
            }
        } else {
            if (c358600Dux != null) {
                str = c358600Dux.LIZJ;
            } else {
                str = null;
            }
            YaTaInstance yaTaInstance = xV().e;
            if (yaTaInstance != null) {
                objLJIIIIZZ = yaTaInstance.LJIIIIZZ("delay_loading_map");
            } else {
                objLJIIIIZZ = null;
            }
            if ((objLJIIIIZZ instanceof Map) && (map = (Map) objLJIIIIZZ) != null) {
                obj = map.get(str);
            } else {
                obj = null;
            }
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            int iLJI = C337620D5h.LJI(num);
            if (iLJI > 0) {
                C352400Dkx c352400Dkx2 = this.k;
                if (c352400Dkx2 != null) {
                    c352400Dkx2.LIZIZ(new C352520Dl9(false, this.A, false, true, false, c358600Dux));
                }
                Disposable disposable = this.y;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposableSubscribe = Completable.timer(iLJI, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS408S0200000_7(this, c358600Dux, 1));
                this.y = disposableSubscribe;
                if (disposableSubscribe != null) {
                    DisposableScopeKt.addTo(disposableSubscribe, this);
                }
            } else {
                C352400Dkx c352400Dkx3 = this.k;
                if (c352400Dkx3 != null) {
                    c352400Dkx3.LIZIZ(new C352520Dl9(false, this.A, false, true, true, c358600Dux));
                }
            }
            xV().p = System.currentTimeMillis();
            BuyNowViewModel buyNowViewModelXV = xV();
            if (c358600Dux != null) {
                str2 = c358600Dux.LIZJ;
            } else {
                str2 = null;
            }
            buyNowViewModelXV.q = str2;
        }
        BuyNowViewModel buyNowViewModelXV2 = xV();
        if (c358600Dux != null) {
            str3 = c358600Dux.LIZJ;
        }
        if (z2) {
            buyNowViewModelXV2.c.LJII("render_request_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("desc", C352480Dl5.LIZJ(buyNowViewModelXV2.a))));
        } else {
            buyNowViewModelXV2.c.LJII("edit_request_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("desc", C352480Dl5.LIZIZ(buyNowViewModelXV2.a)), TuplesKt.to("trigger_origin", str3)));
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x044b A[PHI: r9
      0x044b: PHI (r9v12 java.lang.String) = (r9v21 java.lang.String), (r9v22 java.lang.String) binds: [B:59:0x01e8, B:57:0x01e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV(boolean r18, boolean r19, boolean r20, boolean r21, final X.C350410Dhk r22, X.C352380Dkv r23) {
        /*
            Method dump skipped, instructions count: 1526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.container.BuyNowFragment.CV(boolean, boolean, boolean, boolean, X.0Dhk, X.0Dkv):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
