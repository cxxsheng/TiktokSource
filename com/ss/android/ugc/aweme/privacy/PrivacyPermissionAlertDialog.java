package com.ss.android.ugc.aweme.privacy;

import X.C0TFS;
import X.C0TFV;
import X.C0XNL;
import X.C1273204rn;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PrivacyPermissionAlertDialog extends BottomSheetDialogFragment implements View.OnClickListener, InterfaceC2256481DDn {
    public static final C0TFV Companion = new C0TFV();
    public Function1<? super DismissAction, Unit> dismissAction;
    public C0TFS param;

    @JvmStatic
    public static final C0TFS getPermissionAlertDialogParam(Context context, AdvanceSettingType advanceSettingType) {
        Companion.getClass();
        return C0TFV.LIZ(context, advanceSettingType);
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, C0TFS c0tfs, Function1<? super DismissAction, Unit> function1) {
        Companion.getClass();
        C0TFV.LIZIZ(fragmentManager, c0tfs, function1);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    public final void dismiss(DismissAction dismissAction) {
        dismissAllowingStateLoss();
        Function1<? super DismissAction, Unit> function1 = this.dismissAction;
        if (function1 != null) {
            function1.invoke(dismissAction);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1204e0);
    }

    public void com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.ung) {
            dismiss(DismissAction.CLOSE);
            return;
        }
        if (id == R.id.unf) {
            dismiss(DismissAction.CANCEL);
        } else if (id == R.id.unh) {
            dismiss(DismissAction.CONFIRM);
        } else {
            if (id != R.id.v9__res_0x7f0a9185) {
                return;
            }
            dismiss(DismissAction.CLOSE);
        }
    }

    public static void com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PrivacyPermissionAlertDialog privacyPermissionAlertDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(privacyPermissionAlertDialog, view);
        } else {
            OperateMonitor.onClick(view, privacyPermissionAlertDialog.getClass().getName());
            com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(privacyPermissionAlertDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PrivacyPermissionAlertDialog privacyPermissionAlertDialog, View view) {
        String simpleName;
        privacyPermissionAlertDialog.com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(privacyPermissionAlertDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.PrivacyPermissionAlertDialog", "com_ss_android_ugc_aweme_privacy_PrivacyPermissionAlertDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ung);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unj);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unk);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uni);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unf);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.unh);
        C0TFS c0tfs = this.param;
        if (c0tfs != null) {
            imageView.setImageDrawable(c0tfs.LIZ);
            textView.setText(c0tfs.LIZIZ);
            dmtTextView.setText(c0tfs.LIZJ);
            dmtTextView.setAlpha(c0tfs.LJFF);
            textView2.setText(c0tfs.LIZLLL);
            textView3.setText(c0tfs.LJ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0TFT
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        this.a.dismiss(DismissAction.CLOSE);
                        return false;
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d103a, viewGroup, false);
    }
}
