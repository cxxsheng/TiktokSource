package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state;

import X.AbstractC1206910hP4;
import X.C0ZHL;
import X.C1206580hOX;
import X.C1206780hOr;
import X.C1206890hP2;
import X.C1206920hP5;
import X.C775540UNp;
import X.InterfaceC1206260hO1;
import X.InterfaceC1206880hP1;
import X.InterfaceC1207070hPK;
import X.InterfaceC891850Ys0;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.activity.AiChatActivityStateModelValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.app.AiChatAppStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiStateModule extends BaseModule implements InterfaceC1206260hO1 {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 763));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 765));
    public final C1206920hP5 f = new ActivityStack.OnAppBackGroundListener() { // from class: X.0hP5
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            AbstractC1206910hP4 abstractC1206910hP4 = (AbstractC1206910hP4) this.a.I0().LIZ(StateType.APP);
            if (abstractC1206910hP4 != null) {
                C1206930hP6 c1206930hP6 = new C1206930hP6();
                c1206930hP6.LIZ = AiChatAppStateValue.BACKGROUND;
                abstractC1206910hP4.LIZIZ(c1206930hP6);
            }
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            AbstractC1206910hP4 abstractC1206910hP4 = (AbstractC1206910hP4) this.a.I0().LIZ(StateType.APP);
            if (abstractC1206910hP4 != null) {
                C1206930hP6 c1206930hP6 = new C1206930hP6();
                c1206930hP6.LIZ = AiChatAppStateValue.FOREGROUND;
                abstractC1206910hP4.LIZIZ(c1206930hP6);
            }
        }
    };

    public final C1206890hP2 I0() {
        return (C1206890hP2) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        C1206780hOr c1206780hOr = (C1206780hOr) this.d.getValue();
        c1206780hOr.a.LIZIZ(c1206780hOr.b, c1206780hOr);
        EventCenter.unregisterJsEventSubscriber("search_ai_audio_ruyi_change_status", c1206780hOr.d);
        ActivityStack.removeAppBackGroundListener(this.f);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        AbstractC1206910hP4 abstractC1206910hP4 = (AbstractC1206910hP4) I0().LIZ(StateType.ACTIVITY_STATE);
        if (abstractC1206910hP4 != null) {
            C775540UNp c775540UNp = new C775540UNp();
            c775540UNp.LIZ = AiChatActivityStateModelValue.PAUSE;
            abstractC1206910hP4.LIZIZ(c775540UNp);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        AbstractC1206910hP4 abstractC1206910hP4 = (AbstractC1206910hP4) I0().LIZ(StateType.ACTIVITY_STATE);
        if (abstractC1206910hP4 != null) {
            C775540UNp c775540UNp = new C775540UNp();
            c775540UNp.LIZ = AiChatActivityStateModelValue.RESUME;
            abstractC1206910hP4.LIZIZ(c775540UNp);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1206880hP1.class, new ALambdaS857S0100000_26(this, 764));
        }
        C1206780hOr c1206780hOr = (C1206780hOr) this.d.getValue();
        c1206780hOr.a.LJIJJLI(c1206780hOr.b, c1206780hOr);
        EventCenter.registerJsEventSubscriber("search_ai_audio_ruyi_change_status", c1206780hOr.d);
        ActivityStack.addAppBackGroundListener(this.f);
    }

    @Override // X.InterfaceC1206260hO1
    public final void LJIJJLI(List<? extends StateType> stateTypeList, InterfaceC1207070hPK receiver) {
        Intrinsics.checkNotNullParameter(stateTypeList, "stateTypeList");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        I0().LJIJJLI(stateTypeList, receiver);
    }

    @Override // X.InterfaceC1206260hO1
    public final void V(List stateTypeList, C1206580hOX receiver) {
        Intrinsics.checkNotNullParameter(stateTypeList, "stateTypeList");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        I0().LIZIZ(stateTypeList, receiver);
    }

    @Override // X.InterfaceC1206260hO1
    public final Map LLLL(List stateTypeList, C1206580hOX receiver) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(stateTypeList, "stateTypeList");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        C1206890hP2 c1206890hP2I0 = I0();
        c1206890hP2I0.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : stateTypeList) {
            List list = (List) ((LinkedHashMap) c1206890hP2I0.LIZIZ).get(obj);
            if (list != null) {
                zContains = list.contains(receiver);
            } else {
                zContains = false;
            }
            linkedHashMap.put(obj, Boolean.valueOf(zContains));
        }
        return linkedHashMap;
    }
}
