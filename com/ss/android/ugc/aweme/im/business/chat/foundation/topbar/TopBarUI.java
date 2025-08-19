package com.ss.android.ugc.aweme.im.business.chat.foundation.topbar;

import X.C1708550uSA;
import X.C1708580uSD;
import X.InterfaceC1708560uSB;
import X.InterfaceC1728110uxi;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class TopBarUI<logic extends BasicRipsLogic<state>, state extends C1708580uSD> extends RipsUI<logic, state> implements InterfaceC1708560uSB<state> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatStillServiceLogic$delegate;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public Drawable myViewBg;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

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

    public LiveData<state> getMyState() {
        return getUiState();
    }

    public ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public ChatListStillServiceLogic getChatStillServiceLogic() {
        return (ChatListStillServiceLogic) this.chatStillServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public LifecycleOwner getOwner() {
        return (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        if (getViewInstalled()) {
            reset(getMyView());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopBarUI.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1708560uSB
    public void reset(View view) {
        C1708550uSA.LIZIZ(view, this);
    }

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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C1708550uSA.LIZ(myView, this);
        setMyViewBg(myView.getBackground());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopBarUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.chatStillServiceLogic$delegate = getInjectionAware().LJI(this, ChatListStillServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
    }
}
