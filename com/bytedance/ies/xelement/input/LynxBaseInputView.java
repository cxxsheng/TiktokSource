package com.bytedance.ies.xelement.input;

import X.C2293351Eiw;
import X.C2293431Ej4;
import X.C2293451Ej6;
import X.C2293561EjH;
import X.C2293621EjN;
import X.InterfaceC2293231Eik;
import X.InterfaceC2293611EjM;
import X.ViewTreeObserverOnGlobalLayoutListenerC2293211Eii;
import Y.ARunnableS385S0100000_49;
import Y.ATListenerS653S0100000_49;
import android.R;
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
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.input.LynxBaseInputView;
import com.bytedance.ies.xelement.input.LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1;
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
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.fontface.FontFaceManager;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LynxBaseInputView extends LynxUI<EditText> {
    public static final C2293621EjN Companion = new Object() { // from class: X.1EjN
    };
    public boolean fontStyleChanged;
    public boolean mBlurWhenKeyboardHide;
    public boolean mCompatNumberType;
    public C2293351Eiw mEditText;
    public String mFontFamilyName;
    public int mFontWeight;
    public InterfaceC2293611EjM mInputFilter;
    public LynxInputScrollHelper mInputScrollHelper;
    public int mInputTypeStash;
    public boolean mIsAutoFillEnabled;
    public boolean mIsBindBlur;
    public boolean mIsBindConfirm;
    public boolean mIsBindFocus;
    public boolean mIsBindInput;
    public boolean mIsBindLength;
    public boolean mIsBindLine;
    public boolean mIsChangeFromLynx;
    public boolean mIsFocus;
    public boolean mIsLineFilterLoop;
    public boolean mIsScrolled;
    public int mMaxLengthValue;
    public int mMaxLines;
    public boolean mNeedFocusAfterHasSize;
    public String mPlaceHolder;
    public String mPlaceHolderFontFamilyName;
    public int mPlaceHolderFontWeight;
    public float mPlaceHolderTextSize;
    public boolean mPlaceHolderUseCustomFontFamily;
    public boolean mPlaceHolderUseCustomSize;
    public boolean mPlaceHolderUseCustomWeight;
    public int mPlaceholderFontColor;
    public int mSoftInputModeStateStash;
    public int mStartScrollY;
    public boolean mStashChangeStateInFilterLoop;
    public int mTextHeight;
    public float mTouchStartX;
    public float mTouchStartY;
    public boolean mUseCustomKeyboard;
    public boolean placeholderFontColorChanged;
    public boolean placeholderFontStyleChanged;
    public String valueFromProp;

    public enum mKeyBoardAction {
        SHOW,
        HIDE,
        KEEP,
        BLUR
    }

    private final int getFontStyle(int i) {
        return (i == 100 || i == 200 || i == 300 || i == 400 || !(i == 500 || i == 600 || i == 700 || i == 800 || i == 900)) ? 0 : 1;
    }

    @Deprecated(message = "bindLength is no longer maintained, please use bindInput directly")
    public static /* synthetic */ void getMIsBindLength$annotations() {
    }

    public void applyCompatNumberType() {
    }

    public void customConfig(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    public void customInputTypeSetting(EditText editText, String str) {
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    public int customTextAlignSetting(int i) {
        return 0;
    }

    public CharSequence maxlinesFilter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        return source;
    }

    public final boolean getMCompatNumberType() {
        return this.mCompatNumberType;
    }

    public final LynxInputScrollHelper getMInputScrollHelper() {
        return this.mInputScrollHelper;
    }

    public final int getMInputTypeStash() {
        return this.mInputTypeStash;
    }

    public final boolean getMIsBindBlur() {
        return this.mIsBindBlur;
    }

    public final boolean getMIsBindConfirm() {
        return this.mIsBindConfirm;
    }

    public final boolean getMIsBindFocus() {
        return this.mIsBindFocus;
    }

    public final boolean getMIsBindInput() {
        return this.mIsBindInput;
    }

    public final boolean getMIsBindLength() {
        return this.mIsBindLength;
    }

    public final boolean getMIsBindLine() {
        return this.mIsBindLine;
    }

    public final boolean getMIsChangeFromLynx() {
        return this.mIsChangeFromLynx;
    }

    public final boolean getMIsLineFilterLoop() {
        return this.mIsLineFilterLoop;
    }

    public final int getMMaxLines() {
        return this.mMaxLines;
    }

    public final String getMPlaceHolder() {
        return this.mPlaceHolder;
    }

    public final boolean getMStashChangeStateInFilterLoop() {
        return this.mStashChangeStateInFilterLoop;
    }

    public final int getMTextHeight() {
        return this.mTextHeight;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOverflow() {
        return super.getOverflow();
    }

    public final C2293351Eiw getEditText() {
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            return null;
        }
        return c2293351Eiw;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean isFocusable() {
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        return c2293351Eiw.isFocusable();
    }

    public final void lostFocus() {
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.clearFocus();
    }

    private final void showSoftInput() {
        final LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "lynxContext");
        Runnable runnable = new Runnable(lynxContext, this) { // from class: X.1Ej5
            public CallbackRunnable _d_p;
            public final int a;
            public final LynxContext b;
            public final LynxBaseInputView c;
            public int d;
            public final LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1 e;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                Object systemService = this.b.getSystemService("input_method");
                if (systemService != null) {
                    if (!((InputMethodManager) systemService).showSoftInput(this.c.getView(), 1, this.e) && (i = this.d) < this.a) {
                        this.d = i + 1;
                        TimonTransmit.android_view_View_post(this.c.getView(), this);
                        return;
                    } else {
                        this.d = 0;
                        return;
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.ies.xelement.input.LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1] */
            {
                Intrinsics.checkNotNullParameter(lynxContext, "context");
                Intrinsics.checkNotNullParameter(this, "runnableView");
                this.a = 3;
                this.b = lynxContext;
                this.c = this;
                this.e = new ResultReceiver() { // from class: com.bytedance.ies.xelement.input.LynxBaseInputView$showSoftInputRetryRunnable$mImmResultReceiver$1
                    @Override // android.os.ResultReceiver
                    public final void onReceiveResult(int i, Bundle bundle) {
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        LLog.i("LynxBaseInputView", "input call keyboard with RESULT_HIDDEN");
                                        return;
                                    }
                                    return;
                                }
                                LLog.i("LynxBaseInputView", "input call keyboard with RESULT_SHOWN");
                                return;
                            }
                            LLog.i("LynxBaseInputView", "input call keyboard with RESULT_UNCHANGED_HIDDEN");
                            return;
                        }
                        LLog.i("LynxBaseInputView", "input call keyboard with RESULT_UNCHANGED_SHOWN");
                    }
                };
            }
        };
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        TimonTransmit.android_view_View_post(c2293351Eiw, runnable);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        LynxInputScrollHelper lynxInputScrollHelper = this.mInputScrollHelper;
        ViewTreeObserverOnGlobalLayoutListenerC2293211Eii viewTreeObserverOnGlobalLayoutListenerC2293211Eii = lynxInputScrollHelper.LIZLLL;
        if (viewTreeObserverOnGlobalLayoutListenerC2293211Eii != null) {
            lynxInputScrollHelper.LJFF.removeOnGlobalLayoutListener(lynxInputScrollHelper.LJ, viewTreeObserverOnGlobalLayoutListenerC2293211Eii);
        }
        super.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        super.layout();
        if (hasSize() && this.mNeedFocusAfterHasSize) {
            this.mNeedFocusAfterHasSize = false;
            setFocus(true);
        }
    }

    private final void hideSoftInput() {
        Object systemService = getLynxContext().getSystemService("input_method");
        if (systemService != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            C2293351Eiw c2293351Eiw = this.mEditText;
            if (c2293351Eiw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw = null;
            }
            inputMethodManager.hideSoftInputFromWindow(c2293351Eiw.getWindowToken(), 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    public final void getFocus() {
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (!c2293351Eiw.requestFocus()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestFocus failed, input hasSize=");
            sb.append(hasSize());
            LLog.e("LynxBaseInputView", StringBuilderCache.release(sb));
        }
    }

    public final boolean hasSize() {
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        int bottom = c2293351Eiw.getBottom();
        C2293351Eiw c2293351Eiw3 = this.mEditText;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        if (bottom > c2293351Eiw3.getTop()) {
            C2293351Eiw c2293351Eiw4 = this.mEditText;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw4 = null;
            }
            int right = c2293351Eiw4.getRight();
            C2293351Eiw c2293351Eiw5 = this.mEditText;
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

    public final void onKeyboardGlobalLayout() {
        boolean z;
        if (getLynxContext().getLynxView().getKeyboardEvent().getKeyboardMonitor().getDecorView().getHeight() / this.mInputScrollHelper.LJII < 0.8d) {
            z = true;
        } else {
            z = false;
        }
        if (this.mBlurWhenKeyboardHide && !z) {
            C2293351Eiw c2293351Eiw = this.mEditText;
            if (c2293351Eiw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw = null;
            }
            c2293351Eiw.clearFocus();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingTop + this.mBorderTopWidth;
        int i2 = this.mPaddingBottom + this.mBorderBottomWidth;
        int i3 = this.mPaddingLeft + this.mBorderLeftWidth;
        int i4 = this.mPaddingRight + this.mBorderRightWidth;
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setPadding(i3, i, i4, i2);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        String str = this.valueFromProp;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            replaceText(str, null, null);
            this.valueFromProp = null;
        }
        if (this.fontStyleChanged) {
            setFont();
            this.fontStyleChanged = false;
        }
        if (this.placeholderFontStyleChanged && this.mPlaceHolder != null) {
            setPlaceholderFont();
            this.placeholderFontStyleChanged = false;
        }
    }

    public void setFont() {
        Typeface typeface;
        int fontStyle = getFontStyle(this.mFontWeight);
        C2293351Eiw c2293351Eiw = null;
        if (this.mFontFamilyName != null) {
            typeface = TypefaceCache.getTypeface(getLynxContext(), this.mFontFamilyName, fontStyle);
            if (typeface == null) {
                LLog.i("LynxBaseInputView", "font-face is not found in TypefaceCache");
                typeface = FontFaceManager.getInstance().getTypeface(getLynxContext(), this.mFontFamilyName, fontStyle, new C2293451Ej6(this, 0));
                if (typeface == null) {
                    LLog.i("LynxBaseInputView", "font-face is not loaded, use default font");
                }
            }
        } else {
            typeface = null;
        }
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                C2293351Eiw c2293351Eiw2 = this.mEditText;
                if (c2293351Eiw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw = c2293351Eiw2;
                }
                TextPaint paint = c2293351Eiw.getPaint();
                paint.setTypeface(Typeface.create(paint.getTypeface(), this.mFontWeight, false));
                return;
            }
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            C2293351Eiw c2293351Eiw4 = this.mEditText;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw4;
            }
            c2293351Eiw3.setTypeface(Typeface.create(c2293351Eiw.getTypeface(), fontStyle));
            return;
        }
        C2293351Eiw c2293351Eiw5 = this.mEditText;
        if (c2293351Eiw5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw5;
        }
        c2293351Eiw.setTypeface(Typeface.create(typeface, fontStyle));
    }

    public void setPlaceholderFont() {
        Typeface typeface;
        if (this.mPlaceHolder == null) {
            return;
        }
        int fontStyle = getFontStyle(this.mPlaceHolderFontWeight);
        C2293351Eiw c2293351Eiw = null;
        if (!this.mPlaceHolderUseCustomFontFamily && this.mFontFamilyName == null) {
            typeface = null;
        } else {
            typeface = TypefaceCache.getTypeface(getLynxContext(), this.mPlaceHolderFontFamilyName, fontStyle);
            if (typeface == null) {
                LLog.i("LynxBaseInputView", "font-face is not found in TypefaceCache");
                typeface = FontFaceManager.getInstance().getTypeface(getLynxContext(), this.mPlaceHolderFontFamilyName, fontStyle, new C2293451Ej6(this, 1));
                if (typeface == null) {
                    LLog.i("LynxBaseInputView", "font-face is not loaded, use default font");
                }
            }
        }
        if (typeface == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                C2293351Eiw c2293351Eiw2 = this.mEditText;
                if (c2293351Eiw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw2 = null;
                }
                typeface = Typeface.create(c2293351Eiw2.getPaint().getTypeface(), this.mPlaceHolderFontWeight, false);
            } else {
                C2293351Eiw c2293351Eiw3 = this.mEditText;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw3 = null;
                }
                typeface = Typeface.create(c2293351Eiw3.getTypeface(), fontStyle);
            }
        }
        SpannableString spannableString = new SpannableString(this.mPlaceHolder);
        int length = spannableString.length();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) this.mPlaceHolderTextSize, false), 0, length, 33);
        if (typeface != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new FontFamilySpan(typeface), 0, length, 33);
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw4 = null;
        }
        c2293351Eiw4.setHint(spannableString);
        if (this.placeholderFontColorChanged) {
            C2293351Eiw c2293351Eiw5 = this.mEditText;
            if (c2293351Eiw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw5;
            }
            c2293351Eiw.setHintTextColor(this.mPlaceholderFontColor);
            this.placeholderFontColorChanged = false;
        }
    }

    @LynxProp(defaultBoolean = false, name = "keyboard-hide-blur")
    public final void setBlurKeyboardHide(boolean z) {
        this.mBlurWhenKeyboardHide = z;
    }

    public final void setMCompatNumberType(boolean z) {
        this.mCompatNumberType = z;
    }

    public final void setMInputTypeStash(int i) {
        this.mInputTypeStash = i;
    }

    public final void setMIsBindBlur(boolean z) {
        this.mIsBindBlur = z;
    }

    public final void setMIsBindConfirm(boolean z) {
        this.mIsBindConfirm = z;
    }

    public final void setMIsBindFocus(boolean z) {
        this.mIsBindFocus = z;
    }

    public final void setMIsBindInput(boolean z) {
        this.mIsBindInput = z;
    }

    public final void setMIsBindLength(boolean z) {
        this.mIsBindLength = z;
    }

    public final void setMIsBindLine(boolean z) {
        this.mIsBindLine = z;
    }

    public final void setMIsChangeFromLynx(boolean z) {
        this.mIsChangeFromLynx = z;
    }

    public final void setMIsLineFilterLoop(boolean z) {
        this.mIsLineFilterLoop = z;
    }

    public final void setMMaxLines(int i) {
        this.mMaxLines = i;
    }

    public final void setMPlaceHolder(String str) {
        this.mPlaceHolder = str;
    }

    public final void setMStashChangeStateInFilterLoop(boolean z) {
        this.mStashChangeStateInFilterLoop = z;
    }

    public final void setMTextHeight(int i) {
        this.mTextHeight = i;
    }

    @LynxProp(defaultBoolean = true, name = "auto-fit")
    public final void setAutoFit(boolean z) {
        this.mInputScrollHelper.LJIIIZ = z;
    }

    @LynxProp(defaultBoolean = false, name = "compat-number-type")
    public final void setCompatNumberType(boolean z) {
        this.mCompatNumberType = z;
        applyCompatNumberType();
    }

    public final void setMInputScrollHelper(LynxInputScrollHelper lynxInputScrollHelper) {
        Intrinsics.checkNotNullParameter(lynxInputScrollHelper, "<set-?>");
        this.mInputScrollHelper = lynxInputScrollHelper;
    }

    @LynxProp(name = "adjust-mode")
    public final void setAdjustMode(String str) {
        if (str == null) {
            str = "end";
        }
        LynxInputScrollHelper lynxInputScrollHelper = this.mInputScrollHelper;
        lynxInputScrollHelper.getClass();
        lynxInputScrollHelper.LJIIIIZZ = str;
    }

    @LynxProp(name = "placeholder")
    public final void setPlaceholder(String str) {
        if (str == null) {
            str = null;
        }
        this.mPlaceHolder = str;
        this.placeholderFontStyleChanged = true;
    }

    @LynxProp(name = "bottom-inset")
    public final void setBottomInset(String str) {
        String str2 = str;
        if (str2 == null) {
            str2 = "0px";
        }
        LynxInputScrollHelper lynxInputScrollHelper = this.mInputScrollHelper;
        lynxInputScrollHelper.getClass();
        lynxInputScrollHelper.LJIIJ = (int) UnitUtils.toPxWithDisplayMetrics(str2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, lynxInputScrollHelper.LIZJ.getScreenMetrics());
    }

    @LynxProp(name = "font-family")
    public final void setFontFamily(String str) {
        if (str == null) {
            return;
        }
        this.mFontFamilyName = str;
        if (!this.mPlaceHolderUseCustomFontFamily) {
            this.mPlaceHolderFontFamilyName = str;
            this.placeholderFontStyleChanged = true;
        }
        this.fontStyleChanged = true;
    }

    @LynxUIMethod
    public final void setInputFilter(ReadableMap readableMap) {
        InterfaceC2293611EjM interfaceC2293611EjM;
        if (readableMap != null && (interfaceC2293611EjM = this.mInputFilter) != null) {
            String string = readableMap.getString("pattern");
            Intrinsics.checkNotNullExpressionValue(string, "params.getString(\"pattern\")");
            interfaceC2293611EjM.LLJLLIL(string);
        }
    }

    @LynxProp(name = "value")
    public final void setInputValue(String str) {
        if (str == null) {
            str = "";
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(c2293351Eiw.getText()))) {
            return;
        }
        this.valueFromProp = str;
    }

    @LynxProp(defaultBoolean = false, name = "readonly")
    public final void setIsReadOnly(boolean z) {
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setFocusable(!z);
        C2293351Eiw c2293351Eiw3 = this.mEditText;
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
            this.mPlaceHolderUseCustomFontFamily = false;
            String str2 = this.mFontFamilyName;
            if (str2 != null) {
                this.mPlaceHolderFontFamilyName = str2;
            } else {
                this.mPlaceHolderFontFamilyName = null;
            }
        } else {
            this.mPlaceHolderUseCustomFontFamily = true;
            this.mPlaceHolderFontFamilyName = str;
        }
        this.placeholderFontStyleChanged = true;
    }

    @LynxProp(name = "android-selection-highlight-color")
    public final void setSelectionHighLightColor(String str) {
        if (str == null) {
            return;
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setHighlightColor(ColorUtils.parse(str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBaseInputView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxLengthValue = 140;
        this.mPlaceHolderFontWeight = 400;
        this.mFontWeight = 400;
        this.mMaxLines = UserPublishActiveness.INVALID_VALUE;
        this.mInputTypeStash = 1;
        this.mInputScrollHelper = new LynxInputScrollHelper(this);
    }

    @LynxUIMethod
    public final void focus(Callback callback) {
        setFocus(true);
        C2293351Eiw c2293351Eiw = this.mEditText;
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
                C2293351Eiw c2293351Eiw2 = this.mEditText;
                if (c2293351Eiw2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw = c2293351Eiw2;
                }
                c2293351Eiw.setImportantForAutofill(2);
                return;
            }
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw.setImportantForAutofill(1);
            return;
        }
        LLog.w("LynxBaseInputView", "auto fill require android version above 8");
    }

    @LynxProp(defaultBoolean = false, name = "disabled")
    public final void setDisable(boolean z) {
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.setEnabled(!z);
        C2293351Eiw c2293351Eiw3 = this.mEditText;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        c2293351Eiw3.setFocusable(!z);
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw4;
        }
        c2293351Eiw2.setFocusableInTouchMode(!z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mIsBindBlur = map.containsKey("blur");
            this.mIsBindConfirm = map.containsKey("confirm");
            this.mIsBindFocus = map.containsKey("focus");
            this.mIsBindInput = map.containsKey("input");
            this.mIsBindLength = map.containsKey("length");
        }
    }

    @LynxProp(defaultBoolean = false, name = "focus")
    public final void setFocus(boolean z) {
        if (!hasSize()) {
            if (z) {
                this.mNeedFocusAfterHasSize = true;
                return;
            }
        } else if (z) {
            getFocus();
            if (this.mUseCustomKeyboard) {
                hideSoftInput();
                return;
            } else {
                showSoftInput();
                return;
            }
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (!c2293351Eiw.isFocused()) {
            return;
        }
        lostFocus();
        if (this.mUseCustomKeyboard) {
            return;
        }
        hideSoftInput();
    }

    @LynxProp(name = "font-weight")
    public final void setFontWeight(Integer num) {
        int iIntValue = 400;
        if (num == null) {
            this.mFontWeight = 400;
        } else {
            int iIntValue2 = num.intValue();
            if (iIntValue2 != 0) {
                if (iIntValue2 != 1) {
                    iIntValue = (num.intValue() - 1) * 100;
                } else {
                    iIntValue = 700;
                }
            }
            this.mFontWeight = iIntValue;
        }
        if (!this.mPlaceHolderUseCustomWeight) {
            this.mPlaceHolderFontWeight = this.mFontWeight;
            this.placeholderFontStyleChanged = true;
        }
        this.fontStyleChanged = true;
    }

    @LynxProp(name = "type")
    public final void setInputType(String str) {
        if (str == null) {
            str = "text";
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        customInputTypeSetting(c2293351Eiw, str);
        C2293351Eiw c2293351Eiw3 = this.mEditText;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw4 = null;
        }
        c2293351Eiw3.setInputType(c2293351Eiw4.getInputType() | 524288);
        C2293351Eiw c2293351Eiw5 = this.mEditText;
        if (c2293351Eiw5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw2 = c2293351Eiw5;
        }
        this.mInputTypeStash = c2293351Eiw2.getInputType();
    }

    @LynxProp(defaultBoolean = false, name = "enableAutoFill")
    public final void setIsAutoFillEnabled(boolean z) {
        this.mIsAutoFillEnabled = z;
        Activity activity = ContextUtils.getActivity(getLynxContext());
        if (activity != null && Build.VERSION.SDK_INT >= 26) {
            if (this.mIsAutoFillEnabled) {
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
            C2293351Eiw c2293351Eiw2 = this.mEditText;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw2 = null;
            }
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw2.setImeOptions(c2293351Eiw.getImeOptions() | a.PARSE_IS_REMOVABLE_PREINSTALLED_APK | 268435456);
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setImeOptions(1);
    }

    @LynxProp(defaultFloat = 0.0f, name = "letter-spacing")
    public final void setLetterSpacing(float f) {
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.getTextSize() == 0.0f) {
            LLog.w("LynxBaseInputView", "Input's textSize is 0f.");
            return;
        }
        C2293351Eiw c2293351Eiw3 = this.mEditText;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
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
                    C2293351Eiw c2293351Eiw2 = this.mEditText;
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
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw.setTextDirection(4);
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setTextDirection(5);
    }

    @LynxProp(defaultBoolean = true, name = "smart-scroll")
    public final void setSmartScroll(boolean z) {
        LynxInputScrollHelper lynxInputScrollHelper = this.mInputScrollHelper;
        if (z) {
            if (!lynxInputScrollHelper.LJFF.isStart()) {
                if (!UIThreadUtils.isOnUiThread()) {
                    UIThreadUtils.runOnUiThread(new ARunnableS385S0100000_49(lynxInputScrollHelper, 26));
                }
            } else {
                lynxInputScrollHelper.LIZJ();
            }
        } else {
            ViewTreeObserverOnGlobalLayoutListenerC2293211Eii viewTreeObserverOnGlobalLayoutListenerC2293211Eii = lynxInputScrollHelper.LIZLLL;
            if (viewTreeObserverOnGlobalLayoutListenerC2293211Eii != null) {
                lynxInputScrollHelper.LJFF.removeOnGlobalLayoutListener(lynxInputScrollHelper.LJ, viewTreeObserverOnGlobalLayoutListenerC2293211Eii);
            }
        }
        lynxInputScrollHelper.LJIIJJI = z;
    }

    @LynxProp(name = "android-set-soft-input-mode")
    public final void setSoftInputMode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = 0;
        if (!Intrinsics.areEqual("unspecified", value)) {
            if (Intrinsics.areEqual("nothing", value)) {
                i = 48;
            } else if (Intrinsics.areEqual("pan", value)) {
                i = 32;
            } else if (Intrinsics.areEqual("resize", value)) {
                i = 16;
            }
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        c2293351Eiw.e = i;
    }

    @LynxProp(defaultInt = 0, name = "text-align")
    public final void setTextAlign(int i) {
        int iCustomTextAlignSetting = customTextAlignSetting(i);
        C2293351Eiw c2293351Eiw = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C2293351Eiw c2293351Eiw2 = this.mEditText;
                    if (c2293351Eiw2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw = c2293351Eiw2;
                    }
                    c2293351Eiw.setGravity(iCustomTextAlignSetting | 5);
                    return;
                }
                return;
            }
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw3;
            }
            c2293351Eiw.setGravity(iCustomTextAlignSetting | 1);
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setGravity(iCustomTextAlignSetting | 3);
    }

    @LynxUIMethod
    public final void blur(Callback callback) {
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.isFocused()) {
            setFocus(false);
            C2293351Eiw c2293351Eiw3 = this.mEditText;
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
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.isFocused()) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            javaOnlyMap.putInt("selectionStart", c2293351Eiw3.getSelectionStart());
            C2293351Eiw c2293351Eiw4 = this.mEditText;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw4;
            }
            javaOnlyMap.putInt("selectionEnd", c2293351Eiw2.getSelectionEnd());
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
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.getText() != null) {
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            C2293351Eiw c2293351Eiw4 = this.mEditText;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw4;
            }
            Editable text = c2293351Eiw2.getText();
            Intrinsics.checkNotNull(text);
            c2293351Eiw3.setSelection(0, text.length());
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

    @LynxProp(name = "caret-color")
    public final void setCursorColor(String str) {
        if (str == null) {
            return;
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        setCursorDrawableColor(c2293351Eiw, ColorUtils.parse(str));
        if (Intrinsics.areEqual(str, "transparent")) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mTextSelectHandleRes");
                declaredField.setAccessible(true);
                C2293351Eiw c2293351Eiw3 = this.mEditText;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw2 = c2293351Eiw3;
                }
                declaredField.setInt(c2293351Eiw2, R.color.transparent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.inp.lyn9", "securcol", "java/lang/Throwable", ProfileManager.VERSION);
                LLog.w("LynxBaseInputView", "Failed to set transparent text select handle");
            }
        }
    }

    @LynxProp(defaultInt = ViewCompat.MEASURED_STATE_MASK, name = "color")
    public final void setFontColor(Dynamic color) {
        int i;
        Intrinsics.checkNotNullParameter(color, "color");
        ReadableType type = color.getType();
        if (type == null) {
            i = -1;
        } else {
            i = C2293561EjH.LIZ[type.ordinal()];
        }
        C2293351Eiw c2293351Eiw = null;
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not supported color type: ");
                sb.append(color.getType().name());
                LLog.w("LynxBaseInputView", StringBuilderCache.release(sb));
                return;
            }
            C2293351Eiw c2293351Eiw2 = this.mEditText;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw2;
            }
            c2293351Eiw.setTextColor(ColorUtils.parse(color.asString()));
            return;
        }
        C2293351Eiw c2293351Eiw3 = this.mEditText;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw3;
        }
        c2293351Eiw.setTextColor(color.asInt());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    @com.lynx.tasm.behavior.LynxProp(name = "maxlength")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMaxLength(com.lynx.react.bridge.Dynamic r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L19
            r0 = 140(0x8c, float:1.96E-43)
            r2.mMaxLengthValue = r0
        L6:
            int r0 = r2.mMaxLengthValue
            if (r0 >= 0) goto Lf
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.mMaxLengthValue = r0
        Lf:
            X.1EjM r1 = r2.mInputFilter
            if (r1 == 0) goto L18
            int r0 = r2.mMaxLengthValue
            r1.o0(r0)
        L18:
            return
        L19:
            com.lynx.react.bridge.ReadableType r0 = r3.getType()
            if (r0 == 0) goto L33
            int[] r1 = X.C2293561EjH.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L61
            r0 = 2
            if (r1 == r0) goto L51
            r0 = 3
            if (r1 == r0) goto L61
            r0 = 4
            if (r1 == r0) goto L61
        L33:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Not supported length type: "
            r1.append(r0)
            com.lynx.react.bridge.ReadableType r0 = r3.getType()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            goto L6
        L51:
            java.lang.String r1 = r3.asString()
            java.lang.String r0 = "maxLength.asString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = java.lang.Integer.parseInt(r1)
            r2.mMaxLengthValue = r0
            goto L6
        L61:
            int r0 = r3.asInt()
            r2.mMaxLengthValue = r0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.setMaxLength(com.lynx.react.bridge.Dynamic):void");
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
            r4.mPlaceholderFontColor = r3
            r4.placeholderFontColorChanged = r3
            return
        L8:
            r2 = 1
            r4.placeholderFontColorChanged = r2
            r4.placeholderFontStyleChanged = r2
            com.lynx.react.bridge.ReadableType r0 = r5.getType()
            if (r0 == 0) goto L23
            int[] r1 = X.C2293561EjH.LIZ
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
            java.lang.String r0 = "LynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            r4.placeholderFontColorChanged = r3
            r4.placeholderFontStyleChanged = r3
            return
        L45:
            java.lang.String r0 = r5.asString()
            int r0 = com.lynx.tasm.utils.ColorUtils.parse(r0)
            r4.mPlaceholderFontColor = r0
            return
        L50:
            int r0 = r5.asInt()
            r4.mPlaceholderFontColor = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.setPlaceholderColor(com.lynx.react.bridge.Dynamic):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    @com.lynx.tasm.behavior.LynxProp(name = "placeholder-font-size")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPlaceholderTextSize(com.lynx.react.bridge.Dynamic r12) {
        /*
            r11 = this;
            r2 = 0
            r3 = 1
            if (r12 != 0) goto Ld
            float r0 = r11.mFontSize
            r11.mPlaceHolderTextSize = r0
            r11.mPlaceHolderUseCustomSize = r2
        La:
            r11.placeholderFontStyleChanged = r3
            return
        Ld:
            r11.mPlaceHolderUseCustomSize = r3
            com.lynx.react.bridge.ReadableType r0 = r12.getType()
            if (r0 == 0) goto L28
            int[] r1 = X.C2293561EjH.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L6e
            r0 = 2
            if (r1 == r0) goto L54
            r0 = 3
            if (r1 == r0) goto L4c
            r0 = 4
            if (r1 == r0) goto L6e
        L28:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Not supported placeholder-font-size type: "
            r1.append(r0)
            com.lynx.react.bridge.ReadableType r0 = r12.getType()
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            r11.mPlaceHolderUseCustomSize = r2
            float r0 = r11.mFontSize
            r11.mPlaceHolderTextSize = r0
            goto La
        L4c:
            double r1 = r12.asDouble()
            float r0 = (float) r1
            r11.mPlaceHolderTextSize = r0
            goto La
        L54:
            java.lang.String r4 = r12.asString()
            r5 = 0
            com.lynx.tasm.behavior.LynxContext r0 = r11.mContext
            if (r0 == 0) goto L6c
            android.util.DisplayMetrics r10 = r0.getScreenMetrics()
        L61:
            r6 = r5
            r7 = r5
            r8 = r5
            r9 = r5
            float r0 = com.lynx.tasm.utils.UnitUtils.toPxWithDisplayMetrics(r4, r5, r6, r7, r8, r9, r10)
            r11.mPlaceHolderTextSize = r0
            goto La
        L6c:
            r10 = 0
            goto L61
        L6e:
            double r1 = r12.asDouble()
            float r0 = (float) r1
            r11.mPlaceHolderTextSize = r0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.setPlaceholderTextSize(com.lynx.react.bridge.Dynamic):void");
    }

    @LynxProp(name = "android-selection-handle-color")
    public final void setSelectionHandleColor(String str) {
        if (str == null) {
            return;
        }
        int i = ColorUtils.parse(str);
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Drawable textSelectHandleLeft = c2293351Eiw.getTextSelectHandleLeft();
        C2293351Eiw c2293351Eiw3 = this.mEditText;
        if (c2293351Eiw3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw3 = null;
        }
        Drawable textSelectHandleRight = c2293351Eiw3.getTextSelectHandleRight();
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw4 = null;
        }
        Drawable textSelectHandle = c2293351Eiw4.getTextSelectHandle();
        if (textSelectHandleLeft != null) {
            textSelectHandleLeft.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            C2293351Eiw c2293351Eiw5 = this.mEditText;
            if (c2293351Eiw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw5 = null;
            }
            c2293351Eiw5.setTextSelectHandleLeft(textSelectHandleLeft);
        }
        if (textSelectHandleRight != null) {
            textSelectHandleRight.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            C2293351Eiw c2293351Eiw6 = this.mEditText;
            if (c2293351Eiw6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw6 = null;
            }
            c2293351Eiw6.setTextSelectHandleRight(textSelectHandleRight);
        }
        if (textSelectHandle != null) {
            textSelectHandle.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            C2293351Eiw c2293351Eiw7 = this.mEditText;
            if (c2293351Eiw7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw7;
            }
            c2293351Eiw2.setTextSelectHandle(textSelectHandle);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2293351Eiw createView(Context context) {
        Intrinsics.checkNotNull(context);
        final C2293351Eiw c2293351Eiw = new C2293351Eiw(context);
        this.mEditText = c2293351Eiw;
        this.mInputFilter = new InterfaceC2293611EjM() { // from class: X.1Eiy
            public int a = 140;
            public CharSequence b = "";

            @Override // X.InterfaceC2293611EjM
            public final InterfaceC2293611EjM o0(int i) {
                this.a = i;
                return this;
            }

            @Override // X.InterfaceC2293611EjM
            public final InterfaceC2293611EjM LLJLLIL(String pattern) {
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                this.b = pattern;
                return this;
            }

            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned dest, int i3, int i4) {
                String str;
                int length = i2;
                CharSequence source = charSequence;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                CharSequence charSequenceMaxlinesFilter = "";
                CharSequence charSequence2 = source;
                if (!StringsKt__StringsKt.isBlank(this.b)) {
                    SpannableStringBuilder spannableStringBuilderReplaceSpannableWithRegex = this.c.replaceSpannableWithRegex(source, this.b.toString(), "");
                    length = spannableStringBuilderReplaceSpannableWithRegex.length();
                    charSequence2 = spannableStringBuilderReplaceSpannableWithRegex;
                }
                int length2 = this.a - (dest.length() - (i4 - i3));
                C2293351Eiw c2293351Eiw2 = null;
                if (length2 <= 0) {
                    if (this.c.getMIsBindLength()) {
                        C2293351Eiw c2293351Eiw3 = this.c.mEditText;
                        if (c2293351Eiw3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw3 = null;
                        }
                        Editable text = c2293351Eiw3.getText();
                        if (text != null && text.length() == this.c.mMaxLengthValue) {
                            if (this.c.mEditText == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            }
                            LynxBaseInputView lynxBaseInputView = this.c;
                            lynxBaseInputView.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxBaseInputView.getSign(), "length"));
                        }
                    }
                    if (this.c.getMIsBindInput()) {
                        C2293351Eiw c2293351Eiw4 = this.c.mEditText;
                        if (c2293351Eiw4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw4 = null;
                        }
                        LynxBaseInputView lynxBaseInputView2 = this.c;
                        EventEmitter eventEmitter = lynxBaseInputView2.getLynxContext().getEventEmitter();
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseInputView2.getSign(), "input");
                        lynxDetailEvent.addDetail("value", String.valueOf(c2293351Eiw4.getText()));
                        lynxDetailEvent.addDetail("cursor", Integer.valueOf(c2293351Eiw4.getSelectionEnd()));
                        lynxDetailEvent.addDetail("textLength", Integer.valueOf(String.valueOf(c2293351Eiw4.getText()).length()));
                        if (c2293351Eiw4.getMPasting()) {
                            str = "paste";
                        } else {
                            str = LiveAudienceAvatarConfig.DEFAULT;
                        }
                        lynxDetailEvent.addDetail("inputType", str);
                        eventEmitter.sendCustomEvent(lynxDetailEvent);
                    }
                    C2293351Eiw c2293351Eiw5 = this.c.mEditText;
                    if (c2293351Eiw5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw2 = c2293351Eiw5;
                    }
                    c2293351Eiw2.setMPasting(false);
                } else {
                    charSequenceMaxlinesFilter = this.c.maxlinesFilter(charSequence2, i, length, dest, i3, i4);
                    if (length2 < charSequenceMaxlinesFilter.length() - i) {
                        Sequence<MatchResult> sequenceFindAll$default = Regex.findAll$default(new Regex("(?:[🌀-🗿]|[🤀-🧿]|[😀-🙏]|[🚀-\u1f6ff]|[☀-⛿]️?|[✀-➿]️?|Ⓜ️?|[🇦-🇿]{1,2}|[🅰🅱🅾🅿🆎🆑-🆚]️?|[#*0-9]️?⃣|[↔-↙↩-↪]️?|[⬅-⬇⬛⬜⭐⭕]️?|[⤴⤵]️?|[〰〽]️?|[㊗㊙]️?|[🈁🈂🈚🈯🈲-🈺🉐🉑]️?|[‼⁉]️?|[▪▫▶◀◻-◾]️?|[©®]️?|[™ℹ]️?|🀄️?|🃏️?|[⌚⌛⌨⏏⏩-⏳⏸-⏺]️?)"), charSequenceMaxlinesFilter, 0, 2, null);
                        LynxBaseInputView lynxBaseInputView3 = this.c;
                        for (MatchResult matchResult : sequenceFindAll$default) {
                            int i5 = length2 + i;
                            if (matchResult.getRange().getFirst() <= i5 && matchResult.getRange().getFirst() + matchResult.getValue().length() > i5) {
                                CharSequence charSequenceSubSequence = charSequenceMaxlinesFilter.subSequence(i, matchResult.getRange().getFirst());
                                if (lynxBaseInputView3.getMIsBindLength()) {
                                    if (lynxBaseInputView3.mEditText == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                                    }
                                    lynxBaseInputView3.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(lynxBaseInputView3.getSign(), "length"));
                                }
                                return charSequenceSubSequence;
                            }
                        }
                        return charSequenceMaxlinesFilter.subSequence(i, length2 + i);
                    }
                }
                return charSequenceMaxlinesFilter;
            }
        };
        InputFilter[] inputFilterArr = new InputFilter[1];
        InterfaceC2293611EjM interfaceC2293611EjM = this.mInputFilter;
        if (interfaceC2293611EjM != null) {
            inputFilterArr[0] = interfaceC2293611EjM;
            c2293351Eiw.setFilters(inputFilterArr);
            c2293351Eiw.addTextChangedListener(new TextWatcher() { // from class: X.1Eix
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    Boolean boolValueOf;
                    String str;
                    C2293351Eiw c2293351Eiw2 = null;
                    if (this.a.getMIsBindInput() && !this.a.getMIsChangeFromLynx() && editable != null) {
                        LynxBaseInputView lynxBaseInputView = this.a;
                        EventEmitter eventEmitter = lynxBaseInputView.getLynxContext().getEventEmitter();
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseInputView.getSign(), "input");
                        lynxDetailEvent.addDetail("value", editable.toString());
                        C2293351Eiw c2293351Eiw3 = lynxBaseInputView.mEditText;
                        if (c2293351Eiw3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw3 = null;
                        }
                        lynxDetailEvent.addDetail("cursor", Integer.valueOf(c2293351Eiw3.getSelectionEnd()));
                        lynxDetailEvent.addDetail("textLength", Integer.valueOf(editable.toString().length()));
                        C2293351Eiw c2293351Eiw4 = lynxBaseInputView.mEditText;
                        if (c2293351Eiw4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw4 = null;
                        }
                        if (c2293351Eiw4.LIZ() != null) {
                            boolValueOf = Boolean.valueOf(C2293431Ej4.LIZ(editable));
                        } else {
                            boolValueOf = null;
                        }
                        lynxDetailEvent.addDetail("isComposing", boolValueOf);
                        C2293351Eiw c2293351Eiw5 = lynxBaseInputView.mEditText;
                        if (c2293351Eiw5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw5 = null;
                        }
                        if (c2293351Eiw5.getMPasting()) {
                            str = "paste";
                        } else {
                            str = LiveAudienceAvatarConfig.DEFAULT;
                        }
                        lynxDetailEvent.addDetail("inputType", str);
                        eventEmitter.sendCustomEvent(lynxDetailEvent);
                    }
                    if (this.a.getMIsChangeFromLynx()) {
                        this.a.setMIsChangeFromLynx(false);
                    }
                    C2293351Eiw c2293351Eiw6 = this.a.mEditText;
                    if (c2293351Eiw6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    } else {
                        c2293351Eiw2 = c2293351Eiw6;
                    }
                    c2293351Eiw2.setMPasting(false);
                }
            });
            c2293351Eiw.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1EjL
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    LynxBaseInputView.m503createView$lambda3$lambda2(this.a, c2293351Eiw, view, z);
                }
            });
            c2293351Eiw.setOnAttachedToWindowListener(new InterfaceC2293231Eik() { // from class: X.1Eij
                @Override // X.InterfaceC2293231Eik
                public final void LIZ(int i) {
                    for (LynxBaseUI parentBaseUI = this.LIZ.getParentBaseUI(); parentBaseUI != null; parentBaseUI = parentBaseUI.getParentBaseUI()) {
                        if (Intrinsics.areEqual(parentBaseUI.getTagName(), "x-overlay-ng")) {
                            Window window = parentBaseUI.getWindow();
                            if (window != null) {
                                window.setSoftInputMode(i);
                                return;
                            }
                            return;
                        }
                    }
                    Window window2 = this.LIZ.getWindow();
                    if (window2 != null) {
                        window2.setSoftInputMode(i);
                    }
                }
            });
            c2293351Eiw.setBackground(null);
            c2293351Eiw.setImeOptions(1);
            C2293351Eiw c2293351Eiw2 = this.mEditText;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw2 = null;
            }
            customConfig(c2293351Eiw2);
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c2293351Eiw3, new ATListenerS653S0100000_49(this, 25));
            int i = Build.VERSION.SDK_INT;
            if (i >= 26 && i <= 27) {
                C2293351Eiw c2293351Eiw4 = this.mEditText;
                if (c2293351Eiw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw4 = null;
                }
                c2293351Eiw4.setLayerType(1, null);
                C2293351Eiw c2293351Eiw5 = this.mEditText;
                if (c2293351Eiw5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw5 = null;
                }
                c2293351Eiw5.setImportantForAutofill(2);
            }
            float pxWithDisplayMetrics = UnitUtils.toPxWithDisplayMetrics("14px", 0.0f, 0.0f, 0.0f, 0.0f, this.mContext.getScreenMetrics());
            this.mFontSize = pxWithDisplayMetrics;
            this.mPlaceHolderTextSize = pxWithDisplayMetrics;
            C2293351Eiw c2293351Eiw6 = this.mEditText;
            if (c2293351Eiw6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw6 = null;
            }
            c2293351Eiw6.setTextSize(0, this.mFontSize);
            C2293351Eiw c2293351Eiw7 = this.mEditText;
            if (c2293351Eiw7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw7 = null;
            }
            c2293351Eiw7.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            C2293351Eiw c2293351Eiw8 = this.mEditText;
            if (c2293351Eiw8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw8 = null;
            }
            C2293351Eiw c2293351Eiw9 = this.mEditText;
            if (c2293351Eiw9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw9 = null;
            }
            c2293351Eiw8.setInputType(c2293351Eiw9.getInputType() | 524288);
            C2293351Eiw c2293351Eiw10 = this.mEditText;
            if (c2293351Eiw10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw10 = null;
            }
            c2293351Eiw10.setFocusableInTouchMode(true);
            if (i >= 28) {
                C2293351Eiw c2293351Eiw11 = this.mEditText;
                if (c2293351Eiw11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw11 = null;
                }
                c2293351Eiw11.setFallbackLineSpacing(true);
            }
            C2293351Eiw c2293351Eiw12 = this.mEditText;
            if (c2293351Eiw12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw12 = null;
            }
            c2293351Eiw12.setCursorVisible(false);
            C2293351Eiw c2293351Eiw13 = this.mEditText;
            if (c2293351Eiw13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                return null;
            }
            return c2293351Eiw13;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.xelement.input.LynxInputFilter");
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
                    C2293351Eiw c2293351Eiw2 = this.mEditText;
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
                    C2293351Eiw c2293351Eiw3 = this.mEditText;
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
                    C2293351Eiw c2293351Eiw4 = this.mEditText;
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
                    C2293351Eiw c2293351Eiw5 = this.mEditText;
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
                    C2293351Eiw c2293351Eiw6 = this.mEditText;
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

    @LynxProp(name = "font-size")
    public final void setFontTextSize(Dynamic dynamic) {
        DisplayMetrics screenMetrics;
        DisplayMetrics screenMetrics2;
        C2293351Eiw c2293351Eiw = null;
        if (dynamic == null) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                screenMetrics2 = lynxContext.getScreenMetrics();
            } else {
                screenMetrics2 = null;
            }
            this.mFontSize = UnitUtils.toPxWithDisplayMetrics("14px", 0.0f, 0.0f, 0.0f, 0.0f, screenMetrics2);
        } else {
            ReadableType type = dynamic.getType();
            if (type != null) {
                int i = C2293561EjH.LIZ[type.ordinal()];
                if (i != 2) {
                    if (i == 3) {
                        this.mFontSize = (float) dynamic.asDouble();
                        C2293351Eiw c2293351Eiw2 = this.mEditText;
                        if (c2293351Eiw2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                            c2293351Eiw2 = null;
                        }
                        c2293351Eiw2.setTextSize(0, this.mFontSize);
                    }
                } else {
                    String strAsString = dynamic.asString();
                    LynxContext lynxContext2 = this.mContext;
                    if (lynxContext2 != null) {
                        screenMetrics = lynxContext2.getScreenMetrics();
                    } else {
                        screenMetrics = null;
                    }
                    this.mFontSize = UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, 0.0f, 0.0f, 0.0f, screenMetrics);
                    C2293351Eiw c2293351Eiw3 = this.mEditText;
                    if (c2293351Eiw3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                        c2293351Eiw3 = null;
                    }
                    c2293351Eiw3.setTextSize(0, this.mFontSize);
                }
            }
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw4;
        }
        c2293351Eiw.setTextSize(0, this.mFontSize);
        if (!this.mPlaceHolderUseCustomSize) {
            this.mPlaceHolderTextSize = this.mFontSize;
            this.placeholderFontStyleChanged = true;
        }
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
            int r0 = r6.mFontWeight
            r6.mPlaceHolderFontWeight = r0
            r6.mPlaceHolderUseCustomWeight = r5
        La:
            r6.placeholderFontStyleChanged = r4
            return
        Ld:
            r6.mPlaceHolderUseCustomWeight = r4
            com.lynx.react.bridge.ReadableType r0 = r7.getType()
            if (r0 == 0) goto L2c
            int[] r1 = X.C2293561EjH.LIZ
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
            java.lang.String r0 = "LynxBaseInputView"
            com.lynx.tasm.base.LLog.w(r0, r1)
            r6.mPlaceHolderUseCustomWeight = r5
            int r0 = r6.mFontWeight
            r6.mPlaceHolderFontWeight = r0
            goto La
        L50:
            java.lang.String r1 = r7.asString()
            java.lang.String r0 = "bold"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
            r6.mPlaceHolderFontWeight = r3
            goto La
        L5f:
            java.lang.String r1 = r7.asString()
            java.lang.String r0 = "normal"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto La
            r6.mPlaceHolderFontWeight = r2
            goto La
        L6e:
            int r0 = r7.asInt()
            if (r0 == 0) goto L80
            if (r0 == r4) goto L7d
            int r0 = r7.asInt()
            int r0 = r0 - r4
            int r3 = r0 * 100
        L7d:
            r6.mPlaceHolderFontWeight = r3
            goto La
        L80:
            r3 = 400(0x190, float:5.6E-43)
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.setPlaceholderTextWeight(com.lynx.react.bridge.Dynamic):void");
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
            java.lang.String r1 = "c.b.ie.xe.inp.lyn9"
            java.lang.String r0 = "sessofinpofoc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r1, r0, r7, r6)
        L24:
            com.lynx.tasm.behavior.LynxContext r0 = r9.getLynxContext()
            android.app.Activity r7 = com.lynx.tasm.utils.ContextUtils.getActivity(r0)
            if (r7 == 0) goto L69
            java.lang.String r6 = "mEditText"
            if (r10 != 0) goto L6c
            r9.mUseCustomKeyboard = r5
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r0 = r0 & 15
            r9.mSoftInputModeStateStash = r0
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r0 = r0 ^ 15
            r1 = r0 | 3
            android.view.Window r0 = r7.getWindow()
            r0.setSoftInputMode(r1)
            if (r2 == 0) goto L69
            X.1Eiw r0 = r9.mEditText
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
            r9.mUseCustomKeyboard = r4
            android.view.Window r0 = r7.getWindow()
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            int r0 = r0.softInputMode
            r1 = r0 ^ 15
            int r0 = r9.mSoftInputModeStateStash
            r1 = r1 | r0
            android.view.Window r0 = r7.getWindow()
            r0.setSoftInputMode(r1)
            if (r2 == 0) goto L69
            X.1Eiw r0 = r9.mEditText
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.setShowSoftInputOnFocus(boolean):void");
    }

    private final Drawable tintDrawable(Drawable drawable, int i) {
        drawable.setTint(i);
        return drawable;
    }

    private final Drawable getDrawable(Context context, int i) {
        return context.getDrawable(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public void onFocusChanged(boolean z, boolean z2) {
        if (!z2 || this.mUseCustomKeyboard) {
            if (z && !this.mIsScrolled) {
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
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        Editable text = c2293351Eiw.getText();
        if (text != null) {
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw2 = c2293351Eiw3;
            }
            text.insert(c2293351Eiw2.getSelectionEnd(), string);
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    private final void setCursorDrawableColor(TextView textView, int i) {
        Field declaredField;
        Object obj;
        Class<?> cls;
        try {
            try {
                declaredField = TextView.class.getDeclaredField("mEditor");
                declaredField.setAccessible(true);
                obj = declaredField.get(textView);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.inp.lyn9", "securdra1col", "java/lang/Throwable", ProfileManager.VERSION);
                declaredField = null;
            }
            if (obj == null) {
                obj = textView;
            }
            if (declaredField != null) {
                cls = obj.getClass();
            } else {
                cls = TextView.class;
            }
            Field declaredField2 = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField2.setAccessible(true);
            int i2 = declaredField2.getInt(textView);
            LynxContext lynxContext = getLynxContext();
            Intrinsics.checkNotNullExpressionValue(lynxContext, "lynxContext");
            Drawable drawable = getDrawable(lynxContext, i2);
            if (drawable == null) {
                return;
            }
            tintDrawable(drawable, i);
            if (Build.VERSION.SDK_INT >= 28) {
                Field declaredField3 = cls.getDeclaredField("mDrawableForCursor");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, drawable);
            } else {
                Field declaredField4 = cls.getDeclaredField("mCursorDrawable");
                declaredField4.setAccessible(true);
                declaredField4.set(obj, new Drawable[]{drawable, drawable});
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.xe.inp.lyn9", "securdra1col", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    @LynxUIMethod
    public final void controlKeyBoard(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            return;
        }
        int i = readableMap.getInt("action");
        if (i >= 0 && i <= mKeyBoardAction.values().length - 1) {
            getFocus();
            if (i == mKeyBoardAction.SHOW.ordinal()) {
                showSoftInput();
            } else if (i == mKeyBoardAction.HIDE.ordinal()) {
                hideSoftInput();
            } else if (i != mKeyBoardAction.KEEP.ordinal() && i == mKeyBoardAction.BLUR.ordinal()) {
                lostFocus();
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
                C2293351Eiw c2293351Eiw = this.mEditText;
                if (c2293351Eiw == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw = null;
                }
                C2293431Ej4 c2293431Ej4LIZ = c2293351Eiw.LIZ();
                if (c2293431Ej4LIZ != null) {
                    c2293431Ej4LIZ.deleteSurroundingText(i2, 0);
                }
            }
            if (callback != null) {
                callback.invoke(0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.inp.lyn9", "sendel4e", "java/lang/Throwable", ProfileManager.VERSION);
            if (callback != null) {
                callback.invoke(1, th);
            }
        }
    }

    @LynxUIMethod
    public final void setValue(ReadableMap readableMap, Callback callback) {
        String text;
        Integer numValueOf;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, "Param is not a map.");
                return;
            }
            return;
        }
        if (readableMap.hasKey("value")) {
            text = readableMap.getString("value");
        } else {
            text = "";
        }
        if (readableMap.hasKey("index")) {
            numValueOf = Integer.valueOf(readableMap.getInt("index"));
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNullExpressionValue(text, "text");
        replaceText(text, numValueOf, callback);
    }

    @LynxUIMethod
    public final void setSelectionRange(ReadableMap readableMap, Callback callback) {
        int i;
        int i2;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, "Param is not a map.");
                return;
            }
            return;
        }
        if (readableMap.hasKey("selectionStart")) {
            i = readableMap.getInt("selectionStart");
        } else {
            i = -1;
        }
        if (readableMap.hasKey("selectionEnd")) {
            i2 = readableMap.getInt("selectionEnd");
        } else {
            i2 = -1;
        }
        C2293351Eiw c2293351Eiw = this.mEditText;
        C2293351Eiw c2293351Eiw2 = null;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw = null;
        }
        if (c2293351Eiw.getText() != null) {
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            Editable text = c2293351Eiw3.getText();
            Intrinsics.checkNotNull(text);
            int length = text.length();
            if (length != -1 && i <= length && i2 <= length && i >= 0 && i2 >= 0) {
                C2293351Eiw c2293351Eiw4 = this.mEditText;
                if (c2293351Eiw4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw2 = c2293351Eiw4;
                }
                c2293351Eiw2.setSelection(i, i2);
                if (callback != null) {
                    callback.invoke(0, "Success.");
                    return;
                }
                return;
            }
        }
        if (callback != null) {
            callback.invoke(4, "Range does not meet expectations.");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onListCellDisAppear(String str, LynxBaseUI lynxBaseUI, boolean z) {
        if (this.mIsFocus) {
            hideSoftInput();
        }
        super.onListCellDisAppear(str, lynxBaseUI, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.text.SpannableStringBuilder replaceSpannableWithRegex(java.lang.CharSequence r8, java.lang.String r9, java.lang.CharSequence r10) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof android.text.Spannable
            r6 = 0
            if (r0 == 0) goto L54
            X.1Eiw r0 = r7.mEditText
            if (r0 != 0) goto Lf
            java.lang.String r0 = "mEditText"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        Lf:
            X.1Ej4 r0 = r0.LIZ()
            if (r0 == 0) goto L54
            r0 = r8
            android.text.Spannable r0 = (android.text.Spannable) r0
            boolean r0 = X.C2293431Ej4.LIZ(r0)
            r5 = 1
            if (r0 != r5) goto L54
        L1f:
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
            r4.<init>()
            java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r9)
            java.lang.String r0 = "compile(regex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.regex.Matcher r3 = r1.matcher(r8)
            java.lang.String r0 = "pattern.matcher(source)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            int r2 = r8.length()
        L3a:
            boolean r0 = r3.find()
            if (r0 == 0) goto L56
            int r0 = r3.start()
            int r1 = r3.end()
            java.lang.CharSequence r0 = r8.subSequence(r6, r0)
            r4.append(r0)
            r4.append(r10)
            r6 = r1
            goto L3a
        L54:
            r5 = 0
            goto L1f
        L56:
            if (r6 >= r2) goto L5f
            java.lang.CharSequence r0 = r8.subSequence(r6, r2)
            r4.append(r0)
        L5f:
            if (r5 == 0) goto L64
            android.view.inputmethod.BaseInputConnection.setComposingSpans(r4)
        L64:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.replaceSpannableWithRegex(java.lang.CharSequence, java.lang.String, java.lang.CharSequence):android.text.SpannableStringBuilder");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r8.getY() > r6.mTouchStartY) goto L29;
     */
    /* renamed from: createView$lambda-4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m504createView$lambda4(com.bytedance.ies.xelement.input.LynxBaseInputView r6, android.view.View r7, android.view.MotionEvent r8) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r4 = r8.getAction()
            r5 = 1
            r2 = 0
            if (r4 == 0) goto L8d
            r3 = 10
            r1 = 0
            if (r4 == r5) goto L71
            r0 = 2
            if (r4 == r0) goto L34
            r0 = 3
            if (r4 != r0) goto L33
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r6.mTouchStartX = r1
            r6.mTouchStartY = r1
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            int r0 = r6.mStartScrollY
            int r1 = r1 - r0
            int r0 = java.lang.Math.abs(r1)
            if (r0 > r3) goto L31
            r5 = 0
        L31:
            r6.mIsScrolled = r5
        L33:
            return r2
        L34:
            X.1Eiw r0 = r6.mEditText
            r4 = 0
            java.lang.String r3 = "mEditText"
            if (r0 != 0) goto L3f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r4
        L3f:
            boolean r0 = r0.canScrollVertically(r5)
            if (r0 != 0) goto L4f
            float r1 = r8.getY()
            float r0 = r6.mTouchStartY
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L67
        L4f:
            X.1Eiw r0 = r6.mEditText
            if (r0 != 0) goto L6f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L56:
            r0 = -1
            boolean r0 = r4.canScrollVertically(r0)
            if (r0 != 0) goto L33
            float r1 = r8.getY()
            float r0 = r6.mTouchStartY
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L33
        L67:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            return r2
        L6f:
            r4 = r0
            goto L56
        L71:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r6.mTouchStartX = r1
            r6.mTouchStartY = r1
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            int r0 = r6.mStartScrollY
            int r1 = r1 - r0
            int r0 = java.lang.Math.abs(r1)
            if (r0 > r3) goto L8a
            r5 = 0
        L8a:
            r6.mIsScrolled = r5
            return r2
        L8d:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
            float r0 = r8.getX()
            r6.mTouchStartX = r0
            float r0 = r8.getY()
            r6.mTouchStartY = r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            r6.mStartScrollY = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.m504createView$lambda4(com.bytedance.ies.xelement.input.LynxBaseInputView, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[PHI: r3
      0x00c8: PHI (r3v1 android.text.style.UnderlineSpan[]) = (r3v0 android.text.style.UnderlineSpan[]), (r3v7 android.text.style.UnderlineSpan[]) binds: [B:11:0x003d, B:19:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void replaceText(java.lang.String r15, java.lang.Integer r16, com.lynx.react.bridge.Callback r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.replaceText(java.lang.String, java.lang.Integer, com.lynx.react.bridge.Callback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: createView$lambda-3$lambda-2, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m503createView$lambda3$lambda2(com.bytedance.ies.xelement.input.LynxBaseInputView r6, X.C2293351Eiw r7, android.view.View r8, boolean r9) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "$this_apply"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.mIsFocus = r9
            r5 = 0
            java.lang.String r4 = "value"
            if (r9 == 0) goto L62
            boolean r0 = r6.mIsBindFocus
            if (r0 == 0) goto L38
            com.lynx.tasm.behavior.LynxContext r0 = r6.getLynxContext()
            com.lynx.tasm.EventEmitter r3 = r0.getEventEmitter()
            com.lynx.tasm.event.LynxDetailEvent r2 = new com.lynx.tasm.event.LynxDetailEvent
            int r1 = r6.getSign()
            java.lang.String r0 = "focus"
            r2.<init>(r1, r0)
            android.text.Editable r0 = r7.getText()
            if (r0 == 0) goto L32
            java.lang.String r5 = r0.toString()
        L32:
            r2.addDetail(r4, r5)
            r3.sendCustomEvent(r2)
        L38:
            com.lynx.tasm.behavior.ui.LynxBaseUI r2 = r6.getParentBaseUI()
            com.lynx.tasm.behavior.LynxContext r0 = r6.getLynxContext()
            r0.EnsureEventDispatcher()
        L43:
            if (r2 == 0) goto L93
            java.lang.String r1 = r2.getTagName()
            java.lang.String r0 = "x-overlay-ng"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8a
            java.lang.String r1 = r2.getTagName()
            java.lang.String r0 = "x-overlay"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8a
            com.lynx.tasm.behavior.ui.LynxBaseUI r2 = r2.getParentBaseUI()
            goto L43
        L62:
            boolean r0 = r6.mIsBindBlur
            if (r0 == 0) goto Lad
            com.lynx.tasm.behavior.LynxContext r0 = r6.getLynxContext()
            com.lynx.tasm.EventEmitter r3 = r0.getEventEmitter()
            com.lynx.tasm.event.LynxDetailEvent r2 = new com.lynx.tasm.event.LynxDetailEvent
            int r1 = r6.getSign()
            java.lang.String r0 = "blur"
            r2.<init>(r1, r0)
            android.text.Editable r0 = r7.getText()
            if (r0 == 0) goto L83
            java.lang.String r5 = r0.toString()
        L83:
            r2.addDetail(r4, r5)
            r3.sendCustomEvent(r2)
            return
        L8a:
            com.lynx.tasm.behavior.TouchEventDispatcher r0 = r2.getTouchEventDispatcher()
            if (r0 == 0) goto L93
            r0.setFocusedUI(r6)
        L93:
            com.lynx.tasm.behavior.LynxContext r0 = r6.getLynxContext()
            com.lynx.tasm.behavior.TouchEventDispatcher r0 = r0.getTouchEventDispatcher()
            if (r0 == 0) goto La0
            r0.setFocusedUI(r6)
        La0:
            com.bytedance.ies.xelement.input.LynxInputScrollHelper r0 = r6.mInputScrollHelper
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Lad
            com.bytedance.ies.xelement.input.LynxInputScrollHelper r0 = r6.mInputScrollHelper
            r0.LJ()
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.input.LynxBaseInputView.m503createView$lambda3$lambda2(com.bytedance.ies.xelement.input.LynxBaseInputView, X.1Eiw, android.view.View, boolean):void");
    }
}
