package com.ss.android.ugc.aweme.backflow.command;

import X.C1027220cjF;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC20666515nA;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RoomBean;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.BackPack;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes22.dex */
public final class LiveMatchChannelInviteCommandDialog extends AppCompatDialog {
    public final String command;
    public boolean isPremiere;
    public TextView mBtnGoLive;
    public View.OnClickListener mCloseListener;
    public RemoteImageView mCoverImage;
    public ImageView mCoverPlayImage;
    public TextView mInviteSubTitle;
    public TextView mInviteTitle;
    public ImageView mIvClose;
    public ReportTextView mReportTextView;
    public RoomBean mRoom;
    public int mRoomType;
    public View mUserContainer;
    public HashMap<String, String> params;
    public final Schema schema;
    public final String tag;
    public final String type;

    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3372;
    }

    public final TextView getMBtnGoLive() {
        return this.mBtnGoLive;
    }

    public final View.OnClickListener getMCloseListener() {
        return this.mCloseListener;
    }

    public final RemoteImageView getMCoverImage() {
        return this.mCoverImage;
    }

    public final ImageView getMCoverPlayImage() {
        return this.mCoverPlayImage;
    }

    public final TextView getMInviteSubTitle() {
        return this.mInviteSubTitle;
    }

    public final TextView getMInviteTitle() {
        return this.mInviteTitle;
    }

    public final ImageView getMIvClose() {
        return this.mIvClose;
    }

    public final ReportTextView getMReportTextView() {
        return this.mReportTextView;
    }

    public final int getMRoomType() {
        return this.mRoomType;
    }

    public final View getMUserContainer() {
        return this.mUserContainer;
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
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 21));
        }
        TextView textView = this.mBtnGoLive;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 22));
        }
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog", "logAlertShow", "()V", "0");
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
        this.mCoverImage = (RemoteImageView) findViewById(R.id.fca);
        this.mCoverPlayImage = (ImageView) findViewById(R.id.tie);
        this.mInviteTitle = (TextView) findViewById(R.id.l79);
        this.mInviteSubTitle = (TextView) findViewById(R.id.l74);
        this.mBtnGoLive = (TextView) findViewById(R.id._2cl_res_0x7f0ab872);
        this.mReportTextView = (ReportTextView) findViewById(R.id.v3a);
        this.mIvClose = (ImageView) findViewById(R.id.cjk);
        this.mUserContainer = findViewById(R.id._3_p_res_0x7f0ac44d);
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog", "logAlertClick", "()V", "0");
    }

    private final void logLiveShow() {
        String str;
        String shareUserId;
        Long lValueOf;
        if (Intrinsics.areEqual(this.type, "pic")) {
            str = "token_pic";
        } else {
            str = "token";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "share_alert");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        Schema schema = this.schema;
        Long lValueOf2 = null;
        if (schema != null) {
            shareUserId = schema.getShareUserId();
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog", "logLiveShow", "()V", "0");
    }

    public final void goToLive() {
        String rid;
        String strLJIILIIL;
        String shareUserId;
        String schema;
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
                Integer numValueOf = null;
                if (schema4 != null) {
                    rid = schema4.getRid();
                } else {
                    rid = null;
                }
                intent.putExtra("token_request_id", rid);
                Schema schema5 = this.schema;
                String str = "";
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
                Schema schema7 = this.schema;
                if (schema7 != null) {
                    shareUserId = schema7.getShareUserId();
                } else {
                    shareUserId = null;
                }
                builderBuildUpon.appendQueryParameter("share_user_id", shareUserId);
                builderBuildUpon.appendQueryParameter("enter_from", "share_alert");
                Schema schema8 = this.schema;
                if (schema8 != null) {
                    numValueOf = Integer.valueOf(schema8.getSchemaType());
                }
                builderBuildUpon.appendQueryParameter("share_schema_type", String.valueOf(numValueOf));
                String str2 = this.command;
                String str3 = this.type;
                Schema schema9 = this.schema;
                if (schema9 != null && (schema = schema9.getSchema()) != null) {
                    str = schema;
                }
                generateLiveShareExtraParams(str2, builderBuildUpon, str3, str);
                intent.setData(builderBuildUpon.build());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.liv177", "gotliv", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
        } finally {
            dismiss();
        }
    }

    public final void initData() {
        String title;
        String subTitle;
        int roomType;
        String str;
        ImageView imageView;
        SchemaDetail schemeDetail;
        BackPack backPackData;
        SchemaDetail schemeDetail2;
        BackPack backPackData2;
        List<String> imageurl;
        String title2;
        SchemaDetail schemeDetail3;
        BackPack backPackData3;
        String schema;
        SchemaDetail schemeDetail4;
        BackPack backPackData4;
        SchemaDetail schemeDetail5;
        BackPack backPackData5;
        SchemaDetail schemeDetail6;
        BackPack backPackData6;
        Schema schema2 = this.schema;
        String str2 = "";
        if (schema2 == null || (schemeDetail6 = schema2.getSchemeDetail()) == null || (backPackData6 = schemeDetail6.getBackPackData()) == null || (title = backPackData6.getTitle()) == null) {
            title = "";
        }
        Schema schema3 = this.schema;
        if (schema3 == null || (schemeDetail5 = schema3.getSchemeDetail()) == null || (backPackData5 = schemeDetail5.getBackPackData()) == null || (subTitle = backPackData5.getSubTitle()) == null) {
            subTitle = "";
        }
        Schema schema4 = this.schema;
        if (schema4 != null && (schemeDetail4 = schema4.getSchemeDetail()) != null && (backPackData4 = schemeDetail4.getBackPackData()) != null) {
            roomType = backPackData4.getRoomType();
        } else {
            roomType = 0;
        }
        this.mRoomType = roomType;
        String str3 = this.command;
        String str4 = this.type;
        Schema schema5 = this.schema;
        if (schema5 != null && (schema = schema5.getSchema()) != null) {
            str2 = schema;
        }
        String subTitle2 = null;
        this.params = generateLiveShareExtraParams(str3, null, str4, str2);
        TextView textView = this.mInviteTitle;
        if (textView != null) {
            Schema schema6 = this.schema;
            if (schema6 != null && (schemeDetail3 = schema6.getSchemeDetail()) != null && (backPackData3 = schemeDetail3.getBackPackData()) != null) {
                title2 = backPackData3.getTitle();
            } else {
                title2 = null;
            }
            textView.setText(title2);
        }
        RemoteImageView remoteImageView = this.mCoverImage;
        Schema schema7 = this.schema;
        if (schema7 != null && (schemeDetail2 = schema7.getSchemeDetail()) != null && (backPackData2 = schemeDetail2.getBackPackData()) != null && (imageurl = backPackData2.getImageurl()) != null) {
            str = (String) CollectionsKt___CollectionsKt.randomOrNull(imageurl, Random.Default);
        } else {
            str = null;
        }
        FrescoHelper.bindImage(remoteImageView, str);
        TextView textView2 = this.mInviteSubTitle;
        if (textView2 != null) {
            Schema schema8 = this.schema;
            if (schema8 != null && (schemeDetail = schema8.getSchemeDetail()) != null && (backPackData = schemeDetail.getBackPackData()) != null) {
                subTitle2 = backPackData.getSubTitle();
            }
            textView2.setText(subTitle2);
        }
        ReportTextView reportTextView = this.mReportTextView;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, null, null);
        }
        View view = this.mUserContainer;
        if (view != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(title);
            sb.append(subTitle);
            view.setContentDescription(StringBuilderCache.release(sb));
        }
        if (this.mRoomType == 2 && (imageView = this.mCoverPlayImage) != null) {
            imageView.setVisibility(8);
        }
    }

    public final void setMBtnGoLive(TextView textView) {
        this.mBtnGoLive = textView;
    }

    public final void setMCloseListener(View.OnClickListener onClickListener) {
        this.mCloseListener = onClickListener;
    }

    public final void setMCoverImage(RemoteImageView remoteImageView) {
        this.mCoverImage = remoteImageView;
    }

    public final void setMCoverPlayImage(ImageView imageView) {
        this.mCoverPlayImage = imageView;
    }

    public final void setMInviteSubTitle(TextView textView) {
        this.mInviteSubTitle = textView;
    }

    public final void setMInviteTitle(TextView textView) {
        this.mInviteTitle = textView;
    }

    public final void setMIvClose(ImageView imageView) {
        this.mIvClose = imageView;
    }

    public final void setMReportTextView(ReportTextView reportTextView) {
        this.mReportTextView = reportTextView;
    }

    public final void setMRoomType(int i) {
        this.mRoomType = i;
    }

    public final void setMUserContainer(View view) {
        this.mUserContainer = view;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        initViews();
        initData();
        initEvent();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LiveMatchChannelInviteCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.HashMap<java.lang.String, java.lang.String> generateLiveShareExtraParams(java.lang.String r7, android.net.Uri.Builder r8, java.lang.String r9, java.lang.String r10) {
        /*
            r6 = this;
            int r0 = r9.hashCode()
            switch(r0) {
                case 110986: goto L37;
                case 3321850: goto L2e;
                case 101253760: goto L25;
                case 110541305: goto L1b;
                default: goto L7;
            }
        L7:
            java.lang.String r7 = ""
        L9:
            android.net.Uri r1 = android.net.Uri.parse(r7)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r0 = "extra_params"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L77
            goto L40
        L1b:
            java.lang.String r0 = "token"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L7
            r7 = r10
            goto L9
        L25:
            java.lang.String r0 = "token_link"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L9
            goto L7
        L2e:
            java.lang.String r0 = "link"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L9
            goto L7
        L37:
            java.lang.String r0 = "pic"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L9
            goto L7
        L40:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L6b
            r3.<init>(r0)     // Catch: org.json.JSONException -> L6b
            java.util.Iterator r2 = r3.keys()     // Catch: org.json.JSONException -> L6b
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: org.json.JSONException -> L6b
        L4e:
            boolean r0 = r2.hasNext()     // Catch: org.json.JSONException -> L6b
            if (r0 == 0) goto L77
            java.lang.Object r1 = r2.next()     // Catch: org.json.JSONException -> L6b
            java.lang.String r1 = (java.lang.String) r1     // Catch: org.json.JSONException -> L6b
            if (r8 == 0) goto L63
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r3, r1)     // Catch: org.json.JSONException -> L6b
            r8.appendQueryParameter(r1, r0)     // Catch: org.json.JSONException -> L6b
        L63:
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r3, r1)     // Catch: org.json.JSONException -> L6b
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L6b
            goto L4e
        L6b:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bac.com9.liv177"
            java.lang.String r0 = "gelivshexp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L77:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.LiveMatchChannelInviteCommandDialog.generateLiveShareExtraParams(java.lang.String, android.net.Uri$Builder, java.lang.String, java.lang.String):java.util.HashMap");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMatchChannelInviteCommandDialog(Context context, Schema schema, String type, String tag, String command) {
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
            Type type2 = new TypeToken<RoomBean>() { // from class: X.0l8k
            }.getType();
            Gson gson = GsonProvider.CC.get().getGson();
            if (schema != null && (schemeDetail = schema.getSchemeDetail()) != null) {
                liveRoomData = schemeDetail.getLiveRoomData();
            } else {
                liveRoomData = null;
            }
            this.mRoom = (RoomBean) gson.fromJson(liveRoomData, type2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.liv177", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
