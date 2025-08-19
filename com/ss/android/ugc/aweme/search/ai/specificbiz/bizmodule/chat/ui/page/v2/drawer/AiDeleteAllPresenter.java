package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer;

import X.C1203320hJH;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiDeleteAllPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 824));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 559));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 560));
    public final C1203320hJH d = new JsEventSubscriber() { // from class: X.0hJH
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Long lValueOf;
            C1203740hJx c1203740hJx;
            NextLiveData<Boolean> nextLiveData;
            C1203310hJG c1203310hJG;
            C1203310hJG c1203310hJG2;
            XDynamic xDynamic;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            if (params != null && (xDynamic = params.get("timestamp")) != null) {
                lValueOf = Long.valueOf((long) xDynamic.asDouble());
            } else {
                lValueOf = null;
            }
            C1203740hJx c1203740hJx2 = (C1203740hJx) this.a.a.getValue();
            if (c1203740hJx2 != null && (c1203310hJG2 = c1203740hJx2.b) != null) {
                String gid = c1203310hJG2.LIZ.LIZ.getGroupId();
                Intrinsics.checkNotNullParameter(gid, "gid");
                C1200420hEb.LIZ.remove(gid);
                c1203310hJG2.LIZJ.clear();
            }
            AiContextViewModel aiContextViewModel = (AiContextViewModel) this.a.b.getValue();
            if (aiContextViewModel != null) {
                aiContextViewModel.Zk1();
                aiContextViewModel.bl1().clearAll();
            }
            C1203740hJx c1203740hJx3 = (C1203740hJx) this.a.a.getValue();
            if (c1203740hJx3 != null) {
                NextLiveData<Long> nextLiveData2 = c1203740hJx3.f;
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                }
                nextLiveData2.setValue(lValueOf);
            }
            C1203740hJx c1203740hJx4 = (C1203740hJx) this.a.a.getValue();
            if ((c1203740hJx4 == null || (c1203310hJG = c1203740hJx4.b) == null || c1203310hJG.LIZJ((AiContextViewModel) this.a.b.getValue(), null)) && (c1203740hJx = (C1203740hJx) this.a.a.getValue()) != null) {
                c1203740hJx.al1(PageSwitchAction.OPEN, AiPageStateV2.WELCOME, null);
            }
            C1209880hTr c1209880hTr = (C1209880hTr) this.a.c.getValue();
            if (c1209880hTr != null && (nextLiveData = c1209880hTr.k) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventCenter.unregisterJsEventSubscriber("clear_history", this.d);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        EventCenter.registerJsEventSubscriber("clear_history", this.d);
    }
}
