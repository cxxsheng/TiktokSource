package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhoneSmsBindAfterThirdPartyLoginFragment extends BasePhoneSmsBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();
    public final Lazy S = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 272));
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 273));

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final String aW() {
        return "together";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhoneSmsBindAfterThirdPartyLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsBindAfterThirdPartyLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneSmsBindAfterThirdPartyLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Scene YV() {
        return Scene.BIND_PHONE;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Step ZV() {
        return Step.PHONE_BIND;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.NONE, RightAreaType.SKIP);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_BIND_AFTER_THIRD_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.R == null) {
            this.R = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.R.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.R.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptRightClick(new ALambdaS850S0100000_19(this, 281));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s_8_res_0x7f0a7efd), new ACListenerS56S0100000_19(this, 21));
    }
}
