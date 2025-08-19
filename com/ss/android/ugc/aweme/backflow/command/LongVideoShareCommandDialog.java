package com.ss.android.ugc.aweme.backflow.command;

import X.C1254790ieI;
import X.C1350530l8i;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.LongVideoShareCommandDialog;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.command.CommandTransLongVideoStruct;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LongVideoShareCommandDialog extends AppCompatDialog {
    public final String command;
    public final Schema schema;
    public final String tag;
    public final String type;

    public final Schema getSchema() {
        return this.schema;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        mobLvideoShow();
    }

    private final void mobLvideoShow() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        HashMap<String, String> map = new HashMap<>();
        parseCommonInfo(this.schema.getActivityInfo(), map);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Object logPbBean = this.schema.getLogPbBean();
        if (logPbBean == null) {
            logPbBean = "";
        }
        eventMapBuilder.appendParam("log_pb", logPbBean);
        eventMapBuilder.appendParam("enter_from", "token");
        eventMapBuilder.appendParam("previous_page", "token");
        eventMapBuilder.appendParam("show_type", "base");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_lv_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.LongVideoShareCommandDialog", "com.ss.android.ugc.aweme.backflow.command.LongVideoShareCommandDialog", "mobLvideoShow", "()V", "0");
    }

    public final void initViews() {
        String str;
        String str2;
        String strRelease;
        String label;
        String type;
        String score;
        String videoTitle;
        CommandTransLongVideoStruct longVideo;
        String episodeNumber;
        CommandTransLongVideoStruct longVideo2;
        CommandTransLongVideoStruct longVideo3;
        CommandTransLongVideoStruct longVideo4;
        CommandTransLongVideoStruct longVideo5;
        CommandTransLongVideoStruct longVideo6;
        List<String> tag;
        CommandTransLongVideoStruct longVideo7;
        List<String> reward;
        CommandTransLongVideoStruct longVideo8;
        UrlStruct videoCover;
        List<String> urlListImpl;
        SchemaDetail schemeDetail = this.schema.getSchemeDetail();
        String str3 = "";
        if (schemeDetail == null || (longVideo8 = schemeDetail.getLongVideo()) == null || (videoCover = longVideo8.getVideoCover()) == null || (urlListImpl = videoCover.getUrlListImpl()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlListImpl)) == null) {
            str = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.m82));
        lightenImageRequestBuilderLoad.display();
        SchemaDetail schemeDetail2 = this.schema.getSchemeDetail();
        if (schemeDetail2 == null || (longVideo7 = schemeDetail2.getLongVideo()) == null || (reward = longVideo7.getReward()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) reward)) == null) {
            str2 = "";
        }
        SchemaDetail schemeDetail3 = this.schema.getSchemeDetail();
        if (schemeDetail3 == null || (longVideo6 = schemeDetail3.getLongVideo()) == null || (tag = longVideo6.getTag()) == null) {
            strRelease = "";
        } else {
            strRelease = "";
            for (String str4 : tag) {
                if (strRelease.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    if (str4 == null) {
                        str4 = "";
                    }
                    sb.append(str4);
                    strRelease = StringBuilderCache.release(sb);
                } else if (str4 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(' ');
                    sb2.append(str4);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        ShareService shareService = ShareProxyService.shareService();
        TextView textView = (TextView) findViewById(R.id.vyx);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SchemaDetail schemeDetail4 = this.schema.getSchemeDetail();
        if (schemeDetail4 == null || (longVideo5 = schemeDetail4.getLongVideo()) == null || (label = longVideo5.getLabel()) == null) {
            label = "";
        }
        SchemaDetail schemeDetail5 = this.schema.getSchemeDetail();
        if (schemeDetail5 == null || (longVideo4 = schemeDetail5.getLongVideo()) == null || (type = longVideo4.getType()) == null) {
            type = "";
        }
        shareService.generateSubtitleSpannable(textView, context, 10, label, type, strRelease, str2, "");
        TextView textView2 = (TextView) findViewById(R.id._1km_res_0x7f0ab36b);
        SchemaDetail schemeDetail6 = this.schema.getSchemeDetail();
        if (schemeDetail6 == null || (longVideo3 = schemeDetail6.getLongVideo()) == null || (score = longVideo3.getScore()) == null) {
            score = "";
        }
        textView2.setText(score);
        StringBuilder sb3 = StringBuilderCache.get();
        SchemaDetail schemeDetail7 = this.schema.getSchemeDetail();
        if (schemeDetail7 == null || (longVideo2 = schemeDetail7.getLongVideo()) == null || (videoTitle = longVideo2.getVideoTitle()) == null) {
            videoTitle = "";
        }
        sb3.append(videoTitle);
        SchemaDetail schemeDetail8 = this.schema.getSchemeDetail();
        if (schemeDetail8 != null && (longVideo = schemeDetail8.getLongVideo()) != null && (episodeNumber = longVideo.getEpisodeNumber()) != null) {
            str3 = episodeNumber;
        }
        sb3.append(str3);
        ((TextView) findViewById(R.id._2qm_res_0x7f0abaaa)).setText(StringBuilderCache.release(sb3));
        ReportTextView reportTextView = (ReportTextView) findViewById(R.id.v3a);
        if (reportTextView != null) {
            reportTextView.LJJ(this, this.type, this.tag, this.command, null, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_close), new DebounceOnClickListener() { // from class: X.0l8h
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                Schema schema = this.a.getSchema();
                LongVideoShareCommandDialog longVideoShareCommandDialog = this.a;
                C1350530l8i.LIZIZ("cross", schema, longVideoShareCommandDialog.tag, longVideoShareCommandDialog.type, null, "close");
                this.a.dismiss();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1jn_res_0x7f0ab343), new DebounceOnClickListener() { // from class: X.0l8f
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.dismiss();
                Schema schema = this.a.getSchema();
                LongVideoShareCommandDialog longVideoShareCommandDialog = this.a;
                C1350530l8i.LIZIZ("go", schema, longVideoShareCommandDialog.tag, longVideoShareCommandDialog.type, null, "open");
                this.a.openSchema(true);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.m82), new DebounceOnClickListener() { // from class: X.0l8g
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.dismiss();
                Schema schema = this.a.getSchema();
                LongVideoShareCommandDialog longVideoShareCommandDialog = this.a;
                C1350530l8i.LIZIZ("go", schema, longVideoShareCommandDialog.tag, longVideoShareCommandDialog.type, null, "open");
                this.a.openSchema(true);
            }
        });
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3373);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        initViews();
        setCanceledOnTouchOutside(false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public final void openSchema(boolean z) {
        if (z) {
            C1350530l8i.LIZIZ("go_lvideo", this.schema, this.tag, this.type, null, "open");
        }
        String schema = this.schema.getSchema();
        if (schema != null) {
            SmartRouter.buildRoute(getContext(), schema).open();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_LongVideoShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void parseCommonInfo(String str, HashMap<String, String> map) {
        if (str != null) {
            try {
                Map map2 = (Map) new Gson().fromJson(str, (Type) Map.class);
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.lon42", "pacomi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoShareCommandDialog(Context context, Schema schema, String type, String command, String tag) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.schema = schema;
        this.type = type;
        this.command = command;
        this.tag = tag;
    }
}
