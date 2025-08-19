package com.bytedance.dux.forms;

import X.AbstractC841000WsB;
import X.C0XNL;
import X.C1111104Gc;
import X.C841020WsD;
import X.C841050WsG;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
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
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxBoxInputView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class DuxBoxInputView extends AbstractC841000WsB {
    public static final int v = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public int h;
    public final TextView i;
    public final AppCompatEditText j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f7502m;
    public final ViewGroup n;
    public final ViewGroup o;
    public ViewGroup p;
    public final String q;
    public Config r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final int f7503t;
    public C841020WsD u;

    public static final class Config {
        public boolean LIZ;
        public String LIZIZ;
        public boolean LIZJ;
        public Integer LIZLLL;
        public String LJ;
        public final View LJFF;
        public TextWatcher LJI;
        public int LJII;
        public final Drawable LJIIIIZZ;
        public Boolean LJIIIZ;
        public boolean LJIIJ;

        public final TextWatcher LIZ() {
            return this.LJI;
        }

        public final Config inputBoxHeight(int i) {
            this.LJII = i;
            return this;
        }

        public final Config showCounter(boolean z) {
            this.LIZJ = z;
            return this;
        }

        public final Config lengthLimit(int i) {
            this.LIZLLL = Integer.valueOf(i);
            return this;
        }

        public Config(boolean z, String str, boolean z2, Integer num, String str2, View view, TextWatcher textWatcher, int i, Drawable drawable, Boolean bool, boolean z3) {
            this.LIZ = z;
            this.LIZIZ = str;
            this.LIZJ = z2;
            this.LIZLLL = num;
            this.LJ = str2;
            this.LJFF = view;
            this.LJI = textWatcher;
            this.LJII = i;
            this.LJIIIIZZ = drawable;
            this.LJIIIZ = bool;
            this.LJIIJ = z3;
        }
    }

    public final int getArrangeDirection() {
        return this.h;
    }

    public final Config getConfig() {
        return this.r;
    }

    public final AppCompatEditText getEditText() {
        return this.j;
    }

    public final ViewGroup getInputContainer() {
        return this.n;
    }

    @Override // X.AbstractC841000WsB
    public EditText getInterEditText() {
        return this.j;
    }

    public final ImageView getIvTitleIcon() {
        return this.f7502m;
    }

    public final ViewGroup getPrefixContainer() {
        return this.o;
    }

    public final ViewGroup getTitleContainer() {
        return this.p;
    }

    public final TextView getTvCounter() {
        return this.l;
    }

    public final TextView getTvErrorTips() {
        return this.k;
    }

    public final TextView getTvTitle() {
        return this.i;
    }

    public final String getText() {
        return String.valueOf(this.j.getText());
    }

    public final void setArrangeDirection(int i) {
        this.h = i;
    }

    public final void setTitleContainer(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.p = viewGroup;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBoxInputView(Context context) {
        this(context, null, 0, 1, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setPrefixView(View view) {
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.o);
            this.o.addView(view, new ConstraintLayout.LayoutParams(-2, -2));
        }
    }

    public final void setText(String str) throws Resources.NotFoundException {
        if (str != null && str.length() != 0) {
            this.j.setText(str);
            C841020WsD c841020WsD = this.u;
            if (c841020WsD != null) {
                Intrinsics.checkNotNull(str);
                c841020WsD.onTextChanged(str, 0, 0, str.length());
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.du.forms.DuxBoxInputView", "com_bytedance_dux_forms_DuxBoxInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextWatcher(TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        Iterator<WeakReference<TextWatcher>> it = getTextWatchers().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<TextWatcher> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            this.j.removeTextChangedListener(next.get());
        }
        getTextWatchers().add(new WeakReference<>(textWatcher));
        this.j.addTextChangedListener(textWatcher);
    }

    public final void updateConfig(Config config) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(config, "config");
        this.r = config;
        setAdaptLargeFontInternal(config.LJIIIZ);
        String str = config.LIZIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            this.i.setText(config.LIZIZ);
        }
        if (config.LIZ) {
            ViewExtensionsKt.LJIIIIZZ(this.i);
            if (this.p.getVisibility() != 0) {
                ViewExtensionsKt.LJIIIIZZ(this.p);
            }
            this.r.LIZ = true;
        } else {
            ViewExtensionsKt.makeGone(this.i);
            if (this.f7502m.getVisibility() != 0) {
                ViewExtensionsKt.makeGone(this.p);
            }
            this.r.LIZ = false;
        }
        View view = config.LJFF;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            setPrefixView(view);
        }
        if (!TextUtils.isEmpty(config.LJ)) {
            this.j.setHint(config.LJ);
        }
        if (config.LIZJ && config.LIZLLL != null) {
            this.u = new C841020WsD(config, this);
            ArrayList<WeakReference<TextWatcher>> textWatchers = getTextWatchers();
            C841020WsD c841020WsD = this.u;
            Intrinsics.checkNotNull(c841020WsD);
            textWatchers.add(new WeakReference<>(c841020WsD));
            this.j.addTextChangedListener(this.u);
            C841020WsD c841020WsD2 = this.u;
            if (c841020WsD2 != null) {
                c841020WsD2.onTextChanged(this.j.getText(), 0, 0, 0);
            }
            ViewExtensionsKt.LJIIIIZZ(this.l);
        }
        if (config.LJII > 0) {
            ViewGroup viewGroup = this.n;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = config.LJII;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        if (config.LIZ() != null) {
            TextWatcher textWatcherLIZ = config.LIZ();
            Intrinsics.checkNotNull(textWatcherLIZ);
            setTextWatcher(textWatcherLIZ);
        }
        Drawable drawable = config.LJIIIIZZ;
        if (drawable != null) {
            this.f7502m.setImageDrawable(drawable);
        }
        if (this.s && config.LJIIIIZZ == null) {
            if (this.p.getVisibility() != 0) {
                ViewExtensionsKt.LJIIIIZZ(this.p);
            }
            ViewExtensionsKt.LJIIIIZZ(this.f7502m);
        }
        String str2 = this.q;
        if (str2 != null && str2.length() != 0) {
            setText(this.q);
        }
        this.j.setGravity(this.f7503t);
        if (getAdaptLargeFont()) {
            if (this.h == 0) {
                this.i.setTextSize(2, 13.0f);
                this.k.setTextSize(2, 11.0f);
                this.l.setTextSize(2, 11.0f);
            } else {
                TextView textView = this.l;
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            ImageView imageView = this.f7502m;
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 != null) {
                float f = 10;
                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        if (this.r.LJIIJ && getAdaptLargeFont()) {
            if (this.h == 0) {
                C1111104Gc.LIZJ(this.i, 13.0f);
                C1111104Gc.LIZJ(this.l, 11.0f);
            } else {
                C1111104Gc.LIZJ(this.i, 15.0f);
                C1111104Gc.LIZJ(this.l, 12.0f);
            }
            C1111104Gc.LIZJ(this.k, 11.0f);
            C1111104Gc.LIZ(10, 10, this.f7502m);
            C1111104Gc.LIZJ(this.j, 15.0f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBoxInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 1, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBoxInputView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 1, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBoxInputView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBoxInputView(Context context, AttributeSet attributeSet, int i, int i2, Boolean bool) {
        this(context, attributeSet, i, i2, bool, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxBoxInputView(Context context, AttributeSet attributeSet, int i, int i2, Boolean bool, boolean z) throws Resources.NotFoundException {
        int i3;
        super(context, attributeSet, i, bool, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = i2;
        this.r = new C841050WsG(0).LIZ();
        this.f7503t = 48;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity, R.attr.text, R.attr.hint, com.ss.android.ugc.aweme.R.attr.__res_0x7f04010c, com.ss.android.ugc.aweme.R.attr.__res_0x7f0405fb, com.ss.android.ugc.aweme.R.attr.__res_0x7f0405fc, com.ss.android.ugc.aweme.R.attr.__res_0x7f0405fe, com.ss.android.ugc.aweme.R.attr.__res_0x7f040601, com.ss.android.ugc.aweme.R.attr.__res_0x7f040604, com.ss.android.ugc.aweme.R.attr.__res_0x7f040605, com.ss.android.ugc.aweme.R.attr.__res_0x7f04085e}, 0, 0);
        try {
            this.h = typedArrayObtainStyledAttributes.getInt(4, 1);
            this.r.LJ = typedArrayObtainStyledAttributes.getString(2);
            this.r.LIZJ = typedArrayObtainStyledAttributes.getBoolean(7, false);
            int i4 = typedArrayObtainStyledAttributes.getInt(6, 0);
            if (i4 > 0) {
                this.r.LIZLLL = Integer.valueOf(i4);
            }
            String string = typedArrayObtainStyledAttributes.getString(9);
            if (string != null && string.length() != 0) {
                Config config = this.r;
                config.LIZIZ = string;
                config.LIZ = true;
            } else {
                this.r.LIZIZ = "标题";
            }
            this.r.LJII = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, v);
            this.q = typedArrayObtainStyledAttributes.getString(1);
            this.s = typedArrayObtainStyledAttributes.getBoolean(8, false);
            this.f7503t = typedArrayObtainStyledAttributes.getInt(0, 48);
            if (typedArrayObtainStyledAttributes.hasValue(3)) {
                this.r.LJIIIZ = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(3, false));
            }
            this.r.LJIIJ = typedArrayObtainStyledAttributes.getBoolean(10, z);
            typedArrayObtainStyledAttributes.recycle();
            if (this.h == 1) {
                i3 = com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0bf9;
            } else {
                i3 = com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0bfa;
            }
            LayoutInflater.from(context).inflate(i3, this);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.iv_title_icon);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.f7502m = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.ufp);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.hi__res_0x7f0a34b4);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            AppCompatEditText appCompatEditText = (AppCompatEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            this.j = appCompatEditText;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id._11l_res_0x7f0ab618);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.wgr);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0WsE
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    if (z2) {
                        DuxBoxInputView duxBoxInputView = this.a;
                        Object systemService = duxBoxInputView.getContext().getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(duxBoxInputView, 0);
                        return;
                    }
                    DuxBoxInputView duxBoxInputView2 = this.a;
                    Object systemService2 = duxBoxInputView2.getContext().getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService2).hideSoftInputFromWindow(duxBoxInputView2.getWindowToken(), 0);
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.jc__res_0x7f0a404f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.n = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.vx1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            updateConfig(this.r);
            appCompatEditText.setLines(20);
            appCompatEditText.setSingleLine(false);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
