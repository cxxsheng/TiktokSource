package com.bytedance.android.ug.legacy.material;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS47S0100000_10;
import Y.ADListenerS707S0100000_19;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MaterialRetryGuideDialog extends Dialog {
    public final String TAG;
    public String btnSchema;
    public String btnText;
    public String imageUrl;
    public Long initTime;
    public final Function0<Unit> onDismiss;
    public final Function0<Unit> onShow;
    public String openUrl;
    public String title;

    public void com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function0<Unit> getOnShow() {
        return this.onShow;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        reportAction("cancel");
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MaterialRetryGuideDialog materialRetryGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(materialRetryGuideDialog, false);
        }
        materialRetryGuideDialog.com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog__hide$___twin___();
    }

    public static void com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MaterialRetryGuideDialog materialRetryGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(materialRetryGuideDialog, true);
        }
        materialRetryGuideDialog.com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MaterialRetryGuideDialog materialRetryGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(materialRetryGuideDialog, false);
        }
        materialRetryGuideDialog.com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog__onStop$___twin___();
    }

    public final void reportAction(String str) {
        long jLongValue;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action", str);
        eventMapBuilderNewBuilder.appendParam("btn_schema", this.btnSchema);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Long l = this.initTime;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cost_time", jUptimeMillis - jLongValue);
        eventMapBuilderNewBuilder.appendParam("open_url", this.openUrl);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_ab_timeout_guide_dialog", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialRetryGuideDialog", "com.bytedance.android.ug.legacy.material.MaterialRetryGuideDialog", "reportAction", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        setCanceledOnTouchOutside(false);
        setContentView(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d23c6);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS707S0100000_19(this, 0));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Vuv
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.getOnShow().invoke();
                this.a.reportAction("show");
            }
        });
        RemoteImageView remoteImageView = (RemoteImageView) findViewById(com.ss.android.ugc.aweme.R.id.fca);
        if (remoteImageView != null) {
            FrescoHelper.bindImage(remoteImageView, this.imageUrl);
        }
        TextView textView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.vz6);
        if (textView != null) {
            textView.setText(this.title);
        }
        View viewFindViewById = findViewById(com.ss.android.ugc.aweme.R.id.cjk);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 959));
        }
        TextView textView2 = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.sj6);
        if (textView2 != null) {
            textView2.setText(this.btnText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS47S0100000_10(this, 3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkData(com.google.gson.JsonObject r8) {
        /*
            r7 = this;
            r6 = 0
            r5 = 0
            if (r8 == 0) goto L5
            goto L7
        L5:
            r0 = r5
            goto L13
        L7:
            java.lang.String r0 = "image_url"
            com.google.gson.JsonElement r0 = r8.get(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L5
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> La3
        L13:
            r7.imageUrl = r0     // Catch: java.lang.Throwable -> La3
            if (r8 == 0) goto L18
            goto L1a
        L18:
            r0 = r5
            goto L26
        L1a:
            java.lang.String r0 = "title"
            com.google.gson.JsonElement r0 = r8.get(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> La3
        L26:
            r7.title = r0     // Catch: java.lang.Throwable -> La3
            if (r8 == 0) goto L2b
            goto L2d
        L2b:
            r0 = r5
            goto L39
        L2d:
            java.lang.String r0 = "btn_text"
            com.google.gson.JsonElement r0 = r8.get(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L2b
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> La3
        L39:
            r7.btnText = r0     // Catch: java.lang.Throwable -> La3
            if (r8 == 0) goto L3e
            goto L40
        L3e:
            r0 = r5
            goto L4c
        L40:
            java.lang.String r0 = "btn_schema"
            com.google.gson.JsonElement r0 = r8.get(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L3e
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> La3
        L4c:
            r7.btnSchema = r0     // Catch: java.lang.Throwable -> La3
            if (r8 == 0) goto L51
            goto L53
        L51:
            r0 = r5
            goto L63
        L53:
            java.lang.String r0 = "init_time"
            com.google.gson.JsonElement r0 = r8.get(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L51
            long r0 = r0.getAsLong()     // Catch: java.lang.Throwable -> La3
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> La3
        L63:
            r7.initTime = r0     // Catch: java.lang.Throwable -> La3
            if (r8 == 0) goto L68
            goto L6a
        L68:
            r0 = r5
            goto L76
        L6a:
            java.lang.String r0 = "open_url"
            com.google.gson.JsonElement r0 = r8.get(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> La3
        L76:
            r7.openUrl = r0     // Catch: java.lang.Throwable -> La3
            java.lang.String r0 = r7.imageUrl     // Catch: java.lang.Throwable -> La3
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 != 0) goto L9a
            java.lang.String r0 = r7.title     // Catch: java.lang.Throwable -> La3
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 != 0) goto L9a
            java.lang.String r0 = r7.btnText     // Catch: java.lang.Throwable -> La3
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 != 0) goto L9a
            java.lang.String r0 = r7.btnSchema     // Catch: java.lang.Throwable -> La3
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 != 0) goto L9a
            r0 = 1
            goto L9b
        L9a:
            r0 = 0
        L9b:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> La3
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La3
            goto Lb6
        La3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.ug.leg.mat.mat28"
            java.lang.String r0 = "chd"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lb6:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lbd
            r5 = r1
        Lbd:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 == 0) goto Lc5
            boolean r6 = r5.booleanValue()
        Lc5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.material.MaterialRetryGuideDialog.checkData(com.google.gson.JsonObject):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialRetryGuideDialog(Context context, Function0<Unit> onShow, Function0<Unit> onDismiss) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.onShow = onShow;
        this.onDismiss = onDismiss;
        this.TAG = "MaterialRetryGuideDialog";
    }
}
