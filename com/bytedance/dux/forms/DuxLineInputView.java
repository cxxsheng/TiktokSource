package com.bytedance.dux.forms;

import X.AbstractC841000WsB;
import X.C0BGZ;
import X.C0XNL;
import X.C1111104Gc;
import X.C2283141EIb;
import X.C841220WsX;
import X.InterfaceC2283201EIh;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.divider.DuxDivider;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class DuxLineInputView extends AbstractC841000WsB {
    public static final /* synthetic */ int N = 0;
    public final boolean A;
    public final int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7504J;
    public final int K;
    public String L;
    public String M;
    public int h;
    public final TextView i;
    public final AppCompatEditText j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f7505m;
    public final ImageView n;
    public final ImageView o;
    public final DuxDivider p;
    public final RelativeLayout q;
    public final RelativeLayout r;
    public final ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f7506t;
    public final ViewGroup u;
    public final ViewGroup v;
    public final ViewGroup w;
    public final String x;
    public Config y;
    public C2283141EIb z;

    public final ViewGroup getActionContainer() {
        return this.w;
    }

    public final int getArrangeDirection() {
        return this.h;
    }

    public final Config getConfig() {
        return this.y;
    }

    public final DuxDivider getDivider() {
        return this.p;
    }

    public final AppCompatEditText getEditText() {
        return this.j;
    }

    public final ViewGroup getInputContainer() {
        return this.v;
    }

    @Override // X.AbstractC841000WsB
    public EditText getInterEditText() {
        return this.j;
    }

    public final ImageView getIvAction() {
        return this.o;
    }

    public final ImageView getIvClear() {
        return this.n;
    }

    public final ImageView getIvTitleIcon() {
        return this.s;
    }

    public final RelativeLayout getPrefixContainer() {
        return this.q;
    }

    public final RelativeLayout getSuffixContainer() {
        return this.r;
    }

    public final ViewGroup getTitleContainer() {
        return this.u;
    }

    public final TextView getTvAction() {
        return this.f7505m;
    }

    public final TextView getTvCounter() {
        return this.l;
    }

    public final TextView getTvErrorTips() {
        return this.k;
    }

    public final TextView getTvInputTips() {
        return this.f7506t;
    }

    public final TextView getTvTitle() {
        return this.i;
    }

    public final String getText() {
        return String.valueOf(this.j.getText());
    }

    public final void hideClear() {
        ViewExtensionsKt.makeGone(this.n);
        this.y.LIZJ = false;
    }

    public final void showClear() {
        ViewExtensionsKt.LJIIIIZZ(this.n);
        this.y.LIZJ = false;
    }

    public final void E1() {
        ViewExtensionsKt.makeGone(this.i);
        if (this.s.getVisibility() != 0) {
            ViewExtensionsKt.makeGone(this.u);
        }
        this.C = false;
    }

    public final void I1() {
        if (this.o.getVisibility() != 0) {
            ViewExtensionsKt.LJIIIIZZ(this.o);
        }
        this.I = true;
    }

    public final void D1() {
        ViewExtensionsKt.makeGone(this.k);
        this.p.setStyle(0);
        CharSequence text = this.f7506t.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            L1(this.f7506t.getText().toString());
        }
        this.D = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        float f = 44;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewExtensionsKt.expandTouchArea(this.w, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewExtensionsKt.increaseHitAreaForViews(this.w, iRoundToInt, iRoundToInt, this.f7505m, this.o);
    }

    public final void H1() {
        int iRoundToInt;
        View.OnClickListener onClickListener;
        setAdaptLargeFontInternal(this.y.LJJII);
        String str = this.y.LIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            this.i.setText(this.y.LIZ);
        } else {
            this.C = false;
        }
        if (this.C) {
            ViewExtensionsKt.LJIIIIZZ(this.i);
            if (this.u.getVisibility() != 0) {
                ViewExtensionsKt.LJIIIIZZ(this.u);
            }
            this.C = true;
        } else {
            E1();
        }
        Drawable drawable = this.y.LJIJ;
        if (drawable != null) {
            this.s.setImageDrawable(drawable);
            this.f7504J = true;
        }
        if (this.f7504J) {
            if (this.u.getVisibility() != 0) {
                ViewExtensionsKt.LJIIIIZZ(this.u);
            }
            ViewExtensionsKt.LJIIIIZZ(this.s);
            this.f7504J = true;
        } else {
            ViewExtensionsKt.makeGone(this.s);
            if (this.i.getVisibility() != 0 || TextUtils.isEmpty(this.i.getText())) {
                ViewExtensionsKt.makeGone(this.u);
            }
            this.f7504J = false;
        }
        if (this.y.LJIJJ) {
            TextWatcher textWatcher = new TextWatcher() { // from class: X.0QVc
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable != null && editable.length() != 0) {
                        this.a.showClear();
                    } else {
                        this.a.hideClear();
                    }
                }
            };
            getTextWatchers().add(new WeakReference<>(textWatcher));
            this.j.addTextChangedListener(textWatcher);
        }
        Config config = this.y;
        if (config.LIZIZ && config.LJI != null) {
            this.z = new C2283141EIb(this);
            ArrayList<WeakReference<TextWatcher>> textWatchers = getTextWatchers();
            C2283141EIb c2283141EIb = this.z;
            Intrinsics.checkNotNull(c2283141EIb);
            textWatchers.add(new WeakReference<>(c2283141EIb));
            this.j.addTextChangedListener(this.z);
            ViewExtensionsKt.LJIIIIZZ(this.l);
        }
        if (!this.y.LIZJ) {
            hideClear();
            this.j.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0FOn
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    if (z) {
                        DuxLineInputView duxLineInputView = this.a;
                        Object systemService = duxLineInputView.getContext().getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(duxLineInputView, 0);
                        return;
                    }
                    DuxLineInputView duxLineInputView2 = this.a;
                    Object systemService2 = duxLineInputView2.getContext().getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService2).hideSoftInputFromWindow(duxLineInputView2.getWindowToken(), 0);
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS43S0100000_6(this, 331));
            if (TextUtils.isEmpty(this.j.getText())) {
                ViewExtensionsKt.makeGone(this.n);
            }
            this.j.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1EIc
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    if (z) {
                        DuxLineInputView duxLineInputView = this.a;
                        if (duxLineInputView.y.LJIJJ && TextUtils.isEmpty(duxLineInputView.getText())) {
                            this.a.hideClear();
                        } else {
                            this.a.showClear();
                        }
                        DuxLineInputView duxLineInputView2 = this.a;
                        Object systemService = duxLineInputView2.getContext().getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(duxLineInputView2, 0);
                        return;
                    }
                    DuxLineInputView duxLineInputView3 = this.a;
                    if (duxLineInputView3.y.LJJ || TextUtils.isEmpty(duxLineInputView3.getText())) {
                        this.a.hideClear();
                    }
                    DuxLineInputView duxLineInputView4 = this.a;
                    Object systemService2 = duxLineInputView4.getContext().getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService2).hideSoftInputFromWindow(duxLineInputView4.getWindowToken(), 0);
                }
            });
        }
        String str2 = this.y.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            this.j.setHint(this.y.LIZLLL);
        }
        if (this.y.LJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.q);
            this.q.addView(this.y.LJ, new ConstraintLayout.LayoutParams(-2, -2));
            ViewExtensionsKt.LJIIIIZZ(this.q);
            this.F = true;
        }
        if (this.y.LJFF != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.r);
            this.r.addView(this.y.LJFF, new ConstraintLayout.LayoutParams(-2, -2));
            ViewExtensionsKt.LJIIIIZZ(this.r);
            this.G = true;
        }
        Config config2 = this.y;
        if (config2.LJIJI) {
            config2.LJII = false;
        }
        if (config2.LJII) {
            ViewExtensionsKt.LJIIIIZZ(this.p);
            this.y.LJII = true;
        } else {
            ViewExtensionsKt.makeGone(this.p);
            this.y.LJII = false;
        }
        String str3 = this.y.LJIIIIZZ;
        if (str3 != null && str3.length() != 0) {
            this.f7505m.setText(this.y.LJIIIIZZ);
            Integer num = this.y.LJIILLIIL;
            if (num != null) {
                TextView textView = this.f7505m;
                Intrinsics.checkNotNull(num);
                textView.setTextColor(num.intValue());
            } else {
                this.f7505m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            }
            Config config3 = this.y;
            if (config3.LJIIJJI && (onClickListener = config3.LJIILIIL) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f7505m, onClickListener);
            }
            ViewExtensionsKt.LJIIIIZZ(this.f7505m);
            this.H = true;
        }
        if (this.y.LJIIIZ != null) {
            ArrayList<WeakReference<TextWatcher>> textWatchers2 = getTextWatchers();
            TextWatcher textWatcher2 = this.y.LJIIIZ;
            Intrinsics.checkNotNull(textWatcher2);
            textWatchers2.add(new WeakReference<>(textWatcher2));
            this.j.addTextChangedListener(this.y.LJIIIZ);
        }
        Drawable drawable2 = this.y.LJIIL;
        if (drawable2 != null) {
            this.o.setImageDrawable(drawable2);
            View.OnClickListener onClickListener2 = this.y.LJIILJJIL;
            if (onClickListener2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o, onClickListener2);
            }
            I1();
        }
        if (!TextUtils.isEmpty(this.y.LJIILL)) {
            String str4 = this.y.LJIILL;
            Intrinsics.checkNotNull(str4);
            L1(str4);
        }
        if (this.y.LJIIZILJ != null) {
            ViewGroup viewGroup = this.v;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                Integer num2 = this.y.LJIIZILJ;
                Intrinsics.checkNotNull(num2);
                marginLayoutParams.height = num2.intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else if (getAdaptLargeFont()) {
            ViewGroup viewGroup2 = this.v;
            ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        } else {
            ViewGroup viewGroup3 = this.v;
            ViewGroup.LayoutParams layoutParams3 = viewGroup3.getLayoutParams();
            if (layoutParams3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                if (this.h == 1) {
                    if (this.y.LJIJI) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                marginLayoutParams2.height = iRoundToInt;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        if (this.y.LJIJJLI) {
            AppCompatEditText appCompatEditText = this.j;
            appCompatEditText.setSingleLine(false);
            appCompatEditText.setLines(this.K);
        } else {
            this.j.setSingleLine(true);
        }
        String str5 = this.x;
        if (str5 != null && str5.length() != 0) {
            setText(this.x);
        }
        if (this.A && this.y.LJIJ == null) {
            if (this.u.getVisibility() != 0) {
                ViewExtensionsKt.LJIIIIZZ(this.u);
            }
            ViewExtensionsKt.LJIIIIZZ(this.s);
            this.f7504J = true;
        }
        this.j.setGravity(this.B);
        View.OnFocusChangeListener onFocusChangeListener = this.y.LJIIJ;
        if (onFocusChangeListener != null) {
            Intrinsics.checkNotNull(onFocusChangeListener);
            setEditTextOnFocusChangeListener(onFocusChangeListener);
        }
        if (this.C) {
            ViewExtensionsKt.LJIIIIZZ(this.i);
            if (this.u.getVisibility() != 0) {
                ViewExtensionsKt.LJIIIIZZ(this.u);
            }
            this.C = true;
        } else {
            E1();
        }
        if (this.D) {
            String str6 = this.L;
            Intrinsics.checkNotNull(str6);
            if (str6 != null) {
                ViewExtensionsKt.LJIIIIZZ(this.k);
                this.k.setText(str6);
                this.p.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156));
                if (ViewExtensionsKt.isVisibile(this.f7506t)) {
                    ViewExtensionsKt.makeGone(this.f7506t);
                    this.E = false;
                }
                this.D = true;
                this.L = str6;
            }
        } else {
            D1();
        }
        if (this.E) {
            String str7 = this.M;
            Intrinsics.checkNotNull(str7);
            L1(str7);
        } else {
            ViewExtensionsKt.makeGone(this.f7506t);
            this.E = false;
        }
        if (this.F) {
            ViewExtensionsKt.LJIIIIZZ(this.q);
            this.F = true;
        } else {
            ViewExtensionsKt.makeGone(this.q);
            this.F = false;
        }
        if (this.G) {
            ViewExtensionsKt.LJIIIIZZ(this.r);
            this.G = true;
        } else {
            ViewExtensionsKt.makeGone(this.r);
            this.G = false;
        }
        if (this.H) {
            ViewExtensionsKt.LJIIIIZZ(this.f7505m);
            this.H = true;
        } else {
            ViewExtensionsKt.makeGone(this.f7505m);
            this.H = false;
        }
        if (this.I) {
            I1();
        } else {
            if (this.o.getVisibility() == 0) {
                ViewExtensionsKt.makeGone(this.o);
            }
            this.I = false;
        }
        setMode(this.y.LJIL, null);
        if (getAdaptLargeFont()) {
            if (this.h == 0) {
                this.i.setTextSize(2, 13.0f);
                ViewGroup viewGroup4 = this.u;
                ViewGroup.LayoutParams layoutParams4 = viewGroup4.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams4);
                    float f = 8;
                    this.u.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                this.i.setTextSize(2, 15.0f);
            }
            this.f7505m.setTextSize(2, 15.0f);
            this.l.setTextSize(2, 11.0f);
            ImageView imageView = this.n;
            ViewGroup.LayoutParams layoutParams5 = imageView.getLayoutParams();
            if (layoutParams5 != null) {
                float f2 = 20;
                layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams5);
                ImageView imageView2 = this.o;
                ViewGroup.LayoutParams layoutParams6 = imageView2.getLayoutParams();
                if (layoutParams6 != null) {
                    layoutParams6.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams6.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams6);
                    ImageView imageView3 = this.s;
                    ViewGroup.LayoutParams layoutParams7 = imageView3.getLayoutParams();
                    if (layoutParams7 != null) {
                        float f3 = 10;
                        layoutParams7.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams7.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams7);
                        TextView textView2 = this.k;
                        ViewGroup.LayoutParams layoutParams8 = textView2.getLayoutParams();
                        if (layoutParams8 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams8;
                            marginLayoutParams3.width = 0;
                            marginLayoutParams3.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams3);
                            this.k.setMaxLines(1);
                            TextView textView3 = this.f7506t;
                            ViewGroup.LayoutParams layoutParams9 = textView3.getLayoutParams();
                            if (layoutParams9 != null) {
                                ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
                                ((ViewGroup.MarginLayoutParams) layoutParams10).width = 0;
                                layoutParams10.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                layoutParams10.goneEndMargin = 0;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams10);
                                this.f7506t.setMaxLines(1);
                                ConstraintSet constraintSet = new ConstraintSet();
                                constraintSet.clone(this);
                                DuxDivider duxDivider = this.p;
                                ViewGroup.LayoutParams layoutParams11 = duxDivider.getLayoutParams();
                                if (layoutParams11 != null) {
                                    layoutParams11.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxDivider, layoutParams11);
                                    constraintSet.connect(this.k.getId(), 7, this.l.getId(), 6);
                                    constraintSet.connect(this.f7506t.getId(), 7, this.l.getId(), 6);
                                    constraintSet.applyTo(this);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        if (this.y.LJJIII && getAdaptLargeFont()) {
            if (this.h == 0) {
                C1111104Gc.LIZJ(this.i, 13.0f);
            } else {
                C1111104Gc.LIZJ(this.i, 15.0f);
            }
            C1111104Gc.LIZ(10, 10, this.s);
            C1111104Gc.LIZJ(this.j, 15.0f);
            C1111104Gc.LIZ(20, 20, this.n);
            C1111104Gc.LIZ(20, 20, this.o);
            C1111104Gc.LIZJ(this.f7505m, 15.0f);
            C1111104Gc.LIZJ(this.k, 11.0f);
            C1111104Gc.LIZJ(this.f7506t, 11.0f);
            C1111104Gc.LIZJ(this.l, 12.0f);
        }
    }

    public static final class Config {
        public String LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public String LIZLLL;
        public View LJ;
        public View LJFF;
        public Integer LJI;
        public boolean LJII;
        public final String LJIIIIZZ;
        public TextWatcher LJIIIZ;
        public View.OnFocusChangeListener LJIIJ;
        public final boolean LJIIJJI;
        public Drawable LJIIL;
        public final View.OnClickListener LJIILIIL;
        public View.OnClickListener LJIILJJIL;
        public String LJIILL;
        public final Integer LJIILLIIL;
        public Integer LJIIZILJ;
        public final Drawable LJIJ;
        public boolean LJIJI;
        public boolean LJIJJ;
        public boolean LJIJJLI;
        public int LJIL;
        public boolean LJJ;
        public InterfaceC2283201EIh LJJI;
        public C0BGZ LJJIFFI;
        public Boolean LJJII;
        public boolean LJJIII;

        public final void setEditTextOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
            this.LJIIJ = onFocusChangeListener;
        }

        public final void setHintText(String str) {
            this.LIZLLL = str;
        }

        public final void setMode(int i) {
            this.LJIL = i;
        }

        public Config(String str, boolean z, boolean z2, String str2, View view, View view2, Integer num, boolean z3, String str3, TextWatcher textWatcher, View.OnFocusChangeListener onFocusChangeListener, boolean z4, Drawable drawable, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, String str4, Integer num2, Integer num3, Drawable drawable2, boolean z5, boolean z6, boolean z7, int i, boolean z8, InterfaceC2283201EIh interfaceC2283201EIh, C0BGZ c0bgz, Boolean bool, boolean z9) {
            this.LIZ = str;
            this.LIZIZ = z;
            this.LIZJ = z2;
            this.LIZLLL = str2;
            this.LJ = view;
            this.LJFF = view2;
            this.LJI = num;
            this.LJII = z3;
            this.LJIIIIZZ = str3;
            this.LJIIIZ = textWatcher;
            this.LJIIJ = onFocusChangeListener;
            this.LJIIJJI = z4;
            this.LJIIL = drawable;
            this.LJIILIIL = onClickListener;
            this.LJIILJJIL = onClickListener2;
            this.LJIILL = str4;
            this.LJIILLIIL = num2;
            this.LJIIZILJ = num3;
            this.LJIJ = drawable2;
            this.LJIJI = z5;
            this.LJIJJ = z6;
            this.LJIJJLI = z7;
            this.LJIL = i;
            this.LJJ = z8;
            this.LJJI = interfaceC2283201EIh;
            this.LJJIFFI = c0bgz;
            this.LJJII = bool;
            this.LJJIII = z9;
        }
    }

    public final void setArrangeDirection(int i) {
        this.h = i;
    }

    public final void setTextWatcher(TextWatcher textWatcher) {
        this.y.LJIIIZ = textWatcher;
        H1();
    }

    public final void setAutoHideClearWhenTextEmpty(boolean z) {
        Config config = getConfig();
        config.LJIJJ = z;
        P1(config);
    }

    public final void setEditTextOnFocusChangeListener(View.OnFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j.setOnFocusChangeListener(listener);
    }

    public final void setInputContainerBackground(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.v.setBackground(drawable);
    }

    public final void setTextClearedListener(C0BGZ textClearedListener) {
        Intrinsics.checkNotNullParameter(textClearedListener, "textClearedListener");
        this.y.LJJIFFI = textClearedListener;
    }

    public final void setTextExceedLengthListener(InterfaceC2283201EIh textExceedLengthListener) {
        Intrinsics.checkNotNullParameter(textExceedLengthListener, "textExceedLengthListener");
        this.y.LJJI = textExceedLengthListener;
    }

    public final void L1(String str) {
        if (str == null) {
            return;
        }
        this.f7506t.setText(str);
        ViewExtensionsKt.LJIIIIZZ(this.f7506t);
        if (this.k.getVisibility() == 0) {
            D1();
        }
        this.E = true;
        this.M = str;
    }

    public final void setText(String str) {
        if (str != null) {
            this.j.setText(str);
            C2283141EIb c2283141EIb = this.z;
            if (c2283141EIb != null) {
                c2283141EIb.onTextChanged(str, 0, 0, str.length());
            }
        }
    }

    public final void P1(Config newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.y = newConfig;
        Iterator<WeakReference<TextWatcher>> it = getTextWatchers().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<TextWatcher> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            this.j.removeTextChangedListener(next.get());
        }
        H1();
    }

    @Override // X.AbstractC841000WsB, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.forms.DuxLineInputView", "com_bytedance_dux_forms_DuxLineInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMode(int i, View.OnClickListener onClickListener) {
        if (i != 2) {
            if (i == 3) {
                this.j.setFocusable(false);
                this.j.setFocusableInTouchMode(false);
                if (onClickListener == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this.y.LJIILJJIL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this.y.LJIILJJIL);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, onClickListener);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, onClickListener);
                    return;
                }
            }
            return;
        }
        this.j.setFocusable(true);
        this.j.setFocusableInTouchMode(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxLineInputView(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = 1;
        C841220WsX c841220WsX = new C841220WsX(0);
        this.y = new Config(c841220WsX.LIZ, false, false, null, null, null, null, c841220WsX.LJIIIZ, null, null, null, false, null, null, null, null, null, null, null, false, false, false, c841220WsX.LJIL, c841220WsX.LJJ, null, null, null, false);
        this.B = 16;
        this.C = true;
        this.K = 20;
        this.L = "";
        this.M = "";
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{android.R.attr.gravity, android.R.attr.text, android.R.attr.hint, R.attr.__res_0x7f04010c, R.attr.__res_0x7f0405fb, R.attr.__res_0x7f0405fc, R.attr.__res_0x7f0405fd, R.attr.__res_0x7f0405fe, R.attr.__res_0x7f0405ff, R.attr.__res_0x7f040600, R.attr.__res_0x7f040601, R.attr.__res_0x7f040602, R.attr.__res_0x7f040604, R.attr.__res_0x7f040605, R.attr.__res_0x7f04085e}, 0, 0);
        this.h = typedArrayObtainStyledAttributes.getInt(4, 1);
        String string = typedArrayObtainStyledAttributes.getString(13);
        Config config = this.y;
        string = string == null ? "标题" : string;
        config.getClass();
        config.LIZ = string;
        this.y.LIZJ = typedArrayObtainStyledAttributes.getBoolean(9, true);
        this.y.setHintText(typedArrayObtainStyledAttributes.getString(2));
        this.y.LIZIZ = typedArrayObtainStyledAttributes.getBoolean(10, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(7, 0);
        if (i2 > 0) {
            this.y.LJI = Integer.valueOf(i2);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        if (dimensionPixelSize > 0) {
            this.y.LJIIZILJ = Integer.valueOf(dimensionPixelSize);
        }
        this.y.LJIJJLI = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.y.LJII = typedArrayObtainStyledAttributes.getBoolean(11, true);
        this.y.LJIILL = typedArrayObtainStyledAttributes.getString(6);
        this.x = typedArrayObtainStyledAttributes.getString(1);
        this.A = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.B = typedArrayObtainStyledAttributes.getInt(0, 16);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.y.LJJII = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(3, false));
        }
        this.y.LJJIII = typedArrayObtainStyledAttributes.getBoolean(14, false);
        setFocusableInTouchMode(true);
        setFocusable(true);
        setDescendantFocusability(262144);
        if (this.h == 0) {
            i = R.layout.__res_0x7f0d0bfd;
        } else {
            i = R.layout.__res_0x7f0d0bfc;
        }
        LayoutInflater.from(context).inflate(i, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AppCompatEditText appCompatEditText = (AppCompatEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = appCompatEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wgr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11l_res_0x7f0ab618);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lv_res_0x7f0ab39c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f7505m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jg7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.miq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.o = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.p = (DuxDivider) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_title_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.s = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ufp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zhj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.r = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2he_res_0x7f0ab933);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f7506t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vx1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.u = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jc__res_0x7f0a404f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.v = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ej);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.w = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        P1(this.y);
        appCompatEditText.setVerticalScrollBarEnabled(false);
    }
}
