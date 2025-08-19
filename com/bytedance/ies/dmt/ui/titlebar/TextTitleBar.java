package com.bytedance.ies.dmt.ui.titlebar;

import X.AbstractC817160Vup;
import X.C0XNL;
import X.C1485805kz;
import X.InterfaceC817150Vuo;
import X.ViewOnTouchListenerC2204408db;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes13.dex */
public class TextTitleBar extends AbstractC817160Vup implements View.OnClickListener {
    public ImageView mBackBtn;
    public DmtTextView mEndText;
    public View mLine;
    public int mLineColor;
    public InterfaceC817150Vuo mOnTitleBarClickListener;
    public DmtTextView mStartText;
    public boolean mUseBackIcon;
    public float titleSize;

    public boolean com_bytedance_ies_dmt_ui_titlebar_TextTitleBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.AbstractC817160Vup, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public ImageView getBackBtn() {
        return this.mBackBtn;
    }

    public DmtTextView getEndText() {
        return this.mEndText;
    }

    public DmtTextView getStartText() {
        return this.mStartText;
    }

    public boolean isUseBackIcon() {
        return this.mUseBackIcon;
    }

    public void adaptLargeFont() {
        float fApplyDimension;
        ViewGroup.LayoutParams layoutParams = this.mBackBtn.getLayoutParams();
        Context context = getContext();
        if (context != null) {
            fApplyDimension = TypedValue.applyDimension(2, 24.0f, context.getResources().getDisplayMetrics());
        } else {
            fApplyDimension = 0.0f;
        }
        int iDp2px = ((int) fApplyDimension) + (DuxUnitExtensionKt.dp2px(10) * 2);
        layoutParams.width = iDp2px;
        layoutParams.height = iDp2px;
        this.mTitleView.setTextSize(2, this.titleSize);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mTitleView.setMaxWidth((int) Math.max(((ScreenUtils.getScreenWidth(getContext()) / 2) - Math.max(this.mStartText.getMeasuredWidth(), this.mEndText.getMeasuredWidth())) * 2, DuxUnitExtensionKt.LIZ(getContext(), 112.0f)));
    }

    public void setOnTitleBarClickListener(InterfaceC817150Vuo interfaceC817150Vuo) {
        this.mOnTitleBarClickListener = interfaceC817150Vuo;
    }

    public TextTitleBar(Context context) {
        this(context, null);
    }

    @Override // X.AbstractC817160Vup
    public void setDividerLineBackground(int i) {
        this.mLine.setBackgroundColor(i);
    }

    public void setEndText(int i) {
        this.mEndText.setText(i);
    }

    public void setEndTextColor(int i) {
        this.mEndText.setTextColor(i);
    }

    public void setEndTextSize(float f) {
        this.mEndText.setTextSize(f);
    }

    public void setLineBackground(int i) {
        this.mLine.setBackgroundColor(i);
    }

    public void setStartText(int i) {
        this.mStartText.setText(i);
    }

    public void setStartTextColor(int i) {
        this.mStartText.setTextColor(i);
    }

    public void setStartTextSize(float f) {
        this.mStartText.setTextSize(f);
    }

    @Override // X.AbstractC817160Vup, com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public void onColorModeChange(int i) {
        int i2;
        ImageView imageView = this.mBackBtn;
        if (i == 1) {
            i2 = R.drawable.__res_0x7f0873d2;
        } else {
            i2 = R.drawable.__res_0x7f087359;
        }
        imageView.setImageResource(i2);
    }

    public void setEndText(CharSequence charSequence) {
        this.mEndText.setText(charSequence);
    }

    public void setStartText(CharSequence charSequence) {
        this.mStartText.setText(charSequence);
    }

    @Override // X.AbstractC817160Vup
    public void showDividerLine(boolean z) {
        int i;
        View view = this.mLine;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public void showLine(boolean z) {
        int i;
        View view = this.mLine;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public void setUseBackIcon(boolean z) {
        int i;
        if (this.mUseBackIcon != z) {
            this.mUseBackIcon = z;
            ImageView imageView = this.mBackBtn;
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            DmtTextView dmtTextView = this.mStartText;
            if (this.mUseBackIcon) {
                i2 = 8;
            }
            dmtTextView.setVisibility(i2);
        }
    }

    public void com_bytedance_ies_dmt_ui_titlebar_TextTitleBar__onClick$___twin___(View view) {
        if (this.mOnTitleBarClickListener != null) {
            if (view.getId() != R.id.back_btn && view.getId() != R.id.text_left) {
                if (view.getId() == R.id.text_right) {
                    this.mOnTitleBarClickListener.onEndBtnClick(view);
                    return;
                }
                return;
            }
            this.mOnTitleBarClickListener.onBackClick(view);
        }
    }

    private void init(Context context) {
        FrameLayout.inflate(context, R.layout.__res_0x7f0d44c6, this);
        this.mStartText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text_left);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.mTitleView = dmtTextView;
        dmtTextView.setTextSize(2, 16.0f);
        this.mEndText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text_right);
        this.mBackBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.back_btn);
        this.mLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBackBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mStartText, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mEndText, this);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mBackBtn, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mStartText, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mEndText, viewOnTouchListenerC2204408db);
    }

    private void setViewVisible(DmtTextView dmtTextView, int i) {
        dmtTextView.setVisibility(i);
    }

    public TextTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setEndTextSize(int i, float f) {
        this.mEndText.setTextSize(i, f);
    }

    public static void com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(TextTitleBar textTitleBar, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(textTitleBar, view);
        } else {
            OperateMonitor.onClick(view, textTitleBar.getClass().getName());
            com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(textTitleBar, view);
        }
    }

    public static boolean com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TextTitleBar textTitleBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(textTitleBar.com_bytedance_ies_dmt_ui_titlebar_TextTitleBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, textTitleBar);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.tit.TextTitleBar", "com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(TextTitleBar textTitleBar, View view) {
        String simpleName;
        textTitleBar.com_bytedance_ies_dmt_ui_titlebar_TextTitleBar__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(textTitleBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.tit.TextTitleBar", "com_bytedance_ies_dmt_ui_titlebar_TextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04058c, R.attr.__res_0x7f040593, R.attr.__res_0x7f040594, R.attr.__res_0x7f040595, R.attr.__res_0x7f040596, R.attr.__res_0x7f040861, R.attr.__res_0x7f040864, R.attr.__res_0x7f040cfb, R.attr.__res_0x7f040cfc, R.attr.__res_0x7f040cfd, R.attr.__res_0x7f040d52, R.attr.__res_0x7f040dda, R.attr.__res_0x7f040ddc, R.attr.__res_0x7f040ddd});
        String string = typedArrayObtainStyledAttributes.getString(11);
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, DuxUnitExtensionKt.LIZ(context, 17.0f));
        int color = typedArrayObtainStyledAttributes.getColor(12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        this.mTitleView.setText(string);
        this.mTitleView.setTextSize(0, dimension);
        this.mTitleView.setTextColor(color);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.mUseBackIcon = z;
        if (z) {
            this.mBackBtn.setVisibility(0);
            this.mStartText.setVisibility(8);
        } else {
            String string2 = typedArrayObtainStyledAttributes.getString(7);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(9, DuxUnitExtensionKt.LIZ(context, 15.0f));
            int color2 = typedArrayObtainStyledAttributes.getColor(8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            this.mBackBtn.setVisibility(8);
            this.mStartText.setVisibility(0);
            this.mStartText.setText(string2);
            this.mStartText.setTextSize(0, dimension2);
            this.mStartText.setTextColor(color2);
        }
        String string3 = typedArrayObtainStyledAttributes.getString(1);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(3, DuxUnitExtensionKt.LIZ(context, 15.0f));
        int color3 = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        int i = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.mEndText.setText(string3);
        this.mEndText.setTextSize(0, dimension3);
        this.mEndText.setTextColor(color3);
        setViewVisible(this.mEndText, i);
        if (typedArrayObtainStyledAttributes.getInt(0, 1) == 1) {
            this.mEndText.setTypeface(Typeface.defaultFromStyle(1));
            this.mEndText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
        } else {
            this.mEndText.setTypeface(Typeface.defaultFromStyle(0));
            this.mEndText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        }
        this.mLine.setVisibility(typedArrayObtainStyledAttributes.getInt(6, 0));
        int color4 = typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600f2));
        this.mLineColor = color4;
        this.mLine.setBackgroundColor(color4);
        this.titleSize = typedArrayObtainStyledAttributes.getDimension(13, 17.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public TextTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
        if (attributeSet != null) {
            initAttrs(context, attributeSet);
        }
        setColorMode(C1485805kz.LIZ.LIZ);
    }
}
