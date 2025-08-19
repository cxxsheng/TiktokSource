package com.ss.android.ugc.aweme.applet.publish;

import X.C0XNL;
import X.C1236304lq;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C545560LLb;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ixigua.utility.ImmersedStatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class XiguaPublishActivity extends AppCompatActivity {
    public static final /* synthetic */ int k = 0;
    public XiguaPublishFragment a;
    public VideoPublishEditModel b;
    public ImageView c;
    public DmtTextView d;
    public JSONObject e;
    public boolean f;
    public boolean g;
    public AppletXiguaPublishSaveInfo h;
    public ArrayList<MediaModel> i;
    public String j;

    public final VideoPublishEditModel getModel() {
        VideoPublishEditModel videoPublishEditModel = this.b;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!this.g) {
            W3();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void W3() {
        AppletPublishOutPageParams appletPublishOutPageParams = new AppletPublishOutPageParams("保存草稿", "不保存草稿");
        C1236304lq c1236304lq = AppletPublishOutPageDialog.Companion;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 2);
        ALambdaS849S0100000_18 aLambdaS849S0100000_182 = new ALambdaS849S0100000_18(this, 3);
        c1236304lq.getClass();
        C1236304lq.LIZ(supportFragmentManager, appletPublishOutPageParams, aLambdaS849S0100000_18, aLambdaS849S0100000_182);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app23.pu.XiguaPublishActivity", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.app23.pu.XiguaPublishActivity", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = XiguaPublishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d01a6);
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XiguaApplet | XiguaPublishActivity bundle : ");
        sb.append(getIntent().getExtras());
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        boolean z = false;
        this.g = getIntent().getBooleanExtra("extra_applet_publish", false);
        ImmersedStatusBarUtils.setStatusBarLightMode(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.white);
        immersionBarWith.init();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 9216);
        View viewFindViewById = findViewById(R.id.back_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.c = imageView;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewFindViewById2;
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.d = dmtTextView;
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("extra_applet_publish", Boolean.valueOf(this.g));
        ImageView imageView2 = null;
        if (this.g) {
            Serializable serializableExtra = getIntent().getSerializableExtra("extra_applet_modify_model");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.applet.publish.AppletEditInfo");
            bundle2.putSerializable("extra_applet_modify_model", serializableExtra);
            bundle2.putString("key_extra_string_info", getIntent().getStringExtra("key_extra_string_info"));
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleText");
                dmtTextView2 = null;
            }
            dmtTextView2.setText("修改视频");
            ImageView imageView3 = this.c;
            if (imageView3 != null) {
                imageView2 = imageView3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("backButton");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.applet.publish.XiguaPublishActivity$modifyView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, XiguaPublishActivity$modifyView$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(XiguaPublishActivity$modifyView$1 xiguaPublishActivity$modifyView$1, View view) {
                    String simpleName;
                    xiguaPublishActivity$modifyView$1.getClass();
                    XiguaPublishActivity xiguaPublishActivity = xiguaPublishActivity$modifyView$1.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AppletPublishChooseDialog(xiguaPublishActivity, "确定放弃编辑这段视频", "", "确定", new ALambdaS886S0100000_2(xiguaPublishActivity, 173)));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(xiguaPublishActivity$modifyView$1.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishActivity$modifyView$1", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishActivity$modifyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            ImageView imageView4 = this.c;
            if (imageView4 != null) {
                imageView2 = imageView4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("backButton");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 1450));
            if (getIntent().getIntExtra("fromDraft", 0) == 1) {
                z = true;
            }
            this.f = z;
            Serializable serializableExtra2 = getIntent().getSerializableExtra("args");
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) serializableExtra2;
            Intrinsics.checkNotNullParameter(videoPublishEditModel, "<set-?>");
            this.b = videoPublishEditModel;
            if (!this.f) {
                ArrayList<MediaModel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_choose_media_data");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = new ArrayList<>();
                }
                this.i = parcelableArrayListExtra;
                boolean z2 = getIntent().getParcelableExtra("key_short_video_context") instanceof ShortVideoContext;
                String stringExtra = getIntent().getStringExtra("key_extra_string_info");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                this.j = stringExtra;
                JSONObject jSONObject = new JSONObject(this.j);
                this.e = jSONObject;
                Intrinsics.checkNotNull(jSONObject);
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "incentive_user");
                JSONObject jSONObject2 = this.e;
                Intrinsics.checkNotNull(jSONObject2);
                boolean z3 = JSONObjectProtectorUtils.getBoolean(jSONObject2, "is_original");
                JSONObject jSONObject3 = this.e;
                Intrinsics.checkNotNull(jSONObject3);
                int i2 = JSONObjectProtectorUtils.getInt(jSONObject3, "is_exclusive");
                JSONObject jSONObject4 = this.e;
                Intrinsics.checkNotNull(jSONObject4);
                String string = JSONObjectProtectorUtils.getString(jSONObject4, "xigua_uid");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONObject jSONObject5 = this.e;
                Intrinsics.checkNotNull(jSONObject5);
                String string2 = JSONObjectProtectorUtils.getString(jSONObject5, "douyin_uid");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                this.h = new AppletXiguaPublishSaveInfo(i, z3, i2, string, string2, "", "", false, false, "", "", "", "", 0L, 0);
                getModel().appletXiguaPublishSaveInfo = this.h;
                String stringExtra2 = getIntent().getStringExtra("enter_from");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    EditReportModel editReportModel = getModel().getEditReportModel();
                    Intrinsics.checkNotNull(stringExtra2);
                    editReportModel.setEnterFrom(stringExtra2);
                }
                String stringExtra3 = getIntent().getStringExtra("tab_name");
                if (!TextUtils.isEmpty(stringExtra3)) {
                    getModel().tabName = stringExtra3;
                }
            }
            getModel().isFromAppletPublish = Boolean.TRUE;
            if (this.f) {
                getModel().setFromDraft(true);
            }
            bundle2.putSerializable("args", getModel());
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        supportFragmentManager.findFragmentById(R.id.hkp);
        if (this.a == null) {
            XiguaPublishFragment xiguaPublishFragment = new XiguaPublishFragment();
            this.a = xiguaPublishFragment;
            xiguaPublishFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            XiguaPublishFragment xiguaPublishFragment2 = this.a;
            Intrinsics.checkNotNull(xiguaPublishFragment2);
            fragmentTransactionBeginTransaction.add(R.id.hkp, xiguaPublishFragment2);
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XiguaPublishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
