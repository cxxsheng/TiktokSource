package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V4L;
import X.C0V5I;
import X.C0V5M;
import X.C0VA9;
import X.C0VB6;
import X.C0VGF;
import X.C793650Uy0;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SafeMobileBindFragment extends BaseAccountFlowFragment {
    public C0V5M M;
    public Scene N;
    public Map<Integer, View> L = new LinkedHashMap();

    /* renamed from: O, reason: collision with root package name */
    public String f8416O = "";

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "SafeMobileBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0394;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/SafeMobileBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SafeMobileBindFragment";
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
    public final String VV() {
        return String.valueOf(Step.SAFE_MOBILE_BIND.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        C0V5M c0v5m = this.M;
        if (c0v5m != null && (mediatorLiveData = c0v5m.c) != null && (value = mediatorLiveData.getValue()) != null) {
            value.setNationalNumber(0L);
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        super.onStart();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V55
            /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
            @Override // X.C0VB6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber r7, int r8) {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment r1 = r6.LIZ
                    r0 = 2131375811(0x7f0a36c3, float:1.837178E38)
                    android.view.View r1 = r1._$_findCachedViewById(r0)
                    r0 = 8
                    r1.setVisibility(r0)
                    com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment r0 = r6.LIZ
                    X.0V5M r0 = r0.M
                    if (r0 == 0) goto L1b
                    androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.c
                    if (r0 == 0) goto L1b
                    r0.setValue(r7)
                L1b:
                    long r3 = r7.getNationalNumber()
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    r3 = 1
                    if (r0 <= 0) goto L92
                    r5 = 1
                L27:
                    com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment r2 = r6.LIZ
                    r2.getClass()
                    com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
                    r0.getClass()
                    if (r5 == 0) goto L8e
                    r0 = 2131842216(0x7f1154a8, float:1.9317762E38)
                L36:
                    java.lang.String r1 = X.C817760Vvn.LJFF(r0)
                    r4 = 2131392622(0x7f0a786e, float:1.8405877E38)
                    if (r1 == 0) goto L4a
                    android.view.View r0 = r2._$_findCachedViewById(r4)
                    com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r0 = (com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton) r0
                    if (r0 == 0) goto L4a
                    r0.setActionDisableToastText(r1)
                L4a:
                    com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment r0 = r6.LIZ
                    r2 = 2131402980(0x7f0aa0e4, float:1.8426886E38)
                    android.view.View r1 = r0._$_findCachedViewById(r2)
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView r1 = (com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView) r1
                    boolean r0 = com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.LJ(r7)
                    r1.setPhoneNumberIsAvailable(r0)
                    com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment r0 = r6.LIZ
                    android.view.View r1 = r0._$_findCachedViewById(r4)
                    com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r1 = (com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton) r1
                    if (r1 == 0) goto L89
                    if (r5 == 0) goto L8c
                    com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment r0 = r6.LIZ
                    android.view.View r0 = r0._$_findCachedViewById(r2)
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView r0 = (com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView) r0
                    if (r0 == 0) goto L8a
                    com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r0.getEditText()
                    if (r0 == 0) goto L8a
                    android.text.Editable r0 = r0.getText()
                L7c:
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    int r0 = r0.length()
                    if (r0 <= 0) goto L8c
                L86:
                    r1.setEnabled(r3)
                L89:
                    return
                L8a:
                    r0 = 0
                    goto L7c
                L8c:
                    r3 = 0
                    goto L86
                L8e:
                    r0 = 2131842214(0x7f1154a6, float:1.9317758E38)
                    goto L36
                L92:
                    r5 = 0
                    goto L27
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0V55.LIZ(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber, int):void");
            }
        });
        C0V5M c0v5m = this.M;
        if (c0v5m != null && (mediatorLiveData = c0v5m.c) != null && (value = mediatorLiveData.getValue()) != null) {
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).I1(value, false);
        }
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V51
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                C0V5M c0v5m2;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
                if (str.length() == 4 && (c0v5m2 = this.LIZ.M) != null && (mediatorLiveData2 = c0v5m2.c) != null && (value2 = mediatorLiveData2.getValue()) != null && value2.getNationalNumber() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                duxAccountActionButton.setEnabled(z);
                this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
            }
        });
    }

    public final HashMap<String, String> getMobParams() {
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_type", "sms_bind");
        map.put("mobile_type", "second");
        map.put("bind_channel", "operation");
        map.put("page_kind", "together");
        map.put("uid_type", this.f8416O);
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
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.NORMAL);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView2 != null) {
            C0VA9.LIZ(textView2, message);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x029d  */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (extra.optString("from_network_scene").equals("send_sms")) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            appendCommonParams(c793650Uy0, getMobParams());
            C0V5I.LIZIZ(this, c793650Uy0);
            c793650Uy0.LIZLLL("click_type", "send");
            c793650Uy0.LIZLLL("status", "fail");
            c793650Uy0.LIZ(i, "error_code");
            c793650Uy0.LIZLLL("fail_info", errorMsg);
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            C0V4L.LJFF(this.f8416O, map);
            if (i == 1057) {
                C793650Uy0 c793650Uy02 = new C793650Uy0();
                appendCommonParams(c793650Uy02, getMobParams());
                C0V5I.LIZIZ(this, c793650Uy02);
                c793650Uy02.LIZLLL("send_method", "sms");
                Map<String, String> map2 = c793650Uy02.LIZ;
                Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
                C0V5I.LIZ(this, map2);
            }
        }
        super.onInterceptError(i, errorMsg, scene, step, extra);
        return false;
    }
}
