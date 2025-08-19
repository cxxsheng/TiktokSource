package com.ss.android.ugc.aweme.property.vesdkpanel;

import X.C1351305Am;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.TextView;
import androidx.core.util.Consumer;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OptionChangeDialog extends DialogFragment {
    public static final C1351305Am Companion = new Object() { // from class: X.05Am
    };
    public PanelEntity panelEntity;
    public int position;
    public Consumer<Integer> updateAction;

    public final OptionChangeDialog position(int i) {
        this.position = i;
        return this;
    }

    public final OptionChangeDialog settingKey(PanelEntity key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.panelEntity = key;
        return this;
    }

    public final OptionChangeDialog updateAction(Consumer<Integer> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.updateAction = action;
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    public final void show(FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        show(fm, "AbtestDialog");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PanelEntity panelEntity = null;
        if (this.panelEntity == null) {
            dismissAllowingStateLoss();
            return null;
        }
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b62, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v41), new ACListenerS40S0100000_2(this, 3607));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n7g), new ACListenerS16S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 919));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kuo);
        PanelEntity panelEntity2 = this.panelEntity;
        if (panelEntity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelEntity");
            panelEntity2 = null;
        }
        textView.setText(panelEntity2.getKey());
        PanelEntity panelEntity3 = this.panelEntity;
        if (panelEntity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelEntity");
            panelEntity3 = null;
        }
        if (panelEntity3.LIZ() == PanelEntity.EditKind.CheckBox) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.value).setVisibility(8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b3a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            CheckedTextView checkedTextView = (CheckedTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            checkedTextView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkedTextView, new ACListenerS40S0100000_2(checkedTextView, 3608));
            try {
                PanelEntity panelEntity4 = this.panelEntity;
                if (panelEntity4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelEntity");
                } else {
                    panelEntity = panelEntity4;
                }
                String strLIZIZ = panelEntity.LIZIZ();
                if (strLIZIZ != null) {
                    z = Boolean.parseBoolean(strLIZIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves3.opt18", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            }
            checkedTextView.setText(String.valueOf(z));
            checkedTextView.setChecked(z);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.value);
        PanelEntity panelEntity5 = this.panelEntity;
        if (panelEntity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelEntity");
        } else {
            panelEntity = panelEntity5;
        }
        textView2.setText(panelEntity.LIZIZ());
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
