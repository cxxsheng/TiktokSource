package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1180104cm;
import X.C1720910um6;
import X.C1720930um8;
import X.C1720970umC;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class ChatTitleUI extends RipsUI<ChatTitleLogical, C1720970umC> implements InterfaceC1720920um7 {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatAvatarApi$delegate;
    public final boolean inViewZoom;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d066f;
    }

    @Override // X.InterfaceC1720920um7
    public boolean needShow() {
        return true;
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

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return new C1720910um6(-2, -2);
    }

    public final ChatAvatarApi getChatAvatarApi() {
        return (ChatAvatarApi) this.chatAvatarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720970umC initialState() {
        return new C1720970umC(null, 7);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatTitleUI.class, "chatAvatarApi", "getChatAvatarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/component/ChatAvatarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatAvatarApi$delegate = getInjectionAware().LJI(this, ChatAvatarApi.class, null);
        this.inViewZoom = ZoomUtils.LJIIIZ((Context) getInjectionAware().get(Context.class, null));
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS40S0100000_2(this, 2383));
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1180104cm(new ALambdaS507S0200000_34(myView, this, 51)));
    }
}
