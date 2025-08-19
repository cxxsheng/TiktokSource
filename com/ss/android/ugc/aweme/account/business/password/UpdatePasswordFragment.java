package com.ss.android.ugc.aweme.account.business.password;

import X.C0V21;
import X.C0V5I;
import X.C0V5M;
import X.C0V8G;
import X.C0VIP;
import X.C0XNL;
import X.C793650Uy0;
import X.C794600UzX;
import X.C795130V0y;
import X.C795650V2y;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.settings.AccountCraftAccountFixSettings;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class UpdatePasswordFragment extends BaseAccountFlowFragment {
    public Map<Integer, View> L = new LinkedHashMap();
    public C0V5M M;
    public boolean N;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "UpdatePasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03aa;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/password/UpdatePasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UpdatePasswordFragment";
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
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.UPDATE_PASSWORD_PASSWORD.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        if (this.N) {
            return C0V21.LIZIZ(this, Step.EMAIL_PASSWORD_LOGIN);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V4X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById;
                    if (this.a.MV() && (view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.s4w)) != null) {
                        view_$_findCachedViewById.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById);
                    }
                }
            }, 500L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        YV();
        TextView textView = (TextView) _$_findCachedViewById(R.id.s4w);
        if (textView != null) {
            textView.addTextChangedListener(new TextWatcher() { // from class: X.0V4Y
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    View view_$_findCachedViewById;
                    View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.hv7);
                    if ((view_$_findCachedViewById2 == null || view_$_findCachedViewById2.getVisibility() != 8) && (view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.hv7)) != null) {
                        view_$_findCachedViewById.setVisibility(8);
                    }
                    this.a.YV();
                }
            });
        }
    }

    public final void YV() {
        String string;
        Editable text = ((AppCompatEditText) _$_findCachedViewById(R.id.s4w)).getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        int length = StringsKt__StringsKt.trim((CharSequence) string).toString().length();
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        boolean z = false;
        if (8 <= length && length < 21) {
            z = true;
        }
        duxAccountActionButton.setEnabled(z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        _$_findCachedViewById(R.id.hv7).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.hv7)).setText(message);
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C795650V2y.LIZ(getEnterFrom(), getEnterMethod(), C0V5I.LIZLLL(this), "");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        String str = C0VIP.LIZIZ;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            c793650Uy0.LIZLLL("trace_id", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_psd_in", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment", "com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        if (EV().getValue() == Step.RESET_EMPLOYEE_ACCOUNT_PASSWORD.getValue()) {
            this.N = true;
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 224));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1274));
        if (this.N) {
            ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ("确认修改", null, null);
            ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f1154be));
            _$_findCachedViewById(R.id.kn1).setVisibility(8);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                this.M = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
            }
        } else {
            ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1166fd), null, null);
            _$_findCachedViewById(R.id.kn1).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f1154b2));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment.onViewCreated.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass5.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view2) {
                String string;
                String simpleName;
                String value;
                String value2;
                MediatorLiveData<String> mediatorLiveData;
                MediatorLiveData<String> mediatorLiveData2;
                Editable text = ((AppCompatEditText) UpdatePasswordFragment.this._$_findCachedViewById(R.id.s4w)).getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                ((DuxAccountActionButton) UpdatePasswordFragment.this._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.LOADING);
                String password = StringsKt__StringsKt.trim((CharSequence) string).toString();
                UpdatePasswordFragment updatePasswordFragment = UpdatePasswordFragment.this;
                if (updatePasswordFragment.N) {
                    C0V5M c0v5m = updatePasswordFragment.M;
                    if (c0v5m == null || (mediatorLiveData2 = c0v5m.b) == null || (value = mediatorLiveData2.getValue()) == null) {
                        value = "";
                    }
                    C0V5M c0v5m2 = UpdatePasswordFragment.this.M;
                    if (c0v5m2 == null || (mediatorLiveData = c0v5m2.a) == null || (value2 = mediatorLiveData.getValue()) == null) {
                        value2 = "";
                    }
                    C795650V2y.LIZJ(UpdatePasswordFragment.this.getEnterFrom(), UpdatePasswordFragment.this.getEnterMethod(), C0V5I.LIZLLL(UpdatePasswordFragment.this), "");
                    if (((Number) AccountCraftAccountFixSettings.LIZ.getValue()).intValue() != 1) {
                        Bundle arguments = UpdatePasswordFragment.this.getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(BulletService.createIBulletServicebyMonsterPlugin(false).getBulletContianerActivityClassName());
                        arguments.putSerializable("avoid_restart_data", new AvoidRestartData(true, arrayList, false, false));
                    }
                    UpdatePasswordFragment fragment = UpdatePasswordFragment.this;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(password, "password");
                    NetworkHelper.LJJIII(fragment, new C795130V0y(fragment, Scene.LOGIN, Step.RESET_EMPLOYEE_ACCOUNT_PASSWORD, password, MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("current_password", StringUtils.encryptWithXor(value)), TuplesKt.to("password", StringUtils.encryptWithXor(password)), TuplesKt.to("verify_ticket", value2), TuplesKt.to("check_password", "true")))).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(value2, UpdatePasswordFragment.this, 9), 57)).doOnComplete(new AActionS583S0100000_19(UpdatePasswordFragment.this, 40)).LJIIL();
                } else {
                    Intrinsics.checkNotNullParameter(password, "password");
                    NetworkHelper.LJJIII(updatePasswordFragment, new C794600UzX(updatePasswordFragment, password)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(UpdatePasswordFragment.this, password, 10), 57)).doFinally(new AActionS583S0100000_19(UpdatePasswordFragment.this, 41)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(168), 57), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(169), 57), new Action() { // from class: X.0V3J
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                        }
                    });
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.password.UpdatePasswordFragment$onViewCreated$5", "com_ss_android_ugc_aweme_account_business_password_UpdatePasswordFragment$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).isEnabled();
    }
}
