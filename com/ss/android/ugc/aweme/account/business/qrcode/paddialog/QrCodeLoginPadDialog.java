package com.ss.android.ugc.aweme.account.business.qrcode.paddialog;

import X.C0V8W;
import X.C0VHQ;
import X.C781550UeU;
import X.InterfaceC797020V8f;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS56S0100000_19;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class QrCodeLoginPadDialog extends BaseAccountFlowDialog<QrCodeLoginViewModel> implements InterfaceC797020V8f {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0373;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final String getQrLoginSubtitle() {
        String string = getString(R.string.__res_0x7f1108cd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String getQrLoginSubtitleNewPrefix() {
        String string = getString(R.string.__res_0x7f1108ce);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public QrCodeLoginViewModel createViewModel() {
        return (QrCodeLoginViewModel) ViewModelProviders.of(this).get(QrCodeLoginViewModel.class);
    }

    @Override // X.InterfaceC797020V8f
    public SimpleDraweeView getQrCodeView() {
        return (SimpleDraweeView) _$_findCachedViewById(R.id.u_x);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QrCodeLoginViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.f = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        QrCodeLoginViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.f = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        QrCodeLoginViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.f = true;
            viewModel.Yk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public void init() {
        QrCodeLoginViewModel viewModel = getViewModel();
        if (viewModel != null) {
            BaseAccountFlowFragment fragment = getParentAccountFlowFragment();
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            viewModel.a = fragment;
            viewModel.b = this;
        }
        QrCodeLoginViewModel viewModel2 = getViewModel();
        if (viewModel2 != null) {
            viewModel2.Zk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        C0VHQ.LIZ.LJIJ(2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (z) {
            QrCodeLoginViewModel viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.f = false;
                return;
            }
            return;
        }
        QrCodeLoginViewModel viewModel2 = getViewModel();
        if (viewModel2 == null) {
            return;
        }
        viewModel2.f = true;
        viewModel2.Yk1();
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

    @Override // X.InterfaceC797020V8f
    public void showQrCodeStatus(QrCodeStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!isRemoving() && !isDetached()) {
            switch (C0V8W.LIZ[status.ordinal()]) {
                case 1:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(8);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108c9));
                    return;
                case 2:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b6);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108c8));
                    return;
                case 3:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b7);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108cc));
                    QrCodeLoginViewModel viewModel = getViewModel();
                    if (viewModel != null) {
                        viewModel.dl1();
                        return;
                    }
                    return;
                case 4:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b6);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108c7));
                    return;
                case 5:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b7);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108d0));
                    Dialog dialog = getDialog();
                    if (dialog != null) {
                        dialog.setCanceledOnTouchOutside(false);
                        return;
                    }
                    return;
                case 6:
                    _$_findCachedViewById(R.id.u_9).setVisibility(0);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setImageResource(R.drawable.__res_0x7f0807b6);
                    ((ImageView) _$_findCachedViewById(R.id.u___res_0x7f0a8b85)).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.u__)).setText(getString(R.string.__res_0x7f1108ca));
                    return;
                case 7:
                    _$_findCachedViewById(R.id.u_9).setVisibility(8);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS56S0100000_19(this, 26));
        BaseAccountFlowDialog.resetHelpButton$default(this, (TextView) _$_findCachedViewById(R.id.u_z), false, 2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_z), new ACListenerS42S0100000_4(this, 132));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_0), new ACListenerS43S0100000_6(this, 399));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_9), new ACListenerS42S0100000_4(this, 133));
        if (C781550UeU.LIZIZ().LIZ() == 1) {
            ((TextView) _$_findCachedViewById(R.id.u_m_res_0x7f0a8b95)).setText(getQrLoginSubtitleNewPrefix());
            _$_findCachedViewById(R.id.nej).setVisibility(0);
            _$_findCachedViewById(R.id.u_n_res_0x7f0a8b96).setVisibility(0);
            _$_findCachedViewById(R.id.ofe).setVisibility(8);
        } else {
            ((TextView) _$_findCachedViewById(R.id.u_m_res_0x7f0a8b95)).setText(getQrLoginSubtitle());
        }
        QrCodeLoginViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.onShow();
        }
        getParentAccountFlowFragment().NV((TextView) _$_findCachedViewById(R.id.u_q_res_0x7f0a8b99), null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!isRemoving() && !isDetached()) {
            QrCodeLoginViewModel viewModel = getViewModel();
            if (viewModel != null) {
                return viewModel.bl1(i, errorMsg, scene, step, extra);
            }
            return false;
        }
        return true;
    }
}
