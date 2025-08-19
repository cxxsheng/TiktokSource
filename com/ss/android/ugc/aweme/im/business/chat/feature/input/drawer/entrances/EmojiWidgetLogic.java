package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C1718460ui9;
import X.C1718510uiE;
import X.C1740300vHN;
import X.C777180UTx;
import android.content.Context;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ImEmojiPanelLandingStrategySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class EmojiWidgetLogic extends BasicRipsLogic<C777180UTx> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty drawerApi$delegate;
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EmojiWidgetLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EmojiWidgetLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }

    private final void landingEmojiTypeIfNeed(AbstractC1718440ui7 abstractC1718440ui7) {
        int iLIZIZ;
        if (abstractC1718440ui7 instanceof C1718460ui9) {
            EmojiServiceProxy.get().LIZLLL();
            if (C1740300vHN.LJIILL) {
                EmojiServiceProxy.get().LIZLLL();
                C1740300vHN.LJIILL = false;
                getPanelApi().landingToCloneXTab();
                return;
            }
            C1718510uiE c1718510uiE = (C1718510uiE) ImEmojiPanelLandingStrategySetting.LIZ.getValue();
            if (c1718510uiE != null && (iLIZIZ = c1718510uiE.LIZIZ()) != -1 && ((C1718460ui9) abstractC1718440ui7).LJIILL(iLIZIZ)) {
                getPanelApi().landingToTargetTab(iLIZIZ, new ALambdaS134S0101000_34(abstractC1718440ui7, iLIZIZ, 5));
                return;
            }
            IEmojiChoosePanel emojiChoosePanel = getPanelApi().getEmojiChoosePanel();
            if (emojiChoosePanel == null) {
                return;
            }
            emojiChoosePanel.LJIILJJIL(new ALambdaS918S0100000_34(this, 286));
        }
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
            if (abstractC1718440ui72 != null) {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-EMOJI-switchPanel-IInputView.EMOJI_PANEL", null);
                getPanelApi().switchPanel(1, "obtainChannelClickListener", false);
                Task.call(new Callable() { // from class: X.0vdB
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        new C1854550yFe();
                        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
                        c1854620yFl.LIZ.setEventName("click_emoji");
                        c1854620yFl.LIZ.setLabelName("chat");
                        C1866710yZG.onEvent(c1854620yFl);
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getIOExecutor());
                view.setContentDescription(((Context) getInjectionAware().get(Context.class, null)).getResources().getString(R.string.__res_0x7f113ab6));
                landingEmojiTypeIfNeed(abstractC1718440ui7);
                getDrawerApi().switchInput(4, false, false);
                EmojiBusinessMobHelper.LIZIZ();
            } else {
                IMLog2.LJIIJ(IMModuleTag.InputDrawer, "when-EMOJI-switchPanel-IInputView.TEXT", null);
                getDrawerApi().switchInput(4, true, false);
                view.setContentDescription(((Context) getInjectionAware().get(Context.class, null)).getResources().getString(R.string.__res_0x7f113a9b));
            }
            getDrawerApi().onChannelSelected(abstractC1718440ui72);
        }
        getDrawerApi().onChannelClick(view, abstractC1718440ui7);
    }
}
