package com.ss.android.ugc.aweme.account.business.verify;

import X.C0V8G;
import X.C0VGF;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseSmsVerifyFragment extends BaseAccountFlowFragment {
    public Map<Integer, View> L = new LinkedHashMap();
    public boolean M;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a8;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/verify/BaseSmsVerifyFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSmsVerifyFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id.l5z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (C0V8G.LIZIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V4w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById;
                    if (this.a.MV() && (view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.ym9)) != null) {
                        view_$_findCachedViewById.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById);
                    }
                }
            }, 500L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4x
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.login);
                int length = str.length();
                this.LIZ.getClass();
                if (length == 4) {
                    z = true;
                } else {
                    z = false;
                }
                duxAccountActionButton.setEnabled(z);
                this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
                int length2 = str.length();
                this.LIZ.getClass();
                if (length2 == 4) {
                    this.LIZ._$_findCachedViewById(R.id.login).performClick();
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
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
    public final void startCountDown(int i, int i2) {
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView != null) {
            AccountPhoneSmsView.Q1(accountPhoneSmsView, this, null, i2, i, AFLambdaS317S0000000_19.get$arr$(269), 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1345));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).setEnabled(false);
        if (!this.M) {
            this.M = true;
            _$_findCachedViewById(R.id.u4).performClick();
        }
    }
}
