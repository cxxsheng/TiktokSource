package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1707880uR5;
import X.C1708080uRP;
import X.C1720520ulT;
import X.C1722330uoO;
import X.InterfaceC1728110uxi;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RootUI;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ConsultChatRoomRootUI extends RootUI<ConsultChatRoomRootLogic> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final boolean isHalf;
    public final KeyboardHelper keyboardHelper;
    public final InputPanelParams mInputPanelParams;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d17fe;
    }

    @Override // com.ss.android.ugc.aweme.rips.RootUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 650));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.keyboardHelper.LIZLLL;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            viewTreeObserverOnGlobalLayoutListenerC1216860hf7.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        this.keyboardHelper.LJ = true;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        this.keyboardHelper.LIZLLL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ConsultChatRoomRootUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.keyboardHelper.LIZLLL;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1216860hf7);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultChatRoomRootUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = sessionInfo;
        this.isHalf = sessionInfo.getLoadingByHalfScreen();
        this.mInputPanelParams = new InputPanelParams(sessionInfo);
        this.keyboardHelper = new KeyboardHelper(sessionInfo.getConversationId());
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }

    private final void handleStatusView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!this.sessionInfo.getFromHalfScreen() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.height = C1722330uoO.LJ((Context) getInjectionAware().get(Context.class, null));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(ABIMExperienceOptPart1.LJIILL());
            } else {
                C1720520ulT.LIZ(ImResUtilKt.getColor((Context) getInjectionAware().get(Context.class, null), R.color.BGPrimary), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Window window;
        RipsChatRoomFragment ripsChatRoomFragment;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (!(obj instanceof RipsChatRoomFragment) || (ripsChatRoomFragment = (RipsChatRoomFragment) obj) == null || (window = ripsChatRoomFragment.getWindow()) == null) {
            window = ((Activity) getInjectionAware().get(FragmentActivity.class, null)).getWindow();
        }
        handleStatusView(myView);
        KeyboardHelper keyboardHelper = this.keyboardHelper;
        Context context = ZoomUtils.LJIIIIZZ((Context) getInjectionAware().get(Context.class, null));
        Intrinsics.checkNotNull(context);
        PanelApi panelApi = getPanelApi();
        keyboardHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelApi, "panelApi");
        keyboardHelper.LIZIZ = context;
        keyboardHelper.LJFF = panelApi;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.dgh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        keyboardHelper.LIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, window);
    }
}
