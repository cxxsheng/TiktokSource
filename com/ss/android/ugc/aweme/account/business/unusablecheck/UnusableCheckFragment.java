package com.ss.android.ugc.aweme.account.business.unusablecheck;

import X.C0VB8;
import X.C0VSP;
import X.C0XNL;
import X.C793650Uy0;
import X.C799350VHe;
import X.C799760VIt;
import Y.ACListenerS546S0100000_19;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.constant.PlatformMno;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class UnusableCheckFragment extends BaseAccountFlowFragment implements View.OnClickListener {
    public static final /* synthetic */ int Z = 0;
    public boolean T;
    public boolean U;
    public Map<Integer, View> L = new LinkedHashMap();
    public String M = "";
    public String N = "";

    /* renamed from: O, reason: collision with root package name */
    public String f8453O = "";
    public String P = "";
    public String Q = "";
    public int R = -1;
    public String S = "";
    public String V = "";
    public String W = "";

    /* renamed from: X, reason: collision with root package name */
    public final C799760VIt f8454X = new BroadcastReceiver() { // from class: X.0VIt
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(android.content.Intent r5) {
            /*
                r4 = this;
                com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r5)
                com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r5)
                com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                boolean r0 = r0.isAppBackground()
                if (r0 != 0) goto L71
                if (r5 == 0) goto L47
                java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
                java.lang.String r0 = r5.getAction()
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto L27
                java.lang.String r0 = "onBroadcastReceiverReceive"
                boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
                if (r0 == 0) goto L27
                com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
            L27:
                android.os.Bundle r3 = r5.getExtras()
                if (r3 == 0) goto L47
                com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment r2 = r4.LIZ
                java.lang.String r1 = "verify_ticket"
                java.lang.String r0 = ""
                java.lang.String r1 = r3.getString(r1, r0)
                java.lang.String r0 = "getString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r2.S = r1
                java.lang.String r1 = "verify_result"
                r0 = 0
                boolean r0 = r3.getBoolean(r1, r0)
                r2.T = r0
            L47:
                com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment r3 = r4.LIZ
                boolean r1 = r3.T
                r0 = 1
                if (r1 != r0) goto L61
                java.util.Map r2 = r3.getParams()
                com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment r0 = r4.LIZ
                int r1 = r0.R
                com.ss.android.ugc.aweme.account.business.common.Step r0 = com.ss.android.ugc.aweme.account.business.common.Step.UNUSABLE_CHECK
                com.ss.android.ugc.aweme.account.business.network.NetworkHelper.LJJJJI(r3, r2, r1, r0)
            L5b:
                com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment r0 = r4.LIZ
                r0.cW()
                return
            L61:
                if (r1 != 0) goto L74
                java.util.Map r2 = r3.getParams()
                com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment r0 = r4.LIZ
                int r1 = r0.R
                com.ss.android.ugc.aweme.account.business.common.Step r0 = com.ss.android.ugc.aweme.account.business.common.Step.UNUSABLE_CHECK
                com.ss.android.ugc.aweme.account.business.network.NetworkHelper.LJJJJIZL(r3, r2, r1, r0)
                goto L5b
            L71:
                if (r5 == 0) goto L47
                goto L27
            L74:
                kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C799760VIt.LIZ(android.content.Intent):void");
        }
    };

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f8455Y = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 377));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "UnusableCheckFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d035f;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/unusablecheck/UnusableCheckFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UnusableCheckFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return Step.UNUSABLE_CHECK.toString();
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
        return new Pair<>(LeftAreaType.NONE, RightAreaType.HELP);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Context context = getContext();
        if (context != null) {
            LocalBroadcastManager.getInstance(context).unregisterReceiver(this.f8454X);
        }
    }

    public final void aW() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uje);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptRightClick(AFLambdaS317S0000000_19.get$arr$(267));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._5e9_res_0x7f0acbcb);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setClickable(true);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.r_l);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setClickable(true);
        }
    }

    public final void cW() {
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptRightClick(AFLambdaS317S0000000_19.get$arr$(268));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._5e9_res_0x7f0acbcb);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setClickable(false);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.r_l);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setClickable(false);
        }
    }

    public final Map<String, String> getParams() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("sms_code_key", StringUtils.encryptWithXor(this.Q)), TuplesKt.to("verify_ticket", StringUtils.encryptWithXor(this.S)), TuplesKt.to("mobile", StringUtils.encryptWithXor(this.N)), TuplesKt.to("verify_ticket", this.S));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            YV(this, view);
        } else {
            OperateMonitor.onClick(view, UnusableCheckFragment.class.getName());
            YV(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtToast.makeNegativeToast(getContext(), message).show();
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

    public final void ZV(int i) {
        if (i == 1) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("platform", (String) this.f8455Y.getValue());
            c793650Uy0.LJFF("carrier", this.W);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ercihao_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "eventsUpload", "(I)V", "0");
            return;
        }
        if (i == 2) {
            C793650Uy0 c793650Uy02 = new C793650Uy0();
            c793650Uy02.LJFF("platform", (String) this.f8455Y.getValue());
            c793650Uy02.LJFF("carrier", this.W);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ercihao_confirm_mine", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "eventsUpload", "(I)V", "0");
            return;
        }
        if (i == 3) {
            C793650Uy0 c793650Uy03 = new C793650Uy0();
            c793650Uy03.LJFF("platform", (String) this.f8455Y.getValue());
            c793650Uy03.LJFF("carrier", this.W);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ercihao_confirm_register", c793650Uy03.LIZ, "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "eventsUpload", "(I)V", "0");
            return;
        }
        if (i != 4) {
            return;
        }
        C793650Uy0 c793650Uy04 = new C793650Uy0();
        c793650Uy04.LJFF("platform", (String) this.f8455Y.getValue());
        c793650Uy04.LJFF("carrier", this.W);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ercihao_confirm_register_double_check", c793650Uy04.LIZ, "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment", "eventsUpload", "(I)V", "0");
    }

    public static void YV(UnusableCheckFragment unusableCheckFragment, View view) {
        Integer numValueOf;
        unusableCheckFragment.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id._5e9_res_0x7f0acbcb) {
                unusableCheckFragment.ZV(2);
                boolean z = unusableCheckFragment.U;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://aweme.snssdk.com/passport/mobile/origin_mobile_login/verify_index/?sms_code_key=");
                    sb.append(unusableCheckFragment.Q);
                    sb.append("&append_common_params=1&platform=");
                    sb.append((String) unusableCheckFragment.f8455Y.getValue());
                    sb.append("&carrier=");
                    sb.append(unusableCheckFragment.W);
                    C799350VHe.LIZ(AppContextManager.INSTANCE.getApplicationContext(), StringBuilderCache.release(sb), "", true);
                } else if (!z) {
                    unusableCheckFragment.cW();
                    NetworkHelper.LJJJJI(unusableCheckFragment, unusableCheckFragment.getParams(), unusableCheckFragment.R, Step.UNUSABLE_CHECK);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (numValueOf.intValue() == R.id.r_l) {
                unusableCheckFragment.ZV(3);
                Context context = unusableCheckFragment.getContext();
                if (context != null) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(context);
                    builder.setTitle(R.string.__res_0x7f1101bf);
                    builder.setMessage(R.string.__res_0x7f1101be);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0VAA
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialog, int i) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                            dialog.dismiss();
                        }
                    });
                    builder.setPositiveButton(R.string.__res_0x7f110ec2, new ACListenerS546S0100000_19(unusableCheckFragment, 27));
                    builder.create().showDmtDialog();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(unusableCheckFragment.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.unusablecheck.UnusableCheckFragment", "com_ss_android_ugc_aweme_account_business_unusablecheck_UnusableCheckFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        PhoneNumberUtil.PhoneNumber value;
        Bundle arguments;
        String string;
        String string2;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        String string3;
        int i;
        String string4;
        String string5;
        String string6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.containsKey("sms_code_key")) {
            z = true;
        } else {
            z = false;
        }
        String strRelease = "";
        if (z) {
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (string6 = arguments3.getString("sms_code_key")) == null) {
                string6 = "";
            }
            this.Q = string6;
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && arguments4.containsKey("name")) {
            Bundle arguments5 = getArguments();
            if (arguments5 == null || (string5 = arguments5.getString("name")) == null) {
                string5 = "";
            }
            this.P = string5;
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null && arguments6.containsKey("avatar_url")) {
            Bundle arguments7 = getArguments();
            if (arguments7 == null || (string4 = arguments7.getString("avatar_url")) == null) {
                string4 = "";
            }
            this.f8453O = string4;
        }
        Bundle arguments8 = getArguments();
        if (arguments8 != null && arguments8.containsKey("STEP")) {
            Bundle arguments9 = getArguments();
            if (arguments9 != null) {
                i = arguments9.getInt("STEP");
            } else {
                i = -1;
            }
            this.R = i;
        }
        Bundle arguments10 = getArguments();
        if (arguments10 != null && arguments10.containsKey("verify_ticket")) {
            Bundle arguments11 = getArguments();
            if (arguments11 == null || (string3 = arguments11.getString("verify_ticket")) == null) {
                string3 = "";
            }
            this.S = string3;
        }
        FragmentActivity activity = getActivity();
        String strLIZ = null;
        if (activity != null && (c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class)) != null && (mediatorLiveData = c0vb8.a) != null) {
            value = mediatorLiveData.getValue();
        } else {
            value = null;
        }
        String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        this.N = strLIZIZ;
        Bundle arguments12 = getArguments();
        if (arguments12 != null && arguments12.containsKey("mobile")) {
            Bundle arguments13 = getArguments();
            if (arguments13 == null || (string2 = arguments13.getString("mobile")) == null) {
                string2 = "";
            }
            this.M = string2;
        }
        String str = this.M;
        if ((str == null || str.length() == 0) && StringUtilsKt.isNonNullOrEmpty(this.N)) {
            if (this.N.length() == 15 && StringsKt__StringsJVMKt.startsWith$default(this.N, "+86", false, 2, null)) {
                String strSubstring = this.N.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                StringBuilder sb = new StringBuilder(strSubstring);
                sb.replace(3, 7, "****");
                String string7 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                this.M = string7;
            } else if (this.N.length() == 11) {
                StringBuilder sb2 = new StringBuilder(this.N);
                sb2.replace(3, 7, "****");
                String string8 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                this.M = string8;
            } else {
                this.M = this.N;
            }
        }
        Bundle arguments14 = getArguments();
        if (arguments14 != null && arguments14.containsKey("app_user_id")) {
            Bundle arguments15 = getArguments();
            if (arguments15 == null || (string = arguments15.getString("app_user_id")) == null) {
                string = "";
            }
            this.V = string;
        }
        Bundle arguments16 = getArguments();
        if (arguments16 != null && arguments16.containsKey("mno_type")) {
            Bundle arguments17 = getArguments();
            if (arguments17 != null) {
                int i2 = arguments17.getInt("mno_type");
                PlatformMno.Companion.getClass();
                strLIZ = C0VSP.LIZ(i2);
            }
            Intrinsics.checkNotNull(strLIZ);
            this.W = strLIZ;
        }
        Bundle arguments18 = getArguments();
        if (arguments18 != null && arguments18.containsKey("need_verify") && (arguments = getArguments()) != null) {
            this.U = arguments.getBoolean("need_verify", false);
        }
        ZV(1);
        TextView textView = (TextView) _$_findCachedViewById(R.id.r_4_res_0x7f0a7878);
        if (textView != null) {
            textView.setText(this.P);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.bgk);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageURI(this.f8453O);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.gcl);
        if (textView2 != null) {
            if (StringUtilsKt.isNonNullOrEmpty(this.V)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("抖音号/火山号：");
                sb3.append(this.V);
                strRelease = StringBuilderCache.release(sb3);
            }
            textView2.setText(strRelease);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._5e9_res_0x7f0acbcb);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.r_l);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("aweme.account.broadcast.REUSED_MOBILE_LOGIN");
        Context context = getContext();
        if (context != null) {
            LocalBroadcastManager.getInstance(context).registerReceiver(this.f8454X, intentFilter);
        }
    }
}
