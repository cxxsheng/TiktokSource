package com.ss.android.ugc.aweme.account.business.modifymobile;

import X.C098S;
import X.C0V19;
import X.C0V1L;
import X.C0V4R;
import X.C0V5I;
import X.C0V6G;
import X.C0VB6;
import X.C0VFW;
import X.C0XNL;
import X.C1256004p1;
import X.C3186015h;
import X.C793650Uy0;
import X.C795810V3o;
import Y.AActionS411S0200000_19;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.LeadingMarginSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class ModifyMobileInputPhoneFragment extends BaseModifyMobileFragment {
    public String L0;
    public Boolean P0;
    public AccountStatusViewDialog Z;

    /* renamed from: Y, reason: collision with root package name */
    public Map<Integer, View> f8396Y = new LinkedHashMap();
    public RightAreaType H0 = RightAreaType.UNKNOWN;
    public final Lazy V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 163));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "ModifyMobileInputPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d037f;
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/modifymobile/ModifyMobileInputPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ModifyMobileInputPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.f8396Y.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment
    public final View hW() {
        return _$_findCachedViewById(R.id.root_view);
    }

    public final void hideLoading() {
        AccountStatusViewDialog accountStatusViewDialog = this.Z;
        if (accountStatusViewDialog != null) {
            accountStatusViewDialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        RightAreaType rightAreaTypePW = pW();
        this.H0 = rightAreaTypePW;
        return new Pair<>(LeftAreaType.BACK, rightAreaTypePW);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.MODIFY_MOBILE_INPUT_NUMBER.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment
    public final DmtEditText gW() {
        return (DmtEditText) _$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(gW());
    }

    public final boolean rW() {
        return ((Boolean) this.V0.getValue()).booleanValue();
    }

    public final String oW() {
        if (rW() && ZV() == ModifyMobileStep.INPUT_NEW_NUMBER) {
            return "operation";
        }
        return (String) this.T.getValue();
    }

    public final Scene nW() {
        Integer numValueOf;
        C0V1L c0v1l = Scene.Companion;
        Bundle arguments = getArguments();
        if (arguments != null) {
            numValueOf = Integer.valueOf(arguments.getInt("current_scene", Scene.UNKNOWN.getValue()));
        } else {
            numValueOf = null;
        }
        c0v1l.getClass();
        Scene scene = Scene.VALUES_MAP.get(numValueOf);
        if (scene == null) {
            return Scene.UNKNOWN;
        }
        return scene;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        PhoneNumberUtil.PhoneNumber value;
        super.onStart();
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = this.W;
        if (mediatorLiveData != null && (value = mediatorLiveData.getValue()) != null) {
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).I1(value, false);
            ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setEnabled(PhoneNumberUtil.LJ(value));
        }
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V4P
            @Override // X.C0VB6
            public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                ((DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setEnabled(PhoneNumberUtil.LJ(phoneNumber));
                this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2 = this.LIZ.W;
                if (mediatorLiveData2 != null) {
                    mediatorLiveData2.setValue(phoneNumber);
                }
            }
        });
    }

    public final RightAreaType pW() {
        if (dW()) {
            AccountHeaderView accountHeaderView = this.A;
            if (accountHeaderView != null) {
                accountHeaderView.setInterceptRightClick(new ALambdaS850S0100000_19(this, 161));
            }
            return RightAreaType.SKIP;
        }
        if (eW()) {
            AccountHeaderView accountHeaderView2 = this.A;
            if (accountHeaderView2 != null) {
                accountHeaderView2.setInterceptRightClick(new ALambdaS850S0100000_19(this, 162));
            }
            return RightAreaType.SKIP;
        }
        return RightAreaType.NONE;
    }

    public final void showLoading() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (this.Z == null) {
                String string = activity.getString(R.string.__res_0x7f111359);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.Z = new AccountStatusViewDialog(activity, new C1256004p1(activity, string), R.style.__res_0x7f120620);
            }
            AccountStatusViewDialog accountStatusViewDialog = this.Z;
            if (accountStatusViewDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(accountStatusViewDialog);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        FragmentActivity activity;
        ModifyMobileStep modifyMobileStepZV = ZV();
        ModifyMobileStep modifyMobileStep = ModifyMobileStep.INPUT_ORIGINAL_NUMBER;
        if (modifyMobileStepZV == modifyMobileStep) {
            uW("back");
        }
        ModifyMobileStep modifyMobileStepZV2 = ZV();
        ModifyMobileStep modifyMobileStep2 = ModifyMobileStep.INPUT_NEW_NUMBER;
        if (modifyMobileStepZV2 == modifyMobileStep2) {
            tW("back", null);
        }
        if (ZV() == modifyMobileStep2 && !eW() && (activity = getActivity()) != null) {
            C795810V3o.LIZ(activity).setValue(null);
        }
        if (dW() && ZV() == modifyMobileStep) {
            return true;
        }
        if (eW()) {
            jW(new ALambdaS850S0100000_19(this, 164));
            return true;
        }
        return false;
    }

    public final Map<String, String> lW() {
        String str;
        String strLJ;
        String string;
        String string2;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("bind_type", "sms_bind");
        if (fW()) {
            str = "second";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[1] = TuplesKt.to("mobile_type", str);
        pairArr[2] = TuplesKt.to("bind_channel", oW());
        String str2 = "";
        if (!rW()) {
            strLJ = "";
        } else {
            strLJ = AccountProxyService.userService().getOperatorUserInfo().LJ();
        }
        pairArr[3] = TuplesKt.to("operator_id", strLJ);
        pairArr[4] = TuplesKt.to("uid_type", AccountMobHelper.LIZLLL());
        pairArr[5] = TuplesKt.to("page_kind", "separate");
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(pairArr));
        C0V5I.LIZIZ(this, c793650Uy0);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            c793650Uy0.LIZLLL("creds_guide_type", string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str2 = string;
            }
            c793650Uy0.LIZLLL("creds_guide_task_id", str2);
        }
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        return map;
    }

    public final boolean mW() {
        PhoneNumberUtil.PhoneNumber value;
        boolean z;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = this.W;
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (mediatorLiveData != null) {
            value = mediatorLiveData.getValue();
        } else {
            value = null;
        }
        if (value == null) {
            DmtToast.makeNegativeToast(getActivity(), "手机号获取有误，请尝试重新输入手机号").show();
            z = false;
        } else {
            z = true;
        }
        FragmentActivity activity = getActivity();
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2 = this.W;
        if (mediatorLiveData2 != null) {
            value2 = mediatorLiveData2.getValue();
        }
        if (C0V6G.LIZ(activity, value2, false) != null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putBoolean("has_send_code_already", true);
            notifyResult(arguments, 1);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.NORMAL);
            }
            if (ZV() == ModifyMobileStep.INPUT_ORIGINAL_NUMBER) {
                HashMap map = new HashMap();
                map.put("status", "success");
                map.put("original_trust_type", "low");
                sW("next", map);
                return false;
            }
            HashMap map2 = new HashMap();
            map2.put("status", "success");
            tW("send", map2);
            return false;
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        _$_findCachedViewById(R.id.hv7).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.hv7)).setText(message);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.f8396Y == null) {
            this.f8396Y = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f8396Y.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f8396Y.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void uW(String str) {
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", str));
        mapHashMapOf.putAll(lW());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("origin_bind_click", mapHashMapOf, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "mobOriginBindClick", "(Ljava/lang/String;)V", "0");
    }

    public final void vW(C0V19<C0VFW> c0v19) {
        int i;
        C0VFW c0vfw;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (c0v19 != null && (c0vfw = (C0VFW) c0v19.LIZ) != null) {
            i = c0vfw.LJIIJJI;
        } else {
            i = AccountCountDownView.n;
        }
        arguments.putInt("countdown_interval", i);
        arguments.putBoolean("has_send_code_already", true);
        arguments.putString("bind_channel", oW());
        notifyResult(arguments, 1);
    }

    public static SpannableStringBuilder kW(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("· ");
            sb.append((Object) charSequence);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, spannableStringBuilder.length(), 17);
            return spannableStringBuilder;
        }
        return null;
    }

    public final void sW(String str, Map<String, String> map) {
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", str));
        mapHashMapOf.putAll(lW());
        if (!map.isEmpty()) {
            mapHashMapOf.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("origin_bind_result", mapHashMapOf, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "mobBindResult", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public final void tW(String str, Map<String, String> map) {
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("click_type", str));
        mapHashMapOf.putAll(lW());
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_verify_click", mapHashMapOf, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "mobBindVerifyClick", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 165));
        }
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("new_phone_num_sub_title");
        } else {
            string = null;
        }
        this.L0 = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("new_phone_num_set_to_chinese");
        }
        this.P0 = Boolean.valueOf(Boolean.parseBoolean(string2));
        int i = C0V4R.LIZ[ZV().ordinal()];
        if (i != 1) {
            if (i != 2) {
                DmtToast.makeNegativeToast(getActivity(), "抱歉，出现异常，请重试！");
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_notify", lW(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
            if (fW() && !rW()) {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(getString(R.string.__res_0x7f114e8d));
                ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f1138ea));
            } else {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(getString(R.string.__res_0x7f114e8b));
                ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f1138e9));
            }
            _$_findCachedViewById(R.id.kn2).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new ACListenerS56S0100000_19(this, 7));
            if (dW()) {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(R.string.__res_0x7f114e83);
                ((TextView) _$_findCachedViewById(R.id.kn3)).setText(R.string.__res_0x7f114e82);
                ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1166fd), "", null);
                ((TextView) _$_findCachedViewById(R.id.e_m_res_0x7f0a262b)).setText("+86");
                ((ImageView) _$_findCachedViewById(R.id.s_k_res_0x7f0a7f0d)).setVisibility(8);
                _$_findCachedViewById(R.id.e_m_res_0x7f0a262b).setClickable(false);
                _$_findCachedViewById(R.id.s_k_res_0x7f0a7f0d).setClickable(false);
            } else if (eW()) {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(R.string.__res_0x7f116358);
                ((TextView) _$_findCachedViewById(R.id.kn3)).setText(R.string.__res_0x7f116357);
                ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setFixCountryCode(CountryCode.LJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForNew$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ModifyMobileInputPhoneFragment$specialSceneUiForNew$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForNew$1 r19, android.view.View r20) {
                        /*
                            Method dump skipped, instructions count: 293
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForNew$1.LIZ(com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForNew$1, android.view.View):void");
                    }
                });
            }
            String str = this.L0;
            if (str != null && str.length() != 0) {
                ((TextView) _$_findCachedViewById(R.id.h4__res_0x7f0a3832)).setText(kW(this.L0));
                _$_findCachedViewById(R.id.h4__res_0x7f0a3832).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id.kn3)).setText(kW(((DmtTextView) _$_findCachedViewById(R.id.kn3)).getText()));
            }
            if (!C098S.LIZIZ(this.P0)) {
                return;
            }
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setFixCountryCode(CountryCode.LJ);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("origin_bind_notify", lW(), "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        if (fW() && !rW()) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(getString(R.string.__res_0x7f114e8a));
        } else {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(getString(R.string.__res_0x7f114e89));
        }
        if (fW() && !C3186015h.LIZ) {
            _$_findCachedViewById(R.id.kn2).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.kn2).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.kn2), new ACListenerS50S0100000_13(this, 9));
        }
        ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f1138e8));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1162e5), "", null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$initOriginalLayout$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ModifyMobileInputPhoneFragment$initOriginalLayout$2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ModifyMobileInputPhoneFragment$initOriginalLayout$2 modifyMobileInputPhoneFragment$initOriginalLayout$2, View view2) {
                String string3;
                PhoneNumberUtil.PhoneNumber value;
                PhoneNumberUtil.PhoneNumber value2;
                CharSequence text;
                modifyMobileInputPhoneFragment$initOriginalLayout$2.getClass();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_from", modifyMobileInputPhoneFragment$initOriginalLayout$2.a.getEnterFrom());
                DmtTextView dmtTextView = (DmtTextView) modifyMobileInputPhoneFragment$initOriginalLayout$2.a._$_findCachedViewById(R.id.kn2);
                if (dmtTextView == null || (text = dmtTextView.getText()) == null || (string3 = text.toString()) == null) {
                    string3 = "";
                }
                c793650Uy0.LJFF(MiPushMessage.KEY_CONTENT, string3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("submit_appeal", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$initOriginalLayout$2", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputPhoneFragment$initOriginalLayout$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                modifyMobileInputPhoneFragment$initOriginalLayout$2.a.uW("next");
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = modifyMobileInputPhoneFragment$initOriginalLayout$2.a.W;
                if (mediatorLiveData == null || mediatorLiveData.getValue() == null) {
                    DmtToast.makeNegativeToast(modifyMobileInputPhoneFragment$initOriginalLayout$2.a.getActivity(), "手机号获取有误，请尝试重新输入手机号");
                }
                FragmentActivity activity2 = modifyMobileInputPhoneFragment$initOriginalLayout$2.a.getActivity();
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2 = modifyMobileInputPhoneFragment$initOriginalLayout$2.a.W;
                String simpleName = null;
                if (mediatorLiveData2 != null) {
                    value = mediatorLiveData2.getValue();
                } else {
                    value = null;
                }
                if (C0V6G.LIZ(activity2, value, false) != null) {
                    Bundle arguments3 = modifyMobileInputPhoneFragment$initOriginalLayout$2.a.getArguments();
                    if (arguments3 == null) {
                        arguments3 = new Bundle();
                    }
                    ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = modifyMobileInputPhoneFragment$initOriginalLayout$2.a;
                    arguments3.putBoolean("has_send_code_already", true);
                    modifyMobileInputPhoneFragment.notifyResult(arguments3, 1);
                    ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment2 = modifyMobileInputPhoneFragment$initOriginalLayout$2.a;
                    HashMap map = new HashMap();
                    map.put("status", "success");
                    map.put("original_trust_type", "low");
                    modifyMobileInputPhoneFragment2.sW("next", map);
                    DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) modifyMobileInputPhoneFragment$initOriginalLayout$2.a._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
                    if (duxAccountActionButton != null) {
                        duxAccountActionButton.setState(AccountActionState.NORMAL);
                    }
                } else {
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3 = modifyMobileInputPhoneFragment$initOriginalLayout$2.a.W;
                    if (mediatorLiveData3 != null && (value2 = mediatorLiveData3.getValue()) != null) {
                        ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment3 = modifyMobileInputPhoneFragment$initOriginalLayout$2.a;
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        booleanRef.element = true;
                        ((DuxAccountActionButton) modifyMobileInputPhoneFragment3._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.LOADING);
                        modifyMobileInputPhoneFragment3.showLoading();
                        Disposable disposableLJIILIIL = NetworkHelper.LJII(modifyMobileInputPhoneFragment3, BaseModifyMobileFragment.YV(value2), "").doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(modifyMobileInputPhoneFragment3, booleanRef, 25), 45)).doFinally(new AActionS411S0200000_19(booleanRef, modifyMobileInputPhoneFragment3, 3)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(150), 45), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(151), 45), new Action() { // from class: X.0V3e
                            @Override // io.reactivex.functions.Action
                            public final void run() {
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(disposableLJIILIIL, "subscribe(...)");
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ModifyMobileInputPhoneFragment$initOriginalLayout$2$3$1(disposableLJIILIIL, modifyMobileInputPhoneFragment3, null), 2, null);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(modifyMobileInputPhoneFragment$initOriginalLayout$2.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputPhoneFragment$initOriginalLayout$2", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputPhoneFragment$initOriginalLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (dW()) {
            _$_findCachedViewById(R.id.kn2).setVisibility(8);
            LeftAreaType leftAreaType = LeftAreaType.NONE;
            RightAreaType rightAreaType = this.H0;
            if (rightAreaType != RightAreaType.UNKNOWN) {
                AccountHeaderView accountHeaderView2 = this.A;
                if (accountHeaderView2 != null) {
                    accountHeaderView2.LIZIZ(this, leftAreaType, rightAreaType);
                }
            } else {
                AccountHeaderView accountHeaderView3 = this.A;
                if (accountHeaderView3 != null) {
                    accountHeaderView3.LIZIZ(this, leftAreaType, pW());
                }
            }
            ((TextView) _$_findCachedViewById(R.id.title)).setText(R.string.__res_0x7f11b682);
            ((TextView) _$_findCachedViewById(R.id.kn3)).setText(R.string.__res_0x7f11b681);
            ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1162e5), "", null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new ACListenerS56S0100000_19(this, 8));
            return;
        }
        if (!eW()) {
            return;
        }
        _$_findCachedViewById(R.id.kn2).setVisibility(8);
        LeftAreaType leftAreaType2 = LeftAreaType.NONE;
        RightAreaType rightAreaType2 = this.H0;
        if (rightAreaType2 != RightAreaType.UNKNOWN) {
            AccountHeaderView accountHeaderView4 = this.A;
            if (accountHeaderView4 != null) {
                accountHeaderView4.LIZIZ(this, leftAreaType2, rightAreaType2);
            }
        } else {
            AccountHeaderView accountHeaderView5 = this.A;
            if (accountHeaderView5 != null) {
                accountHeaderView5.LIZIZ(this, leftAreaType2, pW());
            }
        }
        ((TextView) _$_findCachedViewById(R.id.title)).setText(R.string.__res_0x7f11b682);
        ((TextView) _$_findCachedViewById(R.id.kn3)).setText(R.string.__res_0x7f11b681);
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1162e5), "", null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.class.getName());
                    LIZ(this, view2);
                }
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2$1", f = "ModifyMobileInputPhoneFragment.kt", i = {}, l = {431, 432}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2$1, reason: invalid class name */
            /* loaded from: classes54.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ Disposable $disposable;
                public int label;
                public final /* synthetic */ ModifyMobileInputPhoneFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(Disposable disposable, ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$disposable = disposable;
                    this.this$0 = modifyMobileInputPhoneFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$disposable, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2$1$1", f = "ModifyMobileInputPhoneFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes13.dex */
                public static final class C02141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Disposable $disposable;
                    public int label;
                    public final /* synthetic */ ModifyMobileInputPhoneFragment this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C02141(Disposable disposable, ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment, Continuation<? super C02141> continuation) {
                        super(2, continuation);
                        this.$disposable = disposable;
                        this.this$0 = modifyMobileInputPhoneFragment;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C02141(this.$disposable, this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            if (!this.$disposable.isDisposed()) {
                                this.$disposable.dispose();
                                this.this$0.hideLoading();
                                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.this$0._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
                                if (duxAccountActionButton != null) {
                                    duxAccountActionButton.setState(AccountActionState.NORMAL);
                                }
                                ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = this.this$0;
                                String string = modifyMobileInputPhoneFragment.getString(R.string.network_unavailable);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                modifyMobileInputPhoneFragment.showErrorToast(string);
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    } else {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C02141 c02141 = new C02141(this.$disposable, this.this$0, null);
                    this.label = 2;
                    if (BuildersKt.withContext(main, c02141, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }

            public static void LIZ(ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2 modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2, View view2) {
                PhoneNumberUtil.PhoneNumber value;
                String simpleName = null;
                if (modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a.mW()) {
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.element = true;
                    ((DuxAccountActionButton) modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.LOADING);
                    modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a.showLoading();
                    ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = modifyMobileInputPhoneFragment.W;
                    if (mediatorLiveData != null) {
                        value = mediatorLiveData.getValue();
                    } else {
                        value = null;
                    }
                    String strYV = BaseModifyMobileFragment.YV(value);
                    String strAW = modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a.aW();
                    if (strAW == null) {
                        strAW = "";
                    }
                    Disposable disposableLJIILIIL = NetworkHelper.LJII(modifyMobileInputPhoneFragment, strYV, strAW).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a, booleanRef, 26), 45)).doFinally(new AActionS411S0200000_19(booleanRef, modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a, 4)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(156), 45), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(157), 45), new Action() { // from class: X.0V3d
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(disposableLJIILIIL, "subscribe(...)");
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(disposableLJIILIIL, modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a, null), 2, null);
                    modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.a.uW("next");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(modifyMobileInputPhoneFragment$specialSceneUiForCurrent$2.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputPhoneFragment$specialSceneUiForCurrent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (ZV() == ModifyMobileStep.INPUT_ORIGINAL_NUMBER) {
            HashMap map = new HashMap();
            map.put("status", "fail");
            map.put("error_code", String.valueOf(i));
            map.put("original_trust_type", "low");
            map.put("fail_info", errorMsg);
            sW("next", map);
        }
        if (ZV() == ModifyMobileStep.INPUT_NEW_NUMBER) {
            HashMap map2 = new HashMap();
            map2.put("status", "fail");
            map2.put("error_code", String.valueOf(i));
            map2.put("fail_info", errorMsg);
            tW("send", map2);
            if (i == 1057) {
                C0V5I.LIZ(this, lW());
            }
        }
        super.onInterceptError(i, errorMsg, scene, step, extra);
        return false;
    }
}
