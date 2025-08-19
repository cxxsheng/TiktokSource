package com.ss.android.ugc.aweme.im.business.chat.feature.msganchor;

import X.C0K0O;
import X.C1709290uTM;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.DrawerStateEnum;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupChatMessageAnchorUI extends NestedRipsUI<GroupChatMessageAnchorLogic, C1709290uTM> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public boolean marginWithTopBar;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty topBarApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d170e;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1709290uTM initialState() {
        return new C1709290uTM(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        bindAnchorInternal();
    }

    private final void bindAnchorInternal() {
        attach(new ALambdaS865S0100000_34(this, 314));
    }

    private final TopBarApi getTopBarApi() {
        return (TopBarApi) this.topBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupChatMessageAnchorUI.class, "topBarApi", "getTopBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/foundation/topbar/TopBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void updateVisibility() {
        LiveData<Integer> expandStatus;
        View myView = getMyView();
        TopBarApi topBarApi = getTopBarApi();
        int i = 0;
        if (topBarApi != null && (expandStatus = topBarApi.getExpandStatus()) != null) {
            Integer value = expandStatus.getValue();
            int state = DrawerStateEnum.DrawerOpen.getState();
            if (value != null && value.intValue() == state) {
                i = 8;
            }
        }
        myView.setVisibility(i);
    }

    private final void adapterTopBarHeight() {
        LiveData<Integer> expandStatus;
        LiveData<Boolean> showStatus;
        updateTopMargin();
        updateVisibility();
        TopBarApi topBarApi = getTopBarApi();
        if (topBarApi != null && (showStatus = topBarApi.getShowStatus()) != null) {
            showStatus.observe(getLifecycleOwner(), new C0K0O(new ALambdaS918S0100000_34(this, 349)));
        }
        TopBarApi topBarApi2 = getTopBarApi();
        if (topBarApi2 != null && (expandStatus = topBarApi2.getExpandStatus()) != null) {
            expandStatus.observe(getLifecycleOwner(), new C0K0O(new ALambdaS918S0100000_34(this, 350)));
        }
    }

    public final void updateTopMargin() {
        boolean zAreEqual;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        TopBarApi topBarApi;
        LiveData<Boolean> showStatus;
        TopBarApi topBarApi2 = getTopBarApi();
        if (topBarApi2 != null && (showStatus = topBarApi2.getShowStatus()) != null) {
            zAreEqual = Intrinsics.areEqual(showStatus.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            ViewGroup.LayoutParams layoutParams = getMyView().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null && (topBarApi = getTopBarApi()) != null) {
                marginLayoutParams2.topMargin = Math.max(0, Integer.valueOf(topBarApi.topBarHeight()).intValue() - UExKt.LIZIZ(20));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMyView(), marginLayoutParams2);
            }
            this.marginWithTopBar = true;
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = getMyView().getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMyView(), marginLayoutParams);
        }
        this.marginWithTopBar = false;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        adapterTopBarHeight();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatMessageAnchorUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.topBarApi$delegate = getInjectionAware().LJI(this, TopBarApi.class, null);
    }
}
