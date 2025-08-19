package com.ss.android.ugc.aweme.im.picker.rips.bottom;

import X.AbstractC1838680xq3;
import X.C1708080uRP;
import X.C1841180xu5;
import X.C1841750xv0;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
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
public final class PickerBottomUI extends RipsUI<NothingLogic, C1708080uRP> implements BottomUIApi {
    public View boardPlaceView;
    public final C1841750xv0 bottomPlaceRender;
    public boolean hasAddPlace;
    public FrameLayout placeLayout;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1735;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean getHasAddPlace() {
        return this.hasAddPlace;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    public final void setHasAddPlace(boolean z) {
        this.hasAddPlace = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerBottomUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.bottomPlaceRender = ((C1841180xu5) getInjectionAware().get(C1841180xu5.class, null)).LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.bottom.BottomUIApi
    public void changeKeyboardPlaceHeight(int i) {
        C1841750xv0 c1841750xv0;
        ViewGroup.LayoutParams layoutParams;
        if (this.hasAddPlace && (c1841750xv0 = this.bottomPlaceRender) != null && c1841750xv0.LIZIZ) {
            View view = this.boardPlaceView;
            if (view != null) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i;
                }
            } else {
                layoutParams = null;
            }
            View view2 = this.boardPlaceView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        List<? extends AbstractC1838680xq3> list;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.placeLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.tf6);
        this.boardPlaceView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.b1__res_0x7f0a115e);
        C1841750xv0 c1841750xv0 = this.bottomPlaceRender;
        if (c1841750xv0 != null && (list = c1841750xv0.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                View viewLIZ = ((AbstractC1838680xq3) it.next()).LIZ((Context) getInjectionAware().get(Context.class, null));
                if (viewLIZ != null) {
                    this.hasAddPlace = true;
                    FrameLayout frameLayout = this.placeLayout;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                    FrameLayout frameLayout2 = this.placeLayout;
                    if (frameLayout2 != null) {
                        frameLayout2.addView(viewLIZ);
                    }
                }
            }
        }
    }
}
