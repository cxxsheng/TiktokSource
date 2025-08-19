package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.C1720090ukm;
import X.C1720910um6;
import X.C1720930um8;
import X.C1721220umb;
import X.C514700K0j;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarApi;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleTypingUI extends RipsUI<SingleTypingLogic, C1720090ukm> implements InterfaceC1720920um7 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatAvatarApi$delegate;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d43c8;
    }

    @Override // X.InterfaceC1720920um7
    public void onHide() {
    }

    @Override // X.InterfaceC1720920um7
    public void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720090ukm initialState() {
        return new C1720090ukm(0);
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(-2, -2);
    }

    private final boolean getCanShow() {
        return getTitleController().getTitleScene().getValue() instanceof C1721220umb;
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ChatAvatarApi getChatAvatarApi() {
        return (ChatAvatarApi) this.chatAvatarApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        C1720090ukm value = getUiState().getValue();
        if (value != null && value.a != 0 && getCanShow()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        getUiState().observe(getLifecycleOwner(), new C514700K0j(new ALambdaS918S0100000_34(this, 463)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleTypingUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleTypingUI.class, "chatAvatarApi", "getChatAvatarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/component/ChatAvatarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTypingUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
        this.chatAvatarApi$delegate = getInjectionAware().LJIIIZ(this, ChatAvatarApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        RipsLiveDataDslKt.LIZ(getUiState()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514700K0j(new ALambdaS507S0200000_34(myView, this, 49)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS53S0100000_16(this, 76));
    }
}
