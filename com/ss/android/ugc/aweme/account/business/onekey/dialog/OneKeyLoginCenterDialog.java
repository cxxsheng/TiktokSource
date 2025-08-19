package com.ss.android.ugc.aweme.account.business.onekey.dialog;

import X.C0XNL;
import X.C797790VBe;
import X.InterfaceC797830VBi;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OneKeyLoginCenterDialog extends DialogFragment implements View.OnClickListener, InterfaceC797830VBi {
    public static final C797790VBe Companion = new Object() { // from class: X.0VBe
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public BaseOneKeyDialog baseOneKeyLoginDialog;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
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
        BaseOneKeyDialog baseOneKeyDialog = this.baseOneKeyLoginDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseOneKeyLoginDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.LJ();
    }

    public void com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog__onClick$___twin___(View view) {
        BaseOneKeyDialog baseOneKeyDialog = this.baseOneKeyLoginDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseOneKeyLoginDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.onClick(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        return new Dialog(activity, R.style.__res_0x7f120635);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BaseOneKeyDialog baseOneKeyDialog = new BaseOneKeyDialog(this, getArguments());
        this.baseOneKeyLoginDialog = baseOneKeyDialog;
        baseOneKeyDialog.LIZIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BaseOneKeyDialog baseOneKeyDialog = this.baseOneKeyLoginDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseOneKeyLoginDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.LIZJ();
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

    public static void com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(OneKeyLoginCenterDialog oneKeyLoginCenterDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oneKeyLoginCenterDialog, view);
        } else {
            OperateMonitor.onClick(view, oneKeyLoginCenterDialog.getClass().getName());
            com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oneKeyLoginCenterDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(OneKeyLoginCenterDialog oneKeyLoginCenterDialog, View view) {
        String simpleName;
        oneKeyLoginCenterDialog.com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(oneKeyLoginCenterDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.di.OneKeyLoginCenterDialog", "com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginCenterDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CloseButton closeView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseOneKeyDialog baseOneKeyDialog = this.baseOneKeyLoginDialog;
        BaseOneKeyDialog baseOneKeyDialog2 = null;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseOneKeyLoginDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.LIZLLL(getDialog(), _$_findCachedViewById(R.id.root_view));
        BaseOneKeyDialog baseOneKeyDialog3 = this.baseOneKeyLoginDialog;
        if (baseOneKeyDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseOneKeyLoginDialog");
        } else {
            baseOneKeyDialog2 = baseOneKeyDialog3;
        }
        AccountHeaderView accountHeaderView = baseOneKeyDialog2.e;
        if (accountHeaderView != null && (closeView = accountHeaderView.getCloseView()) != null) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
            SmartImageView smartImageView = (SmartImageView) _$_findCachedViewById(R.id.kkf);
            SmartImageView smartImageView2 = (SmartImageView) _$_findCachedViewById(R.id.si__res_0x7f0a7a73);
            TextView textView = (TextView) _$_findCachedViewById(R.id.vz6);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.e88);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.si_);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            LoginGuideThemeUiManager.LIZ.LIZIZ(view_$_findCachedViewById, smartImageView, smartImageView2, closeView, textView, textView2, duxAccountActionButton, arguments, true, null);
        }
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(view, 48));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d03e4, viewGroup, false);
    }
}
