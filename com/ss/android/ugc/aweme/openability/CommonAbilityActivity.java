package com.ss.android.ugc.aweme.openability;

import X.C0LI1;
import X.C0LI6;
import X.C0LI7;
import X.C0LI8;
import X.C0LIT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C535900KtF;
import X.C544510LHa;
import X.C544600LHj;
import X.C544610LHk;
import X.C544720LHv;
import X.InterfaceC544550LHe;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openability.CommonAbilityActivity;
import com.ss.android.ugc.aweme.openplatform.commonability.CommonCardMob;
import com.ss.android.ugc.aweme.openplatform.commonability.FromType;
import com.ss.android.ugc.aweme.openplatform.share.ShareCheck;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class CommonAbilityActivity extends FragmentActivity {
    public static final C0LI1 Companion = new Object() { // from class: X.0LI1
    };
    public Long launchTime;
    public Dialog privacyPolicyDialog;

    public boolean com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        com_ss_android_ugc_aweme_openability_CommonAbilityActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final void checkShowPrivacy() {
        List<String> list = ShareCheck.LIZ;
        this.privacyPolicyDialog = ShareCheck.LIZ(this, this.privacyPolicyDialog, new ALambdaS843S0100000_12(this, 221));
    }

    public final void initData() {
        String string;
        Uri data;
        String host;
        Integer intOrNull;
        Uri data2;
        Integer intOrNull2;
        long jCurrentTimeMillis;
        Bundle extras;
        Bundle extras2 = getIntent().getExtras();
        if (extras2 == null) {
            finish();
            return;
        }
        extras2.putLong("_aweme_open_sdk_params_app_launch_time", System.currentTimeMillis());
        final C544600LHj c544600LHj = new C544600LHj(extras2);
        C544720LHv c544720LHv = new C544720LHv();
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("ability")) == null) {
            string = "";
        }
        if (!StringsKt__StringsKt.isBlank(string)) {
            if (!Intrinsics.areEqual(string, "jump.profile")) {
                DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f11651d)).show();
                finish();
                return;
            }
            c544600LHj.LIZIZ = 1;
            c544600LHj.callerPackage = extras2.getString("android_identity");
            c544600LHj.LIZLLL = extras2.getString("client_key");
            JSONObject jSONObject = new JSONObject();
            String string2 = extras2.getString("openid");
            if (string2 == null) {
                string2 = "";
            }
            jSONObject.put("target_open_id", string2);
            c544600LHj.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            FromType fromType = FromType.Schema;
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            c544720LHv.LIZ = fromType;
            c544720LHv.LIZIZ = extras2.getString("openid");
            c544720LHv.LJIIIZ = true;
        } else {
            Intent intent2 = getIntent();
            String string3 = null;
            int iIntValue = 0;
            if (intent2 != null && (data = intent2.getData()) != null && (host = data.getHost()) != null && StringsKt__StringsJVMKt.startsWith$default(host, "open_platform", false, 2, null)) {
                String string4 = extras2.getString("common_type");
                if (string4 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string4)) != null) {
                    iIntValue = intOrNull2.intValue();
                }
                c544600LHj.LIZIZ = iIntValue;
                c544600LHj.LIZLLL = extras2.getString("client_key");
                String string5 = extras2.getString("ability_type");
                if (string5 != null) {
                    intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string5);
                } else {
                    intOrNull = null;
                }
                String string6 = extras2.getString("schema");
                if (string6 != null && intOrNull != null && intOrNull.intValue() == 1000) {
                    c544720LHv.LJIIIIZZ = string6;
                } else {
                    Intent intent3 = getIntent();
                    if (intent3 != null && (data2 = intent3.getData()) != null) {
                        string3 = data2.toString();
                    }
                    c544720LHv.LJIIIIZZ = string3;
                }
                FromType fromType2 = FromType.Schema;
                Intrinsics.checkNotNullParameter(fromType2, "fromType");
                c544720LHv.LIZ = fromType2;
                c544720LHv.LIZIZ = extras2.getString("target_open_id");
                c544720LHv.LIZJ = extras2.getString("from_open_id");
                c544720LHv.LJ = extras2.getString("nonce_str");
                c544720LHv.LJI = extras2.getString("signature");
                c544720LHv.LJFF = extras2.getString("timestamp");
                c544720LHv.LJII = intOrNull;
            } else {
                c544600LHj.callerPackage = getCallingPackage();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("launch_method", "open_common_ability");
                eventMapBuilderNewBuilder.appendParam("client_key", c544600LHj.LIZLLL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("openplatform_sdk_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openability.CommonAbilityActivity", "com.ss.android.ugc.aweme.openability.CommonAbilityActivity", "initData", "()V", "0");
                FromType fromType3 = FromType.SDK;
                Intrinsics.checkNotNullParameter(fromType3, "fromType");
                c544720LHv.LIZ = fromType3;
                parseRequestData(c544720LHv, c544600LHj);
            }
        }
        List<String> list = Utils.LIZ;
        Intent intent4 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
        String str2 = c544600LHj.LIZLLL;
        if (str2 != null) {
            str = str2;
        }
        Utils.LIZ(intent4, "card", str);
        Utils.LJIIJJI(this, c544600LHj.LIZLLL, "aweme://open_platform/common", "click_open_common");
        new CommonCardMob(c544600LHj).LIZJ();
        c544720LHv.LIZLLL = new InterfaceC544550LHe() { // from class: X.0LHu
            @Override // X.InterfaceC544550LHe
            public final void LIZ(int i, String str3, JSONObject jSONObject2) {
                String str4;
                ArrayList<C0LI8> arrayList = C0LI6.LIZ;
                C0LI6.LIZ(c544600LHj.openExtraData, i, str3);
                if (i != 20000) {
                    CommonAbilityActivity commonAbilityActivity = this;
                    C544600LHj c544600LHj2 = c544600LHj;
                    if (str3 == null) {
                        str4 = "";
                    } else {
                        str4 = str3;
                    }
                    commonAbilityActivity.sendErrorResponse(commonAbilityActivity, c544600LHj2, i, str4);
                }
                this.finish();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errCode=");
                sb.append(i);
                sb.append(" errMsg=");
                sb.append(str3);
                sb.append(" extra=");
                sb.append(jSONObject2);
                C535900KtF.LJ("OpenPlatform_COMMON_CommonAbilityActivity", StringBuilderCache.release(sb));
            }
        };
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI7 c0li7 = c544600LHj.openExtraData;
        Long l = this.launchTime;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        C0LI6.LIZIZ(c0li7, jCurrentTimeMillis, c544600LHj.LIZLLL, "common", c544720LHv.LIZ.name(), null);
        C544610LHk.LIZ(this, c544720LHv.LIZ(), c544600LHj);
    }

    public static void com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(CommonAbilityActivity commonAbilityActivity) {
        com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(commonAbilityActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(commonAbilityActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope63.com179", "com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(CommonAbilityActivity commonAbilityActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(commonAbilityActivity);
        commonAbilityActivity.com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(CommonAbilityActivity commonAbilityActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(commonAbilityActivity);
        commonAbilityActivity.com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(CommonAbilityActivity commonAbilityActivity) {
        commonAbilityActivity.com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(commonAbilityActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope63.com179", "com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onCreate$___twin___(Bundle bundle) {
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle);
            PreinstallUtils.LIZLLL(this, getIntent());
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        super.onCreate(bundle);
        this.launchTime = Long.valueOf(System.currentTimeMillis());
        ALog.i("OpenPlatform_COMMON_CommonAbilityActivity", "onCreate");
        checkShowPrivacy();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public static void com_ss_android_ugc_aweme_openability_CommonAbilityActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(CommonAbilityActivity commonAbilityActivity, Bundle bundle) {
        String name = commonAbilityActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(commonAbilityActivity.getSupportFragmentManager());
        }
        commonAbilityActivity.com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onCreate$___twin___(bundle);
    }

    private final void parseRequestData(C544720LHv c544720LHv, C544600LHj c544600LHj) {
        Integer intOrNull;
        try {
            JSONObject jSONObject = new JSONObject(c544600LHj.LIZJ);
            c544720LHv.LIZIZ = jSONObject.optString("target_open_id");
            c544720LHv.LIZJ = jSONObject.optString("from_open_id");
            int iOptInt = jSONObject.optInt("ability_type", -1);
            if (iOptInt != -1) {
                c544720LHv.LJII = Integer.valueOf(iOptInt);
            }
            if (c544600LHj.LIZIZ == 4) {
                String strOptString = jSONObject.optString("schema");
                c544720LHv.LJIIIIZZ = strOptString;
                if (iOptInt == -1) {
                    try {
                        String queryParameter = Uri.parse(strOptString).getQueryParameter("ability_type");
                        if (queryParameter != null) {
                            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
                        } else {
                            intOrNull = null;
                        }
                        c544720LHv.LJII = intOrNull;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope63.com179", "pared", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZLLL("OpenPlatform_COMMON_CommonAbilityActivity", e);
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ope63.com179", "pared", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("OpenPlatform_COMMON_CommonAbilityActivity", e2);
        }
    }

    public final boolean sendResponse(Context cxt, C544600LHj c544600LHj, C544510LHa c544510LHa) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        return C0LIT.LIZLLL(cxt, c544600LHj, c544510LHa);
    }

    public static boolean com_ss_android_ugc_aweme_openability_CommonAbilityActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(CommonAbilityActivity commonAbilityActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), commonAbilityActivity.getClass().getName(), null);
        }
        return commonAbilityActivity.com_ss_android_ugc_aweme_openability_CommonAbilityActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public final void sendErrorResponse(Context ctx, C544600LHj request, int i, String errMsg) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        C544510LHa c544510LHa = new C544510LHa();
        c544510LHa.errorCode = i;
        c544510LHa.errorMsg = errMsg;
        c544510LHa.LIZ = request.LIZ;
        c544510LHa.LIZIZ = request.LIZIZ;
        sendResponse(ctx, request, c544510LHa);
    }
}
