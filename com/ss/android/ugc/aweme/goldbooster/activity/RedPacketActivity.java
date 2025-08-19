package com.ss.android.ugc.aweme.goldbooster.activity;

import X.C0WDG;
import X.C0WHN;
import X.C1141860fi9;
import X.C1141870fiA;
import X.C1144150flq;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C817760Vvn;
import X.C824120WEl;
import X.C824130WEm;
import X.C824140WEn;
import X.InterfaceC1154820g33;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.app.Activity;
import android.app.ProgressDialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class RedPacketActivity extends C0WHN implements InterfaceC1154820g33 {
    public Map<Integer, View> b = new LinkedHashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 438));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 270));
    public ProgressDialog e;
    public C1141870fiA f;
    public C824140WEn g;
    public Disposable h;

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void a4() {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("go_to_tab_task", null, "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity", "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity", "goToTaskTab", "()V", "0");
        C824140WEn c824140WEn = this.g;
        if (c824140WEn != null && !TextUtils.isEmpty(c824140WEn.LJIILL())) {
            C1141860fi9.LIZLLL(0);
            AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(this, c824140WEn.LJIILL(), null);
        } else {
            C1141860fi9.LIZLLL(1);
            AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(this, "sslocal://feed/money?enter_from=click_big_red_packet", null);
        }
        finish();
    }

    public final void d4() {
        String strLJII;
        String strLJII2;
        C824140WEn c824140WEn = this.g;
        if (c824140WEn != null) {
            strLJII = c824140WEn.LJII();
        } else {
            strLJII = null;
        }
        if (!TextUtils.isEmpty(strLJII)) {
            IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
            C824140WEn c824140WEn2 = this.g;
            if (c824140WEn2 != null) {
                strLJII2 = c824140WEn2.LJII();
            } else {
                strLJII2 = null;
            }
            iAdsUriJumperServiceLIZ.startAdsAppActivity(this, strLJII2, null);
        } else {
            AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(this, "sslocal://router/proxy?_proxy_id_=luckycat_withdraw_page&_schema_params_=enter_from%3Dbig_redpacket%26bdx_monitor_append_params%3D%7B%22page_enter_from%22%3A%22big_redpacket%22%7D", null);
        }
        finish();
    }

    public final void h4() {
        if (isFinishing()) {
            return;
        }
        try {
            ProgressDialog progressDialog = this.e;
            ProgressDialog progressDialog2 = null;
            if (progressDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
                progressDialog = null;
            }
            if (progressDialog.isShowing()) {
                ProgressDialog progressDialog3 = this.e;
                if (progressDialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
                } else {
                    progressDialog2 = progressDialog3;
                }
                progressDialog2.dismiss();
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.act.RedPacketActivity", "pro2didissaf1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.act.RedPacketActivity", "com_ss_android_ugc_aweme_goldbooster_activity_RedPacketActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.go.act.RedPacketActivity", "com_ss_android_ugc_aweme_goldbooster_activity_RedPacketActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        String strLJI;
        String strValueOf;
        String strLJI2;
        C824140WEn c824140WEn = this.g;
        String strLJFF = null;
        if (c824140WEn != null) {
            strLJI = c824140WEn.LJI();
        } else {
            strLJI = null;
        }
        if (!TextUtils.isEmpty(strLJI)) {
            C824140WEn c824140WEn2 = this.g;
            if (c824140WEn2 != null) {
                strLJI2 = c824140WEn2.LJI();
            } else {
                strLJI2 = null;
            }
            strValueOf = String.valueOf(strLJI2);
        } else {
            String string = getString(R.string.__res_0x7f11373e);
            Intrinsics.checkNotNull(string);
            strValueOf = string;
        }
        C824140WEn c824140WEn3 = this.g;
        if (c824140WEn3 != null) {
            strLJFF = c824140WEn3.LJFF();
        }
        if (Intrinsics.areEqual(strLJFF, "alipay")) {
            ((ImageView) _$_findCachedViewById(R.id.vsv)).setVisibility(0);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, "？", 0, false, 6, (Object) null);
            int length = strValueOf.length();
            TextView textView = (TextView) _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e);
            CharSequence charSequenceZ3 = strValueOf;
            if (iIndexOf$default != -1) {
                charSequenceZ3 = Z3(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d"), iIndexOf$default, length, strValueOf);
            }
            textView.setText(charSequenceZ3);
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "bank")) {
            ((ImageView) _$_findCachedViewById(R.id.vsv)).setVisibility(8);
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, "，", 0, false, 6, (Object) null);
            int length2 = strValueOf.length();
            TextView textView2 = (TextView) _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e);
            CharSequence charSequenceZ32 = strValueOf;
            if (iIndexOf$default2 != -1) {
                charSequenceZ32 = Z3(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d"), iIndexOf$default2, length2, strValueOf);
            }
            textView2.setText(charSequenceZ32);
            return;
        }
        ((ImageView) _$_findCachedViewById(R.id.vsv)).setVisibility(8);
        int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, "，", 0, false, 6, (Object) null);
        int length3 = strValueOf.length();
        TextView textView3 = (TextView) _$_findCachedViewById(R.id._2ah_res_0x7f0ab81e);
        CharSequence charSequenceZ33 = strValueOf;
        if (iIndexOf$default3 != -1) {
            charSequenceZ33 = Z3(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d"), iIndexOf$default3, length3, strValueOf);
        }
        textView3.setText(charSequenceZ33);
    }

    @Override // X.InterfaceC1154820g33
    public final void LLJL(int i) throws JSONException {
        ALog.d("RedPacketActivity", "onConfirmFailed is called.");
        k4(i, false);
        j4(false);
        h4();
    }

    public final void Y3(String str) {
        Boolean boolLJIJ;
        C824140WEn c824140WEn = this.g;
        if (c824140WEn != null) {
            boolLJIJ = c824140WEn.LJIJ();
        } else {
            boolLJIJ = null;
        }
        C824120WEl.LIZIZ(str, C824120WEl.LIZ(boolLJIJ));
    }

    public final void c4(String str) {
        if (str != null && str.length() != 0) {
            AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(this, str, null);
            finish();
        } else {
            ALog.d("RedPacketActivity", "bindPaymentSchema is null or empty.");
        }
    }

    @Override // X.InterfaceC1154820g33
    public final void v0(int i) throws JSONException {
        ALog.d("RedPacketActivity", "onRequestFiled is called.");
        k4(i, false);
        X3();
        h4();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.InterfaceC1154820g33
    public final void i3(RedPacketModel redPacketModel) throws JSONException {
        C1141870fiA c1141870fiA;
        ALog.d("RedPacketActivity", "onRequestSuccess is called.");
        if (redPacketModel != null) {
            c1141870fiA = (C1141870fiA) GsonProtectorUtils.fromJson(new Gson(), redPacketModel.getRawData(), C1141870fiA.class);
        } else {
            c1141870fiA = null;
        }
        this.f = c1141870fiA;
        k4(-1, true);
    }

    @Override // X.InterfaceC1154820g33
    public final void S0(C1144150flq c1144150flq) throws JSONException {
        C824140WEn c824140WEn;
        ALog.d("RedPacketActivity", "onConfirmSuccess is called.");
        if (c1144150flq != null) {
            c824140WEn = (C824140WEn) GsonProtectorUtils.fromJson(new Gson(), c1144150flq.LIZJ, C824140WEn.class);
        } else {
            c824140WEn = null;
        }
        this.g = c824140WEn;
        h4();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("red_packet_position", this.d.getValue());
        jSONObject.put("is_logged_in", AccountProxyService.userService().isLogin() ? 1 : 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("receive_red_packet_show", jSONObject, "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity", "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity", "doOnReceiveRedPacketShowEvent", "()V", "0");
        k4(-1, true);
        j4(true);
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = RedPacketActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d14ab);
        ProgressDialog progressDialog = new ProgressDialog(this);
        this.e = progressDialog;
        progressDialog.setMessage(getString(R.string.__res_0x7f113744));
        ProgressDialog progressDialog2 = this.e;
        if (progressDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
            progressDialog2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vsr), new ACListenerS57S0100000_20(this, 119));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.i6p), new ACListenerS40S0100000_2(this, 2281));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vsu), new ACListenerS57S0100000_20(this, 120));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vtb), new ACListenerS57S0100000_20(this, BuildConfig.VERSION_CODE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2ah_res_0x7f0ab81e), new ACListenerS57S0100000_20(this, 122));
        C0WDG.LIZ.LIZJ(this, null);
    }

    public final void j4(boolean z) {
        String strLJFF;
        boolean z2;
        String strLJIIIIZZ;
        Integer numValueOf;
        String str;
        String strLIZLLL;
        Integer numValueOf2;
        String strLIZLLL2;
        boolean z3;
        boolean z4;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        String strLIZLLL3;
        boolean z5;
        String string;
        String strLJIILIIL;
        Integer numValueOf3;
        ALog.d("RedPacketActivity", "updateRedPackagePage is called.");
        C1141870fiA c1141870fiA = this.f;
        Boolean boolLJIJ = null;
        if (c1141870fiA != null) {
            C824140WEn c824140WEn = this.g;
            if (c824140WEn != null) {
                ((TextView) _$_findCachedViewById(R.id.vs6)).setText(RedPacketModel.getFormatPrice(c824140WEn.LIZIZ()));
            }
            C824140WEn c824140WEn2 = this.g;
            if (c824140WEn2 != null && C824130WEm.LIZ(c824140WEn2)) {
                ((TextView) _$_findCachedViewById(R.id.vs7)).setText(C817760Vvn.LJFF(R.string.__res_0x7f113738));
                TextView textView = (TextView) _$_findCachedViewById(R.id.vs6);
                C824140WEn c824140WEn3 = this.g;
                if (c824140WEn3 != null) {
                    numValueOf3 = Integer.valueOf(c824140WEn3.LIZIZ());
                } else {
                    numValueOf3 = null;
                }
                textView.setText(String.valueOf(numValueOf3));
            }
            if (this.g == null) {
                ((TextView) _$_findCachedViewById(R.id.vs6)).setText(RedPacketModel.getFormatPrice(c1141870fiA.LIZ()));
            }
            _$_findCachedViewById(R.id._243_res_0x7f0abcef).setVisibility(0);
            String strLJIILIIL2 = c1141870fiA.LJIILIIL();
            if (strLJIILIIL2 != null && strLJIILIIL2.length() != 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                if (c1141870fiA.LJIILIIL().length() > 14) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = c1141870fiA.LJIILIIL().substring(0, 10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    strLJIILIIL = StringBuilderCache.release(sb);
                } else {
                    strLJIILIIL = c1141870fiA.LJIILIIL();
                }
                String string2 = getString(R.string.__res_0x7f11373d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{strLJIILIIL}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                TextView textView2 = (TextView) _$_findCachedViewById(R.id._243_res_0x7f0abcef);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append('\n');
                sb2.append(getString(R.string.__res_0x7f11373c));
                textView2.setText(StringBuilderCache.release(sb2));
            }
            C824140WEn c824140WEn4 = this.g;
            if (c824140WEn4 != null && Intrinsics.areEqual(c824140WEn4.LJIJ(), Boolean.TRUE)) {
                TextView textView3 = (TextView) _$_findCachedViewById(R.id.vti);
                C824140WEn c824140WEn5 = this.g;
                if (c824140WEn5 == null || (string = c824140WEn5.LJIIZILJ()) == null) {
                    string = getString(R.string.__res_0x7f113743);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                textView3.setText(string);
                _$_findCachedViewById(R.id._243_res_0x7f0abcef).setVisibility(8);
            }
        }
        _$_findCachedViewById(R.id.vsw).setVisibility(0);
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.vsw);
        C1141870fiA c1141870fiA2 = this.f;
        String coinsAmount = "";
        if (c1141870fiA2 == null) {
            strLJFF = "";
        } else {
            C824140WEn c824140WEn6 = this.g;
            if (c824140WEn6 != null && (strLIZLLL3 = c824140WEn6.LIZLLL()) != null && strLIZLLL3.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.vsu);
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    drawable3 = ContextCompat.getDrawable(currentActivity, R.drawable.__res_0x7f0822e4);
                } else {
                    drawable3 = null;
                }
                view_$_findCachedViewById.setBackground(drawable3);
                C824140WEn c824140WEn7 = this.g;
                if (c824140WEn7 != null) {
                    strLJFF = c824140WEn7.LIZLLL();
                } else {
                    strLJFF = null;
                }
            } else {
                String strLJFF2 = c1141870fiA2.LJFF();
                if (strLJFF2 != null && strLJFF2.length() != 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.vsu);
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity2 != null) {
                        drawable2 = ContextCompat.getDrawable(currentActivity2, R.drawable.__res_0x7f0822e5);
                    } else {
                        drawable2 = null;
                    }
                    view_$_findCachedViewById2.setBackground(drawable2);
                    strLJFF = getString(R.string.__res_0x7f113741);
                } else {
                    View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.vsu);
                    Activity currentActivity3 = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity3 != null) {
                        drawable = ContextCompat.getDrawable(currentActivity3, R.drawable.__res_0x7f0822e5);
                    } else {
                        drawable = null;
                    }
                    view_$_findCachedViewById3.setBackground(drawable);
                    strLJFF = c1141870fiA2.LJFF();
                }
            }
        }
        textView4.setText(strLJFF);
        C824140WEn c824140WEn8 = this.g;
        if (c824140WEn8 != null && (strLIZLLL2 = c824140WEn8.LIZLLL()) != null && strLIZLLL2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            _$_findCachedViewById(R.id.vtb).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.vtb).setVisibility(0);
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R.id.vtc);
        C824140WEn c824140WEn9 = this.g;
        if (c824140WEn9 != null) {
            strLJIIIIZZ = c824140WEn9.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        textView5.setText(strLJIIIIZZ);
        X3();
        C824140WEn c824140WEn10 = this.g;
        if (c824140WEn10 != null) {
            numValueOf = Integer.valueOf(c824140WEn10.LIZIZ());
        } else {
            numValueOf = null;
        }
        String cashAmount = String.valueOf(numValueOf);
        C824140WEn c824140WEn11 = this.g;
        if (c824140WEn11 != null && C824130WEm.LIZ(c824140WEn11)) {
            C824140WEn c824140WEn12 = this.g;
            if (c824140WEn12 != null) {
                numValueOf2 = Integer.valueOf(c824140WEn12.LIZIZ());
            } else {
                numValueOf2 = null;
            }
            String strValueOf = String.valueOf(numValueOf2);
            cashAmount = "";
            coinsAmount = strValueOf;
        }
        C824140WEn c824140WEn13 = this.g;
        if (c824140WEn13 != null && (strLIZLLL = c824140WEn13.LIZLLL()) != null && strLIZLLL.length() != 0) {
            str = "new";
        } else {
            str = "old";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((Object) ((TextView) _$_findCachedViewById(R.id.vti)).getText());
        sb3.append((Object) ((TextView) _$_findCachedViewById(R.id._243_res_0x7f0abcef)).getText());
        String resultContent = StringBuilderCache.release(sb3);
        if (!z) {
            resultContent = ((TextView) _$_findCachedViewById(R.id.vst)).getText().toString();
        }
        C824140WEn c824140WEn14 = this.g;
        if (c824140WEn14 != null) {
            boolLJIJ = c824140WEn14.LJIJ();
        }
        String userType = C824120WEl.LIZ(boolLJIJ);
        Intrinsics.checkNotNullParameter(cashAmount, "cashAmount");
        Intrinsics.checkNotNullParameter(coinsAmount, "coinsAmount");
        Intrinsics.checkNotNullParameter(resultContent, "resultContent");
        Intrinsics.checkNotNullParameter(userType, "userType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("cash_amount", cashAmount);
        eventMapBuilderNewBuilder.appendParam("coins_amount", coinsAmount);
        eventMapBuilderNewBuilder.appendParam("page_type", str);
        eventMapBuilderNewBuilder.appendParam("result_content", resultContent);
        eventMapBuilderNewBuilder.appendParam("user_type", userType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("big_red_packet_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.RedPacketMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.RedPacketMobHelper", "mobBigRedPacketResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RedPacketActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void k4(int i, boolean z) throws JSONException {
        int i2;
        int i3;
        if (isFinishing()) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.r_t_res_0x7f0a78e7);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view_$_findCachedViewById.setVisibility(i2);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.hvl);
        if (z) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        view_$_findCachedViewById2.setVisibility(i3);
        if (!z) {
            if (i != 10003 && i != 10009) {
                if (i != 10011) {
                    if (i != 10006) {
                        if (i != 10007) {
                            _$_findCachedViewById(R.id.vss).setVisibility(8);
                            _$_findCachedViewById(R.id.vsr).setVisibility(0);
                            _$_findCachedViewById(R.id.vst).setVisibility(0);
                            ((TextView) _$_findCachedViewById(R.id.vst)).setText(getString(R.string.__res_0x7f113752));
                            return;
                        }
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("red_packet_position", this.d.getValue());
                        jSONObject.put("is_logged_in", !AccountProxyService.userService().isLogin() ? 1 : 0);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("already_receive_red_packet", jSONObject, "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity", "com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity", "updateRedPacketHeader", "(ZI)V", "0");
                        _$_findCachedViewById(R.id.vss).setVisibility(0);
                        _$_findCachedViewById(R.id.vsr).setVisibility(8);
                        ((TextView) _$_findCachedViewById(R.id.vst)).setText(getString(R.string.__res_0x7f113733));
                        return;
                    }
                } else {
                    _$_findCachedViewById(R.id.vss).setVisibility(8);
                    _$_findCachedViewById(R.id.vsr).setVisibility(8);
                    _$_findCachedViewById(R.id.vst).setVisibility(0);
                    ((TextView) _$_findCachedViewById(R.id.vst)).setText(getString(R.string.__res_0x7f113734));
                    return;
                }
            }
            _$_findCachedViewById(R.id.vss).setVisibility(8);
            _$_findCachedViewById(R.id.vsr).setVisibility(8);
            _$_findCachedViewById(R.id.vst).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.vst)).setText(getString(R.string.__res_0x7f113746));
        }
    }

    public static SpannableString Z3(int i, int i2, int i3, String str) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i), i2 + 1, i3, 34);
        return spannableString;
    }
}
