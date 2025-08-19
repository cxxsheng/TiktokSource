package com.bytedance.bdp.appbase.service.shortcut.dialog;

import X.C1261570ipE;
import X.C493480JGt;
import X.C818860VxZ;
import X.InterfaceC1658606Ur;
import Y.ACListenerS41S0100000_3;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShortCutConfirmDialog extends Dialog {
    public static final C493480JGt Companion = new Object() { // from class: X.0JGt
    };
    public final BdpAppContext appContext;
    public final InterfaceC1658606Ur listener;

    public void com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final InterfaceC1658606Ur getListener() {
        return this.listener;
    }

    public void com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog__onStart$___twin___() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 4);
        }
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        window.setBackgroundDrawable(null);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = DensityUtil.dip2px(getContext(), 282.0f);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
    }

    public final JSONObject getAboutInfo() {
        String appId = BdpAppInfoUtil.getInstance().getAppId();
        String appId2 = this.appContext.getAppInfo().getAppId();
        if (appId2 == null) {
            appId2 = "";
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://ma.zijieapi.com/api/apps/about?aid=");
        sb.append(appId);
        sb.append("&appid=");
        sb.append(appId2);
        sb.append("&ttcode=");
        sb.append(code.code);
        BdpResponse bdpResponse = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(getContext(), StringBuilderCache.release(sb), null, BdpRequest.FromSource.shortcut, this.appContext.getAppInfo().getSchemeInfo());
        if (!bdpResponse.isSuccessful()) {
            return null;
        }
        String strOptString = new JSONObject(bdpResponse.getStringBody()).optString("data");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return new JSONObject(SafetyUtil.AESDecrypt(code.i, code.v, strOptString));
    }

    private final void initContent() throws Resources.NotFoundException {
        String appName = this.appContext.getAppInfo().getAppName();
        if (appName.length() > 5) {
            String strSubstring = appName.substring(0, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append("...");
            appName = StringBuilderCache.release(sb);
        }
        ((TextView) findViewById(R.id.q16)).setText(appName);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.appContext.getAppInfo().getIcon(), findViewById(R.id.q15));
        bdpLoadImageOptions.bitmapAngle = UIUtils.dip2Px(getContext(), 10.0f);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), new BdpLoadImageOptions("https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/android/short_cut_bg.png", findViewById(R.id.qy8)));
        ((TextView) findViewById(R.id.q6x)).setText(getContext().getString(R.string.__res_0x7f110ce0, this.appContext.getAppInfo().getVersion()));
        String string = getContext().getResources().getString(R.string.__res_0x7f110cd9);
        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…app_m_shortcut_authority)");
        String string2 = getContext().getResources().getString(R.string.__res_0x7f110cde);
        Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…dpapp_m_shortcut_privacy)");
        String string3 = getContext().getString(R.string.__res_0x7f110cd8, string, string2);
        Intrinsics.checkNotNullExpressionValue(string3, "context.getString(R.stri…_str, authority, privacy)");
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#666666"));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string3);
        int length = string.length() + 3;
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0JGr
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#666666"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                TextView textView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                    textView.setHighlightColor(0);
                }
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(this.a.getAppContext().getCurrentActivity(), "https://aweme.snssdk.com/draft/douyin_agreement/4b946eba-cd9a-4717-bdab-47d6e85b18b0.html", "", true);
            }
        }, 3, length, 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, 3, length, 17);
        int i = length + 1;
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0JGs
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#666666"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                TextView textView;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                    textView.setHighlightColor(0);
                }
                ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(this.a.getAppContext().getCurrentActivity(), "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html", "", true);
            }
        }, i, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(foregroundColorSpan, i, spannableStringBuilder.length(), 17);
        TextView textView = (TextView) findViewById(R.id.q6v);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShortCutConfirmDialog shortCutConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shortCutConfirmDialog, false);
        }
        shortCutConfirmDialog.com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShortCutConfirmDialog shortCutConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shortCutConfirmDialog, true);
        }
        shortCutConfirmDialog.com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShortCutConfirmDialog shortCutConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shortCutConfirmDialog, false);
        }
        shortCutConfirmDialog.com_bytedance_bdp_appbase_service_shortcut_dialog_ShortCutConfirmDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d059e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q6y), new ACListenerS41S0100000_3(this, 262));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q6z), new ACListenerS41S0100000_3(this, 263));
        setCanceledOnTouchOutside(false);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 256));
        initContent();
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.06Us
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.getListener().cancel();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDynamicContent(org.json.JSONObject r6) {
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
            r0 = 2131390850(0x7f0a7182, float:1.8402283E38)
            android.view.View r3 = r5.findViewById(r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            android.content.Context r2 = r5.getContext()
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r4
            r0 = 2131823835(0x7f110cdb, float:1.928048E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r3.setText(r0)
        L3e:
            return
        L3f:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L56
            android.content.Context r1 = r5.getContext()
            r0 = 2131823812(0x7f110cc4, float:1.9280434E38)
            java.lang.String r4 = r1.getString(r0)
            java.lang.String r0 = "context.getString(R.string.bdpapp_m_personal)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            goto L21
        L56:
            java.lang.String r4 = ""
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.service.shortcut.dialog.ShortCutConfirmDialog.setDynamicContent(org.json.JSONObject):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShortCutConfirmDialog(BdpAppContext appContext, InterfaceC1658606Ur listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity, R.style.__res_0x7f12067e);
        this.appContext = appContext;
        this.listener = listener;
    }
}
