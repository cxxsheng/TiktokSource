package com.ss.android.ugc.aweme.im.format.rips.topbar;

import X.C1711350uWg;
import X.C1866710yZG;
import X.C2275408p3;
import X.C969850bEi;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS6S0300000_4;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatSingleChatTopbarUI extends NestedRipsUI<FormatSingleChatTopbarLogic, C969850bEi> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public ConstraintLayout activateGuideContainer;
    public Button cancelBtn;
    public Button confirmBtn;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1252;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969850bEi initialState() {
        return new C969850bEi(false);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void hideGuide() {
        getMyView().setVisibility(8);
    }

    public final void showGuide() {
        getMyView().setVisibility(0);
        mobDetailEntranceShowOrClick("format_detail_entrance_show");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatSingleChatTopbarUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void mobGuideRefuse() {
        FormatRoom value;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        String str;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value3;
        FormatRoom.FormatUser formatInfo;
        Owner owner;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        C1711350uWg c1711350uWg = getFormatPlayServiceLogic().e;
        Long value4 = null;
        if (c1711350uWg != null && (interfaceC1162704ZyKl12 = c1711350uWg.kl1()) != null) {
            value = interfaceC1162704ZyKl12.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "ai_private");
        map.put("enter_method", "avatar_status_guidance");
        if (value != null && (owner = value.getOwner()) != null) {
            value4 = Long.valueOf(owner.getUserId());
        } else {
            C1711350uWg c1711350uWg2 = getFormatPlayServiceLogic().e;
            if (c1711350uWg2 != null && (interfaceC1702306eoJl1 = c1711350uWg2.jl1()) != null) {
                value4 = interfaceC1702306eoJl1.getValue();
            }
        }
        map.put("format_owner_id", String.valueOf(value4));
        map.put("avatar_activate_status", "2");
        C1711350uWg c1711350uWg3 = getFormatPlayServiceLogic().e;
        if (c1711350uWg3 != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value3 = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value3.getFormatInfo()) != null && Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE)) {
            str = "open";
        } else {
            str = "private";
        }
        map.put("avatar_status", str);
        C1711350uWg c1711350uWg4 = getFormatPlayServiceLogic().e;
        if (c1711350uWg4 == null || (interfaceC1702306eoAl1 = c1711350uWg4.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "0";
        }
        map.put("format_digital_human_id", value2);
        C1866710yZG.LJFF("format_avatar_status_guidance_refuse", map);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FormatSingleChatTopbarUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        TaskPriority taskPriority = TaskPriority.High;
        super(ripsContext, false, false, taskPriority, taskPriority, DisplayTiming.WithFirstFrame);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.activateGuideContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.u_);
        this.cancelBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.cancel_btn);
        this.confirmBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.j3p);
        Button button = this.cancelBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS6S0300000_4(button, myView, this, 42));
        }
        Button button2 = this.confirmBtn;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS4S0300000_2(button2, this, myView, 99));
        }
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2275408p3(new ALambdaS918S0100000_34(this, 744)));
    }

    private final void mobDetailEntranceShowOrClick(String str) {
        FormatRoom value;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        String str2;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value3;
        FormatRoom.FormatUser formatInfo;
        Owner owner;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        C1711350uWg c1711350uWg = getFormatPlayServiceLogic().e;
        Long value4 = null;
        if (c1711350uWg != null && (interfaceC1162704ZyKl12 = c1711350uWg.kl1()) != null) {
            value = interfaceC1162704ZyKl12.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "ai_private");
        map.put("enter_method", "avatar_status_guidance");
        if (value != null && (owner = value.getOwner()) != null) {
            value4 = Long.valueOf(owner.getUserId());
        } else {
            C1711350uWg c1711350uWg2 = getFormatPlayServiceLogic().e;
            if (c1711350uWg2 != null && (interfaceC1702306eoJl1 = c1711350uWg2.jl1()) != null) {
                value4 = interfaceC1702306eoJl1.getValue();
            }
        }
        map.put("format_owner_id", String.valueOf(value4));
        map.put("avatar_activate_status", "2");
        C1711350uWg c1711350uWg3 = getFormatPlayServiceLogic().e;
        if (c1711350uWg3 != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value3 = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value3.getFormatInfo()) != null && Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE)) {
            str2 = "open";
        } else {
            str2 = "private";
        }
        map.put("avatar_status", str2);
        C1711350uWg c1711350uWg4 = getFormatPlayServiceLogic().e;
        if (c1711350uWg4 == null || (interfaceC1702306eoAl1 = c1711350uWg4.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "0";
        }
        map.put("format_digital_human_id", value2);
        C1866710yZG.LJFF(str, map);
    }
}
