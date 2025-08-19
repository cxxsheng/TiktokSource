package com.bytedance.minigame.merge.appbase.auth.ui.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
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
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class CheckItemView extends LinearLayout implements CompoundButton.OnCheckedChangeListener {
    public CheckBox mCheckBox;
    public View mCheckBoxContainer;
    public View mCheckItemContainer;
    public int mItemCheckBoxSize;
    public int mItemHeight;
    public String mItemName;
    public int mItemTextColor;
    public int mItemTextSize;
    public ImageView mIvCheck;
    public OnCheckedChangedListener mOnCheckedChangeListener;
    public boolean mTextClickCheckable;
    public TextView mTvName;

    public interface OnCheckedChangedListener {
        void onCheckedChanged(CheckItemView checkItemView, boolean z);
    }

    public boolean com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public float getItemTextSize() {
        return this.mItemTextSize;
    }

    public int getItemCheckBoxSize() {
        return this.mItemCheckBoxSize;
    }

    public int getItemHeight() {
        return this.mItemHeight;
    }

    public int getItemTextColor() {
        return this.mItemTextColor;
    }

    public boolean isTextClickCheckable() {
        return this.mTextClickCheckable;
    }

    public boolean isChecked() {
        return this.mCheckBox.isChecked();
    }

    public boolean isCheckBoxVisible() {
        if (this.mCheckBoxContainer.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private void initCheckbox() {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3C88FF"));
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(iDip2Px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0613cf));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(iDip2Px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E2E2E3"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, gradientDrawable2);
        this.mCheckBox.setBackground(stateListDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rcg), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2__onClick$___twin___(View view) {
                CheckItemView.this.mCheckBox.performClick();
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.v.CheckItemView$2", "com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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

    public void setChecked(boolean z) {
        this.mCheckBox.setChecked(z);
    }

    public void setItemName(String str) {
        this.mTvName.setText(str);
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

    public void setItemName(int i) {
        this.mTvName.setText(i);
    }

    public void setItemTextSize(int i) {
        this.mItemTextSize = i;
        this.mTvName.setTextSize(i);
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
    }

    public void setItemCheckBoxSize(int i) {
        this.mItemCheckBoxSize = i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCheckBox.getLayoutParams();
        int i2 = this.mItemCheckBoxSize;
        layoutParams.width = i2;
        layoutParams.height = i2;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mIvCheck.getLayoutParams();
        int i3 = this.mItemCheckBoxSize;
        layoutParams2.width = i3;
        layoutParams2.height = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mCheckBox, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIvCheck, layoutParams2);
    }

    public CheckItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.mIvCheck.setVisibility(0);
        } else {
            this.mIvCheck.setVisibility(8);
        }
        OnCheckedChangedListener onCheckedChangedListener = this.mOnCheckedChangeListener;
        if (onCheckedChangedListener != null) {
            onCheckedChangedListener.onCheckedChanged(this, z);
        }
    }

    public static boolean com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CheckItemView checkItemView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(checkItemView.com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, checkItemView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.v.CheckItemView", "com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCheckBoxBackgroundColor(int i, int i2) {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 1.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(iDip2Px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0613cf));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i2);
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(iDip2Px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E2E2E3"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, gradientDrawable2);
        this.mCheckBox.setBackground(stateListDrawable);
    }

    private void configView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040918, R.attr.__res_0x7f040919, R.attr.__res_0x7f04091a, R.attr.__res_0x7f04091b, R.attr.__res_0x7f04091c});
        if (typedArrayObtainStyledAttributes != null) {
            this.mItemHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) UIUtils.dip2Px(context, 48.0f));
            this.mItemTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, UIUtils.sp2px(context, 16.0f));
            this.mItemTextColor = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0613c2));
            this.mItemName = typedArrayObtainStyledAttributes.getString(2);
            this.mItemCheckBoxSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) UIUtils.dip2Px(context, 24.0f));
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
            int iDip2Px = this.mItemCheckBoxSize;
            if (iDip2Px <= UIUtils.dip2Px(context, 14.0f)) {
                iDip2Px = (int) (this.mItemCheckBoxSize - UIUtils.dip2Px(context, 4.0f));
            }
            ViewGroup.LayoutParams layoutParams3 = this.mIvCheck.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(iDip2Px, iDip2Px);
            } else {
                layoutParams3.width = iDip2Px;
                layoutParams3.height = iDip2Px;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mIvCheck, layoutParams3);
        }
    }

    public CheckItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2549, this);
        this.mCheckItemContainer = viewInflate;
        this.mCheckBoxContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rcg);
        this.mCheckBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.rcf);
        this.mTvName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.rci);
        this.mIvCheck = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mCheckItemContainer, R.id.rch);
        configView(context, attributeSet);
        initCheckbox();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTvName, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1__onClick$___twin___(View view) {
                CheckItemView checkItemView = CheckItemView.this;
                if (checkItemView.mTextClickCheckable) {
                    checkItemView.mCheckBox.toggle();
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.v.CheckItemView$1", "com_bytedance_minigame_merge_appbase_auth_ui_view_CheckItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
