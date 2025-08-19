package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.C1435805cv;
import X.C1720910um6;
import X.C1721020umH;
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
public final class LeaveHalfUI extends BasicIconSlotUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1721020umH Companion;
    public final boolean isLeft;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isLeft() {
        return this.isLeft;
    }

    private final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LeaveHalfUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new C1721020umH();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.BasicIconSlotUI, X.InterfaceC1720920um7
    public boolean needShow() {
        AbstractC1721230umc value;
        if (getViewInstalled()) {
            value = getTitleController().getTitleScene().getValue();
        } else {
            value = (AbstractC1721230umc) getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        }
        return value.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (this.isLeft) {
            myView.setPadding(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 14), 0, ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 6), 0);
        } else {
            myView.setPadding(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 8), 0, ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 16), 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS40S0100000_2(this, 2385));
        C1435805cv.LIZJ(myView, ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f113d12));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LeaveHalfUI(InterfaceC1728110uxi ripsContext, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (z) {
            i = 44;
            i2 = 24;
        } else {
            i = 48;
            i2 = 20;
        }
        super(ripsContext, R.drawable.im_half_chat_title_close, new C1720910um6(i, i2));
        this.isLeft = z;
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
    }
}
