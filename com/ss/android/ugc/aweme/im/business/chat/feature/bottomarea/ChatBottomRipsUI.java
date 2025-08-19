package com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea;

import X.C1708290uRk;
import X.C1718430ui6;
import X.C1719970uka;
import X.C1719980ukb;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1727210uwG;
import X.C568870MCs;
import X.C568890MCu;
import X.C871703Ma;
import X.InterfaceC1728110uxi;
import Y.AObjectS157S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMHideBottomLineSetting;
import com.ss.android.ugc.aweme.im.abtest.IMRefInputDrawerBgFix;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public class ChatBottomRipsUI extends NestedRipsUI<ChatBottomRipsLogic, C1708290uRk> implements ChatBottomApi, RefPanelApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View bottomTop;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public View dividerTipsContainer;
    public final ReadOnlyProperty drawerApi$delegate;
    public boolean hasWallpaper;
    public View inputActionContainer;
    public final InputPanelParams inputPanelParams;
    public int originBottomBgColor;
    public final ReadOnlyProperty panelApi$delegate;
    public View refPanelContainerV2;
    public final MutableLiveData<C568890MCu> refPanelLiveData;
    public int refVisibility;
    public final SessionInfo sessionInfo;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1a8a;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View getBottomTop() {
        return this.bottomTop;
    }

    public final int getOriginBottomBgColor() {
        return this.originBottomBgColor;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi
    public LiveData<C568890MCu> getRefPanelShowLiveData() {
        return this.refPanelLiveData;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final void deviderGone() {
        View view = this.bottomTop;
        if (view != null) {
            ViewExtensionKt.LJFF(view);
        }
    }

    public final void deviderShow() {
        View view = this.bottomTop;
        if (view != null) {
            ViewExtensionKt.LJI(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708290uRk initialState() {
        return new C1708290uRk(false, 3);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi
    public View getRoot() {
        if (getViewInstalled()) {
            View view = this.uiView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiView");
            } else {
                return view;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        if (!AbIMPreloadWithRedDot.LIZ()) {
            C1719980ukb.LJI(this.inputPanelParams);
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708290uRk provideInitialState() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            this.sessionInfo.setChatWallpaperSet(true);
            return new C1708290uRk(true, 2);
        }
        return new C1708290uRk(false, 3);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatBottomRipsUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChatBottomRipsUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChatBottomRipsUI.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChatBottomRipsUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Subscribe
    public final void onEvent(C1719970uka c1719970uka) {
        deviderShow();
    }

    public final void setBottomTop(View view) {
        this.bottomTop = view;
    }

    public final void setOriginBottomBgColor(int i) {
        this.originBottomBgColor = i;
    }

    private final void adjustWallpaper(View view) {
        view.setBackgroundColor(0);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi
    public void changeRefContainerVisibility(int i) {
        View view = this.refPanelContainerV2;
        if (view != null) {
            view.setVisibility(i);
        }
        changeBgByRef(this.refVisibility);
    }

    @Subscribe
    public final void onEvent(C1718430ui6 c1718430ui6) {
        if (c1718430ui6 == null) {
            return;
        }
        if (c1718430ui6.LIZ) {
            deviderShow();
        } else {
            deviderGone();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi
    public void setDividerVisibility(int i) {
        if (i == 0) {
            deviderShow();
        } else {
            deviderGone();
        }
    }

    private final void resetToNoWallpaper(View view) {
        Window window;
        RipsChatRoomFragment ripsChatRoomFragment;
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(view);
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (!(obj instanceof RipsChatRoomFragment) || (ripsChatRoomFragment = (RipsChatRoomFragment) obj) == null || (window = ripsChatRoomFragment.getWindow()) == null) {
            window = ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
        }
        C1727210uwG.LIZJ((Context) getInjectionAware().get(Context.class, null), window);
    }

    public final void changeBg(boolean z) {
        this.hasWallpaper = z;
        View view = null;
        if (z) {
            View view2 = this.uiView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiView");
            } else {
                view = view2;
            }
            adjustWallpaper(view);
            return;
        }
        View view3 = this.uiView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiView");
        } else {
            view = view3;
        }
        resetToNoWallpaper(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBottomRipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.refVisibility = 8;
        this.refPanelLiveData = new MutableLiveData<>();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.uiView = super.onCreateView(parent);
        this.originBottomBgColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(parent.getContext().getResources(), R.color.BGPrimary);
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomRipsUI.onCreateView.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1708290uRk) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C871703Ma(new ALambdaS918S0100000_34(this, 158)));
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ) {
            View view = this.uiView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiView");
                view = null;
            }
            this.inputActionContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwl);
        }
        View view2 = this.uiView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiView");
            return null;
        }
        return view2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi
    public void changeBgByRef(int i) {
        View view;
        if (!C568870MCs.LIZ) {
            return;
        }
        this.refVisibility = i;
        boolean z = false;
        if (i == 0 && (view = this.refPanelContainerV2) != null && view.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            if (this.hasWallpaper) {
                View view2 = this.inputActionContainer;
                if (view2 != null) {
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMyView().getContext(), R.color.__res_0x7f060fd2));
                }
            } else if (((Boolean) IMRefInputDrawerBgFix.LIZ.getValue()).booleanValue()) {
                if (ABIMExperienceOptPart1.LJIILJJIL()) {
                    View view3 = this.inputActionContainer;
                    if (view3 != null) {
                        view3.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
                    }
                } else {
                    View view4 = this.inputActionContainer;
                    if (view4 != null) {
                        view4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMyView().getContext(), R.color.BGPrimary));
                    }
                    String str = C1720520ulT.LIZ;
                    C1720520ulT.LIZIZ(this.inputActionContainer);
                }
            } else {
                View view5 = this.inputActionContainer;
                if (view5 != null) {
                    view5.setBackground(null);
                }
            }
        } else {
            View view6 = this.inputActionContainer;
            if (view6 != null) {
                view6.setBackground(null);
            }
        }
        C568890MCu c568890MCu = new C568890MCu(z, this.hasWallpaper);
        if (!Intrinsics.areEqual(this.refPanelLiveData.getValue(), c568890MCu)) {
            this.refPanelLiveData.setValue(c568890MCu);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        setRootView(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.f_o);
        if (this.sessionInfo.isConsultChat()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.dividerTipsContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.f_p);
        IMViewExtKt.setBottomMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (((Boolean) IMHideBottomLineSetting.LIZ.getValue()).booleanValue() && !C1719980ukb.LIZ(this.sessionInfo)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        this.bottomTop = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS157S0100000_19(myView, 62));
        }
        if (C568870MCs.LIZ) {
            View view = this.uiView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiView");
                view = null;
            }
            this.refPanelContainerV2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vt0);
        }
    }
}
