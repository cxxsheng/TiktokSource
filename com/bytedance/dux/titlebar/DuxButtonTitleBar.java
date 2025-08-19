package com.bytedance.dux.titlebar;

import X.C0XNL;
import X.ViewOnTouchListenerC840150Wqo;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes14.dex */
public class DuxButtonTitleBar extends DuxTitleBar implements View.OnClickListener {
    public ImageView f;
    public TextView g;
    public OnTitleBarClickListener h;
    public Drawable i;
    public View j;
    public int k;

    public TextView getEndBtn() {
        return this.g;
    }

    public int getEndButtonType() {
        return this.k;
    }

    public ImageView getStartBtn() {
        return this.f;
    }

    public final void LJFF() {
        LIZIZ(this.f);
        LIZJ(this.g, this.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getStartBtn() != null) {
            ViewExtensionsKt.LIZIZ(getStartBtn(), DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        if (getEndBtn() != null) {
            ViewExtensionsKt.LIZIZ(getEndBtn(), DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
    }

    public void setOnTitleBarClickListener(OnTitleBarClickListener onTitleBarClickListener) {
        this.h = onTitleBarClickListener;
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public final void LIZLLL(boolean z) {
        this.j.setVisibility(0);
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public void setDividerLineBackground(int i) {
        this.j.setBackgroundColor(i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            LJ(this, view);
        }
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxButtonTitleBar", "com_bytedance_dux_titlebar_DuxButtonTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJ(DuxButtonTitleBar duxButtonTitleBar, View view) {
        String simpleName;
        if (duxButtonTitleBar.h != null) {
            if (view.getId() == R.id.back_btn) {
                duxButtonTitleBar.h.onBackClick(view);
            } else if (view.getId() == R.id.right_btn) {
                duxButtonTitleBar.h.onEndBtnClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(duxButtonTitleBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxButtonTitleBar", "com_bytedance_dux_titlebar_DuxButtonTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public DuxButtonTitleBar(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0, null);
        if (this.b) {
            i = R.layout.__res_0x7f0d0c2d;
        } else {
            i = R.layout.__res_0x7f0d0c2c;
        }
        FrameLayout.inflate(context, i, this);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.back_btn);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.right_btn);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        ViewOnTouchListenerC840150Wqo viewOnTouchListenerC840150Wqo = new ViewOnTouchListenerC840150Wqo();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, viewOnTouchListenerC840150Wqo);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.g, viewOnTouchListenerC840150Wqo);
        LJFF();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04020d, R.attr.__res_0x7f04025f, R.attr.__res_0x7f04031a, R.attr.__res_0x7f040411, R.attr.__res_0x7f0404fe, R.attr.__res_0x7f040afa, R.attr.__res_0x7f040afb, R.attr.__res_0x7f040afc, R.attr.__res_0x7f040afd, R.attr.__res_0x7f040afe, R.attr.__res_0x7f040aff});
            String string = typedArrayObtainStyledAttributes.getString(1);
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, getTitleFontSize());
            int color = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            this.a.setText(string);
            this.a.setTextSize(0, dimension);
            this.a.setTextColor(color);
            String string2 = typedArrayObtainStyledAttributes.getString(6);
            int i2 = typedArrayObtainStyledAttributes.getInt(10, 1);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(9, getButtonFontSize());
            int color2 = typedArrayObtainStyledAttributes.getColor(8, 0);
            this.i = typedArrayObtainStyledAttributes.getDrawable(7);
            int i3 = typedArrayObtainStyledAttributes.getInt(11, 0);
            this.g.setText(string2);
            this.k = i2;
            if (i2 == 1) {
                this.g.setTypeface(Typeface.defaultFromStyle(1));
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
            } else {
                this.g.setTypeface(Typeface.defaultFromStyle(0));
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            this.g.setTextSize(0, dimension2);
            if (color2 != 0) {
                this.g.setTextColor(color2);
            }
            Drawable drawable = this.i;
            if (drawable != null) {
                this.g.setBackground(drawable);
            }
            this.g.setVisibility(i3);
            this.j.setVisibility(typedArrayObtainStyledAttributes.getBoolean(4, false) ? 0 : 4);
            this.j.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2)));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
