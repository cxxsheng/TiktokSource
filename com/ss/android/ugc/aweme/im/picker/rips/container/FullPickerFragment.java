package com.ss.android.ugc.aweme.im.picker.rips.container;

import X.C1841540xuf;
import Y.ADListenerS718S0100000_36;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FullPickerFragment extends PickerFragment {
    public Dialog h;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8
    public final String CV() {
        return "FullPickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final void changeDialogHeight(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1740;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/picker/rips/container/FullPickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FullPickerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final int initHeight() {
        return C1841540xuf.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment
    public final void IV() {
        RipsDslKt.attach(this, null, new ALambdaS867S0100000_36(this, 401));
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final Dialog dialog() {
        Dialog dialog = this.h;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            return null;
        }
        return dialog;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PanelApi
    public final void onBackPressed() {
        Dialog dialog = this.h;
        if (dialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            dialog = null;
        }
        dialog.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.PickerFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMViewExtKt.LJII(view, StatusBarUtils.getStatusBarHeight(view.getContext()));
        Dialog dialog = new Dialog(view.getContext(), R.style.__res_0x7f1208ed);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS718S0100000_36(this, 3));
        Window window = dialog.getWindow();
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
        }
        this.h = dialog;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
    }
}
