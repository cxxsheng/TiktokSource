package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0TIQ;
import X.C0TKX;
import X.C0TKY;
import X.C1473905j4;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MyWorkSettingPanelFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C0TKY Companion = new Object() { // from class: X.0TKY
    };
    public final Lazy clickListener$delegate;
    public DmtTextView description;
    public AppCompatImageView icon;
    public final C0TIQ listener;
    public final C0TKX myWorkSettingConfigs;

    /* renamed from: switch, reason: not valid java name */
    public DmtSettingSwitch f69switch;
    public LinearLayout switchContainer;
    public DmtTextView switchTitle;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/MyWorkSettingPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MyWorkSettingPanelFragment";
    }

    private final MyWorkSettingPanelFragment$clickListener$2$1 getClickListener() {
        return (MyWorkSettingPanelFragment$clickListener$2$1) this.clickListener$delegate.getValue();
    }

    private final void initView() {
        DmtTextView dmtTextView = this.description;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_DESC);
            dmtTextView = null;
        }
        dmtTextView.setText(this.myWorkSettingConfigs.getDescription());
    }

    public final void updateStatus() {
        if (this.myWorkSettingConfigs.LIZ().getShouldHideInMyWorks()) {
            hideInMyWorks();
        } else {
            showInMyWorks();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View viewFindViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            viewFindViewById.setContentDescription(getString(R.string.__res_0x7f11768c));
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3950));
        }
    }

    private final void hideInMyWorks() {
        AppCompatImageView appCompatImageView = this.icon;
        LinearLayout linearLayout = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            appCompatImageView = null;
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f0833da);
        DmtTextView dmtTextView = this.switchTitle;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTitle");
            dmtTextView = null;
        }
        dmtTextView.setText(R.string.__res_0x7f116139);
        DmtSettingSwitch dmtSettingSwitch = this.f69switch;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            dmtSettingSwitch = null;
        }
        dmtSettingSwitch.setChecked(false);
        LinearLayout linearLayout2 = this.switchContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchContainer");
        } else {
            linearLayout = linearLayout2;
        }
        C1473905j4.LIZ(linearLayout, getString(R.string.__res_0x7f116375));
    }

    private final void showInMyWorks() {
        AppCompatImageView appCompatImageView = this.icon;
        LinearLayout linearLayout = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            appCompatImageView = null;
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f083389);
        DmtTextView dmtTextView = this.switchTitle;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchTitle");
            dmtTextView = null;
        }
        dmtTextView.setText(R.string.__res_0x7f116139);
        DmtSettingSwitch dmtSettingSwitch = this.f69switch;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            dmtSettingSwitch = null;
        }
        dmtSettingSwitch.setChecked(true);
        LinearLayout linearLayout2 = this.switchContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchContainer");
        } else {
            linearLayout = linearLayout2;
        }
        C1473905j4.LIZ(linearLayout, getString(R.string.__res_0x7f116139));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new BottomSheetDialog(requireContext(), R.style.__res_0x7f12072c);
    }

    public MyWorkSettingPanelFragment(C0TKX myWorkSettingConfigs, C0TIQ listener) {
        Intrinsics.checkNotNullParameter(myWorkSettingConfigs, "myWorkSettingConfigs");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.myWorkSettingConfigs = myWorkSettingConfigs;
        this.listener = listener;
        this.clickListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 154));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        updateStatus();
        DmtSettingSwitch dmtSettingSwitch = this.f69switch;
        LinearLayout linearLayout = null;
        if (dmtSettingSwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switch");
            dmtSettingSwitch = null;
        }
        dmtSettingSwitch.setEnableTouch(false);
        LinearLayout linearLayout2 = this.switchContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchContainer");
        } else {
            linearLayout = linearLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, getClickListener());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2023, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fiw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.icon = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zoa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.switchTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f22);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.description = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0nw_res_0x7f0aad94);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f69switch = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zn__res_0x7f0aa757);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.switchContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        initView();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
