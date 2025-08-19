package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C1717500ugb;
import X.C777190UTy;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class PlusPanelWidgetLogic extends BasicRipsLogic<C777190UTy> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty drawerApi$delegate;
    public Integer lastPanelType;
    public final ReadOnlyProperty panelApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    private final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PlusPanelWidgetLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PlusPanelWidgetLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlusPanelWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }

    public final void onChannelClick(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        boolean z;
        AbstractC1718440ui7 abstractC1718440ui72;
        C1717500ugb value;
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
            Integer numValueOf = null;
            if (view.isSelected()) {
                abstractC1718440ui72 = abstractC1718440ui7;
            } else {
                abstractC1718440ui72 = null;
            }
            if (abstractC1718440ui72 != null) {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-MULTI_PANEL-switchPanel-IInputView.MULTI_PANEL", null);
                getPanelApi().switchPanel(2, "obtainChannelClickListener3", false);
                LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
                if (exposureState != null && (value = exposureState.getValue()) != null) {
                    numValueOf = Integer.valueOf(value.LJFF);
                }
                this.lastPanelType = numValueOf;
                getDrawerApi().switchInput(4, false, false);
            } else {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-EMOJI-switchPanel-IInputView.TEXT", null);
                Integer num = this.lastPanelType;
                if (num != null && num.intValue() == -1) {
                    getDrawerApi().switchInput(4, false, false);
                    getPanelApi().switchPanel(-1, "obtainChannelClickListener6", false);
                } else {
                    getDrawerApi().switchInput(4, true, false);
                }
            }
            getDrawerApi().onChannelSelected(abstractC1718440ui72);
        }
        getDrawerApi().onChannelClick(view, abstractC1718440ui7);
    }
}
