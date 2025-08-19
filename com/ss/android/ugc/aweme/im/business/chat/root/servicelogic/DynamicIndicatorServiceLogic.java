package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.AbstractC1855430yH4;
import X.C0K12;
import X.C1723450uqC;
import X.C1855070yGU;
import X.C1855240yGl;
import X.C1855640yHP;
import X.C1855660yHR;
import X.C1855690yHU;
import X.C1855700yHV;
import X.C962820b3N;
import X.C962830b3O;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.incentive_chat.api.dynamic.DynamicIndicatorAB;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DynamicIndicatorServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public final MutableLiveData<Map<String, AbstractC1855430yH4>> d;
    public final Map<String, C1855660yHR> e;
    public final String f;
    public final C1855700yHV g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber("incentive_chat_group_indicator_event", this.g);
    }

    public final void LJIILLIIL() {
        new C1855690yHU(0L, 0, this.f).LIZLLL(this.c.getConversationId(), false);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        List<String> listLIZ;
        super.onCreate();
        C962830b3O c962830b3OLIZ = ((C962820b3N) DynamicIndicatorAB.LIZIZ.getValue()).LIZ();
        if (c962830b3OLIZ != null && (listLIZ = c962830b3OLIZ.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                C1855660yHR c1855660yHR = this.e.get(it.next());
                if (c1855660yHR != null) {
                    C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                    c1855070yGU.LJI().LJJIIJ(c1855660yHR.LIZ.c.getConversationId(), c1855660yHR.LIZ.c.isGroupChat()).observe((LifecycleOwner) c1855660yHR.LIZ.getInjectionAware().get(LifecycleOwner.class, null), new C0K12(new ALambdaS509S0200000_36(c1855660yHR, c1855660yHR.LIZ, 19)));
                    c1855070yGU.LJI().LJIJJLI(c1855660yHR.LIZ.c.getConversationId(), c1855660yHR.LIZ.c.isGroupChat()).observe((LifecycleOwner) c1855660yHR.LIZ.getInjectionAware().get(LifecycleOwner.class, null), new C0K12(new ALambdaS509S0200000_36(c1855660yHR, c1855660yHR.LIZ, 20)));
                }
            }
        }
        if (this.c.isGroupChat()) {
            ChatRelation chatRelationLJJIJIL = C1855070yGU.LIZIZ.LJI().LJJIJIL(this.c.getConversationId());
            if (chatRelationLJJIJIL != null && C1855640yHP.LIZIZ(chatRelationLJJIJIL)) {
                LJIILLIIL();
            } else {
                EventCenter.registerJsEventSubscriber("incentive_chat_group_indicator_event", this.g);
            }
        }
    }

    public final void LJIIZILJ(C1855240yGl c1855240yGl) {
        ChatRelation chatRelationLJJIJIL;
        if (this.c.isGroupChat() && (chatRelationLJJIJIL = C1855070yGU.LIZIZ.LJI().LJJIJIL(this.c.getConversationId())) != null && C1855640yHP.LIZIZ(chatRelationLJJIJIL)) {
            LJIILLIIL();
        }
        Map<String, AbstractC1855430yH4> value = this.d.getValue();
        if (value == null) {
            value = new LinkedHashMap<>();
        }
        value.put("IncentiveChat", c1855240yGl);
        this.d.setValue(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0yHV] */
    public DynamicIndicatorServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        this.d = new MutableLiveData<>(new LinkedHashMap());
        this.e = MapsKt__MapsKt.mutableMapOf(new Pair("IncentiveChat", new C1855660yHR(this)));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.f = conversationLJII != null ? ConversationExtKt.LJJL(conversationLJII) : null;
        this.g = new JsEventSubscriber() { // from class: X.0yHV
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                long jLIZIZ;
                int iLIZJ;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("event_type");
                } else {
                    string = null;
                }
                C1855690yHU c1855690yHULIZ = C970350bFW.LIZ(this.a.c.getConversationId());
                if (c1855690yHULIZ != null) {
                    jLIZIZ = c1855690yHULIZ.LIZIZ();
                    iLIZJ = c1855690yHULIZ.LIZJ();
                } else {
                    jLIZIZ = 0;
                    iLIZJ = 0;
                }
                if (Intrinsics.areEqual(string, "show")) {
                    long jLIZIZ2 = C1737530vCu.LIZIZ();
                    if (!DateUtils.LJI(jLIZIZ, jLIZIZ2)) {
                        iLIZJ++;
                    }
                    new C1855690yHU(jLIZIZ2, iLIZJ, this.a.f).LIZLLL(this.a.c.getConversationId(), true);
                    return;
                }
                if (!Intrinsics.areEqual(string, "click")) {
                    return;
                }
                this.a.LJIILLIIL();
            }
        };
    }
}
