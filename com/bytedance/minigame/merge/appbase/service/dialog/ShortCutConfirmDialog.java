package com.bytedance.minigame.merge.appbase.service.dialog;

import X.C0XNL;
import X.C1261570ipE;
import X.C472780IZd;
import X.C482310Ip0;
import X.C818860VxZ;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.AbsAppInfoFinderCtxService;
import com.bytedance.minigame.merge.appbase.service.IAppInfoFinderResult;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmListener;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutEventReporter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShortCutConfirmDialog extends Dialog {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final MicroDownloadConfirmListener confirmListener;
    public final String from;

    public static final class Companion {
    }

    public void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final MicroDownloadConfirmListener getConfirmListener() {
        return this.confirmListener;
    }

    public final String getFrom() {
        return this.from;
    }

    public final boolean isFromExitPopup() {
        return Intrinsics.areEqual("exit_popups", this.from);
    }

    private final String getMiniApkVersion() {
        String version;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.BDP_STARK_MINI_APK.toString());
        if (jSONObjectLIZIZ == null || (version = jSONObjectLIZIZ.optString("micro_apk_version", "")) == null || version.length() == 0) {
            return "6.3.0";
        }
        Intrinsics.checkNotNullExpressionValue(version, "version");
        return version;
    }

    private final void reSizeDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawable(null);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.appContext.getAppInfo().isLandScape()) {
            if (attributes != null) {
                attributes.width = (int) UIUtils.dip2Px(context, 375.0f);
                attributes.height = -2;
            }
        } else if (attributes != null) {
            attributes.width = -1;
            attributes.height = -2;
        }
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    private final void initContent() throws Resources.NotFoundException {
        if (isFromExitPopup()) {
            findViewById(R.id.qxe).setVisibility(0);
            findViewById(R.id.qxg).setVisibility(8);
            if (!((ShortcutService) this.appContext.getService(ShortcutService.class)).isMiniApkEnabled(this.appContext.getAppInfo().getAppId())) {
                findViewById(R.id.qxj).setVisibility(8);
                findViewById(R.id.qxi).setVisibility(8);
                findViewById(R.id.qxb).setVisibility(8);
            }
        }
        this.appContext.getAppInfo().getVersion();
        String appName = this.appContext.getAppInfo().getAppName();
        String icon = this.appContext.getAppInfo().getIcon();
        ((TextView) findViewById(R.id.qxj)).setText(getMiniApkVersion());
        String string = getContext().getResources().getString(R.string.__res_0x7f115854);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…short_cut_agreement_str1)");
        String string2 = getContext().getResources().getString(R.string.__res_0x7f115855);
        Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr….mgl_short_cut_authority)");
        Intrinsics.checkNotNullExpressionValue(getContext().getResources().getString(R.string.__res_0x7f11585a), "context.resources.getStr…ng.mgl_short_cut_privacy)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        View viewFindViewById = findViewById(R.id.qtx);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), new BdpLoadImageOptions("https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/android/short_cut_bg.png", viewFindViewById));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.initContent.1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                TextView textView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(ShortCutConfirmDialog.this.getAppContext().getCurrentActivity(), ((ShortcutConfigService) BdpManager.getInst().getService(ShortcutConfigService.class)).getAuthority(), "", true);
                if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                    textView.setHighlightColor(0);
                }
            }
        }, 0, string2.length(), 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, string2.length(), 17);
        int length = string2.length() + 1;
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.initContent.2
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                TextView textView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                    textView.setHighlightColor(0);
                }
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(ShortCutConfirmDialog.this.getAppContext().getCurrentActivity(), ((ShortcutConfigService) BdpManager.getInst().getService(ShortcutConfigService.class)).getPrivacy(), "", true);
            }
        }, length, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        ((TextView) findViewById(R.id.qxc)).setText(spannableStringBuilder);
        ((TextView) findViewById(R.id.qxc)).setMovementMethod(LinkMovementMethod.getInstance());
        if (appName.length() > 5) {
            String strSubstring = appName.substring(0, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append("...");
            appName = StringBuilderCache.release(sb);
        }
        ((TextView) findViewById(R.id.qur)).setText(appName);
        View viewFindViewById2 = findViewById(R.id.quq);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(icon, viewFindViewById2);
        bdpLoadImageOptions.bitmapAngle = UIUtils.dip2Px(getContext(), 10.0f);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
    }

    public static void INVOKESPECIAL_com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShortCutConfirmDialog shortCutConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shortCutConfirmDialog, false);
        }
        shortCutConfirmDialog.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShortCutConfirmDialog shortCutConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shortCutConfirmDialog, true);
        }
        shortCutConfirmDialog.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShortCutConfirmDialog shortCutConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shortCutConfirmDialog, false);
        }
        shortCutConfirmDialog.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog__onStop$___twin___();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateContent(org.json.JSONObject r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L3e
            java.lang.String r0 = "is_corp"
            boolean r1 = r6.optBoolean(r0)
            java.lang.String r0 = "corp_name"
            java.lang.String r4 = r6.optString(r0)
            java.lang.String r0 = "id_name"
            java.lang.String r0 = r6.optString(r0)
            if (r1 == 0) goto L3f
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L56
            java.lang.String r0 = "corpName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        L21:
            r0 = 2131390473(0x7f0a7009, float:1.8401518E38)
            android.view.View r3 = r5.findViewById(r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            android.content.Context r2 = r5.getContext()
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r4
            r0 = 2131843158(0x7f115856, float:1.9319673E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r3.setText(r0)
        L3e:
            return
        L3f:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L56
            android.content.Context r1 = r5.getContext()
            r0 = 2131843161(0x7f115859, float:1.9319679E38)
            java.lang.String r4 = r1.getString(r0)
            java.lang.String r0 = "context.getString(R.string.mgl_short_cut_personal)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            goto L21
        L56:
            java.lang.String r4 = ""
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.updateContent(org.json.JSONObject):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 4);
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        setContentView(R.layout.__res_0x7f0d248b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qxg), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1__onClick$___twin___(View view) {
                ShortCutConfirmDialog.this.dismiss();
                ShortCutConfirmDialog.this.getConfirmListener().sure();
                ShortcutEventReporter.reportMicroDownloadClick(ShortCutConfirmDialog.this.getAppContext(), "confirm");
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2429431 viewOnClickListenerC2429431, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429431, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2429431.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429431, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2429431 viewOnClickListenerC2429431, View view) {
                String simpleName;
                viewOnClickListenerC2429431.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2429431.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.di.ShortCutConfirmDialog$onCreate$1", "com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qxh), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.onCreate.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2__onClick$___twin___(View view) {
                ShortCutConfirmDialog.this.dismiss();
                ShortCutConfirmDialog.this.getConfirmListener().cancel();
                if (ShortCutConfirmDialog.this.isFromExitPopup()) {
                    C482310Ip0.LJIIZILJ(ShortCutConfirmDialog.this.getAppContext(), "download", "close", "", -1, "");
                } else {
                    ShortcutEventReporter.reportMicroDownloadClick(ShortCutConfirmDialog.this.getAppContext(), "cancel");
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2429442 viewOnClickListenerC2429442, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429442, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2429442.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2429442, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2429442 viewOnClickListenerC2429442, View view) {
                String simpleName;
                viewOnClickListenerC2429442.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2429442.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.di.ShortCutConfirmDialog$onCreate$2", "com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qxd), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.onCreate.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3__onClick$___twin___(View view) {
                ShortCutConfirmDialog.this.dismiss();
                ShortCutConfirmDialog.this.getConfirmListener().sure();
                C482310Ip0.LJIIZILJ(ShortCutConfirmDialog.this.getAppContext(), "download", "desktop", "", -1, "");
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.di.ShortCutConfirmDialog$onCreate$3", "com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qxf), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.onCreate.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4__onClick$___twin___(View view) {
                ShortCutConfirmDialog.this.dismiss();
                ShortCutConfirmDialog.this.getConfirmListener().exit();
                C482310Ip0.LJIIZILJ(ShortCutConfirmDialog.this.getAppContext(), "download", "exit", "", -1, "");
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.di.ShortCutConfirmDialog$onCreate$4", "com_bytedance_minigame_merge_appbase_service_dialog_ShortCutConfirmDialog$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        reSizeDialog();
        setCanceledOnTouchOutside(false);
        initContent();
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        AbsAppInfoFinderCtxService absAppInfoFinderCtxService = (AbsAppInfoFinderCtxService) this.appContext.getService(AbsAppInfoFinderCtxService.class);
        if (absAppInfoFinderCtxService != null) {
            absAppInfoFinderCtxService.findAppInfo(this.appContext.getAppInfo().getAppId(), code, new IAppInfoFinderResult() { // from class: com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog.onCreate.5
                @Override // com.bytedance.minigame.merge.appbase.service.IAppInfoFinderResult
                public void onResult(boolean z, JSONObject jSONObject) {
                    ShortCutConfirmDialog.this.updateContent(jSONObject);
                }
            });
        }
        if (isFromExitPopup()) {
            C482310Ip0.LJIJ(this.appContext, "download");
        } else {
            ShortcutEventReporter.reportMicroDownloadShow(this.appContext);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShortCutConfirmDialog(BdpAppContext appContext, MicroDownloadConfirmListener confirmListener, String from) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(confirmListener, "confirmListener");
        Intrinsics.checkNotNullParameter(from, "from");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity);
        this.appContext = appContext;
        this.confirmListener = confirmListener;
        this.from = from;
    }
}
