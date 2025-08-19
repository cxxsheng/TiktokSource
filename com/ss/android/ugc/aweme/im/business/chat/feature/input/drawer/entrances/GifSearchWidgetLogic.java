package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C0UU0;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GifSearchWidgetLogic extends BasicRipsLogic<C0UU0> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void show() {
        setState(AFLambdaS377S0000000_19.get$arr$(364));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GifSearchWidgetLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GifSearchWidgetLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifSearchWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
    }

    public final void onChannelClick(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        boolean z;
        AbstractC1718440ui7 abstractC1718440ui72;
        Intrinsics.checkNotNullParameter(view, "view");
        if (abstractC1718440ui7 == null) {
            return;
        }
        if (CommonActionBar.LJIJJLI.contains(Integer.valueOf(abstractC1718440ui7.LIZLLL()))) {
            if (view.isSelected() && view.isActivated()) {
                z = true;
            } else {
                z = false;
            }
            view.setSelected(!z);
            if (view.isSelected()) {
                abstractC1718440ui72 = abstractC1718440ui7;
            } else {
                abstractC1718440ui72 = null;
            }
            getDrawerApi().onChannelSelected(abstractC1718440ui72);
        }
        IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-SEARCH_GIF-switchInput-IInputView.SEARCH_GIF_PANEL", null);
        getPanelApi().switchPanel(9, "obtainChannelClickListener4", false);
        getDrawerApi().onChannelClick(view, abstractC1718440ui7);
    }
}
