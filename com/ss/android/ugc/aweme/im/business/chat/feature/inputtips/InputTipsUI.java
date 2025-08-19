package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips;

import X.C1713070uZS;
import X.C1713400uZz;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class InputTipsUI extends NestedRipsUI<InputTipsLogic, C1713400uZz> {
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1adc;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0uZz] */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713400uZz initialState() {
        return new State() { // from class: X.0uZz
        };
    }

    public void bindIdleTipsUI() {
        IdleTipsUI idleTipsUI = new IdleTipsUI(getRipsContext());
        linkToParent(idleTipsUI);
        getRipsContext().bindInternal(idleTipsUI, R.id.k31, IdleTipsUI.class, IdleTipsLogic.class, C1713070uZS.class);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsDslKt.scopedData(this, new ALambdaS918S0100000_34(this, 336));
        attach(new ALambdaS865S0100000_34(this, 312));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
