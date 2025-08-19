package com.bytedance.ies.dmt.ui.titlebar;

import X.AbstractC817160Vup;
import X.C0XNL;
import X.C1485705ky;
import X.C1485805kz;
import X.InterfaceC817150Vuo;
import X.ViewOnTouchListenerC2204408db;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes13.dex */
public class NormalTitleBar extends AbstractC817160Vup implements View.OnClickListener {
    public ImageView a;
    public ImageView b;
    public InterfaceC817150Vuo c;
    public View d;
    public DmtTextView e;

    public ImageView getEndBtn() {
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
        this.d.setBackgroundColor(i);
    }

    public void setEndBtnIcon(int i) {
        this.b.setImageResource(i);
    }

    public void setStartBtnIcon(int i) {
        this.a.setImageResource(i);
    }

    public void setStartTextColor(int i) {
        this.e.setTextColor(i);
    }

    public void setStartTextSize(float f) {
        this.e.setTextSize(0, f);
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
        View view = this.d;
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

    public void setStartText(String str) {
        this.a.setVisibility(8);
        this.e.setVisibility(0);
        this.e.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.tit.NormalTitleBar", "com_bytedance_ies_dmt_ui_titlebar_NormalTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NormalTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void LIZ(NormalTitleBar normalTitleBar, View view) {
        String simpleName;
        if (normalTitleBar.c != null) {
            if (view.getId() != R.id.back_btn && view.getId() != R.id.text_left) {
                if (view.getId() == R.id.right_btn) {
                    normalTitleBar.c.onEndBtnClick(view);
                }
            } else {
                normalTitleBar.c.onBackClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(normalTitleBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.tit.NormalTitleBar", "com_bytedance_ies_dmt_ui_titlebar_NormalTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public NormalTitleBar(Context context, AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet, 0);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d44ad, this);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.back_btn);
        this.mTitleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.right_btn);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text_left);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.e, viewOnTouchListenerC2204408db);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04058f, R.attr.__res_0x7f040861, R.attr.__res_0x7f040864, R.attr.__res_0x7f040dda, R.attr.__res_0x7f040ddc, R.attr.__res_0x7f040ddd});
            String string = typedArrayObtainStyledAttributes.getString(3);
            float dimension = typedArrayObtainStyledAttributes.getDimension(5, UIUtils.dip2Px(context, 17.0f));
            int color = typedArrayObtainStyledAttributes.getColor(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            this.mTitleView.setText(string);
            this.mTitleView.setTextSize(0, dimension);
            this.mTitleView.setTextColor(color);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                this.b.setImageDrawable(drawable);
            }
            this.d.setVisibility(typedArrayObtainStyledAttributes.getInt(2, 0));
            Resources resources = getResources();
            if (C1485705ky.LIZIZ(null)) {
                i2 = R.color.__res_0x7f062466;
            } else {
                i2 = R.color.__res_0x7f0600a9;
            }
            this.d.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2)));
            typedArrayObtainStyledAttributes.recycle();
        }
        setColorMode(C1485805kz.LIZ.LIZ);
    }
}
