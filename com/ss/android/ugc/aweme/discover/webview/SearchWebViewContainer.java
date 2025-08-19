package com.ss.android.ugc.aweme.discover.webview;

import X.C0IPP;
import X.C0IPQ;
import X.C1214220har;
import X.C1318760kJT;
import X.C1509930pHo;
import X.C318880CVf;
import X.C788990UqU;
import X.C837900WnB;
import X.C850710XIs;
import X.C892340Ysn;
import X.C892770YtU;
import X.C893510Yug;
import X.C894450YwC;
import X.C896840Z0d;
import X.C896850Z0e;
import X.C896870Z0g;
import X.C896890Z0i;
import X.C897030Z0w;
import X.InterfaceC373400Edj;
import X.InterfaceC887500Ykz;
import X.InterfaceC889500YoD;
import X.InterfaceC892710YtO;
import X.InterfaceC893040Ytv;
import X.InterfaceC893120Yu3;
import X.InterfaceC895170YxM;
import Y.AConsumerS108S0100000_21;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XGetCardTopScreenOffsetMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XScrollSearchCardToTopMethod;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.discover.webview.ability.SearchWebViewAbilityDispatcher;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.bytesync.BytesyncStreamDataManager;
import com.ss.android.ugc.aweme.search.bytesync.persist.ByteSyncPersistDataManager;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchWebViewContainer implements View.OnAttachStateChangeListener, InterfaceC887500Ykz, InterfaceC373400Edj, InterfaceC893040Ytv, ByteXGenericLifecycleObserver {
    public final Context a;
    public final InterfaceC889500YoD b;
    public final C788990UqU c;
    public final DynamicCardContext d;
    public final SearchWebViewAbilityDispatcher e;
    public final C1214220har f;
    public final FragmentActivity g;
    public final List<C896870Z0g> h;
    public WebKitView i;
    public boolean j;
    public boolean k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final C896840Z0d f9552m;
    public final StringBuilder n;
    public long o;
    public boolean p;
    public boolean q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public LambdaSubscriber f9553t;
    public final Lazy u;
    public final Lazy v;
    public final AObjectS159S0100000_21 w;
    public final C896850Z0e x;
    public final C896890Z0i y;
    public C892340Ysn z;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final BulletContainerView LIZJ() {
        return this.f.getBulletContainerView();
    }

    public final String LJ() {
        String str;
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn == null || (str = c892340Ysn.f) == null) {
            return "";
        }
        return str;
    }

    public final String LJFF() {
        String str;
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn == null || (str = c892340Ysn.g) == null) {
            return "";
        }
        return str;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.e.onDestroy();
        LIZJ().release();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC373400Edj
    public final Map<String, Object> OD() {
        SearchJson searchJson = SearchJson.LIZ;
        C896890Z0i c896890Z0i = this.y;
        searchJson.getClass();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("performance", SearchJson.LIZ(null, c896890Z0i)));
    }

    @Override // X.InterfaceC887500Ykz
    public final void onViewRecycled() throws JSONException {
        this.e.onViewRecycled();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "recycled");
        LJIILJJIL("pageScroll", jSONObject, false);
    }

    public final void LIZIZ() {
        if (!LIZJ().hasKitView()) {
            return;
        }
        for (final C896870Z0g c896870Z0g : this.h) {
            if (c896870Z0g.LIZJ) {
                Event event = new Event(c896870Z0g.LIZ, System.currentTimeMillis(), new DefaultXReadableMapImpl(c896870Z0g.LIZIZ));
                event.setTargetContainerID(LIZJ().getSessionId());
                EventCenter.enqueueEvent(event);
            } else {
                LIZJ().onEvent(new IEvent(c896870Z0g) { // from class: X.0Z0j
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
                        this.LIZ = c896870Z0g.LIZ;
                        this.LIZIZ = c896870Z0g.LIZIZ;
                    }
                });
            }
        }
        ((ArrayList) this.h).clear();
    }

    public final void LJI() {
        ViewGroup.LayoutParams layoutParams;
        Integer num;
        SSWebView sSWebView;
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn != null && c892340Ysn.l != null) {
            if (c892340Ysn != null && (num = c892340Ysn.l) != null) {
                int iIntValue = num.intValue();
                C1214220har c1214220har = this.f;
                ViewGroup.LayoutParams layoutParams2 = c1214220har.getLayoutParams();
                layoutParams2.height = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1214220har, layoutParams2);
                WebKitView webKitView = this.i;
                if (webKitView != null && (sSWebView = webKitView.h) != null) {
                    sSWebView.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        C1214220har c1214220har2 = this.f;
        if (c1214220har2.getLayoutParams() == null) {
            layoutParams = new RecyclerView.LayoutParams(-1, -2);
        } else {
            layoutParams = this.f.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1214220har2, layoutParams);
    }

    public final void LJIIJJI() {
        Reference reference;
        LJIIL();
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn != null && c892340Ysn.h) {
            if (c892340Ysn.i) {
                Lazy<List<WeakReference<C0IPQ>>> lazy = ByteSyncPersistDataManager.LIZ;
                String searchId = LJ();
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                if (searchId.length() != 0 && (reference = (Reference) ((LinkedHashMap) ByteSyncPersistDataManager.LIZIZ).get(searchId)) != null && reference.get() != null) {
                    throw null;
                }
            } else {
                BytesyncStreamDataManager.LIZ.post(C0IPP.a);
            }
            if (!WsServiceManager.INSTANCE.getWsChannelBridgeService().isConnected()) {
                SearchTool.LJIILL("长链接没有链接");
            }
        }
        if (SearchTool.LJIIJJI()) {
            SearchTool.LJII().post(new Runnable() { // from class: X.0Z0f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView;
                    BulletContainerView bulletContainerView = this.a.f.getBulletContainerView();
                    SearchWebViewContainer searchWebViewContainer = this.a;
                    int childCount = bulletContainerView.getChildCount();
                    TextView textView2 = null;
                    for (int i = 1; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletContainerView, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DebugTagTextView) {
                                textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            } else {
                                textView = null;
                            }
                            textView2 = textView;
                            if (textView2 != null) {
                                break;
                            }
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Web_");
                    sb.append(bulletContainerView.hashCode());
                    String strRelease = StringBuilderCache.release(sb);
                    if (searchWebViewContainer.q) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(" [prerender]");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    if (searchWebViewContainer.p) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(" [reuse]");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(" [");
                    sb4.append(searchWebViewContainer.r);
                    sb4.append(']');
                    String strRelease2 = StringBuilderCache.release(sb4);
                    if (textView2 != null) {
                        textView2.setText(strRelease2);
                    }
                }
            });
        }
    }

    public final void LJIIL() {
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn != null && c892340Ysn.h) {
            if (c892340Ysn.i) {
                Lazy<List<WeakReference<C0IPQ>>> lazy = ByteSyncPersistDataManager.LIZ;
                Object listener = this.u.getValue();
                Intrinsics.checkNotNullParameter(listener, "listener");
                Iterator<WeakReference<C0IPQ>> it = ByteSyncPersistDataManager.LIZ.getValue().iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(listener, it.next().get())) {
                        return;
                    }
                }
                ByteSyncPersistDataManager.LIZ.getValue().add(new WeakReference<>(listener));
                return;
            }
            TransmitHandler transmitHandler = BytesyncStreamDataManager.LIZ;
            BytesyncStreamDataManager.LIZ((SearchWebViewContainer$byteSyncStreamDataListener$2$1) this.u.getValue());
        }
    }

    public final String LIZLLL() {
        Unit unit;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            C892340Ysn c892340Ysn = this.z;
            if (c892340Ysn != null && (jSONObject2 = c892340Ysn.k) != null) {
                JSONObject jSONObject4 = new JSONObject();
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject4.put(next, jSONObject2.get(next));
                }
                jSONObject3.put("log", jSONObject4);
            }
            SearchJson searchJson = SearchJson.LIZ;
            C896890Z0i c896890Z0i = this.y;
            searchJson.getClass();
            jSONObject3.put("performance", SearchJson.LIZ(null, c896890Z0i));
            C892340Ysn c892340Ysn2 = this.z;
            if (c892340Ysn2 != null && (jSONObject = c892340Ysn2.p) != null) {
                Iterator<String> itKeys2 = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject3.put(next2, jSONObject.get(next2));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.we.sea138", "gexd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LJIILIIL() {
        boolean z;
        String rawData;
        ContextProviderFactory contextProviderFactory;
        SearchWebInjectData searchWebInjectData;
        boolean z2;
        ContextProviderFactory contextProviderFactory2;
        SearchWebInjectData searchWebInjectData2;
        DynamicCardData dynamicCardData;
        this.p = true;
        C1214220har c1214220har = this.f;
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn != null) {
            z = c892340Ysn.r;
        } else {
            z = true;
        }
        c1214220har.LIZIZ(z);
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(LIZJ().getSessionId());
        Context context = (Context) contextProviderFactoryLIZ.provideInstance(Context.class);
        if (context != null) {
            C897030Z0w.LIZ.getClass();
            contextProviderFactoryLIZ.registerHolder(Context.class, C897030Z0w.LIZ(context));
        }
        IKitViewService kitView = LIZJ().getKitView();
        if (kitView != null) {
            C892340Ysn c892340Ysn2 = this.z;
            if (c892340Ysn2 == null || (dynamicCardData = c892340Ysn2.d) == null || (rawData = dynamicCardData.getRawData()) == null) {
                rawData = "";
            }
            boolean z3 = kitView instanceof WebKitView;
            IKitViewService iKitViewService = null;
            if (z3) {
                iKitViewService = kitView;
            }
            if (iKitViewService != null) {
                WebKitView webKitView = (WebKitView) kitView;
                InterfaceC895170YxM contextProviderFactory3 = webKitView.getContextProviderFactory();
                if ((contextProviderFactory3 instanceof ContextProviderFactory) && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3) != null && (searchWebInjectData2 = (SearchWebInjectData) contextProviderFactory2.provideInstance(SearchWebInjectData.class)) != null) {
                    searchWebInjectData2.LIZ = rawData;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rawDataInject is null, has contextProviderFactory: ");
                    InterfaceC895170YxM contextProviderFactory4 = webKitView.getContextProviderFactory();
                    if ((contextProviderFactory4 instanceof ContextProviderFactory) && contextProviderFactory4 != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    sb.append(z2);
                    Ensure.ensureNotReachHereWithLogType("SearchWebViewUtils", new Throwable(StringBuilderCache.release(sb)), "fail to updateRawData");
                }
            }
            String extraData = LIZLLL();
            Intrinsics.checkNotNullParameter(extraData, "extraData");
            if (z3) {
                InterfaceC895170YxM contextProviderFactory5 = ((WebKitView) kitView).getContextProviderFactory();
                if ((contextProviderFactory5 instanceof ContextProviderFactory) && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory5) != null && (searchWebInjectData = (SearchWebInjectData) contextProviderFactory.provideInstance(SearchWebInjectData.class)) != null) {
                    searchWebInjectData.LIZIZ = extraData;
                }
            }
        }
        LJIILJJIL("resetData", new JSONObject(), true);
        LJIIJJI();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C318880CVf event) {
        String str;
        C892340Ysn c892340Ysn;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZ;
        C892340Ysn c892340Ysn2 = this.z;
        Integer numValueOf = null;
        if (c892340Ysn2 != null) {
            str = c892340Ysn2.b;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str) && (c892340Ysn = this.z) != null && c892340Ysn.c) {
            Integer num = event.LIZIZ;
            if (num != null) {
                FragmentActivity fragmentActivity = this.g;
                if (fragmentActivity != null) {
                    numValueOf = Integer.valueOf(fragmentActivity.hashCode());
                }
                if (!Intrinsics.areEqual(num, numValueOf)) {
                    return;
                }
            }
            LJIILJJIL("clearData", new JSONObject(), true);
        }
    }

    public final void LIZ(C892340Ysn config) {
        boolean z;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        if (LIZJ().hasKitView() && LIZJ().isLoadSuccess()) {
            z = true;
            if (this.z == config) {
                return;
            }
        } else {
            z = false;
        }
        if (SearchTool.LJIIJJI()) {
            String str = config.b;
            if (str != null) {
                jLIZIZ = C894450YwC.LIZIZ(str);
            } else {
                jLIZIZ = 0;
            }
            this.o = jLIZIZ;
            StringsKt.clear(this.n);
        }
        try {
            LJIIJ(config);
            LJI();
            if (z && config.c) {
                LJIILIIL();
            } else {
                LJII(config);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.we.sea138", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            this.f.LIZ(th.getMessage());
            String message = th.getMessage();
            if (message == null) {
                message = "bind failed";
            }
            Ensure.ensureNotReachHereWithLogType("SearchWebViewContainer", th, message);
        }
        this.e.XO();
    }

    public final void LJII(C892340Ysn c892340Ysn) {
        CacheItem cacheItemFetch;
        C897030Z0w c897030Z0w = C897030Z0w.LIZ;
        BulletContainerView bulletContainerViewLIZJ = LIZJ();
        Uri uri = Uri.parse(c892340Ysn.a);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ALambdaS597S0200000_21 aLambdaS597S0200000_21 = new ALambdaS597S0200000_21(this, c892340Ysn, 5);
        c897030Z0w.getClass();
        Intrinsics.checkNotNullParameter(bulletContainerViewLIZJ, "<this>");
        IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get("default_bid", IPreRenderService.class);
        if (iPreRenderService != null && (cacheItemFetch = iPreRenderService.fetch(uri, true, false, bulletContainerViewLIZJ)) != null) {
            View view = cacheItemFetch.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
            aLambdaS597S0200000_21.invoke(view, cacheItemFetch.getCacheType());
            return;
        }
        aLambdaS597S0200000_21.invoke(bulletContainerViewLIZJ, CacheType.NONE);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) throws JSONException {
        ComponentActivity componentActivity;
        C893510Yug c893510Yug;
        Intrinsics.checkNotNullParameter(v, "v");
        this.e.onViewAttachedToWindow(v);
        LIZJ().onEnterForeground();
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.f9552m);
        }
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (c893510Yug = (C893510Yug) this.v.getValue()) != null) {
            c893510Yug.el1(componentActivity, this.w);
        }
        this.j = true;
        if (!this.k) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "show");
            LJIILJJIL("pageScroll", jSONObject, false);
        }
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn != null && c892340Ysn.j) {
            LJIIL();
        }
    }

    public final void LJIIJ(C892340Ysn c892340Ysn) {
        Long lValueOf;
        Long lValueOf2;
        FragmentActivity fragmentActivity;
        LambdaSubscriber lambdaSubscriber = this.f9553t;
        if (lambdaSubscriber != null) {
            lambdaSubscriber.dispose();
        }
        this.y.LIZ(Long.valueOf(System.currentTimeMillis()));
        C896890Z0i c896890Z0i = this.y;
        String str = c892340Ysn.b;
        Boolean bool = null;
        if (str != null) {
            lValueOf = Long.valueOf(C894450YwC.LIZIZ(str));
        } else {
            lValueOf = null;
        }
        c896890Z0i.LIZLLL(lValueOf);
        C896890Z0i c896890Z0i2 = this.y;
        String str2 = c892340Ysn.b;
        if (str2 != null) {
            lValueOf2 = Long.valueOf(C894450YwC.LIZ(str2));
        } else {
            lValueOf2 = null;
        }
        c896890Z0i2.LIZJ(lValueOf2);
        C896890Z0i c896890Z0i3 = this.y;
        String str3 = c892340Ysn.b;
        if (str3 != null) {
            Context context = this.a;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            VisualSearchResultViewModel visualSearchResultViewModelLIZ = C837900WnB.LIZ(fragmentActivity);
            if (visualSearchResultViewModelLIZ != null) {
                bool = visualSearchResultViewModelLIZ.fl1(str3).LJIILJJIL;
            }
        }
        c896890Z0i3.LIZIZ(bool);
        this.e.Ug();
        this.z = c892340Ysn;
        this.k = c892340Ysn.q;
        this.s = false;
        this.q = false;
        this.p = false;
        this.r++;
        long j = c892340Ysn.n;
        if (j > 0) {
            this.f9553t = (LambdaSubscriber) Flowable.LJJIL(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this, 124), 9));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) throws JSONException {
        Intrinsics.checkNotNullParameter(v, "v");
        this.e.onViewDetachedFromWindow(v);
        LIZJ().onEnterBackground();
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.f9552m);
        }
        C1318760kJT c1318760kJT = (C1318760kJT) this.v.getValue();
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this.w);
        }
        this.j = false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "hide");
        LJIILJJIL("pageScroll", jSONObject, false);
        C892340Ysn c892340Ysn = this.z;
        if (c892340Ysn != null && c892340Ysn.h) {
            if (c892340Ysn.i) {
                Lazy<List<WeakReference<C0IPQ>>> lazy = ByteSyncPersistDataManager.LIZ;
                Object listener = this.u.getValue();
                Intrinsics.checkNotNullParameter(listener, "listener");
                Iterator<WeakReference<C0IPQ>> it2 = ByteSyncPersistDataManager.LIZ.getValue().iterator();
                while (it2.hasNext()) {
                    WeakReference<C0IPQ> next = it2.next();
                    if (listener == next.get() || next.get() == null) {
                        it2.remove();
                    }
                }
                return;
            }
            TransmitHandler transmitHandler = BytesyncStreamDataManager.LIZ;
            BytesyncStreamDataManager.LIZIZ((SearchWebViewContainer$byteSyncStreamDataListener$2$1) this.u.getValue());
        }
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    @Override // X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) throws JSONException {
        int iIntValue;
        int iLJJJJZ;
        Pair<Integer, Integer> pairLJJJLIIL;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(bridge, XScrollSearchCardToTopMethod.class)) {
            Object obj = param.get("offset");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            Object obj2 = param.get("animation");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            int iOptInt = param.optInt("needCompletionCallback", 0);
            Object obj3 = param.get("callback");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.ies.xbridge.model.idl.CompletionBlock<com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl.AbsScrollSearchCardToTopMethodIDL.ScrollSearchCardToTopResultModel>");
            final CompletionBlock completionBlock = (CompletionBlock) obj3;
            if (iOptInt > 0) {
                int iLIZLLL = C850710XIs.LIZLLL(this.f.getTop());
                InterfaceC889500YoD interfaceC889500YoD = this.b;
                if (interfaceC889500YoD != null && (pairLJJJLIIL = interfaceC889500YoD.LJJJLIIL()) != null) {
                    iIntValue = pairLJJJLIIL.getFirst().intValue();
                } else {
                    iIntValue = 0;
                }
                InterfaceC889500YoD interfaceC889500YoD2 = this.b;
                if (interfaceC889500YoD2 != null) {
                    iLJJJJZ = interfaceC889500YoD2.LJJJJZ();
                } else {
                    iLJJJJZ = 0;
                }
                if (iLIZLLL - (iIntValue + iLJJJJZ) == (-fFloatValue)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC893120Yu3.class)), null, 2, null);
                    return;
                } else {
                    InterfaceC889500YoD interfaceC889500YoD3 = this.b;
                    if (interfaceC889500YoD3 != null) {
                        interfaceC889500YoD3.LJI(new OnScrollListenerOnce() { // from class: X.0YtL
                            @Override // com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce
                            public final boolean shouldRemove(int i) {
                                return i == 0;
                            }

                            @Override // com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce
                            public final void onScrollStateChanged(int i) {
                                if (i == 0) {
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC893120Yu3.class)), null, 2, null);
                                }
                            }
                        });
                    }
                }
            }
            C892340Ysn c892340Ysn = this.z;
            if (c892340Ysn == null) {
                return;
            }
            int i = c892340Ysn.f2644m;
            if (zBooleanValue) {
                InterfaceC889500YoD interfaceC889500YoD4 = this.b;
                if (interfaceC889500YoD4 == null) {
                    return;
                }
                interfaceC889500YoD4.LIZ(i, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            InterfaceC889500YoD interfaceC889500YoD5 = this.b;
            if (interfaceC889500YoD5 == null) {
                return;
            }
            interfaceC889500YoD5.scrollToPositionWithOffset(i, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        if (!Intrinsics.areEqual(bridge, XGetCardTopScreenOffsetMethod.class)) {
            return;
        }
        Object obj4 = param.get("callback");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.bytedance.ies.xbridge.model.idl.CompletionBlock<com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl.AbsGetCardTopScreenOffsetMethodIDL.GetCardTopScreenOffsetResultModel>");
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.f, iArr);
        int i2 = iArr[1];
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC892710YtO.class));
        ((InterfaceC892710YtO) xBaseModelCreateXModel).setOffset(Integer.valueOf(i2));
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) obj4, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    public final void LJIILJJIL(String eventName, JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.h).add(new C896870Z0g(eventName, params, z));
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00e9  */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Z0e] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Z0d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchWebViewContainer(android.content.Context r8, X.InterfaceC889500YoD r9, X.C788990UqU r10, com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r11) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer.<init>(android.content.Context, X.0YoD, X.0UqU, com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext):void");
    }
}
