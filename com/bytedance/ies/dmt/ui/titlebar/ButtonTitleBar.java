package com.bytedance.ies.dmt.ui.titlebar;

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
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes13.dex */
public class ButtonTitleBar extends AbstractC817160Vup implements View.OnClickListener {
    public ImageView a;
    public DmtTextView b;
    public InterfaceC817150Vuo c;
    public Drawable d;
    public View e;

    public DmtTextView getEndBtn() {
        return this.b;
    }

    public ImageView getStartBtn() {
        return this.a;
    }

    public void setOnTitleBarClickListener(InterfaceC817150Vuo interfaceC817150Vuo) {
        this.c = interfaceC817150Vuo;
    }

    @Override // X.AbstractC817160Vup
    public void setDividerLineBackground(int i) {
        this.e.setBackgroundColor(i);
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

    @Override // X.AbstractC817160Vup
    public final void showDividerLine(boolean z) {
        int i;
        View view = this.e;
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
        if (this.c != null) {
            if (view.getId() == R.id.back_btn) {
                this.c.onBackClick(view);
            } else {
                if (view.getId() != R.id.right_btn) {
                    return;
                }
                this.c.onEndBtnClick(view);
            }
        }
    }

    @Override // X.AbstractC817160Vup, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.tit.ButtonTitleBar", "com_bytedance_ies_dmt_ui_titlebar_ButtonTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ButtonTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ButtonTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d446b, this);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.back_btn);
        this.mTitleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.right_btn);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b, viewOnTouchListenerC2204408db);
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
            this.d = typedArrayObtainStyledAttributes.getDrawable(1);
            int i3 = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.b.setText(string2);
            if (i2 == 1) {
                this.b.setTypeface(Typeface.defaultFromStyle(1));
                this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
            } else {
                this.b.setTypeface(Typeface.defaultFromStyle(0));
                this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
            }
            this.b.setTextSize(0, dimension2);
            if (color2 != 0) {
                this.b.setTextColor(color2);
            }
            Drawable drawable = this.d;
            if (drawable != null) {
                this.b.setBackground(drawable);
            }
            this.b.setVisibility(i3);
            this.e.setVisibility(typedArrayObtainStyledAttributes.getInt(7, 0));
            this.e.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600f2)));
            typedArrayObtainStyledAttributes.recycle();
        }
        setColorMode(C1485805kz.LIZ.LIZ);
    }
}
