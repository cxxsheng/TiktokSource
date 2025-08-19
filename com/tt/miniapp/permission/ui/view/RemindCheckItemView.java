package com.tt.miniapp.permission.ui.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RemindCheckItemView extends ConstraintLayout implements CompoundButton.OnCheckedChangeListener {
    public final CheckBox checkBox;
    public OnCheckedChangedListener onCheckedChangeListener;
    public final TextView tvName;

    public interface OnCheckedChangedListener {
        void onCheckedChanged(RemindCheckItemView remindCheckItemView, boolean z);
    }

    public boolean com_tt_miniapp_permission_ui_view_RemindCheckItemView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_permission_ui_view_RemindCheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean isChecked() {
        return this.checkBox.isChecked();
    }

    private final void initCheckbox() {
        int i;
        int i2;
        TextView textView = this.tvName;
        if (this.checkBox.isChecked() && this.checkBox.isEnabled()) {
            i = R.string.__res_0x7f110c6a;
        } else {
            i = R.string.__res_0x7f110c69;
        }
        textView.setText(i);
        TextView textView2 = this.tvName;
        if (this.checkBox.isEnabled()) {
            if (this.checkBox.isChecked()) {
                i2 = R.color.__res_0x7f0602ad;
            } else {
                i2 = R.color.__res_0x7f060450;
            }
        } else {
            i2 = R.color.__res_0x7f060443;
        }
        textView2.setTextColor(ResUtils.getColor(i2));
    }

    public final void setChecked(boolean z) {
        this.checkBox.setChecked(z);
    }

    public final void setOnCheckedChangeListener(OnCheckedChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onCheckedChangeListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemindCheckItemView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setCheckable(boolean z) {
        this.checkBox.setEnabled(z);
        if (!z) {
            this.checkBox.setChecked(false);
        }
        initCheckbox();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemindCheckItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_permission_ui_view_RemindCheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RemindCheckItemView remindCheckItemView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(remindCheckItemView.com_tt_miniapp_permission_ui_view_RemindCheckItemView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, remindCheckItemView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.v.RemindCheckItemView", "com_tt_miniapp_permission_ui_view_RemindCheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i;
        int i2;
        TextView textView = this.tvName;
        boolean z2 = true;
        if (z && compoundButton != null && compoundButton.isEnabled()) {
            i = R.string.__res_0x7f110c6a;
        } else {
            i = R.string.__res_0x7f110c69;
        }
        textView.setText(i);
        TextView textView2 = this.tvName;
        if (compoundButton != null && compoundButton.isEnabled()) {
            if (z) {
                i2 = R.color.__res_0x7f0602ad;
            } else {
                i2 = R.color.__res_0x7f060450;
            }
        } else {
            i2 = R.color.__res_0x7f060443;
        }
        textView2.setTextColor(ResUtils.getColor(i2));
        OnCheckedChangedListener onCheckedChangedListener = this.onCheckedChangeListener;
        if (onCheckedChangedListener != null) {
            if (compoundButton == null || !compoundButton.isEnabled() || !z) {
                z2 = false;
            }
            onCheckedChangedListener.onCheckedChanged(this, z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemindCheckItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0581, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nkv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root.findViewById(R.id.microapp_m_cb_item)");
        CheckBox checkBox = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.checkBox = checkBox;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(checkBox, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "root.findViewById(R.id.microapp_m_tv_item_name)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.tvName = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.view.RemindCheckItemView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_ui_view_RemindCheckItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_permission_ui_view_RemindCheckItemView$1__onClick$___twin___(View view) {
                if (RemindCheckItemView.this.checkBox.isEnabled()) {
                    RemindCheckItemView.this.checkBox.toggle();
                }
            }

            public static void com_tt_miniapp_permission_ui_view_RemindCheckItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_view_RemindCheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_permission_ui_view_RemindCheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_permission_ui_view_RemindCheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_permission_ui_view_RemindCheckItemView$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.v.RemindCheckItemView$1", "com_tt_miniapp_permission_ui_view_RemindCheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initCheckbox();
    }
}
