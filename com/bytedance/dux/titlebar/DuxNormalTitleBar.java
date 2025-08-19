package com.bytedance.dux.titlebar;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
public class DuxNormalTitleBar extends DuxTitleBar implements View.OnClickListener {
    public ImageView f;
    public ImageView g;
    public OnTitleBarClickListener h;
    public View i;
    public TextView j;

    public ImageView getEndBtn() {
        return this.g;
    }

    public ImageView getStartBtn() {
        return this.f;
    }

    public TextView getStartText() {
        return this.j;
    }

    public final void LJFF() {
        LIZIZ(this.f, this.g);
        LIZJ(this.j, this.a);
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

    public void setCenterText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public void setDividerLineBackground(int i) {
        this.i.setBackgroundColor(i);
    }

    public void setEndBtnIcon(int i) {
        this.g.setImageResource(i);
    }

    public void setStartBtnIcon(int i) {
        this.f.setImageResource(i);
    }

    public void setStartTextSize(float f) {
        this.j.setTextSize(0, f);
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public final void LIZLLL(boolean z) {
        int i;
        View view = this.i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public void setDividerHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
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

    public void setStartText(String str) {
        this.f.setVisibility(8);
        this.j.setVisibility(0);
        this.j.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxNormalTitleBar", "com_bytedance_dux_titlebar_DuxNormalTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DuxNormalTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null);
    }

    public static void LJ(DuxNormalTitleBar duxNormalTitleBar, View view) {
        String simpleName;
        if (duxNormalTitleBar.h != null) {
            if (view.getId() != R.id.back_btn && view.getId() != R.id.text_left) {
                if (view.getId() == R.id.right_btn) {
                    duxNormalTitleBar.h.onEndBtnClick(view);
                }
            } else {
                duxNormalTitleBar.h.onBackClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(duxNormalTitleBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxNormalTitleBar", "com_bytedance_dux_titlebar_DuxNormalTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DuxNormalTitleBar(android.content.Context r8, android.util.AttributeSet r9, java.lang.Boolean r10) {
        /*
            r7 = this;
            r4 = 0
            r7.<init>(r8, r9, r4, r10)
            boolean r0 = r7.b
            if (r0 == 0) goto Le2
            r0 = 2131561524(0x7f0d0c34, float:1.874845E38)
        Lb:
            android.widget.FrameLayout.inflate(r8, r0, r7)
            r0 = 2131365475(0x7f0a0e63, float:1.8350816E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r7.f = r0
            r0 = 2131398470(0x7f0a8f46, float:1.8417738E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r7.a = r0
            r0 = 2131399430(0x7f0a9306, float:1.8419685E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r7.g = r0
            r0 = 2131382181(0x7f0a4fa5, float:1.83847E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            r7.i = r0
            r0 = 2131405755(0x7f0aabbb, float:1.8432514E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r7.j = r0
            android.widget.ImageView r0 = r7.f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r7)
            android.widget.ImageView r0 = r7.g
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r7)
            android.widget.TextView r0 = r7.j
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r7)
            X.0Wqo r1 = new X.0Wqo
            r1.<init>()
            android.widget.ImageView r0 = r7.f
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r1)
            android.widget.ImageView r0 = r7.g
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r1)
            android.widget.TextView r0 = r7.j
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r0, r1)
            r7.LJFF()
            if (r9 == 0) goto Le1
            r0 = 8
            int[] r0 = new int[r0]
            r0 = {x00e8: FILL_ARRAY_DATA , data: [2130968844, 2130969101, 2130969183, 2130969370, 2130969617, 2130969854, 2130971009, 2130971392} // fill-array
            android.content.res.TypedArray r3 = r8.obtainStyledAttributes(r9, r0)
            r5 = 1
            java.lang.String r6 = r3.getString(r5)
            r1 = 3
            float r0 = r7.getTitleFontSize()
            float r2 = r3.getDimension(r1, r0)
            r0 = 2131100034(0x7f060182, float:1.7812438E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r8, r0)
            r0 = 2
            int r1 = r3.getColor(r0, r1)
            android.widget.TextView r0 = r7.a
            r0.setText(r6)
            android.widget.TextView r0 = r7.a
            r0.setTextSize(r4, r2)
            android.widget.TextView r0 = r7.a
            r0.setTextColor(r1)
            r0 = 6
            android.graphics.drawable.Drawable r2 = r3.getDrawable(r0)
            r1 = 7
            boolean r0 = r3.hasValue(r1)
            if (r0 == 0) goto Lb8
            if (r2 == 0) goto Lbf
            int r0 = r3.getColor(r1, r4)
            android.graphics.drawable.Drawable r2 = r2.mutate()
            androidx.core.graphics.drawable.DrawableCompat.setTint(r2, r0)
        Lb8:
            if (r2 == 0) goto Lbf
            android.widget.ImageView r0 = r7.g
            r0.setImageDrawable(r2)
        Lbf:
            r0 = 4
            boolean r1 = r3.getBoolean(r0, r5)
            android.view.View r0 = r7.i
            if (r1 != 0) goto Lca
            r4 = 8
        Lca:
            r0.setVisibility(r4)
            r0 = 2131099890(0x7f0600f2, float:1.7812146E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r8, r0)
            r0 = 5
            int r1 = r3.getColor(r0, r1)
            android.view.View r0 = r7.i
            r0.setBackgroundColor(r1)
            r3.recycle()
        Le1:
            return
        Le2:
            r0 = 2131561523(0x7f0d0c33, float:1.8748449E38)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.titlebar.DuxNormalTitleBar.<init>(android.content.Context, android.util.AttributeSet, java.lang.Boolean):void");
    }
}
