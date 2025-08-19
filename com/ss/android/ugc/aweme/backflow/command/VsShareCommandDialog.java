package com.ss.android.ugc.aweme.backflow.command;

import X.C022J;
import X.C0XNL;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1350530l8i;
import X.C1865307Ce;
import X.C206900kC;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.backflow.SharerView;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.command.CommandTransVsProStruct;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class VsShareCommandDialog extends Dialog implements View.OnClickListener {
    public ImageView closeIV;
    public final String command;
    public RemoteImageView coverIV;
    public View.OnClickListener onCloseListener;
    public TextView openBtn;
    public ImageView playIconIV;
    public final String qrCodeTypeString;
    public ReportTextView reportTextView;
    public final Schema schema;
    public final String tag;
    public final String type;

    public void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final String getCommand() {
        return this.command;
    }

    public final View.OnClickListener getOnCloseListener() {
        return this.onCloseListener;
    }

    public final String getQrCodeTypeString() {
        return this.qrCodeTypeString;
    }

    public final Schema getSchema() {
        return this.schema;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getType() {
        return this.type;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        logVsShow();
    }

    public final boolean isReplay() {
        if (this.schema.getSchemaType() == 49) {
            return true;
        }
        return false;
    }

    private final HashMap<String, String> getExtraParamsMap() {
        HashMap<String, String> map = new HashMap<>();
        JsonObject jsonObjectLIZ = C022J.LIZ(this.command);
        for (String str : jsonObjectLIZ.keySet()) {
            if (!Intrinsics.areEqual(str, "activity_info")) {
                Intrinsics.checkNotNull(str);
                map.put(str, C022J.LIZIZ(jsonObjectLIZ, str));
            }
        }
        return map;
    }

    private final HashMap<String, String> getShareExtraMap() {
        HashMap<String, String> map = new HashMap<>();
        String queryParameter = Uri.parse(this.command).getQueryParameter("share_extra_params");
        if (queryParameter != null) {
            JSONObject jSONObject = new JSONObject(queryParameter);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            }
        }
        return map;
    }

    private final void jumpToProfile() {
        CommandTransVsProStruct vsPro;
        String roomExtra;
        String str;
        SchemaDetail schemeDetail = this.schema.getSchemeDetail();
        if (schemeDetail != null && (vsPro = schemeDetail.getVsPro()) != null && (roomExtra = vsPro.getRoomExtra()) != null && StringUtilsKt.isNonNullOrEmpty(roomExtra)) {
            Map map = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), roomExtra, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mQ
            }.getType());
            if (map != null && (str = (String) map.get("author_id")) != null && StringUtilsKt.isNonNullOrEmpty(str)) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://user/profile/");
                smartRouteBuildRoute.withParam("uid", str);
                smartRouteBuildRoute.open();
            }
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f118116).show();
        }
    }

    public final void initDefaultStyle() {
        String roomDesc;
        TextView textView;
        CommandTransVsProStruct vsPro;
        TextView textView2 = (TextView) findViewById(R.id.a_i_res_0x7f0a0cca);
        View viewFindViewById = findViewById(R.id.x7a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        SharerView sharerView = (SharerView) viewFindViewById;
        sharerView.setVisibility(8);
        SchemaDetail schemeDetail = this.schema.getSchemeDetail();
        if (schemeDetail != null && (vsPro = schemeDetail.getVsPro()) != null) {
            roomDesc = vsPro.getRoomDesc();
        } else {
            roomDesc = null;
        }
        textView2.setText(roomDesc);
        if (!TextUtils.isEmpty(this.schema.getButtonText()) && (textView = this.openBtn) != null) {
            textView.setText(this.schema.getButtonText());
        }
        sharerView.LIZ(this.schema, false);
    }

    public final void initCommonUI() {
        UrlModel roomCover;
        CommandTransVsProStruct vsPro;
        this.coverIV = (RemoteImageView) findViewById(R.id.fca);
        this.playIconIV = (ImageView) findViewById(R.id.tie);
        this.openBtn = (TextView) findViewById(R.id.sj3);
        this.closeIV = (ImageView) findViewById(R.id.cjk);
        this.reportTextView = (ReportTextView) findViewById(R.id.v3a);
        TextView textView = this.openBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        ImageView imageView = this.playIconIV;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        ImageView imageView2 = this.closeIV;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
        }
        RemoteImageView remoteImageView = this.coverIV;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        }
        RemoteImageView remoteImageView2 = this.coverIV;
        SchemaDetail schemeDetail = this.schema.getSchemeDetail();
        if (schemeDetail != null && (vsPro = schemeDetail.getVsPro()) != null) {
            roomCover = vsPro.getRoomCover();
        } else {
            roomCover = null;
        }
        FrescoHelper.LJIIJJI(roomCover, remoteImageView2);
        ReportTextView reportTextView = this.reportTextView;
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, null, null);
        }
        setCanceledOnTouchOutside(false);
    }

    public final void goToSchema() {
        String str = "link";
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            jumpToProfile();
            return;
        }
        try {
            Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
            Uri.Builder builderBuildUpon = Uri.parse(this.schema.getSchema()).buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            getExtraParams(builderBuildUpon);
            getShareExtraParams(builderBuildUpon);
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("from_uid", this.schema.getShareUserId()).appendQueryParameter("enter_from_merge", "share_alert");
            if (isReplay()) {
                if (Intrinsics.areEqual(this.type, "pic")) {
                    str = "pic";
                } else if (!Intrinsics.areEqual(this.type, "link")) {
                    str = "token";
                }
                builderAppendQueryParameter.appendQueryParameter("enter_method", str);
            }
            intent.setData(builderAppendQueryParameter.build());
            intent.putExtra("from_token", this.type);
            intent.putExtra("token_request_id", this.schema.getRid());
            if (C206900kC.LIZ()) {
                intent.putExtra("extra_share_user_nick_name", this.schema.getShareUserName());
                if (C206900kC.LIZ()) {
                    intent.putExtra("from_share", true);
                }
                intent.putExtra("from_uid", this.schema.getShareUserId());
                intent.putExtra("extra_share_user_sec_uid", this.schema.getSecUid());
                intent.putExtra("extra_share_user_avatar_url", (Serializable) this.schema.getShareUserAvatar());
                if (!TextUtils.isEmpty(this.schema.getExtra())) {
                    try {
                        HashMap map = (HashMap) GsonProtectorUtils.fromJson(new Gson(), this.schema.getExtra(), new TypeToken<HashMap<String, String>>() { // from class: X.089t
                        }.getType());
                        Intrinsics.checkNotNull(map);
                        Intrinsics.checkNotNull(intent.putExtra("extra_share_user_did", (String) map.get("share_user_did")));
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.vss", "gotsc", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            logVsDialogClick(this.schema, this.type, this.tag, this.command, this.qrCodeTypeString);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bac.com9.vss", "gotsc", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logVsShow() {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.VsShareCommandDialog.logVsShow():void");
    }

    public final void setOnCloseListener(View.OnClickListener onClickListener) {
        this.onCloseListener = onClickListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VsShareCommandDialog vsShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vsShareCommandDialog, false);
        }
        vsShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VsShareCommandDialog vsShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vsShareCommandDialog, true);
        }
        vsShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VsShareCommandDialog vsShareCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vsShareCommandDialog, false);
        }
        vsShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3384);
        initCommonUI();
        initDefaultStyle();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public final Uri.Builder getExtraParams(Uri.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        HashMap<String, String> extraParamsMap = getExtraParamsMap();
        for (String str : extraParamsMap.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String str2 = str;
            builder.appendQueryParameter(str2, extraParamsMap.get(str2));
        }
        return builder;
    }

    public final Uri.Builder getShareExtraParams(Uri.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        HashMap<String, String> shareExtraMap = getShareExtraMap();
        for (String str : shareExtraMap.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String str2 = str;
            builder.appendQueryParameter(str2, shareExtraMap.get(str2));
        }
        return builder;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() != R.id.tie && numValueOf.intValue() != R.id.sj3 && numValueOf.intValue() != R.id.fca) {
                if (numValueOf.intValue() == R.id.cjk) {
                    View.OnClickListener onClickListener = this.onCloseListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    C1350530l8i.LIZIZ("cross", this.schema, "live", this.type, null, "close");
                    dismiss();
                    return;
                }
                return;
            }
            C1350530l8i.LIZIZ("go", this.schema, "live", this.type, null, "open");
            goToSchema();
            dismiss();
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VsShareCommandDialog vsShareCommandDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vsShareCommandDialog, view);
        } else {
            OperateMonitor.onClick(view, vsShareCommandDialog.getClass().getName());
            com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vsShareCommandDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VsShareCommandDialog vsShareCommandDialog, View view) {
        String simpleName;
        vsShareCommandDialog.com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(vsShareCommandDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.vss", "com_ss_android_ugc_aweme_backflow_command_VsShareCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void logVsDialogClick(Schema schema, String str, String str2, String str3, String str4) {
        CommandTransVsProStruct vsPro;
        String roomExtra;
        String str5;
        SchemaDetail schemeDetail = schema.getSchemeDetail();
        if (schemeDetail != null && (vsPro = schemeDetail.getVsPro()) != null && (roomExtra = vsPro.getRoomExtra()) != null) {
            HashMap<? extends String, ? extends String> map = new HashMap<>();
            if (StringUtilsKt.isNonNullOrEmpty(roomExtra)) {
                Map map2 = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), roomExtra, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mR
                }.getType());
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        map.put(key, value);
                    }
                }
            }
            Object obj = map.get("vs_episode_stage");
            if (obj == null) {
                return;
            }
            if (Intrinsics.areEqual("live", obj)) {
                str5 = "vs_livesdk_token_find_click";
            } else {
                str5 = "vs_video_token_find_click";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("from_user_id", schema.getShareUserId());
            eventMapBuilderNewBuilder.appendParam("token_type", str2);
            eventMapBuilderNewBuilder.appendParam("token_from", str);
            eventMapBuilderNewBuilder.appendParam("qr_code_type", str4);
            eventMapBuilderNewBuilder.appendParam(map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.VsShareCommandDialog", "com.ss.android.ugc.aweme.backflow.command.VsShareCommandDialog", "logVsDialogClick", "(Lcom/ss/android/ugc/aweme/share/command/Schema;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VsShareCommandDialog(Context context, String type, String tag, String command, Schema schema, String str) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.type = type;
        this.tag = tag;
        this.command = command;
        this.schema = schema;
        this.qrCodeTypeString = str;
    }
}
