package com.ss.android.ugc.aweme.im.ecom.ui.root;

import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class EcomSessionRootUI extends NestedRipsUI<EcomSessionRootLogic, C1708080uRP> implements EcomSessionRootApi {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bf1;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void onBindChild() {
        bindSingleTab();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        onBindChild();
    }

    private final void bindSingleTab() {
        attach(new ALambdaS865S0100000_34(this, 727));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EcomSessionRootUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
    }
}
