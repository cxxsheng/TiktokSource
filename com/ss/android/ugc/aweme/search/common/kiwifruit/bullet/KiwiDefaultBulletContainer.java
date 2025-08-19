package com.ss.android.ugc.aweme.search.common.kiwifruit.bullet;

import X.C0LX6;
import X.C0YD0;
import X.C876030YIc;
import X.C877770YOu;
import X.C892770YtU;
import X.C892920Ytj;
import X.InterfaceC373400Edj;
import X.InterfaceC893040Ytv;
import X.InterfaceC895160YxL;
import X.InterfaceC896180Yyz;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDataCache;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class KiwiDefaultBulletContainer implements InterfaceC893040Ytv, IBulletLifeCycle, View.OnAttachStateChangeListener, InterfaceC373400Edj, InterfaceC895160YxL, ByteXGenericLifecycleObserver {
    public final C0LX6 a;
    public int b;
    public String c;
    public Integer d;
    public String e;
    public final FragmentActivity f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;
    public boolean k;
    public IKitViewService l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12049m;
    public LogPbBean n;
    public DynamicPatch o;
    public final List<IEvent> p;
    public final InterfaceC896180Yyz q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12050t;
    public boolean u;
    public final List<String> v;
    public ILynxClientDelegate w;

    public abstract JSONObject LIZJ();

    @Override // X.InterfaceC895160YxL
    public final void LIZLLL(DynamicPatch dynamicPatch) {
    }

    public void LJFF() {
    }

    public Map<String, Object> OD() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.w;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.c != null) {
            LJIIJJI();
        }
    }

    public final boolean LJ() {
        LynxView lynxView;
        IKitViewService iKitViewService = this.l;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && lynxView.getLynxContext() != null) {
            return true;
        }
        return false;
    }

    public void LJIIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        LJII("pageScroll", jSONObject);
    }

    public final void LJIIJJI() {
        if (this.j || !this.k || TextUtils.equals(this.i, "viewAppear")) {
            return;
        }
        LJII("viewAppear", new JSONObject());
        this.i = "viewAppear";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        InterfaceC896180Yyz interfaceC896180Yyz = this.q;
        if (interfaceC896180Yyz != null) {
            interfaceC896180Yyz.onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        if (!TextUtils.equals(this.i, "viewDisappear")) {
            LJII("viewDisappear", new JSONObject());
            this.i = "viewDisappear";
        }
    }

    public final void LIZ() {
        LynxView lynxView;
        String imprId;
        ItemMobParam itemMobParam;
        LogPbBean logPbBean;
        IKitViewService iKitViewService = this.l;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            LogPbBean logPbBean2 = this.n;
            if ((logPbBean2 == null || (imprId = logPbBean2.getImprId()) == null) && (c0yd0LIZIZ == null || (itemMobParam = c0yd0LIZIZ.LIZLLL) == null || (logPbBean = itemMobParam.LJIILL) == null || (imprId = logPbBean.getImprId()) == null)) {
                imprId = "";
            }
            instance.LIZ(lynxView, "log_id", imprId);
        }
    }

    public final void LIZIZ() throws JSONException {
        Object params;
        BulletContainerView bulletContainerView;
        if (this.c != null && this.l != null) {
            if (!this.g || ((bulletContainerView = this.a.getBulletContainerView()) != null && bulletContainerView.isLoadSuccess())) {
                for (IEvent iEvent : this.p) {
                    IKitViewService iKitViewService = this.l;
                    if (iKitViewService != null) {
                        String name = iEvent.getName();
                        if (this.f12049m) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", 1);
                            jSONObject.put("reactId", this.c);
                            jSONObject.put("data", iEvent.getParams());
                            params = jSONObject;
                        } else {
                            params = iEvent.getParams();
                        }
                        iKitViewService.sendEvent(name, params);
                    }
                }
                ((ArrayList) this.p).clear();
            }
        }
    }

    public final void LJI() {
        DynamicPatch dynamicPatch;
        BulletContainerView bulletContainerView;
        byte[] bArrLJJIIZ;
        if (this.g && !this.h && (dynamicPatch = this.o) != null && dynamicPatch.getIsSSR() && (bulletContainerView = this.a.getBulletContainerView()) != null) {
            Map<Object, Object> map = TemplateData.fromString(dynamicPatch.getRawData()).toMap();
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map<String, ? extends Object> mapAsMutableMap = TypeIntrinsics.asMutableMap(map);
            JSONObject jSONObjectLIZJ = LIZJ();
            Iterator<String> itKeys = jSONObjectLIZJ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                mapAsMutableMap.put(next, jSONObjectLIZJ.get(next));
            }
            String str = dynamicPatch.hydrateSource;
            if (str != null && str.length() != 0) {
                this.h = true;
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null && (bArrLJJIIZ = iCommodityBusinessServiceLIZ.LJJIIZ(dynamicPatch.hydrateSource)) != null) {
                    String schema = dynamicPatch.hydrateUrl;
                    if (schema == null && (schema = dynamicPatch.getSchema()) == null) {
                        schema = "";
                    }
                    bulletContainerView.renderSSRHydrate(bArrLJJIIZ, schema, mapAsMutableMap);
                    return;
                }
                return;
            }
            String str2 = dynamicPatch.hydrateUrl;
            if (str2 != null && str2.length() != 0) {
                this.h = true;
                String str3 = dynamicPatch.hydrateUrl;
                Intrinsics.checkNotNull(str3);
                BulletCardView.renderSSRHydrate$default(bulletContainerView, str3, mapAsMutableMap, null, 4, null);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.w = iLynxClientDelegate;
    }

    @Subscribe
    public final void onUpdateCollectStatusEvent(C892920Ytj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        new JSONObject();
        throw null;
    }

    public void onViewAttachedToWindow(View v) throws JSONException {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.j) {
            if (this.u) {
                ((ArrayList) this.v).add("show");
            } else {
                LJIIJ();
            }
        }
        this.j = false;
    }

    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.j) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJII("pageScroll", jSONObject);
        }
        this.j = true;
    }

    public final void LJIIL(IKitViewService iKitViewService) {
        String sessionId;
        this.l = iKitViewService;
        String str = this.c;
        if (str != null) {
            SearchBulletDataCache.LIZ(str);
        }
        LIZ();
        if (iKitViewService != null && (sessionId = iKitViewService.getSessionId()) != null) {
            DynamicPatch dynamicPatch = this.o;
            if (dynamicPatch != null && dynamicPatch.getIsSSR()) {
                Lazy lazy = SearchBulletDataCache.LIZ;
                DynamicPatch dynamicPatch2 = this.o;
                if (dynamicPatch2 != null) {
                    ((HashMap) SearchBulletDataCache.LIZ.getValue()).put(sessionId, dynamicPatch2);
                }
            }
            this.c = sessionId;
        }
    }

    public KiwiDefaultBulletContainer(C0LX6 itemView) {
        SearchAdBulletDelegate searchAdBulletDelegateLJJIIJZLJL;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = -1;
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(itemView.getContext());
        this.f = fragmentActivityLJFF;
        this.j = true;
        this.k = true;
        this.p = new ArrayList();
        this.v = new ArrayList();
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            if (fragmentActivityLJFF != null && (lifecycle = fragmentActivityLJFF.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        } else {
            SearchTool.LJII().post(new Runnable() { // from class: X.0Yz0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle2;
                    FragmentActivity fragmentActivity = this.a.f;
                    if (fragmentActivity != null && (lifecycle2 = fragmentActivity.getLifecycle()) != null) {
                        lifecycle2.addObserver(this.a);
                    }
                }
            });
        }
        itemView.addOnAttachStateChangeListener(this);
        EventBusWrapper.register(this);
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            searchAdBulletDelegateLJJIIJZLJL = iCommodityBusinessServiceLIZ.LJJIIJZLJL();
        } else {
            searchAdBulletDelegateLJJIIJZLJL = null;
        }
        this.q = searchAdBulletDelegateLJJIIJZLJL;
        if (searchAdBulletDelegateLJJIIJZLJL != null) {
            searchAdBulletDelegateLJJIIJZLJL.LIZJ(new ALambdaS958S0100000_21(this, 44));
        }
        this.w = new ILynxClientDelegate.Base() { // from class: X.0Yyy
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                a0 a0Var;
                super.onFirstScreen(iKitViewService);
                int i = C1220080hkJ.LIZ;
                C0YSS c0yssLIZ = C1220080hkJ.LIZ(this.a.a);
                if (c0yssLIZ != null && (a0Var = c0yssLIZ.LIZ) != null) {
                    a0Var.LJIJ();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                if (this.a.g) {
                    Handler handlerLJII = SearchTool.LJII();
                    final KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                    handlerLJII.post(new Runnable() { // from class: X.0Yz3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            kiwiDefaultBulletContainer.LIZIZ();
                        }
                    });
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onDataUpdated(IKitViewService iKitViewService) throws JSONException {
                super.onDataUpdated(iKitViewService);
                if (this.a.u && (!((ArrayList) r1.v).isEmpty())) {
                    KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                    Iterator it = ((ArrayList) kiwiDefaultBulletContainer.v).iterator();
                    while (it.hasNext()) {
                        it.next();
                        kiwiDefaultBulletContainer.LJIIJ();
                    }
                    ((ArrayList) this.a.v).clear();
                    this.a.u = false;
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) throws JSONException {
                super.onPageUpdate(iKitViewService);
                this.a.getClass();
                if (!((ArrayList) this.a.v).isEmpty()) {
                    KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                    Iterator it = ((ArrayList) kiwiDefaultBulletContainer.v).iterator();
                    while (it.hasNext()) {
                        it.next();
                        kiwiDefaultBulletContainer.LJIIJ();
                    }
                    ((ArrayList) this.a.v).clear();
                }
                this.a.u = false;
            }
        };
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LJIIL(iKitViewService);
        LJFF();
    }

    public final void LJII(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.p).add(new IEvent(name, params) { // from class: X.0Yz5
            public final String LIZ;
            public final JSONObject LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = name;
                this.LIZIZ = params;
            }
        });
        LIZIZ();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.LIZIZ();
        InterfaceC896180Yyz interfaceC896180Yyz = this.q;
        if (interfaceC896180Yyz != null) {
            interfaceC896180Yyz.LIZ(e);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        DynamicPatch dynamicPatch = this.o;
        if (dynamicPatch != null) {
            KitType kitType = null;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            if (viewRealView instanceof WebView) {
                this.f12049m = true;
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("data", dynamicPatch.getRawData());
                LJII("postLynxCardData", jSONObjectLIZJ);
            } else {
                if (iKitViewService != null) {
                    kitType = iKitViewService.getKitType();
                }
                if (kitType == KitType.LYNX) {
                    this.f12049m = false;
                }
            }
        }
        LIZIZ();
        InterfaceC896180Yyz interfaceC896180Yyz = this.q;
        if (interfaceC896180Yyz != null) {
            interfaceC896180Yyz.loadSuccess();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        double height;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        String scheme = uri.getScheme();
        if (scheme != null) {
            if (Intrinsics.areEqual(scheme, "https") || Intrinsics.areEqual(scheme, "http")) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                DynamicPatch dynamicPatch = this.o;
                double width = 0.0d;
                if (dynamicPatch != null) {
                    height = dynamicPatch.getHeight();
                } else {
                    height = 0.0d;
                }
                layoutParams.height = UnitUtils.dp2px(height);
                ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                DynamicPatch dynamicPatch2 = this.o;
                if (dynamicPatch2 != null) {
                    width = dynamicPatch2.getWidth();
                }
                layoutParams2.width = UnitUtils.dp2px(width);
            }
        }
    }
}
