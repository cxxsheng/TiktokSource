package com.ss.android.ugc.aweme.account.business.qrcode.paddialog;

import X.C0V8X;
import X.C0VD0;
import X.C781550UeU;
import X.InterfaceC797020V8f;
import X.InterfaceC798150VCo;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class QrCodeLoginPadFragment extends BaseAccountFlowFragment implements InterfaceC797020V8f, InterfaceC798150VCo {
    public Map<Integer, View> L = new LinkedHashMap();
    public QrCodeLoginViewModel M;
    public View N;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "QrCodeLoginPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0382;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/qrcode/paddialog/QrCodeLoginPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "QrCodeLoginPadFragment";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.CLOSE, RightAreaType.HELP);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.QR_CODE_LOGIN.getValue());
    }

    @Override // X.InterfaceC797020V8f
    public final SimpleDraweeView getQrCodeView() {
        return (SimpleDraweeView) _$_findCachedViewById(R.id.u_x);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.f = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.f = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.f = true;
            qrCodeLoginViewModel.Yk1();
        }
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, 0, R.id.u_q_res_0x7f0a8b99, 0, 116);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        if (z) {
            QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
            if (qrCodeLoginViewModel != null) {
                qrCodeLoginViewModel.f = false;
                return;
            }
            return;
        }
        QrCodeLoginViewModel qrCodeLoginViewModel2 = this.M;
        if (qrCodeLoginViewModel2 == null) {
            return;
        }
        qrCodeLoginViewModel2.f = true;
        qrCodeLoginViewModel2.Yk1();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNeutralToast(getContext(), message).show();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void onOrientationChange(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onOrientationChange(i);
        if (BV().LIZ()) {
            YV(i);
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.u_l_res_0x7f0a8b94);
            ViewGroup.LayoutParams layoutParams = null;
            if (view_$_findCachedViewById != null) {
                layoutParams = view_$_findCachedViewById.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701d8);
            }
        }
    }

    public final void YV(int i) {
        if (i == 1) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
            constraintSet.connect(R.id.u_q_res_0x7f0a8b99, 4, R.id.ofg, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.clear(R.id.u_q_res_0x7f0a8b99, 3);
            constraintSet.connect(R.id.ofg, 4, R.id.u_l_res_0x7f0a8b94, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            constraintSet.clear(R.id.ofg, 3);
            constraintSet.connect(R.id.u_l_res_0x7f0a8b94, 3, 0, 3);
            constraintSet.connect(R.id.u_l_res_0x7f0a8b94, 4, 0, 4);
            constraintSet.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
            return;
        }
        ConstraintSet constraintSet2 = new ConstraintSet();
        constraintSet2.clone((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
        constraintSet2.connect(R.id.u_q_res_0x7f0a8b99, 3, R.id._0f5_res_0x7f0aac5a, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        constraintSet2.clear(R.id.u_q_res_0x7f0a8b99, 4);
        constraintSet2.connect(R.id.ofg, 3, R.id.u_q_res_0x7f0a8b99, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        constraintSet2.clear(R.id.ofg, 4);
        constraintSet2.connect(R.id.u_l_res_0x7f0a8b94, 3, R.id.ofg, 4, getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701d8));
        constraintSet2.clear(R.id.u_l_res_0x7f0a8b94, 4);
        constraintSet2.applyTo((ConstraintLayout) _$_findCachedViewById(R.id.root_view));
    }

    @Override // X.InterfaceC797020V8f
    public final void showQrCodeStatus(QrCodeStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!isRemoving() && !isDetached()) {
            switch (C0V8X.LIZ[status.ordinal()]) {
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
                    QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
                    if (qrCodeLoginViewModel != null) {
                        qrCodeLoginViewModel.dl1();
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 312));
        }
        AccountHeaderView accountHeaderView2 = this.A;
        if (accountHeaderView2 != null) {
            accountHeaderView2.setInterceptRightClick(new ALambdaS835S0100000_4(this, 123));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_0), new ACListenerS43S0100000_6(this, 400));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u_9), new ACListenerS42S0100000_4(this, 134));
        if (C781550UeU.LIZIZ().LIZ() == 1) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.u_m_res_0x7f0a8b95);
            String string = getString(R.string.__res_0x7f1108ce);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(string);
            _$_findCachedViewById(R.id.nej).setVisibility(0);
            _$_findCachedViewById(R.id.u_n_res_0x7f0a8b96).setVisibility(0);
            _$_findCachedViewById(R.id.ofe).setVisibility(8);
        } else {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.u_m_res_0x7f0a8b95);
            String string2 = getString(R.string.__res_0x7f1108cd);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textView2.setText(string2);
        }
        QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.onShow();
        }
        if (BV().LIZ()) {
            YV(getResources().getConfiguration().orientation);
        } else {
            NV((TextView) _$_findCachedViewById(R.id.u_q_res_0x7f0a8b99), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.N == null) {
            this.N = super.onCreateView(inflater, viewGroup, bundle);
            QrCodeLoginViewModel qrCodeLoginViewModel = (QrCodeLoginViewModel) ViewModelProviders.of(this).get(QrCodeLoginViewModel.class);
            qrCodeLoginViewModel.getClass();
            qrCodeLoginViewModel.a = this;
            qrCodeLoginViewModel.b = this;
            qrCodeLoginViewModel.Zk1();
            this.M = qrCodeLoginViewModel;
        }
        return this.N;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!isRemoving() && !isDetached()) {
            QrCodeLoginViewModel qrCodeLoginViewModel = this.M;
            if (qrCodeLoginViewModel != null) {
                return qrCodeLoginViewModel.bl1(i, errorMsg, scene, step, extra);
            }
            return false;
        }
        return true;
    }
}
