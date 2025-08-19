package com.ss.android.ugc.aweme.profile.ui;

import X.C0L4L;
import X.C108Q;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1507905oY;
import X.C192374107t;
import X.C500310Jcw;
import X.C527350KfS;
import X.C537320KvX;
import X.C539520Kz5;
import X.C539610KzE;
import X.C539620KzF;
import X.C539690KzM;
import X.C539720KzP;
import X.C748490THo;
import X.C819580Vyj;
import X.C819590Vyk;
import X.InterfaceC539680KzL;
import Y.ADListenerS703S0100000_12;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView;
import com.ss.android.ugc.aweme.profile.ui.widget.PublishStoryDialog;
import com.ss.android.ugc.aweme.profile.ui.widget.SwitchModeFrameLayout;
import com.ss.android.ugc.aweme.profile.viewmodel.SCENE;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class CropActivity extends AmeSSActivity implements InterfaceC539680KzL, C108Q {

    /* renamed from: J, reason: collision with root package name */
    public static final Mutex f11885J = MutexKt.Mutex$default(false, 1, null);
    public boolean A;
    public boolean B;
    public PublishStoryDialog C;
    public boolean G;
    public boolean H;
    public C527350KfS I;
    public SwitchModeFrameLayout b;
    public PinchImageView c;
    public PreviewBoxView d;
    public DmtTextView e;
    public DmtTextView f;
    public TextTitleBar g;
    public View h;
    public DmtStatusView i;
    public CheckBox j;
    public View k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public AvatarPresenter f11886m;
    public C819580Vyj n;
    public UserPresenter o;
    public AvatarStoryPublishClickPresenter p;
    public Bitmap q;
    public Bitmap r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f11887t;
    public LoadingDialog u;
    public int v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;
    public Map<Integer, View> a = new LinkedHashMap();
    public String D = "";
    public int E = -1;
    public String F = "profile_photo";

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String str) {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    public final String k4() {
        if (this.s) {
            return "video_edit_page";
        }
        return this.D;
    }

    public final boolean q4() {
        CheckBox checkBox = this.j;
        if (checkBox != null && checkBox.isChecked()) {
            return true;
        }
        return false;
    }

    public final Intent n4() {
        Intent intent = getIntent();
        Intent intent2 = new Intent();
        boolean booleanExtra = false;
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("is_open_with_router_callback", false);
        }
        intent2.putExtra("is_open_with_router_callback", booleanExtra);
        return intent2;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        LoadingDialog loadingDialog = this.u;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.u = null;
        PublishStoryDialog publishStoryDialog = this.C;
        if (publishStoryDialog != null) {
            publishStoryDialog.dismiss();
        }
        this.C = null;
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final boolean r4() {
        boolean z;
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("input_photo_secure_frame_path")) != null && stringExtra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final void c4() {
        LoadingDialog loadingDialog = this.u;
        if (loadingDialog != null) {
            Intrinsics.checkNotNull(loadingDialog);
            if (loadingDialog.isShowing()) {
                try {
                    LoadingDialog loadingDialog2 = this.u;
                    if (loadingDialog2 != null) {
                        loadingDialog2.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.cro9", "disloa", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void h4() {
        boolean z;
        Intent intentN4 = n4();
        if ((SettingsManager.getInstance().getBooleanValue("back_avatar_picker_from_avatar_edit_page", true) || this.z) && !this.B) {
            Intent intent = getIntent();
            if (intent != null && intent.getBooleanExtra("disable_restart_album", false)) {
                z = true;
            } else {
                z = false;
            }
            intentN4.putExtra("extra_restart_gallery", !z);
        }
        setResult(0, intentN4);
        finish();
    }

    public final HashMap<String, String> l4() {
        String str;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", k4());
        pairArr[1] = TuplesKt.to("enter_method", "click_head");
        if (q4()) {
            str = "checked";
        } else {
            str = "unchecked";
        }
        pairArr[2] = TuplesKt.to("to_status", str);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (this.G) {
            mapHashMapOf.put("publish_confirm", ProfileManager.VERSION);
        }
        return mapHashMapOf;
    }

    public final boolean o4() {
        if (C192374107t.LIZIZ(AccountProxyService.userService().getCurUser())) {
            if (Intrinsics.areEqual(this.D, "profile_edit") || Intrinsics.areEqual(this.D, "personal_homepage")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        boolean z;
        Intent intentN4 = n4();
        if (!this.A && ((SettingsManager.getInstance().getBooleanValue("back_avatar_picker_from_avatar_edit_page", true) || this.z) && !this.B)) {
            Intent intent = getIntent();
            if (intent != null && intent.getBooleanExtra("disable_restart_album", false)) {
                z = true;
            } else {
                z = false;
            }
            intentN4.putExtra("extra_restart_gallery", !z);
        }
        setResult(0, intentN4);
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.cro9", "com_ss_android_ugc_aweme_profile_ui_CropActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.cro9", "com_ss_android_ugc_aweme_profile_ui_CropActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> Z3() {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.CropActivity.Z3():kotlin.Pair");
    }

    public final void t4(String str) {
        RelationLog.i("ProfileCrop_Log", str);
    }

    public static EventMapBuilder X3(EventMapBuilder eventMapBuilder) {
        ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TOPIC, "modify_avatar");
        String enterFrom = socialCampaignManager.getEnterFrom(bundle);
        if (enterFrom != null && enterFrom.length() != 0) {
            eventMapBuilder.appendParam("event_type", enterFrom);
            return eventMapBuilder;
        }
        return eventMapBuilder;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void d4(String str) {
        String str2;
        C527350KfS c527350KfS;
        String str3;
        AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = this.p;
        if (avatarStoryPublishClickPresenter != null) {
            avatarStoryPublishClickPresenter.LIZJ = System.currentTimeMillis();
        }
        if (r4() && ((c527350KfS = this.I) == null || (str3 = c527350KfS.b) == null || str3.length() == 0)) {
            t4("secure frame not ready");
            t4("error, secure frame not ready before doUploadAvatar");
            return;
        }
        showLoading(getResources().getString(R.string.__res_0x7f116d1e));
        this.l = str;
        t4("start uploadAvatar file");
        C527350KfS c527350KfS2 = this.I;
        if (c527350KfS2 == null || (str2 = c527350KfS2.b) == null) {
            str2 = "";
        }
        C539620KzF c539620KzF = new C539620KzF(str, str2);
        AvatarPresenter avatarPresenter = this.f11886m;
        if (avatarPresenter != null) {
            avatarPresenter.uploadAvatar(c539620KzF);
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception exc) {
        t4("onAvatarUploadFailed");
        C819590Vyk.LJ(this, exc);
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(8);
        c4();
        if (this.s) {
            EventBusWrapper.post(new C748490THo(false, null, null, 6));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", k4());
        Y3(eventMapBuilderNewBuilder, new ALambdaS843S0100000_12(this, 288));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_profile_photo_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.CropActivity", "com.ss.android.ugc.aweme.profile.ui.CropActivity", "onAvatarUploadFailed", "(Ljava/lang/Exception;)V", "0");
    }

    public final void showLoading(String str) {
        LoadingDialog loadingDialog = this.u;
        if (loadingDialog == null) {
            LoadingDialog loadingDialogShow = LoadingDialog.show(this, str);
            this.u = loadingDialogShow;
            if (loadingDialogShow != null) {
                loadingDialogShow.setIndeterminate(false);
            }
            LoadingDialog loadingDialog2 = this.u;
            if (loadingDialog2 != null) {
                loadingDialog2.setBackground(getResources().getDrawable(R.drawable.__res_0x7f084f45));
            }
            LoadingDialog loadingDialog3 = this.u;
            if (loadingDialog3 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(loadingDialog3, new ADListenerS703S0100000_12(this, 1));
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(loadingDialog);
        if (!loadingDialog.isShowing()) {
            LoadingDialog loadingDialog4 = this.u;
            if (loadingDialog4 != null) {
                loadingDialog4.setMessage(str);
            }
            try {
                LoadingDialog loadingDialog5 = this.u;
                if (loadingDialog5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog5);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.cro9", "sloa", "java/lang/Exception", ProfileManager.VERSION);
            }
            LoadingDialog loadingDialog6 = this.u;
            if (loadingDialog6 == null) {
                return;
            }
            loadingDialog6.showLoading();
            return;
        }
        LoadingDialog loadingDialog7 = this.u;
        if (loadingDialog7 == null) {
            return;
        }
        loadingDialog7.setMessage(str);
    }

    @Subscribe
    public final void uploadAvatarAfterStoryPublished(C539610KzE event) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.isEmpty(event.LIZ)) {
            str = "video_edit_page";
        } else {
            str = event.LIZ;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (q4()) {
            str2 = "checked";
        } else {
            str2 = "unchecked";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_publish_confirm_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.CropActivity", "com.ss.android.ugc.aweme.profile.ui.CropActivity", "uploadAvatarAfterStoryPublished", "(Lcom/ss/android/ugc/aweme/profile/UploadAvatarEvent;)V", "0");
        String str3 = this.l;
        if (str3 != null) {
            if (o4()) {
                C1507905oY c1507905oY = EnterpriseSupplementaryFragment.Companion;
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                int value = SCENE.AVATAR.getValue();
                ALambdaS188S1100000_12 aLambdaS188S1100000_12 = new ALambdaS188S1100000_12(this, str3, 10);
                c1507905oY.getClass();
                C1507905oY.LIZ(supportFragmentManager, value, aLambdaS188S1100000_12);
            } else {
                d4(str3);
            }
            this.s = true;
        }
    }

    public final void v4(String str) {
        AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = this.p;
        if (avatarStoryPublishClickPresenter != null) {
            ((Keva) avatarStoryPublishClickPresenter.LIZIZ.getValue()).storeBoolean("profile_keva_key_avatar_story_checkbox", q4());
        }
        if (this.z && q4() && this.r != null && !this.y) {
            w4(str, true);
            return;
        }
        if (o4()) {
            C1507905oY c1507905oY = EnterpriseSupplementaryFragment.Companion;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            int value = SCENE.AVATAR.getValue();
            ALambdaS188S1100000_12 aLambdaS188S1100000_12 = new ALambdaS188S1100000_12(this, str, 9);
            c1507905oY.getClass();
            C1507905oY.LIZ(supportFragmentManager, value, aLambdaS188S1100000_12);
            return;
        }
        w4(str, false);
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
        String str;
        AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = this.p;
        if (avatarStoryPublishClickPresenter != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            avatarStoryPublishClickPresenter.LIZLLL = jCurrentTimeMillis;
            AvatarStoryPublishClickPresenter.LIZ(jCurrentTimeMillis - avatarStoryPublishClickPresenter.LIZJ, "profile_info_loading_duration");
        }
        if (z) {
            DmtStatusView dmtStatusView = this.i;
            final String str2 = null;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.setVisibility(8);
            if (this.s) {
                C819580Vyj c819580Vyj = this.n;
                if (c819580Vyj != null) {
                    str = c819580Vyj.LJI;
                } else {
                    str = null;
                }
                EventBusWrapper.post(new C748490THo(true, str, null, 4));
                return;
            }
            if (!this.z) {
                return;
            }
            CheckBox checkBox = this.j;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCheckBox");
                checkBox = null;
            }
            if (!checkBox.isChecked() || this.r == null) {
                return;
            }
            final boolean booleanExtra = getIntent().getBooleanExtra("extra_is_from_camera", false);
            final AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter2 = this.p;
            if (avatarStoryPublishClickPresenter2 != null) {
                C819580Vyj c819580Vyj2 = this.n;
                if (c819580Vyj2 != null) {
                    str2 = c819580Vyj2.LJI;
                }
                final Bitmap originAvatar = this.r;
                Intrinsics.checkNotNull(originAvatar);
                ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
                Bundle bundle = new Bundle();
                bundle.putString(MiPushMessage.KEY_TOPIC, "modify_avatar");
                final boolean z2 = !socialCampaignManager.isTaskActive(bundle);
                Intrinsics.checkNotNullParameter(originAvatar, "originAvatar");
                showLoading(getString(R.string.__res_0x7f11083c));
                final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null) {
                    iExternalService.asyncService(avatarStoryPublishClickPresenter2.LIZ, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter$onConfirmClicked$1$1
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            Intrinsics.checkNotNullParameter(service, "service");
                            IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                            CropActivity cropActivity = this;
                            String str3 = str2;
                            boolean z3 = booleanExtra;
                            Bitmap bitmap = originAvatar;
                            AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter3 = avatarStoryPublishClickPresenter2;
                            C500310Jcw.LIZ(bitmap, cropActivity, str3, z3, true, new ALambdaS44S1300000_12(iVideoComposerServiceVideoComposerService, cropActivity, str3, avatarStoryPublishClickPresenter3, 9), avatarStoryPublishClickPresenter3.LIZ, z2, false);
                        }
                    });
                }
            }
            C539690KzM.LIZ(4, false);
            UserProfileTaskManager.LJI();
        }
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        String secureFrameUri;
        String secureFrameUri2;
        StringBuilder sb = new StringBuilder("onAvatarUploadSuccess avatarUri:");
        sb.append(avatarUri);
        sb.append(", secureFrameUri:");
        Map<String, String> mapLIZ = null;
        if (avatarUri != null) {
            secureFrameUri = avatarUri.getSecureFrameUri();
        } else {
            secureFrameUri = null;
        }
        sb.append(secureFrameUri);
        t4(sb.toString());
        if (r4() && (avatarUri == null || (secureFrameUri2 = avatarUri.getSecureFrameUri()) == null || secureFrameUri2.length() == 0)) {
            t4("secureFrameUri empty");
            TimonTransmit.android_app_Activity_runOnUiThread(this, new Runnable() { // from class: X.0KzC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToast.showToast(this.a, R.string.__res_0x7f112c1b, (Drawable) null);
                }
            });
            return;
        }
        C819580Vyj c819580Vyj = this.n;
        if (c819580Vyj != null) {
            c819580Vyj.LIZIZ(avatarUri);
        }
        UserPresenter userPresenter = this.o;
        if (userPresenter != null) {
            C819580Vyj c819580Vyj2 = this.n;
            if (c819580Vyj2 != null) {
                mapLIZ = c819580Vyj2.LIZ();
            }
            userPresenter.updateUserInfo(mapLIZ);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", k4());
        Y3(eventMapBuilderNewBuilder, new ALambdaS843S0100000_12(this, 289));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("upload_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.CropActivity", "com.ss.android.ugc.aweme.profile.ui.CropActivity", "onAvatarUploadSuccess", "(Lcom/ss/android/ugc/aweme/profile/model/AvatarUri;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a4(kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.CropActivity.a4(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03ac  */
    /* JADX WARN: Type inference failed for: r0v112, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v114, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v142, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v155 */
    /* JADX WARN: Type inference failed for: r0v209 */
    /* JADX WARN: Type inference failed for: r1v48, types: [com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView] */
    /* JADX WARN: Type inference failed for: r1v50, types: [androidx.appcompat.widget.AppCompatImageView] */
    /* JADX WARN: Type inference failed for: r1v54, types: [com.ss.android.ugc.aweme.profile.ui.widget.SwitchModeFrameLayout] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.view.View, android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.util.Size] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 1499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.CropActivity.onCreate(android.os.Bundle):void");
    }

    public static EventMapBuilder Y3(EventMapBuilder eventMapBuilder, Function0 function0) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            eventMapBuilder.appendParam("publish_confirm", 1);
        }
        return eventMapBuilder;
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        String str2;
        c4();
        if (this.s) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            EventBusWrapper.post(new C748490THo(false, null, str2, 2));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNegativeToast(this, str).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CropActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        C819590Vyk.LJ(this, exc);
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtStatusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(8);
        c4();
        if (this.s) {
            EventBusWrapper.post(new C748490THo(false, null, null, 6));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", k4());
        X3(eventMapBuilderNewBuilder);
        C0L4L.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_photo_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.CropActivity", "com.ss.android.ugc.aweme.profile.ui.CropActivity", "onUserUpdateFailed", "(Ljava/lang/Exception;I)V", "0");
    }

    public final void w4(String str, boolean z) {
        String str2;
        String str3;
        Intent intentN4 = n4();
        intentN4.setData(Uri.fromFile(new File(str)));
        intentN4.putExtra("enter_from", k4());
        intentN4.putExtra("publish_confirm", this.G);
        if (r4()) {
            C527350KfS c527350KfS = this.I;
            if (c527350KfS != null && (str2 = c527350KfS.b) != null && str2.length() != 0) {
                C527350KfS c527350KfS2 = this.I;
                if (c527350KfS2 == null || (str3 = c527350KfS2.b) == null) {
                    str3 = "";
                }
                intentN4.putExtra("output_photo_secure_frame_path", str3);
            } else {
                return;
            }
        }
        setResult(-1, intentN4);
        if (z) {
            Uri data = intentN4.getData();
            HashMap<String, String> extraMob = l4();
            String str4 = this.F;
            ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
            Bundle bundle = new Bundle();
            bundle.putString(MiPushMessage.KEY_TOPIC, "modify_avatar");
            boolean z2 = !socialCampaignManager.isTaskActive(bundle);
            Intrinsics.checkNotNullParameter(extraMob, "extraMob");
            if (data != null && !C539520Kz5.LIZJ) {
                C539520Kz5.LIZJ = true;
                C539520Kz5.LJ = z2;
                C539520Kz5.LIZLLL = extraMob;
                if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                    C539520Kz5.LJFF = str4;
                }
                String path = data.getPath();
                if (path != null) {
                    C539520Kz5.LIZIZ = new File(path);
                }
            }
        } else {
            HashMap<String, String> extraMob2 = l4();
            Intrinsics.checkNotNullParameter(extraMob2, "extraMob");
            C539520Kz5.LIZLLL = extraMob2;
        }
        finish();
    }

    public final Pair<Bitmap, Integer> j4(PinchImageView pinchImageView, Bitmap bitmap) {
        boolean z;
        RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
        HashMap map = new HashMap();
        if (this.f11887t == null) {
            map.put("msg", "getCropBitmap mWindowRect is null");
            C537320KvX.LIZJ(1, map);
            CrashlyticsWrapper.log(4, FunctoolsKt.LIZIZ(this), "getCropBitmap mWindowRect is null");
        }
        if (this.f11887t == null) {
            return new Pair<>(bitmap, Integer.valueOf(R.string.__res_0x7f112c1b));
        }
        float width = bitmap.getWidth() / rectFLJIIIIZZ.width();
        float height = bitmap.getHeight() / rectFLJIIIIZZ.height();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((r3.left - rectFLJIIIIZZ.left) * width), 0);
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) ((r3.top - rectFLJIIIIZZ.top) * height), 0);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (r3.width() * width), bitmap.getWidth() - iCoerceAtLeast);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost((int) (r3.height() * height), bitmap.getHeight() - iCoerceAtLeast2);
        if (iCoerceAtMost >= this.v && iCoerceAtMost2 >= this.w) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtMost, iCoerceAtMost2);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            int iCoerceAtMost3 = RangesKt___RangesKt.coerceAtMost(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmap.getWidth() - iCoerceAtLeast);
            int iCoerceAtMost4 = RangesKt___RangesKt.coerceAtMost(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), bitmap.getHeight() - iCoerceAtLeast2);
            int i = 0;
            loop0: while (true) {
                if (i < iCoerceAtMost3) {
                    for (int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtMost4 - 10, 0); iCoerceAtLeast3 < iCoerceAtMost4; iCoerceAtLeast3++) {
                        try {
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.cro9", "chimcon30", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                        } catch (IllegalStateException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.cro9", "chimcon30", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e2);
                        }
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, iCoerceAtLeast + i, iCoerceAtLeast2 + iCoerceAtLeast3) != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i, iCoerceAtLeast3)) {
                            z = false;
                            break loop0;
                        }
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("crop is successful ");
                sb.append(width);
                sb.append(' ');
                sb.append(height);
                sb.append(' ');
                sb.append(iCoerceAtLeast);
                sb.append(' ');
                sb.append(iCoerceAtLeast2);
                sb.append(' ');
                sb.append(iCoerceAtMost);
                sb.append(' ');
                sb.append(iCoerceAtMost2);
                t4(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("crop setting : ");
                sb2.append(width);
                sb2.append(' ');
                sb2.append(height);
                sb2.append(' ');
                sb2.append(iCoerceAtLeast);
                sb2.append(' ');
                sb2.append(iCoerceAtLeast2);
                sb2.append(' ');
                sb2.append(iCoerceAtMost);
                sb2.append(' ');
                sb2.append(iCoerceAtMost2);
                sb2.append(", image is not consistence");
                map.put("msg", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(iCoerceAtLeast);
                sb3.append(' ');
                sb3.append(iCoerceAtLeast2);
                sb3.append(' ');
                sb3.append(iCoerceAtMost);
                sb3.append(' ');
                sb3.append(iCoerceAtMost2);
                sb3.append(' ');
                sb3.append(bitmap.getWidth());
                sb3.append(' ');
                sb3.append(bitmap.getHeight());
                sb3.append(' ');
                sb3.append(bitmap.getConfig());
                map.put("origin_image_info", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
                sb4.append(' ');
                sb4.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                sb4.append(' ');
                sb4.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig());
                map.put("cropped_image_info", StringBuilderCache.release(sb4));
                C537320KvX.LIZJ(1, map);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(iCoerceAtLeast);
                sb5.append(' ');
                sb5.append(iCoerceAtLeast2);
                sb5.append(' ');
                sb5.append(iCoerceAtMost);
                sb5.append(' ');
                sb5.append(iCoerceAtMost2);
                sb5.append(' ');
                sb5.append(bitmap.getWidth());
                sb5.append(' ');
                sb5.append(bitmap.getHeight());
                sb5.append(' ');
                sb5.append(bitmap.getConfig());
                t4(StringBuilderCache.release(sb5));
            }
            return new Pair<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f112c1b));
        }
        return new Pair<>(null, Integer.valueOf(R.string.__res_0x7f116727));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r7, int r8, android.content.Intent r9) {
        /*
            r6 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r5 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r6, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L15
            java.lang.String r0 = "CropActivity"
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L15:
            super.onActivityResult(r7, r8, r9)
            r4 = 1
            r3 = 0
            r2 = -1
            if (r8 != r2) goto L3b
            if (r9 == 0) goto L58
            java.lang.String r0 = "extra_need_finish_from_video_edit"
            boolean r0 = r9.getBooleanExtra(r0, r3)
            if (r0 != r4) goto L3f
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r0 = "extra_need_finish"
            r1.putExtra(r0, r4)
            r6.setResult(r2, r1)
            r6.finish()
        L37:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r5)
            return
        L3b:
            if (r8 != r2) goto L58
            if (r9 == 0) goto L58
        L3f:
            java.lang.String r0 = "need_finish_from_avatar_story_preview"
            boolean r0 = r9.getBooleanExtra(r0, r3)
            if (r0 != r4) goto L58
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r0 = "extra_need_try_finish_social_campaign_modify_avatar_task"
            r1.putExtra(r0, r4)
            r6.setResult(r3, r1)
            r6.finish()
            goto L37
        L58:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = X.C192374107t.LIZIZ(r0)
            if (r0 == 0) goto L37
            androidx.fragment.app.FragmentManager r1 = r6.getSupportFragmentManager()
            java.lang.String r0 = "EnterpriseSupplementaryFragment"
            androidx.fragment.app.Fragment r0 = r1.findFragmentByTag(r0)
            if (r0 == 0) goto L37
            r0.onActivityResult(r7, r8, r9)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.CropActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        if (user != null) {
            user.getAvatarMedium();
        }
        this.A = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", k4());
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
        eventMapBuilderNewBuilder.appendParam("to_status", "publish");
        boolean z2 = false;
        boolean booleanExtra = getIntent().getBooleanExtra("extra_is_from_camera", false);
        C527350KfS c527350KfS = this.I;
        if (c527350KfS != null) {
            z2 = c527350KfS.c;
        }
        eventMapBuilderNewBuilder.appendParam(C539720KzP.LIZ(z2, booleanExtra));
        X3(eventMapBuilderNewBuilder);
        C0L4L.LIZ(eventMapBuilderNewBuilder);
        if (this.G) {
            eventMapBuilderNewBuilder.appendParam("publish_confirm", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.CropActivity", "com.ss.android.ugc.aweme.profile.ui.CropActivity", "onUserInfoReviewResult", "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;ZI)V", "0");
    }
}
