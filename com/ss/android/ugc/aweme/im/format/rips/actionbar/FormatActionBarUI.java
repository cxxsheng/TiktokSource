package com.ss.android.ugc.aweme.im.format.rips.actionbar;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatActionBarUI extends ActionBarUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ActionBarLogic provideLogic() {
        return new FormatActionBarLogic(getInjectionAware());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatActionBarUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        super(ripsContext, displayTiming);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
