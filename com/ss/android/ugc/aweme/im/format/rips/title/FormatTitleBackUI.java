package com.ss.android.ugc.aweme.im.format.rips.title;

import X.C1707680uQl;
import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatTitleBackUI extends BaseSlotRipsUI<NothingNestedLogical, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatEngineServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1254;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FormatEngineServiceLogic getFormatEngineServiceLogic() {
        return (FormatEngineServiceLogic) this.formatEngineServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTitleBackUI.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void doLeaveChat() {
        FormatEngineServiceLogic formatEngineServiceLogic = getFormatEngineServiceLogic();
        if (formatEngineServiceLogic != null) {
            formatEngineServiceLogic.LJIJ(ConstValue$LeaveReason.CLOSE_BY_USER);
        }
        EventBusWrapper.post(new C1707680uQl(InterruptSource.Exit));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTitleBackUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatEngineServiceLogic$delegate = getInjectionAware().LJI(this, FormatEngineServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS40S0100000_2(this, 2567));
    }
}
