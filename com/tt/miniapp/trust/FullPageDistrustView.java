package com.tt.miniapp.trust;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.ui.statusbar.StatusBarManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class FullPageDistrustView extends RelativeLayout {
    public final DistrustedCallback distrustedCallback;
    public final ArrayList<String> fullPageTitleAndContent;
    public final String intercept_task_id;
    public final boolean isV3;
    public final String mpName;
    public final SchemaInfo schemaInfo;
    public final int trustLevel;
    public final String version;

    public boolean com_tt_miniapp_trust_FullPageDistrustView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_trust_FullPageDistrustView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final DistrustedCallback getDistrustedCallback() {
        return this.distrustedCallback;
    }

    public final ArrayList<String> getFullPageTitleAndContent() {
        return this.fullPageTitleAndContent;
    }

    public final String getIntercept_task_id() {
        return this.intercept_task_id;
    }

    public final String getMpName() {
        return this.mpName;
    }

    public final SchemaInfo getSchemaInfo() {
        return this.schemaInfo;
    }

    public final int getTrustLevel() {
        return this.trustLevel;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean isV3() {
        return this.isV3;
    }

    private final void initContainerView() throws Throwable {
        String str;
        String str2;
        String str3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d011a, this, true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding(0, StatusBarManager.getStatusBarHeight(getContext()), 0, 0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jog);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) text;
        ArrayList<String> arrayList = this.fullPageTitleAndContent;
        if (arrayList == null || arrayList.size() < 1 || (str = arrayList.get(0)) == null) {
            str = str4;
        }
        String str5 = this.mpName;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        textView.setText(StringsKt__StringsJVMKt.replace$default(str, "mp_name", str5, false, 4, (Object) null));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.joh);
        CharSequence text2 = textView2.getText();
        Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type kotlin.String");
        String str7 = (String) text2;
        ArrayList<String> arrayList2 = this.fullPageTitleAndContent;
        if (arrayList2 == null || arrayList2.size() < 2 || (str2 = arrayList2.get(1)) == null) {
            str2 = str7;
        }
        String str8 = this.mpName;
        if (str8 == null) {
            str8 = "";
        }
        textView2.setText(StringsKt__StringsJVMKt.replace$default(str2, "mp_name", str8, false, 4, (Object) null));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jod);
        CharSequence text3 = textView3.getText();
        Intrinsics.checkNotNull(text3, "null cannot be cast to non-null type kotlin.String");
        String str9 = (String) text3;
        ArrayList<String> arrayList3 = this.fullPageTitleAndContent;
        if (arrayList3 == null || arrayList3.size() < 3 || (str3 = arrayList3.get(2)) == null) {
            str3 = str9;
        }
        String str10 = this.mpName;
        if (str10 != null) {
            str6 = str10;
        }
        textView3.setText(StringsKt__StringsJVMKt.replace$default(str3, "mp_name", str6, false, 4, (Object) null));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.joe);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.trust.FullPageDistrustView.initContainerView.7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7__onClick$___twin___(View view) {
                    Context context = FullPageDistrustView.this.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    activity.finish();
                    activity.overridePendingTransition(0, R.anim.microapp_i_slide_out_right);
                    TrustEventHelper.INSTANCE.mpH5ReminderCloseClick(FullPageDistrustView.this.getSchemaInfo(), FullPageDistrustView.this.getTrustLevel(), FullPageDistrustView.this.getMpName(), FullPageDistrustView.this.getIntercept_task_id(), FullPageDistrustView.this.getVersion(), FullPageDistrustView.this.isV3());
                }

                public static void com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass7 anonymousClass7, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass7, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass7.getClass().getName());
                        com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass7, view);
                    }
                }

                public static void com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass7 anonymousClass7, View view) {
                    String simpleName;
                    anonymousClass7.com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass7.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.FullPageDistrustView$initContainerView$7", "com_tt_miniapp_trust_FullPageDistrustView$initContainerView$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jof);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.trust.FullPageDistrustView.initContainerView.8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8__onClick$___twin___(View view) {
                    DistrustedCallback distrustedCallback = FullPageDistrustView.this.getDistrustedCallback();
                    if (distrustedCallback != null) {
                        distrustedCallback.distrustedUIContent(true, Boolean.valueOf(FullPageDistrustView.this.isV3()), null);
                    }
                    Context context = FullPageDistrustView.this.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    ((Activity) context).finish();
                    TrustEventHelper.INSTANCE.mpH5ReminderContinueClick(FullPageDistrustView.this.getSchemaInfo(), FullPageDistrustView.this.getTrustLevel(), FullPageDistrustView.this.getMpName(), FullPageDistrustView.this.getIntercept_task_id(), FullPageDistrustView.this.getVersion(), FullPageDistrustView.this.isV3());
                }

                public static void com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass8 anonymousClass8, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass8, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass8.getClass().getName());
                        com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass8, view);
                    }
                }

                public static void com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass8 anonymousClass8, View view) {
                    String simpleName;
                    anonymousClass8.com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass8.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.FullPageDistrustView$initContainerView$8", "com_tt_miniapp_trust_FullPageDistrustView$initContainerView$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static boolean com_tt_miniapp_trust_FullPageDistrustView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FullPageDistrustView fullPageDistrustView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(fullPageDistrustView.com_tt_miniapp_trust_FullPageDistrustView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, fullPageDistrustView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tru.FullPageDistrustView", "com_tt_miniapp_trust_FullPageDistrustView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullPageDistrustView(Activity context, int i, ArrayList<String> arrayList, SchemaInfo schemaInfo, String str, DistrustedCallback distrustedCallback, String str2, String str3, boolean z) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.trustLevel = i;
        this.fullPageTitleAndContent = arrayList;
        this.schemaInfo = schemaInfo;
        this.mpName = str;
        this.distrustedCallback = distrustedCallback;
        this.intercept_task_id = str2;
        this.version = str3;
        this.isV3 = z;
        setGravity(1);
        setBackgroundColor(-1);
        initContainerView();
    }
}
