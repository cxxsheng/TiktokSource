package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0V1Q;
import X.C0V4L;
import X.C0V5I;
import X.C0V8Q;
import X.C0X1W;
import X.C1256104p2;
import X.C793650Uy0;
import X.C796180V4z;
import X.C797760VBb;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class BaseOneKeyBindFragment extends BaseAccountFlowFragment {
    public OneLoginPhoneBean M;
    public C796180V4z N;

    /* renamed from: O, reason: collision with root package name */
    public AccountStatusViewDialog f8400O;
    public Map<Integer, View> L = new LinkedHashMap();
    public boolean P = true;
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 202));

    public abstract void fW(boolean z);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public int getLayout() {
        return R.layout.__res_0x7f0d0398;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/BaseOneKeyBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseOneKeyBindFragment";
    }

    public View YV() {
        return _$_findCachedViewById(R.id.one_key_bind);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    public View aW() {
        return _$_findCachedViewById(R.id.si0);
    }

    public View dW() {
        return _$_findCachedViewById(R.id.one_key_bind_use_other_phone);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public TextView ZV() {
        return (TextView) _$_findCachedViewById(R.id.one_key_bind_authentication_title);
    }

    public TextView cW() {
        return (TextView) _$_findCachedViewById(R.id.one_key_bind_phone_number);
    }

    public AccountPrivacyView eW() {
        return (AccountPrivacyView) _$_findCachedViewById(R.id.one_key_login_privacy_view);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public boolean onBackPressed() {
        mobCancel();
        hW("back");
        return false;
    }

    public final void mobCancel() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("enter_from", getEnterFrom());
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_click_exit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment", "com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment", "mobCancel", "()V", "0");
    }

    public final HashMap<String, String> getMobParams() {
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_type", "oneclick_bind");
        map.put("mobile_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("bind_channel", "bind_oneclickbind");
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            map.put("creds_guide_type", string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str = string;
            }
            map.put("creds_guide_task_id", str);
        }
        return map;
    }

    public void initView() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f8400O = new AccountStatusViewDialog(activity, new C1256104p2(activity), R.style.__res_0x7f120620);
        }
        View viewDW = dW();
        if (viewDW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewDW, new ACListenerS43S0100000_6(this, 380));
        }
        AccountPrivacyView accountPrivacyViewEW = eW();
        if (accountPrivacyViewEW != null) {
            accountPrivacyViewEW.setAcceptPrivacyAndTerm(false);
        }
        OneLoginPhoneBean oneLoginPhoneBean = this.M;
        if (oneLoginPhoneBean == null) {
            C0X1W.LIZJ(this.f8400O);
            C0V8Q.LIZ().LIZLLL(this.N);
        } else {
            updateViewWithPhoneInfo(oneLoginPhoneBean);
        }
        AccountPrivacyView accountPrivacyViewEW2 = eW();
        if (accountPrivacyViewEW2 != null) {
            accountPrivacyViewEW2.LIZJ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message).show();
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

    public void gW(OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, getMobParams());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("carrier", phoneBean.getFrom());
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C0V4L.LIZIZ(AccountMobHelper.LIZLLL(), map);
    }

    public final void hW(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, getMobParams());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("button", clickType);
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        C0V4L.LJ(AccountMobHelper.LIZLLL(), map);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0V4z] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if ((SettingsManager.getInstance().getIntValue("enable_douyin_one_key_login_and_bind", 3) & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.P = z;
        if (!z) {
            fW(false);
        } else {
            this.N = new C0V1Q() { // from class: X.0V4z
                @Override // X.C0V1Q
                public final void LIZ(Object obj, C0V1C c0v1c) {
                    OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
                    C0X1W.LIZ(this.LIZ.f8400O);
                    if (!this.LIZ.isRemoving() && !this.LIZ.isDetached()) {
                        BaseOneKeyBindFragment baseOneKeyBindFragment = this.LIZ;
                        if (baseOneKeyBindFragment.f8385t) {
                            if (oneLoginPhoneBean != null) {
                                baseOneKeyBindFragment.M = oneLoginPhoneBean;
                                baseOneKeyBindFragment.gW(oneLoginPhoneBean);
                                this.LIZ.updateViewWithPhoneInfo(oneLoginPhoneBean);
                                return;
                            }
                            baseOneKeyBindFragment.fW(false);
                        }
                    }
                }
            };
        }
    }

    public void updateViewWithPhoneInfo(OneLoginPhoneBean phone) {
        AccountPrivacyView accountPrivacyViewEW;
        Intrinsics.checkNotNullParameter(phone, "phone");
        View viewAW = aW();
        if (viewAW != null) {
            viewAW.setVisibility(0);
        }
        TextView textViewCW = cW();
        if (textViewCW != null) {
            textViewCW.setText(phone.getMobile());
        }
        View viewYV = YV();
        if (viewYV != null) {
            viewYV.setEnabled(true);
        }
        TextView textViewZV = ZV();
        if (textViewZV != null) {
            String from = phone.getFrom();
            Intrinsics.checkNotNullExpressionValue(from, "getFrom(...)");
            textViewZV.setText(getString(R.string.__res_0x7f11649b, C797760VBb.LIZ(from)));
        }
        Context context = getContext();
        if (context != null && (accountPrivacyViewEW = eW()) != null) {
            Lazy lazy = AccountSpannableFactory.LIZ;
            String from2 = phone.getFrom();
            Intrinsics.checkNotNullExpressionValue(from2, "getFrom(...)");
            accountPrivacyViewEW.setPrivacySpannable(AccountSpannableFactory.LJI(context, C797760VBb.LIZ(from2), 120));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!this.P) {
            return;
        }
        initView();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            viewOnCreateView.setClickable(true);
        }
        return viewOnCreateView;
    }
}
