package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C0ZAZ;
import X.C1485805kz;
import X.C2144108Lk;
import Y.ARunnableS364S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class DmtDefaultView extends ScrollView implements IColorChangeListener, IScreenSizeView, C0ZAZ {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public boolean B;
    public DmtDefaultStatus a;
    public int b;
    public int c;
    public LinearLayout d;
    public ImageView e;
    public DmtTextView f;
    public DmtTextView g;
    public DmtTextView h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7584m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7585t;
    public boolean u;
    public View.OnClickListener v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    public DmtDefaultView() {
        throw null;
    }

    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            if (i >= 0) {
                this.b = i;
            } else if (i != -2) {
            } else {
                throw new IllegalArgumentException("DmtDefaultView doesn't support layout_height set to WRAP_CONTENT!");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getButtonString() {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView == 0) {
            return "";
        }
        if (dmtTextView instanceof C2144108Lk) {
            return ((C2144108Lk) dmtTextView).getTextString();
        }
        CharSequence text = dmtTextView.getText();
        if (text == null) {
            return "";
        }
        return text.toString();
    }

    public String getDescString() {
        DmtTextView dmtTextView = this.g;
        if (dmtTextView == null || dmtTextView.getText() == null) {
            return "";
        }
        return this.g.getText().toString();
    }

    public final void LJFF() {
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.g = dmtTextView;
        DmtDefaultStatus dmtDefaultStatus = this.a;
        if (dmtDefaultStatus.LJIILL) {
            dmtTextView.setText(dmtDefaultStatus.LJFF);
            if (this.a.LJIILLIIL) {
                this.g.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
    }

    public final void LJI() {
        int i;
        LIZIZ();
        if (this.x) {
            this.b = ScreenUtils.getScreenHeight(getContext()) - this.z;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            this.y = iArr[1];
        }
        DmtDefaultStatus dmtDefaultStatus = this.a;
        if (dmtDefaultStatus != null && (i = this.b) >= this.i) {
            if (dmtDefaultStatus.LJIILIIL) {
                int i2 = (int) ((i * 0.2f) + 0.5f);
                if (this.x && !this.A) {
                    i2 -= this.y;
                }
                LJIIL(i2, this.e);
                DmtDefaultStatus dmtDefaultStatus2 = this.a;
                if (dmtDefaultStatus2.LJIJ) {
                    if (dmtDefaultStatus2.LJIJI) {
                        LJIIL(this.p, this.h);
                    } else {
                        int iLJ = (((((((this.b - i2) - this.r) - this.j) - LJ(this.f)) - this.k) - LJ(this.g)) - this.f7584m) - this.l;
                        if (this.x) {
                            iLJ -= this.y;
                        }
                        setButtonMargin(iLJ);
                    }
                }
            } else if (dmtDefaultStatus.LJIILJJIL) {
                int i3 = (int) ((i * 0.3f) + 0.5f);
                if (this.x) {
                    i3 -= this.y;
                }
                LJIIL(i3, this.f);
                if (this.a.LJIJ) {
                    int iLJ2 = (((((this.b - i3) - LJ(this.f)) - this.k) - LJ(this.g)) - this.f7584m) - this.l;
                    if (this.x) {
                        iLJ2 -= this.y;
                    }
                    setButtonMargin(iLJ2);
                }
            } else {
                int i4 = (int) ((i * 0.3f) + 0.5f);
                if (this.x) {
                    i4 -= this.y;
                }
                LJIIL(i4, this.g);
            }
            this.g.requestLayout();
            if (this.y != 0 && this.B) {
                this.d.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r6 = this;
            r0 = 2131402656(0x7f0a9fa0, float:1.8426228E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r2
            r6.f = r2
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r1 = r6.a
            boolean r0 = r1.LJIILJJIL
            if (r0 == 0) goto L16
            java.lang.CharSequence r0 = r1.LJ
            r2.setText(r0)
        L16:
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r0 = r6.a
            boolean r0 = r0.LJIIZILJ
            if (r0 == 0) goto L24
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r6.f
            r0 = 2131887904(0x7f120720, float:1.9410428E38)
            androidx.core.widget.TextViewCompat.setTextAppearance(r1, r0)
        L24:
            com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus r4 = r6.a
            boolean r0 = r4.LJIJ
            if (r0 == 0) goto L81
            android.widget.LinearLayout r5 = r6.d
            com.bytedance.ies.dmt.ui.widget.ButtonStyle r1 = r4.LJII
            com.bytedance.ies.dmt.ui.widget.ButtonStyle r0 = com.bytedance.ies.dmt.ui.widget.ButtonStyle.SOLID
            if (r1 != r0) goto L8b
            com.bytedance.ies.dmt.ui.widget.DmtTextView r3 = new com.bytedance.ies.dmt.ui.widget.DmtTextView
            android.view.ContextThemeWrapper r2 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r6.getContext()
            r0 = 2131887903(0x7f12071f, float:1.9410426E38)
            r2.<init>(r1, r0)
            r3.<init>(r2)
        L43:
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            int r1 = r6.n
            int r0 = r6.f7584m
            r2.<init>(r1, r0)
            r0 = 1
            r2.gravity = r0
            r5.addView(r3, r2)
            r0 = 17
            r3.setGravity(r0)
            java.lang.String r0 = r4.LJIIIIZZ
            r3.setText(r0)
            boolean r0 = r4.LJIIIZ
            if (r0 == 0) goto L85
            com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited r0 = com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited.LIZ
            r0.getClass()
            com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited$getter$1 r0 = com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited.LIZIZ
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L85
            X.05J4 r2 = new X.05J4
            android.view.View$OnClickListener r1 = r4.LJIIJ
            java.lang.String r0 = r4.LJIIIIZZ
            r2.<init>(r1, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r2)
        L7f:
            r6.h = r3
        L81:
            r6.LJFF()
            return
        L85:
            android.view.View$OnClickListener r0 = r4.LJIIJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r0)
            goto L7f
        L8b:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r3 = new com.bytedance.ies.dmt.ui.widget.DmtTextView
            android.view.ContextThemeWrapper r2 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r6.getContext()
            r0 = 2131887902(0x7f12071e, float:1.9410424E38)
            r2.<init>(r1, r0)
            r3.<init>(r2)
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.dmt.ui.widget.DmtDefaultView.LJII():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ() throws Resources.NotFoundException {
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int i2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5;
        if (this.d == null || this.a == null) {
            return;
        }
        Resources resources = getResources();
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            if (this.a.LJIIZILJ) {
                if (this.w == 0) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062482);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062481);
                }
                dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor5);
            } else {
                if (this.w == 0) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06247e);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06247d);
                }
                dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4);
            }
        }
        DmtTextView dmtTextView2 = this.g;
        if (dmtTextView2 != null) {
            int i3 = this.a.LJI;
            if (i3 != 0) {
                dmtTextView2.setTextSize(0, i3);
            }
            DmtTextView dmtTextView3 = this.g;
            if (this.w == 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062482);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060198);
            }
            dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3);
        }
        DmtTextView dmtTextView4 = this.h;
        if (dmtTextView4 != 0) {
            if (dmtTextView4 instanceof C2144108Lk) {
                ((C2144108Lk) dmtTextView4).onColorModeChange(this.w);
                return;
            }
            ButtonStyle buttonStyle = this.a.LJII;
            ButtonStyle buttonStyle2 = ButtonStyle.SOLID;
            if (buttonStyle == buttonStyle2) {
                if (this.w == 0) {
                    i2 = R.drawable.__res_0x7f0873ad;
                } else {
                    i2 = R.drawable.__res_0x7f080181;
                }
                dmtTextView4.setBackgroundResource(i2);
            } else {
                if (this.w == 0) {
                    i = R.drawable.__res_0x7f0873ac;
                } else {
                    i = R.drawable.__res_0x7f080180;
                }
                dmtTextView4.setBackgroundResource(i);
            }
            DmtDefaultStatus dmtDefaultStatus = this.a;
            if (dmtDefaultStatus.LJIJJ) {
                dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.a.LJIIL));
                return;
            }
            if (dmtDefaultStatus.LJII == buttonStyle2) {
                if (this.w == 0) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06247a);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f062479);
                }
                dmtTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                return;
            }
            if (this.w == 0) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06247e);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06247d);
            }
            dmtTextView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    public final void LJIIIIZZ() {
        LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setScrollY(0);
        if (this.x) {
            this.b = ScreenUtils.getScreenHeight(getContext()) - this.z;
        }
        DmtDefaultStatus dmtDefaultStatus = this.a;
        if (dmtDefaultStatus != null && this.b >= this.i) {
            if (dmtDefaultStatus.LJIILIIL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1f3f, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_empty);
                this.e = imageView;
                try {
                    DmtDefaultStatus dmtDefaultStatus2 = this.a;
                    if (dmtDefaultStatus2.LIZJ > 0) {
                        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), this.a.LIZJ));
                    } else {
                        imageView.setImageDrawable(dmtDefaultStatus2.LIZLLL);
                    }
                    DmtDefaultStatus dmtDefaultStatus3 = this.a;
                    if (dmtDefaultStatus3.LIZ > 0 && dmtDefaultStatus3.LIZIZ > 0) {
                        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
                        DmtDefaultStatus dmtDefaultStatus4 = this.a;
                        layoutParams.width = dmtDefaultStatus4.LIZ;
                        layoutParams.height = dmtDefaultStatus4.LIZIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
                    }
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt12", "inv", "java/lang/NullPointerException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                LJII();
                DmtDefaultStatus dmtDefaultStatus5 = this.a;
                if (dmtDefaultStatus5.LJIJI) {
                    LinearLayout linearLayout = this.d;
                    DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120721));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = this.o;
                    linearLayout.addView(dmtTextView, layoutParams2);
                    dmtTextView.setText(dmtDefaultStatus5.LJIIJJI);
                    this.a.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, null);
                }
                LIZ(this.d);
            } else if (dmtDefaultStatus.LJIILJJIL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1f3e, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                LJII();
                LIZ(this.d);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1f3d, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                LJFF();
                LIZ(this.d);
            }
            View.OnClickListener onClickListener = this.v;
            if (onClickListener != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, onClickListener);
            }
            this.s = true;
            LJIIJ();
            if (this.B) {
                this.d.setVisibility(4);
            }
            boolean z = this.f7585t;
            if (z) {
                LIZJ(Boolean.valueOf(z));
            } else {
                boolean z2 = this.u;
                if (z2) {
                    LIZLLL(Boolean.valueOf(z2));
                }
            }
            if (ViewCompat.getLayoutDirection(this) == 1) {
                setLayoutDirection(0);
                this.d.setLayoutDirection(1);
            }
            LJI();
        }
    }

    public void setSupportDelayVisible(boolean z) {
        this.B = z;
    }

    public final void LJIIJJI(String str) {
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
        }
    }

    public final void LJIIIZ(String str) {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null && !(dmtTextView instanceof DmtButton)) {
            dmtTextView.setText(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        if (this.w != i) {
            this.w = i;
            LJIIJ();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.v = onClickListener;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, onClickListener);
        }
    }

    public final void LIZ(LinearLayout linearLayout) {
        linearLayout.addView(new Space(getContext()), new LinearLayout.LayoutParams(-1, this.l));
    }

    public final int LJ(DmtTextView dmtTextView) {
        dmtTextView.measure(View.MeasureSpec.makeMeasureSpec(this.c - (this.q * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return dmtTextView.getMeasuredHeight();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.x = true;
        this.z = i;
        if (this.a != null) {
            if (this.s) {
                LJI();
            } else {
                LJIIIIZZ();
            }
        }
    }

    private void setButtonMargin(int i) {
        int i2 = this.l;
        if (i < i2) {
            LJIIL(i2, this.h);
            return;
        }
        int i3 = (int) ((this.b * 0.2f) + 0.5f);
        if (i3 < i2) {
            LJIIL(i, this.h);
            return;
        }
        int i4 = i - (i3 - i2);
        if (i4 > i2) {
            LJIIL(i4, this.h);
        } else {
            LJIIL(i2, this.h);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.dmt12", "com_bytedance_ies_dmt_ui_widget_DmtDefaultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(Boolean bool) {
        this.f7585t = bool.booleanValue();
        if (bool.booleanValue()) {
            DmtTextView dmtTextView = this.f;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
            }
            DmtTextView dmtTextView2 = this.g;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
            }
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                if (this.a.LJII == ButtonStyle.SOLID) {
                    dmtTextView3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080181));
                } else {
                    dmtTextView3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873ab));
                }
                if (!this.a.LJIJJ) {
                    this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095));
                }
            }
        }
    }

    public final void LIZLLL(Boolean bool) {
        this.u = bool.booleanValue();
        if (bool.booleanValue()) {
            DmtTextView dmtTextView = this.f;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
            }
            DmtTextView dmtTextView2 = this.g;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
            }
            DmtTextView dmtTextView3 = this.h;
            if (dmtTextView3 != null) {
                if (this.a.LJII == ButtonStyle.SOLID) {
                    dmtTextView3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873ad));
                } else {
                    dmtTextView3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873ac));
                }
                if (!this.a.LJIJJ) {
                    this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse));
                }
            }
        }
    }

    @Override // X.C0ZAZ
    public void setStatus(DmtDefaultStatus dmtDefaultStatus) {
        if (dmtDefaultStatus == null) {
            return;
        }
        this.a = dmtDefaultStatus;
        if (!dmtDefaultStatus.LJIJ || (dmtDefaultStatus.LJIILJJIL && dmtDefaultStatus.LJIILL)) {
            if (dmtDefaultStatus.LJIJI) {
                if (!TextUtils.isEmpty(dmtDefaultStatus.LJIIJJI)) {
                    DmtDefaultStatus dmtDefaultStatus2 = this.a;
                    if (!dmtDefaultStatus2.LJIILIIL || !dmtDefaultStatus2.LJIILJJIL || !dmtDefaultStatus2.LJIILL || !dmtDefaultStatus2.LJIJ) {
                        throw new IllegalArgumentException("extra text must with all elements!");
                    }
                } else {
                    throw new IllegalArgumentException("extra text should not be empty String!");
                }
            }
            DmtDefaultStatus dmtDefaultStatus3 = this.a;
            if (dmtDefaultStatus3.LJIILJJIL) {
                if (TextUtils.isEmpty(dmtDefaultStatus3.LJ)) {
                    throw new IllegalArgumentException("title text should not be empty String!");
                }
            } else if (dmtDefaultStatus3.LJIILL) {
                if (!TextUtils.isEmpty(dmtDefaultStatus3.LJFF)) {
                    if (this.a.LJIILIIL) {
                        throw new IllegalArgumentException("desc text should only have itself!");
                    }
                } else {
                    throw new IllegalArgumentException("desc text should not be empty String!");
                }
            }
            this.s = false;
            if (this.b > 0) {
                LJIIIIZZ();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("button must with title and description!");
    }

    public static void LJIIL(int i, View view) {
        ((LinearLayout.LayoutParams) view.getLayoutParams()).topMargin = i;
    }

    public DmtDefaultView(Context context, AttributeSet attributeSet) {
        DmtDefaultStatus dmtDefaultStatus;
        Context context2;
        TypedArray typedArrayObtainStyledAttributes;
        ButtonStyle buttonStyle;
        super(context, attributeSet, 0);
        this.w = C1485805kz.LIZ.LIZ;
        this.A = false;
        LIZIZ();
        if (attributeSet != null && (typedArrayObtainStyledAttributes = (context2 = getContext()).obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404bf, R.attr.__res_0x7f0404c0, R.attr.__res_0x7f0404c2, R.attr.__res_0x7f0404c6, R.attr.__res_0x7f0404c8, R.attr.__res_0x7f0404d9})) != null) {
            dmtDefaultStatus = new DmtDefaultStatus();
            if (typedArrayObtainStyledAttributes.hasValue(4)) {
                dmtDefaultStatus.LIZLLL = context2.getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(4, 0));
                dmtDefaultStatus.LJIILIIL = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                dmtDefaultStatus.LJIIIIZZ = typedArrayObtainStyledAttributes.getString(1);
                dmtDefaultStatus.LJIJ = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                if (typedArrayObtainStyledAttributes.getInt(0, 1) == 1) {
                    buttonStyle = ButtonStyle.SOLID;
                } else {
                    buttonStyle = ButtonStyle.BORDER;
                }
                dmtDefaultStatus.LJII = buttonStyle;
                dmtDefaultStatus.LJIJ = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                dmtDefaultStatus.LJ = typedArrayObtainStyledAttributes.getString(5);
                dmtDefaultStatus.LJIILJJIL = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                dmtDefaultStatus.LJFF = typedArrayObtainStyledAttributes.getString(2);
                dmtDefaultStatus.LJIILL = true;
            }
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                dmtDefaultStatus.LJIIJJI = typedArrayObtainStyledAttributes.getString(3);
                dmtDefaultStatus.LJIJI = true;
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            dmtDefaultStatus = null;
        }
        Resources resources = getContext().getResources();
        this.i = resources.getDimensionPixelSize(R.dimen.__res_0x7f070341);
        this.j = resources.getDimensionPixelSize(R.dimen.__res_0x7f070344);
        this.k = resources.getDimensionPixelSize(R.dimen.__res_0x7f070338);
        this.l = resources.getDimensionPixelSize(R.dimen.__res_0x7f070342);
        this.n = resources.getDimensionPixelSize(R.dimen.__res_0x7f070336);
        this.f7584m = resources.getDimensionPixelSize(R.dimen.__res_0x7f070333);
        this.o = resources.getDimensionPixelSize(R.dimen.__res_0x7f070339);
        this.p = resources.getDimensionPixelSize(R.dimen.__res_0x7f070334);
        this.q = resources.getDimensionPixelSize(R.dimen.__res_0x7f070590);
        this.r = resources.getDimensionPixelSize(R.dimen.__res_0x7f07033c);
        if (dmtDefaultStatus != null) {
            if (dmtDefaultStatus.LJIILIIL || dmtDefaultStatus.LJIJ || dmtDefaultStatus.LJIILJJIL || dmtDefaultStatus.LJIILL || dmtDefaultStatus.LJIJI) {
                setStatus(dmtDefaultStatus);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.b != i2 || this.c != i) {
            this.c = i;
            this.b = i2;
            LinearLayout linearLayout = this.d;
            if (linearLayout == null) {
                TimonTransmit.android_view_View_post(this, new ARunnableS364S0100000_28(this, 1));
            } else {
                TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0kXo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtDefaultView dmtDefaultView = this.a;
                        if (dmtDefaultView.a != null) {
                            if (dmtDefaultView.s) {
                                dmtDefaultView.LJI();
                            } else {
                                dmtDefaultView.LJIIIIZZ();
                            }
                        }
                    }
                });
            }
        }
    }
}
