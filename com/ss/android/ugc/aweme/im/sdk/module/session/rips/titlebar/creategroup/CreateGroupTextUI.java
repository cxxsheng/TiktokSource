package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup;

import X.C1708080uRP;
import X.C1863840yUd;
import X.C1982707iw;
import X.C2167308Ui;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreateGroupTextUI extends RipsUI<CreateGroupLogic, C1708080uRP> implements CreateGroupApi {
    public TextView mStringCreateGroupChat;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1852;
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
    public CreateGroupTextUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._12c_res_0x7f0ab637);
        this.mStringCreateGroupChat = textView;
        if (textView != null) {
            C1982707iw c1982707iw = C2167308Ui.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1982707iw c1982707iw2 = C2167308Ui.LIZ;
            C1982707iw c1982707iw3 = (C1982707iw) settingsManager.getValueSafely("im_tab_create_group_optimize_config", C1982707iw.class, c1982707iw2);
            if (c1982707iw3 != null) {
                c1982707iw2 = c1982707iw3;
            }
            textView.setText(c1982707iw2.LIZ());
        }
        TextView textView2 = this.mStringCreateGroupChat;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.mStringCreateGroupChat;
        if (textView3 != null) {
            ViewExtensionKt.LIZJ(textView3, new ALambdaS920S0100000_36(this, 318));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupApi
    public void createGroupClick(View view, String str) {
        C1863840yUd.LIZ(CreateGroupLogic.Companion, (Context) getInjectionAware().get(Context.class, null), "msg_top_tab", null, 12);
    }
}
