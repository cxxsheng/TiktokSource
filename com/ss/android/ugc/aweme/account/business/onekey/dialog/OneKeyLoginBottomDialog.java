package com.ss.android.ugc.aweme.account.business.onekey.dialog;

import X.C0XNL;
import X.C797810VBg;
import X.C797890VBo;
import X.C799930VJk;
import X.C803860VYn;
import X.C803870VYo;
import X.C869003Kz;
import X.InterfaceC797830VBi;
import X.InterfaceC797900VBp;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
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
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.BlockCancelBottomSheetDialog;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.account.utils.HubbleLoginUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public class OneKeyLoginBottomDialog extends BottomSheetDialogFragment implements View.OnClickListener, InterfaceC797830VBi {
    public static final C797810VBg Companion = new Object() { // from class: X.0VBg
    };
    public Map<Integer, View> _$_findViewCache;
    public final InterfaceC797900VBp cancelListener;
    public final BaseAccountFlowFragment fragment;
    public DuxAccountActionButton loginBtn;
    public BaseOneKeyDialog oneKeyLoginBaseDialog;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public OneKeyLoginBottomDialog() {
        this(null, null);
    }

    @Override // X.InterfaceC797830VBi
    public void next() {
        BaseOneKeyDialog baseOneKeyDialog = this.oneKeyLoginBaseDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginBaseDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.LJ();
    }

    private final void initObserve() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.fragment;
        if (baseAccountFlowFragment != null) {
            C797890VBo.LIZ(baseAccountFlowFragment).b.observe(baseAccountFlowFragment, new C869003Kz(new ALambdaS903S0100000_19(this, 175)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        BaseOneKeyDialog baseOneKeyDialog = this.oneKeyLoginBaseDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginBaseDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.getClass();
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

    private final void initLoginDialogCnf() {
        BottomSheetDialog bottomSheetDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            C803860VYn.LIZ(new C803870VYo(bottomSheetDialog, getArguments(), _$_findCachedViewById(R.id.root_view), _$_findCachedViewById(R.id.d0e), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), bottomSheetDialog.findViewById(R.id.v9__res_0x7f0a9185), new ALambdaS850S0100000_19(bottomSheetDialog, 216)));
        }
    }

    public OneKeyLoginBottomDialog(InterfaceC797900VBp interfaceC797900VBp) {
        this(interfaceC797900VBp, null);
    }

    public void com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog__onClick$___twin___(View view) {
        BaseOneKeyDialog baseOneKeyDialog = this.oneKeyLoginBaseDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginBaseDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.onClick(view);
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
        initLoginDialogCnf();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BaseOneKeyDialog baseOneKeyDialog = new BaseOneKeyDialog(this, getArguments());
        this.oneKeyLoginBaseDialog = baseOneKeyDialog;
        baseOneKeyDialog.LIZIZ();
        initObserve();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new BlockCancelBottomSheetDialog(contextRequireContext, R.style.__res_0x7f120633, null);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BaseOneKeyDialog baseOneKeyDialog = this.oneKeyLoginBaseDialog;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginBaseDialog");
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

    public OneKeyLoginBottomDialog(InterfaceC797900VBp interfaceC797900VBp, BaseAccountFlowFragment baseAccountFlowFragment) {
        this.fragment = baseAccountFlowFragment;
        this._$_findViewCache = new LinkedHashMap();
    }

    public static void com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(OneKeyLoginBottomDialog oneKeyLoginBottomDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oneKeyLoginBottomDialog, view);
        } else {
            OperateMonitor.onClick(view, oneKeyLoginBottomDialog.getClass().getName());
            com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(oneKeyLoginBottomDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(OneKeyLoginBottomDialog oneKeyLoginBottomDialog, View view) {
        String simpleName;
        oneKeyLoginBottomDialog.com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(oneKeyLoginBottomDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.di.OneKeyLoginBottomDialog", "com_ss_android_ugc_aweme_account_business_onekey_dialog_OneKeyLoginBottomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseOneKeyDialog baseOneKeyDialog = this.oneKeyLoginBaseDialog;
        BaseOneKeyDialog baseOneKeyDialog2 = null;
        if (baseOneKeyDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginBaseDialog");
            baseOneKeyDialog = null;
        }
        baseOneKeyDialog.LIZLLL(getDialog(), _$_findCachedViewById(R.id.d0e));
        LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
        SmartImageView smartImageView = (SmartImageView) _$_findCachedViewById(R.id.kkf);
        SmartImageView smartImageView2 = (SmartImageView) _$_findCachedViewById(R.id.si__res_0x7f0a7a73);
        BaseOneKeyDialog baseOneKeyDialog3 = this.oneKeyLoginBaseDialog;
        if (baseOneKeyDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginBaseDialog");
        } else {
            baseOneKeyDialog2 = baseOneKeyDialog3;
        }
        AccountHeaderView accountHeaderView = baseOneKeyDialog2.e;
        TextView textView = (TextView) _$_findCachedViewById(R.id.vz6);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.e88);
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.si_);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        loginGuideThemeUiManager.LIZLLL(view_$_findCachedViewById, smartImageView, smartImageView2, accountHeaderView, textView, textView2, duxAccountActionButton, arguments);
        this.loginBtn = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si_);
        C799930VJk.LIZ.getClass();
        C799930VJk.LJI(view);
        Lazy lazy = HubbleLoginUtils.LIZ;
        _$_findCachedViewById(R.id.vz6);
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 65, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        HubbleLoginUtils.LIZ(this, "OneKeyLoginBottomDialog");
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(view, 47));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d03e3, viewGroup, false);
    }
}
