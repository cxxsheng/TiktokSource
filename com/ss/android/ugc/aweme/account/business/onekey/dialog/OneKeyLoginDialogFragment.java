package com.ss.android.ugc.aweme.account.business.onekey.dialog;

import X.C0V5I;
import X.C0V8Q;
import X.C0VBA;
import X.C0VBD;
import X.C0VBW;
import X.C0VEJ;
import X.C0VHP;
import X.C0X1W;
import X.C1020003s3;
import X.C1256104p2;
import X.C793460Uxh;
import X.C797790VBe;
import X.C797810VBg;
import X.InterfaceC797830VBi;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyTokenPrefetchOpt;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginDialogFragment;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class OneKeyLoginDialogFragment extends BaseAccountLoginFragment implements C0VBD {
    public final Step R = Step.ONE_KEY_LOGIN;
    public C0VBW S;
    public DialogFragment T;
    public OneLoginPhoneBean U;
    public C0VBA V;
    public AccountStatusViewDialog W;

    /* renamed from: X, reason: collision with root package name */
    public long f8403X;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "OneKeyLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/dialog/OneKeyLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OneKeyLoginDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean kW(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // X.C0VBD
    public final long lc() {
        return this.f8403X;
    }

    @Override // X.C0VBD
    public final void LLLJL() {
        C0X1W.LIZ(this.W);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.ONE_KEY_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return "window";
        }
        return "halfscreen";
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0VBi, androidx.fragment.app.DialogFragment] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        ?? r2 = this.T;
        if (r2 == 0) {
            return null;
        }
        return new ALambdaS850S0100000_19((InterfaceC797830VBi) r2, 217);
    }

    @Override // X.C0VBD
    public final void onPrefetchPhoneFailed() throws JSONException {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (arguments.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN") && arguments.getBoolean("from_last_page_manually")) {
            arguments.putBoolean("can_back_to_last_page", true);
        } else {
            arguments.putBoolean("can_back_to_last_page", false);
        }
        arguments.putBoolean("before_jump_finish_current", true);
        arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
        notifyResult(arguments, 1);
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZ.LIZ(Step.ONE_KEY_LOGIN);
    }

    @Override // X.C0VBD
    public final void Bu(OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        this.U = phoneBean;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.V = new C0VBA(this, this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        cW().LIZ(this.R, this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        C0VBW c0vbw = this.S;
        if (c0vbw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw = null;
        }
        c0vbw.getClass();
        if (extra.optBoolean("flag_id")) {
            c0vbw.al1(false, true);
            c0vbw.e = true;
            c0vbw.bl1(false);
            return true;
        }
        return super.onInterceptError(extra);
    }

    @Override // X.C0VBD
    public final void updateViewWithPhoneInfo(OneLoginPhoneBean phoneBean) {
        DialogFragment oneKeyLoginBottomDialog;
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        C0VBW c0vbw = this.S;
        if (c0vbw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneKeyLoginViewModel");
            c0vbw = null;
        }
        c0vbw.getClass();
        c0vbw.a = this;
        c0vbw.b = phoneBean;
        BaseAccountLoginFragment baseAccountLoginFragment = c0vbw.a;
        if (baseAccountLoginFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            baseAccountLoginFragment = null;
        }
        Bundle arguments = baseAccountLoginFragment.getArguments();
        if (arguments != null) {
            String string = arguments.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0vbw.f = string;
        }
        if (AccountOneKeyTokenPrefetchOpt.LIZ() || Intrinsics.areEqual(c0vbw.Yk1().getFrom(), "mobile")) {
            OneKeyLoginUtils.LJIIIIZZ("phone_one_click_login_token_prefetch", false);
        }
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            C797790VBe c797790VBe = OneKeyLoginCenterDialog.Companion;
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Bundle arguments2 = getArguments();
            if (arguments2 == null) {
                arguments2 = new Bundle();
            }
            c797790VBe.getClass();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("OneKeyLoginCenterDialog");
            if (!(fragmentFindFragmentByTag instanceof OneKeyLoginCenterDialog) || (oneKeyLoginBottomDialog = (DialogFragment) fragmentFindFragmentByTag) == null) {
                oneKeyLoginBottomDialog = new OneKeyLoginCenterDialog();
                oneKeyLoginBottomDialog.setArguments(arguments2);
            }
            if (!oneKeyLoginBottomDialog.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(oneKeyLoginBottomDialog, "OneKeyLoginCenterDialog");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else {
            C797810VBg c797810VBg = OneKeyLoginBottomDialog.Companion;
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
            Bundle arguments3 = getArguments();
            if (arguments3 == null) {
                arguments3 = new Bundle();
            }
            c797810VBg.getClass();
            Fragment fragmentFindFragmentByTag2 = childFragmentManager2.findFragmentByTag("OneKeyLoginBottomDialog");
            if (!(fragmentFindFragmentByTag2 instanceof OneKeyLoginBottomDialog) || (oneKeyLoginBottomDialog = (DialogFragment) fragmentFindFragmentByTag2) == null) {
                oneKeyLoginBottomDialog = new OneKeyLoginBottomDialog(null, this);
                oneKeyLoginBottomDialog.setArguments(arguments3);
            }
            if (!oneKeyLoginBottomDialog.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager2.beginTransaction();
                fragmentTransactionBeginTransaction2.add(oneKeyLoginBottomDialog, "OneKeyLoginBottomDialog");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
        }
        this.T = oneKeyLoginBottomDialog;
        C0VHP.LJIIL("one_click");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZ.LIZIZ(getEnterFrom(), getEnterMethod(), Step.ONE_KEY_LOGIN, null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void ZV(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.ZV(nextStep, bundle);
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        C0V5I.LJII(this, nextStep, bool, bool2, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void jW(Step nextStep, Bundle bundle) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        super.jW(nextStep, bundle);
        if (bundle == null && (bundle = getArguments()) == null) {
            bundle = new Bundle();
        }
        bundle.putInt("trigger", 0);
        C0V5I.LJII(this, nextStep, null, null, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0VBW c0vbw = (C0VBW) ViewModelProviders.of(this).get(C0VBW.class);
        Intrinsics.checkNotNullParameter(c0vbw, "<set-?>");
        this.S = c0vbw;
        Bundle arguments = getArguments();
        OneLoginPhoneBean oneLoginPhoneBean = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("one_key_phone_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof OneLoginPhoneBean) {
            oneLoginPhoneBean = (OneLoginPhoneBean) serializable;
        }
        this.U = oneLoginPhoneBean;
        if (oneLoginPhoneBean == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                this.W = new AccountStatusViewDialog(activity, new C1256104p2(activity), R.style.__res_0x7f120620);
            }
            Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
            if (!C0VEJ.LIZ().LJ()) {
                this.f8403X = System.currentTimeMillis();
                C0X1W.LIZJ(this.W);
                C0V8Q.LIZ().LJ("OnekeyLoginFragment", this.V);
            } else {
                OneLoginPhoneBean oneLoginPhoneBean2 = C0VEJ.LIZ().LIZLLL.LIZ;
                if (oneLoginPhoneBean2 != null) {
                    this.U = oneLoginPhoneBean2;
                    updateViewWithPhoneInfo(oneLoginPhoneBean2);
                }
            }
        } else {
            updateViewWithPhoneInfo(oneLoginPhoneBean);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: X.0VBX
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                HashMap<String, String> mapLIZ;
                C798300VDd c798300VDd = C798360VDj.LIZ;
                c798300VDd.LIZLLL();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                OneKeyLoginDialogFragment oneKeyLoginDialogFragment = this;
                Intrinsics.checkNotNull(c793650Uy0);
                OneLoginPhoneBean oneLoginPhoneBean3 = oneKeyLoginDialogFragment.U;
                if (oneLoginPhoneBean3 != null) {
                    C0VLS.LIZ.getClass();
                    mapLIZ = C0VLS.LIZ(oneLoginPhoneBean3);
                } else {
                    mapLIZ = null;
                }
                oneKeyLoginDialogFragment.appendCommonParams(c793650Uy0, mapLIZ);
                c798300VDd.LJ("carrier_one_key", c793650Uy0);
                final View view2 = view;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0VBc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view2.getViewTreeObserver(), this);
                    }
                });
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        if (C1020003s3.LIZ(getEnterFrom(), "homepage_follow")) {
            frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.__res_0x7f060183));
            return frameLayout;
        }
        frameLayout.setBackground(null);
        return frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String str, Scene scene, Step step, JSONObject extra) {
        String errorMsg = str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (IntegratedLoginFragmentDelegate.r.contains(Integer.valueOf(i))) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 999}).contains(Integer.valueOf(i))) {
                errorMsg = "请先检查网络连接后重试";
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivityRequireActivity, errorMsg, null, null, 0, false, null, false, 252, null);
            return true;
        }
        return super.onInterceptError(i, errorMsg, scene, step, extra);
    }
}
