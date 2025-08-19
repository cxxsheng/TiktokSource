package com.bytedance.dux.searchbar;

import X.C0XNL;
import X.C1111104Gc;
import X.C1EI9;
import X.C1EIX;
import X.InterfaceC2283131EIa;
import X.ViewOnFocusChangeListenerC1048970dIK;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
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
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.theme.ForceDayNight;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class DuxSearchBar extends ConstraintLayout {
    public static final DuxComponent i = DuxComponent.SEARCH_BAR;
    public final DuxLineInputView a;
    public final DuxImageView b;
    public final DuxTextView c;
    public final DuxImageView d;
    public final ViewGroup e;
    public boolean f;
    public final ViewOnFocusChangeListenerC1048970dIK g;
    public Config h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxSearchBar(Context originContext) {
        this(originContext, null, 30);
        Intrinsics.checkNotNullParameter(originContext, "originContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxSearchBar(Context originContext, AttributeSet attributeSet) {
        this(originContext, attributeSet, 28);
        Intrinsics.checkNotNullParameter(originContext, "originContext");
    }

    public static final class Config {
        public boolean LIZ;
        public Drawable LIZIZ;
        public final View.OnClickListener LIZJ;
        public boolean LIZLLL;
        public String LJ;
        public Integer LJFF;
        public View.OnClickListener LJI;
        public boolean LJII;
        public Drawable LJIIIIZZ;
        public final View.OnClickListener LJIIIZ;
        public boolean LJIIJ;
        public View.OnClickListener LJIIJJI;
        public String LJIIL;
        public String LJIILIIL;
        public View.OnFocusChangeListener LJIILJJIL;
        public TextWatcher LJIILL;
        public final boolean LJIILLIIL = false;
        public final boolean LJIIZILJ = true;
        public Boolean LJIJ;
        public boolean LJIJI;

        public final View.OnClickListener getBackIconClickListener() {
            return this.LJIIJJI;
        }

        public final void setBackIconClickListener(View.OnClickListener onClickListener) {
            this.LJIIJJI = onClickListener;
        }

        public final void setTextActionClickListener(View.OnClickListener onClickListener) {
            this.LJI = onClickListener;
        }

        public Config(boolean z, Drawable drawable, View.OnClickListener onClickListener, boolean z2, String str, Integer num, View.OnClickListener onClickListener2, boolean z3, Drawable drawable2, View.OnClickListener onClickListener3, boolean z4, View.OnClickListener onClickListener4, String str2, String str3, View.OnFocusChangeListener onFocusChangeListener, TextWatcher textWatcher, Boolean bool, boolean z5) {
            this.LIZ = z;
            this.LIZIZ = drawable;
            this.LIZJ = onClickListener;
            this.LIZLLL = z2;
            this.LJ = str;
            this.LJFF = num;
            this.LJI = onClickListener2;
            this.LJII = z3;
            this.LJIIIIZZ = drawable2;
            this.LJIIIZ = onClickListener3;
            this.LJIIJ = z4;
            this.LJIIJJI = onClickListener4;
            this.LJIIL = str2;
            this.LJIILIIL = str3;
            this.LJIILJJIL = onFocusChangeListener;
            this.LJIILL = textWatcher;
            this.LJIJ = bool;
            this.LJIJI = z5;
        }
    }

    public final Config getConfig() {
        return this.h;
    }

    public final View.OnFocusChangeListener getDefault_Focus_Change_Listener() {
        return this.g;
    }

    public final DuxLineInputView getDuxInputView() {
        return this.a;
    }

    public final ViewGroup getInputSearchIconContainer() {
        return this.e;
    }

    public final DuxImageView getIvBack() {
        return this.b;
    }

    public final DuxImageView getIvSearchAction() {
        return this.d;
    }

    public final DuxTextView getTvSearchAction() {
        return this.c;
    }

    public final String getText() {
        return this.a.getText();
    }

    public final void hideTextAction() {
        ViewExtensionsKt.makeGone(this.c);
        this.h.LIZLLL = false;
    }

    public final void D1() {
        ViewExtensionsKt.LJIIIIZZ(this.c);
        ViewExtensionsKt.makeGone(this.d);
        Config config = this.h;
        config.LIZ = false;
        config.LIZLLL = true;
    }

    private final void setAdaptLargeFont(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.f = DuxLargeFontHelper.LIZ(i, bool);
    }

    public final void setEditOnFocusChange(View.OnFocusChangeListener onFocusChangeListener) {
        DuxLineInputView duxLineInputView = this.a;
        DuxLineInputView.Config config = duxLineInputView.getConfig();
        config.setEditTextOnFocusChangeListener(onFocusChangeListener);
        duxLineInputView.P1(config);
    }

    public final void setEditTextWatcher(TextWatcher textWatcher) {
        DuxLineInputView duxLineInputView = this.a;
        DuxLineInputView.Config config = duxLineInputView.getConfig();
        config.LJIIIZ = textWatcher;
        duxLineInputView.P1(config);
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.a.setText(text);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.sea1.DuxSearchBar", "com_bytedance_dux_searchbar_DuxSearchBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(Config config) {
        int iRoundToInt;
        int iRoundToInt2;
        int iRoundToInt3;
        int iRoundToInt4;
        int iRoundToInt5;
        int iRoundToInt6;
        View.OnClickListener backIconClickListener;
        Intrinsics.checkNotNullParameter(config, "config");
        this.h = config;
        setAdaptLargeFont(config.LJIJ);
        if (config.LJIILIIL != null) {
            DuxLineInputView duxLineInputView = this.a;
            DuxLineInputView.Config config2 = duxLineInputView.getConfig();
            config2.setHintText(config.LJIILIIL);
            duxLineInputView.P1(config2);
        }
        String str = config.LJIIL;
        if (str != null && str.length() != 0) {
            setText(String.valueOf(config.LJIIL));
        }
        if (!config.LJIIJ) {
            ViewExtensionsKt.makeGone(this.b);
            this.h.LJIIJ = false;
        } else {
            ViewExtensionsKt.LJIIIIZZ(this.b);
            ViewExtensionsKt.expandTouchArea(this.b, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            this.h.LJIIJ = true;
        }
        if (config.getBackIconClickListener() != null && (backIconClickListener = config.getBackIconClickListener()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, backIconClickListener);
        }
        Drawable drawable = config.LIZIZ;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            View.OnClickListener onClickListener = config.LIZJ;
            this.d.setImageDrawable(drawable);
            if (onClickListener != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, onClickListener);
            }
        }
        if (config.LIZ) {
            if (this.h.LIZIZ != null) {
                ViewExtensionsKt.LJIIIIZZ(this.d);
                this.h.LIZ = true;
                hideTextAction();
            }
        } else {
            ViewExtensionsKt.makeGone(this.d);
            this.h.LIZ = false;
        }
        String str2 = config.LJ;
        Integer num = config.LJFF;
        View.OnClickListener onClickListener2 = config.LJI;
        if (!TextUtils.isEmpty(str2)) {
            this.c.setText(str2);
        }
        if (onClickListener2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, onClickListener2);
        }
        if (num != null) {
            this.c.setTextColor(num.intValue());
        } else {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
        if (config.LIZLLL) {
            D1();
        } else {
            hideTextAction();
        }
        Drawable drawable2 = config.LJIIIIZZ;
        if (drawable2 != null) {
            Intrinsics.checkNotNull(drawable2);
            View.OnClickListener onClickListener3 = config.LJIIIZ;
            DuxLineInputView duxLineInputView2 = this.a;
            DuxLineInputView.Config config3 = duxLineInputView2.getConfig();
            config3.LJIIL = drawable2;
            if (onClickListener3 != null) {
                config3.LJIILJJIL = onClickListener3;
            }
            duxLineInputView2.P1(config3);
        }
        if (config.LJII) {
            if (this.h.LJIIIIZZ != null) {
                this.a.I1();
                this.h.LJII = true;
            }
        } else {
            DuxLineInputView duxLineInputView3 = this.a;
            if (duxLineInputView3.o.getVisibility() == 0) {
                ViewExtensionsKt.makeGone(duxLineInputView3.o);
            }
            duxLineInputView3.I = false;
            this.h.LJII = false;
        }
        TextWatcher textWatcher = config.LJIILL;
        if (textWatcher != null) {
            Intrinsics.checkNotNull(textWatcher);
            setEditTextWatcher(textWatcher);
        }
        View.OnFocusChangeListener onFocusChangeListener = config.LJIILJJIL;
        if (onFocusChangeListener != null) {
            Intrinsics.checkNotNull(onFocusChangeListener);
            setEditOnFocusChange(onFocusChangeListener);
        }
        DuxLineInputView duxLineInputView4 = this.a;
        DuxLineInputView.Config config4 = duxLineInputView4.getConfig();
        config4.LJJ = config.LJIILLIIL;
        config4.LJJII = config.LJIJ;
        config4.LJJIII = config.LJIJI;
        duxLineInputView4.P1(config4);
        this.a.setAutoHideClearWhenTextEmpty(config.LJIIZILJ);
        if (this.f) {
            DuxImageView duxImageView = this.b;
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            if (layoutParams != null) {
                if (this.h.LJIJI) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                layoutParams.width = iRoundToInt;
                if (this.h.LJIJI) {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                layoutParams.height = iRoundToInt2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                if (this.h.LJIJI) {
                    C1111104Gc.LIZJ(this.c, 15.0f);
                } else {
                    this.c.setTextSize(2, 15.0f);
                }
                DuxImageView duxImageView2 = this.d;
                ViewGroup.LayoutParams layoutParams2 = duxImageView2.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (this.h.LJIJI) {
                        iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    marginLayoutParams.width = iRoundToInt3;
                    if (this.h.LJIJI) {
                        iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    marginLayoutParams.height = iRoundToInt4;
                    float f = 16;
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, marginLayoutParams);
                    ViewGroup viewGroup = this.e;
                    float f2 = 8;
                    viewGroup.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ka__res_0x7f0a4648);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams3 != null) {
                        if (this.h.LJIJI) {
                            iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f) * f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        layoutParams3.width = iRoundToInt5;
                        if (this.h.LJIJI) {
                            iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        layoutParams3.height = iRoundToInt6;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0dIK] */
    public DuxSearchBar(final Context originContext, AttributeSet attributeSet, int i2) {
        ForceDayNight forceDayNight;
        int attrValue;
        Context context;
        boolean z;
        AttributeSet attributeSet2 = (i2 & 2) != 0 ? null : attributeSet;
        if ((i2 & 4) != 0) {
            forceDayNight = ForceDayNight.NONE;
        } else {
            forceDayNight = null;
        }
        Intrinsics.checkNotNullParameter(originContext, "originContext");
        Intrinsics.checkNotNullParameter(forceDayNight, "forceDayNight");
        if (forceDayNight != ForceDayNight.NONE) {
            attrValue = forceDayNight.getAttrValue();
        } else {
            TypedArray typedArrayObtainStyledAttributes = originContext.getTheme().obtainStyledAttributes(attributeSet2, new int[]{R.attr.__res_0x7f0405f2}, 0, 0);
            try {
                try {
                    attrValue = typedArrayObtainStyledAttributes.getInt(0, 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.du.the.for46", "wra", "java/lang/Exception", ProfileManager.VERSION);
                    String simpleName = InterfaceC2283131EIa.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseForceDarkAttr failed: ");
                    sb.append(e);
                    C1EI9.LIZIZ(simpleName, StringBuilderCache.release(sb), null);
                    typedArrayObtainStyledAttributes.recycle();
                    attrValue = 0;
                }
                Intrinsics.checkNotNull(typedArrayObtainStyledAttributes);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        final ForceDayNight forceDayNight2 = ForceDayNight.DARK;
        if (attrValue == forceDayNight2.getAttrValue()) {
            final Context contextLIZIZ = ThemeHelperKt.LIZIZ(originContext);
            context = new ContextWrapper(contextLIZIZ, originContext, forceDayNight2) { // from class: X.1EIY
                public static final /* synthetic */ int LIZ = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(contextLIZIZ);
                    Intrinsics.checkNotNullParameter(contextLIZIZ, "themedContext");
                    Intrinsics.checkNotNullParameter(originContext, "originContext");
                    Intrinsics.checkNotNullParameter(forceDayNight2, "forceDayNight");
                }
            };
        } else {
            final ForceDayNight forceDayNight3 = ForceDayNight.LIGHT;
            if (attrValue == forceDayNight3.getAttrValue()) {
                final Context contextLIZ = ThemeHelperKt.LIZ(originContext);
                context = new ContextWrapper(contextLIZ, originContext, forceDayNight3) { // from class: X.1EIY
                    public static final /* synthetic */ int LIZ = 0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(contextLIZ);
                        Intrinsics.checkNotNullParameter(contextLIZ, "themedContext");
                        Intrinsics.checkNotNullParameter(originContext, "originContext");
                        Intrinsics.checkNotNullParameter(forceDayNight3, "forceDayNight");
                    }
                };
            } else {
                context = originContext;
            }
        }
        super(context, attributeSet2);
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.f = DuxLargeFontHelper.LIZ(i, null);
        this.g = new View.OnFocusChangeListener() { // from class: X.0dIK
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                String text;
                String text2;
                if (z2) {
                    DuxSearchBar duxSearchBar = this.a;
                    if (!duxSearchBar.h.LJIIZILJ || ((text2 = duxSearchBar.getText()) != null && text2.length() != 0)) {
                        this.a.a.showClear();
                    }
                    this.a.D1();
                    DuxSearchBar duxSearchBar2 = this.a;
                    Object systemService = duxSearchBar2.getContext().getSystemService("input_method");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).showSoftInput(duxSearchBar2, 0);
                    return;
                }
                String text3 = this.a.getText();
                if (text3 == null || text3.length() == 0) {
                    this.a.hideTextAction();
                }
                DuxSearchBar duxSearchBar3 = this.a;
                DuxSearchBar.Config config = duxSearchBar3.h;
                if (config.LJIILLIIL) {
                    duxSearchBar3.a.hideClear();
                } else if (config.LJIIZILJ && ((text = duxSearchBar3.getText()) == null || text.length() == 0)) {
                    this.a.a.hideClear();
                }
                DuxSearchBar duxSearchBar4 = this.a;
                Object systemService2 = duxSearchBar4.getContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService2).hideSoftInputFromWindow(duxSearchBar4.getWindowToken(), 0);
            }
        };
        TextWatcher textWatcher = new TextWatcher() { // from class: X.1EIW
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null && editable.length() != 0) {
                    DuxSearchBar duxSearchBar = this.a;
                    DuxLineInputView duxLineInputView = duxSearchBar.a;
                    if (duxLineInputView.o.getVisibility() == 0) {
                        ViewExtensionsKt.makeGone(duxLineInputView.o);
                    }
                    duxLineInputView.I = false;
                    duxSearchBar.h.LJII = false;
                    this.a.a.showClear();
                    return;
                }
                DuxSearchBar duxSearchBar2 = this.a;
                if (duxSearchBar2.h.LJIIIIZZ != null) {
                    duxSearchBar2.a.I1();
                    duxSearchBar2.h.LJII = true;
                }
                this.a.a.hideClear();
            }
        };
        C1EIX c1eix = new C1EIX();
        this.h = new Config(false, null, null, c1eix.LIZIZ, c1eix.LIZJ, null, null, false, null, null, c1eix.LJFF, null, null, null, null, null, null, false);
        ViewGroup.inflate(getContext(), R.layout.__res_0x7f0d0c3f, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.Transparent));
        this.h.LJIJI = false;
        TypedArray typedArrayObtainStyledAttributes2 = getContext().getTheme().obtainStyledAttributes(attributeSet2, new int[]{android.R.attr.text, android.R.attr.hint, R.attr.__res_0x7f04010c, R.attr.__res_0x7f04068b, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040be5, R.attr.__res_0x7f040c33, R.attr.__res_0x7f040c48, R.attr.__res_0x7f040d83}, 0, 0);
        this.h.LJIILIIL = typedArrayObtainStyledAttributes2.getString(1);
        this.h.LJIIL = typedArrayObtainStyledAttributes2.getString(0);
        this.h.LJIIJ = typedArrayObtainStyledAttributes2.getBoolean(6, true);
        this.h.LIZLLL = typedArrayObtainStyledAttributes2.getBoolean(7, true);
        Config config = this.h;
        String string = typedArrayObtainStyledAttributes2.getString(8);
        string = string == null ? "搜索" : string;
        config.getClass();
        config.LJ = string;
        this.h.LJIIIIZZ = typedArrayObtainStyledAttributes2.getDrawable(5);
        Config config2 = this.h;
        if (config2.LJIIIIZZ != null) {
            config2.LJII = true;
        }
        config2.LIZIZ = typedArrayObtainStyledAttributes2.getDrawable(3);
        Config config3 = this.h;
        if (config3.LIZIZ != null) {
            config3.LIZ = true;
            config3.LIZLLL = false;
        }
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            this.h.LJIJ = Boolean.valueOf(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        this.h.LJIJI = typedArrayObtainStyledAttributes2.getBoolean(4, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lyt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxLineInputView duxLineInputView = (DuxLineInputView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = duxLineInputView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ng__res_0x7f0a5a9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._28l_res_0x7f0abd81);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        DuxLineInputView.Config config4 = duxLineInputView.getConfig();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        View viewInflate = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d0c40, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.e = (ViewGroup) viewInflate;
        config4.LJ = viewInflate;
        config4.LJIJI = true;
        config4.LJJ = false;
        config4.LJIIIZ = textWatcher;
        duxLineInputView.P1(config4);
        Context context3 = getContext();
        Intrinsics.checkNotNull(context3);
        Drawable drawable = ContextCompat.getDrawable(context3, R.drawable.__res_0x7f081807);
        Intrinsics.checkNotNull(drawable);
        duxLineInputView.setInputContainerBackground(drawable);
        duxLineInputView.v.setPadding(0, 0, 0, 0);
        duxLineInputView.E1();
        ViewExtensionsKt.LJIIIIZZ(duxLineInputView.q);
        duxLineInputView.F = true;
        duxLineInputView.setAutoHideClearWhenTextEmpty(true);
        ImageView ivClear = duxLineInputView.getIvClear();
        Context context4 = duxLineInputView.getContext();
        Intrinsics.checkNotNull(context4);
        ImageViewCompat.setImageTintList(ivClear, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060187)));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        EditText interEditText = duxLineInputView.getInterEditText();
        if (interEditText instanceof DuxFormEditText) {
            DuxFormEditText duxFormEditText = (DuxFormEditText) interEditText;
            duxFormEditText.setFadingEdgeLength(iRoundToInt);
            duxFormEditText.e = false;
            duxFormEditText.g = false;
            duxFormEditText.f = true;
            duxFormEditText.h = false;
            duxFormEditText.setHorizontalFadingEdgeEnabled(true);
            if (!duxFormEditText.g && !duxFormEditText.h) {
                z = false;
            } else {
                z = true;
            }
            duxFormEditText.setVerticalFadingEdgeEnabled(z);
        }
        ViewGroup actionContainer = duxLineInputView.getActionContainer();
        ViewGroup.LayoutParams layoutParams = actionContainer.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(actionContainer, marginLayoutParams);
            AppCompatEditText editText = duxLineInputView.getEditText();
            ViewGroup.LayoutParams layoutParams2 = editText.getLayoutParams();
            if (layoutParams2 != null) {
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                float f = 8;
                layoutParams3.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams3.goneEndMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editText, layoutParams3);
                ImageView ivClear2 = duxLineInputView.getIvClear();
                ViewGroup.LayoutParams layoutParams4 = ivClear2.getLayoutParams();
                if (layoutParams4 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    marginLayoutParams2.setMarginStart(0);
                    marginLayoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivClear2, marginLayoutParams2);
                    ImageView ivAction = duxLineInputView.getIvAction();
                    ViewGroup.LayoutParams layoutParams5 = ivAction.getLayoutParams();
                    if (layoutParams5 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        marginLayoutParams3.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        marginLayoutParams3.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivAction, marginLayoutParams3);
                        E1(this.h);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
