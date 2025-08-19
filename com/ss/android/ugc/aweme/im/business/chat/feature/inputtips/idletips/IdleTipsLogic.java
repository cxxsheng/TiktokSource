package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips;

import X.C1713070uZS;
import X.C568870MCs;
import X.InterfaceC1723540uqL;
import X.InterfaceC1734660v8H;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicPriorityContainerLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class IdleTipsLogic extends BasicPriorityContainerLogic<C1713070uZS> implements IdleTipsApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty inputTipsApi$delegate;
    public final boolean isSilent;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    public boolean tryInterceptShouldCheckPriority() {
        return false;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observePanelChange();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi
    public void onStripShow() {
        getInputTipsApi().handleTipsHeightChanged();
    }

    private final InputTipsApi getInputTipsApi() {
        return (InputTipsApi) this.inputTipsApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsLogic.observePanelChange.1
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (i == -1) {
                    IdleTipsLogic.this.postState(AFLambdaS392S0000000_34.get$arr$(70));
                } else {
                    IdleTipsLogic.this.postState(AFLambdaS392S0000000_34.get$arr$(71));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi
    public void forceClose() {
        postState(AFLambdaS392S0000000_34.get$arr$(69));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IdleTipsLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IdleTipsLogic.class, "inputTipsApi", "getInputTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/InputTipsApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityContainerLogic
    public boolean shouldCheckPriority() {
        if (this.isSilent) {
            postState(AFLambdaS392S0000000_34.get$arr$(74));
            return false;
        }
        if (tryInterceptShouldCheckPriority()) {
            postState(AFLambdaS392S0000000_34.get$arr$(75));
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdleTipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.inputTipsApi$delegate = getInjectionAware().LJIIIZ(this, InputTipsApi.class, null);
        this.isSilent = ((Boolean) getInjectionAware().get(Boolean.class, "isSilent")).booleanValue();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityContainerLogic
    public void onCurShowPriorityChange(InterfaceC1723540uqL interfaceC1723540uqL, InterfaceC1723540uqL interfaceC1723540uqL2) {
        super.onCurShowPriorityChange(interfaceC1723540uqL, interfaceC1723540uqL2);
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ) {
            if (interfaceC1723540uqL2 == null) {
                setState(AFLambdaS392S0000000_34.get$arr$(72));
            } else {
                setState(AFLambdaS392S0000000_34.get$arr$(73));
            }
        }
    }
}
