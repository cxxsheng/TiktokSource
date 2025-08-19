package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C02D8;
import X.C0T54;
import X.C0TRM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C677710QbO;
import X.C702560RaN;
import X.C702680RaZ;
import X.C704590Rde;
import X.C722060SDx;
import X.C749730TMi;
import X.InterfaceC720580S8f;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.ugc.aweme.creative.CreationModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class LivePublishActivity extends AppCompatActivity implements InterfaceC720580S8f {
    public TextView a;
    public TextView b;
    public LivePublishFragment c;
    public VideoPublishEditModel d;
    public boolean e;
    public String f = "";
    public boolean g;

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.g;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        W3();
    }

    @Override // android.app.Activity
    public final void finish() {
        this.g = false;
        super.finish();
        overridePendingTransition(0, R.anim.bottom_out);
    }

    public final VideoPublishEditModel getModel() {
        VideoPublishEditModel videoPublishEditModel = this.d;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.g = false;
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        LivePublishFragment livePublishFragment = this.c;
        if (livePublishFragment != null) {
            Intrinsics.checkNotNull(livePublishFragment);
            if (livePublishFragment.vV() != null && livePublishFragment.vV().isPoiOrderRate()) {
                TextView textView = this.b;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                    textView = null;
                }
                textView.setText(R.string.__res_0x7f116a79);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.LivePublishActivity", "com_ss_android_ugc_aweme_shortvideo_ui_LivePublishActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.LivePublishActivity", "com_ss_android_ugc_aweme_shortvideo_ui_LivePublishActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("type", "live");
        jSONObject.put("status", "close");
        jSONObject.put("live_id", this.f);
        IAVPublishService.onLivePublishCallback livePublishCallback = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getLivePublishCallback();
        if (livePublishCallback != null) {
            livePublishCallback.onLivePublishCallback(jSONObject);
        }
        finish();
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.g = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        CreationModel creationModel;
        Integer creationMode;
        String name = LivePublishActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.g = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d019d);
        View viewFindViewById = findViewById(R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.a = textView;
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id.b5b), "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        Intrinsics.checkNotNullParameter(textView2, "<set-?>");
        this.b = textView2;
        this.e = getIntent().getBooleanExtra("enter_record_from_other_platform", false);
        getIntent().getIntExtra("draft_to_edit_from", 0);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        this.d = new VideoPublishEditModel();
        getModel().setEditContextModel(C702560RaN.LIZIZ(intent));
        if (TextUtils.isEmpty(getModel().getEditContextModel().getCreationId())) {
            getModel().getEditContextModel().setCreationId(UUID.randomUUID().toString());
        }
        getModel().setEditReportModel(C702680RaZ.LIZIZ(intent));
        if (TextUtils.isEmpty(getModel().getEditReportModel().getShootWay())) {
            getModel().getEditReportModel().setShootWay("live_replay");
        }
        VideoPublishEditModel model = getModel();
        EditImportModel editImportModel = new EditImportModel();
        editImportModel.setFastImport(true);
        editImportModel.setFastImportForLog(true);
        editImportModel.setFastImportResolution(C02D8.LIZ());
        editImportModel.setVideoCount(1);
        editImportModel.setFromCut(true);
        model.setEditImportModel(editImportModel);
        Workspace workspaceLIZ = C749730TMi.LIZ(getModel());
        getModel().mOutputFile = workspaceLIZ.NR().getPath();
        getModel().mEncodedAudioOutputFile = workspaceLIZ.KR().getPath();
        getModel().mParallelUploadOutputFile = workspaceLIZ.Qn().getPath();
        getModel().voiceVolume = 0.5f;
        getModel().getEditContextModel().setShootMode(-1);
        EditDuetModel editDuetModel = getModel().getEditDuetModel();
        TextView textView3 = null;
        if (editDuetModel != null) {
            editDuetModel.setDuetItemId(null);
        }
        getModel().setNewVersion(3);
        getModel().generateVideoCoverPath(getModel().getEditContextModel().getCreationId());
        TextView textView4 = this.a;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBack");
            textView4 = null;
        }
        textView4.setText("    ");
        TextView textView5 = this.a;
        if (textView5 != null) {
            textView3 = textView5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mBack");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJW
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) throws JSONException {
                Intrinsics.checkNotNullParameter(v, "v");
                CreativeMonitorExperiment.LJ("back_to_edit");
                C2268221DjV.LIZ().getPoiService().LIZIZ();
                this.d.W3();
            }
        });
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("args", getModel());
        bundle2.putInt("music_rec_type", getIntent().getIntExtra("music_rec_type", -1));
        bundle2.putInt("extra_stick_point_type", getModel().getEditImportModel().getClipSourceType());
        bundle2.putBoolean("enter_record_from_other_platform", this.e);
        bundle2.putBoolean("edit_publish_session_end_together", getIntent().getBooleanExtra("edit_publish_session_end_together", false));
        String stringExtra = getIntent().getStringExtra("live_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f = stringExtra;
        bundle2.putString("live_id", stringExtra);
        bundle2.putString("video_thum_url", getIntent().getStringExtra("video_thum_url"));
        bundle2.putString(MiPushMessage.KEY_TITLE, getIntent().getStringExtra(MiPushMessage.KEY_TITLE));
        bundle2.putLong("duration", getIntent().getLongExtra("duration", 0L));
        bundle2.putString("fragment_id", getIntent().getStringExtra("fragment_id"));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        LivePublishFragment livePublishFragment = (LivePublishFragment) supportFragmentManager.findFragmentById(R.id.hkp);
        this.c = livePublishFragment;
        if (livePublishFragment == null) {
            LivePublishFragment livePublishFragment2 = new LivePublishFragment();
            this.c = livePublishFragment2;
            Intrinsics.checkNotNull(livePublishFragment2);
            livePublishFragment2.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            LivePublishFragment livePublishFragment3 = this.c;
            Intrinsics.checkNotNull(livePublishFragment3);
            fragmentTransactionBeginTransaction.add(R.id.hkp, livePublishFragment3);
            fragmentTransactionBeginTransaction.commit();
        }
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", getModel().plusIconType);
        eventMapBuilderNewBuilder.appendParam("creation_id", getModel().getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", getModel().getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", getModel().getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("filter_list", VideoPublishEditModelExtKt.LJJIJIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("filter_id_list", VideoPublishEditModelExtKt.LJJIJIIJIL(getModel()));
        Object obj = "0";
        if (!C704590Rde.LIZIZ()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_hardcode", str);
        eventMapBuilderNewBuilder.appendParam("bite_rate", String.valueOf(C704590Rde.LJIIIIZZ()));
        eventMapBuilderNewBuilder.appendParam("video_quality", C704590Rde.LJIIIZ());
        if (getModel().autoEnhanceOn) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("improve_status", str2);
        if (getModel().autoEnhanceType == 1) {
            str3 = "light";
        } else {
            str3 = "hdr";
        }
        eventMapBuilderNewBuilder.appendParam("improve_method", str3);
        eventMapBuilderNewBuilder.appendParam("is_subtitled", getModel().hasSubtitle() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("infosticker_from", getModel().getInfoStickerFrom());
        eventMapBuilderNewBuilder.appendParam("video_cnt", 0);
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(getModel()));
        eventMapBuilderNewBuilder.appendParam("pic_cnt", 0);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", 0);
        eventMapBuilderNewBuilder.appendParam("mix_type", C677710QbO.LIZ(0, 0, 0));
        eventMapBuilderNewBuilder.appendParam("beautify_info", BeautyInfoBuriedPoint.LJFF());
        if (!TextUtils.isEmpty(getModel().getBindMvId())) {
            eventMapBuilderNewBuilder.appendParam("mv_id", getModel().getBindMvId());
        }
        if (!TextUtils.isEmpty(getModel().pic2VideoSource)) {
            StringBuilder sb = new StringBuilder();
            String pic2VideoSource = getModel().pic2VideoSource;
            Intrinsics.checkNotNullExpressionValue(pic2VideoSource, "pic2VideoSource");
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) pic2VideoSource, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                for (String str6 : listSplit$default) {
                    if (str6.length() != 0) {
                        if (sb.length() > 0) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.append(str6);
                    }
                }
            }
            if (!TextUtils.isEmpty(sb)) {
                eventMapBuilderNewBuilder.appendParam("picture_source", sb.toString());
            }
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0TRM.LJ(getModel(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("publish_cnt", IExternalService.Companion.ensureReady().publishService().getPublishTaskSize());
        if (getModel().fromDraft()) {
            str4 = "personal_homepage";
        } else {
            str4 = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        EditReportModel editReportModel = getModel().getEditReportModel();
        if (editReportModel != null && (creationModel = editReportModel.getCreationModel()) != null && (creationMode = creationModel.getCreationMode()) != null) {
            obj = creationMode;
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", obj);
        eventMapBuilderNewBuilder.appendParam("mic_permission", String.valueOf(CreativePermissionManager.LIZLLL(49, this) ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("lv_previous", getModel().getLvPreviousByUpload());
        if (C0T54.LJ(C722060SDx.LIZ(getModel()))) {
            str5 = UGCMonitor.TYPE_VIDEO;
        } else {
            str5 = "graphics";
        }
        eventMapBuilderNewBuilder.appendParam("media_type", str5);
        C0TRM.LJIILL(getModel().getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : getModel().getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        CreativeMonitorExperiment.LJII("enter_video_post_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.LivePublishActivity$continueOnCreate$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.reverse_bgContainer);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LivePublishActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
