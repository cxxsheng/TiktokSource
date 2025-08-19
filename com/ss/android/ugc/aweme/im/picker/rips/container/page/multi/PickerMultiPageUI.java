package com.ss.android.ugc.aweme.im.picker.rips.container.page.multi;

import X.C1123620fEj;
import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.rips.NothingNestedRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PickerMultiPageUI extends NestedRipsUI<NothingNestedRipsLogic, C1708080uRP> implements InterfaceC2276871DxS {
    public final C1123620fEj page;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bc6;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1123620fEj getPage() {
        return this.page;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS867S0100000_36(this, 403));
    }

    @Override // X.InterfaceC2276871DxS
    public String scopeName() {
        return String.valueOf(hashCode());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerMultiPageUI(InterfaceC1728110uxi ripsContext, C1123620fEj page) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }
}
