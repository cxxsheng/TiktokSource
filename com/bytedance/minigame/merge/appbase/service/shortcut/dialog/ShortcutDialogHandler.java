package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ShortcutDialogHandler {

    /* loaded from: classes23.dex */
    public interface CallBackListener {
        void cancel();

        void confirm();

        void mobEvent();
    }

    public static boolean hasContent(DialogConfig dialogConfig) {
        MultiSpanView multiSpanView;
        if (dialogConfig == null || (multiSpanView = dialogConfig.content) == null || multiSpanView.getSpans() == null || multiSpanView.getSpans().isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean hasTitle(DialogConfig dialogConfig) {
        SingleSpanView singleSpanView;
        TextSpan span;
        if (dialogConfig == null || (singleSpanView = dialogConfig.title) == null || (span = singleSpanView.getSpan()) == null || TextUtils.isEmpty(span.getText())) {
            return false;
        }
        return true;
    }

    public static Dialog showDialogByConfig(DialogConfig dialogConfig, CallBackListener callBackListener) {
        int i;
        int i2;
        WindowManager.LayoutParams attributes;
        if (dialogConfig == null) {
            return null;
        }
        Context context = dialogConfig.context;
        if (!(context instanceof Activity)) {
            return null;
        }
        if (callBackListener != null) {
            callBackListener.mobEvent();
        }
        boolean zHasTitle = hasTitle(dialogConfig);
        boolean zHasContent = hasContent(dialogConfig);
        if (!zHasTitle && !zHasContent) {
            return null;
        }
        Dialog dialog = new Dialog(context, R.style.mgl_i_dialog);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d255b, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nre);
        ScrollView scrollView = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.np__res_0x7f0a5c08);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nno);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqx);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqv);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqw);
        SingleSpanView singleSpanView = dialogConfig.title;
        dialogConfig.applySpan(textView, singleSpanView.getSpan());
        if (singleSpanView.isVisibility()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        textView.setGravity(singleSpanView.getAlign());
        MultiSpanView multiSpanView = dialogConfig.content;
        dialogConfig.applySpans(textView2, multiSpanView.getSpans());
        if (multiSpanView.isVisibility()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView2.setVisibility(i2);
        textView2.setGravity(multiSpanView.getAlign());
        adjustTitleAndContent(context, viewInflate, textView, scrollView, linearLayout, textView2, zHasTitle, zHasContent);
        dialogConfig.applySpan(textView4, dialogConfig.okBtn.getSpan());
        dialogConfig.applySpan(textView3, dialogConfig.cancelBtn.getSpan());
        initShortcutAnim(callBackListener, dialog, viewInflate, textView3, textView4);
        Window window = dialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 17;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        return dialog;
    }

    public static void initShortcutAnim(final CallBackListener callBackListener, final Dialog dialog, View view, TextView textView, TextView textView2) {
        ShortCutCubicBezierInterpolator shortCutCubicBezierInterpolator = new ShortCutCubicBezierInterpolator(0.14d, 1.0d, 0.34d, 1.0d);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f).setDuration(350L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f).setDuration(350L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(100L);
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(duration3).with(duration).with(duration2);
        animatorSet.setInterpolator(shortCutCubicBezierInterpolator);
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                animatorSet.start();
            }
        });
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f).setDuration(450L);
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(150L);
        TimonTransmit.android_animation_Animator_addListener(duration6, new AnimatorListenerAdapter() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.2.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        dialog.dismiss();
                    }
                });
            }
        });
        final AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(duration6).with(duration4).with(duration5);
        animatorSet2.setInterpolator(shortCutCubicBezierInterpolator);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3__onClick$___twin___(View view2) {
                CallBackListener callBackListener2 = callBackListener;
                if (callBackListener2 != null) {
                    callBackListener2.confirm();
                }
                animatorSet2.start();
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass3.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                anonymousClass3.com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.di.ShortcutDialogHandler$3", "com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4__onClick$___twin___(View view2) {
                CallBackListener callBackListener2 = callBackListener;
                if (callBackListener2 != null) {
                    callBackListener2.cancel();
                }
                animatorSet2.start();
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass4.getClass().getName());
                    com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view2);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view2) {
                String simpleName;
                anonymousClass4.com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.di.ShortcutDialogHandler$4", "com_bytedance_minigame_merge_appbase_service_shortcut_dialog_ShortcutDialogHandler$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void adjustTitleAndContent(final Context context, final View view, final TextView textView, final ScrollView scrollView, final LinearLayout linearLayout, final TextView textView2, boolean z, boolean z2) {
        if (!z) {
            textView.setVisibility(8);
        }
        if (!z2) {
            textView2.setVisibility(8);
        }
        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.dialog.ShortcutDialogHandler.5.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        int iPx2dip = UIUtils.px2dip(context, view.getMeasuredHeight());
                        int iPx2dip2 = UIUtils.px2dip(context, linearLayout.getMeasuredHeight());
                        int lineCount = textView.getLineCount();
                        int lineCount2 = textView2.getLineCount();
                        if (lineCount >= 1) {
                            if (lineCount2 == 0) {
                                ScrollView scrollView2 = scrollView;
                                scrollView2.setPadding(scrollView2.getPaddingLeft(), 0, scrollView.getPaddingRight(), scrollView.getPaddingBottom());
                                int iPx2dip3 = ((iPx2dip - iPx2dip2) - UIUtils.px2dip(context, (textView.getMeasuredHeight() - textView.getPaddingTop()) - textView.getPaddingBottom())) / 2;
                                TextView textView3 = textView;
                                float f = iPx2dip3;
                                textView3.setPadding(textView3.getPaddingLeft(), (int) UIUtils.dip2Px(context, f), textView.getPaddingRight(), (int) UIUtils.dip2Px(context, f));
                                return;
                            }
                            return;
                        }
                        if (lineCount != 0) {
                            return;
                        }
                        if (lineCount2 != 1 && lineCount2 != 2) {
                            return;
                        }
                        ScrollView scrollView3 = scrollView;
                        scrollView3.setPadding(scrollView3.getPaddingLeft(), 0, scrollView.getPaddingRight(), scrollView.getPaddingBottom());
                        int iPx2dip4 = ((iPx2dip - iPx2dip2) - UIUtils.px2dip(context, (textView2.getMeasuredHeight() - textView2.getPaddingTop()) - textView2.getPaddingBottom())) / 2;
                        TextView textView4 = textView2;
                        float f2 = iPx2dip4;
                        textView4.setPadding(textView4.getPaddingLeft(), (int) UIUtils.dip2Px(context, f2), textView2.getPaddingRight(), (int) UIUtils.dip2Px(context, f2));
                    }
                });
            }
        });
    }
}
