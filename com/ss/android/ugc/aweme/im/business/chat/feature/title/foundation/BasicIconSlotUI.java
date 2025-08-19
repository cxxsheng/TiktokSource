package com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation;

import X.C1708080uRP;
import X.C1720910um6;
import X.C1720930um8;
import X.InterfaceC1720920um7;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BasicIconSlotUI extends RipsUI<NothingLogic, C1708080uRP> implements InterfaceC1720920um7 {
    public final int icon;
    public final C1720910um6 size;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d0561;
    }

    public boolean needShow() {
        return true;
    }

    @Override // X.InterfaceC1720920um7
    public void onHide() {
    }

    @Override // X.InterfaceC1720920um7
    public void onShow() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1720920um7
    public C1720910um6 provideSize() {
        return this.size;
    }

    public void refreshSlot() {
        C1720930um8.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewOnCreateView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context == null || (viewOnCreateView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) == null) {
            viewOnCreateView = super.onCreateView(parent);
        }
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) viewOnCreateView).setImageResource(this.icon);
        return viewOnCreateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicIconSlotUI(InterfaceC1728110uxi ripsContext, int i, C1720910um6 size) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(size, "size");
        this.icon = i;
        this.size = size;
    }
}
