package com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips;

import X.C1713070uZS;
import X.C1718830uik;
import X.C1719190ujK;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlSwitchTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.sendmsgnl.SendMsgNlSwitchTipsUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsultIdleTipsUI extends NestedRipsUI<ConsultIdleTipsLogic, C1713070uZS> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1adb;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713070uZS initialState() {
        return new C1713070uZS(true);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        SendMsgNlSwitchTipsLogic.Companion.getClass();
        if (C1718830uik.LIZ()) {
            SendMsgNlSwitchTipsUI sendMsgNlSwitchTipsUI = new SendMsgNlSwitchTipsUI(getRipsContext());
            linkToParent(sendMsgNlSwitchTipsUI);
            getRipsContext().bindInternal(sendMsgNlSwitchTipsUI, R.id.xte, SendMsgNlSwitchTipsUI.class, SendMsgNlSwitchTipsLogic.class, C1719190ujK.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultIdleTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
