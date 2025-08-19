package com.ss.android.ugc.aweme.im.picker.rips.top;

import X.AbstractC1838680xq3;
import X.C1708080uRP;
import X.C1841180xu5;
import X.C1841770xv2;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PickerTopUI extends RipsUI<NothingLogic, C1708080uRP> {
    public FrameLayout placeView;
    public final C1841770xv2 topPlaceRender;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d174b;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerTopUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.topPlaceRender = ((C1841180xu5) getInjectionAware().get(C1841180xu5.class, null)).LJFF;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        List<? extends AbstractC1838680xq3> list;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.placeView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.tf6);
        C1841770xv2 c1841770xv2 = this.topPlaceRender;
        if (c1841770xv2 != null && (list = c1841770xv2.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                View viewLIZ = ((AbstractC1838680xq3) it.next()).LIZ((Context) getInjectionAware().get(Context.class, null));
                if (viewLIZ != null) {
                    FrameLayout frameLayout = this.placeView;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    FrameLayout frameLayout2 = this.placeView;
                    if (frameLayout2 != null) {
                        frameLayout2.addView(viewLIZ);
                    }
                } else {
                    FrameLayout frameLayout3 = this.placeView;
                    if (frameLayout3 != null) {
                        frameLayout3.setVisibility(8);
                    }
                }
            }
        }
    }
}
