package com.ss.android.ugc.aweme.search.dynamic.core;

import X.AbstractC894190Yvm;
import X.C1181130gjU;
import X.C786290Um8;
import X.C889660YoT;
import X.C889670YoU;
import X.C890430Ypi;
import X.C893390YuU;
import X.C893420YuX;
import X.C893570Yum;
import X.C893610Yuq;
import X.C893630Yus;
import X.C893940YvN;
import X.C893950YvO;
import X.C893960YvP;
import X.C893980YvR;
import X.C894060YvZ;
import X.C894160Yvj;
import X.C894320Yvz;
import X.InterfaceC1170040gRb;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import X.InterfaceC890160YpH;
import X.InterfaceC893040Ytv;
import X.InterfaceC893640Yut;
import X.InterfaceC893970YvQ;
import X.InterfaceC894070Yva;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.search.dynamic.ab.DynamicCardCheckSwitch;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.dynamic.core.monitor.DefaultPerformanceMonitor;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchLynxEnvReuseExp;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class DynamicCardEngine extends C894320Yvz implements View.OnAttachStateChangeListener, InterfaceC1170040gRb, InterfaceC893040Ytv, InterfaceC889820Yoj, InterfaceC893640Yut, ByteXGenericLifecycleObserver {
    public final DynamicCardContext a;
    public final InterfaceC889970Yoy b;
    public C893960YvP c;
    public AnnieXLynxModel d;
    public AnnieXLynxView e;
    public IDynamicServerData f;
    public final SearchAbilityDispatcher g;
    public final DocumentStatusManager h;
    public final C894160Yvj i;
    public volatile boolean j;
    public C786290Um8 k;
    public volatile String l;

    /* renamed from: m, reason: collision with root package name */
    public final List<IEvent> f12104m;
    public String n;
    public boolean o;
    public final List<String> p;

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

    @Override // X.InterfaceC889820Yoj
    public final InterfaceC889970Yoy LIZJ() {
        return this.b;
    }

    @Override // X.InterfaceC889820Yoj
    public final C894160Yvj LJFF() {
        return this.i;
    }

    @Override // X.InterfaceC889820Yoj
    public final DynamicCardContext LJIIJJI() {
        return this.a;
    }

    @Override // X.InterfaceC1170040gRb
    public final LynxView getLynxView() {
        return this.e;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        LJIJI();
    }

    @Override // X.InterfaceC893640Yut
    public final void onShow() {
        LJIJI();
    }

    @Override // X.InterfaceC1170040gRb
    public final ContextProviderFactory getContextProviderFactory() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC889820Yoj
    public final C890430Ypi LJII() {
        return this.a.o.LIZ();
    }

    @Override // X.InterfaceC889820Yoj
    public boolean LJIIJ() {
        if (this.i.h && this.e != null) {
            return true;
        }
        return false;
    }

    public final int LJIILLIIL() {
        return this.a.l.getCurrentSessionId();
    }

    @Override // X.InterfaceC893640Yut
    public final void onHidden() {
        if (!TextUtils.equals(this.n, "viewDisappear")) {
            sendEvent("viewDisappear", new JSONObject());
            this.n = "viewDisappear";
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        if (!TextUtils.equals(this.n, "viewDisappear")) {
            sendEvent("viewDisappear", new JSONObject());
            this.n = "viewDisappear";
        }
    }

    public final void LJIILJJIL() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardEngine:clearCard");
        }
        try {
            LJIILL("clearCard", false);
            C894160Yvj c894160Yvj = this.i;
            c894160Yvj.d = true;
            c894160Yvj.k = true;
            c894160Yvj.f = null;
            c894160Yvj.LJIILJJIL(c894160Yvj.i);
            c894160Yvj.i = null;
            this.a.o.clear();
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardEngine:clearCard");
            }
        }
    }

    public final void LJIIZILJ() {
        AnnieXLynxView annieXLynxView;
        C894160Yvj c894160Yvj = this.i;
        if (c894160Yvj.g) {
            ISearchDynamicHost.LIZ.getClass();
            ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
            if (iSearchDynamicHostLIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processRender sessionid:");
                sb.append(c894160Yvj.b.LIZLLL());
                iSearchDynamicHostLIZIZ.LIZIZ("RenderChoreographer", StringBuilderCache.release(sb));
            }
            C893950YvO c893950YvO = c894160Yvj.f;
            if (c893950YvO != null && (annieXLynxView = c893950YvO.LIZ) != null) {
                annieXLynxView.processRender();
            }
            c894160Yvj.g = false;
        }
    }

    public final void LJIJ() throws JSONException {
        Integer numLIZJ;
        boolean z = C893630Yus.LIZ;
        if (C893630Yus.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendHideToFe pos = ");
            C893960YvP c893960YvP = this.c;
            if (c893960YvP != null) {
                numLIZJ = C889660YoT.LIZJ(c893960YvP);
            } else {
                numLIZJ = null;
            }
            sb.append(numLIZJ);
            C1181130gjU.LIZJ("DynamicCardEngine", StringBuilderCache.release(sb));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "hide");
        this.g.LIZLLL("hide", jSONObject);
        sendEvent("pageScroll", jSONObject);
    }

    public final void LJIJI() {
        if (this.o || this.h.b != 0 || TextUtils.equals(this.n, "viewAppear")) {
            return;
        }
        sendEvent("viewAppear", new JSONObject());
        this.n = "viewAppear";
    }

    @Override // X.C894320Yvz
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C786290Um8 c786290Um8;
        this.j = true;
        String str = this.l;
        if (str != null && (c786290Um8 = this.k) != null) {
            c786290Um8.LIZ(str).onDestroy();
        }
        if (DynamicCardCheckSwitch.LIZ()) {
            SearchAbilityDispatcher searchAbilityDispatcher = this.g;
            if (searchAbilityDispatcher != null) {
                searchAbilityDispatcher.LJIIJ();
            }
            LJIILL("onDestroy", false);
            return;
        }
        LJIILL("onDestroy", false);
        SearchAbilityDispatcher searchAbilityDispatcher2 = this.g;
        if (searchAbilityDispatcher2 == null) {
            return;
        }
        searchAbilityDispatcher2.LJIIJ();
    }

    public final void onViewRecycled() throws JSONException {
        C786290Um8 c786290Um8;
        String url;
        IDynamicServerData iDynamicServerData;
        if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" current view is recycled: ");
            C893960YvP c893960YvP = this.c;
            if (c893960YvP != null && (iDynamicServerData = c893960YvP.LIZIZ) != null) {
                url = iDynamicServerData.getUrl();
            } else {
                url = null;
            }
            sb.append(url);
            StringBuilderCache.release(sb);
        }
        this.a.c.LIZJ().remove(this);
        AnnieXLynxView annieXLynxView = this.e;
        if (annieXLynxView != null) {
            annieXLynxView.onHide();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "recycled");
        sendEvent("pageScroll", jSONObject);
        this.g.onViewRecycled();
        String str = this.l;
        if (str != null && (c786290Um8 = this.k) != null) {
            c786290Um8.LIZ(str).recycle();
        }
    }

    @Override // X.InterfaceC1170040gRb
    public final void LJ(IAnnieXLifeCycle iAnnieXLifeCycle) {
        this.i.LJIILJJIL(iAnnieXLifeCycle);
    }

    @Override // X.InterfaceC1170040gRb
    public final void LJIILIIL(IAnnieXLifeCycle iAnnieXLifeCycle) {
        this.i.LJI(iAnnieXLifeCycle);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        this.g.onFirstScreen(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        this.a.g.LIZIZ();
    }

    @Override // X.C894320Yvz
    public final void LIZIZ(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        DefaultPerformanceMonitor defaultPerformanceMonitor = this.a.g;
        String resFrom = response.getSourceType(response.from);
        defaultPerformanceMonitor.getClass();
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        AbstractC894190Yvm abstractC894190YvmLIZIZ = defaultPerformanceMonitor.LIZIZ();
        if (abstractC894190YvmLIZIZ != null) {
            abstractC894190YvmLIZIZ.LJJIJ(resFrom);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        C786290Um8 c786290Um8;
        Intrinsics.checkNotNullParameter(v, "v");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardEngine:onViewDetachedFromWindow");
        }
        try {
            this.g.onViewDetachedFromWindow(v);
            if (!this.o) {
                LJIJ();
            }
            this.o = true;
            InterfaceC894070Yva interfaceC894070Yva = this.i.i;
            if (interfaceC894070Yva != null) {
                interfaceC894070Yva.onViewDetached();
            }
            String str = this.l;
            if (str != null && (c786290Um8 = this.k) != null) {
                c786290Um8.LIZ(str).LJI();
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardEngine:onViewDetachedFromWindow");
            }
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        ReuseRenderLoader reuseRenderLoader;
        Map<String, ? extends Object> map;
        String url;
        Map<String, ? extends Object> map2;
        String url2;
        if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("log lifecycle onDataUpdated pos:");
            C893960YvP c893960YvP = this.c;
            if (c893960YvP != null) {
                map2 = c893960YvP.LJ;
            } else {
                map2 = null;
            }
            sb.append(map2);
            sb.append(" schema:");
            IDynamicServerData iDynamicServerData = this.f;
            if (iDynamicServerData != null) {
                url2 = iDynamicServerData.getUrl();
            } else {
                url2 = null;
            }
            sb.append(url2);
            sb.append(' ');
            StringBuilderCache.release(sb);
        }
        InterfaceC894070Yva interfaceC894070Yva = this.i.i;
        if ((interfaceC894070Yva instanceof ReuseRenderLoader) && (reuseRenderLoader = (ReuseRenderLoader) interfaceC894070Yva) != null && reuseRenderLoader.b && (!((ArrayList) this.p).isEmpty())) {
            Iterator it = ((ArrayList) this.p).iterator();
            while (it.hasNext()) {
                it.next();
                this.h.LIZIZ(this, "onDataUpdated");
                if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("log show pos: ");
                    C893960YvP c893960YvP2 = this.c;
                    if (c893960YvP2 != null) {
                        map = c893960YvP2.LJ;
                    } else {
                        map = null;
                    }
                    sb2.append(map);
                    sb2.append(" sessionId:");
                    sb2.append(LJIILLIIL());
                    sb2.append("  schema: ");
                    IDynamicServerData iDynamicServerData2 = this.f;
                    if (iDynamicServerData2 != null) {
                        url = iDynamicServerData2.getUrl();
                    } else {
                        url = null;
                    }
                    sb2.append(url);
                    sb2.append(' ');
                    StringBuilderCache.release(sb2);
                }
            }
            ((ArrayList) this.p).clear();
        }
        this.g.onDataUpdated(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        Map<String, ? extends Object> map;
        String url;
        Map<String, ? extends Object> map2;
        String url2;
        IDynamicServerData iDynamicServerData;
        if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("log lifecycle onPageUpdate ");
            C893960YvP c893960YvP = this.c;
            if (c893960YvP != null) {
                map2 = c893960YvP.LJ;
            } else {
                map2 = null;
            }
            sb.append(map2);
            sb.append(" schema: ");
            C893960YvP c893960YvP2 = this.c;
            if (c893960YvP2 != null && (iDynamicServerData = c893960YvP2.LIZIZ) != null) {
                url2 = iDynamicServerData.getUrl();
            } else {
                url2 = null;
            }
            sb.append(url2);
            StringBuilderCache.release(sb);
        }
        if (!((ArrayList) this.p).isEmpty()) {
            Iterator it = ((ArrayList) this.p).iterator();
            while (it.hasNext()) {
                it.next();
                this.h.LIZIZ(this, "onPageUpdate");
                if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("log show ");
                    C893960YvP c893960YvP3 = this.c;
                    if (c893960YvP3 != null) {
                        map = c893960YvP3.LJ;
                    } else {
                        map = null;
                    }
                    sb2.append(map);
                    sb2.append("   sessionID: ");
                    sb2.append(LJIILLIIL());
                    sb2.append("  schema: ");
                    IDynamicServerData iDynamicServerData2 = this.f;
                    if (iDynamicServerData2 != null) {
                        url = iDynamicServerData2.getUrl();
                    } else {
                        url = null;
                    }
                    sb2.append(url);
                    sb2.append(' ');
                    StringBuilderCache.release(sb2);
                }
            }
            ((ArrayList) this.p).clear();
        }
        this.g.onPageUpdate(annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        Uri originalUri;
        String string;
        FragmentActivity activity;
        int iHashCode;
        DynamicDocument dynamicDocument;
        C893390YuU c893390YuU;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        AnnieXLynxModel annieXLynxModel = this.d;
        if (annieXLynxModel != null && (originalUri = annieXLynxModel.getOriginalUri()) != null && (string = originalUri.toString()) != null) {
            DynamicCardContext dynamicCardContext = this.a;
            Boolean boolValueOf = null;
            if (dynamicCardContext != null && (dynamicDocument = dynamicCardContext.c) != null && (c893390YuU = dynamicDocument.c) != null && (fragment = c893390YuU.LJIIIZ) != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            C893940YvN c893940YvNLIZ = C894060YvZ.LIZ(activity);
            if (c893940YvNLIZ != null && SearchLynxEnvReuseExp.LIZ(this.a.d)) {
                TemplateBundle templateBundle2 = c893940YvNLIZ.b.get(string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCache, schema is ");
                sb.append(string);
                sb.append(", originTemplateBundle hashCode: ");
                if (templateBundle2 != null) {
                    iHashCode = templateBundle2.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                sb.append("， hasTree is ");
                if (templateBundle2 != null) {
                    boolValueOf = Boolean.valueOf(templateBundle2.isElementBundleValid());
                }
                sb.append(boolValueOf);
                sb.append(", newTemplateBundle hashCode: ");
                sb.append(templateBundle.hashCode());
                sb.append("， hasTree is ");
                sb.append(templateBundle.isElementBundleValid());
                StringBuilderCache.release(sb);
                if (templateBundle2 != null && templateBundle2.isValid() && templateBundle2.isElementBundleValid()) {
                    return;
                }
                c893940YvNLIZ.b.put(string, templateBundle);
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        C786290Um8 c786290Um8;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(v, "v");
        boolean z = C893630Yus.LIZ;
        Integer numLIZJ2 = null;
        if (C893630Yus.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewAttachedToWindow pos = ");
            C893960YvP c893960YvP = this.c;
            if (c893960YvP != null) {
                numLIZJ = C889660YoT.LIZJ(c893960YvP);
            } else {
                numLIZJ = null;
            }
            sb.append(numLIZJ);
            C1181130gjU.LIZJ("DynamicCardEngine", StringBuilderCache.release(sb));
        }
        if (this.a.j.LJJIII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onViewAttachedToWindow enter pos= ");
            C893960YvP c893960YvP2 = this.c;
            if (c893960YvP2 != null) {
                numLIZJ2 = C889660YoT.LIZJ(c893960YvP2);
            }
            sb2.append(numLIZJ2);
            C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb2));
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardEngine:onViewAttachedToWindow");
        }
        try {
            this.h.LIZJ(this, v, new ALambdaS546S0200000_21(this, v, 88));
            String str = this.l;
            if (str != null && (c786290Um8 = this.k) != null) {
                c786290Um8.LIZ(str).LJFF();
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardEngine:onViewAttachedToWindow");
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void LJIIL(C893960YvP c893960YvP) {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        Object obj;
        TemplateData globalProps;
        int iIntValue;
        TemplateData templateData;
        AbstractC894190Yvm abstractC894190YvmLIZIZ = this.a.g.LIZIZ();
        if (abstractC894190YvmLIZIZ != null) {
            abstractC894190YvmLIZIZ.LJJI();
        }
        DynamicCardContext dynamicCardContext = this.a;
        Pair<Integer, Integer> pairLIZJ = dynamicCardContext.c.g.LIZJ(dynamicCardContext, c893960YvP);
        int iIntValue2 = pairLIZJ.getFirst().intValue();
        int iIntValue3 = pairLIZJ.getSecond().intValue();
        C893420YuX c893420YuX = this.a.h;
        c893420YuX.LIZ = iIntValue2;
        c893420YuX.LIZIZ = iIntValue3;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        System.currentTimeMillis();
        if (this.e == null) {
            DynamicCardContext dynamicCardContext2 = this.a;
            InterfaceC890160YpH interfaceC890160YpH = dynamicCardContext2.f;
            AnnieXLynxModel annieXLynxModel = this.d;
            Intrinsics.checkNotNull(annieXLynxModel);
            AnnieXLynxView annieXLynxViewLIZIZ = interfaceC890160YpH.LIZIZ(dynamicCardContext2, annieXLynxModel);
            this.e = annieXLynxViewLIZIZ;
            if (DynamicTool.LIZIZ()) {
                TraceEvent.beginSection(0L, "CardEngine:addLynxView");
            }
            try {
                this.a.o.LIZJ(annieXLynxViewLIZIZ);
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, "CardEngine:addLynxView");
                }
            } catch (Throwable th) {
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, "CardEngine:addLynxView");
                }
                throw th;
            }
        }
        this.g.LJIIIZ(this.e);
        System.currentTimeMillis();
        AbstractC894190Yvm abstractC894190YvmLIZIZ2 = this.a.g.LIZIZ();
        if (abstractC894190YvmLIZIZ2 != null) {
            abstractC894190YvmLIZIZ2.LJIL();
        }
        DynamicCardContext dynamicCardContext3 = this.a;
        C893420YuX c893420YuX2 = dynamicCardContext3.h;
        int i = c893420YuX2.LIZ;
        int i2 = c893420YuX2.LIZIZ;
        C890430Ypi c890430YpiLIZ = dynamicCardContext3.o.LIZ();
        if (c890430YpiLIZ.getLayoutParams() == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        } else {
            layoutParams = c890430YpiLIZ.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c890430YpiLIZ, layoutParams);
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "CardEngine:onBindStart");
        }
        try {
            ContextProviderFactory contextProviderFactoryLIZJ = this.a.LIZJ();
            contextProviderFactoryLIZJ.registerHolder(InterfaceC893040Ytv.class, this);
            contextProviderFactoryLIZJ.registerHolder(IBulletPerfClient.class, new IBulletPerfClient.Base() { // from class: X.0Yvo
                @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
                public final void onSetup(JSONObject engineMetrics, JSONObject bulletMetrics) {
                    Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                    Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                    DefaultPerformanceMonitor defaultPerformanceMonitor = this.LIZ.a.g;
                    defaultPerformanceMonitor.getClass();
                    AbstractC894190Yvm abstractC894190YvmLIZIZ3 = defaultPerformanceMonitor.LIZIZ();
                    if (abstractC894190YvmLIZIZ3 != null) {
                        abstractC894190YvmLIZIZ3.LJJIIZ(engineMetrics, bulletMetrics);
                    }
                }

                @Override // com.bytedance.ies.bullet.core.IBulletPerfClient.Base, com.bytedance.ies.bullet.core.IBulletPerfClient
                public final void onUpdate(JSONObject engineMetrics, JSONObject bulletMetrics, String str) {
                    Intrinsics.checkNotNullParameter(engineMetrics, "engineMetrics");
                    Intrinsics.checkNotNullParameter(bulletMetrics, "bulletMetrics");
                    super.onUpdate(engineMetrics, bulletMetrics, str);
                    DefaultPerformanceMonitor defaultPerformanceMonitor = this.LIZ.a.g;
                    defaultPerformanceMonitor.getClass();
                    defaultPerformanceMonitor.LIZIZ();
                }
            });
            contextProviderFactoryLIZJ.registerWeakHolder(DynamicCardContext.class, this.a);
            this.g.LJ(c893960YvP);
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardEngine:onBindStart");
            }
            Map map = (Map) C889670YoU.LIZIZ(c893960YvP, "tmp_extra_lynx_inject_data");
            AnnieXLynxModel annieXLynxModel2 = c893960YvP.LIZ;
            if (annieXLynxModel2 != null && (templateData = annieXLynxModel2.getTemplateData()) != null) {
                Map<String, ? extends Object> map2 = c893960YvP.LIZLLL;
                if (map2 != null) {
                    for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                        Object value = entry.getValue();
                        if (map != null) {
                            Object obj2 = map.get(entry.getKey());
                            if ((obj2 instanceof JSONObject) && (value instanceof JSONObject)) {
                                ExtKt.merge((JSONObject) value, (JSONObject) obj2, true);
                            }
                        }
                        templateData.put(entry.getKey(), value);
                    }
                }
                Map<String, ? extends Object> map3 = c893960YvP.LIZJ;
                if (map3 != null) {
                    for (Map.Entry<String, ? extends Object> entry2 : map3.entrySet()) {
                        String key = entry2.getKey();
                        Object value2 = entry2.getValue();
                        if (value2 != null) {
                            templateData.put(key, value2);
                        }
                    }
                }
                Map<String, ? extends Object> map4 = c893960YvP.LJ;
                if (TypeIntrinsics.isMutableMap(map4) && map4 != null) {
                    map4.remove("tmp_extra_lynx_inject_data");
                }
            }
            AnnieXLynxModel annieXLynxModel3 = c893960YvP.LIZ;
            if (annieXLynxModel3 != null && (globalProps = annieXLynxModel3.getGlobalProps()) != null) {
                C893570Yum c893570Yum = this.a.j;
                Integer num = c893570Yum.LJIIJ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = c893570Yum.LJIIIZ;
                }
                globalProps.put("reload_method", Integer.valueOf(iIntValue));
            }
            if (DynamicCardCheckSwitch.LIZ() && this.j) {
                throw new IllegalStateException("onDestroyFlag");
            }
            Map<String, ? extends Object> map5 = c893960YvP.LIZJ;
            if (map5 != null && (obj = map5.get("is_from_search_preload")) != null && obj.equals("true")) {
                z = true;
            } else {
                z = false;
            }
            System.currentTimeMillis();
            AnnieXLynxView annieXLynxView = this.e;
            Intrinsics.checkNotNull(annieXLynxView);
            AnnieXLynxModel annieXLynxModel4 = c893960YvP.LIZ;
            Intrinsics.checkNotNull(annieXLynxModel4);
            C893950YvO c893950YvO = new C893950YvO(annieXLynxView, annieXLynxModel4, this, this.a.j, z);
            C894160Yvj c894160Yvj = this.i;
            c894160Yvj.getClass();
            if (DynamicTool.LIZIZ()) {
                TraceEvent.beginSection(0L, "RenderChoreographer:renderTemplate");
            }
            try {
                C893950YvO c893950YvO2 = c894160Yvj.f;
                if ((c893950YvO2 == null || c893950YvO2.LIZ == null || !c894160Yvj.h) && c893950YvO.LIZLLL.LJIIIIZZ) {
                    c894160Yvj.d = true;
                }
                c893950YvO.LIZJ = c894160Yvj;
                if (c893950YvO.LIZLLL.LJIL) {
                    c894160Yvj.e = c893950YvO.LIZ.getIsFromEngine();
                }
                c894160Yvj.f = c893950YvO;
                C893570Yum c893570Yum2 = c894160Yvj.b.j;
                if (c893570Yum2.LJJI) {
                    if (!c893570Yum2.LJJIFFI && c893570Yum2.LJFF && c894160Yvj.LJIILLIIL() == ThreadStrategyForRendering.MULTI_THREADS) {
                        ISearchDynamicHost.LIZ.getClass();
                        ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
                        if (iSearchDynamicHostLIZIZ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("disable UI Flush: sessionid:");
                            sb.append(c894160Yvj.b.LIZLLL());
                            sb.append(' ');
                            sb.append(c893950YvO.LIZIZ.getOriginalUri());
                            iSearchDynamicHostLIZIZ.LIZIZ("RenderChoreographer", StringBuilderCache.release(sb));
                        }
                        c893950YvO.LIZ.setEnableUIFlush(false);
                        c894160Yvj.g = true;
                    } else if (c893950YvO.LJ && !c894160Yvj.b.j.LJJIFFI && c894160Yvj.LJIILLIIL() == ThreadStrategyForRendering.MULTI_THREADS) {
                        ISearchDynamicHost.LIZ.getClass();
                        ISearchDynamicHost iSearchDynamicHostLIZIZ2 = C893980YvR.LIZIZ();
                        if (iSearchDynamicHostLIZIZ2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preload disable UI Flush: sessionid:");
                            sb2.append(c894160Yvj.b.LIZLLL());
                            sb2.append(' ');
                            sb2.append(c893950YvO.LIZIZ.getOriginalUri());
                            iSearchDynamicHostLIZIZ2.LIZIZ("RenderChoreographer", StringBuilderCache.release(sb2));
                        }
                        c893950YvO.LIZ.setEnableUIFlush(false);
                    } else {
                        ISearchDynamicHost.LIZ.getClass();
                        ISearchDynamicHost iSearchDynamicHostLIZIZ3 = C893980YvR.LIZIZ();
                        if (iSearchDynamicHostLIZIZ3 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("enable UI Flush: sessionid:");
                            sb3.append(c894160Yvj.b.LIZLLL());
                            sb3.append(' ');
                            sb3.append(c893950YvO.LIZIZ.getOriginalUri());
                            iSearchDynamicHostLIZIZ3.LIZIZ("RenderChoreographer", StringBuilderCache.release(sb3));
                        }
                        c893950YvO.LIZ.setEnableUIFlush(true);
                        c894160Yvj.g = false;
                    }
                }
                InterfaceC894070Yva interfaceC894070YvaLJIILL = c894160Yvj.LJIILL();
                InterfaceC894070Yva interfaceC894070Yva = c894160Yvj.i;
                if (interfaceC894070Yva != null && !Intrinsics.areEqual(interfaceC894070YvaLJIILL, interfaceC894070Yva)) {
                    c894160Yvj.LJIILJJIL(c894160Yvj.i);
                }
                c894160Yvj.i = interfaceC894070YvaLJIILL;
                c894160Yvj.LJI(interfaceC894070YvaLJIILL);
                C893950YvO c893950YvO3 = c894160Yvj.f;
                Intrinsics.checkNotNull(c893950YvO3);
                interfaceC894070YvaLJIILL.Uk(c893950YvO3);
                c894160Yvj.d = false;
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, "RenderChoreographer:renderTemplate");
                }
                System.currentTimeMillis();
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "CardEngine:onBindEnd");
                }
                try {
                    this.g.LJII();
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "CardEngine:onBindEnd");
                    }
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.enableTrace();
                    }
                } catch (Throwable th2) {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "CardEngine:onBindEnd");
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.endSection(0L, "RenderChoreographer:renderTemplate");
                }
                throw th3;
            }
        } catch (Throwable th4) {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "CardEngine:onBindStart");
            }
            throw th4;
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        this.g.onLoadUriSuccess(uri, annieXLynxView);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        this.g.onReceivedError(annieXLynxView, lynxError);
    }

    @Override // X.InterfaceC893040Ytv
    public final JSONObject LJJII(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        return this.g.LIZJ(bridge, param);
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJII());
        LJIILL("load failed", false);
        this.g.onLoadFailed(annieXLynxView, str);
    }

    public DynamicCardEngine(DynamicCardContext cardContext, InterfaceC889970Yoy dynamicCard) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(dynamicCard, "dynamicCard");
        this.a = cardContext;
        this.b = dynamicCard;
        if (!cardContext.c.c.LJIIIIZZ) {
            AnnieX.INSTANCE.ensureLynxInitialized(cardContext.a);
        }
        SearchAbilityDispatcher searchAbilityDispatcher = cardContext.f12103m;
        this.g = searchAbilityDispatcher;
        this.h = cardContext.c.h;
        C894160Yvj c894160Yvj = new C894160Yvj(cardContext);
        this.i = c894160Yvj;
        this.f12104m = new CopyOnWriteArrayList();
        DynamicTool.LIZJ(new Runnable() { // from class: X.0YuW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lifecycle lifecycle;
                C893390YuU c893390YuU = this.a.a.c.c;
                if (c893390YuU.LJIIIZ == null && c893390YuU.LJIIJ == null && DynamicTool.LIZIZ()) {
                    throw new IllegalArgumentException(" must set fragment or lifecycleOwner");
                }
                C893390YuU c893390YuU2 = this.a.a.c.c;
                LifecycleOwner lifecycleOwner = c893390YuU2.LJIIIZ;
                if ((lifecycleOwner != null || (lifecycleOwner = c893390YuU2.LJIIJ) != null) && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this.a);
                }
            }
        });
        LJII().addOnAttachStateChangeListener(this);
        cardContext.c.LIZLLL(this);
        c894160Yvj.LJI(this);
        searchAbilityDispatcher.getClass();
        searchAbilityDispatcher.b = this;
        searchAbilityDispatcher.c = true;
        this.o = true;
        this.p = new ArrayList();
    }

    public final void LJIILL(String str, boolean z) {
        String str2;
        C786290Um8 c786290Um8;
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        AnnieXLynxView annieXLynxView = this.e;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.e = null;
        C893960YvP c893960YvP = this.c;
        if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null) {
            searchDynamicPatchLIZIZ.cardLynxModel = null;
        }
        ISearchDynamicHost.LIZ.getClass();
        ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
        if (iSearchDynamicHostLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destroyLynx by [");
            sb.append(str);
            sb.append(']');
            iSearchDynamicHostLIZIZ.LIZIZ("SearchLog", StringBuilderCache.release(sb));
        }
        if (z && (str2 = this.l) != null && (c786290Um8 = this.k) != null) {
            InterfaceC893970YvQ<C893610Yuq> interfaceC893970YvQLIZ = c786290Um8.LIZ(str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lynx error by [");
            sb2.append(str);
            sb2.append(']');
            interfaceC893970YvQLIZ.LJ(new Exception(StringBuilderCache.release(sb2)));
        }
    }

    @Override // X.InterfaceC893040Ytv
    public final void LJIL(Class<?> bridge, JSONObject param) {
        C786290Um8 c786290Um8;
        C786290Um8 c786290Um82;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        String str = this.l;
        if (str != null && (c786290Um82 = this.k) != null) {
            InterfaceC893970YvQ<C893610Yuq> interfaceC893970YvQLIZ = c786290Um82.LIZ(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bridge:");
            sb.append(bridge.getName());
            interfaceC893970YvQLIZ.LIZIZ(StringBuilderCache.release(sb));
        }
        this.g.LJIIIIZZ(bridge, param);
        String str2 = this.l;
        if (str2 != null && (c786290Um8 = this.k) != null) {
            InterfaceC893970YvQ<C893610Yuq> interfaceC893970YvQLIZ2 = c786290Um8.LIZ(str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bridge:");
            sb2.append(bridge.getName());
            interfaceC893970YvQLIZ2.LIZJ(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(X.C893960YvP r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine.LJI(X.0YvP, java.lang.String):boolean");
    }

    @Override // X.InterfaceC1170040gRb
    public final void sendEvent(final String name, final Object obj) {
        Integer numLIZJ;
        Integer numLIZJ2;
        int size;
        C786290Um8 c786290Um8;
        Integer numLIZJ3;
        C786290Um8 c786290Um82;
        Integer numLIZJ4;
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numLIZJ5 = null;
        if (this.a.j.LJJIII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendEvent enter : pos = ");
            C893960YvP c893960YvP = this.c;
            if (c893960YvP != null) {
                numLIZJ4 = C889660YoT.LIZJ(c893960YvP);
            } else {
                numLIZJ4 = null;
            }
            sb.append(numLIZJ4);
            C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb));
        }
        String str = this.l;
        if (str != null && (c786290Um82 = this.k) != null) {
            c786290Um82.LIZ(str).LIZIZ(name);
        }
        if (DynamicTool.LIZIZ()) {
            TraceEvent.enableTrace();
        }
        ((CopyOnWriteArrayList) this.f12104m).add(new IEvent(name, obj) { // from class: X.0Yvb
            public final String LIZ;
            public final Object LIZIZ;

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
                this.LIZIZ = obj;
            }
        });
        if (this.a.j.LJJIII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAndSend enter : pos= ");
            C893960YvP c893960YvP2 = this.c;
            if (c893960YvP2 != null) {
                numLIZJ3 = C889660YoT.LIZJ(c893960YvP2);
            } else {
                numLIZJ3 = null;
            }
            sb2.append(numLIZJ3);
            C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb2));
        }
        LJIILLIIL();
        if (this.e == null) {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.enableTrace();
            }
            if (this.a.j.LJJIII) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkAndSend return lynxView is null : pos= ");
                C893960YvP c893960YvP3 = this.c;
                if (c893960YvP3 != null) {
                    numLIZJ5 = C889660YoT.LIZJ(c893960YvP3);
                }
                sb3.append(numLIZJ5);
                C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb3));
            }
        } else {
            if (this.a.j.LJJIII) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("checkAndSend : pos= ");
                C893960YvP c893960YvP4 = this.c;
                if (c893960YvP4 != null) {
                    numLIZJ2 = C889660YoT.LIZJ(c893960YvP4);
                } else {
                    numLIZJ2 = null;
                }
                sb4.append(numLIZJ2);
                sb4.append(", eventListSize=");
                List<IEvent> list = this.f12104m;
                if (list != null) {
                    size = ((CopyOnWriteArrayList) list).size();
                } else {
                    size = 0;
                }
                sb4.append(size);
                C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb4));
            }
            Iterator it = ((CopyOnWriteArrayList) this.f12104m).iterator();
            while (it.hasNext()) {
                IEvent iEvent = (IEvent) it.next();
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.enableTrace();
                }
                if (this.a.j.LJJIII) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("checkAndSend : pos= ");
                    C893960YvP c893960YvP5 = this.c;
                    if (c893960YvP5 != null) {
                        numLIZJ = C889660YoT.LIZJ(c893960YvP5);
                    } else {
                        numLIZJ = null;
                    }
                    sb5.append(numLIZJ);
                    sb5.append(", event= ");
                    sb5.append(iEvent.getName());
                    sb5.append(' ');
                    sb5.append(iEvent.getParams());
                    C1181130gjU.LIZJ("PhotoSearchLog", StringBuilderCache.release(sb5));
                }
                AnnieXLynxView annieXLynxView = this.e;
                if (annieXLynxView != null) {
                    annieXLynxView.sendEvent(iEvent.getName(), iEvent.getParams(), true);
                }
            }
            ((CopyOnWriteArrayList) this.f12104m).clear();
        }
        String str2 = this.l;
        if (str2 != null && (c786290Um8 = this.k) != null) {
            c786290Um8.LIZ(str2).LIZJ(name);
        }
    }

    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        AbstractC894190Yvm abstractC894190YvmLIZIZ = this.a.g.LIZIZ();
        if (abstractC894190YvmLIZIZ != null) {
            abstractC894190YvmLIZIZ.LJJIJIIJI(map, map2, str);
        }
    }
}
