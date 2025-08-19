package com.tt.miniapp.permission;

import X.C0XNL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AuthDialogUtil {
    public static final AuthDialogUtil INSTANCE = new AuthDialogUtil();

    /* loaded from: classes30.dex */
    public static final class DialogStyle {
        public final int maxHeight;
        public final int maxWidth;

        public final int getMaxHeight() {
            return this.maxHeight;
        }

        public final int getMaxWidth() {
            return this.maxWidth;
        }

        public DialogStyle(int i, int i2) {
            this.maxWidth = i;
            this.maxHeight = i2;
        }
    }

    @JvmStatic
    public static final DialogStyle getAdjustMultiPermissionDialogStyle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getResources().getConfiguration();
        return new DialogStyle(-1, (int) (DevicesUtil.getScreenHeight(context) * 0.6f));
    }

    @JvmStatic
    public static final DialogStyle getAdjustSubscribeMsgPermissionDialogStyle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getResources().getConfiguration();
        return new DialogStyle(-1, (int) (DevicesUtil.getScreenHeight(context) * 0.6f));
    }

    @JvmStatic
    public static final Dialog generatePermissionDialog(BdpAppContext context, final Activity activity, View contentView, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        final int i = R.style.__res_0x7f1204d1;
        WindowAdapterDialog windowAdapterDialog = new WindowAdapterDialog(activity, i) { // from class: com.tt.miniapp.permission.AuthDialogUtil$generatePermissionDialog$permissionDialog$1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog
            public boolean immediateCallback() {
                return true;
            }
        };
        windowAdapterDialog.setContentView(contentView);
        windowAdapterDialog.setCanceledOnTouchOutside(z);
        windowAdapterDialog.setCancelable(false);
        Window window = windowAdapterDialog.getWindow();
        if (window != null) {
            window.setLayout(WindowAdapterUtil.getScreenAvailableWidth(activity), -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.microapp_i_BottomDialogAnimation);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0602cd));
        }
        return windowAdapterDialog;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [android.app.Dialog, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, com.tt.miniapp.permission.AuthDialogUtil$generateAgreementConfirmDialog$1] */
    @JvmStatic
    public static final WindowAdapterDialog generateAgreementConfirmDialog(Activity activity, BdpAppContext appContext, SpannableString agreementSpan, final Function1<? super Boolean, Unit> onConfirmResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(agreementSpan, "agreementSpan");
        Intrinsics.checkNotNullParameter(onConfirmResult, "onConfirmResult");
        final ?? r3 = new WindowAdapterDialog(activity, R.style.__res_0x7f1204d1) { // from class: com.tt.miniapp.permission.AuthDialogUtil.generateAgreementConfirmDialog.1
        };
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d056a, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.brm), new View.OnClickListener() { // from class: com.tt.miniapp.permission.AuthDialogUtil$generateAgreementConfirmDialog$2$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1__onClick$___twin___(View view) {
                onConfirmResult.invoke(Boolean.TRUE);
                dismiss();
            }

            public static void com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AuthDialogUtil$generateAgreementConfirmDialog$2$1$1 authDialogUtil$generateAgreementConfirmDialog$2$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(authDialogUtil$generateAgreementConfirmDialog$2$1$1, view);
                } else {
                    OperateMonitor.onClick(view, authDialogUtil$generateAgreementConfirmDialog$2$1$1.getClass().getName());
                    com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(authDialogUtil$generateAgreementConfirmDialog$2$1$1, view);
                }
            }

            public static void com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AuthDialogUtil$generateAgreementConfirmDialog$2$1$1 authDialogUtil$generateAgreementConfirmDialog$2$1$1, View view) {
                String simpleName;
                authDialogUtil$generateAgreementConfirmDialog$2$1$1.com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(authDialogUtil$generateAgreementConfirmDialog$2$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.AuthDialogUtil$generateAgreementConfirmDialog$2$1$1", "com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bro), new View.OnClickListener() { // from class: com.tt.miniapp.permission.AuthDialogUtil$generateAgreementConfirmDialog$2$1$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2__onClick$___twin___(View view) {
                onConfirmResult.invoke(Boolean.FALSE);
                dismiss();
            }

            public static void com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AuthDialogUtil$generateAgreementConfirmDialog$2$1$2 authDialogUtil$generateAgreementConfirmDialog$2$1$2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(authDialogUtil$generateAgreementConfirmDialog$2$1$2, view);
                } else {
                    OperateMonitor.onClick(view, authDialogUtil$generateAgreementConfirmDialog$2$1$2.getClass().getName());
                    com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(authDialogUtil$generateAgreementConfirmDialog$2$1$2, view);
                }
            }

            public static void com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AuthDialogUtil$generateAgreementConfirmDialog$2$1$2 authDialogUtil$generateAgreementConfirmDialog$2$1$2, View view) {
                String simpleName;
                authDialogUtil$generateAgreementConfirmDialog$2$1$2.com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(authDialogUtil$generateAgreementConfirmDialog$2$1$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.AuthDialogUtil$generateAgreementConfirmDialog$2$1$2", "com_tt_miniapp_permission_AuthDialogUtil$generateAgreementConfirmDialog$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.brn);
        textView.setText(agreementSpan);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f060455));
        r3.setContentView(viewInflate);
        r3.setCanceledOnTouchOutside(false);
        r3.setCancelable(false);
        Window window = r3.getWindow();
        if (window != null) {
            window.setLayout(WindowAdapterUtil.getScreenAvailableWidth(activity), -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.microapp_i_BottomDialogAnimation);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0602cd));
        }
        return r3;
    }

    public final void appendAgreementSpan(SpannableStringBuilder spannableStringBuilder, final Activity activity, String miniAppName, String str, final Function0<Unit> onAgreementClick) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "spannableStringBuilder");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(miniAppName, "miniAppName");
        Intrinsics.checkNotNullParameter(onAgreementClick, "onAgreementClick");
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(miniAppName);
            sb.append(UIUtils.getString(activity.getApplicationContext(), R.string.__res_0x7f110c7f));
            str = StringBuilderCache.release(sb);
        }
        SpannableString spannableStringValueOf = SpannableString.valueOf(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ClickableSpan() { // from class: com.tt.miniapp.permission.AuthDialogUtil.appendAgreementSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                onAgreementClick.invoke();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f060439));
                ds.setUnderlineText(false);
            }
        }, 0, str.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableStringValueOf);
    }
}
