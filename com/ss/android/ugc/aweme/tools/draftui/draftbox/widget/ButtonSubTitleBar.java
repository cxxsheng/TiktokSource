package com.ss.android.ugc.aweme.tools.draftui.draftbox.widget;

import X.AbstractC817160Vup;
import X.C0XNL;
import X.C1485805kz;
import X.InterfaceC817150Vuo;
import X.ViewOnTouchListenerC2204408db;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes13.dex */
public class ButtonSubTitleBar extends AbstractC817160Vup implements View.OnClickListener {
    public ImageView a;
    public CheckBox b;
    public DmtTextView c;
    public DmtTextView d;
    public InterfaceC817150Vuo e;
    public Drawable f;
    public View g;

    public DmtTextView getEndBtn() {
        return this.c;
    }

    public ImageView getStartBtn() {
        return this.a;
    }

    public CheckBox getStartCheckBox() {
        return this.b;
    }

    public DmtTextView getSubTitleView() {
        return this.d;
    }

    public void setOnTitleBarClickListener(InterfaceC817150Vuo interfaceC817150Vuo) {
        this.e = interfaceC817150Vuo;
    }

    @Override // X.AbstractC817160Vup
    public void setDividerLineBackground(int i) {
        this.g.setBackgroundColor(i);
    }

    @Override // X.AbstractC817160Vup, com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        int i2;
        ImageView imageView = this.a;
        if (i == 1) {
            i2 = R.drawable.__res_0x7f0873d2;
        } else {
            i2 = R.drawable.__res_0x7f087359;
        }
        imageView.setImageResource(i2);
    }

    public void setSubTitle(int i) {
        DmtTextView dmtTextView = this.d;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setText(i);
    }

    public void setSubTitleColor(int i) {
        DmtTextView dmtTextView = this.d;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setTextColor(i);
    }

    public void setSubTitleSize(float f) {
        DmtTextView dmtTextView = this.d;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setTextSize(f);
    }

    @Override // X.AbstractC817160Vup
    public final void showDividerLine(boolean z) {
        int i;
        View view = this.g;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            LIZ(this, view);
        }
    }

    public void setSubTitle(CharSequence charSequence) {
        DmtTextView dmtTextView = this.d;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setText(charSequence);
    }

    @Override // X.AbstractC817160Vup, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.ButtonSubTitleBar", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_ButtonSubTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ButtonSubTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void LIZ(ButtonSubTitleBar buttonSubTitleBar, View view) {
        String simpleName;
        if (buttonSubTitleBar.e != null) {
            if (view.getId() == R.id.back_btn) {
                buttonSubTitleBar.e.onBackClick(view);
            } else if (view.getId() == R.id.right_btn) {
                buttonSubTitleBar.e.onEndBtnClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(buttonSubTitleBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.ButtonSubTitleBar", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_ButtonSubTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ButtonSubTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d05ec, this);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.back_btn);
        this.b = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c83);
        this.mTitleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.right_btn);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.c, viewOnTouchListenerC2204408db);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040588, R.attr.__res_0x7f040589, R.attr.__res_0x7f04058a, R.attr.__res_0x7f04058b, R.attr.__res_0x7f04058c, R.attr.__res_0x7f04058d, R.attr.__res_0x7f040861, R.attr.__res_0x7f040864, R.attr.__res_0x7f040dda, R.attr.__res_0x7f040ddc, R.attr.__res_0x7f040ddd});
            String string = typedArrayObtainStyledAttributes.getString(8);
            float dimension = typedArrayObtainStyledAttributes.getDimension(10, UIUtils.dip2Px(context, 17.0f));
            int color = typedArrayObtainStyledAttributes.getColor(9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            this.mTitleView.setText(string);
            this.mTitleView.setTextSize(0, dimension);
            this.mTitleView.setTextColor(color);
            String string2 = typedArrayObtainStyledAttributes.getString(0);
            int i2 = typedArrayObtainStyledAttributes.getInt(4, 1);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(3, UIUtils.dip2Px(context, 17.0f));
            int color2 = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.f = typedArrayObtainStyledAttributes.getDrawable(1);
            int i3 = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.c.setText(string2);
            if (i2 == 1) {
                this.c.setTypeface(Typeface.defaultFromStyle(1));
                this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
            } else {
                this.c.setTypeface(Typeface.defaultFromStyle(0));
                this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
            }
            this.c.setTextSize(0, dimension2);
            if (color2 != 0) {
                this.c.setTextColor(color2);
            }
            Drawable drawable = this.f;
            if (drawable != null) {
                this.c.setBackground(drawable);
            }
            this.c.setVisibility(i3);
            this.g.setVisibility(typedArrayObtainStyledAttributes.getInt(7, 0));
            this.g.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600f2)));
            typedArrayObtainStyledAttributes.recycle();
        }
        setColorMode(C1485805kz.LIZ.LIZ);
    }
}
