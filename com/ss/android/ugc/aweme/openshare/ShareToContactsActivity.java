package com.ss.android.ugc.aweme.openshare;

import X.C0LFS;
import X.C0LHN;
import X.C0LHO;
import X.C0LHS;
import X.C0LHT;
import X.C0LHX;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C535900KtF;
import X.C544140LFp;
import X.C544810LIe;
import X.C545680LLn;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareDspMusicHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHtmlHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareImageHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareMicroAppHandler;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareCheck;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareToContactsActivity extends FragmentActivity {
    public static final C0LHT Companion = new Object() { // from class: X.0LHT
    };
    public Long launchTime;
    public boolean mDialogShown;
    public Dialog privacyPolicyDialog;
    public C0LHN request;

    public boolean com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final String getCallPackage() {
        String strLIZ = C545680LLn.LIZ(this);
        if (strLIZ != null && strLIZ.length() != 0 && C545680LLn.LIZJ(this, strLIZ)) {
            return strLIZ;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (strLIZ == null) {
            strLIZ = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("openplatform_package_name", strLIZ);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_call_package", getIntent().getStringExtra("_bytedance_params_type_caller_package"));
        eventJsonBuilderNewBuilder.addValuePair("client_key", getIntent().getStringExtra("_bytedance_params_client_key"));
        TerminalMonitor.monitorStatusRate("openplatform_get_package", 1, eventJsonBuilderNewBuilder.build());
        return null;
    }

    public final void initData() {
        long j;
        String str;
        IMShareHandler iMShareHtmlHandler;
        C0LFS c0lfs;
        String str2;
        C0LFS c0lfs2;
        C535900KtF.LJ("IM_ShareToContactsActivity", "initData");
        Bundle extras = getIntent().getExtras();
        this.request = new C0LHN(getIntent().getExtras());
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0LHN c0lhn = this.request;
        C0LHN c0lhn2 = null;
        if (c0lhn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            c0lhn = null;
        }
        if (c0lhn.LJI > 0) {
            C0LHN c0lhn3 = this.request;
            if (c0lhn3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                c0lhn3 = null;
            }
            j = c0lhn3.LJI;
        } else {
            j = jCurrentTimeMillis;
        }
        C0LHN c0lhn4 = this.request;
        if (c0lhn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            c0lhn4 = null;
        }
        String str3 = c0lhn4.LIZIZ;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        C0LHN c0lhn5 = this.request;
        if (c0lhn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            c0lhn5 = null;
        }
        String callerVersion = c0lhn5.getCallerVersion();
        if (callerVersion == null) {
            callerVersion = "";
        }
        if (C0LHO.LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C0LHO.LIZLLL(jCurrentTimeMillis2, str3, "share_to_im", callerVersion, str);
        C0LHN c0lhn6 = this.request;
        if (c0lhn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            c0lhn6 = null;
        }
        new ShareCallbackMob(c0lhn6, j, jCurrentTimeMillis, C0LHO.LIZ()).LIZLLL(ShareCallbackMob.TerminalPage.IM);
        String callPackage = getCallPackage();
        if (callPackage != null) {
            C0LHN c0lhn7 = this.request;
            if (c0lhn7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                c0lhn7 = null;
            }
            c0lhn7.callerPackage = callPackage;
        }
        C0LHN c0lhn8 = this.request;
        if (c0lhn8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            c0lhn8 = null;
        }
        C0LHS c0lhs = new C0LHS(c0lhn8, jCurrentTimeMillis, j, C0LHO.LIZ());
        if (extras == null) {
            c0lhs.LIZ(this, 20001, "Unknown", 0, null);
            finish();
            return;
        }
        C0LHN request = this.request;
        if (request == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            request = null;
        }
        ALambdaS588S0200000_12 aLambdaS588S0200000_12 = new ALambdaS588S0200000_12(c0lhs, this, 19);
        ALambdaS588S0200000_12 aLambdaS588S0200000_122 = new ALambdaS588S0200000_12(c0lhs, this, 20);
        Intrinsics.checkNotNullParameter(request, "request");
        C544140LFp c544140LFp = request.LIZ;
        if (c544140LFp != null && (c0lfs2 = c544140LFp.LIZ) != null && c0lfs2.type() == 10) {
            iMShareHtmlHandler = new IMShareDspMusicHandler(j, jCurrentTimeMillis, request, extras, aLambdaS588S0200000_12, aLambdaS588S0200000_122);
        } else {
            C544140LFp c544140LFp2 = request.LIZ;
            if (c544140LFp2 != null && (c0lfs = c544140LFp2.LIZ) != null && c0lfs.type() == 9) {
                iMShareHtmlHandler = new IMShareMicroAppHandler(j, jCurrentTimeMillis, request, extras, aLambdaS588S0200000_12, aLambdaS588S0200000_122);
            } else if (request.LJ != null) {
                C0LHX joinGroupObject = request.LJ;
                Intrinsics.checkNotNullExpressionValue(joinGroupObject, "joinGroupObject");
                iMShareHtmlHandler = new IMShareJoinGroupHandler(j, jCurrentTimeMillis, joinGroupObject, request, extras, aLambdaS588S0200000_12, aLambdaS588S0200000_122);
            } else if (request.LIZLLL != null) {
                iMShareHtmlHandler = new IMShareInviteCardHandler(j, jCurrentTimeMillis, request, extras, aLambdaS588S0200000_12, aLambdaS588S0200000_122);
            } else if (extras.getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH") != null) {
                iMShareHtmlHandler = new IMShareImageHandler(j, jCurrentTimeMillis, request, extras, aLambdaS588S0200000_12, aLambdaS588S0200000_122);
            } else if (request.LIZJ != null) {
                C544810LIe htmlObject = request.LIZJ;
                Intrinsics.checkNotNullExpressionValue(htmlObject, "htmlObject");
                iMShareHtmlHandler = new IMShareHtmlHandler(j, jCurrentTimeMillis, htmlObject, request, extras, aLambdaS588S0200000_12, aLambdaS588S0200000_122);
            } else {
                iMShareHtmlHandler = null;
            }
        }
        List<String> list = Utils.LIZ;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (iMShareHtmlHandler == null) {
            str2 = "other";
        } else if (iMShareHtmlHandler instanceof IMShareJoinGroupHandler) {
            str2 = "groupchat";
        } else {
            str2 = "share";
        }
        C0LHN c0lhn9 = this.request;
        if (c0lhn9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            c0lhn9 = null;
        }
        String str5 = c0lhn9.LIZIZ;
        if (str5 != null) {
            str4 = str5;
        }
        Utils.LIZ(intent, str2, str4);
        C0LHN c0lhn10 = this.request;
        if (c0lhn10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
        } else {
            c0lhn2 = c0lhn10;
        }
        Utils.LJIIJJI(this, c0lhn2.LIZIZ, "aweme://open_platform/contact", "click_open_contact");
        if (iMShareHtmlHandler == null) {
            c0lhs.LIZ(this, 20002, "Params parsing error, media resource type difference you pass", 0, null);
            finish();
        } else {
            c0lhs.LJ = iMShareHtmlHandler;
            EventBusWrapper.register(c0lhs);
            iMShareHtmlHandler.LJIIL(this);
        }
    }

    public static void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(ShareToContactsActivity shareToContactsActivity) {
        com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(shareToContactsActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(shareToContactsActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.openshare.ShareToContactsActivity", "com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(ShareToContactsActivity shareToContactsActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(shareToContactsActivity);
        shareToContactsActivity.com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(ShareToContactsActivity shareToContactsActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(shareToContactsActivity);
        shareToContactsActivity.com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(ShareToContactsActivity shareToContactsActivity) {
        shareToContactsActivity.com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(shareToContactsActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.openshare.ShareToContactsActivity", "com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onCreate$___twin___(Bundle bundle) {
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle);
            PreinstallUtils.LIZJ(this);
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        super.onCreate(bundle);
        C535900KtF.LJ("IM_ShareToContactsActivity", "onCreate");
        List<String> list = ShareCheck.LIZ;
        this.privacyPolicyDialog = ShareCheck.LIZ(this, this.privacyPolicyDialog, new ALambdaS843S0100000_12(this, 274));
    }

    public static void com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(ShareToContactsActivity shareToContactsActivity, Bundle bundle) {
        String name = shareToContactsActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(shareToContactsActivity.getSupportFragmentManager());
        }
        shareToContactsActivity.com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_ss_android_ugc_aweme_openshare_ShareToContactsActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(ShareToContactsActivity shareToContactsActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), shareToContactsActivity.getClass().getName(), null);
        }
        return shareToContactsActivity.com_ss_android_ugc_aweme_openshare_ShareToContactsActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
