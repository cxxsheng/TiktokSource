package com.ss.android.ugc.aweme.socialnotice.view.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1486205l3;
import X.C158Z;
import X.C159V;
import X.C1853500yDx;
import X.C19448610wD;
import X.C194973119s;
import X.C21633819en;
import X.InterfaceC20463314vU;
import X.InterfaceC2241121Cgt;
import Y.AObjectS327S0100000_38;
import Y.AObjectS516S0100000_38;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class NotificationDetailActivity extends AmeSSActivity implements InterfaceC20463314vU, QViewModelOwner {
    public static final /* synthetic */ int b = 0;
    public Fragment a;

    @Override // X.InterfaceC20463314vU
    public final Fragment getFragment() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1272600j71.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    public final void X3() {
        if (NotificationColorRingUtil.LJII) {
            NotificationColorRingUtil.LJII = false;
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this)) {
            return;
        }
        AwemePaasTargetUtilsKt.call(new AObjectS327S0100000_38(this, 28));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_chat_cell_page_disappear", new AObjectS516S0100000_38(this, 16), false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZ("im_chat_cell_page_appear", new AObjectS516S0100000_38(this, 16), false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.v.act.NotificationDetailActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_NotificationDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.soc.v.act.NotificationDetailActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_NotificationDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        if (C1853500yDx.LIZIZ.LJIIIIZZ()) {
            NotificationColorRingUtil.LJII = false;
            NotificationColorRingUtil.LJI.clear();
        }
        if (PlatformAbility.LIZIZ.getFamiliar().LJIIJJI()) {
            String stringExtra = getIntent().getStringExtra("enter_method");
            if (!TextUtils.isEmpty(stringExtra) && TextUtils.equals(stringExtra, "click_message_notification")) {
                overridePendingTransition(R.anim.__res_0x7f010487, R.anim.slide_out_left);
            }
        }
    }

    public static JSONObject Z3(NotificationDetailActivity notificationDetailActivity) throws JSONException {
        notificationDetailActivity.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chat_cell_type", "interactive_msg");
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.act.NotificationDetailActivity", "getJsEventParam", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.HUNTER, "getJsEventParam", e);
            return jSONObject;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        InterfaceC2241121Cgt interfaceC2241121CgtLIZIZ;
        Uri data;
        View viewFindViewById;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (PlatformAbility.LIZIZ.getFamiliar().LJIIJJI()) {
            String stringExtra = getIntent().getStringExtra("enter_method");
            if (!TextUtils.isEmpty(stringExtra) && TextUtils.equals(stringExtra, "click_message_notification")) {
                overridePendingTransition(R.anim.slide_in_right, R.anim.__res_0x7f010488);
            }
        }
        if (bundle != null) {
            CrashlyticsWrapper.log(4, "NotificationDetailActivity", "has savedInstanceState");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        if (IMProxy.get().getExperimentService().LLIIII()) {
            IMProxy.get().getNavBarService().LIZ(this);
        } else {
            C1486205l3.LIZ(this);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d04e0);
        if (IMProxy.get().getExperimentService().LLIIII() && (viewFindViewById = findViewById(R.id.sc9)) != null) {
            viewFindViewById.setBackgroundColor(IMProxy.get().getExperimentService().LLFZ());
        }
        Intent intent = getIntent();
        if (intent != null && (data = intent.getData()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(data.getHost());
            sb.append(data.getPath());
            if (TextUtils.equals("user/imfans", StringBuilderCache.release(sb))) {
                intent.putExtra("from_where", 0);
            }
        }
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        iPushParamsManagerLJI.LIZ(this);
        C21633819en.LIZIZ(this, iPushParamsManagerLJI);
        int intExtra = getIntent().getIntExtra("from_where", -1);
        if (intExtra <= 1000 && (interfaceC2241121CgtLIZIZ = C159V.LIZIZ()) != null) {
            interfaceC2241121CgtLIZIZ.LIZIZ("activity_create_stage");
        }
        if (!C194973119s.LIZ(getIntent())) {
            finish();
            return;
        }
        C19448610wD.LIZIZ = null;
        C19448610wD.LIZ = null;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("fragment_notice");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (fragmentFindFragmentByTag != null) {
            this.a = fragmentFindFragmentByTag;
        } else {
            if (intExtra > 1000) {
                this.a = C158Z.LIZIZ.LJIJI();
            } else {
                InteractiveNoticePageFragment interactiveNoticePageFragment = new InteractiveNoticePageFragment();
                this.a = interactiveNoticePageFragment;
                interactiveNoticePageFragment.setArguments(getIntent().getExtras());
            }
            fragmentTransactionBeginTransaction.replace(R.id.sc9, this.a, "fragment_notice");
        }
        fragmentTransactionBeginTransaction.show(this.a);
        fragmentTransactionBeginTransaction.commit();
        C158Z.LIZIZ.LJJI(System.currentTimeMillis() - jCurrentTimeMillis);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent Y3(final android.content.Context r2, final int r3, int r4, java.lang.String r5, android.content.Intent r6) {
        /*
            X.119p r0 = new X.119p
            r0.<init>()
            java.lang.Object r2 = com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r0)
            android.content.Intent r2 = (android.content.Intent) r2
            java.lang.String r0 = "unRead_message_count"
            r2.putExtra(r0, r4)
            if (r6 == 0) goto L1b
            android.os.Bundle r0 = r6.getExtras()
            if (r0 == 0) goto L1b
            r2.putExtras(r6)
        L1b:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L26
            java.lang.String r0 = "notice_name"
            r2.putExtra(r0, r5)
        L26:
            boolean r0 = com.ss.android.ugc.aweme.socialnotice.expriment.HighFansMultiTabsNoticePageExp.LIZ()
            if (r0 == 0) goto L48
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper.LIZ
            r0 = 1
            if (r3 == r0) goto L52
            r0 = 2
            if (r3 == r0) goto L4f
            r0 = 3
            if (r3 == r0) goto L4c
            r0 = 5
            if (r3 == r0) goto L49
            r0 = 6
            if (r3 == r0) goto L4c
            r0 = 8
            if (r3 == r0) goto L49
            java.lang.String r1 = "notice_default"
        L43:
            java.lang.String r0 = "land_type"
            r2.putExtra(r0, r1)
        L48:
            return r2
        L49:
            java.lang.String r1 = "notice_other"
            goto L43
        L4c:
            java.lang.String r1 = "notice_comment"
            goto L43
        L4f:
            java.lang.String r1 = "notice_at"
            goto L43
        L52:
            java.lang.String r1 = "notice_digg"
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity.Y3(android.content.Context, int, int, java.lang.String, android.content.Intent):android.content.Intent");
    }
}
