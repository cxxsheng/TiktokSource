package com.ss.android.ugc.aweme.im.topwindow.view;

import X.C1708080uRP;
import X.C1863310yTm;
import X.InterfaceC1728110uxi;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GoToFeedFloatButtonUI extends BasicFloatButtonUI<GoToFeedFloatButtonLogic, C1708080uRP> {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI
    public void goToTargetView() {
        ((BasicFloatButtonLogic) getLogic()).onClick();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoToFeedFloatButtonUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        String enterFrom;
        int i;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        EnterMessageListActivityParams enterMessageListActivityParams = (EnterMessageListActivityParams) getRipsContext().LJI().LIZ(EnterMessageListActivityParams.class, "key_enter_param");
        if (enterMessageListActivityParams != null) {
            enterFrom = enterMessageListActivityParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (C1863310yTm.LIZIZ(enterFrom)) {
            i = R.string.__res_0x7f114056;
        } else if (Intrinsics.areEqual(enterFrom, "from_global_plane_profiler")) {
            i = R.string.__res_0x7f114059;
        } else {
            i = R.string.__res_0x7f114057;
        }
        TextView goToTargetBtn = getGoToTargetBtn();
        if (goToTargetBtn != null) {
            goToTargetBtn.setText(i);
        }
        ImageView goToTargetBtnImg = getGoToTargetBtnImg();
        if (goToTargetBtnImg != null) {
            goToTargetBtnImg.setImageResource(R.drawable.im_ic_left);
        }
    }
}
