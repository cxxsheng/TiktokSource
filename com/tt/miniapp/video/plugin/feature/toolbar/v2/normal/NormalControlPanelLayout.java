package com.tt.miniapp.video.plugin.feature.toolbar.v2.normal;

import X.C0XNL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NormalControlPanelLayout extends FrameLayout {
    public boolean isShowing;
    public List<PanelData> mPanelDataList;
    public final LinearLayout mRoot;
    public VideoSpeedControlPanel.OnDismissListener onDismissListener;

    public boolean com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class PanelData {
        public final String primaryText;
        public final Float primaryTextSize;
        public final String secondaryText;
        public final String tertiaryText;
        public final Object value;

        public final PanelData copy(Object value, String str, Float f, String str2, String str3) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new PanelData(value, str, f, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PanelData)) {
                return false;
            }
            PanelData panelData = (PanelData) obj;
            return Intrinsics.areEqual(this.value, panelData.value) && Intrinsics.areEqual(this.primaryText, panelData.primaryText) && Intrinsics.areEqual((Object) this.primaryTextSize, (Object) panelData.primaryTextSize) && Intrinsics.areEqual(this.secondaryText, panelData.secondaryText) && Intrinsics.areEqual(this.tertiaryText, panelData.tertiaryText);
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            String str = this.primaryText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Float f = this.primaryTextSize;
            int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
            String str2 = this.secondaryText;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tertiaryText;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PanelData(value=");
            sb.append(this.value);
            sb.append(", primaryText=");
            sb.append(this.primaryText);
            sb.append(", primaryTextSize=");
            sb.append(this.primaryTextSize);
            sb.append(", secondaryText=");
            sb.append(this.secondaryText);
            sb.append(", tertiaryText=");
            sb.append(this.tertiaryText);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getPrimaryText() {
            return this.primaryText;
        }

        public final Float getPrimaryTextSize() {
            return this.primaryTextSize;
        }

        public final String getSecondaryText() {
            return this.secondaryText;
        }

        public final String getTertiaryText() {
            return this.tertiaryText;
        }

        public final Object getValue() {
            return this.value;
        }

        public PanelData(Object value, String str, Float f, String str2, String str3) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.primaryText = str;
            this.primaryTextSize = f;
            this.secondaryText = str2;
            this.tertiaryText = str3;
        }
    }

    public final VideoSpeedControlPanel.OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public final void dismiss() {
        this.isShowing = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mRoot);
        this.mRoot.setVisibility(8);
        VideoSpeedControlPanel.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void setOnDismissListener(VideoSpeedControlPanel.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    public final void setShowing(boolean z) {
        this.isShowing = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalControlPanelLayout(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewTakeVideoLayout = PreloadVideoMgr.INSTANCE.takeVideoLayout(R.layout.__res_0x7f0d24e8);
        if (viewTakeVideoLayout != null) {
            addView(viewTakeVideoLayout);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d24e8, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.microa…mal_control_panel_layout)");
        this.mRoot = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static boolean com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NormalControlPanelLayout normalControlPanelLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(normalControlPanelLayout.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, normalControlPanelLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.nor.NormalControlPanelLayout", "com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void applyData(View view, PanelData panelData) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        String primaryText = panelData.getPrimaryText();
        if (primaryText != null && view != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._20b_res_0x7f0abc32)) != null) {
            textView4.setVisibility(0);
            textView4.setText(primaryText);
        }
        Float primaryTextSize = panelData.getPrimaryTextSize();
        if (primaryTextSize != null) {
            float fFloatValue = primaryTextSize.floatValue();
            if (view != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._20b_res_0x7f0abc32)) != null) {
                textView3.setTextSize(2, fFloatValue);
            }
        }
        String secondaryText = panelData.getSecondaryText();
        if (secondaryText != null && view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._29f_res_0x7f0abda3)) != null) {
            textView2.setVisibility(0);
            textView2.setText(secondaryText);
        }
        String tertiaryText = panelData.getTertiaryText();
        if (tertiaryText != null && view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3d__res_0x7f0abf04)) != null) {
            textView.setVisibility(0);
            textView.setText(tertiaryText);
        }
    }

    public final void show(List<PanelData> panelDataList, Object selected, final Function1<Object, Unit> callback) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(panelDataList, "panelDataList");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.isShowing = true;
        this.mPanelDataList = panelDataList;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mRoot);
        this.mRoot.setVisibility(0);
        for (final PanelData panelData : panelDataList) {
            if (Intrinsics.areEqual(panelData.getValue(), selected)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24df, this.mRoot, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24de, this.mRoot, false);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.v2.normal.NormalControlPanelLayout.show.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1__onClick$___twin___(View view) {
                    callback.invoke(panelData.getValue());
                    this.dismiss();
                }

                public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.v2.nor.NormalControlPanelLayout$show$1", "com_tt_miniapp_video_plugin_feature_toolbar_v2_normal_NormalControlPanelLayout$show$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            applyData(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, panelData);
            this.mRoot.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }
}
