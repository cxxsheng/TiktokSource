package com.ixigua.commonui.uikit.bar;

import X.C0XNL;
import X.InterfaceC1899530zQC;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.commonui.uikit.bar.XGTitleBar;
import com.ixigua.commonui.uikit.basic.XGTextView;
import com.ixigua.utility.ImmersedStatusBarUtils;
import com.ixigua.utility.XGContextCompat;
import com.ixigua.utility.XGUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes32.dex */
public class XGTitleBar extends RelativeLayout implements View.OnClickListener {
    public int A;
    public boolean B;
    public InterfaceC1899530zQC C;
    public final Context D;
    public Integer E;
    public final int F;
    public final int G;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public XGTextView g;
    public XGTextView h;
    public LinearLayout i;
    public LinearLayout j;
    public TextView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8203m;
    public boolean n;
    public int o;
    public int p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f8204t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public enum BUTTON_STYLE {
        PRIMARY(0),
        BUTTON(1);

        public int code;

        public int getCode() {
            return this.code;
        }

        public static BUTTON_STYLE getByCode(int i) {
            if (i != 1) {
                return PRIMARY;
            }
            return BUTTON;
        }

        BUTTON_STYLE(int i) {
            this.code = i;
        }
    }

    public TextView getBackText() {
        return this.h;
    }

    public TextView getRightText() {
        return this.k;
    }

    public TextView getTitleText() {
        return this.g;
    }

    public int getRightTextVisibility() {
        TextView textView = this.k;
        if (textView != null) {
            return textView.getVisibility();
        }
        return 8;
    }

    public void setStatusBarShowMode(boolean z) {
        this.n = z;
    }

    public void setBackButtonVisibility(int i) {
        UIUtils.setViewVisibility(this.h, i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        setStatusBarMode(i);
    }

    public void setListener(InterfaceC1899530zQC interfaceC1899530zQC) {
        if (interfaceC1899530zQC != null) {
            this.C = interfaceC1899530zQC;
        }
    }

    public void setRightClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.k;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
        }
    }

    public void setRightTextVisibility(int i) {
        UIUtils.setViewVisibility(this.k, i);
    }

    public void setRightViewEnable(boolean z) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setEnabled(z);
        }
    }

    public void setTitle(CharSequence charSequence) {
        XGTextView xGTextView = this.g;
        if (xGTextView != null) {
            xGTextView.setText(charSequence);
        }
    }

    public void setTitleColor(int i) {
        if (i > 0) {
            this.g.setTextColor(i);
        }
    }

    private void setTitleMaxWidth(final LinearLayout linearLayout) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(linearLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zQA
            public int a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                XGTitleBar xGTitleBar = this.c;
                if (xGTitleBar.h != null && xGTitleBar.g != null) {
                    int width = xGTitleBar.getWidth() - (Math.max(linearLayout.getMeasuredWidth(), this.c.j.getMeasuredWidth() + this.c.h.getMeasuredWidth()) * 2);
                    if (width > 0 && this.a != width) {
                        this.c.g.setMaxWidth(width);
                        this.a = width;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(linearLayout.getViewTreeObserver(), this);
                }
            }
        });
    }

    public void setBackClickListener(View.OnClickListener onClickListener) {
        XGTextView xGTextView;
        if (this.l && (xGTextView = this.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(xGTextView, onClickListener);
        }
    }

    public void setBackViewEnable(boolean z) {
        XGTextView xGTextView;
        if (this.l && (xGTextView = this.h) != null) {
            xGTextView.setEnabled(z);
        }
    }

    public void setRightTextDrawableRes(int i) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds(XGContextCompat.getDrawable(this.D, i), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setTitleClickListener(View.OnClickListener onClickListener) {
        XGTextView xGTextView;
        if (this.f8203m && (xGTextView = this.g) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(xGTextView, onClickListener);
        }
    }

    private void setStatusBarMode(int i) {
        Integer num = this.E;
        if (num != null && i == num.intValue()) {
            return;
        }
        this.E = Integer.valueOf(i);
        if (!this.n) {
            return;
        }
        ImmersedStatusBarUtils.adjustStatusBarTextColorBasedOnStatusColor(XGUIUtils.safeCastActivity(this.D), i);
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

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (drawable instanceof ColorDrawable) {
            setStatusBarMode(((ColorDrawable) drawable).getColor());
        }
    }

    public void setBottomDividerColor(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0l__res_0x7f0aad54);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.D, i));
    }

    public void setDividerVisibility(boolean z) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0l__res_0x7f0aad54);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(XGTitleBar xGTitleBar, View view) {
        String simpleName;
        InterfaceC1899530zQC interfaceC1899530zQC = xGTitleBar.C;
        if (interfaceC1899530zQC != null) {
            if (view == xGTitleBar.h) {
                interfaceC1899530zQC.LIZ();
            } else if (view != xGTitleBar.g && view == xGTitleBar.k) {
                interfaceC1899530zQC.LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(xGTitleBar.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XGTitleBar(android.content.Context r22, android.util.AttributeSet r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.commonui.uikit.bar.XGTitleBar.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.TextView LIZIZ(int r13, int r14, java.lang.CharSequence r15, com.ixigua.commonui.uikit.bar.XGTitleBar.BUTTON_STYLE r16, android.view.View.OnClickListener r17) {
        /*
            r12 = this;
            android.widget.LinearLayout r6 = r12.i
            int[] r1 = X.C1899520zQB.LIZ
            int r0 = r16.ordinal()
            r0 = r1[r0]
            r7 = -1
            r8 = 16
            r5 = 2
            r9 = -2
            r4 = 0
            r3 = 1
            if (r0 == r3) goto Lbd
            android.widget.TextView r2 = new android.widget.TextView
            android.content.Context r0 = r12.D
            r2.<init>(r0)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r0.<init>(r9, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r0)
            r0 = 1097859072(0x41700000, float:15.0)
            r2.setTextSize(r0)
            android.content.res.ColorStateList r10 = new android.content.res.ColorStateList
            int[][] r9 = new int[r5][]
            int[] r1 = new int[r3]
            r0 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            r1[r4] = r0
            r9[r4] = r1
            int[] r0 = new int[r4]
            r9[r3] = r0
            int[] r1 = new int[r5]
            android.content.Context r11 = r12.D
            int r0 = r12.F
            int r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r11, r0)
            r0 = 127(0x7f, float:1.78E-43)
            int r0 = com.bytedance.common.utility.UIUtils.setColorAlpha(r11, r0)
            r1[r4] = r0
            android.content.Context r11 = r12.D
            int r0 = r12.F
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r11, r0)
            r1[r3] = r0
            r10.<init>(r9, r1)
            r2.setTextColor(r10)
            r2.setGravity(r8)
            int r0 = r12.d
            r2.setPadding(r0, r4, r0, r4)
            if (r14 == 0) goto L6e
            android.content.Context r0 = r12.D
            android.graphics.drawable.Drawable r1 = com.ixigua.utility.XGContextCompat.getDrawable(r0, r14)
            r0 = 0
            r2.setCompoundDrawablesWithIntrinsicBounds(r1, r0, r0, r0)
        L6e:
            android.content.Context r8 = r12.D
            if (r8 == 0) goto L8b
            int[] r1 = new int[r3]
            r0 = 16842964(0x10100d4, float:2.3694152E-38)
            r1[r4] = r0
            r0 = 2131886864(0x7f120310, float:1.9408319E38)
            android.content.res.TypedArray r1 = r8.obtainStyledAttributes(r0, r1)
            if (r1 == 0) goto L8b
            int r0 = r1.getResourceId(r4, r4)
            r1.recycle()
            if (r0 > 0) goto L8c
        L8b:
            r0 = 0
        L8c:
            r2.setBackgroundResource(r0)
        L8f:
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            if (r0 != 0) goto L98
            r2.setText(r15)
        L98:
            if (r13 == r7) goto La2
            r2.setId(r13)
            java.lang.String r0 = "com.ixigua.commonui.uikit.bar.XGTitleBar.generateButton()"
            com.bytedance.timon.scenecontext.util.SceneContextHookUtil.setViewInvokePoint(r2, r0)
        La2:
            int r1 = r12.z
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == r3) goto Lb9
            if (r1 != r5) goto Lad
            r2.setScaleY(r0)
        Lad:
            r0 = r17
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r0)
            r6.addView(r2, r4)
            r12.setTitleMaxWidth(r6)
            return r2
        Lb9:
            r2.setScaleX(r0)
            goto Lad
        Lbd:
            com.ixigua.commonui.uikit.basic.XGButton r2 = new com.ixigua.commonui.uikit.basic.XGButton
            android.content.Context r0 = r12.D
            r2.<init>(r0)
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r1.<init>(r9, r9)
            r1.gravity = r8
            int r0 = r12.f
            r1.setMargins(r0, r4, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
            r2.setIconLeft(r14)
            r2.setButtonSize(r3)
            r0 = 101(0x65, float:1.42E-43)
            r2.setButtonStyle(r0)
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r3)
            r2.setTypeface(r0)
            goto L8f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.commonui.uikit.bar.XGTitleBar.LIZIZ(int, int, java.lang.CharSequence, com.ixigua.commonui.uikit.bar.XGTitleBar$BUTTON_STYLE, android.view.View$OnClickListener):android.widget.TextView");
    }
}
