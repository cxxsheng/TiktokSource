package com.ss.android.ugc.aweme.backflow.command;

import X.C022J;
import X.C1027220cjF;
import X.C1254790ieI;
import X.C1350570l8m;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C963200b3z;
import X.InterfaceC20666515nA;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RoomBean;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.SharerView;
import com.ss.android.ugc.aweme.backflow.experiment.LiveAppointmentShareSetting;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.share.command.ShareExtraInfo;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class LiveShareCommandDialog extends AppCompatDialog {
    public static final C1350570l8m Companion = new Object() { // from class: X.0l8m
    };
    public final String command;
    public boolean isPremiere;
    public TextView mBtnGoLive;
    public TextView mInviteTips;
    public boolean mIsInviteStyle;
    public RemoteImageView mIvAvatar;
    public ImageView mIvClose;
    public View.OnClickListener mOnCloseListener;
    public ReportTextView mReportTextView;
    public RoomBean mRoom;
    public SharerView mSharerView;
    public TextView mTvAnchorName;
    public TextView mTvLiveStatus;
    public TextView mTvLiveTitle;
    public TextView mTvOnlineCount;
    public HashMap<String, String> params;
    public final Schema schema;
    public final String tag;
    public final String type;

    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3371;
    }

    public final TextView getMBtnGoLive() {
        return this.mBtnGoLive;
    }

    public final RemoteImageView getMIvAvatar() {
        return this.mIvAvatar;
    }

    public final ImageView getMIvClose() {
        return this.mIvClose;
    }

    public final View.OnClickListener getMOnCloseListener() {
        return this.mOnCloseListener;
    }

    public final ReportTextView getMReportTextView() {
        return this.mReportTextView;
    }

    public final TextView getMTvAnchorName() {
        return this.mTvAnchorName;
    }

    public final TextView getMTvLiveStatus() {
        return this.mTvLiveStatus;
    }

    public final TextView getMTvLiveTitle() {
        return this.mTvLiveTitle;
    }

    public final TextView getMTvOnlineCount() {
        return this.mTvOnlineCount;
    }

    public final Boolean getIsLiving() {
        RoomBean roomBean = this.mRoom;
        if (roomBean != null) {
            return Boolean.valueOf(roomBean.isLiving());
        }
        return null;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        logAlertShow();
        logLiveShow();
    }

    private final Long getShareFromRoomId() {
        String schema;
        String queryParameter;
        Schema schema2 = this.schema;
        if (schema2 == null || (schema = schema2.getSchema()) == null || (queryParameter = Uri.parse(schema).getQueryParameter("from_share_room_id")) == null) {
            return null;
        }
        return ExtKt.safeToLong(queryParameter);
    }

    private final void initEvent() {
        ImageView imageView = this.mIvClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 24));
        }
        TextView textView = this.mBtnGoLive;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 25));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.json.JSONObject getLiveShareExtraParams() {
        /*
            r5 = this;
            java.lang.String r2 = r5.type
            int r0 = r2.hashCode()
            java.lang.String r1 = ""
            switch(r0) {
                case 110986: goto L32;
                case 3321850: goto L29;
                case 101253760: goto L20;
                case 110541305: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L3d
        Lc:
            java.lang.String r0 = "token"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.share.command.Schema r0 = r5.schema
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getSchema()
            if (r0 == 0) goto L3d
            r1 = r0
            goto L3d
        L20:
            java.lang.String r0 = "token_link"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L3b
            goto L3d
        L29:
            java.lang.String r0 = "link"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L3b
            goto L3d
        L32:
            java.lang.String r0 = "pic"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L3b
            goto L3d
        L3b:
            java.lang.String r1 = r5.command
        L3d:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L51
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = "extra_params"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = android.net.Uri.decode(r0)     // Catch: java.lang.Exception -> L51
            r2.<init>(r0)     // Catch: java.lang.Exception -> L51
            return r2
        L51:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bac.com9.liv66"
            java.lang.String r0 = "glivshexp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog.getLiveShareExtraParams():org.json.JSONObject");
    }

    private final void logAlertShow() {
        Long lValueOf;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        RoomBean roomBean = this.mRoom;
        Long lValueOf2 = null;
        if (roomBean != null) {
            lValueOf = Long.valueOf(roomBean.id);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        RoomBean roomBean2 = this.mRoom;
        if (roomBean2 != null) {
            lValueOf2 = Long.valueOf(roomBean2.ownerUserId);
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", lValueOf2);
        RoomBean roomBean3 = this.mRoom;
        if (roomBean3 != null && roomBean3.status == 2) {
            str = "enter_room";
        } else {
            str = "anchor_profile";
        }
        eventMapBuilderNewBuilder.appendParam("alert_type", str);
        Schema schema = this.schema;
        if (schema != null && schema.getSchemaType() == 31) {
            eventMapBuilderNewBuilder.appendParam("event_page", "live_take_page");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog", "logAlertShow", "()V", "0");
    }

    public final void goToPersonPage() {
        Long lValueOf;
        String str;
        String strLJIIL;
        Schema schema = this.schema;
        if (schema != null) {
            schema.toString();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://user/profile/");
        RoomBean roomBean = this.mRoom;
        if (roomBean != null) {
            lValueOf = Long.valueOf(roomBean.ownerUserId);
        } else {
            lValueOf = null;
        }
        smartRouteBuildRoute.withParam("uid", String.valueOf(lValueOf));
        RoomBean roomBean2 = this.mRoom;
        if (roomBean2 == null || (str = roomBean2.secOwnerUserId) == null) {
            str = "";
        }
        smartRouteBuildRoute.withParam("sec_user_id", str);
        Schema schema2 = this.schema;
        if (schema2 != null && (strLJIIL = C1027220cjF.LIZIZ().getShareService().LJIIL(schema2, this.type, this.command)) != null) {
            smartRouteBuildRoute.withParam("ecom_share_track_params", strLJIIL);
        }
        smartRouteBuildRoute.open();
        dismiss();
    }

    public final void initViews() {
        this.mIvAvatar = (RemoteImageView) findViewById(R.id.m82);
        this.mIvClose = (ImageView) findViewById(R.id.iv_close);
        this.mTvAnchorName = (TextView) findViewById(R.id._1oa_res_0x7f0ab403);
        this.mTvLiveStatus = (TextView) findViewById(R.id._2l7_res_0x7f0ab9f6);
        this.mTvLiveTitle = (TextView) findViewById(R.id.xow);
        this.mTvOnlineCount = (TextView) findViewById(R.id._2ta_res_0x7f0abb17);
        this.mBtnGoLive = (TextView) findViewById(R.id._2cl_res_0x7f0ab872);
        this.mReportTextView = (ReportTextView) findViewById(R.id.v3a);
        this.mSharerView = (SharerView) findViewById(R.id.x7a);
        this.mInviteTips = (TextView) findViewById(R.id._2h__res_0x7f0ab957);
    }

    public final void logAlertClick() {
        Long lValueOf;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        RoomBean roomBean = this.mRoom;
        Long lValueOf2 = null;
        if (roomBean != null) {
            lValueOf = Long.valueOf(roomBean.id);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        RoomBean roomBean2 = this.mRoom;
        if (roomBean2 != null) {
            lValueOf2 = Long.valueOf(roomBean2.ownerUserId);
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", lValueOf2);
        RoomBean roomBean3 = this.mRoom;
        if (roomBean3 != null && roomBean3.status == 2) {
            str = "enter_room";
        } else {
            str = "anchor_profile";
        }
        eventMapBuilderNewBuilder.appendParam("alert_type", str);
        Schema schema = this.schema;
        if (schema != null && schema.getSchemaType() == 31) {
            eventMapBuilderNewBuilder.appendParam("event_page", "live_take_page");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog", "logAlertClick", "()V", "0");
    }

    public final void logLiveShow() {
        String str;
        String shareUserId;
        Long lValueOf;
        String schema;
        if (Intrinsics.areEqual(this.type, "pic")) {
            str = "token_pic";
        } else {
            str = "token";
        }
        Schema schema2 = this.schema;
        Long lValueOf2 = null;
        if (schema2 != null && (schema = schema2.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "announcement_id", false, 2, (Object) null)) {
            str = "announce_card";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "share_alert");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        Schema schema3 = this.schema;
        if (schema3 != null) {
            shareUserId = schema3.getShareUserId();
        } else {
            shareUserId = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", shareUserId);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        RoomBean roomBean = this.mRoom;
        if (roomBean != null) {
            lValueOf = Long.valueOf(roomBean.id);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        RoomBean roomBean2 = this.mRoom;
        if (roomBean2 != null) {
            lValueOf2 = Long.valueOf(roomBean2.ownerUserId);
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", lValueOf2);
        eventMapBuilderNewBuilder.appendParam("token_form", this.type);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.params);
        Long shareFromRoomId = getShareFromRoomId();
        if (shareFromRoomId != null) {
            long jLongValue = shareFromRoomId.longValue();
            RoomBean roomBean3 = this.mRoom;
            if (roomBean3 == null || jLongValue != roomBean3.id) {
                eventMapBuilderNewBuilder.appendParam("from_share_room_id", String.valueOf(shareFromRoomId.longValue()));
            }
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(true ^ mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog", "logLiveShow", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initData() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog.initData():void");
    }

    public final void setMBtnGoLive(TextView textView) {
        this.mBtnGoLive = textView;
    }

    public final void setMIvAvatar(RemoteImageView remoteImageView) {
        this.mIvAvatar = remoteImageView;
    }

    public final void setMIvClose(ImageView imageView) {
        this.mIvClose = imageView;
    }

    public final void setMOnCloseListener(View.OnClickListener onClickListener) {
        this.mOnCloseListener = onClickListener;
    }

    public final void setMReportTextView(ReportTextView reportTextView) {
        this.mReportTextView = reportTextView;
    }

    public final void setMTvAnchorName(TextView textView) {
        this.mTvAnchorName = textView;
    }

    public final void setMTvLiveStatus(TextView textView) {
        this.mTvLiveStatus = textView;
    }

    public final void setMTvLiveTitle(TextView textView) {
        this.mTvLiveTitle = textView;
    }

    public final void setMTvOnlineCount(TextView textView) {
        this.mTvOnlineCount = textView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    private final boolean canShowSharer(Schema schema) {
        String canShowShareUser;
        ShareExtraInfo shareExtraInfo;
        if (schema != null && (shareExtraInfo = schema.getShareExtraInfo()) != null) {
            canShowShareUser = shareExtraInfo.getCanShowShareUser();
        } else {
            canShowShareUser = null;
        }
        return TextUtils.equals(canShowShareUser, ProfileManager.VERSION);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    public final void getExtraParams(Uri.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        String str = this.command;
        if (str != null) {
            JsonObject jsonObjectLIZ = C022J.LIZ(str);
            for (String str2 : jsonObjectLIZ.keySet()) {
                if (!Intrinsics.areEqual(str2, "activity_info")) {
                    Intrinsics.checkNotNull(str2);
                    builder.appendQueryParameter(str2, C022J.LIZIZ(jsonObjectLIZ, str2));
                }
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        initViews();
        initData();
        initEvent();
        CrashlyticsWrapper.log(4, "LiveShareCommandDialog", "live dialog created");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    public final void goToLive(String enterMethod) {
        String rid;
        String strLJIILIIL;
        String shareUserId;
        Integer numValueOf;
        String schema;
        String str = "";
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        try {
            try {
                Schema schema2 = this.schema;
                if (schema2 != null) {
                    schema2.toString();
                }
                Schema schema3 = this.schema;
                if (schema3 != null) {
                    C1027220cjF.LIZIZ().getShareService().LJII(schema3, this.type, this.command, null, "");
                }
                Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.putExtra("from_token", this.type);
                Schema schema4 = this.schema;
                String activityInfo = null;
                if (schema4 != null) {
                    rid = schema4.getRid();
                } else {
                    rid = null;
                }
                intent.putExtra("token_request_id", rid);
                Schema schema5 = this.schema;
                if (schema5 != null) {
                    InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                    String schema6 = schema5.getSchema();
                    if (schema6 == null) {
                        schema6 = "";
                    }
                    strLJIILIIL = shareService.LJIILIIL(schema5, schema6, this.type, this.command);
                } else {
                    strLJIILIIL = null;
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLJIILIIL).buildUpon();
                Intrinsics.checkNotNull(builderBuildUpon);
                getExtraParams(builderBuildUpon);
                Schema schema7 = this.schema;
                if (schema7 != null) {
                    shareUserId = schema7.getShareUserId();
                } else {
                    shareUserId = null;
                }
                builderBuildUpon.appendQueryParameter("share_user_id", shareUserId);
                builderBuildUpon.appendQueryParameter("enter_from", "share_alert");
                if (!StringsKt__StringsKt.isBlank(enterMethod)) {
                    builderBuildUpon.appendQueryParameter("enter_method", enterMethod);
                }
                Schema schema8 = this.schema;
                if (schema8 != null) {
                    numValueOf = Integer.valueOf(schema8.getSchemaType());
                } else {
                    numValueOf = null;
                }
                builderBuildUpon.appendQueryParameter("share_schema_type", String.valueOf(numValueOf));
                String str2 = this.command;
                String str3 = this.type;
                Schema schema9 = this.schema;
                if (schema9 == null || (schema = schema9.getSchema()) == null) {
                    schema = "";
                }
                Schema schema10 = this.schema;
                if (schema10 != null) {
                    activityInfo = schema10.getActivityInfo();
                }
                generateLiveShareExtraParams(str2, builderBuildUpon, str3, schema, activityInfo);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(ViewUtils.getActivity(getContext()));
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c207779.d898118", pageFinderVia, null);
                if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                    builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                }
                intent.setData(builderBuildUpon.build());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.liv66", "gotliv", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                ALogger.e("LiveShareCommandDialog", "ClassNotFoundException", e);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bac.com9.liv66", "gotliv", "java/lang/Exception", ProfileManager.VERSION);
                String message = e2.getMessage();
                if (message != null) {
                    str = message;
                }
                ALogger.e("LiveShareCommandDialog", str);
            }
        } finally {
            dismiss();
        }
    }

    public final boolean shouldOpenProfile(RoomBean roomBean, String str) {
        if (roomBean == null) {
            return true;
        }
        if (!roomBean.isLiving() && roomBean.ownerUserId != 0) {
            return true;
        }
        return false;
    }

    public final void goLiveDynamicPage(String enterFrom, String enterMethod) {
        String strLIZ;
        String strLIZIZ;
        Long lValueOf;
        String shareUserId;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LiveAppointmentShareSetting.LIZ.getClass();
        C963200b3z c963200b3z = (C963200b3z) LiveAppointmentShareSetting.LIZJ.getValue();
        if (c963200b3z != null && (strLIZ = c963200b3z.LIZ()) != null && (strLIZIZ = c963200b3z.LIZIZ()) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
            RoomBean roomBean = this.mRoom;
            if (roomBean != null) {
                lValueOf = Long.valueOf(roomBean.ownerUserId);
            } else {
                lValueOf = null;
            }
            String string = builderBuildUpon.appendQueryParameter("anchor_id", String.valueOf(lValueOf)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri.Builder builderBuildUpon2 = Uri.parse(strLIZ).buildUpon();
            if (this.mRoom != null) {
                builderBuildUpon2.appendQueryParameter("url", string);
                Schema schema = this.schema;
                if (schema == null || (shareUserId = schema.getShareUserId()) == null) {
                    shareUserId = "";
                }
                builderBuildUpon2.appendQueryParameter("share_user_id", shareUserId);
                builderBuildUpon2.appendQueryParameter("enter_from_merge", enterFrom);
                builderBuildUpon2.appendQueryParameter("enter_method", enterMethod);
                ShareService shareService = ShareProxyService.shareService();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Uri uriBuild = builderBuildUpon2.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                shareService.handleLiveSchema(context, uriBuild);
            }
        }
    }

    private final void handleLifeExtraInfo(String str, Uri.Builder builder, Map<String, String> map) throws JSONException {
        if (str != null && str.length() != 0) {
            try {
                String strOptString = new JSONObject(str).optString("life_extra_info");
                if (strOptString != null && strOptString.length() != 0) {
                    map.put("life_extra_info", strOptString);
                    if (builder != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("life_extra_info", strOptString);
                        builder.appendQueryParameter("extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.liv66", "hlifexi", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveShareCommandDialog", "handleLifeExtraInfo", e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShareCommandDialog(Context context, Schema schema, String type, String tag, String command) {
        String liveRoomData;
        SchemaDetail schemeDetail;
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        this.schema = schema;
        this.type = type;
        this.tag = tag;
        this.command = command;
        try {
            Type type2 = new TypeToken<RoomBean>() { // from class: X.0l8l
            }.getType();
            Gson gson = GsonProvider.CC.get().getGson();
            if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null) {
                liveRoomData = schemeDetail.getLiveRoomData();
            } else {
                liveRoomData = null;
            }
            this.mRoom = (RoomBean) gson.fromJson(liveRoomData, type2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.liv66", "<i", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveShareCommandDialog", "parse room failed", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.HashMap<java.lang.String, java.lang.String> generateLiveShareExtraParams(java.lang.String r13, android.net.Uri.Builder r14, java.lang.String r15, java.lang.String r16, java.lang.String r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.LiveShareCommandDialog.generateLiveShareExtraParams(java.lang.String, android.net.Uri$Builder, java.lang.String, java.lang.String, java.lang.String):java.util.HashMap");
    }
}
