package com.ss.android.ugc.aweme.im.business.chat.feature.stranger.noticetopbar;

import X.C1709250uTI;
import X.C872003Md;
import X.InterfaceC1728110uxi;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class StrangerChatNoticeTopBarUI extends TopBarUI<StrangerChatNoticeTopBarLogic, C1709250uTI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatStillServiceLogic$delegate;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public Drawable myViewBg;
    public TextView noticeGuideTv;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty topBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1b50;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, X.InterfaceC1708560uSB
    public ViewTreeObserver.OnGlobalLayoutListener getGlobalLayoutListener() {
        return this.globalLayoutListener;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public Drawable getMyViewBg() {
        return this.myViewBg;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, X.InterfaceC1708560uSB
    public LiveData<C1709250uTI> getMyState() {
        return getUiState();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709250uTI initialState() {
        return new C1709250uTI(false, false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, X.InterfaceC1708560uSB
    public ChatListStillServiceLogic getChatStillServiceLogic() {
        return (ChatListStillServiceLogic) this.chatStillServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, X.InterfaceC1708560uSB
    public LifecycleOwner getOwner() {
        return (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
    }

    public final TopBarApi getTopBarApi() {
        return (TopBarApi) this.topBarApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final void hideWithAnimation() {
        getMyView().setVisibility(8);
    }

    public final void showWithAnimation() {
        getMyView().setVisibility(0);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StrangerChatNoticeTopBarUI.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StrangerChatNoticeTopBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StrangerChatNoticeTopBarUI.class, "topBarApi", "getTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/topbar/TopBarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final void observeUiState() {
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C872003Md(new ALambdaS918S0100000_34(this, 434)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.stranger.noticetopbar.StrangerChatNoticeTopBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709250uTI) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(340)).observe(getLifecycleOwner(), new C872003Md(new ALambdaS918S0100000_34(this, 435)));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, X.InterfaceC1708560uSB
    public void setGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.globalLayoutListener = onGlobalLayoutListener;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI
    public void setMyViewBg(Drawable drawable) {
        this.myViewBg = drawable;
    }

    private final void initView(View view) {
        this.noticeGuideTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerChatNoticeTopBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatStillServiceLogic$delegate = getInjectionAware().LJI(this, ChatListStillServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.topBarApi$delegate = getInjectionAware().LJI(this, TopBarApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        ChatListStillServiceLogic chatStillServiceLogic = getChatStillServiceLogic();
        if (chatStillServiceLogic != null) {
            chatStillServiceLogic.d = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        super.onViewCreated(myView);
        initView(myView);
        observeUiState();
    }
}
