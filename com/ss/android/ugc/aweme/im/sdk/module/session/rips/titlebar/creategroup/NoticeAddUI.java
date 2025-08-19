package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup;

import X.C1708080uRP;
import X.C1748690vUu;
import X.C1863840yUd;
import X.C1863860yUf;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NoticeAddUI extends RipsUI<CreateGroupLogic, C1708080uRP> implements CreateGroupApi {
    public static final C1863860yUf Companion = new Object() { // from class: X.0yUf
    };
    public final Lazy familiarConfigContent$delegate;
    public SmartImageView mIconNoticeAdd;
    public FrameLayout mNoticeAddContainer;
    public TextView mTvNoticeAdd;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d185b;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final String getFamiliarConfigContent() {
        return (String) this.familiarConfigContent$delegate.getValue();
    }

    private final void initAddContainerClick() {
        FrameLayout frameLayout = this.mNoticeAddContainer;
        if (frameLayout != null) {
            ViewExtensionKt.LIZJ(frameLayout, new ALambdaS920S0100000_36(this, 319));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    private final void initTvNoticeAdd() {
        boolean z;
        int i;
        if (C1748690vUu.LIZ(getFamiliarConfigContent())) {
            TextView textView = this.mTvNoticeAdd;
            Intrinsics.checkNotNull(textView);
            textView.setText(getFamiliarConfigContent());
        } else {
            if (IMInternalProxy.get().getExperimentService() != null) {
                z = true;
            } else {
                z = false;
            }
            TextView textView2 = this.mTvNoticeAdd;
            Intrinsics.checkNotNull(textView2);
            if (z) {
                i = R.string.__res_0x7f113dc4;
            } else {
                i = R.string.__res_0x7f1140c8;
            }
            textView2.setText(i);
        }
        TextView textView3 = this.mTvNoticeAdd;
        Intrinsics.checkNotNull(textView3);
        textView3.setTextSize(2, 15.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeAddUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.familiarConfigContent$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 650));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.mNoticeAddContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._12c_res_0x7f0ab637);
        this.mTvNoticeAdd = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._0cm_res_0x7f0aabcd);
        this.mIconNoticeAdd = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.k00);
        initTvNoticeAdd();
        initAddContainerClick();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupApi
    public void createGroupClick(View view, String str) {
        SmartImageView smartImageView;
        TextView textView = this.mTvNoticeAdd;
        if (textView != null && textView.getVisibility() == 8 && (smartImageView = this.mIconNoticeAdd) != null && smartImageView.getVisibility() == 8) {
            return;
        }
        C1863840yUd.LIZ(CreateGroupLogic.Companion, (Context) getInjectionAware().get(Context.class, null), "left_corner", null, 12);
    }
}
