package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren;

import X.C1713080uZT;
import X.C1713120uZX;
import X.C1723450uqC;
import X.InterfaceC1734660v8H;
import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.SimplePriorityLogic;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class PigeonDarenTipLogic extends SimplePriorityLogic<C1713080uZT> implements PigeonDarenTipApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1713120uZX Companion;
    public boolean canShow;
    public Conversation conversation;
    public final ReadOnlyProperty idleTipsApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    public boolean enableShowPigeonBar() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipApi
    public String getPigeonTipShowHint() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        return false;
    }

    public final Conversation getConversation() {
        return this.conversation;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observePanelChange();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        this.canShow = false;
        hide();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        this.canShow = true;
        show();
    }

    public final void updateInputPanelHeight() {
        getIdleTipsApi().onStripShow();
    }

    private final IdleTipsApi getIdleTipsApi() {
        return (IdleTipsApi) this.idleTipsApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uZW
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (i == -1) {
                    this.a.show();
                } else {
                    this.a.hide();
                }
            }
        });
    }

    public final void hide() {
        setState(AFLambdaS392S0000000_34.get$arr$(32));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        if (!enableShowPigeonBar()) {
            performHide();
        }
    }

    public final void show() {
        if (!shouldShow()) {
            return;
        }
        setState(new ALambdaS918S0100000_34(this, NitaOptAB.OPEN_ALL)).LIZ(new ALambdaS971S0100000_34(this, 10));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uZX] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PigeonDarenTipLogic.class, "idleTipsApi", "getIdleTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/idletips/IdleTipsApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PigeonDarenTipLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0uZX
        };
    }

    public final void setConversation(Conversation conversation) {
        this.conversation = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonDarenTipLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.idleTipsApi$delegate = getInjectionAware().LJIIIZ(this, IdleTipsApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.conversation = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
    }
}
