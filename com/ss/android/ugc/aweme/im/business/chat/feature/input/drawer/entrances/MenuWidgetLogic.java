package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C777170UTw;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class MenuWidgetLogic extends NestedRipsLogic<C777170UTw> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty inputMenuApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final InputMenuApi getInputMenuApi() {
        return (InputMenuApi) this.inputMenuApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void show() {
        setState(AFLambdaS377S0000000_19.get$arr$(365));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MenuWidgetLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MenuWidgetLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MenuWidgetLogic.class, "inputMenuApi", "getInputMenuApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/menu/InputMenuApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.inputMenuApi$delegate = getInjectionAware().LJIIIZ(this, InputMenuApi.class, null);
    }

    public final void onChannelClick(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        AbstractC1718440ui7 abstractC1718440ui72;
        Intrinsics.checkNotNullParameter(view, "view");
        if (abstractC1718440ui7 == null) {
            return;
        }
        if (CommonActionBar.LJIJJLI.contains(Integer.valueOf(abstractC1718440ui7.LIZLLL()))) {
            view.setSelected(!view.isSelected());
            if (view.isSelected()) {
                abstractC1718440ui72 = abstractC1718440ui7;
            } else {
                abstractC1718440ui72 = null;
            }
            getDrawerApi().onChannelSelected(abstractC1718440ui72);
        }
        IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-SEARCH_GIF-switchInput-IInputView.SEARCH_GIF_PANEL", null);
        getInputMenuApi().show();
        getDrawerApi().onChannelClick(view, abstractC1718440ui7);
    }
}
