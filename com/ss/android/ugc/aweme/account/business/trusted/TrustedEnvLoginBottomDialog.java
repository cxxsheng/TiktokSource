package com.ss.android.ugc.aweme.account.business.trusted;

import X.C0XNL;
import X.C798000VBz;
import X.InterfaceC797830VBi;
import X.InterfaceC797900VBp;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.BlockCancelBottomSheetDialog;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class TrustedEnvLoginBottomDialog extends BottomSheetDialogFragment implements View.OnClickListener, InterfaceC797830VBi {
    public static final C798000VBz Companion = new Object() { // from class: X.0VBz
    };
    public Map<Integer, View> _$_findViewCache;
    public BaseTrustedEnvDialog baseTrustedEnvDialog;
    public final InterfaceC797900VBp cancelListener;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public TrustedEnvLoginBottomDialog() {
        this(null);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC797830VBi
    public void next() {
        BaseTrustedEnvDialog baseTrustedEnvDialog = this.baseTrustedEnvDialog;
        if (baseTrustedEnvDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseTrustedEnvDialog");
            baseTrustedEnvDialog = null;
        }
        baseTrustedEnvDialog.LIZIZ((TrustedEnvFragmentConfig) baseTrustedEnvDialog.k.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        BaseTrustedEnvDialog baseTrustedEnvDialog = this.baseTrustedEnvDialog;
        if (baseTrustedEnvDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseTrustedEnvDialog");
            baseTrustedEnvDialog = null;
        }
        baseTrustedEnvDialog.getClass();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        AppCompatDialog appCompatDialog;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onStart();
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(appCompatDialog.findViewById(R.id.ehu))) != null) {
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    public TrustedEnvLoginBottomDialog(InterfaceC797900VBp interfaceC797900VBp) {
        this._$_findViewCache = new LinkedHashMap();
    }

    public void com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog__onClick$___twin___(View view) {
        BaseTrustedEnvDialog baseTrustedEnvDialog = this.baseTrustedEnvDialog;
        if (baseTrustedEnvDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseTrustedEnvDialog");
            baseTrustedEnvDialog = null;
        }
        baseTrustedEnvDialog.onClick(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BaseTrustedEnvDialog baseTrustedEnvDialog = new BaseTrustedEnvDialog(this, getArguments());
        this.baseTrustedEnvDialog = baseTrustedEnvDialog;
        baseTrustedEnvDialog.LIZJ();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BlockCancelBottomSheetDialog(context, R.style.__res_0x7f120633, null);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BaseTrustedEnvDialog baseTrustedEnvDialog = this.baseTrustedEnvDialog;
        if (baseTrustedEnvDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseTrustedEnvDialog");
            baseTrustedEnvDialog = null;
        }
        baseTrustedEnvDialog.LIZLLL();
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static void com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(TrustedEnvLoginBottomDialog trustedEnvLoginBottomDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(trustedEnvLoginBottomDialog, view);
        } else {
            OperateMonitor.onClick(view, trustedEnvLoginBottomDialog.getClass().getName());
            com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(trustedEnvLoginBottomDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(TrustedEnvLoginBottomDialog trustedEnvLoginBottomDialog, View view) {
        String simpleName;
        trustedEnvLoginBottomDialog.com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(trustedEnvLoginBottomDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tru1.TrustedEnvLoginBottomDialog", "com_ss_android_ugc_aweme_account_business_trusted_TrustedEnvLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseTrustedEnvDialog baseTrustedEnvDialog = this.baseTrustedEnvDialog;
        BaseTrustedEnvDialog baseTrustedEnvDialog2 = null;
        if (baseTrustedEnvDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseTrustedEnvDialog");
            baseTrustedEnvDialog = null;
        }
        baseTrustedEnvDialog.LJ(getDialog(), _$_findCachedViewById(R.id.d0e));
        LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
        SmartImageView smartImageView = (SmartImageView) _$_findCachedViewById(R.id.kkf);
        SmartImageView smartImageView2 = (SmartImageView) _$_findCachedViewById(R.id._08a_res_0x7f0ab0de);
        BaseTrustedEnvDialog baseTrustedEnvDialog3 = this.baseTrustedEnvDialog;
        if (baseTrustedEnvDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseTrustedEnvDialog");
        } else {
            baseTrustedEnvDialog2 = baseTrustedEnvDialog3;
        }
        AccountHeaderView accountHeaderView = baseTrustedEnvDialog2.d;
        TextView textView = (TextView) _$_findCachedViewById(R.id.vz6);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.e88);
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.p0__res_0x7f0a6a57);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        loginGuideThemeUiManager.LIZLLL(view_$_findCachedViewById, smartImageView, smartImageView2, accountHeaderView, textView, textView2, duxAccountActionButton, arguments);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d03f3, viewGroup, false);
    }
}
