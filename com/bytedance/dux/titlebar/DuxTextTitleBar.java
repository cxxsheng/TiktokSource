package com.bytedance.dux.titlebar;

import X.C0XNL;
import X.ViewOnTouchListenerC840150Wqo;
import android.content.Context;
import android.content.res.TypedArray;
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
public class DuxTextTitleBar extends DuxTitleBar implements View.OnClickListener {
    public TextView f;
    public TextView g;
    public OnTitleBarClickListener h;
    public ImageView i;
    public boolean j;
    public boolean k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public int f7521m;

    public ImageView getBackBtn() {
        return this.i;
    }

    public int getEndButtonType() {
        return this.f7521m;
    }

    public TextView getEndText() {
        return this.g;
    }

    public TextView getStartText() {
        return this.f;
    }

    public final void LJFF() {
        LIZIZ(this.i);
        LIZJ(this.a, this.f, this.g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextView textView = this.f;
        if (textView != null) {
            ViewExtensionsKt.LIZIZ(textView, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            ViewExtensionsKt.LIZIZ(textView2, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
    }

    public void setOnTitleBarClickListener(OnTitleBarClickListener onTitleBarClickListener) {
        this.h = onTitleBarClickListener;
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public void setDividerLineBackground(int i) {
        this.l.setBackgroundColor(i);
    }

    public void setEndText(int i) {
        this.g.setText(i);
    }

    public void setEndTextColor(int i) {
        this.g.setTextColor(i);
    }

    public void setEndTextSize(float f) {
        this.g.setTextSize(f);
    }

    public void setLineBackground(int i) {
        this.l.setBackgroundColor(i);
    }

    public void setStartText(CharSequence charSequence) {
        this.f.setText(charSequence);
    }

    public void setStartTextColor(int i) {
        this.f.setTextColor(i);
    }

    public void setStartTextSize(float f) {
        this.f.setTextSize(f);
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public final void LIZLLL(boolean z) {
        int i;
        View view = this.l;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public void setEndText(CharSequence charSequence) {
        this.g.setText(charSequence);
    }

    public void setStartText(int i) {
        this.f.setText(i);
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
                CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxTextTitleBar", "com_bytedance_dux_titlebar_DuxTextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setUseBackIcon(boolean z) {
        int i;
        if (this.j != z) {
            this.j = z;
            ImageView imageView = this.i;
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            this.i.setImageResource(R.drawable.__res_0x7f081841);
            TextView textView = this.f;
            if (this.j) {
                i2 = 8;
            }
            textView.setVisibility(i2);
            this.i.setContentDescription(getContext().getString(R.string.__res_0x7f1126e6));
        }
    }

    public void setUseCloseIcon(boolean z) {
        int i;
        if (this.k != z) {
            this.k = z;
            ImageView imageView = this.i;
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
            this.i.setImageResource(R.drawable.__res_0x7f081844);
            TextView textView = this.f;
            if (this.k) {
                i2 = 8;
            }
            textView.setVisibility(i2);
            this.i.setContentDescription(getContext().getString(R.string.__res_0x7f1126e7));
        }
    }

    public DuxTextTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null);
    }

    public static void LJ(DuxTextTitleBar duxTextTitleBar, View view) {
        String simpleName;
        if (duxTextTitleBar.h != null) {
            if (view.getId() != R.id.back_btn && view.getId() != R.id.text_left) {
                if (view.getId() == R.id.text_right) {
                    duxTextTitleBar.h.onEndBtnClick(view);
                }
            } else {
                duxTextTitleBar.h.onBackClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(duxTextTitleBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxTextTitleBar", "com_bytedance_dux_titlebar_DuxTextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public DuxTextTitleBar(Context context, AttributeSet attributeSet, Boolean bool) {
        int i;
        super(context, attributeSet, 0, bool);
        if (this.b) {
            i = R.layout.__res_0x7f0d0c3b;
        } else {
            i = R.layout.__res_0x7f0d0c3a;
        }
        FrameLayout.inflate(context, i, this);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text_left);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text_right);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.back_btn);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        ViewOnTouchListenerC840150Wqo viewOnTouchListenerC840150Wqo = new ViewOnTouchListenerC840150Wqo();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, viewOnTouchListenerC840150Wqo);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, viewOnTouchListenerC840150Wqo);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.g, viewOnTouchListenerC840150Wqo);
        LJFF();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04020d, R.attr.__res_0x7f04025f, R.attr.__res_0x7f04031a, R.attr.__res_0x7f040411, R.attr.__res_0x7f0404fe, R.attr.__res_0x7f040820, R.attr.__res_0x7f04082d, R.attr.__res_0x7f04082e, R.attr.__res_0x7f040afa, R.attr.__res_0x7f040afe, R.attr.__res_0x7f040b0b, R.attr.__res_0x7f040b0c, R.attr.__res_0x7f040b0d, R.attr.__res_0x7f040d52, R.attr.__res_0x7f040ed6});
            String string = typedArrayObtainStyledAttributes.getString(1);
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, getTitleFontSize());
            int color = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            this.a.setText(string);
            this.a.setTextSize(0, dimension);
            this.a.setTextColor(color);
            this.j = typedArrayObtainStyledAttributes.getBoolean(14, false);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.k = z;
            if (this.j) {
                this.i.setVisibility(0);
                this.f.setVisibility(8);
                this.i.setContentDescription(context.getString(R.string.__res_0x7f1126e6));
            } else if (z) {
                this.i.setVisibility(0);
                this.i.setImageResource(R.drawable.__res_0x7f081844);
                this.f.setVisibility(8);
                this.i.setContentDescription(context.getString(R.string.__res_0x7f1126e7));
            } else {
                String string2 = typedArrayObtainStyledAttributes.getString(6);
                float dimension2 = typedArrayObtainStyledAttributes.getDimension(8, getButtonFontSize());
                int color2 = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                this.i.setVisibility(8);
                this.f.setVisibility(0);
                this.f.setText(string2);
                this.f.setTextSize(0, dimension2);
                this.f.setTextColor(color2);
            }
            int i2 = typedArrayObtainStyledAttributes.getInt(10, 1);
            this.f7521m = i2;
            if (i2 == 1) {
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
            } else {
                this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            String string3 = typedArrayObtainStyledAttributes.getString(9);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(12, getButtonFontSize());
            int color3 = typedArrayObtainStyledAttributes.getColor(11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            int i3 = typedArrayObtainStyledAttributes.getInt(13, 0);
            this.g.setText(string3);
            this.g.setTextSize(0, dimension3);
            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                this.g.setTextColor(color3);
            }
            this.g.setVisibility(i3);
            this.l.setVisibility(typedArrayObtainStyledAttributes.getInt(4, 0));
            this.l.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2)));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
