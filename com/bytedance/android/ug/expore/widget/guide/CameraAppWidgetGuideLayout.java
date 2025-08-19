package com.bytedance.android.ug.expore.widget.guide;

import X.C0XNL;
import X.C1068940doX;
import X.InterfaceC298390Bg2;
import Y.ACListenerS43S0100000_6;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.widget.guide.CameraAppWidgetFacade;
import com.bytedance.android.ug.expore.widget.guide.CameraAppWidgetGuideLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CameraAppWidgetGuideLayout extends FrameLayout {
    public View a;
    public InterfaceC298390Bg2 b;
    public String c;

    public final String getMEnterFrom() {
        return this.c;
    }

    public final InterfaceC298390Bg2 getWidgetGuideLayoutListener() {
        return this.b;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d061a, this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_g_res_0x7f0a785e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.0IER
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0IER.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0IER c0ier, View view) {
                    AppWidgetManager appWidgetManager;
                    String str;
                    CameraAppWidgetGuideLayout cameraAppWidgetGuideLayout = c0ier.a;
                    cameraAppWidgetGuideLayout.getClass();
                    Lazy lazy = CameraAppWidgetFacade.LIZ;
                    Context context = cameraAppWidgetGuideLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String enterFrom = cameraAppWidgetGuideLayout.c;
                    String str2 = "default";
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    String simpleName = null;
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("is_from_self", true);
                        bundle.putString("enter_from", enterFrom);
                        AppWidgetKey appWidgetKey = AppWidgetKey.CAMERA_APP_WIDGET;
                        if (CameraAppWidgetFacade.LIZ(appWidgetKey, context, bundle)) {
                            Intent intent = new Intent();
                            intent.setAction("com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED");
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 603979776);
                            AppWidgetUtils.LIZ.getClass();
                            AppWidgetUtils.LIZLLL().getClass();
                            Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(appWidgetKey);
                            if (clsLIZIZ != null && (appWidgetManager = AppWidgetManager.getInstance(context)) != null) {
                                ComponentName componentName = new ComponentName(context, (Class<?>) clsLIZIZ);
                                if (broadcast == null) {
                                    Intent intent2 = new Intent(context, (Class<?>) clsLIZIZ);
                                    intent2.setAction("com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED");
                                    broadcast = PendingIntent.getBroadcast(context, 0, intent2, 201326592);
                                    Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
                                }
                                boolean zRequestPinAppWidget = appWidgetManager.requestPinAppWidget(componentName, null, broadcast);
                                String string = bundle.getString("show_from", "default");
                                if (string != null) {
                                    str2 = string;
                                }
                                boolean zAreEqual = Intrinsics.areEqual(str2, "effect");
                                if (zRequestPinAppWidget) {
                                    if (!zAreEqual) {
                                        str = "camera";
                                    } else {
                                        str = "prop";
                                    }
                                    C1115980f2P.LIZJ(enterFrom, str);
                                    C0I3S.LJIIJJI(appWidgetKey, "add_pop", new Bundle());
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.gu.cam31", "ins2wid", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    InterfaceC298390Bg2 interfaceC298390Bg2 = cameraAppWidgetGuideLayout.b;
                    if (interfaceC298390Bg2 != null) {
                        interfaceC298390Bg2.onFinish();
                    }
                    C1115980f2P.LIZIZ(c0ier.a.getMEnterFrom(), "confirm");
                    C0I3S.LJIIIZ(AppWidgetKey.CAMERA_APP_WIDGET, "guide_pop", "confirm", new Bundle());
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c0ier.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.gu.CameraAppWidgetGuideLayout$onFinishInflate$1", "com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideLayout$onFinishInflate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 320));
        }
        View view2 = this.a;
        if (view2 != null) {
            C1068940doX.LIZ(view2);
        }
    }

    public final void setWidgetGuideLayoutListener(InterfaceC298390Bg2 interfaceC298390Bg2) {
        this.b = interfaceC298390Bg2;
    }

    public final void setMEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.gu.CameraAppWidgetGuideLayout", "com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraAppWidgetGuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "";
        setBackgroundColor(0);
    }
}
