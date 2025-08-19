package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C0K0H;
import X.C1717500ugb;
import X.C1718790uig;
import X.InterfaceC1717760uh1;
import X.InterfaceC1718370ui0;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS145S0110000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class AbsWidgetUI<logic extends BasicRipsLogic<state>, state extends State> extends RipsUI<logic, state> implements InterfaceC1717760uh1 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public AbstractC1718440ui7 channel;
    public InputChannelItemView channelItemView;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public View thisView;

    @Override // X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        return true;
    }

    @Override // X.InterfaceC1717760uh1
    public abstract /* synthetic */ AbstractC1718440ui7 exposureChannel();

    public abstract /* synthetic */ AbstractC1718440ui7 generateChannel();

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1add;
    }

    public void listenCurSelectedChannel() {
    }

    public abstract /* synthetic */ void listenDrawerExposure();

    public abstract /* synthetic */ void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7);

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InputChannelItemView getChannelItemView() {
        return this.channelItemView;
    }

    public void bind() {
        InputChannelItemView inputChannelItemView = this.channelItemView;
        if (inputChannelItemView != null) {
            inputChannelItemView.LIZ(getChannel(), 0);
        }
    }

    public final AbstractC1718440ui7 getChannel() {
        AbstractC1718440ui7 abstractC1718440ui7 = this.channel;
        if (abstractC1718440ui7 != null) {
            return abstractC1718440ui7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channel");
        return null;
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final View getThisView() {
        View view = this.thisView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("thisView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        setChannel(generateChannel());
        super.onCreate();
    }

    public final boolean isCurrentVisible() {
        if (!getViewInstalled() || getMyView().getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        InputChannelItemView inputChannelItemView = this.channelItemView;
        if (inputChannelItemView != null) {
            AbstractC1718440ui7 abstractC1718440ui7 = inputChannelItemView.f;
            if (abstractC1718440ui7 != null) {
                abstractC1718440ui7.LIZLLL = null;
            }
            inputChannelItemView.e = null;
            inputChannelItemView.a = null;
            inputChannelItemView.f = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbsWidgetUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbsWidgetUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1717760uh1
    public void gone() {
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("组件隐藏:");
        sb.append(getClass().getSimpleName());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!getViewInstalled()) {
            return;
        }
        ViewExtensionKt.LJFF(getMyView());
        getChannel().getClass();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData liveDataLIZIZ;
        super.onAttach();
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0H(new ALambdaS918S0100000_34(this, 277)));
        }
        listenDrawerExposure();
        listenCurSelectedChannel();
    }

    public final void setChannelItemView(InputChannelItemView inputChannelItemView) {
        this.channelItemView = inputChannelItemView;
    }

    public void active(boolean z) {
        getChannel().LIZJ = z;
    }

    @Override // X.InterfaceC1717760uh1
    public void onChatInfoReady(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }

    public void select(boolean z) {
        getChannel().LIZIZ = z;
    }

    public final void setChannel(AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(abstractC1718440ui7, "<set-?>");
        this.channel = abstractC1718440ui7;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
    }

    public InputChannelItemView getChannelView(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.lw1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (InputChannelItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1717760uh1
    public void visible(boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("组件展示:");
        sb.append(getClass().getSimpleName());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1718790uig.LIZ(this, new ALambdaS145S0110000_34(z, (boolean) this, 3));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.thisView = super.onCreateView(parent);
        InputChannelItemView channelView = getChannelView(getThisView());
        channelView.LIZLLL(getChannel().LIZ.LIZ.getConversationId());
        channelView.LIZ(getChannel(), 0);
        RemoteImageView icon = channelView.getIcon();
        if (icon != null) {
            ViewExtensionKt.LIZLLL(icon, 17);
        }
        ViewExtensionKt.LIZLLL(channelView, 17);
        channelView.setChannelClickListener(new InterfaceC1718370ui0(this) { // from class: X.0uiG
            public final /* synthetic */ AbsWidgetUI<logic, state> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1718370ui0
            public final void LIZ(View view, AbstractC1718440ui7 abstractC1718440ui7, int i, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.onChannelClicked(view, abstractC1718440ui7);
            }
        });
        this.channelItemView = channelView;
        return getThisView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsWidgetUI(InterfaceC1728110uxi ripsContext, boolean z, boolean z2, TaskPriority logicPriority, TaskPriority uiPriority, DisplayTiming displayTiming) {
        super(ripsContext, z, z2, logicPriority, uiPriority, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(logicPriority, "logicPriority");
        Intrinsics.checkNotNullParameter(uiPriority, "uiPriority");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }
}
