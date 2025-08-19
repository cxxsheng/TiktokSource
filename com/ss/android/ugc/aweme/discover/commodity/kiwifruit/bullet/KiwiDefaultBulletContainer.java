package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import X.AbstractC895030Yx8;
import X.C0Y1F;
import X.C0YD0;
import X.C1181120gjT;
import X.C1193130h2q;
import X.C1527330pjs;
import X.C1532150pre;
import X.C2291071EfG;
import X.C786990UnG;
import X.C876030YIc;
import X.C883510YeY;
import X.C892520Yt5;
import X.C892770YtU;
import X.C892800YtX;
import X.C892920Ytj;
import X.C894810Ywm;
import X.C894820Ywn;
import X.C894860Ywr;
import X.C894870Yws;
import X.C894930Ywy;
import X.C899040Z8p;
import X.InterfaceC373400Edj;
import X.InterfaceC892990Ytq;
import X.InterfaceC893040Ytv;
import X.InterfaceC895160YxL;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.bullet.utils.JsonExtKt;
import com.ss.android.ugc.aweme.commercialize.delegate.SearchAdBulletDelegate;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardDelayConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardDelayExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchEnablePreserveData;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDataCache;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.search.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.performance.async.rv.AsyncViewHolderHelper;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public abstract class KiwiDefaultBulletContainer implements InterfaceC893040Ytv, IBulletLifeCycle, View.OnAttachStateChangeListener, InterfaceC373400Edj, InterfaceC892990Ytq, InterfaceC895160YxL, ByteXGenericLifecycleObserver {
    public final List<String> A;
    public ILynxClientDelegate B;
    public final BulletWrapperView a;
    public int b;
    public String c;
    public Integer d;
    public Uri e;
    public String f;
    public final FragmentActivity g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public IKitViewService f9395m;
    public boolean n;
    public Integer o;
    public LogPbBean p;
    public DynamicPatch q;
    public AbstractC895030Yx8 r;
    public final List<IEvent> s;

    /* renamed from: t, reason: collision with root package name */
    public final SearchAdBulletDelegate f9396t;
    public final MultiColumnViewModel u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public String z;

    public void LIZLLL(DynamicPatch dynamicPatch) {
    }

    public void LJFF() {
    }

    public abstract JSONObject LJIIJJI();

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIILLIIL(int i) {
    }

    public void LJIIZILJ(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJIJ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public void LJIJI(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    public void LJIJJ() {
    }

    public void LJIJJLI() {
    }

    public void LJJ() {
    }

    public void LJJI() {
    }

    public void LJJIFFI() {
    }

    public void LJJIII(boolean z) {
    }

    public void LJJIIJ() {
    }

    public void LJJIIJZLJL() {
    }

    public void LJJIIZ() {
    }

    public void LJJIIZI() {
    }

    public void LJJIJ() {
    }

    public void LJJIJIIJI() {
    }

    public void LJJIJIIJIL() {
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
        return this.B;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        LJJJ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.c != null) {
            LJJIZ();
        }
    }

    private final boolean LJIILIIL() {
        LynxView lynxView;
        IKitViewService iKitViewService = this.f9395m;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && lynxView.getLynxContext() != null) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0Ywi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CharSequence text;
                    String str;
                    String str2;
                    AppCompatTextView appCompatTextView;
                    BulletContainerView bulletContainerView = this.a.a.getBulletContainerView();
                    if (bulletContainerView != null) {
                        KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                        int childCount = bulletContainerView.getChildCount();
                        AppCompatTextView appCompatTextView2 = null;
                        for (int i = 1; i < childCount; i++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletContainerView, i);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DebugTagTextView) {
                                    appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                } else {
                                    appCompatTextView = null;
                                }
                                appCompatTextView2 = appCompatTextView;
                                if (appCompatTextView2 != null) {
                                    break;
                                }
                            }
                        }
                        if (appCompatTextView2 == null || (text = appCompatTextView2.getText()) == null) {
                            text = "";
                        }
                        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
                        String strReplace = new Regex("【.*】").replace(text, "");
                        if (!kiwiDefaultBulletContainer.w) {
                            str = "";
                        } else {
                            str = "async";
                        }
                        if (kiwiDefaultBulletContainer.v) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strReplace);
                            sb.append("【fromCache ");
                            sb.append(str);
                            sb.append((char) 12305);
                            strReplace = StringBuilderCache.release(sb);
                        } else if (!Intrinsics.areEqual(kiwiDefaultBulletContainer.z, "")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strReplace);
                            sb2.append((char) 12304);
                            sb2.append(kiwiDefaultBulletContainer.z);
                            sb2.append(' ');
                            sb2.append(str);
                            sb2.append((char) 12305);
                            strReplace = StringBuilderCache.release(sb2);
                        }
                        if (kiwiDefaultBulletContainer.h) {
                            if (kiwiDefaultBulletContainer.i) {
                                str2 = "hydrate";
                            } else {
                                str2 = "ssr";
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strReplace);
                            sb3.append((char) 12304);
                            sb3.append(str2);
                            sb3.append((char) 12305);
                            strReplace = StringBuilderCache.release(sb3);
                        }
                        if (kiwiDefaultBulletContainer.x) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strReplace);
                            sb4.append("【fromAsync】");
                            strReplace = StringBuilderCache.release(sb4);
                        }
                        if (appCompatTextView2 != null) {
                            appCompatTextView2.setText(strReplace);
                        }
                    }
                }
            });
        }
    }

    public void LJJIJLIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "show");
        LJJIJL("pageScroll", jSONObject);
    }

    public final void LJJIZ() {
        if (this.k || !this.l || TextUtils.equals(this.j, "viewAppear")) {
            return;
        }
        LJJIJL("viewAppear", new JSONObject());
        this.j = "viewAppear";
    }

    public final void LJJJ() {
        if (TextUtils.equals(this.j, "viewDisappear")) {
            return;
        }
        LJJIJL("viewDisappear", new JSONObject());
        this.j = "viewDisappear";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        LJJIJIIJIL();
    }

    public final void LIZJ() {
        LynxView lynxView;
        String imprId;
        ItemMobParam itemMobParam;
        LogPbBean logPbBean;
        IKitViewService iKitViewService = this.f9395m;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            LogPbBean logPbBean2 = this.p;
            if ((logPbBean2 == null || (imprId = logPbBean2.getImprId()) == null) && (c0yd0LIZIZ == null || (itemMobParam = c0yd0LIZIZ.LIZLLL) == null || (logPbBean = itemMobParam.LJIILL) == null || (imprId = logPbBean.getImprId()) == null)) {
                imprId = "";
            }
            instance.LIZ(lynxView, "log_id", imprId);
        }
    }

    public final void LJI() throws JSONException {
        Object params;
        BulletContainerView bulletContainerView;
        if (this.c != null && this.f9395m != null) {
            if (!this.h || ((bulletContainerView = this.a.getBulletContainerView()) != null && bulletContainerView.isLoadSuccess())) {
                for (IEvent iEvent : this.s) {
                    IKitViewService iKitViewService = this.f9395m;
                    if (iKitViewService != null) {
                        String name = iEvent.getName();
                        if (this.n) {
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
                ((ArrayList) this.s).clear();
            }
        }
    }

    public final C894810Ywm LJIIJ() {
        String queryParameter;
        String str;
        String str2;
        boolean z;
        Integer numValueOf;
        int i = this.b;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ == null) {
            return new C894810Ywm();
        }
        DynamicPatch dynamicPatch = c0yd0LIZIZ.LIZ;
        Integer numValueOf2 = null;
        if ((dynamicPatch instanceof SearchDynamicPatch) && dynamicPatch != null) {
            C894810Ywm c894810Ywm = new C894810Ywm();
            Uri uri = this.e;
            if (uri != null) {
                queryParameter = uri.getQueryParameter("channel");
            } else {
                queryParameter = null;
            }
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), queryParameter);
            ItemMobParam itemMobParam = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam != null) {
                str = itemMobParam.LJIIL;
            } else {
                str = null;
            }
            c894810Ywm.LJIIJ(str);
            ItemMobParam itemMobParam2 = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam2 != null) {
                str2 = itemMobParam2.LJFF;
            } else {
                str2 = null;
            }
            c894810Ywm.LJIIJJI(str2);
            c894810Ywm.LJIIIZ(dynamicPatch.getSchema());
            c894810Ywm.LJIIL(Integer.valueOf(i));
            c894810Ywm.LJII(this.d);
            c894810Ywm.LJFF(String.valueOf(latestChannelVersion));
            if (!this.x && !this.w) {
                z = false;
            } else {
                z = true;
            }
            c894810Ywm.LIZIZ(Boolean.valueOf(z));
            c894810Ywm.LJIIIIZZ(Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(this.z)));
            c894810Ywm.LIZJ(Boolean.valueOf(this.v));
            ItemMobParam itemMobParam3 = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam3 != null) {
                numValueOf = Integer.valueOf(itemMobParam3.LJJIJLIJ);
            } else {
                numValueOf = null;
            }
            c894810Ywm.LJ(numValueOf);
            ItemMobParam itemMobParam4 = c0yd0LIZIZ.LIZLLL;
            if (itemMobParam4 != null) {
                numValueOf2 = Integer.valueOf(itemMobParam4.LJJIL);
            }
            c894810Ywm.LJI(numValueOf2);
            return c894810Ywm;
        }
        return new C894810Ywm();
    }

    public final void LJJIJIL() {
        DynamicPatch dynamicPatch;
        if (!this.h || this.i || (dynamicPatch = this.q) == null || !dynamicPatch.getIsSSR()) {
            return;
        }
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("DefaultBulletContainer.renderLynxSSRHydrate");
        LJJI();
        BulletContainerView bulletContainerView = this.a.getBulletContainerView();
        if (bulletContainerView != null) {
            String rawData = dynamicPatch.getRawData();
            System.currentTimeMillis();
            Map<Object, Object> map = TemplateData.fromString(rawData).toMap();
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map<String, ? extends Object> mapAsMutableMap = TypeIntrinsics.asMutableMap(map);
            JSONObject jSONObjectLJIIJJI = LJIIJJI();
            Iterator<String> itKeys = jSONObjectLJIIJJI.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                mapAsMutableMap.put(next, jSONObjectLJIIJJI.get(next));
            }
            System.currentTimeMillis();
            String str = dynamicPatch.hydrateSource;
            if (str != null && str.length() != 0) {
                this.i = true;
                LJIJJLI();
                byte[] bArrLIZ = C894930Ywy.LIZ(dynamicPatch.hydrateSource);
                LJIJJ();
                if (bArrLIZ != null) {
                    String schema = dynamicPatch.hydrateUrl;
                    if (schema == null && (schema = dynamicPatch.getSchema()) == null) {
                        schema = "";
                    }
                    bulletContainerView.renderSSRHydrate(bArrLIZ, schema, mapAsMutableMap);
                }
            } else {
                String str2 = dynamicPatch.hydrateUrl;
                if (str2 != null && str2.length() != 0) {
                    this.i = true;
                    String str3 = dynamicPatch.hydrateUrl;
                    Intrinsics.checkNotNull(str3);
                    BulletCardView.renderSSRHydrate$default(bulletContainerView, str3, mapAsMutableMap, null, 4, null);
                }
            }
            LIZ();
        }
        LJJ();
        SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIL("DefaultBulletContainer.renderLynxSSRHydrate");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.B = iLynxClientDelegate;
    }

    @Subscribe
    public final void onEvent(C786990UnG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJIJL(event.LIZ, event.LIZIZ);
    }

    @Subscribe
    public final void onUpdateCollectStatusEvent(C892920Ytj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        new JSONObject();
        throw null;
    }

    @Subscribe
    public final void onEvent(C892800YtX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.c)) {
            ItemListChangeViewRefHolder.LIZ.LIZJ(this);
        }
        LJIIZILJ(event);
    }

    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!this.k) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJJIJL("pageScroll", jSONObject);
        }
        this.k = true;
    }

    public final void LJJJI(IKitViewService iKitViewService) {
        String sessionId;
        this.f9395m = iKitViewService;
        String str = this.c;
        if (str != null) {
            SearchBulletDataCache.LIZ(str);
        }
        LIZJ();
        if (iKitViewService != null && (sessionId = iKitViewService.getSessionId()) != null) {
            DynamicPatch dynamicPatch = this.q;
            if (dynamicPatch != null && dynamicPatch.getIsSSR()) {
                Lazy lazy = SearchBulletDataCache.LIZ;
                DynamicPatch dynamicPatch2 = this.q;
                if (dynamicPatch2 != null) {
                    ((HashMap) SearchBulletDataCache.LIZ.getValue()).put(sessionId, dynamicPatch2);
                }
            }
            this.c = sessionId;
        }
    }

    @Subscribe
    public final void onEvent(C894860Ywr event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            Integer num = event.LIZJ;
            if (num != null) {
                if (num.intValue() != this.b) {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(event.LIZ, event.LIZIZ);
            LJJIJL("search_performance", jSONObject);
        }
    }

    public KiwiDefaultBulletContainer(BulletWrapperView itemView) {
        MultiColumnViewModel multiColumnViewModel;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = -1;
        Lazy lazy = SearchTools.LIZ;
        FragmentActivity fragmentActivityLJIIIIZZ = SearchTools.LJIIIIZZ(itemView.getContext());
        this.g = fragmentActivityLJIIIIZZ;
        this.k = true;
        this.l = true;
        this.o = 2;
        this.s = new ArrayList();
        SearchAdBulletDelegate searchAdBulletDelegate = new SearchAdBulletDelegate();
        this.f9396t = searchAdBulletDelegate;
        if (MixMultiColumnExperiment.LIZIZ && (itemView.getContext() instanceof FragmentActivity)) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of((FragmentActivity) context).get(MultiColumnViewModel.class);
        } else {
            multiColumnViewModel = null;
        }
        this.u = multiColumnViewModel;
        this.z = "";
        this.A = new ArrayList();
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            if (fragmentActivityLJIIIIZZ != null && (lifecycle = fragmentActivityLJIIIIZZ.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        } else {
            SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0Yww
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle2;
                    FragmentActivity fragmentActivity = this.a.g;
                    if (fragmentActivity != null && (lifecycle2 = fragmentActivity.getLifecycle()) != null) {
                        lifecycle2.addObserver(this.a);
                    }
                }
            });
        }
        itemView.addOnAttachStateChangeListener(this);
        EventBusWrapper.register(this);
        searchAdBulletDelegate.LIZ = new ALambdaS958S0100000_21(this, 12);
        this.B = new ILynxClientDelegate.Base() { // from class: X.0Ywf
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
                if (this.a.h) {
                    Lazy lazy2 = SearchTools.LIZ;
                    Handler handlerLJIIJJI = SearchTools.LJIIJJI();
                    final KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                    handlerLJIIJJI.post(new Runnable() { // from class: X.0Yx5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            kiwiDefaultBulletContainer.LJI();
                        }
                    });
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onDataUpdated(IKitViewService iKitViewService) throws JSONException {
                String schema;
                String schema2;
                String imprId;
                super.onDataUpdated(iKitViewService);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("log lifecycle onDataUpdated ");
                sb.append(this.a.d);
                sb.append(' ');
                DynamicPatch dynamicPatch = this.a.q;
                if (dynamicPatch != null) {
                    schema = dynamicPatch.getSchema();
                } else {
                    schema = null;
                }
                sb.append(schema);
                StringBuilderCache.release(sb);
                if (this.a.y && (!((ArrayList) r1.A).isEmpty())) {
                    KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                    Iterator it = ((ArrayList) kiwiDefaultBulletContainer.A).iterator();
                    while (it.hasNext()) {
                        it.next();
                        kiwiDefaultBulletContainer.LJJIJLIJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("log show ");
                        sb2.append(kiwiDefaultBulletContainer.d);
                        sb2.append(' ');
                        sb2.append(kiwiDefaultBulletContainer.b);
                        sb2.append(' ');
                        DynamicPatch dynamicPatch2 = kiwiDefaultBulletContainer.q;
                        if (dynamicPatch2 != null) {
                            schema2 = dynamicPatch2.getSchema();
                        } else {
                            schema2 = null;
                        }
                        sb2.append(schema2);
                        sb2.append(' ');
                        LogPbBean logPbBean = kiwiDefaultBulletContainer.p;
                        if (logPbBean != null) {
                            imprId = logPbBean.getImprId();
                        } else {
                            imprId = null;
                        }
                        sb2.append(imprId);
                        StringBuilderCache.release(sb2);
                    }
                    ((ArrayList) this.a.A).clear();
                    this.a.y = false;
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) throws JSONException {
                String schema;
                String schema2;
                String imprId;
                super.onPageUpdate(iKitViewService);
                this.a.LJJIIJZLJL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("log lifecycle onPageUpdate ");
                sb.append(this.a.d);
                sb.append(' ');
                DynamicPatch dynamicPatch = this.a.q;
                if (dynamicPatch != null) {
                    schema = dynamicPatch.getSchema();
                } else {
                    schema = null;
                }
                sb.append(schema);
                StringBuilderCache.release(sb);
                if (!((ArrayList) this.a.A).isEmpty()) {
                    KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                    Iterator it = ((ArrayList) kiwiDefaultBulletContainer.A).iterator();
                    while (it.hasNext()) {
                        it.next();
                        kiwiDefaultBulletContainer.LJJIJLIJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("log show ");
                        sb2.append(kiwiDefaultBulletContainer.d);
                        sb2.append(' ');
                        sb2.append(kiwiDefaultBulletContainer.b);
                        sb2.append(' ');
                        DynamicPatch dynamicPatch2 = kiwiDefaultBulletContainer.q;
                        if (dynamicPatch2 != null) {
                            schema2 = dynamicPatch2.getSchema();
                        } else {
                            schema2 = null;
                        }
                        sb2.append(schema2);
                        sb2.append(' ');
                        LogPbBean logPbBean = kiwiDefaultBulletContainer.p;
                        if (logPbBean != null) {
                            imprId = logPbBean.getImprId();
                        } else {
                            imprId = null;
                        }
                        sb2.append(imprId);
                        StringBuilderCache.release(sb2);
                    }
                    ((ArrayList) this.a.A).clear();
                }
                this.a.y = false;
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                String msg;
                String strOptString;
                View viewRealView;
                LynxView lynxView;
                Integer numValueOf;
                String queryParameter;
                super.onReceivedError(iKitViewService, lynxError);
                if (lynxError != null && C015B.LIZIZ.contains(Integer.valueOf(lynxError.getCode()))) {
                    return;
                }
                C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
                String queryParameter2 = null;
                if (lynxError != null) {
                    msg = lynxError.getMsg();
                } else {
                    msg = null;
                }
                JSONObject jsonObject = c1192580h1x.jsonObject(msg);
                JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("user_define_info");
                DynamicPatch dynamicPatch = this.a.q;
                if (dynamicPatch == null || (strOptString = dynamicPatch.getCardTypeName()) == null) {
                    strOptString = "";
                }
                String strOptString2 = jsonObject.optString("error", jsonObject.optString("throwable"));
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String strOptString3 = "card";
                String strOptString4 = "catch error";
                if (jSONObjectOptJSONObject != null) {
                    strOptString3 = jSONObjectOptJSONObject.optString("error_category", "card");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    strOptString = jSONObjectOptJSONObject.optString("error_position", strOptString);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    strOptString4 = jSONObjectOptJSONObject.optString(PushMessageHelper.ERROR_TYPE, "catch error");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    strOptString2 = jSONObjectOptJSONObject.optString("error_desc", strOptString2);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                }
                IKitViewService iKitViewService2 = this.a.f9395m;
                if (iKitViewService2 != null) {
                    viewRealView = iKitViewService2.realView();
                } else {
                    viewRealView = null;
                }
                if (viewRealView instanceof LynxView) {
                    lynxView = (LynxView) viewRealView;
                } else {
                    lynxView = null;
                }
                C894820Ywn c894820Ywn = new C894820Ywn();
                KiwiDefaultBulletContainer kiwiDefaultBulletContainer = this.a;
                c894820Ywn.LIZIZ(strOptString3);
                c894820Ywn.LJ(strOptString);
                c894820Ywn.LJFF(strOptString4);
                c894820Ywn.LIZLLL(strOptString2);
                if (lynxError != null) {
                    numValueOf = Integer.valueOf(lynxError.getCode());
                } else {
                    numValueOf = null;
                }
                c894820Ywn.LIZJ(numValueOf);
                c894820Ywn.LJI(Integer.valueOf(kiwiDefaultBulletContainer.h ? 1 : 0));
                StringBuilder sb = StringBuilderCache.get();
                Uri uri = kiwiDefaultBulletContainer.e;
                if (uri != null) {
                    queryParameter = uri.getQueryParameter("channel");
                } else {
                    queryParameter = null;
                }
                sb.append(queryParameter);
                sb.append('/');
                Uri uri2 = kiwiDefaultBulletContainer.e;
                if (uri2 != null) {
                    queryParameter2 = uri2.getQueryParameter("bundle");
                }
                sb.append(queryParameter2);
                c894820Ywn.LJII(StringBuilderCache.release(sb));
                C894810Ywm c894810YwmLJIIJ = this.a.LJIIJ();
                c894810YwmLJIIJ.LIZLLL(jSONObjectOptJSONObject);
                C2291071EfG.LIZJ(lynxView, c894820Ywn, c894810YwmLJIIJ);
            }
        };
    }

    public ContextProviderFactory LJII(LynxInitDataWrapper templateData) {
        int iIntValue;
        DynamicPatch dynamicPatch;
        String imprId;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        if (this.h && (dynamicPatch = this.q) != null && dynamicPatch.getIsSSR()) {
            LJJIJ();
            byte[] bArrLIZ = C894930Ywy.LIZ(dynamicPatch.templateSource);
            LJJIIZI();
            if (bArrLIZ != null) {
                JSONObject jSONObjectLJIIJJI = LJIIJJI();
                LogPbBean logPbBean = this.p;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                jSONObjectLJIIJJI.put("impr_id", imprId);
                contextProviderFactory.registerHolder(C1527330pjs.class, new C1527330pjs(JsonExtKt.toMap(jSONObjectLJIIJJI), bArrLIZ));
            }
        }
        JSONObject jSONObjectLJIIJJI2 = LJIIJJI();
        Iterator<String> itKeys = jSONObjectLJIIJJI2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            templateData.put(next, jSONObjectLJIIJJI2.get(next));
        }
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, templateData);
        contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, this);
        Integer num = this.d;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        contextProviderFactory.registerHolder(C892520Yt5.class, new C892520Yt5(iIntValue, this.b, 4));
        contextProviderFactory.registerHolder(IBulletPerfClient.class, new IBulletPerfClient.Base() { // from class: X.0Yx0
            @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
            public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
                Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                this.LIZ.LJIJI(engineMetrics, bulletMetrics);
            }
        });
        return contextProviderFactory;
    }

    public void onViewAttachedToWindow(View v) {
        String schema;
        String schema2;
        Intrinsics.checkNotNullParameter(v, "v");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("DefaultBulletContainer.onViewAttachedToWindow");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log lifecycle onViewAttachedToWindow ");
        sb.append(this.d);
        sb.append(' ');
        DynamicPatch dynamicPatch = this.q;
        String imprId = null;
        if (dynamicPatch != null) {
            schema = dynamicPatch.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        StringBuilderCache.release(sb);
        if (this.k) {
            if (this.y) {
                ((ArrayList) this.A).add("show");
            } else {
                LJJIJLIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("log show ");
                sb2.append(this.d);
                sb2.append(' ');
                sb2.append(this.b);
                sb2.append(' ');
                DynamicPatch dynamicPatch2 = this.q;
                if (dynamicPatch2 != null) {
                    schema2 = dynamicPatch2.getSchema();
                } else {
                    schema2 = null;
                }
                sb2.append(schema2);
                sb2.append(' ');
                LogPbBean logPbBean = this.p;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                }
                sb2.append(imprId);
                StringBuilderCache.release(sb2);
            }
        }
        this.k = false;
        SearchDynamicTools.LJIIL("DefaultBulletContainer.onViewAttachedToWindow");
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LJJJI(iKitViewService);
        LJJIFFI();
    }

    public void LIZIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJJIL(aweme, null);
        ItemListChangeViewRefHolder.LIZ.LIZLLL(this);
        LJIJ(aweme, enterFrom);
    }

    public final void LJJIJL(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.s).add(new IEvent(name, params) { // from class: X.0YxA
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
        LJI();
    }

    public final void LJJIL(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IKitViewService iKitViewService = this.f9395m;
        if (iKitViewService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scroll_aweme_id", aweme.getAid());
            jSONObject.put("cid", aweme.getChallengeId());
            if (str != null && str.length() != 0) {
                jSONObject.put("close_from", str);
            }
            iKitViewService.sendEvent("updateVideoCloseState", jSONObject);
        }
    }

    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        DynamicPatch dynamicPatch = this.q;
        if (dynamicPatch != null) {
            KitType kitType = null;
            if (iKitViewService != null) {
                viewRealView = iKitViewService.realView();
            } else {
                viewRealView = null;
            }
            if (viewRealView instanceof WebView) {
                this.n = true;
                JSONObject jSONObjectLJIIJJI = LJIIJJI();
                jSONObjectLJIIJJI.put("data", dynamicPatch.getRawData());
                LJJIJL("postLynxCardData", jSONObjectLJIIJJI);
            } else {
                if (iKitViewService != null) {
                    kitType = iKitViewService.getKitType();
                }
                if (kitType == KitType.LYNX) {
                    this.n = false;
                }
            }
        }
        LJI();
        this.f9396t.loadSuccess();
        LIZ();
    }

    public void onLoadFail(Uri uri, Throwable e) {
        View viewRealView;
        LynxView lynxView;
        String cardTypeName;
        String queryParameter;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IKitViewService iKitViewService = this.f9395m;
        String queryParameter2 = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof LynxView) {
            lynxView = (LynxView) viewRealView;
        } else {
            lynxView = null;
        }
        C894820Ywn c894820Ywn = new C894820Ywn();
        c894820Ywn.LIZIZ("card");
        DynamicPatch dynamicPatch = this.q;
        String str = "";
        if (dynamicPatch == null || (cardTypeName = dynamicPatch.getCardTypeName()) == null) {
            cardTypeName = "";
        }
        c894820Ywn.LJ(cardTypeName);
        c894820Ywn.LJFF("lynx card load fail");
        String message = e.getMessage();
        if (message != null) {
            str = message;
        }
        c894820Ywn.LIZLLL(str);
        c894820Ywn.LIZJ(-1);
        c894820Ywn.LJI(Integer.valueOf(this.h ? 1 : 0));
        StringBuilder sb = StringBuilderCache.get();
        Uri uri2 = this.e;
        if (uri2 != null) {
            queryParameter = uri2.getQueryParameter("channel");
        } else {
            queryParameter = null;
        }
        sb.append(queryParameter);
        sb.append('/');
        Uri uri3 = this.e;
        if (uri3 != null) {
            queryParameter2 = uri3.getQueryParameter("bundle");
        }
        sb.append(queryParameter2);
        c894820Ywn.LJII(StringBuilderCache.release(sb));
        C2291071EfG.LIZJ(lynxView, c894820Ywn, LJIIJ());
        this.a.LIZLLL();
        this.f9396t.LIZ(e);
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
                DynamicPatch dynamicPatch = this.q;
                double width = 0.0d;
                if (dynamicPatch != null) {
                    height = dynamicPatch.getHeight();
                } else {
                    height = 0.0d;
                }
                layoutParams.height = UnitUtils.dp2px(height);
                ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                DynamicPatch dynamicPatch2 = this.q;
                if (dynamicPatch2 != null) {
                    width = dynamicPatch2.getWidth();
                }
                layoutParams2.width = UnitUtils.dp2px(width);
            }
        }
    }

    public boolean LJ(DynamicPatch dynamicPatch, Integer num, LogPbBean logPbBean) {
        String cardTypeName;
        Integer numValueOf;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        boolean isSSR;
        String schema;
        BulletContainerWithData bulletContainerWithData;
        boolean zLIZIZ;
        NextLiveData<C883510YeY> nextLiveDataFl12;
        Integer numValueOf2;
        String queryParameter;
        String queryParameter2;
        View viewRealView;
        LynxView lynxView;
        String schema2;
        String schema3;
        int i;
        if (dynamicPatch != null) {
            cardTypeName = dynamicPatch.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        if (Intrinsics.areEqual(cardTypeName, UGCMonitor.TYPE_VIDEO)) {
            Lazy lazy = SearchCardDelayExperiment.LIZIZ;
            if (((SearchCardDelayConfig) lazy.getValue()).getLynxVideoCardDelay() > 0) {
                Thread.sleep(((SearchCardDelayConfig) lazy.getValue()).getLynxVideoCardDelay());
            }
        }
        if (SearchMultiColumnOptV1.LIZ()) {
            if (C0Y1F.LIZIZ(null)) {
                i = 2;
            } else {
                i = 1;
            }
            numValueOf = Integer.valueOf(i);
        } else {
            MultiColumnViewModel multiColumnViewModel = this.u;
            if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
                numValueOf = Integer.valueOf(value.LIZ);
            } else {
                numValueOf = null;
            }
        }
        if (this.q == dynamicPatch && Intrinsics.areEqual(this.o, numValueOf)) {
            IKitViewService iKitViewService = this.f9395m;
            if (iKitViewService != null) {
                iKitViewService.onShow();
            }
            return false;
        }
        this.o = numValueOf;
        this.p = logPbBean;
        this.q = dynamicPatch;
        this.d = num;
        this.x = AsyncViewHolderHelper.useAsync(this.a.hashCode());
        LJFF();
        if (dynamicPatch != null) {
            isSSR = dynamicPatch.getIsSSR();
        } else {
            isSSR = false;
        }
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("DefaultBulletContainer.load");
        this.h = isSSR;
        if (isSSR) {
            this.i = false;
        }
        if (this.x) {
            LJIILJJIL();
        }
        this.v = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUsePreloadView ");
        sb.append(this.d);
        sb.append(' ');
        if (dynamicPatch != null) {
            schema = dynamicPatch.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        StringBuilderCache.release(sb);
        if (!LJIILIIL()) {
            C1193130h2q c1193130h2q = C1193130h2q.a;
            if (dynamicPatch != null) {
                schema3 = dynamicPatch.getSchema();
            } else {
                schema3 = null;
            }
            c1193130h2q.getClass();
            C894870Yws c894870YwsLJ = C1193130h2q.LJ(schema3);
            if (c894870YwsLJ != null) {
                BulletContainerView bulletView = c894870YwsLJ.LIZ;
                BulletWrapperView bulletWrapperView = this.a;
                bulletWrapperView.getClass();
                Intrinsics.checkNotNullParameter(bulletView, "bulletView");
                BulletContainerView bulletContainerView = bulletWrapperView.getBulletContainerView();
                if (bulletContainerView != null) {
                    bulletContainerView.release();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(bulletWrapperView);
                bulletWrapperView.LIZ(bulletView);
                LJJJI(bulletView.getKitView());
                this.v = true;
                this.w = c894870YwsLJ.LIZIZ;
                LJIILL();
            }
        }
        BulletContainerView bulletContainerView2 = this.a.getBulletContainerView();
        if (bulletContainerView2 != null && dynamicPatch != null) {
            this.f9396t.LIZIZ(dynamicPatch, this.a, null);
            String schema4 = dynamicPatch.getSchema();
            if (schema4 != null) {
                BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                    String rawData = dynamicPatch.getRawData();
                    if (rawData == null) {
                        rawData = "";
                    }
                    LynxInitDataWrapper lynxInitDataWrapperFromString = companion.fromString(rawData);
                    AbstractC895030Yx8 abstractC895030Yx8 = this.r;
                    if (abstractC895030Yx8 != null) {
                        abstractC895030Yx8.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, dynamicPatch.getRawData());
                    }
                    if (SearchEnablePreserveData.LIZ() || Intrinsics.areEqual(this.f, "experience") || ((schema2 = dynamicPatch.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema2, (CharSequence) "fe_enable_preserve_data", false, 2, (Object) null))) {
                        if (dynamicPatch.getBulletContainerWithData() != null) {
                            DynamicPatch.IBulletContainerWithData bulletContainerWithData2 = dynamicPatch.getBulletContainerWithData();
                            if ((bulletContainerWithData2 instanceof BulletContainerWithData) && (bulletContainerWithData = (BulletContainerWithData) bulletContainerWithData2) != null) {
                                bulletContainerWithData.bindView(bulletContainerView2, lynxInitDataWrapperFromString);
                            }
                        } else {
                            BulletContainerWithData bulletContainerWithData3 = new BulletContainerWithData();
                            bulletContainerWithData3.bindView(bulletContainerView2, lynxInitDataWrapperFromString);
                            dynamicPatch.setBulletContainerWithData(bulletContainerWithData3);
                        }
                    }
                    Bundle bundleLIZ = C899040Z8p.LIZ(true, this.x, dynamicPatch.getCardTypeName(), Integer.valueOf(bulletContainerView2.getWidth()), 0, false, 112);
                    ContextProviderFactory contextProviderFactoryLJII = LJII(lynxInitDataWrapperFromString);
                    String str = this.f;
                    if (SearchMultiColumnOptV1.LIZ()) {
                        zLIZIZ = C0Y1F.LIZIZ(null);
                    } else {
                        MultiColumnViewModel multiColumnViewModel2 = this.u;
                        if (multiColumnViewModel2 != null && (nextLiveDataFl12 = multiColumnViewModel2.fl1()) != null) {
                            nextLiveDataFl12.getValue();
                        }
                        zLIZIZ = false;
                    }
                    Uri uriLJFF = SearchDynamicTools.LIZ.LJFF(dynamicPatch, str, zLIZIZ, null, null);
                    this.e = uriLJFF;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("current schema: ");
                    sb2.append(schema4);
                    sb2.append(", schema: ");
                    sb2.append(dynamicPatch.getSchema());
                    sb2.append(", oldToNew: ");
                    sb2.append(uriLJFF);
                    sb2.append(",canReload: ");
                    sb2.append(false);
                    sb2.append(",useCachedView: ");
                    sb2.append(this.v);
                    sb2.append(",hasLynxView: ");
                    sb2.append(LJIILIIL());
                    sb2.append(",reloadMethod: ");
                    sb2.append(0);
                    sb2.append(", useSSR: ");
                    sb2.append(isSSR);
                    C1181120gjT.LIZLLL("DefaultBulletContainer", StringBuilderCache.release(sb2));
                    LJJIII(isSSR);
                    if (this.v && LJIILIIL()) {
                        this.z = "fromUpdate";
                        bulletContainerView2.reload(contextProviderFactoryLJII, this);
                        this.y = true;
                        if (this.w) {
                            IKitViewService iKitViewService2 = this.f9395m;
                            if (iKitViewService2 != null) {
                                viewRealView = iKitViewService2.realView();
                            } else {
                                viewRealView = null;
                            }
                            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                                lynxView.syncFlush();
                            }
                        }
                        LJJIIZ();
                    } else {
                        this.z = "";
                        this.w = false;
                        this.v = false;
                        bulletContainerView2.loadUri(uriLJFF, bundleLIZ, contextProviderFactoryLJII, this);
                        if (isSSR) {
                            LJJIJIIJI();
                            Integer hydrateType = dynamicPatch.getHydrateType();
                            if (hydrateType != null && hydrateType.intValue() != 1 && hydrateType.intValue() == 2) {
                                final KiwiBaseBulletDelegate kiwiBaseBulletDelegate = (KiwiBaseBulletDelegate) this;
                                TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0Yx1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        KiwiDefaultBulletContainer kiwiDefaultBulletContainer = kiwiBaseBulletDelegate;
                                        if (!kiwiDefaultBulletContainer.k) {
                                            kiwiDefaultBulletContainer.LJJIJIL();
                                        }
                                    }
                                });
                            } else {
                                LJJIJIL();
                            }
                        }
                    }
                    LIZJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    Lazy lazy2 = SearchTools.LIZ;
                    FragmentActivity fragmentActivityLJIIIZ = SearchTools.LJIIIZ(this.a);
                    if (fragmentActivityLJIIIZ != null) {
                        numValueOf2 = Integer.valueOf(fragmentActivityLJIIIZ.hashCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb3.append(numValueOf2);
                    sb3.append('-');
                    Uri uri = this.e;
                    if (uri != null) {
                        queryParameter = uri.getQueryParameter("channel");
                    } else {
                        queryParameter = null;
                    }
                    sb3.append(queryParameter);
                    sb3.append('-');
                    Uri uri2 = this.e;
                    if (uri2 != null) {
                        queryParameter2 = uri2.getQueryParameter("bundle");
                    } else {
                        queryParameter2 = null;
                    }
                    sb3.append(queryParameter2);
                    LJIILLIIL(C899040Z8p.LIZIZ(StringBuilderCache.release(sb3)));
                    LIZ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("loadTime: ");
                    sb4.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    StringBuilderCache.release(sb4);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.kiw1.bul.kiw5", "lo", "java/lang/Exception", ProfileManager.VERSION);
                    onLoadFail(BulletUriBuilder.oldToNew(schema4), e);
                    this.a.LIZLLL();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        LJJIIJ();
        SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIL("DefaultBulletContainer.load");
        return true;
    }
}
