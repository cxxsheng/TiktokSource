package com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass;

import X.C1255760ifr;
import X.C18QP;
import X.C440180H7t;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.PreventBypassUtils;
import com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.service.DefaultPreventBypassService;
import com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.service.IPreventBypassService;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PreventBypassUtils {
    public static final Keva LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final Set<String> LJ;
    public static String LJFF;
    public static final Lazy LJI;
    public static String LJII;
    public static final C1255760ifr LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0ifr] */
    static {
        IPreventBypassService iPreventBypassServiceLIZ;
        PreventBypassUtils preventBypassUtils = new PreventBypassUtils();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("privacy_policy_dialog_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZIZ = "shouldshowprivacydialog";
        LIZJ = "eventinotherprocess";
        LIZLLL = "eventinmainprocess";
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LJ = linkedHashSet;
        LJFF = "";
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1269));
        LJII = "";
        LJIIIIZZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0ifr
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Keva keva = PreventBypassUtils.LIZ;
                if (PreventBypassUtils.LJII.length() < 1000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(PreventBypassUtils.LJII);
                    sb.append(activity.getClass().getName());
                    sb.append(":OnDestroy");
                    PreventBypassUtils.LJII = StringBuilderCache.release(sb);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                boolean zLIZJ;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (RouteMonitor.LJJJJLL().LJJIJIIJI(activity) && DeeplinkHandlerActivityLaunchOptimizeExp.LIZ()) {
                    return;
                }
                if (PreventBypassUtils.LJII.length() < 1000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(PreventBypassUtils.LJII);
                    sb.append(activity.getClass().getName());
                    sb.append(":OnCreate");
                    PreventBypassUtils.LJII = StringBuilderCache.release(sb);
                }
                String name = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                PreventBypassUtils.LJFF = name;
                if (Intrinsics.areEqual(name, "com.ss.android.ugc.aweme.main.MainActivity")) {
                    zLIZJ = true;
                } else {
                    zLIZJ = C440180H7t.LIZJ();
                }
                if (zLIZJ) {
                    final boolean z = KevaSpAopHook.getSharedPreferences(activity, "MainTabPreferences", 0).getBoolean("shouldShowPrivacyPolicyDialog", true);
                    Object value = PreventBypassUtils.LJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((ScheduledExecutorService) value).execute(new Runnable() { // from class: X.0ift
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (z) {
                                PreventBypassUtils.LIZ.storeInt(PreventBypassUtils.LIZIZ, 0);
                            } else {
                                PreventBypassUtils.LIZ.storeInt(PreventBypassUtils.LIZIZ, 1);
                            }
                        }
                    });
                    if (!z) {
                        return;
                    }
                } else if (PreventBypassUtils.LIZ.getInt(PreventBypassUtils.LIZIZ, 2) != 0) {
                    return;
                }
                if (!PreventBypassUtils.LJ.contains(PreventBypassUtils.LJFF)) {
                    String str = PreventBypassUtils.LJFF;
                    if ((StringsKt__StringsJVMKt.startsWith$default(str, "com.ss.android.ugc.aweme.local_test", false, 2, null) && !Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.local_test.impl.privacydialogpreventbypass.PreventDialogBypassTestActivity") && !Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.local_test.impl.privacydialogpreventbypass.PreventDialogBypassMultiProgressTestActivity")) || ComplianceServiceProvider.businessService().isGuestMode()) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("privacy_policy_dialog_repo", 1).getBoolean("disable_privacy_dialog", false);
                    String name2 = activity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!Intrinsics.areEqual(PreventBypassUtils.LJFF, "com.ss.android.ugc.aweme.main.MainActivity") && !C440180H7t.LIZJ()) {
                        PreventBypassUtils.LIZIZ(activity, PreventBypassUtils.LIZJ, name2, true);
                    } else {
                        PreventBypassUtils.LIZIZ(activity, PreventBypassUtils.LIZLLL, name2, true);
                    }
                }
            }
        };
        EventBusWrapper.register(preventBypassUtils);
        linkedHashSet.add("com.ss.android.ugc.aweme.main.MainActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.crossplatform.activity.CrossPlatformActivity");
        linkedHashSet.add("com.ss.android.ugc.customactivityoncrash_implement.ui.CustomErrorActivity");
        linkedHashSet.add("com.bytedance.ies.safemode.SmartProtected.fastboot.FastBootRedirectActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity");
        List<String> listAllDeeplinkActivityName = DeepLinkServiceImpl.LIZ().allDeeplinkActivityName();
        Intrinsics.checkNotNullExpressionValue(listAllDeeplinkActivityName, "allDeeplinkActivityName(...)");
        linkedHashSet.addAll(listAllDeeplinkActivityName);
        linkedHashSet.add("com.ss.android.ugc.aweme.cjpay.CJOuterPayRooterActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.cjpay.DyPayRooterActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.cjpay.NfcRooterActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.openshare.ShareToContactsActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.miniapp_impl.bdp.view.ShortcutProxyActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.o.ODemoActivity");
        linkedHashSet.add("com.bytedance.bpea.debug_tool.api_control.ApiControlDetailDialogActivity");
        linkedHashSet.add("com.bytedance.feedbackerlib.activity.LarkSSOLaunchTransitionActivity");
        linkedHashSet.add("com.ss.android.larksso.LarkSSOActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity");
        linkedHashSet.add("com.ss.android.ugc.aweme.local_test.impl.larksso.CrossPlatformActivityForLarkSso");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPreventBypassService.class, false);
        if (serviceFromMap != null) {
            iPreventBypassServiceLIZ = (IPreventBypassService) serviceFromMap;
        } else {
            iPreventBypassServiceLIZ = DefaultPreventBypassService.LIZ();
        }
        iPreventBypassServiceLIZ.addExemptClass(linkedHashSet);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfirmPrivacyDialog(C18QP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Object value = LJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Result.m1866constructorimpl(((ScheduledExecutorService) value).schedule(new Runnable() { // from class: X.0ifs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str = PreventBypassUtils.LIZJ;
                    Keva keva = PreventBypassUtils.LIZ;
                    String[] stringArray = keva.getStringArray(str, new String[]{"false"});
                    Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                    String str2 = PreventBypassUtils.LIZLLL;
                    String[] stringArray2 = keva.getStringArray(str2, new String[]{"false"});
                    Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
                    if (Intrinsics.areEqual(stringArray[0], "true") && stringArray.length == 13) {
                        PreventBypassUtils.LIZ(1, stringArray);
                        PreventBypassUtils.LIZIZ(null, str, "", false);
                    }
                    if (Intrinsics.areEqual(stringArray2[0], "true") && stringArray2.length == 13) {
                        PreventBypassUtils.LIZ(0, stringArray2);
                        PreventBypassUtils.LIZIZ(null, str2, "", false);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.pri31.pre114", "trmoe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EventBusWrapper.unregister(this);
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(LJIIIIZZ);
    }

    public static void LIZ(int i, String[] strArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, strArr[1]);
        jSONObject.put("experiment_type", Integer.parseInt(strArr[2]));
        jSONObject.put("process_type", i);
        jSONObject.put("activity_stack", strArr[3]);
        jSONObject.put("component", strArr[4]);
        jSONObject.put("action", strArr[5]);
        jSONObject.put("category", strArr[6]);
        jSONObject.put("data", strArr[7]);
        jSONObject.put("type", strArr[8]);
        jSONObject.put("extras", strArr[9]);
        jSONObject.put("flags", strArr[10]);
        jSONObject.put("process_name", strArr[11]);
        jSONObject.put("activity_stack_v2", strArr[12]);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("policy_dialog_supplement_show", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.PreventBypassUtils", "com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass.PreventBypassUtils", "monitorShowEvent", "([Ljava/lang/String;I)V", "0");
    }

    public static void LIZIZ(Activity activity, String str, String str2, boolean z) {
        String str3;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        String strValueOf5;
        String strValueOf6;
        String strValueOf7;
        String strRelease;
        Intent intent;
        String strRelease2 = "";
        if (!z) {
            str3 = "";
            strValueOf = "";
            strValueOf2 = "";
            strValueOf3 = "";
            strValueOf4 = "";
            strValueOf5 = "";
            strValueOf6 = "";
            strValueOf7 = "";
        } else {
            Activity[] activityStack = ActivityStack.getActivityStack();
            if (activityStack == null) {
                strRelease = "";
            } else {
                strRelease = "";
                for (Activity activity2 : activityStack) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(activity2.getClass().getName());
                    sb.append(',');
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            if (activity == null || (intent = activity.getIntent()) == null) {
                strValueOf5 = "";
                strValueOf = "";
                strValueOf2 = "";
                strValueOf3 = "";
                strValueOf4 = "";
                strValueOf6 = "";
            } else {
                strValueOf = String.valueOf(intent.getExtras());
                strValueOf3 = String.valueOf(intent.getComponent());
                strValueOf4 = String.valueOf(intent.getAction());
                Set<String> categories = intent.getCategories();
                if (categories != null) {
                    for (String str4 : categories) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease2);
                        sb2.append(str4);
                        sb2.append(',');
                        strRelease2 = StringBuilderCache.release(sb2);
                    }
                }
                strValueOf2 = String.valueOf(intent.getData());
                strValueOf6 = String.valueOf(intent.getType());
                strValueOf5 = String.valueOf(intent.getFlags());
            }
            strValueOf7 = String.valueOf(C440180H7t.LIZIZ());
            str3 = strRelease2;
            strRelease2 = strRelease;
        }
        LIZ.storeStringArray(str, new String[]{String.valueOf(z), str2, String.valueOf(1), strRelease2, strValueOf3, strValueOf4, str3, strValueOf2, strValueOf6, strValueOf, strValueOf5, strValueOf7, LJII});
    }
}
