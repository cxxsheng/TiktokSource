package com.ss.android.ugc.aweme.poi.lynx.element.base.input;

import X.C1516340pS9;
import X.C1886200z4h;
import X.C2293351Eiw;
import X.C2293381Eiz;
import X.C2293431Ej4;
import Y.AComparatorS794S0100000_9;
import Y.AComparatorS804S0100000_23;
import Y.ATListenerS653S0100000_49;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.shadow.text.FontFamilySpan;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.fontface.FontFaceManager;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView;
import com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class PoiLynxBaseInputView extends LynxUI<EditText> {
    public boolean A;
    public boolean B;
    public C2293351Eiw a;
    public int b;
    public String c;
    public float d;
    public boolean e;
    public int f;
    public boolean g;
    public int h;
    public boolean i;
    public int j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11696m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11697t;
    public float u;
    public int v;
    public boolean w;
    public C2293381Eiz x;
    public boolean y;
    public int z;

    public static int LIZ(int i) {
        if (i == 100 || i == 200 || i == 300 || i == 400) {
            return 0;
        }
        return (i == 500 || i == 600 || i == 700 || i == 800 || i == 900) ? 1 : 0;
    }

    @LynxProp(defaultBoolean = false, name = "keyboard-hide-blur")
    public final void setBlurKeyboardHide(boolean z) {
    }

    @LynxProp(defaultBoolean = false, name = "compat-number-type")
    public final void setCompatNumberType(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        throw null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final int getOverflow() {
        return super.getOverflow();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class mKeyBoardAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ mKeyBoardAction[] $VALUES;
        public static final mKeyBoardAction BLUR;
        public static final mKeyBoardAction HIDE;
        public static final mKeyBoardAction KEEP;
        public static final mKeyBoardAction SHOW;

        public static EnumEntries<mKeyBoardAction> getEntries() {
            return $ENTRIES;
        }

        public static mKeyBoardAction[] values() {
            return (mKeyBoardAction[]) $VALUES.clone();
        }

        static {
            mKeyBoardAction mkeyboardaction = new mKeyBoardAction("SHOW", 0);
            SHOW = mkeyboardaction;
            mKeyBoardAction mkeyboardaction2 = new mKeyBoardAction("HIDE", 1);
            HIDE = mkeyboardaction2;
            mKeyBoardAction mkeyboardaction3 = new mKeyBoardAction("KEEP", 2);
            KEEP = mkeyboardaction3;
            mKeyBoardAction mkeyboardaction4 = new mKeyBoardAction("BLUR", 3);
            BLUR = mkeyboardaction4;
            mKeyBoardAction[] mkeyboardactionArr = {mkeyboardaction, mkeyboardaction2, mkeyboardaction3, mkeyboardaction4};
            $VALUES = mkeyboardactionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mkeyboardactionArr);
        }

        public static mKeyBoardAction valueOf(String str) {
            return (mKeyBoardAction) Enum.valueOf(mKeyBoardAction.class, str);
        }

        public mKeyBoardAction(String str, int i) {
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean isFocusable() {
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        return c2293351Eiw.isFocusable();
    }

    public final void hideSoftInput() {
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        TimonTransmit.android_view_View_post(c2293351Eiw, new Runnable() { // from class: X.1Ej7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object systemService = this.a.getLynxContext().getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                C2293351Eiw c2293351Eiw2 = this.a.a;
                if (c2293351Eiw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw2 = null;
                }
                inputMethodManager.hideSoftInputFromWindow(c2293351Eiw2.getWindowToken(), 0);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void layout() {
        super.layout();
        if (hasSize() && this.B) {
            setFocus(true);
            this.B = false;
        }
    }

    public final void showSoftInput() {
        final LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        Runnable runnable = new Runnable(lynxContext, this) { // from class: X.1Ej8
            public CallbackRunnable _d_p;
            public final int a;
            public final LynxContext b;
            public final PoiLynxBaseInputView c;
            public int d;
            public final PoiLynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1 e;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                Object systemService = this.b.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                if (!((InputMethodManager) systemService).showSoftInput(this.c.getView(), 1, this.e) && (i = this.d) < this.a) {
                    this.d = i + 1;
                    TimonTransmit.android_view_View_post(this.c.getView(), this);
                } else {
                    this.d = 0;
                }
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1] */
            {
                Intrinsics.checkNotNullParameter(lynxContext, "context");
                Intrinsics.checkNotNullParameter(this, "runnableView");
                this.a = 3;
                this.b = lynxContext;
                this.c = this;
                this.e = new ResultReceiver() { // from class: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1
                    @Override // android.os.ResultReceiver
                    public final void onReceiveResult(int i, Bundle bundle) {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        LLog.i("PoiLynxBaseInputView", "input call keyboard with RESULT_HIDDEN");
                                        return;
                                    }
                                    return;
                                }
                                LLog.i("PoiLynxBaseInputView", "input call keyboard with RESULT_SHOWN");
                                return;
                            }
                            LLog.i("PoiLynxBaseInputView", "input call keyboard with RESULT_UNCHANGED_HIDDEN");
                            return;
                        }
                        LLog.i("PoiLynxBaseInputView", "input call keyboard with RESULT_UNCHANGED_SHOWN");
                    }
                };
            }
        };
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        TimonTransmit.android_view_View_post(c2293351Eiw, runnable);
    }

    public final void getFocus() {
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (!c2293351Eiw.requestFocus()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestFocus failed, input hasSize=");
            sb.append(hasSize());
            LLog.e("PoiLynxBaseInputView", StringBuilderCache.release(sb));
        }
        getLynxContext().getTouchEventDispatcher().setFocusedUI(this);
    }

    public final boolean hasSize() {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        int bottom = c2293351Eiw.getBottom();
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        if (bottom > c2293351Eiw3.getTop()) {
            C2293351Eiw c2293351Eiw4 = this.a;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw4 = null;
            }
            int right = c2293351Eiw4.getRight();
            C2293351Eiw c2293351Eiw5 = this.a;
            if (c2293351Eiw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw5;
            }
            if (right > c2293351Eiw2.getLeft()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingTop + this.mBorderTopWidth;
        int i2 = this.mPaddingBottom + this.mBorderBottomWidth;
        int i3 = this.mPaddingLeft + this.mBorderLeftWidth;
        int i4 = this.mPaddingRight + this.mBorderRightWidth;
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setPadding(i3, i, i4, i2);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onPropsUpdated() {
        Typeface typeface;
        super.onPropsUpdated();
        if (this.n) {
            int iLIZ = LIZ(this.j);
            C2293351Eiw c2293351Eiw = null;
            if (this.k != null) {
                typeface = TypefaceCache.getTypeface(getLynxContext(), this.k, iLIZ);
                if (typeface == null) {
                    LLog.i("PoiLynxBaseInputView", "font-face is not found in TypefaceCache");
                    typeface = FontFaceManager.getInstance().getTypeface(getLynxContext(), this.k, iLIZ, new TypefaceCache.TypefaceListener() { // from class: X.1EjC
                        @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
                        public final void onTypefaceUpdate(Typeface typeface2, int i) {
                            LLog.i("PoiLynxBaseInputView", "font-face is loaded successfully");
                            C2293351Eiw c2293351Eiw2 = this.a.a;
                            if (c2293351Eiw2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                                c2293351Eiw2 = null;
                            }
                            c2293351Eiw2.setTypeface(Typeface.create(typeface2, i));
                        }
                    });
                    if (typeface == null) {
                        LLog.i("PoiLynxBaseInputView", "font-face is not loaded, use default font");
                    }
                }
            } else {
                typeface = null;
            }
            if (typeface == null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    C2293351Eiw c2293351Eiw2 = this.a;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw2;
                    }
                    TextPaint paint = c2293351Eiw.getPaint();
                    paint.setTypeface(Typeface.create(paint.getTypeface(), this.j, false));
                } else {
                    C2293351Eiw c2293351Eiw3 = this.a;
                    if (c2293351Eiw3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        c2293351Eiw3 = null;
                    }
                    C2293351Eiw c2293351Eiw4 = this.a;
                    if (c2293351Eiw4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw4;
                    }
                    c2293351Eiw3.setTypeface(Typeface.create(c2293351Eiw.getTypeface(), iLIZ));
                }
            } else {
                C2293351Eiw c2293351Eiw5 = this.a;
                if (c2293351Eiw5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw = c2293351Eiw5;
                }
                c2293351Eiw.setTypeface(Typeface.create(typeface, iLIZ));
            }
            this.n = false;
        }
        if (this.o && this.c != null) {
            setPlaceholderFont();
            this.o = false;
        }
    }

    public final void setPlaceholderFont() {
        Typeface typeface;
        if (this.c == null) {
            return;
        }
        int iLIZ = LIZ(this.h);
        C2293351Eiw c2293351Eiw = null;
        if (!this.f11696m && this.k == null) {
            typeface = null;
        } else {
            typeface = TypefaceCache.getTypeface(getLynxContext(), this.l, iLIZ);
            if (typeface == null) {
                LLog.i("PoiLynxBaseInputView", "font-face is not found in TypefaceCache");
                typeface = FontFaceManager.getInstance().getTypeface(getLynxContext(), this.l, iLIZ, new TypefaceCache.TypefaceListener() { // from class: X.1EjJ
                    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
                    public final void onTypefaceUpdate(Typeface typeface2, int i) {
                        LLog.i("PoiLynxBaseInputView", "font-face is loaded successfully");
                        this.a.setPlaceholderFont();
                    }
                });
                if (typeface == null) {
                    LLog.i("PoiLynxBaseInputView", "font-face is not loaded, use default font");
                }
            }
        }
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                C2293351Eiw c2293351Eiw2 = this.a;
                if (c2293351Eiw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw2 = null;
                }
                typeface = Typeface.create(c2293351Eiw2.getPaint().getTypeface(), this.h, false);
            } else {
                C2293351Eiw c2293351Eiw3 = this.a;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw3 = null;
                }
                typeface = Typeface.create(c2293351Eiw3.getTypeface(), iLIZ);
            }
        }
        SpannableString spannableString = new SpannableString(this.c);
        int length = spannableString.length();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) this.d, false), 0, length, 33);
        if (typeface != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new FontFamilySpan(typeface), 0, length, 33);
        }
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw4 = null;
        }
        c2293351Eiw4.setHint(spannableString);
        if (this.g) {
            C2293351Eiw c2293351Eiw5 = this.a;
            if (c2293351Eiw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw5;
            }
            c2293351Eiw.setHintTextColor(this.f);
            this.g = false;
        }
    }

    @LynxProp(name = "adjust-mode")
    public final void setAdjustMode(String str) {
        throw null;
    }

    @LynxProp(defaultBoolean = true, name = "auto-fit")
    public final void setAutoFit(boolean z) {
        throw null;
    }

    @LynxProp(name = "bottom-inset")
    public final void setBottomInset(String str) {
        throw null;
    }

    @LynxProp(defaultBoolean = true, name = "smart-scroll")
    public final void setSmartScroll(boolean z) {
        throw null;
    }

    @LynxProp(name = "placeholder")
    public final void setPlaceholder(String str) {
        if (str == null) {
            str = null;
        }
        this.c = str;
        this.o = true;
    }

    @LynxProp(name = "font-family")
    public final void setFontFamily(String str) {
        if (str == null) {
            return;
        }
        this.k = str;
        if (!this.f11696m) {
            this.l = str;
            this.o = true;
        }
        this.n = true;
    }

    @LynxUIMethod
    public final void setInputFilter(ReadableMap readableMap) {
        C2293381Eiz c2293381Eiz;
        if (readableMap != null && (c2293381Eiz = this.x) != null) {
            String string = readableMap.getString("pattern");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c2293381Eiz.LLJLLIL(string);
        }
    }

    @LynxProp(defaultBoolean = false, name = "readonly")
    public final void setIsReadOnly(boolean z) {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setFocusable(!z);
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw3;
        }
        c2293351Eiw2.setFocusableInTouchMode(!z);
    }

    @LynxProp(name = "placeholder-font-family")
    public final void setPlaceholderFontFamily(String str) {
        if (str == null) {
            this.f11696m = false;
            String str2 = this.k;
            if (str2 != null) {
                this.l = str2;
            } else {
                this.l = null;
            }
        } else {
            this.f11696m = true;
            this.l = str;
        }
        this.o = true;
    }

    @LynxProp(name = "android-selection-highlight-color")
    public final void setSelectionHighLightColor(String str) {
        if (str == null) {
            return;
        }
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setHighlightColor(ColorUtils.parse(str));
    }

    public final int LIZJ(int i) {
        Object[] spans;
        List listSortedWith;
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            return i;
        }
        Editable text = c2293351Eiw.getText();
        if (text != null && (spans = text.getSpans(0, i, C1886200z4h.class)) != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(spans, new AComparatorS794S0100000_9(text, 1))) != null) {
            Iterator it = listSortedWith.iterator();
            int i2 = i;
            while (it.hasNext()) {
                if (text.getSpanStart(it.next()) < i) {
                    i2--;
                }
            }
            i = i2;
        }
        return RangesKt___RangesKt.coerceAtLeast(i, 0);
    }

    public final int LJFF(int i) {
        Object[] spans;
        List listSortedWith;
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            return i;
        }
        Editable text = c2293351Eiw.getText();
        if (text != null && (spans = text.getSpans(0, text.length(), C1886200z4h.class)) != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(spans, new AComparatorS794S0100000_9(text, 2))) != null) {
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                if (text.getSpanStart(it.next()) < i) {
                    i++;
                }
            }
        }
        return i;
    }

    @LynxUIMethod
    public final void focus(Callback callback) {
        setFocus(true);
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.isFocused()) {
            if (callback != null) {
                callback.invoke(0, "Success to focus.");
            }
        } else {
            if (callback == null) {
                return;
            }
            callback.invoke(1, "Fail to focus.");
        }
    }

    @LynxProp(defaultBoolean = false, name = "auto-fill")
    public final void setAutoFill(boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2293351Eiw c2293351Eiw = null;
            if (!z) {
                C2293351Eiw c2293351Eiw2 = this.a;
                if (c2293351Eiw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw = c2293351Eiw2;
                }
                c2293351Eiw.setImportantForAutofill(2);
                return;
            }
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw.setImportantForAutofill(1);
            return;
        }
        LLog.w("PoiLynxBaseInputView", "auto fill require android version above 8");
    }

    @LynxProp(defaultBoolean = false, name = "disabled")
    public final void setDisable(boolean z) {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setEnabled(!z);
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        c2293351Eiw3.setFocusable(!z);
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw4;
        }
        c2293351Eiw2.setFocusableInTouchMode(!z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.r = map.containsKey("blur");
            map.containsKey("confirm");
            this.q = map.containsKey("focus");
            this.p = map.containsKey("input");
            this.s = map.containsKey("length");
        }
    }

    @LynxProp(name = "font-weight")
    public final void setFontWeight(Integer num) {
        int iIntValue = 400;
        if (num == null) {
            this.j = 400;
        } else {
            if (num.intValue() == 1) {
                iIntValue = 700;
            } else if (num.intValue() != 0) {
                iIntValue = (num.intValue() - 1) * 100;
            }
            this.j = iIntValue;
        }
        if (!this.i) {
            this.h = this.j;
            this.o = true;
        }
        this.n = true;
    }

    @LynxProp(name = "type")
    public final void setInputType(String str) {
        C2293351Eiw editText = this.a;
        C2293351Eiw c2293351Eiw = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            editText = null;
        }
        Intrinsics.checkNotNullParameter(editText, "editText");
        C2293351Eiw c2293351Eiw2 = this.a;
        if (c2293351Eiw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw2 = null;
        }
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        c2293351Eiw2.setInputType(c2293351Eiw3.getInputType() | 524288);
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.getInputType();
    }

    @LynxProp(name = "value")
    public final void setInputValue(String str) {
        if (str == null) {
            str = "";
        }
        C2293351Eiw c2293351Eiw = this.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(c2293351Eiw.getText()))) {
            return;
        }
        replaceText(str, null, null);
    }

    @LynxProp(defaultBoolean = false, name = "enableAutoFill")
    public final void setIsAutoFillEnabled(boolean z) {
        this.A = z;
        Activity activity = ContextUtils.getActivity(getLynxContext());
        if (activity != null && Build.VERSION.SDK_INT >= 26) {
            if (this.A) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setImportantForAutofill(1);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setImportantForAutofill(8);
            }
        }
    }

    @LynxProp(defaultBoolean = true, name = "fullscreen-mode")
    public final void setKeyBoardFullscreenMode(boolean z) {
        C2293351Eiw c2293351Eiw = null;
        if (!z) {
            C2293351Eiw c2293351Eiw2 = this.a;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw2 = null;
            }
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw2.setImeOptions(c2293351Eiw.getImeOptions() | a.PARSE_IS_REMOVABLE_PREINSTALLED_APK | 268435456);
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setImeOptions(1);
    }

    @LynxProp(defaultFloat = 0.0f, name = "letter-spacing")
    public final void setLetterSpacing(float f) {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.getTextSize() == 0.0f) {
            LLog.w("PoiLynxBaseInputView", "Input's textSize is 0f.");
            return;
        }
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw4;
        }
        c2293351Eiw3.setLetterSpacing(f / c2293351Eiw2.getTextSize());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(defaultInt = 3, name = "direction")
    public void setLynxDirection(int i) {
        this.mLynxDirection = i;
        C2293351Eiw c2293351Eiw = null;
        if (i != 0) {
            if (i != 2) {
                if (i == 3) {
                    C2293351Eiw c2293351Eiw2 = this.a;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw2;
                    }
                    c2293351Eiw.setTextDirection(3);
                    return;
                }
                return;
            }
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw.setTextDirection(4);
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setTextDirection(5);
    }

    @LynxProp(defaultInt = 0, name = "text-align")
    public final void setTextAlign(int i) {
        C2293351Eiw c2293351Eiw = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C2293351Eiw c2293351Eiw2 = this.a;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw2;
                    }
                    c2293351Eiw.setGravity(5);
                    return;
                }
                return;
            }
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw.setGravity(1);
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setGravity(3);
    }

    public static String LIZIZ(PoiLynxBaseInputView poiLynxBaseInputView) {
        int length;
        Editable text;
        List listSortedWith;
        C2293351Eiw c2293351Eiw = poiLynxBaseInputView.a;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Editable text2 = c2293351Eiw.getText();
        if (text2 != null) {
            length = text2.length();
        } else {
            length = 0;
        }
        C2293351Eiw c2293351Eiw2 = poiLynxBaseInputView.a;
        if (c2293351Eiw2 != null && (text = c2293351Eiw2.getText()) != null && length <= text.length() && length >= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text.subSequence(0, length));
            Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1886200z4h.class);
            if (spans != null && (listSortedWith = ArraysKt___ArraysKt.sortedWith(spans, new AComparatorS804S0100000_23(spannableStringBuilder, 5))) != null) {
                for (Object obj : listSortedWith) {
                    spannableStringBuilder.delete(spannableStringBuilder.getSpanStart(obj), spannableStringBuilder.getSpanEnd(obj));
                }
            }
            String string = spannableStringBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    @LynxUIMethod
    public final void blur(Callback callback) {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.isFocused()) {
            setFocus(false);
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw3;
            }
            if (!c2293351Eiw2.isFocused()) {
                if (callback != null) {
                    callback.invoke(0, "Success to blur.");
                    return;
                }
                return;
            } else {
                if (callback == null) {
                    return;
                }
                callback.invoke(1, "Fail to blur.");
                return;
            }
        }
        if (callback == null) {
            return;
        }
        callback.invoke(1, "Target is not focused now.");
    }

    @LynxUIMethod
    public final void getSelection(Callback callback) {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.isFocused()) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            javaOnlyMap.putInt("selectionStart", LIZJ(c2293351Eiw3.getSelectionStart()));
            C2293351Eiw c2293351Eiw4 = this.a;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw4;
            }
            javaOnlyMap.putInt("selectionEnd", LIZJ(c2293351Eiw2.getSelectionEnd()));
            if (callback != null) {
                callback.invoke(0, javaOnlyMap);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        callback.invoke(1, "Target is not focused now.");
    }

    @LynxUIMethod
    public final void select(Callback callback) {
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Editable text = c2293351Eiw.getText();
        if (text != null) {
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw3;
            }
            c2293351Eiw2.setSelection(0, text.length());
            if (callback != null) {
                callback.invoke(0, "Success.");
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        callback.invoke(1, "Input is not ready.");
    }

    @LynxProp(defaultBoolean = false, name = "focus")
    public final void setFocus(boolean z) {
        if (!hasSize()) {
            if (z) {
                this.B = true;
                return;
            }
        } else if (z) {
            getFocus();
            if (this.y) {
                hideSoftInput();
                return;
            } else {
                showSoftInput();
                return;
            }
        }
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (!c2293351Eiw.isFocused()) {
            return;
        }
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw3;
        }
        c2293351Eiw2.clearFocus();
        if (this.y) {
            return;
        }
        hideSoftInput();
    }

    @LynxProp(defaultInt = ViewCompat.MEASURED_STATE_MASK, name = "color")
    public final void setFontColor(Dynamic color) {
        int i;
        Intrinsics.checkNotNullParameter(color, "color");
        ReadableType type = color.getType();
        if (type == null) {
            i = -1;
        } else {
            i = C1516340pS9.LIZ[type.ordinal()];
        }
        C2293351Eiw c2293351Eiw = null;
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not supported color type: ");
                sb.append(color.getType().name());
                LLog.w("PoiLynxBaseInputView", StringBuilderCache.release(sb));
                return;
            }
            C2293351Eiw c2293351Eiw2 = this.a;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw2;
            }
            c2293351Eiw.setTextColor(ColorUtils.parse(color.asString()));
            return;
        }
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw3;
        }
        c2293351Eiw.setTextColor(color.asInt());
    }

    @LynxProp(name = "font-size")
    public final void setFontTextSize(Dynamic dynamic) {
        C2293351Eiw c2293351Eiw = null;
        if (dynamic == null) {
            this.mFontSize = UnitUtils.toPx("14px", 0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            ReadableType type = dynamic.getType();
            if (type != null) {
                int i = C1516340pS9.LIZ[type.ordinal()];
                if (i != 2) {
                    if (i == 3) {
                        this.mFontSize = (float) dynamic.asDouble();
                        C2293351Eiw c2293351Eiw2 = this.a;
                        if (c2293351Eiw2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw2 = null;
                        }
                        c2293351Eiw2.setTextSize(0, this.mFontSize);
                    }
                } else {
                    this.mFontSize = UnitUtils.toPx(dynamic.asString(), 0.0f, 0.0f, 0.0f, 0.0f);
                    C2293351Eiw c2293351Eiw3 = this.a;
                    if (c2293351Eiw3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        c2293351Eiw3 = null;
                    }
                    c2293351Eiw3.setTextSize(0, this.mFontSize);
                }
            }
        }
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setTextSize(0, this.mFontSize);
        if (!this.e) {
            this.d = this.mFontSize;
            this.o = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    @com.lynx.tasm.behavior.LynxProp(name = "maxlength")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMaxLength(com.lynx.react.bridge.Dynamic r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L18
            r0 = 140(0x8c, float:1.96E-43)
            r2.b = r0
        L6:
            int r0 = r2.b
            if (r0 >= 0) goto Lf
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.b = r0
        Lf:
            X.1Eiz r1 = r2.x
            if (r1 == 0) goto L17
            int r0 = r2.b
            r1.a = r0
        L17:
            return
        L18:
            com.lynx.react.bridge.ReadableType r0 = r3.getType()
            if (r0 == 0) goto L32
            int[] r1 = X.C1516340pS9.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L60
            r0 = 2
            if (r1 == r0) goto L50
            r0 = 3
            if (r1 == r0) goto L60
            r0 = 4
            if (r1 == r0) goto L60
        L32:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Not supported length type: "
            r1.append(r0)
            com.lynx.react.bridge.ReadableType r0 = r3.getType()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PoiLynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            goto L6
        L50:
            java.lang.String r1 = r3.asString()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = java.lang.Integer.parseInt(r1)
            r2.b = r0
            goto L6
        L60:
            int r0 = r3.asInt()
            r2.b = r0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.setMaxLength(com.lynx.react.bridge.Dynamic):void");
    }

    @LynxProp(name = "placeholder-style")
    public final void setPlaceHolderStyle(ReadableMap readableMap) {
        String string;
        Dynamic dynamic;
        Dynamic dynamic2;
        Dynamic dynamic3;
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey("color") && (dynamic3 = readableMap.getDynamic("color")) != null) {
            setPlaceholderColor(dynamic3);
        }
        if (readableMap.hasKey("font-size") && (dynamic2 = readableMap.getDynamic("font-size")) != null) {
            setPlaceholderTextSize(dynamic2);
        }
        if (readableMap.hasKey("font-weight") && (dynamic = readableMap.getDynamic("font-weight")) != null) {
            setPlaceholderTextWeight(dynamic);
        }
        if (readableMap.hasKey("font-family") && (string = readableMap.getString("font-family")) != null) {
            setPlaceholderFontFamily(string);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        if (r1 != 4) goto L14;
     */
    @com.lynx.tasm.behavior.LynxProp(name = "placeholder-color")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPlaceholderColor(com.lynx.react.bridge.Dynamic r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L8
            r4.f = r3
            r4.g = r3
            return
        L8:
            r2 = 1
            r4.g = r2
            r4.o = r2
            com.lynx.react.bridge.ReadableType r0 = r5.getType()
            if (r0 == 0) goto L23
            int[] r1 = X.C1516340pS9.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L50
            r0 = 2
            if (r1 == r0) goto L45
            r0 = 4
            if (r1 == r0) goto L50
        L23:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Not supported color type: "
            r1.append(r0)
            com.lynx.react.bridge.ReadableType r0 = r5.getType()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PoiLynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            r4.g = r3
            r4.o = r3
            return
        L45:
            java.lang.String r0 = r5.asString()
            int r0 = com.lynx.tasm.utils.ColorUtils.parse(r0)
            r4.f = r0
            return
        L50:
            int r0 = r5.asInt()
            r4.f = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.setPlaceholderColor(com.lynx.react.bridge.Dynamic):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    @com.lynx.tasm.behavior.LynxProp(name = "placeholder-font-size")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPlaceholderTextSize(com.lynx.react.bridge.Dynamic r11) {
        /*
            r10 = this;
            r2 = 0
            r3 = 1
            if (r11 != 0) goto Ld
            float r0 = r10.mFontSize
            r10.d = r0
            r10.e = r2
        La:
            r10.o = r3
            return
        Ld:
            r10.e = r3
            com.lynx.react.bridge.ReadableType r0 = r11.getType()
            if (r0 == 0) goto L28
            int[] r1 = X.C1516340pS9.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L64
            r0 = 2
            if (r1 == r0) goto L54
            r0 = 3
            if (r1 == r0) goto L4c
            r0 = 4
            if (r1 == r0) goto L64
        L28:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Not supported placeholder-font-size type: "
            r1.append(r0)
            com.lynx.react.bridge.ReadableType r0 = r11.getType()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PoiLynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            r10.e = r2
            float r0 = r10.mFontSize
            r10.d = r0
            goto La
        L4c:
            double r1 = r11.asDouble()
            float r0 = (float) r1
            r10.d = r0
            goto La
        L54:
            java.lang.String r4 = r11.asString()
            r5 = 0
            r6 = r5
            r7 = r5
            r8 = r5
            r9 = r5
            float r0 = com.lynx.tasm.utils.UnitUtils.toPx(r4, r5, r6, r7, r8, r9)
            r10.d = r0
            goto La
        L64:
            double r1 = r11.asDouble()
            float r0 = (float) r1
            r10.d = r0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.setPlaceholderTextSize(com.lynx.react.bridge.Dynamic):void");
    }

    @LynxProp(name = "android-selection-handle-color")
    public final void setSelectionHandleColor(String str) {
        if (str == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        int i = ColorUtils.parse(str);
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Drawable textSelectHandleLeft = c2293351Eiw.getTextSelectHandleLeft();
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        Drawable textSelectHandleRight = c2293351Eiw3.getTextSelectHandleRight();
        C2293351Eiw c2293351Eiw4 = this.a;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw4 = null;
        }
        Drawable textSelectHandle = c2293351Eiw4.getTextSelectHandle();
        if (textSelectHandleLeft != null) {
            textSelectHandleLeft.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            C2293351Eiw c2293351Eiw5 = this.a;
            if (c2293351Eiw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw5 = null;
            }
            c2293351Eiw5.setTextSelectHandleLeft(textSelectHandleLeft);
        }
        if (textSelectHandleRight != null) {
            textSelectHandleRight.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            C2293351Eiw c2293351Eiw6 = this.a;
            if (c2293351Eiw6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw6 = null;
            }
            c2293351Eiw6.setTextSelectHandleRight(textSelectHandleRight);
        }
        if (textSelectHandle != null) {
            textSelectHandle.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            C2293351Eiw c2293351Eiw7 = this.a;
            if (c2293351Eiw7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw7;
            }
            c2293351Eiw2.setTextSelectHandle(textSelectHandle);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        final C2293351Eiw c2293351Eiw = new C2293351Eiw(context);
        this.a = c2293351Eiw;
        C2293381Eiz c2293381Eiz = new C2293381Eiz(this);
        this.x = c2293381Eiz;
        Intrinsics.checkNotNull(c2293381Eiz, "null cannot be cast to non-null type com.bytedance.ies.xelement.input.LynxInputFilter");
        c2293351Eiw.setFilters(new InputFilter[]{c2293381Eiz});
        c2293351Eiw.addTextChangedListener(new TextWatcher() { // from class: X.1Ej0
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[PHI: r8
              0x002a: PHI (r8v1 boolean) = (r8v0 boolean), (r8v2 boolean) binds: [B:12:0x0028, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterTextChanged(android.text.Editable r10) {
                /*
                    r9 = this;
                    com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r1 = r9.a
                    boolean r0 = r1.p
                    r3 = 0
                    if (r0 == 0) goto L74
                    boolean r0 = r1.f11697t
                    if (r0 != 0) goto L74
                    if (r10 == 0) goto L74
                    boolean r0 = r10 instanceof android.text.SpannableStringBuilder
                    if (r0 == 0) goto L27
                    r2 = r10
                    android.text.SpannableStringBuilder r2 = (android.text.SpannableStringBuilder) r2
                    int r1 = r2.length()
                    java.lang.Class<android.text.style.UnderlineSpan> r0 = android.text.style.UnderlineSpan.class
                    java.lang.Object[] r0 = r2.getSpans(r3, r1, r0)
                    android.text.style.UnderlineSpan[] r0 = (android.text.style.UnderlineSpan[]) r0
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r0 = r0.length
                    r8 = 1
                    if (r0 != 0) goto L2a
                L27:
                    r8 = 0
                    if (r10 == 0) goto L74
                L2a:
                    com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r7 = r9.a
                    X.1Eiw r6 = r2
                    com.lynx.tasm.behavior.LynxContext r0 = r7.getLynxContext()
                    com.lynx.tasm.EventEmitter r5 = r0.getEventEmitter()
                    com.lynx.tasm.event.LynxDetailEvent r4 = new com.lynx.tasm.event.LynxDetailEvent
                    int r1 = r7.getSign()
                    java.lang.String r0 = "input"
                    r4.<init>(r1, r0)
                    java.lang.String r2 = com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.LIZIZ(r7)
                    java.lang.String r0 = "value"
                    r4.addDetail(r0, r2)
                    int r0 = r6.getSelectionEnd()
                    int r0 = r7.LIZJ(r0)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "cursor"
                    r4.addDetail(r0, r1)
                    int r0 = r2.length()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "textLength"
                    r4.addDetail(r0, r1)
                    java.lang.String r1 = "isComposing"
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
                    r4.addDetail(r1, r0)
                    r5.sendCustomEvent(r4)
                L74:
                    com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r1 = r9.a
                    boolean r0 = r1.f11697t
                    if (r0 == 0) goto L7c
                    r1.f11697t = r3
                L7c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2293391Ej0.afterTextChanged(android.text.Editable):void");
            }
        });
        c2293351Eiw.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1EjA
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    PoiLynxBaseInputView poiLynxBaseInputView = this.a;
                    if (poiLynxBaseInputView.q) {
                        EventEmitter eventEmitter = poiLynxBaseInputView.getLynxContext().getEventEmitter();
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.a.getSign(), "focus");
                        lynxDetailEvent.addDetail("value", PoiLynxBaseInputView.LIZIZ(this.a));
                        eventEmitter.sendCustomEvent(lynxDetailEvent);
                    }
                    this.a.getClass();
                    throw null;
                }
                PoiLynxBaseInputView poiLynxBaseInputView2 = this.a;
                if (poiLynxBaseInputView2.r) {
                    EventEmitter eventEmitter2 = poiLynxBaseInputView2.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent2 = new LynxDetailEvent(this.a.getSign(), "blur");
                    lynxDetailEvent2.addDetail("value", PoiLynxBaseInputView.LIZIZ(this.a));
                    eventEmitter2.sendCustomEvent(lynxDetailEvent2);
                }
            }
        });
        c2293351Eiw.setBackground(null);
        c2293351Eiw.setImeOptions(1);
        C2293351Eiw editText = this.a;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            editText = null;
        }
        Intrinsics.checkNotNullParameter(editText, "editText");
        C2293351Eiw c2293351Eiw2 = this.a;
        if (c2293351Eiw2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw2 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c2293351Eiw2, new ATListenerS653S0100000_49(this, 21));
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 27) {
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            c2293351Eiw3.setLayerType(1, null);
            C2293351Eiw c2293351Eiw4 = this.a;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw4 = null;
            }
            c2293351Eiw4.setImportantForAutofill(2);
        }
        float px = UnitUtils.toPx("14px", 0.0f, 0.0f, 0.0f, 0.0f);
        this.mFontSize = px;
        this.d = px;
        C2293351Eiw c2293351Eiw5 = this.a;
        if (c2293351Eiw5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw5 = null;
        }
        c2293351Eiw5.setTextSize(0, this.mFontSize);
        C2293351Eiw c2293351Eiw6 = this.a;
        if (c2293351Eiw6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw6 = null;
        }
        c2293351Eiw6.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        C2293351Eiw c2293351Eiw7 = this.a;
        if (c2293351Eiw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw7 = null;
        }
        C2293351Eiw c2293351Eiw8 = this.a;
        if (c2293351Eiw8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw8 = null;
        }
        c2293351Eiw7.setInputType(c2293351Eiw8.getInputType() | 524288);
        C2293351Eiw c2293351Eiw9 = this.a;
        if (c2293351Eiw9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw9 = null;
        }
        c2293351Eiw9.setFocusableInTouchMode(true);
        C2293351Eiw c2293351Eiw10 = this.a;
        if (c2293351Eiw10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            return null;
        }
        return c2293351Eiw10;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @LynxProp(name = "confirm-type")
    public final void setConfirmType(String str) {
        if (str == null) {
            str = "done";
        }
        C2293351Eiw c2293351Eiw = null;
        switch (str.hashCode()) {
            case -906336856:
                if (str.equals("search")) {
                    C2293351Eiw c2293351Eiw2 = this.a;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw2;
                    }
                    c2293351Eiw.setImeOptions(3);
                    break;
                }
                break;
            case 3304:
                if (str.equals("go")) {
                    C2293351Eiw c2293351Eiw3 = this.a;
                    if (c2293351Eiw3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw3;
                    }
                    c2293351Eiw.setImeOptions(2);
                    break;
                }
                break;
            case 3089282:
                if (str.equals("done")) {
                    C2293351Eiw c2293351Eiw4 = this.a;
                    if (c2293351Eiw4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw4;
                    }
                    c2293351Eiw.setImeOptions(6);
                    break;
                }
                break;
            case 3377907:
                if (str.equals("next")) {
                    C2293351Eiw c2293351Eiw5 = this.a;
                    if (c2293351Eiw5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw5;
                    }
                    c2293351Eiw.setImeOptions(5);
                    break;
                }
                break;
            case 3526536:
                if (str.equals("send")) {
                    C2293351Eiw c2293351Eiw6 = this.a;
                    if (c2293351Eiw6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw6;
                    }
                    c2293351Eiw.setImeOptions(4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:9:0x001b, B:11:0x0021, B:13:0x0025, B:14:0x0029, B:16:0x002f, B:17:0x0032, B:19:0x0036, B:20:0x003a, B:22:0x0049, B:32:0x0060, B:34:0x007e, B:36:0x0087, B:37:0x0094, B:30:0x0059, B:26:0x0051, B:21:0x003e), top: B:55:0x001b, inners: #0 }] */
    @com.lynx.tasm.behavior.LynxProp(name = "caret-color")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setCursorColor(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.String r4 = "c.s.a.u.aw.p.ly.el.ba.inp.poi18"
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            if (r14 != 0) goto L9
            return
        L9:
            X.1Eiw r8 = r13.a
            java.lang.String r12 = "mEditText"
            r5 = 0
            if (r8 != 0) goto L14
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            r8 = r5
        L14:
            int r11 = com.lynx.tasm.utils.ColorUtils.parse(r14)
            java.lang.String r9 = "securdra1col"
            r6 = 1
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> La9
            r0 = 29
            if (r1 < r0) goto L3e
            X.1Eiw r0 = r13.a     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L29
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)     // Catch: java.lang.Throwable -> La9
            r0 = r5
        L29:
            android.graphics.drawable.Drawable r1 = r0.getTextCursorDrawable()     // Catch: java.lang.Throwable -> La9
            if (r1 == 0) goto L32
            r1.setTint(r11)     // Catch: java.lang.Throwable -> La9
        L32:
            X.1Eiw r0 = r13.a     // Catch: java.lang.Throwable -> La9
            if (r0 != 0) goto L3a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)     // Catch: java.lang.Throwable -> La9
            r0 = r5
        L3a:
            r0.setTextCursorDrawable(r1)     // Catch: java.lang.Throwable -> La9
            goto Lad
        L3e:
            java.lang.Class<android.widget.TextView> r1 = android.widget.TextView.class
            java.lang.String r0 = "mEditor"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L50
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> L50
            java.lang.Object r10 = r0.get(r8)     // Catch: java.lang.Throwable -> La9
            if (r10 != 0) goto L59
            goto L55
        L50:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r9, r3, r2)     // Catch: java.lang.Throwable -> La9
            r0 = r5
        L55:
            r10 = r8
            if (r0 != 0) goto L59
            goto L5e
        L59:
            java.lang.Class r7 = r10.getClass()     // Catch: java.lang.Throwable -> La9
            goto L60
        L5e:
            java.lang.Class<android.widget.TextView> r7 = android.widget.TextView.class
        L60:
            java.lang.Class<android.widget.TextView> r1 = android.widget.TextView.class
            java.lang.String r0 = "mCursorDrawableRes"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> La9
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> La9
            int r8 = r0.getInt(r8)     // Catch: java.lang.Throwable -> La9
            com.lynx.tasm.behavior.LynxContext r1 = r13.getLynxContext()     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = "getLynxContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> La9
            android.graphics.drawable.Drawable r8 = r1.getDrawable(r8)     // Catch: java.lang.Throwable -> La9
            if (r8 == 0) goto Lad
            r8.setTint(r11)     // Catch: java.lang.Throwable -> La9
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> La9
            r0 = 28
            if (r1 < r0) goto L94
            java.lang.String r0 = "mDrawableForCursor"
            java.lang.reflect.Field r0 = r7.getDeclaredField(r0)     // Catch: java.lang.Throwable -> La9
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> La9
            r0.set(r10, r8)     // Catch: java.lang.Throwable -> La9
            goto Lad
        L94:
            java.lang.String r0 = "mCursorDrawable"
            java.lang.reflect.Field r7 = r7.getDeclaredField(r0)     // Catch: java.lang.Throwable -> La9
            r7.setAccessible(r6)     // Catch: java.lang.Throwable -> La9
            r0 = 2
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r0]     // Catch: java.lang.Throwable -> La9
            r0 = 0
            r1[r0] = r8     // Catch: java.lang.Throwable -> La9
            r1[r6] = r8     // Catch: java.lang.Throwable -> La9
            r7.set(r10, r1)     // Catch: java.lang.Throwable -> La9
            goto Lad
        La9:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r9, r3, r2)
        Lad:
            java.lang.String r0 = "transparent"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto Lde
            java.lang.Class<android.widget.TextView> r1 = android.widget.TextView.class
            java.lang.String r0 = "mTextSelectHandleRes"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> Ld1
            r1.setAccessible(r6)     // Catch: java.lang.Throwable -> Ld1
            X.1Eiw r0 = r13.a     // Catch: java.lang.Throwable -> Ld1
            if (r0 != 0) goto Lce
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)     // Catch: java.lang.Throwable -> Ld1
        Lc7:
            r0 = 17170445(0x106000d, float:2.461195E-38)
            r1.setInt(r5, r0)     // Catch: java.lang.Throwable -> Ld1
            goto Ld0
        Lce:
            r5 = r0
            goto Lc7
        Ld0:
            return
        Ld1:
            r1 = move-exception
            java.lang.String r0 = "securcol"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r3, r2)
            java.lang.String r1 = "PoiLynxBaseInputView"
            java.lang.String r0 = "Failed to set transparent text select handle"
            com.lynx.tasm.base.LLog.w(r1, r0)
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.setCursorColor(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    @com.lynx.tasm.behavior.LynxProp(name = "placeholder-font-weight")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPlaceholderTextWeight(com.lynx.react.bridge.Dynamic r7) {
        /*
            r6 = this;
            r5 = 0
            r4 = 1
            if (r7 != 0) goto Ld
            int r0 = r6.j
            r6.h = r0
            r6.i = r5
        La:
            r6.o = r4
            return
        Ld:
            r6.i = r4
            com.lynx.react.bridge.ReadableType r0 = r7.getType()
            if (r0 == 0) goto L2c
            int[] r1 = X.C1516340pS9.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r3 = 700(0x2bc, float:9.81E-43)
            r2 = 400(0x190, float:5.6E-43)
            if (r1 == r4) goto L6e
            r0 = 2
            if (r1 == r0) goto L50
            r0 = 3
            if (r1 == r0) goto L6e
            r0 = 4
            if (r1 == r0) goto L6e
        L2c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Not supported placeholder-font-weight type: "
            r1.append(r0)
            com.lynx.react.bridge.ReadableType r0 = r7.getType()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PoiLynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            r6.i = r5
            int r0 = r6.j
            r6.h = r0
            goto La
        L50:
            java.lang.String r1 = r7.asString()
            java.lang.String r0 = "bold"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
            r6.h = r3
            goto La
        L5f:
            java.lang.String r1 = r7.asString()
            java.lang.String r0 = "normal"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La
            r6.h = r2
            goto La
        L6e:
            int r0 = r7.asInt()
            if (r0 == 0) goto L80
            if (r0 == r4) goto L7d
            int r0 = r7.asInt()
            int r0 = r0 - r4
            int r3 = r0 * 100
        L7d:
            r6.h = r3
            goto La
        L80:
            r3 = 400(0x190, float:5.6E-43)
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.setPlaceholderTextWeight(com.lynx.react.bridge.Dynamic):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @com.lynx.tasm.behavior.LynxProp(defaultBoolean = true, name = "show-soft-input-onfocus")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setShowSoftInputOnFocus(boolean r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r9 = this;
            java.lang.Class<X.1Eiw> r6 = X.C2293351Eiw.class
            r4 = 0
            r5 = 1
            r3 = 0
            java.lang.String r2 = "setShowSoftInputOnFocus"
            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L15
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch: java.lang.Exception -> L15
            r1[r4] = r0     // Catch: java.lang.Exception -> L15
            java.lang.reflect.Method r2 = r6.getMethod(r2, r1)     // Catch: java.lang.Exception -> L15
            r2.setAccessible(r5)     // Catch: java.lang.Exception -> L18
            goto L24
        L15:
            r8 = move-exception
            r2 = r3
            goto L19
        L18:
            r8 = move-exception
        L19:
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.ly.el.ba.inp.poi18"
            java.lang.String r0 = "sessofinpofoc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r1, r0, r7, r6)
        L24:
            com.lynx.tasm.behavior.LynxContext r0 = r9.getLynxContext()
            android.app.Activity r7 = com.lynx.tasm.utils.ContextUtils.getActivity(r0)
            if (r7 == 0) goto L69
            java.lang.String r6 = "mEditText"
            if (r10 != 0) goto L6c
            r9.y = r5
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r0 = r0 & 15
            r9.z = r0
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r0 = r0 ^ 15
            r1 = r0 | 3
            android.view.Window r0 = r7.getWindow()
            r0.setSoftInputMode(r1)
            if (r2 == 0) goto L69
            X.1Eiw r0 = r9.a
            if (r0 != 0) goto L6a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L60:
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1[r4] = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r3, r1)
        L69:
            return
        L6a:
            r3 = r0
            goto L60
        L6c:
            r9.y = r4
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r1 = r0 ^ 15
            int r0 = r9.z
            r1 = r1 | r0
            android.view.Window r0 = r7.getWindow()
            r0.setSoftInputMode(r1)
            if (r2 == 0) goto L69
            X.1Eiw r0 = r9.a
            if (r0 != 0) goto L97
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L8d:
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1[r4] = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r3, r1)
            return
        L97:
            r3 = r0
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.setShowSoftInputOnFocus(boolean):void");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final void onFocusChanged(boolean z, boolean z2) {
        if (!z2 || this.y) {
            if (z && !this.w) {
                setFocus(true);
            } else {
                setFocus(false);
            }
        }
    }

    @LynxUIMethod
    public final void addText(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            return;
        }
        String string = readableMap.getString("text");
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        C2293431Ej4 c2293431Ej4LIZ = c2293351Eiw.LIZ();
        if (c2293431Ej4LIZ != null) {
            c2293431Ej4LIZ.finishComposingText();
        }
        C2293351Eiw c2293351Eiw3 = this.a;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw3;
        }
        C2293431Ej4 c2293431Ej4LIZ2 = c2293351Eiw2.LIZ();
        if (c2293431Ej4LIZ2 != null) {
            c2293431Ej4LIZ2.commitText(string, 1);
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void setValue(ReadableMap readableMap, Callback callback) {
        String string;
        Integer numValueOf;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, "Param is not a map.");
                return;
            }
            return;
        }
        if (readableMap.hasKey("value")) {
            string = readableMap.getString("value");
        } else {
            string = "";
        }
        if (readableMap.hasKey("index")) {
            numValueOf = Integer.valueOf(readableMap.getInt("index"));
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(string);
        replaceText(string, numValueOf, callback);
    }

    @LynxUIMethod
    public final void controlKeyBoard(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            return;
        }
        int i = readableMap.getInt("action");
        if (i >= 0 && i < mKeyBoardAction.values().length) {
            getFocus();
            if (i == mKeyBoardAction.SHOW.ordinal()) {
                showSoftInput();
            } else if (i == mKeyBoardAction.HIDE.ordinal()) {
                hideSoftInput();
            } else if (i != mKeyBoardAction.KEEP.ordinal() && i == mKeyBoardAction.BLUR.ordinal()) {
                C2293351Eiw c2293351Eiw = this.a;
                if (c2293351Eiw == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw = null;
                }
                c2293351Eiw.clearFocus();
                hideSoftInput();
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void sendDelEvent(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            return;
        }
        try {
            int i = readableMap.getInt("action");
            if (i != 0) {
                if (i == 1) {
                    ((EditText) this.mView).dispatchKeyEvent(new KeyEvent(0, 67));
                }
            } else {
                int i2 = readableMap.getInt("length");
                C2293351Eiw c2293351Eiw = this.a;
                C2293351Eiw c2293351Eiw2 = null;
                if (c2293351Eiw == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw = null;
                }
                int iLJFF = LJFF(RangesKt___RangesKt.coerceAtLeast(LIZJ(c2293351Eiw.getSelectionEnd()) - i2, 0));
                C2293351Eiw c2293351Eiw3 = this.a;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw3 = null;
                }
                int selectionEnd = c2293351Eiw3.getSelectionEnd() - iLJFF;
                C2293351Eiw c2293351Eiw4 = this.a;
                if (c2293351Eiw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw2 = c2293351Eiw4;
                }
                C2293431Ej4 c2293431Ej4LIZ = c2293351Eiw2.LIZ();
                if (c2293431Ej4LIZ != null) {
                    c2293431Ej4LIZ.deleteSurroundingText(selectionEnd, 0);
                }
            }
            if (callback != null) {
                callback.invoke(0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ly.el.ba.inp.poi18", "sendel4e", "java/lang/Throwable", ProfileManager.VERSION);
            if (callback != null) {
                callback.invoke(1, th);
            }
        }
    }

    @LynxUIMethod
    public final void setSelectionRange(ReadableMap readableMap, Callback callback) {
        int iLJFF;
        int iLJFF2;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, "Param is not a map.");
                return;
            }
            return;
        }
        C2293351Eiw c2293351Eiw = this.a;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Editable text = c2293351Eiw.getText();
        if (text == null) {
            if (callback != null) {
                callback.invoke(1, "EditText is null.");
                return;
            }
            return;
        }
        if (readableMap.hasKey("selectionStart")) {
            iLJFF = readableMap.getInt("selectionStart");
        } else {
            iLJFF = -1;
        }
        if (readableMap.hasKey("selectionEnd")) {
            iLJFF2 = readableMap.getInt("selectionEnd");
        } else {
            iLJFF2 = -1;
        }
        int length = text.length();
        if (iLJFF >= 0 && iLJFF2 >= 0) {
            iLJFF = LJFF(iLJFF);
            iLJFF2 = LJFF(iLJFF2);
        }
        if (length != -1 && iLJFF <= length && iLJFF2 <= length && iLJFF >= 0 && iLJFF2 >= 0) {
            C2293351Eiw c2293351Eiw3 = this.a;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw3;
            }
            c2293351Eiw2.setSelection(iLJFF, iLJFF2);
            if (callback != null) {
                callback.invoke(0, "Success.");
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4, "Range does not meet expectations.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[PHI: r3
      0x00c8: PHI (r3v1 android.text.style.UnderlineSpan[]) = (r3v0 android.text.style.UnderlineSpan[]), (r3v7 android.text.style.UnderlineSpan[]) binds: [B:11:0x003d, B:19:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void replaceText(java.lang.String r15, java.lang.Integer r16, com.lynx.react.bridge.Callback r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView.replaceText(java.lang.String, java.lang.Integer, com.lynx.react.bridge.Callback):void");
    }
}
