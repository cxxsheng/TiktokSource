package com.tt.miniapp.permission.ui.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class CheckItemView extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    public boolean isRequired;
    public CheckBox mCheckBox;
    public View mCheckBoxContainer;
    public View mCheckItemContainer;
    public int mItemCheckBoxSize;
    public int mItemHeight;
    public String mItemName;
    public int mItemTextColor;
    public int mItemTextSize;
    public ImageView mIvCheck;
    public ImageView mIvRequiredCheck;
    public OnCheckedChangedListener mOnCheckedChangeListener;
    public boolean mTextClickCheckable;
    public TextView mTvName;

    public interface OnCheckedChangedListener {
        void onCheckedChanged(CheckItemView checkItemView, boolean z);
    }

    public boolean com_tt_miniapp_permission_ui_view_CheckItemView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_permission_ui_view_CheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public float getItemTextSize() {
        return this.mItemTextSize;
    }

    public int getItemHeight() {
        return this.mItemHeight;
    }

    public int getItemTextColor() {
        return this.mItemTextColor;
    }

    public boolean isCheckboxRequired() {
        return this.isRequired;
    }

    public boolean isTextClickCheckable() {
        return this.mTextClickCheckable;
    }

    public boolean isChecked() {
        return this.mCheckBox.isChecked();
    }

    public void toggle() {
        this.mCheckBox.toggle();
    }

    private void updateCheckboxContainerHeight() {
        TimonTransmit.android_view_View_post(this.mCheckItemContainer, new Runnable() { // from class: com.tt.miniapp.permission.ui.view.CheckItemView.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (CheckItemView.this.mTvName.getLineCount() > 0) {
                    int iCeil = (int) Math.ceil((CheckItemView.this.mCheckItemContainer.getMeasuredHeight() * 1.0f) / CheckItemView.this.mTvName.getLineCount());
                    CheckItemView checkItemView = CheckItemView.this;
                    if (iCeil > checkItemView.mItemCheckBoxSize) {
                        ViewGroup.LayoutParams layoutParams = checkItemView.mCheckBoxContainer.getLayoutParams();
                        layoutParams.height = iCeil;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(CheckItemView.this.mCheckBoxContainer, layoutParams);
                    }
                }
            }
        });
    }

    public boolean isCheckBoxVisible() {
        if (this.mCheckBoxContainer.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private void setCheckboxRequired() {
        this.mCheckBox.setBackground(null);
        this.mCheckBox.setChecked(true);
        this.mIvCheck.setVisibility(8);
        this.mIvRequiredCheck.setVisibility(0);
    }

    private void initCheckbox() {
        if (this.isRequired) {
            setCheckboxRequired();
            return;
        }
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.5f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        gradientDrawable.setShape(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(iDip2Px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060443));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, gradientDrawable2);
        this.mCheckBox.setBackground(stateListDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nly), new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.view.CheckItemView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_ui_view_CheckItemView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_permission_ui_view_CheckItemView$3__onClick$___twin___(View view) {
                CheckItemView.this.mCheckBox.performClick();
            }

            public static void com_tt_miniapp_permission_ui_view_CheckItemView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_view_CheckItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_tt_miniapp_permission_ui_view_CheckItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_tt_miniapp_permission_ui_view_CheckItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_tt_miniapp_permission_ui_view_CheckItemView$3__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.v.CheckItemView$3", "com_tt_miniapp_permission_ui_view_CheckItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.mCheckBox, this);
    }

    public void setOnCheckedChangeListener(OnCheckedChangedListener onCheckedChangedListener) {
        this.mOnCheckedChangeListener = onCheckedChangedListener;
    }

    public CheckItemView(Context context) {
        this(context, null);
    }

    public void setCheckboxRequired(boolean z) {
        this.isRequired = z;
        initCheckbox();
    }

    public void setItemTextColor(int i) {
        this.mItemTextColor = i;
        this.mTvName.setTextColor(i);
    }

    public void setTextClickCheckable(boolean z) {
        if (this.mTextClickCheckable != z) {
            this.mTextClickCheckable = z;
        }
    }

    public void setCheckBoxVisible(boolean z) {
        int i;
        View view = this.mCheckBoxContainer;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        view.setVisibility(i);
        this.mCheckBoxContainer.setClickable(z);
    }

    public void setChecked(boolean z) {
        setCheckboxRequired(false);
        this.mCheckBox.setChecked(z);
    }

    public void setItemName(String str) {
        this.mTvName.setText(str);
        updateCheckboxContainerHeight();
    }

    public void setItemNameMaxLine(int i) {
        this.mTvName.setMaxLines(i);
        updateCheckboxContainerHeight();
    }

    public void setItemTextSize(int i) {
        this.mItemTextSize = i;
        this.mTvName.setTextSize(i);
        updateCheckboxContainerHeight();
    }

    public void setTextClickListener(View.OnClickListener onClickListener) {
        this.mTextClickCheckable = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTvName, onClickListener);
    }

    public void setItemHeight(int i) {
        this.mItemHeight = i;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mCheckItemContainer.getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCheckItemContainer, layoutParams);
        updateCheckboxContainerHeight();
    }

    public void setItemName(int i) {
        this.mTvName.setText(i);
        updateCheckboxContainerHeight();
    }

    public void setItemNameWithClickableSpan(CharSequence charSequence) {
        this.mTvName.setText(charSequence);
        this.mTvName.setMovementMethod(LinkMovementMethod.getInstance());
        this.mTvName.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060455));
        updateCheckboxContainerHeight();
    }

    public CheckItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_tt_miniapp_permission_ui_view_CheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CheckItemView checkItemView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(checkItemView.com_tt_miniapp_permission_ui_view_CheckItemView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, checkItemView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.v.CheckItemView", "com_tt_miniapp_permission_ui_view_CheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        boolean z2 = false;
        if (this.isRequired) {
            this.mIvCheck.setVisibility(8);
            this.mIvRequiredCheck.setVisibility(0);
        } else if (z) {
            this.mIvCheck.setVisibility(0);
        } else {
            this.mIvCheck.setVisibility(8);
        }
        OnCheckedChangedListener onCheckedChangedListener = this.mOnCheckedChangeListener;
        if (onCheckedChangedListener != null) {
            if (this.isRequired || z) {
                z2 = true;
            }
            onCheckedChangedListener.onCheckedChanged(this, z2);
        }
    }

    public void setCheckBoxBackgroundColor(int i, int i2) {
        if (this.isRequired) {
            setCheckboxRequired();
            return;
        }
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.5f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setShape(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i2);
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(iDip2Px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060443));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, gradientDrawable2);
        this.mCheckBox.setBackground(stateListDrawable);
    }

    private void configView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408ff, R.attr.__res_0x7f040900, R.attr.__res_0x7f040901, R.attr.__res_0x7f040902, R.attr.__res_0x7f040903, R.attr.__res_0x7f040904});
        if (typedArrayObtainStyledAttributes != null) {
            this.mItemHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) UIUtils.dip2Px(context, -2.0f));
            this.mItemTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, UIUtils.sp2px(context, 14.0f));
            this.mItemTextColor = typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060453));
            this.mItemName = typedArrayObtainStyledAttributes.getString(3);
            this.mItemCheckBoxSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) UIUtils.dip2Px(context, 16.0f));
            this.isRequired = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            ViewGroup.LayoutParams layoutParams = this.mCheckItemContainer.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, this.mItemHeight);
            } else {
                layoutParams.height = this.mItemHeight;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCheckItemContainer, layoutParams);
            this.mTvName.setTextColor(this.mItemTextColor);
            this.mTvName.setTextSize(0, this.mItemTextSize);
            this.mTvName.setText(this.mItemName);
            ViewGroup.LayoutParams layoutParams2 = this.mCheckBox.getLayoutParams();
            if (layoutParams2 == null) {
                int i = this.mItemCheckBoxSize;
                layoutParams2 = new FrameLayout.LayoutParams(i, i);
            } else {
                int i2 = this.mItemCheckBoxSize;
                layoutParams2.width = i2;
                layoutParams2.height = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCheckBox, layoutParams2);
            int iDip2Px = (int) (this.mItemCheckBoxSize - UIUtils.dip2Px(context, 7.5f));
            ViewGroup.LayoutParams layoutParams3 = this.mIvCheck.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(iDip2Px, iDip2Px);
            } else {
                layoutParams3.width = iDip2Px;
                layoutParams3.height = iDip2Px;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIvCheck, layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = this.mIvRequiredCheck.getLayoutParams();
            if (layoutParams4 == null) {
                int i3 = this.mItemCheckBoxSize;
                layoutParams4 = new ViewGroup.LayoutParams(i3, i3);
            } else {
                int i4 = this.mItemCheckBoxSize;
                layoutParams4.width = i4;
                layoutParams4.height = i4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIvRequiredCheck, layoutParams4);
        }
        updateCheckboxContainerHeight();
    }

    public CheckItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTextClickCheckable = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bdp_auth_check_item, this);
        this.mCheckItemContainer = viewInflate;
        this.mCheckBoxContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nly);
        this.mCheckBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.nkv);
        this.mTvName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.nqz);
        this.mIvCheck = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.nmi);
        this.mIvRequiredCheck = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.q3o);
        configView(context, attributeSet);
        initCheckbox();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTvName, new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.view.CheckItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_ui_view_CheckItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_permission_ui_view_CheckItemView$1__onClick$___twin___(View view) {
                CheckItemView checkItemView = CheckItemView.this;
                if (checkItemView.mTextClickCheckable) {
                    checkItemView.mCheckBox.toggle();
                }
            }

            public static void com_tt_miniapp_permission_ui_view_CheckItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_permission_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_permission_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_permission_ui_view_CheckItemView$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.v.CheckItemView$1", "com_tt_miniapp_permission_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
