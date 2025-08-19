package com.ss.android.ugc.aweme.discover.mixfeed.ui;

import X.C0YT9;
import X.C1176270gbe;
import X.C1178580gfN;
import X.C1192970h2a;
import X.C1193130h2q;
import X.C1193150h2s;
import X.C1193190h2w;
import X.C1541590q6s;
import X.C164400dL;
import X.C1972707hK;
import X.C877980YPp;
import X.C882420Ycn;
import X.C892520Yt5;
import X.C892770YtU;
import X.C894790Ywk;
import X.C894870Yws;
import X.C895530Yxw;
import X.C899040Z8p;
import X.InterfaceC893040Ytv;
import X.InterfaceC895160YxL;
import X.InterfaceC895170YxM;
import X.InterfaceC895180YxN;
import Y.ACallableS12S1100000_21;
import Y.ACallableS408S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.LogData;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.discover.model.EasterEggConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchLynxViewHolder implements IBulletLifeCycle, InterfaceC893040Ytv, InterfaceC895180YxN, InterfaceC895160YxL, ByteXGenericLifecycleObserver {
    public final View a;
    public C0YT9 b;
    public C894790Ywk c;
    public String d;
    public String e;
    public SearchResultParam f;
    public Aweme g;
    public int h;
    public boolean i;
    public IKitViewService j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<IEvent> f9433m;
    public boolean n;
    public boolean o;
    public final SearchDynamicPatch p;
    public ILynxClientDelegate q;
    public final Lazy r;
    public final Lazy s;

    @Override // X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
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
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.q;
    }

    public final LynxCardLoadDurationHelper LJFF() {
        return (LynxCardLoadDurationHelper) this.r.getValue();
    }

    public final BulletContainerView LIZJ() {
        View view = this.a;
        if (!(view instanceof ViewGroup) || ((ViewGroup) view).getChildCount() <= 0) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) this.a, 0);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BulletContainerView)) {
            return null;
        }
        return (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    public final void onViewAttachedToWindow() {
        if (this.a.getVisibility() != 0) {
            return;
        }
        C1192970h2a.LIZ(this.a, new Runnable() { // from class: X.0Yhr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SearchLynxViewHolder searchLynxViewHolder = this.a;
                if (searchLynxViewHolder.l) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "show");
                    searchLynxViewHolder.LJI("pageScroll", jSONObject);
                }
                this.a.l = false;
            }
        });
    }

    public final void hide() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide: ");
        sb.append(this.h);
        sb.append(' ');
        C894790Ywk c894790Ywk = this.c;
        if (c894790Ywk != null) {
            str = c894790Ywk.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        this.a.setVisibility(8);
    }

    @Override // X.InterfaceC895180YxN
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy: ");
        sb.append(this.h);
        sb.append(' ');
        C894790Ywk c894790Ywk = this.c;
        if (c894790Ywk != null) {
            str = c894790Ywk.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        BulletContainerView bulletContainerViewLIZJ = LIZJ();
        if (bulletContainerViewLIZJ != null) {
            bulletContainerViewLIZJ.release();
        }
    }

    public final void onViewDetachedFromWindow() {
        if (this.a.getVisibility() != 0) {
            return;
        }
        if (!this.l) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "hide");
            LJI("pageScroll", jSONObject);
        }
        this.l = true;
    }

    public final void LIZIZ() throws JSONException {
        Object params;
        if (this.k != null && this.j != null) {
            for (IEvent iEvent : this.f9433m) {
                IKitViewService iKitViewService = this.j;
                if (iKitViewService != null) {
                    String name = iEvent.getName();
                    if (this.n) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 1);
                        jSONObject.put("reactId", this.k);
                        jSONObject.put("data", iEvent.getParams());
                        params = jSONObject;
                    } else {
                        params = iEvent.getParams();
                    }
                    iKitViewService.sendEvent(name, params);
                }
            }
            ((ArrayList) this.f9433m).clear();
        }
    }

    public final void onViewRecycled() {
        String str;
        BulletContainerView bulletContainerViewLIZJ;
        ViewGroup viewGroup;
        C894790Ywk c894790Ywk = this.c;
        if (c894790Ywk == null || (str = c894790Ywk.LIZ) == null || (bulletContainerViewLIZJ = LIZJ()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "recycled");
        LJI("pageScroll", jSONObject);
        if (!C164400dL.LIZ) {
            bulletContainerViewLIZJ.removeLifeCycleListener(this);
        }
        ViewParent parent = bulletContainerViewLIZJ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bulletContainerViewLIZJ);
        }
        C1193190h2w c1193190h2w = C1193150h2s.LIZ;
        C1193150h2s.LIZIZ(str, new C894870Yws(bulletContainerViewLIZJ, false, false));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewRecycled: ");
        sb.append(this.h);
        sb.append(' ');
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    public final JSONObject LJ() throws JSONException {
        String strLIZLLL;
        String keyword;
        String requestId;
        float f;
        Float fValueOf;
        long j;
        EasterEggConfig easterEggConfig;
        LogData logData;
        EasterEggConfig easterEggConfig2;
        Integer numValueOf;
        SearchCommonMobParam searchCommonMobParamLJII;
        JSONObject jSONObject = new JSONObject();
        C894790Ywk c894790Ywk = this.c;
        if (c894790Ywk != null && (easterEggConfig2 = c894790Ywk.LJIIIZ) != null && (numValueOf = Integer.valueOf(easterEggConfig2.getTabIndex())) != null) {
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(numValueOf.intValue())) != null) {
                strLIZLLL = searchCommonMobParamLJII.LIZ;
            } else {
                strLIZLLL = null;
            }
        } else {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        jSONObject.put("searchId", strLIZLLL);
        SearchResultParam searchResultParam = this.f;
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        jSONObject.put("keyword", keyword);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme = this.g;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject.put("logPb", c882420Ycn.LIZIZ(requestId));
        jSONObject.put("preIndex", -1);
        jSONObject.put("scrollIndex", -1);
        jSONObject.put("rank", this.h);
        jSONObject.put("reactId", this.k);
        jSONObject.put("screenWidth", UIUtils.getScreenWidth(this.a.getContext()));
        Context context = this.a.getContext();
        C894790Ywk c894790Ywk2 = this.c;
        float f2 = 0.0f;
        if (c894790Ywk2 != null) {
            f = c894790Ywk2.LJFF;
        } else {
            f = 0.0f;
        }
        jSONObject.put("video_width", UIUtils.px2dip(context, f));
        Context context2 = this.a.getContext();
        C894790Ywk c894790Ywk3 = this.c;
        if (c894790Ywk3 != null) {
            f2 = c894790Ywk3.LJI;
        }
        jSONObject.put("video_height", UIUtils.px2dip(context2, f2));
        if (this.c != null) {
            fValueOf = Float.valueOf(r0.LJII);
        } else {
            fValueOf = null;
        }
        jSONObject.put("video_left_margin", fValueOf);
        C894790Ywk c894790Ywk4 = this.c;
        if (c894790Ywk4 != null) {
            j = c894790Ywk4.LJIIIIZZ;
        } else {
            j = 0;
        }
        jSONObject.put("native_init_time", j);
        SearchJson searchJson = SearchJson.LIZ;
        C894790Ywk c894790Ywk5 = this.c;
        if (c894790Ywk5 != null) {
            easterEggConfig = c894790Ywk5.LJIIIZ;
        } else {
            easterEggConfig = null;
        }
        searchJson.getClass();
        jSONObject.put("easter_egg_config", SearchJson.LIZ(null, easterEggConfig));
        C894790Ywk c894790Ywk6 = this.c;
        if (c894790Ywk6 != null) {
            logData = c894790Ywk6.LJIIJ;
        } else {
            logData = null;
        }
        jSONObject.put("log_data", SearchJson.LIZ(null, logData));
        return jSONObject;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.q = iLynxClientDelegate;
    }

    @Override // X.InterfaceC895160YxL
    public final void LIZLLL(DynamicPatch dynamicPatch) {
        LJFF().LJIIIZ("onReuseStart");
        LJFF().LJII(dynamicPatch);
    }

    public SearchLynxViewHolder(View itemView) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        Lazy lazy = SearchTools.LIZ;
        FragmentActivity fragmentActivityLJIIIIZZ = SearchTools.LJIIIIZZ(itemView.getContext());
        this.d = "";
        this.e = "";
        this.h = -1;
        this.l = true;
        this.f9433m = new ArrayList();
        this.p = new SearchDynamicPatch();
        if (fragmentActivityLJIIIIZZ != null && (lifecycle = fragmentActivityLJIIIIZZ.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.q = new ILynxClientDelegate.Base() { // from class: X.0Ywv
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) {
                super.onPageUpdate(iKitViewService);
                this.a.LJFF().LJIIIZ("onPageUpdate");
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(265));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(266));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C894790Ywk data) {
        String str;
        Integer type;
        Integer numValueOf;
        EasterEggConfig easterEggConfig;
        Integer type2;
        C0YT9 c0yt9;
        String str2;
        int i;
        EasterEggConfig easterEggConfig2;
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(data, "data");
        SearchDynamicPatch searchDynamicPatch = this.p;
        searchDynamicPatch.setSchema(data.LIZ);
        searchDynamicPatch.setRawData(data.LIZIZ);
        searchDynamicPatch.setCardTypeName("search_lynxview_holder");
        int i2 = -1;
        searchDynamicPatch.setOriginType(-1);
        SearchDynamicPatch searchDynamicPatch2 = this.p;
        LJFF().LJIIIZ("onLoadBusinessStart");
        LJFF().LJII(searchDynamicPatch2);
        ((C877980YPp) this.s.getValue()).LIZIZ(searchDynamicPatch2);
        SearchDynamicTools.LIZIZ(new ACallableS408S0100000_21(searchDynamicPatch2, 22));
        SearchDynamicTools.LIZIZ(new ACallableS12S1100000_21(searchDynamicPatch2, "general", 6));
        this.c = data;
        this.f = data.LIZJ;
        this.h = data.LIZLLL;
        this.a.setVisibility(0);
        this.g = data.LJ;
        LJFF().LJII = "general";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind:  ");
        C894790Ywk c894790Ywk = this.c;
        if (c894790Ywk != null) {
            str = c894790Ywk.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if ((this.a instanceof ViewGroup) && LIZJ() == null) {
            C1193130h2q c1193130h2q = C1193130h2q.a;
            C894790Ywk c894790Ywk2 = this.c;
            if (c894790Ywk2 != null) {
                str2 = c894790Ywk2.LIZ;
            } else {
                str2 = null;
            }
            c1193130h2q.getClass();
            C894870Yws c894870YwsLJ = C1193130h2q.LJ(str2);
            if (c894870YwsLJ != null && (bulletContainerView = c894870YwsLJ.LIZ) != null) {
                this.o = true;
                ((ViewGroup) this.a).addView(bulletContainerView);
            } else {
                this.o = false;
                ViewGroup viewGroup = (ViewGroup) this.a;
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BulletContainerView bulletContainerView2 = new BulletContainerView(context, null, 0);
                if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
                    C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
                    c1541590q6s.LJFF((LifecycleOwner) context);
                    bulletContainerView2.setActivityWrapper(c1541590q6s);
                }
                C894790Ywk c894790Ywk3 = this.c;
                if (c894790Ywk3 != null && (easterEggConfig2 = c894790Ywk3.LJIIIZ) != null && easterEggConfig2.getType() != null) {
                    i = -1;
                } else {
                    i = -2;
                }
                viewGroup.addView(bulletContainerView2, -1, i);
            }
        }
        LJFF().LJIIIZ("onLoadBulletStart");
        ((C877980YPp) this.s.getValue()).LIZJ();
        LJFF().LIZJ.LJIJJ(Intrinsics.areEqual(Boolean.FALSE, Boolean.TRUE) ? 1 : 0);
        String str3 = data.LIZ;
        if (str3 == this.d && data.LIZIZ == this.e && C164400dL.LIZ) {
            if (this.i && (c0yt9 = this.b) != null) {
                c0yt9.onLoadSuccess();
            }
        } else {
            this.d = str3;
            this.e = data.LIZIZ;
            BulletContainerView bulletContainerViewLIZJ = LIZJ();
            if (bulletContainerViewLIZJ != null) {
                if (this.a.getLayoutParams() == null || ((easterEggConfig = data.LJIIIZ) != null && (type2 = easterEggConfig.getType()) != null && type2.intValue() == 1)) {
                    EasterEggConfig easterEggConfig3 = data.LJIIIZ;
                    if (easterEggConfig3 != null && (type = easterEggConfig3.getType()) != null && type.intValue() == 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new ViewGroup.LayoutParams(ScreenUtils.getScreenWidth(bulletContainerViewLIZJ.getContext()), -2));
                    } else {
                        View view = this.a;
                        int screenWidth = ScreenUtils.getScreenWidth(bulletContainerViewLIZJ.getContext());
                        if (data.LJIIIZ == null) {
                            i2 = -2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(screenWidth, i2));
                    }
                } else {
                    View view2 = this.a;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    layoutParams.width = ScreenUtils.getScreenWidth(bulletContainerViewLIZJ.getContext());
                    if (data.LJIIIZ == null) {
                        i2 = -2;
                    }
                    layoutParams.height = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
                String str4 = data.LIZ;
                try {
                    System.currentTimeMillis();
                    LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                    String str5 = data.LIZIZ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    LynxInitDataWrapper templateData = companion.fromString(str5);
                    Uri uriOldToNew = BulletUriBuilder.oldToNew(str4);
                    Uri.Builder builderBuildUpon = uriOldToNew.buildUpon();
                    if (!uriOldToNew.getQueryParameterNames().contains("enable_font_scale")) {
                        builderBuildUpon.appendQueryParameter("enable_font_scale", ProfileManager.VERSION);
                    }
                    if (!uriOldToNew.getQueryParameterNames().contains("enable_view_zoom")) {
                        builderBuildUpon.appendQueryParameter("enable_view_zoom", ProfileManager.VERSION);
                    }
                    Uri uriBuild = builderBuildUpon.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    Intrinsics.checkNotNullParameter(templateData, "templateData");
                    JSONObject jSONObjectLJ = LJ();
                    Iterator<String> itKeys = jSONObjectLJ.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        templateData.put(next, jSONObjectLJ.get(next));
                    }
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, templateData);
                    contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, this);
                    contextProviderFactory.registerHolder(C892520Yt5.class, new C892520Yt5(this.h, 0, 6));
                    contextProviderFactory.registerHolder(IBulletPerfClient.class, new IBulletPerfClient.Base() { // from class: X.0Ywo
                        @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
                        public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
                            Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                            Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                            SearchLynxViewHolder searchLynxViewHolder = this.LIZ;
                            LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJFF = searchLynxViewHolder.LJFF();
                            lynxCardLoadDurationHelperLJFF.LJFF = bulletMetrics;
                            lynxCardLoadDurationHelperLJFF.LJI = engineMetrics;
                            searchLynxViewHolder.LJFF().LJIIIZ("onFirstLoadPerfReady");
                            ((C877980YPp) searchLynxViewHolder.s.getValue()).LIZ();
                        }
                    });
                    if (!this.o) {
                        numValueOf = null;
                        bulletContainerViewLIZJ.loadUri(uriBuild, null, contextProviderFactory, this);
                    } else {
                        numValueOf = null;
                        LIZLLL(this.p);
                        BulletCardView.reloadTemplate$default(bulletContainerViewLIZJ, contextProviderFactory, this, false, 4, null);
                        LJFF().LJIIIZ("onReuseEnd");
                        ((C877980YPp) this.s.getValue()).LIZ();
                    }
                    LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJFF = LJFF();
                    StringBuilder sb2 = StringBuilderCache.get();
                    Lazy lazy = SearchTools.LIZ;
                    FragmentActivity fragmentActivityLJIIIZ = SearchTools.LJIIIZ(this.a);
                    if (fragmentActivityLJIIIZ != null) {
                        numValueOf = Integer.valueOf(fragmentActivityLJIIIZ.hashCode());
                    }
                    sb2.append(numValueOf);
                    sb2.append('-');
                    sb2.append(uriBuild.getQueryParameter("channel"));
                    sb2.append('-');
                    sb2.append(uriBuild.getQueryParameter("bundle"));
                    lynxCardLoadDurationHelperLJFF.LIZJ.LJJLL(C899040Z8p.LIZIZ(StringBuilderCache.release(sb2)));
                    if (SearchTools.LJIJ()) {
                        SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0Ywl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                CharSequence text;
                                AppCompatTextView appCompatTextView;
                                BulletContainerView bulletContainerViewLIZJ2 = this.a.LIZJ();
                                if (bulletContainerViewLIZJ2 != null) {
                                    SearchLynxViewHolder searchLynxViewHolder = this.a;
                                    int childCount = bulletContainerViewLIZJ2.getChildCount();
                                    AppCompatTextView appCompatTextView2 = null;
                                    for (int i3 = 1; i3 < childCount; i3++) {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletContainerViewLIZJ2, i3);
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
                                    if (searchLynxViewHolder.o) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strReplace);
                                        sb3.append("【fromReload】");
                                        strReplace = StringBuilderCache.release(sb3);
                                    }
                                    if (appCompatTextView2 != null) {
                                        appCompatTextView2.setText(strReplace);
                                    }
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.sea257", "bi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C895530Yxw.LIZ.LIZLLL(0, this.p, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                }
            }
        }
        LJFF().LJIIIZ("onLoadBusinessEnd");
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
        C892770YtU.LIZ(cls, jSONObject);
        return null;
    }

    public final void LJI(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ((ArrayList) this.f9433m).add(new IEvent(name, params) { // from class: X.0YxC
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
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.j = iKitViewService;
        LJFF().LJIIIZ("onLoadBulletEnd");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        DynamicPatch dynamicPatch = new DynamicPatch();
        dynamicPatch.setSchema(uri.toString());
        C895530Yxw.LIZ.LIZLLL(0, dynamicPatch, "start");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C0YT9 c0yt9 = this.b;
        if (c0yt9 != null) {
            c0yt9.LIZ();
        }
        DynamicPatch dynamicPatch = new DynamicPatch();
        dynamicPatch.setSchema(uri.toString());
        C895530Yxw.LIZ.LIZLLL(0, dynamicPatch, "fail");
        LJFF().LJIIIIZZ(uri, e);
        LJFF().LJIIIZ("onLoadFail");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, final IKitViewService iKitViewService) throws JSONException {
        String sessionId;
        InterfaceC895170YxM contextProviderFactory;
        String str;
        View viewRealView;
        ContextProviderFactory contextProviderFactory2;
        IContextProvider provider;
        LynxInitDataWrapper lynxInitDataWrapper;
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.i = true;
        KitType kitType = null;
        if (iKitViewService != null) {
            sessionId = iKitViewService.getSessionId();
        } else {
            sessionId = null;
        }
        this.j = iKitViewService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurVars: ");
        sb.append(this.h);
        sb.append(' ');
        IKitViewService iKitViewService2 = this.j;
        if (iKitViewService2 != null) {
            contextProviderFactory = iKitViewService2.getContextProviderFactory();
        } else {
            contextProviderFactory = null;
        }
        if ((contextProviderFactory instanceof ContextProviderFactory) && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory) != null && (provider = contextProviderFactory2.getProvider(LynxInitDataWrapper.class)) != null && (lynxInitDataWrapper = (LynxInitDataWrapper) provider.provideInstance()) != null) {
            str = lynxInitDataWrapper.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        this.k = sessionId;
        String str2 = this.e;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (viewRealView instanceof WebView) {
            this.n = true;
            JSONObject jSONObjectLJ = LJ();
            jSONObjectLJ.put("data", str2);
            LJI("postLynxCardData", jSONObjectLJ);
        } else {
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            }
            if (kitType == KitType.LYNX) {
                int height = 0;
                this.n = false;
                DynamicPatch dynamicPatch = new DynamicPatch();
                dynamicPatch.setSchema(uri.toString());
                C895530Yxw c895530Yxw = C895530Yxw.LIZ;
                View viewRealView2 = iKitViewService.realView();
                if (viewRealView2 != null) {
                    height = viewRealView2.getHeight();
                }
                c895530Yxw.LIZLLL(height, dynamicPatch, "success");
                View viewRealView3 = iKitViewService.realView();
                if (viewRealView3 != null) {
                    TimonTransmit.android_view_View_post(viewRealView3, new Runnable() { // from class: X.0YT8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int measuredHeight;
                            View viewRealView4;
                            C0YT9 c0yt9 = this.a.b;
                            if (c0yt9 != null) {
                                IKitViewService iKitViewService3 = iKitViewService;
                                if (iKitViewService3 != null && (viewRealView4 = iKitViewService3.realView()) != null) {
                                    viewRealView4.getMeasuredWidth();
                                }
                                View viewRealView5 = iKitViewService.realView();
                                if (viewRealView5 != null) {
                                    measuredHeight = viewRealView5.getMeasuredHeight();
                                } else {
                                    measuredHeight = 0;
                                }
                                c0yt9.LIZIZ(measuredHeight);
                            }
                        }
                    });
                }
            }
        }
        C0YT9 c0yt9 = this.b;
        if (c0yt9 != null) {
            c0yt9.onLoadSuccess();
        }
        LIZIZ();
    }
}
