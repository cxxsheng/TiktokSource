package com.ss.android.ugc.aweme.account.business.phone.upsmslogin;

import X.C0XNL;
import X.C1256004p1;
import X.C1362860lSb;
import X.C1632430sTO;
import X.C793650Uy0;
import X.C798560VEd;
import X.CallableC1630120sPf;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class UpSmsLoginFragment extends BaseAccountFlowFragment {
    public AccountStatusViewDialog M;
    public long U;
    public Disposable V;
    public boolean W;
    public Map<Integer, View> L = new LinkedHashMap();
    public final Lazy N = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 294));

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8434O = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 299));
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 298));
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 295));
    public final Lazy R = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 297));
    public boolean S = true;
    public int T = 1;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "UpSmsLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03ab;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/upsmslogin/UpSmsLoginFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UpSmsLoginFragment";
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
        return String.valueOf(Step.UPSMS_LOGIN.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.V;
        if (disposable != null) {
            disposable.dispose();
        }
        AccountStatusViewDialog accountStatusViewDialog = this.M;
        if (accountStatusViewDialog != null) {
            accountStatusViewDialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_return", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_url", this.Q.getValue())), "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "onBackPressed", "()Z", "0");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (!this.W && AppMonitor.INSTANCE.isAppBackground()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_send_sms_app", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("params_for_special", "uc_login")), "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "onStop", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.W = false;
        C1632430sTO c1632430sTOLJIIJ = Flowable.LJIJJLI(0L, 6L, 1L, TimeUnit.SECONDS).map(new AFunctionS452S0100000_19((Function1) AFLambdaS353S0000000_1.get$arr$(58), 6)).observeOn(AndroidSchedulers.mainThread()).LJIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 271), 78)).LJIIJ(new AActionS583S0100000_19(this, 79));
        ObjectHelper.requireNonNull(0L, "item is null");
        c1632430sTOLJIIJ.LJJIFFI(new CallableC1630120sPf(0L)).LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message, 1).show();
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
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String string;
        int i;
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id._3vb_res_0x7f0ac1bb);
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJII(context, true));
        ((AccountPrivacyView) _$_findCachedViewById(R.id._3vb_res_0x7f0ac1bb)).d = true;
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id._3vb_res_0x7f0ac1bb);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.LIZJ(this);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.p06);
        FragmentActivity activity = getActivity();
        Serializable serializable = null;
        if (activity != null) {
            string = activity.getString(R.string.__res_0x7f11b520, " ");
        } else {
            string = null;
        }
        textView.setText(string);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            String string2 = activity2.getString(R.string.__res_0x7f1125ca);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.M = new AccountStatusViewDialog(activity2, new C1256004p1(activity2, string2), R.style.__res_0x7f120620);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("phone_number");
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber");
        PhoneNumberUtil.PhoneNumber phoneNumber = (PhoneNumberUtil.PhoneNumber) serializable;
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.p08);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BD161823");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        String strLJFF = PhoneNumberUtil.LJFF(phoneNumber);
        String string3 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111d08, strLJFF);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Intrinsics.checkNotNull(strLJFF);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string3, strLJFF, 0, false, 6, (Object) null);
        SpannableString spannableString = new SpannableString(string3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), iIndexOf$default, strLJFF.length() + iIndexOf$default, 33);
        textView2.setText(spannableString);
        ((TextView) _$_findCachedViewById(R.id.p03)).setText((String) this.P.getValue());
        ((TextView) _$_findCachedViewById(R.id.p05)).setText((String) this.f8434O.getValue());
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.p01);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && activity3.getPackageManager() != null && activity3.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            i = 0;
            i2 = 1;
        } else {
            i = 8;
            i2 = 0;
        }
        view_$_findCachedViewById.setVisibility(i);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "uc_login");
        if (i2 == 1) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("is_quick_edit_show", z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_send_sms_page", jSONObject, "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_edit_sms", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_url", this.Q.getValue()), TuplesKt.to("is_edit_show", String.valueOf(i2))), "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        C1362860lSb.LIZJ(_$_findCachedViewById(R.id.p01));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.p01), new ACListenerS43S0100000_6(this, 397));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.p05), new ACListenerS40S0100000_2(this, 1314));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.kib), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment.onViewCreated.5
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
                String simpleName;
                AccountPrivacyView accountPrivacyView3 = (AccountPrivacyView) UpSmsLoginFragment.this._$_findCachedViewById(R.id._3vb_res_0x7f0ac1bb);
                if (accountPrivacyView3 != null) {
                    UpSmsLoginFragment upSmsLoginFragment = UpSmsLoginFragment.this;
                    AccountPrivacyView.LJI(accountPrivacyView3, upSmsLoginFragment, new ALambdaS850S0100000_19(upSmsLoginFragment, 296), 2);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.upsmslogin.UpSmsLoginFragment$onViewCreated$5", "com_ss_android_ugc_aweme_account_business_phone_upsmslogin_UpSmsLoginFragment$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (((String) this.R.getValue()).length() == 0) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("phone_sms_show", ProfileManager.VERSION)));
            AccountMobHelper.LIZ(this, c793650Uy0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        }
    }
}
