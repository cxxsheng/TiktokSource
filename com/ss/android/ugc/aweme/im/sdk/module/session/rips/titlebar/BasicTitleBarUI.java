package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar;

import X.InterfaceC1728110uxi;
import X.InterfaceC1863330yTo;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BasicTitleBarUI<Logic extends BasicRipsLogic<State>, State extends State> extends RipsUI<Logic, State> {
    public InterfaceC1863330yTo messagesViewModel;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1863330yTo getMessagesViewModel() {
        return this.messagesViewModel;
    }

    public final boolean shouldOnClick() {
        InterfaceC1863330yTo interfaceC1863330yTo;
        InterfaceC1863330yTo interfaceC1863330yTo2 = this.messagesViewModel;
        if ((interfaceC1863330yTo2 == null || !interfaceC1863330yTo2.Vy0()) && ((interfaceC1863330yTo = this.messagesViewModel) == null || !interfaceC1863330yTo.oL0())) {
            return true;
        }
        return false;
    }

    public final void setMessagesViewModel(InterfaceC1863330yTo interfaceC1863330yTo) {
        this.messagesViewModel = interfaceC1863330yTo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTitleBarUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
    }
}
