package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday;

import X.C1719020uj3;
import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class LocalMessageUI extends NestedRipsUI<LocalMessageLogic, C1719020uj3> {
    public final InterfaceC1715960ue7 actionParam;
    public final SessionInfo sessionInfo;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 mo866getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1aec;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        mo866getActionParam();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1719020uj3 initialState() {
        return new C1719020uj3();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1719020uj3 provideInitialState() {
        return new C1719020uj3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalMessageUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
