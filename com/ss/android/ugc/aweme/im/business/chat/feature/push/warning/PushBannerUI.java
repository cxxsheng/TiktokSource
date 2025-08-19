package com.ss.android.ugc.aweme.im.business.chat.feature.push.warning;

import X.C03K7;
import X.C1511405p7;
import X.C1708550uSA;
import X.C1709240uTH;
import X.InterfaceC1708560uSB;
import X.InterfaceC1728110uxi;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.BackGroundType;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class PushBannerUI extends BasicPushBannerUI implements InterfaceC1708560uSB<C1709240uTH> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public float barHeight;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatStillServiceLogic$delegate;
    public final ReadOnlyProperty coverOffsetServiceLogic$delegate;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public Drawable myViewBg;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI
    public void onBannerShowFirst() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI
    public float getBarHeight() {
        return this.barHeight;
    }

    @Override // X.InterfaceC1708560uSB
    public ViewTreeObserver.OnGlobalLayoutListener getGlobalLayoutListener() {
        return this.globalLayoutListener;
    }

    public Drawable getMyViewBg() {
        return this.myViewBg;
    }

    public SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public int getBgResourceType() {
        return BackGroundType.COLOR.getValue();
    }

    @Override // X.InterfaceC1708560uSB
    public LiveData<C1709240uTH> getMyState() {
        return getUiState();
    }

    public ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // X.InterfaceC1708560uSB
    public ChatListStillServiceLogic getChatStillServiceLogic() {
        return (ChatListStillServiceLogic) this.chatStillServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final CoverOffsetServiceLogic getCoverOffsetServiceLogic() {
        return (CoverOffsetServiceLogic) this.coverOffsetServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // X.InterfaceC1708560uSB
    public LifecycleOwner getOwner() {
        return (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
    }

    public void initBackGround() {
        C1511405p7.LIZ(R.drawable.im_bg_cell_ripple_primary_banner, getMyView());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        IMLog2.LIZ(IMModuleTag.CHAT_ROOM, "layout resource", null);
        return setNormalBarHeightAndGetResource();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onStop() {
        super.onStop();
        reset(getMyView());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public BasicPushBannerLogic provideLogic() {
        return new PushBannerLogic(getInjectionAware());
    }

    public int setNormalBarHeightAndGetResource() {
        setBarHeight(44.0f);
        return R.layout.__res_0x7f0d1ce3;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PushBannerUI.class, "coverOffsetServiceLogic", "getCoverOffsetServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/CoverOffsetServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PushBannerUI.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PushBannerUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1708560uSB
    public void reset(View view) {
        C1708550uSA.LIZIZ(view, this);
    }

    public void setBarHeight(float f) {
        this.barHeight = f;
    }

    @Override // X.InterfaceC1708560uSB
    public void setGlobalLayoutListener(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.globalLayoutListener = onGlobalLayoutListener;
    }

    public void setMyViewBg(Drawable drawable) {
        this.myViewBg = drawable;
    }

    @Override // X.InterfaceC1708560uSB
    public Unit setMarginTopForFirstView(RecyclerView recyclerView) {
        return C1708550uSA.LIZJ(recyclerView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushBannerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.barHeight = 44.0f;
        this.coverOffsetServiceLogic$delegate = getInjectionAware().LJI(this, CoverOffsetServiceLogic.class, null);
        this.chatStillServiceLogic$delegate = getInjectionAware().LJI(this, ChatListStillServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C1708550uSA.LIZ(myView, this);
        IMLog2.LIZ(IMModuleTag.CHAT_ROOM, "on view created", null);
        View dividerView = getDividerView();
        if (dividerView != null) {
            dividerView.setVisibility(0);
        }
        initBackGround();
        setMyViewBg(myView.getBackground());
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.push.warning.PushBannerUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1709240uTH) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03K7(new ALambdaS507S0200000_34(myView, this, 45)));
    }
}
