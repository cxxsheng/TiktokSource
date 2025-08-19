package com.ss.android.ugc.aweme.im.format.chatroom.single.tips;

import X.C969840bEh;
import X.InterfaceC1734660v8H;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi;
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
public final class FormatIdleTipsLogic extends BasicPriorityContainerLogic<C969840bEh> implements IdleTipsApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty inputTipsApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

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
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: com.ss.android.ugc.aweme.im.format.chatroom.single.tips.FormatIdleTipsLogic.observePanelChange.1
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (i == -1) {
                    FormatIdleTipsLogic.this.postState(AFLambdaS392S0000000_34.get$arr$(208));
                } else {
                    FormatIdleTipsLogic.this.postState(AFLambdaS392S0000000_34.get$arr$(209));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsApi
    public void forceClose() {
        postState(AFLambdaS392S0000000_34.get$arr$(207));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatIdleTipsLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatIdleTipsLogic.class, "inputTipsApi", "getInputTipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/inputtips/InputTipsApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatIdleTipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.inputTipsApi$delegate = getInjectionAware().LJIIIZ(this, InputTipsApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
