package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic;

import X.C0NID;
import X.C0ZHL;
import X.C1200250hEK;
import X.C1201870hGw;
import X.C1201930hH2;
import X.C1201950hH4;
import X.C1201970hH6;
import X.C854503Fk;
import X.C888020Ylp;
import X.C895480Yxr;
import X.C942103fU;
import X.InterfaceC1203810hK4;
import Y.AObjectS77S0200000_21;
import Y.AObserverS256S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiHistoryViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiDynamicModule extends BaseModule {
    public CachalotFeedViewModule f;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 689));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 686));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 688));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 687));
    public final C1200250hEK i = new JsEventSubscriber() { // from class: X.0hEK
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            C874120YAt c874120YAt;
            Object next;
            C874120YAt c874120YAt2;
            Object next2;
            C874120YAt c874120YAt3;
            Object next3;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            SearchAiStreamControlManageVM searchAiStreamControlManageVMI0 = this.a.I0();
            Object obj = null;
            if (searchAiStreamControlManageVMI0 != null) {
                SearchAiStreamControlManageVM.el1(searchAiStreamControlManageVMI0, null, true, 1);
            }
            C0ZHL c0zhlB0 = this.a.B0();
            if (c0zhlB0 != null && (c874120YAt3 = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt3.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3 instanceof InterfaceC1197320h9b) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                if (!(next3 instanceof InterfaceC1197320h9b)) {
                    next3 = null;
                }
                InterfaceC1197320h9b interfaceC1197320h9b = (InterfaceC1197320h9b) next3;
                if (interfaceC1197320h9b != null) {
                    interfaceC1197320h9b.LL();
                }
            }
            C0ZHL c0zhlB02 = this.a.B0();
            if (c0zhlB02 != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof InterfaceC1197140h9J) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC1197140h9J)) {
                    next2 = null;
                }
                InterfaceC1197390h9i interfaceC1197390h9i = (InterfaceC1197390h9i) next2;
                if (interfaceC1197390h9i != null) {
                    interfaceC1197390h9i.LJIJJ();
                }
            }
            C0ZHL c0zhlB03 = this.a.B0();
            if (c0zhlB03 != null && (c874120YAt = c0zhlB03.LIZLLL) != null) {
                Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (next instanceof InterfaceC1201560hGR) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC1201560hGR) {
                    obj = next;
                }
                InterfaceC1201560hGR interfaceC1201560hGR = (InterfaceC1201560hGR) obj;
                if (interfaceC1201560hGR != null) {
                    interfaceC1201560hGR.LLJ();
                }
            }
        }
    };
    public final C1201950hH4 j = new JsEventSubscriber() { // from class: X.0hH4
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            NextLiveData<Boolean> nextLiveData;
            SearchAiHistoryViewModel searchAiHistoryViewModelZk1;
            C874120YAt c874120YAt;
            Object next;
            InterfaceC1202760hIN interfaceC1202760hINLJJJLIIL;
            C874120YAt c874120YAt2;
            Object next2;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            C0ZHL c0zhlB0 = this.a.B0();
            Object obj = null;
            if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 instanceof InterfaceC1197140h9J) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC1197140h9J)) {
                    next2 = null;
                }
                InterfaceC1197390h9i interfaceC1197390h9i = (InterfaceC1197390h9i) next2;
                if (interfaceC1197390h9i != null) {
                    interfaceC1197390h9i.LJIJJ();
                }
            }
            C0ZHL c0zhlB02 = this.a.B0();
            if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next instanceof InterfaceC1203970hKK) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC1203970hKK) {
                    obj = next;
                }
                InterfaceC1203970hKK interfaceC1203970hKK = (InterfaceC1203970hKK) obj;
                if (interfaceC1203970hKK != null && (interfaceC1202760hINLJJJLIIL = interfaceC1203970hKK.LJJJLIIL()) != null) {
                    interfaceC1202760hINLJJJLIIL.LJFF();
                }
            }
            SearchAiViewModel searchAiViewModel = (SearchAiViewModel) this.a.d.getValue();
            if (searchAiViewModel != null && (searchAiHistoryViewModelZk1 = searchAiViewModel.Zk1()) != null) {
                searchAiHistoryViewModelZk1.d = true;
            }
            C1209880hTr c1209880hTr = (C1209880hTr) this.a.g.getValue();
            if (c1209880hTr != null && (nextLiveData = c1209880hTr.k) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
        }
    };
    public final C1201930hH2 k = new JsEventSubscriber() { // from class: X.0hH2
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            UserModelConfig userModelConfig;
            String string2;
            MutableLiveData<Boolean> mutableLiveData;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            SearchAiViewModel searchAiViewModel = (SearchAiViewModel) this.a.d.getValue();
            if (searchAiViewModel != null && (mutableLiveData = searchAiViewModel.f12013m) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveJsEvent: ");
            XReadableMap params = jsEvent.getParams();
            String str = null;
            if (params != null) {
                string = params.getString("current_model");
            } else {
                string = null;
            }
            sb.append(string);
            sb.append(' ');
            C1200500hEj.LJII("SearchAiDynamicModule", StringBuilderCache.release(sb));
            SearchAiViewModel searchAiViewModel2 = (SearchAiViewModel) this.a.d.getValue();
            if (searchAiViewModel2 != null) {
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string2 = params2.getString("current_model");
                } else {
                    string2 = null;
                }
                searchAiViewModel2.n = string2;
            }
            SearchAiViewModel searchAiViewModel3 = (SearchAiViewModel) this.a.d.getValue();
            if (searchAiViewModel3 != null && (userModelConfig = searchAiViewModel3.l) != null) {
                SearchAiViewModel searchAiViewModel4 = (SearchAiViewModel) this.a.d.getValue();
                if (searchAiViewModel4 != null) {
                    str = searchAiViewModel4.n;
                }
                userModelConfig.setCurrentModel(str);
            }
        }
    };
    public final C1201870hGw l = new JsEventSubscriber() { // from class: X.0hGw
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            C1201880hGx c1201880hGx;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            boolean z = C1173010gWO.LIZ;
            if (C1173010gWO.LIZ) {
                XReadableMap params = jsEvent.getParams();
                String string2 = null;
                if (params != null) {
                    string = params.getString("masked_recom_keywords");
                } else {
                    string = null;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string2 = params2.getString("vir_impression_extra_info");
                }
                C1201890hGy c1201890hGy = (C1201890hGy) this.a.h.getValue();
                if (c1201890hGy != null && (c1201880hGx = c1201890hGy.c) != null) {
                    c1201880hGx.LIZJ = true;
                    c1201880hGx.LIZLLL = string;
                    c1201880hGx.LJ = string2;
                }
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final AObserverS256S0100000_26 f12026m = new AObserverS256S0100000_26(this, 62);

    public final SearchAiStreamControlManageVM I0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C888020Ylp.LIZ(fragmentActivity);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (!C942103fU.LIZ) {
            EventCenter.unregisterJsEventSubscriber("clear_context", this.i);
            EventCenter.unregisterJsEventSubscriber("clear_history", this.j);
        }
        EventCenter.unregisterJsEventSubscriber("search_ai_enable_model", this.k);
        EventCenter.unregisterJsEventSubscriber("masked_search", this.l);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        MutableLiveData<AiCardClientDataHolder> mutableLiveData;
        NextLiveData<C1201970hH6> nextLiveData;
        NextLiveData<C1201970hH6> nextLiveData2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof CachalotFeedViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotFeedViewModule)) {
            next = null;
        }
        this.f = (CachalotFeedViewModule) next;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMI0 = I0();
        if (searchAiStreamControlManageVMI0 != null && (nextLiveData2 = searchAiStreamControlManageVMI0.a) != null) {
            nextLiveData2.removeObserver(this.f12026m);
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVMI02 = I0();
        if (searchAiStreamControlManageVMI02 != null && (nextLiveData = searchAiStreamControlManageVMI02.a) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, this.f12026m);
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVMI03 = I0();
        if (searchAiStreamControlManageVMI03 != null && (mutableLiveData = searchAiStreamControlManageVMI03.c) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C854503Fk(new ALambdaS905S0100000_21(this, 158)));
        }
        if (!C942103fU.LIZ) {
            EventCenter.registerJsEventSubscriber("clear_context", this.i);
            EventCenter.registerJsEventSubscriber("clear_history", this.j);
        }
        EventCenter.registerJsEventSubscriber("search_ai_enable_model", this.k);
        EventCenter.registerJsEventSubscriber("masked_search", this.l);
        if (1 == C0NID.LIZ) {
            Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C895480Yxr) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C895480Yxr)) {
                next2 = null;
            }
            C895480Yxr c895480Yxr = (C895480Yxr) next2;
            Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 instanceof InterfaceC1203810hK4) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (next3 instanceof InterfaceC1203810hK4) {
                obj = next3;
            }
            InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) obj;
            if (interfaceC1203810hK4 != null) {
                interfaceC1203810hK4.LJJZZIII(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, c895480Yxr, 36));
            }
        }
    }
}
