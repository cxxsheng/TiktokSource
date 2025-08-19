package com.ss.android.ugc.aweme.backflow.command;

import X.C0XNL;
import X.C1027220cjF;
import X.C1261570ipE;
import X.C1350530l8i;
import X.C206900kC;
import X.C3059010k;
import X.C818860VxZ;
import Y.ACListenerS65S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.SharerView;
import com.ss.android.ugc.aweme.backflow.experiment.ImShareReflowDialogExp;
import com.ss.android.ugc.aweme.backflow.service.DefaultVideoShareForceInsertService;
import com.ss.android.ugc.aweme.backflow.service.IVideoShareForceInsertService;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderLeftAdapterExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class VideoShareCommandDialog extends Dialog implements View.OnClickListener {
    public View.OnClickListener closeListener;
    public String command;
    public boolean isCanFollow;
    public boolean isShowShareName;
    public Context mContext;
    public Schema mSchema;
    public TextView openBtn;
    public String reflowTime;
    public String shareScene;
    public String tag;
    public String type;

    public void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public int hasFollowAbility() {
        return this.isCanFollow ? 1 : 0;
    }

    public void goToSchema() {
        goToSchema(getContext());
    }

    private String getContentType() {
        if (this.mSchema.getSchemaType() == 37) {
            return "multi_photo";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    private String getShareUserId() {
        CrashlyticsWrapper.log(4, "share_video_reflow", "request aweme detail without uid");
        return "";
    }

    private boolean canShowSharer() {
        if (this.mSchema.getSchemaType() == 1 && this.mSchema.getShareExtraInfo() != null && this.mSchema.getShareExtraInfo().getCanShowShareUser() != null && TextUtils.equals(this.mSchema.getShareExtraInfo().getCanShowShareUser(), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    private void initStyleV1_V2() {
        View viewFindViewById = findViewById(R.id.v3a);
        if (!C3059010k.LIZ() && this.mSchema.getSchemaType() == 37) {
            viewFindViewById.setVisibility(8);
        } else {
            viewFindViewById.setVisibility(0);
        }
        if (((Number) ImShareReflowDialogExp.LIZ.getValue()).intValue() == 1 && canShowSharer()) {
            initShareUserMode();
        } else {
            initWithHideShareUserMode();
        }
    }

    private void initShareUserMode() {
        findViewById(R.id._3_s_res_0x7f0ac450).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id._4_a_res_0x7f0acab7);
        String shareUserName = this.mSchema.getShareUserName();
        if (this.mSchema.getShareExtraInfo() != null && this.mSchema.getShareExtraInfo().getShareUserNameWithRemark() != null && !this.mSchema.getShareExtraInfo().getShareUserNameWithRemark().isEmpty()) {
            shareUserName = this.mSchema.getShareExtraInfo().getShareUserNameWithRemark();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("@");
        sb.append(shareUserName);
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        ((TextView) findViewById(R.id._3jm_res_0x7f0abfde)).setText(R.string.__res_0x7f118198);
        this.openBtn.setText(R.string.__res_0x7f118187);
    }

    private void initShareView() {
        boolean z;
        if (((Number) ImShareReflowDialogExp.LIZ.getValue()).intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && canShowSharer()) {
            SharerView sharerView = (SharerView) findViewById(R.id.x7a);
            sharerView.setVisibility(0);
            sharerView.setTextSize(15.0f);
            sharerView.LIZ(this.mSchema, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(sharerView, new ACListenerS65S0100000_28(this, 7));
            return;
        }
        findViewById(R.id.x7a).setVisibility(8);
    }

    private void initWithHideShareUserMode() {
        findViewById(R.id._3_s_res_0x7f0ac450).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id._4_a_res_0x7f0acab7);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("@");
        sb.append(this.mSchema.getSchemeDetail().getVideo().getAuthorName());
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        this.openBtn.setText(R.string.__res_0x7f118187);
    }

    private void initCommonUI() {
        FrescoHelper.LJIIJJI(this.mSchema.getSchemeDetail().getVideo().getCover(), (RemoteImageView) findViewById(R.id.fca));
        ImageView imageView = (ImageView) findViewById(R.id.tie);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 80.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 100.0f);
        UIUtils.expandClickRegion(imageView, -iDip2Px2, -iDip2Px, iDip2Px2, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        TextView textView = (TextView) findViewById(R.id.sj3);
        this.openBtn = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        ViewCompat.setAccessibilityDelegate(this.openBtn, new AccessibilityDelegateCompat() { // from class: X.0Ly2
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cjk), this);
        ReportTextView reportTextView = (ReportTextView) findViewById(R.id.v3a);
        if (reportTextView != null) {
            reportTextView.setVisibility(0);
            reportTextView.LJIL(this, this.type, this.tag, this.command);
        }
        if (this.mSchema.getSchemaType() == 47) {
            ((TextView) findViewById(R.id._3jm_res_0x7f0abfde)).setText(R.string.__res_0x7f11817d);
            return;
        }
        if (this.mSchema.getSchemaType() != 52) {
            return;
        }
        TextView textView2 = (TextView) findViewById(R.id._3jm_res_0x7f0abfde);
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        textView2.setText(brandService.getString(R.string.__res_0x7f11818c, BrandService.LIZIZ));
        imageView.setVisibility(8);
    }

    private void initTag() {
        boolean z;
        if (((Number) ImShareReflowDialogExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && canShowSharer()) {
            findViewById(R.id.x5__res_0x7f0a9d8e).setVisibility(0);
            RemoteImageView remoteImageView = (RemoteImageView) findViewById(R.id.x5_);
            TextView textView = (TextView) findViewById(R.id.x5__res_0x7f0a9d8f);
            TextView textView2 = (TextView) findViewById(R.id.x6a);
            FrescoHelper.LJIIJJI(this.mSchema.getShareUserAvatar(), remoteImageView);
            String shareUserName = this.mSchema.getShareUserName();
            if (this.mSchema.getShareExtraInfo() != null && this.mSchema.getShareExtraInfo().getShareUserNameWithRemark() != null && !this.mSchema.getShareExtraInfo().getShareUserNameWithRemark().isEmpty()) {
                shareUserName = this.mSchema.getShareExtraInfo().getShareUserNameWithRemark();
            }
            textView.setText(shareUserName);
            textView2.setText(R.string.__res_0x7f118198);
            return;
        }
        findViewById(R.id.x5__res_0x7f0a9d8e).setVisibility(8);
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    public void setReflowTime(String str) {
        this.reflowTime = str;
    }

    public void setSchema(Schema schema) {
        this.mSchema = schema;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VideoShareCommandDialog videoShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(videoShareCommandDialog, false);
        }
        videoShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VideoShareCommandDialog videoShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(videoShareCommandDialog, true);
        }
        videoShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VideoShareCommandDialog videoShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(videoShareCommandDialog, false);
        }
        videoShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3382);
        initCommonUI();
        initStyleV1_V2();
        initTag();
        initShareView();
        setCanceledOnTouchOutside(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema=");
        sb.append(this.mSchema);
        CrashlyticsWrapper.log(4, "share_video_reflow", StringBuilderCache.release(sb));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initShareView$0(View view) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", this.mSchema.getShareUserId());
        smartRouteBuildRoute.withParam("sec_user_id", this.mSchema.getSecUid());
        smartRouteBuildRoute.open();
        Schema schema = this.mSchema;
        C1350530l8i.LIZIZ("share_user_tag", schema, this.tag, this.type, schema.getRelationTag(), "open");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "token_find");
        eventMapBuilderNewBuilder.appendParam("enter_method", "outer_share_window_user_tag");
        eventMapBuilderNewBuilder.appendParam("enter_position", "share_user_tag");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.utils.MobTokenFindClickUtil", "com.ss.android.ugc.aweme.backflow.utils.MobTokenFindClickUtil", "mobEnterPersonal", "()V", "0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r17.isShowShareName == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onClick$___twin___(android.view.View r18) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.VideoShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onClick$___twin___(android.view.View):void");
    }

    public void goToSchema(Context context) {
        IVideoShareForceInsertService iVideoShareForceInsertServiceLIZ;
        String str;
        try {
            Schema schema = this.mSchema;
            if (schema != null) {
                schema.toString();
            }
            C1027220cjF.LIZIZ().getShareService().LJII(this.mSchema, this.type, this.command, null, "");
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            Uri.Builder builderAppendQueryParameter = Uri.parse(C1027220cjF.LIZIZ().getShareService().LJIILIIL(this.mSchema, this.mSchema.getSchema(), this.type, this.command)).buildUpon().appendQueryParameter("from_uid", this.mSchema.getShareUserId()).appendQueryParameter("share_user_id", getShareUserId());
            try {
                String str2 = this.command;
                if (str2 != null && str2.length() > 0 && this.command.contains("life_anchor_type")) {
                    builderAppendQueryParameter.appendQueryParameter("life_anchor_type", Uri.parse(this.command).getQueryParameter("life_anchor_type"));
                    builderAppendQueryParameter.appendQueryParameter("life_service_refer", "life_service_token");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.vid31", "gotsc", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (this.mSchema.getSchemaType() == 37) {
                builderAppendQueryParameter.appendQueryParameter("reflow_time", this.reflowTime).appendQueryParameter("refer", "token").appendQueryParameter("schema_type", String.valueOf(this.mSchema.getSchemaType()));
                String linkInfo = this.mSchema.getLinkInfo();
                if (linkInfo != null) {
                    try {
                        builderAppendQueryParameter.appendQueryParameter("publish_way", String.valueOf(new JSONObject(linkInfo).optInt("publish_way")));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bac.com9.vid31", "gotsc", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
            if (TextUtils.equals(this.shareScene, "pitaya_social_publish_share_guide") && !TextUtils.isEmpty(this.command)) {
                builderAppendQueryParameter.appendQueryParameter("pitaya_social_publish_share_command", this.command);
            }
            if (this.mSchema.getSchemaType() == 1 || this.mSchema.getSchemaType() == 37) {
                builderAppendQueryParameter.appendQueryParameter("scene_from", "share_reflow");
            }
            String queryParameter = null;
            String strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken("c207779.d898118", PageFinder.via(ViewUtils.getActivity(context)), null);
            if (!TextUtils.isEmpty(strCreateJumpSourceBtmToken)) {
                builderAppendQueryParameter.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
            }
            if (JxVideoHolderLeftAdapterExp.LIZIZ()) {
                queryParameter = Uri.parse(this.mSchema.getSchema()).getQueryParameter("gd_label");
                if (queryParameter == null) {
                    str = "share_token";
                } else {
                    str = queryParameter;
                }
                builderAppendQueryParameter.appendQueryParameter("gd_label", str);
                if (queryParameter == null) {
                    queryParameter = "share_token";
                }
            }
            intent.setData(builderAppendQueryParameter.build());
            intent.putExtra("from_token", this.type);
            intent.putExtra("token_request_id", this.mSchema.getRid());
            intent.putExtra("share_user_id", getShareUserId());
            if (C206900kC.LIZ()) {
                intent.putExtra("extra_share_user_nick_name", this.mSchema.getShareUserName());
                if (C206900kC.LIZ()) {
                    intent.putExtra("from_share", true);
                }
                intent.putExtra("from_uid", this.mSchema.getShareUserId());
                intent.putExtra("extra_share_user_sec_uid", this.mSchema.getSecUid());
                intent.putExtra("extra_share_user_avatar_url", (Serializable) this.mSchema.getShareUserAvatar());
                if (!TextUtils.isEmpty(this.mSchema.getExtra())) {
                    try {
                        intent.putExtra("extra_share_user_did", (String) ((HashMap) new Gson().fromJson(this.mSchema.getExtra(), new TypeToken<HashMap<String, String>>() { // from class: X.089s
                        }.getType())).get("share_user_did"));
                    } catch (JsonSyntaxException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bac.com9.vid31", "gotsc", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoShareForceInsertService.class, false);
            if (serviceFromMap != null) {
                iVideoShareForceInsertServiceLIZ = (IVideoShareForceInsertService) serviceFromMap;
            } else {
                iVideoShareForceInsertServiceLIZ = DefaultVideoShareForceInsertService.LIZ();
            }
            if (iVideoShareForceInsertServiceLIZ != null && iVideoShareForceInsertServiceLIZ.needForceInsertAfterPlay(queryParameter)) {
                intent.putExtra("back_ml_channel_force_insert_enable", true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bac.com9.vid31", "gotsc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VideoShareCommandDialog videoShareCommandDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(videoShareCommandDialog, view);
        } else {
            OperateMonitor.onClick(view, videoShareCommandDialog.getClass().getName());
            com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(videoShareCommandDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VideoShareCommandDialog videoShareCommandDialog, View view) {
        String simpleName;
        videoShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(videoShareCommandDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.vid31", "com_ss_android_ugc_aweme_backflow_command_VideoShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public VideoShareCommandDialog(Context context, String str, String str2, String str3, String str4) {
        super(context, R.style.__res_0x7f120946);
        this.type = str;
        this.tag = str2;
        this.mContext = context;
        this.command = str3;
        this.shareScene = str4;
    }
}
