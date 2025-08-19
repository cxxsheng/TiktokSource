package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.C1720910um6;
import X.C1721240umd;
import X.InterfaceC1728110uxi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class LeaveReportUI extends BasicIconSlotUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LeaveReportUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, X.InterfaceC1720920um7
    public boolean needShow() {
        Object value;
        if (getViewInstalled()) {
            value = getTitleController().getTitleScene().getValue();
        } else {
            value = getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        }
        return value instanceof C1721240umd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveReportUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, R.drawable.im_icon_titlebar_close, new C1720910um6(44, 44));
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setPadding(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 16), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 12), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 4), ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS40S0100000_2(this, 2386));
    }
}
