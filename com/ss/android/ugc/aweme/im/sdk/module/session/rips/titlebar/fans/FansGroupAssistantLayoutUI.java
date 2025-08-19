package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans;

import X.C1708080uRP;
import X.C1754050vdY;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.exview.ExView;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FansGroupAssistantLayoutUI extends RipsUI<FansGroupAssistantLogic, C1708080uRP> {
    public TextView mFansGroupAssistant;
    public ExView mFansGroupAssistantDot;
    public LinearLayout mFansGroupAssistantLayout;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1856;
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
    public FansGroupAssistantLayoutUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        int i;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mFansGroupAssistantLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ob8);
        this.mFansGroupAssistant = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._1_n_res_0x7f0ab7ab);
        this.mFansGroupAssistantDot = (ExView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.h_b_res_0x7f0a396f);
        LinearLayout linearLayout = this.mFansGroupAssistantLayout;
        if (linearLayout != null) {
            ViewExtensionKt.LIZJ(linearLayout, new ALambdaS920S0100000_36(this, 322));
        }
        boolean z = C1754050vdY.LJ().LIZ.getBoolean("fans_group_assistant_guide_dot", true);
        ExView exView = this.mFansGroupAssistantDot;
        if (exView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            exView.setVisibility(i);
        }
        ExView exView2 = this.mFansGroupAssistantDot;
        if (exView2 != null) {
            exView2.setBackground(SkinResourceManager.INSTANCE.getDotBackground((Context) getInjectionAware().get(Context.class, null), R.drawable.im_dot));
        }
        TextView textView = this.mFansGroupAssistant;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f113f30);
        }
    }
}
