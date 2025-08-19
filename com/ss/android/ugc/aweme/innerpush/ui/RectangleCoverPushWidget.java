package com.ss.android.ugc.aweme.innerpush.ui;

import X.C0X1P;
import X.C0XNL;
import X.C432050Gq8;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.data.AVInnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RectangleCoverPushWidget extends BaseBannerView {
    public AVInnerPushMessage curMessage;
    public boolean isClicked;
    public Function0<Unit> onAutoDismissed;
    public Function0<Unit> onClick;
    public Function1<? super Context, Unit> onShow;
    public Function0<Unit> onUserDissmiss;

    public boolean com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public int getBannerViewStyleLayoutRes() {
        return R.layout.__res_0x7f0d20b7;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public boolean isUsingDuxPush() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    private final void reset() {
        this.isClicked = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        Function1<? super Context, Unit> function1;
        Context context = getContext();
        if (context != null && (function1 = this.onShow) != null) {
            function1.invoke(context);
        }
        AVInnerPushMessage aVInnerPushMessage = this.curMessage;
        if (aVInnerPushMessage != null) {
            logInAppPushEvent(aVInnerPushMessage, "show");
        }
    }

    private final View buildCoverView(String str) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d20b8, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0h4_res_0x7f0aacac);
        if (TextUtils.isEmpty(str)) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.width = 0;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        Function0<Unit> function0;
        this.onClick = null;
        if (z) {
            AVInnerPushMessage aVInnerPushMessage = this.curMessage;
            if (aVInnerPushMessage != null) {
                logInAppPushEvent(aVInnerPushMessage, "slide_up");
            }
            Function0<Unit> function02 = this.onUserDissmiss;
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        if (this.isClicked || (function0 = this.onAutoDismissed) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        RectangleCoverPushContent rectangleCoverPushContent;
        Intrinsics.checkNotNullParameter(content, "content");
        if ((content instanceof RectangleCoverPushContent) && (rectangleCoverPushContent = (RectangleCoverPushContent) content) != null) {
            String coverUrl = rectangleCoverPushContent.getCoverUrl();
            String title = rectangleCoverPushContent.getTitle();
            String text = rectangleCoverPushContent.getText();
            String actionText = rectangleCoverPushContent.getActionText();
            if (coverUrl != null && coverUrl.length() != 0) {
                if ((title == null || title.length() == 0) && (text == null || text.length() == 0)) {
                    return;
                }
                reset();
                View customView = buildCoverView(coverUrl);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0X1P c0x1p = new C0X1P(context);
                setTitleAndText(c0x1p, title, text);
                if (C432050Gq8.LIZJ(actionText)) {
                    Intrinsics.checkNotNull(actionText);
                    Intrinsics.checkNotNullParameter(actionText, "actionText");
                    c0x1p.LJI = actionText;
                    c0x1p.LJFF = 2;
                }
                Intrinsics.checkNotNullParameter(customView, "customView");
                c0x1p.LIZLLL = customView;
                addView(c0x1p.LIZIZ(true));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(rectangleCoverPushContent.getCoverUrl());
                lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0h4_res_0x7f0aacac));
                lightenImageRequestBuilderLoad.display();
                this.onClick = new ALambdaS550S0200000_25(this, (RectangleCoverPushWidget) rectangleCoverPushContent.getOnConfirm(), (Function0<Unit>) 31);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.ui.RectangleCoverPushWidget$showBannerContent$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2__onClick$___twin___(View view) {
                        RectangleCoverPushWidget rectangleCoverPushWidget = this.this$0;
                        if (rectangleCoverPushWidget.isClicked) {
                            return;
                        }
                        rectangleCoverPushWidget.isClicked = true;
                        Function0<Unit> function0 = rectangleCoverPushWidget.onClick;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }

                    public static void com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RectangleCoverPushWidget$showBannerContent$2$2 rectangleCoverPushWidget$showBannerContent$2$2, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(rectangleCoverPushWidget$showBannerContent$2$2, view);
                        } else {
                            OperateMonitor.onClick(view, rectangleCoverPushWidget$showBannerContent$2$2.getClass().getName());
                            com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(rectangleCoverPushWidget$showBannerContent$2$2, view);
                        }
                    }

                    public static void com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RectangleCoverPushWidget$showBannerContent$2$2 rectangleCoverPushWidget$showBannerContent$2$2, View view) {
                        String simpleName;
                        rectangleCoverPushWidget$showBannerContent$2$2.com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(rectangleCoverPushWidget$showBannerContent$2$2.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ui.RectangleCoverPushWidget$showBannerContent$2$2", "com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget$showBannerContent$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                this.curMessage = rectangleCoverPushContent.getInnerPushMessage();
                this.onAutoDismissed = rectangleCoverPushContent.getOnAutoDismiss();
                this.onUserDissmiss = rectangleCoverPushContent.getOnUserDismiss();
                this.onShow = rectangleCoverPushContent.getOnShow();
            }
        }
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RectangleCoverPushWidget rectangleCoverPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(rectangleCoverPushWidget.com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, rectangleCoverPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ui.RectangleCoverPushWidget", "com_ss_android_ugc_aweme_innerpush_ui_RectangleCoverPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void logInAppPushEvent(AVInnerPushMessage aVInnerPushMessage, String str) {
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams(str, new LinkedHashMap(), "");
        Map<String, String> mob = aVInnerPushMessage.getMob();
        if (mob != null) {
            innerPushMobParams.setExtra(mob);
        }
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(innerPushMobParams, aVInnerPushMessage.getMessage());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitleAndText(X.C0X1P r2, java.lang.String r3, java.lang.String r4) {
        /*
            r1 = this;
            if (r3 == 0) goto L20
            int r0 = r3.length()
            if (r0 == 0) goto L16
            if (r4 == 0) goto L14
            int r0 = r4.length()
            if (r0 == 0) goto L14
            r2.LJ(r3, r4)
            return
        L14:
            if (r3 == 0) goto L20
        L16:
            int r0 = r3.length()
            if (r0 == 0) goto L20
            X.C0X1P.LJFF(r2, r3)
            return
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            X.C0X1P.LJFF(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.ui.RectangleCoverPushWidget.setTitleAndText(X.0X1P, java.lang.String, java.lang.String):void");
    }
}
