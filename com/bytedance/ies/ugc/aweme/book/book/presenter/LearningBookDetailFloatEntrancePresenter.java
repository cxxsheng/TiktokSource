package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.C0X3X;
import X.C10E0;
import X.C19253610Dz;
import X.C1EDE;
import X.C506240JmV;
import X.C817760Vvn;
import X.InterfaceC19255510Es;
import Y.ACListenerS50S0200000_38;
import Y.ATListenerS450S0200000_28;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFloatEntrancePresenter;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookDetailFloatEntrancePresenter extends LearningBookDetailBasePresenter {
    public DuxButton e;
    public final C19253610Dz f = new JsEventSubscriber() { // from class: X.10Dz
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            this.a.a0().A.setValue(null);
            LearningBookDetailFloatEntrancePresenter learningBookDetailFloatEntrancePresenter = this.a;
            DuxButton duxButton = learningBookDetailFloatEntrancePresenter.e;
            if (duxButton != null) {
                duxButton.setText(learningBookDetailFloatEntrancePresenter.b0());
            }
        }
    };

    @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventCenter.unregisterJsEventSubscriber("selfBookCommentDeleted", this.f);
    }

    public final String b0() {
        if (C10E0.LIZ(a0().A.getValue())) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115072);
            Intrinsics.checkNotNull(strLJFF);
            return strLJFF;
        }
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f115070);
        Intrinsics.checkNotNull(strLJFF2);
        return strLJFF2;
    }

    @Override // X.C10FX
    public final void W() {
        C1EDE bottomSheetBehaviorCallBack;
        Dialog panelDialog;
        ViewGroup viewGroup;
        InterfaceC19255510Es interfaceC19255510Es = this.c;
        if (interfaceC19255510Es != null && (panelDialog = interfaceC19255510Es.getPanelDialog()) != null && (viewGroup = (ViewGroup) panelDialog.findViewById(android.R.id.content)) != null) {
            LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d216c, viewGroup);
            DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.oj__res_0x7f0a6168);
            if (duxButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS50S0200000_38(duxButton, this, 0));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxButton, new ATListenerS450S0200000_28(this, duxButton, 2));
            } else {
                duxButton = null;
            }
            this.e = duxButton;
        }
        InterfaceC19255510Es interfaceC19255510Es2 = this.c;
        if (interfaceC19255510Es2 != null && (bottomSheetBehaviorCallBack = interfaceC19255510Es2.getBottomSheetBehaviorCallBack()) != null && (bottomSheetBehaviorCallBack instanceof C0X3X)) {
            ((C0X3X) bottomSheetBehaviorCallBack).d = new ALambdaS975S0100000_38(this, 3);
        }
    }

    @Override // X.C10FX
    public final void X() {
        a0().l.observe(getFragment(), new C506240JmV(new ALambdaS922S0100000_38(this, 37)));
        a0().z.observe(getFragment(), new C506240JmV(new ALambdaS922S0100000_38(this, 38)));
        a0().A.observe(getFragment(), new C506240JmV(new ALambdaS922S0100000_38(this, 39)));
        EventCenter.registerJsEventSubscriber("selfBookCommentDeleted", this.f);
    }
}
