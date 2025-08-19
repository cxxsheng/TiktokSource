package com.lynx.xelement.input;

import X.C1778460wGv;
import X.C1CNS;
import X.C1CTP;
import X.C1CTQ;
import X.C2293481Ej9;
import X.C2293571EjI;
import X.InterfaceC1778470wGw;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.text.style.AbsoluteSizeSpan;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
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
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.FontFamilySpan;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.fontface.FontFaceManager;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.ContextUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.lynx.xelement.input.LynxUIBaseInput;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;

/* loaded from: classes46.dex */
public class LynxUIBaseInput extends LynxUI<C1778460wGv> {
    public static final /* synthetic */ int p = 0;
    public int a;
    public int b;
    public float c;
    public int d;
    public int e;
    public String f;
    public String g;
    public String h;
    public float i;
    public int j;
    public String k;
    public InputFilter.LengthFilter l;

    /* renamed from: m, reason: collision with root package name */
    public final C2293481Ej9 f8287m;
    public int n;
    public boolean o;

    public void LIZ() {
    }

    @LynxProp(defaultFloat = 0.0f, name = "line-height")
    public final void setLineHeight(float f) {
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean isFocusable() {
        return this.mView.isFocusable();
    }

    public final boolean LJFF() {
        Object systemService = getLynxContext().getSystemService("input_method");
        if (systemService != null) {
            return ((InputMethodManager) systemService).showSoftInput(this.mView, 1, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onLayoutUpdated() {
        super.onLayoutUpdated();
        ((TextView) this.mView).setPadding(this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom);
    }

    public final void LIZJ() {
        String string;
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "confirm");
        Editable text = ((AppCompatEditText) this.mView).getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        lynxDetailEvent.addDetail("value", string);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    public final void hideSoftInput() {
        Object systemService = getLynxContext().getSystemService("input_method");
        if (systemService != null) {
            ((InputMethodManager) systemService).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onNodeReady() {
        super.onNodeReady();
        String strValueOf = String.valueOf(((AppCompatEditText) this.mView).getText());
        T mView = this.mView;
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        LJII(C1CNS.LIZ(strValueOf, (EditText) mView, getWidth()).getHeight());
    }

    @LynxProp(name = "input-filter")
    public final void setInputFilter(String str) {
        this.k = str;
    }

    @LynxProp(name = "placeholder")
    public final void setPlaceholder(String str) {
        this.h = str;
    }

    @LynxProp(name = "placeholder-font-family")
    public final void setPlaceholderFontFamily(String str) {
        this.g = str;
    }

    @LynxProp(defaultFloat = Float.MIN_VALUE, name = "placeholder-font-size")
    public final void setPlaceholderTextSize(float f) {
        this.i = f;
    }

    @LynxProp(name = "font-family")
    public void setFontFamily(String str) {
        if (str != null) {
            this.f = str;
        }
    }

    @LynxProp(defaultInt = 0, name = "font-style")
    public void setFontStyle(int i) {
        int i2 = 0;
        if (i != 0 && (i == 1 || i == 2)) {
            i2 = 2;
        }
        this.d = i2;
    }

    @LynxProp(name = "placeholder-font-style")
    public final void setPlaceholderFontStyle(int i) {
        int i2;
        if (i != 0) {
            i2 = 2;
            if (i != 1 && i != 2) {
                i2 = Integer.MIN_VALUE;
            }
        } else {
            i2 = 0;
        }
        this.e = i2;
    }

    @LynxProp(defaultBoolean = false, name = "disabled")
    public final void setDisable(boolean z) {
        ((TextView) this.mView).setEnabled(!z);
        this.mView.setFocusable(!z);
        this.mView.setFocusableInTouchMode(!z);
        this.userInteractionEnabled = !z;
    }

    @LynxProp(defaultInt = 0, name = "font-weight")
    public final void setFontWeight(Integer num) {
        int i;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i = (iIntValue - 1) * 100;
                } else {
                    i = 700;
                }
            } else {
                i = 400;
            }
            this.a = i;
        }
    }

    @LynxProp(defaultBoolean = false, name = "readonly")
    public final void setIsReadOnly(boolean z) {
        this.mView.setFocusable(!z);
        this.mView.setFocusableInTouchMode(!z);
        this.userInteractionEnabled = !z;
    }

    @LynxProp(defaultFloat = 0.0f, name = "letter-spacing")
    public final void setLetterSpacing(float f) {
        if (((TextView) this.mView).getTextSize() != 0.0f) {
            T t2 = this.mView;
            ((TextView) t2).setLetterSpacing(f / ((TextView) t2).getTextSize());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    @LynxProp(defaultInt = 3, name = "direction")
    public void setLynxDirection(int i) {
        this.mLynxDirection = i;
        if (i != 0) {
            if (i != 2) {
                if (i == 3) {
                    this.mView.setTextDirection(3);
                    return;
                }
                return;
            }
            this.mView.setTextDirection(4);
            return;
        }
        this.mView.setTextDirection(5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Ej9] */
    public LynxUIBaseInput(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 400;
        this.b = Integer.MIN_VALUE;
        this.c = -1.0f;
        this.e = Integer.MIN_VALUE;
        this.i = Float.MIN_VALUE;
        this.j = ColorUtils.parse("#3c433c4c");
        this.l = new InputFilter.LengthFilter(UserPublishActiveness.INVALID_VALUE);
        this.f8287m = new InputFilter() { // from class: X.1Ej9
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                String str = this.a.k;
                if (str != null) {
                    StringBuilder sb = new StringBuilder("");
                    for (int i5 = 0; i5 < source.length(); i5++) {
                        char cCharAt = source.charAt(i5);
                        if (new Regex(str).matches(String.valueOf(cCharAt))) {
                            sb.append(cCharAt);
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
                    return string;
                }
                return source;
            }
        };
    }

    @LynxProp(name = "caret-color")
    public final void setCursorColor(String str) {
        Drawable textCursorDrawable;
        if (str != null && Build.VERSION.SDK_INT >= 29 && (textCursorDrawable = ((EditText) this.mView).getTextCursorDrawable()) != null) {
            textCursorDrawable.setTint(ColorUtils.parse(str));
            ((EditText) this.mView).setTextCursorDrawable(textCursorDrawable);
        }
    }

    @LynxProp(defaultInt = ViewCompat.MEASURED_STATE_MASK, name = "color")
    public final void setFontColor(Dynamic color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ReadableType type = color.getType();
        if (type != null) {
            int i = C2293571EjI.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 4) {
                    ((TextView) this.mView).setTextColor(ColorUtils.parse(color.asString()));
                    return;
                }
                return;
            }
            ((TextView) this.mView).setTextColor(color.asInt());
        }
    }

    @LynxProp(defaultBoolean = true, name = "android-fullscreen-mode")
    public final void setKeyBoardFullscreenMode(boolean z) {
        if (!z) {
            T t2 = this.mView;
            ((TextView) t2).setImeOptions(((TextView) t2).getImeOptions() | a.PARSE_IS_REMOVABLE_PREINSTALLED_APK | 268435456);
        } else {
            T t3 = this.mView;
            ((TextView) t3).setImeOptions(((TextView) t3).getImeOptions() & (-33554433) & (-268435457));
        }
    }

    @LynxProp(name = "maxlength")
    public final void setMaxLength(Dynamic dynamic) {
        ReadableType type;
        if (dynamic != null && (type = dynamic.getType()) != null) {
            int i = C2293571EjI.LIZ[type.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    String strAsString = dynamic.asString();
                    Intrinsics.checkNotNullExpressionValue(strAsString, "maxLength.asString()");
                    this.l = new InputFilter.LengthFilter(Integer.parseInt(strAsString));
                    return;
                }
                return;
            }
            this.l = new InputFilter.LengthFilter(dynamic.asInt());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @com.lynx.tasm.behavior.LynxProp(name = "placeholder-color")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPlaceholderColor(com.lynx.react.bridge.Dynamic r3) {
        /*
            r2 = this;
            java.lang.String r0 = "color"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.lynx.react.bridge.ReadableType r0 = r3.getType()
            if (r0 == 0) goto L31
            int[] r1 = X.C2293571EjI.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L2c
            r0 = 2
            if (r1 == r0) goto L27
            r0 = 4
            if (r1 != r0) goto L31
            java.lang.String r0 = r3.asString()
            int r0 = com.lynx.tasm.utils.ColorUtils.parse(r0)
        L24:
            r2.j = r0
            return
        L27:
            int r0 = r3.asInt()
            goto L24
        L2c:
            int r0 = r3.asInt()
            goto L24
        L31:
            java.lang.String r0 = "#3c433c"
            int r0 = com.lynx.tasm.utils.ColorUtils.parse(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.xelement.input.LynxUIBaseInput.setPlaceholderColor(com.lynx.react.bridge.Dynamic):void");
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
        ((C1CTP) this.mView).d = i;
    }

    @LynxProp(defaultInt = 0, name = "text-align")
    public final void setTextAlign(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((TextView) this.mView).setGravity(5);
                    return;
                }
                return;
            }
            ((TextView) this.mView).setGravity(1);
            return;
        }
        ((TextView) this.mView).setGravity(3);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wGv, X.1CTP, android.view.View, android.widget.TextView] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C1778460wGv createView(Context context) {
        DisplayMetrics screenMetrics;
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            screenMetrics = lynxContext.getScreenMetrics();
        } else {
            screenMetrics = null;
        }
        this.mFontSize = UnitUtils.toPxWithDisplayMetrics("14px", 0.0f, 0.0f, 0.0f, 0.0f, screenMetrics);
        Intrinsics.checkNotNull(context);
        final ?? r1 = new C1CTP(context) { // from class: X.0wGv
            public InterfaceC1778470wGw f;
            public float g;
            public int h;

            public final InterfaceC1778470wGw getOnSelectionChangeListener() {
                return this.f;
            }

            public final void setOnSelectionChangeListener(InterfaceC1778470wGw interfaceC1778470wGw) {
                this.f = interfaceC1778470wGw;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(context);
            }

            @Override // X.C1CTP, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                boolean zOnTouchEvent = false;
                if (isFocusable()) {
                    if (motionEvent == null) {
                        zOnTouchEvent = super.onTouchEvent(null);
                    } else {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action != 2) {
                                    if (action == 3) {
                                        getParent().requestDisallowInterceptTouchEvent(false);
                                        this.g = 0.0f;
                                        Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - this.h);
                                    }
                                } else if ((!canScrollVertically(1) && motionEvent.getY() < this.g) || (!canScrollVertically(-1) && motionEvent.getY() > this.g)) {
                                    getParent().requestDisallowInterceptTouchEvent(false);
                                }
                            } else {
                                getParent().requestDisallowInterceptTouchEvent(false);
                                this.g = 0.0f;
                                Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - this.h);
                            }
                        } else {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            motionEvent.getX();
                            this.g = motionEvent.getY();
                            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                        }
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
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

            @Override // android.widget.TextView
            public final void onSelectionChanged(int i, int i2) {
                super.onSelectionChanged(i, i2);
                InterfaceC1778470wGw interfaceC1778470wGw = this.f;
                if (interfaceC1778470wGw != null) {
                    interfaceC1778470wGw.LIZ(i, i2);
                }
            }
        };
        r1.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1Ej1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                String str;
                String string;
                LynxUIBaseInput this$0 = this.a;
                C1778460wGv this_apply = r1;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                if (z && !this$0.o) {
                    this$0.LJFF();
                }
                EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
                int sign = this$0.getSign();
                if (z) {
                    str = "focus";
                } else {
                    str = "blur";
                }
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, str);
                Editable text = this_apply.getText();
                if (text != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                lynxDetailEvent.addDetail("value", string);
                eventEmitter.sendCustomEvent(lynxDetailEvent);
                if (z) {
                    LynxBaseUI parentBaseUI = this$0.getParentBaseUI();
                    this$0.getLynxContext().EnsureEventDispatcher();
                    while (true) {
                        if (parentBaseUI == null) {
                            break;
                        }
                        if (Intrinsics.areEqual(parentBaseUI.getTagName(), "x-overlay-ng")) {
                            TouchEventDispatcher touchEventDispatcher = parentBaseUI.getTouchEventDispatcher();
                            if (touchEventDispatcher != null) {
                                touchEventDispatcher.setFocusedUI(this$0);
                            }
                        } else {
                            parentBaseUI = parentBaseUI.getParentBaseUI();
                        }
                    }
                    TouchEventDispatcher touchEventDispatcher2 = this$0.getLynxContext().getTouchEventDispatcher();
                    if (touchEventDispatcher2 != null) {
                        touchEventDispatcher2.setFocusedUI(this$0);
                    }
                }
            }
        });
        r1.setOnAttachedToWindowListener(new C1CTQ() { // from class: X.1EjF
            @Override // X.C1CTQ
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
        r1.setBackground(null);
        r1.setImeOptions(1);
        r1.addTextChangedListener(new TextWatcher() { // from class: X.1Ej2
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                boolean z;
                this.a.LIZ();
                LynxUIBaseInput lynxUIBaseInput = this.a;
                if (lynxUIBaseInput.mView != 0 && editable != null) {
                    C1778460wGv c1778460wGv = r1;
                    EventEmitter eventEmitter = lynxUIBaseInput.getLynxContext().getEventEmitter();
                    LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxUIBaseInput.getSign(), "input");
                    lynxDetailEvent.addDetail("value", editable.toString());
                    lynxDetailEvent.addDetail("cursorBegin", Integer.valueOf(c1778460wGv.getSelectionStart()));
                    lynxDetailEvent.addDetail("cursorEnd", Integer.valueOf(c1778460wGv.getSelectionEnd()));
                    C1CTP c1ctp = (C1CTP) lynxUIBaseInput.mView;
                    Boolean boolValueOf = null;
                    if (c1ctp != null) {
                        if (!c1ctp.c) {
                            LLog.w("LynxEditText", "InputConnection has not been initialized yet ");
                        } else if (c1ctp.b != null) {
                            int composingSpanStart = BaseInputConnection.getComposingSpanStart(editable);
                            int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(editable);
                            if (composingSpanStart != -1 && composingSpanEnd != -1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        }
                    }
                    lynxDetailEvent.addDetail("composing", boolValueOf);
                    eventEmitter.sendCustomEvent(lynxDetailEvent);
                }
            }
        });
        r1.setOnSelectionChangeListener(new InterfaceC1778470wGw() { // from class: X.1EjB
            @Override // X.InterfaceC1778470wGw
            public final void LIZ(int i, int i2) {
                EventEmitter eventEmitter = this.LIZ.getLynxContext().getEventEmitter();
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZ.getSign(), "selection");
                lynxDetailEvent.addDetail("cursorBegin", Integer.valueOf(i));
                lynxDetailEvent.addDetail("cursorEnd", Integer.valueOf(i2));
                eventEmitter.sendCustomEvent(lynxDetailEvent);
            }
        });
        r1.setHint("");
        return r1;
    }

    public void LJII(int i) {
        CharSequence hint = ((TextView) this.mView).getHint();
        Intrinsics.checkNotNullExpressionValue(hint, "mView.hint");
        T mView = this.mView;
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        Layout layoutLIZ = C1CNS.LIZ(hint, (EditText) mView, getWidth());
        ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
        if (shadowNodeFindShadowNodeBySign != null && (shadowNodeFindShadowNodeBySign instanceof LynxUIBaseInputShadowNode)) {
            LynxUIBaseInputShadowNode lynxUIBaseInputShadowNode = (LynxUIBaseInputShadowNode) shadowNodeFindShadowNodeBySign;
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(layoutLIZ.getHeight(), i);
            if (iCoerceAtLeast != lynxUIBaseInputShadowNode.a) {
                lynxUIBaseInputShadowNode.a = iCoerceAtLeast;
                lynxUIBaseInputShadowNode.markDirty();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @LynxProp(name = "confirm-type")
    public final void setConfirmType(String str) {
        if (str == null) {
            str = "done";
        }
        switch (str.hashCode()) {
            case -906336856:
                if (str.equals("search")) {
                    ((TextView) this.mView).setImeOptions(3);
                    break;
                }
                break;
            case 3304:
                if (str.equals("go")) {
                    ((TextView) this.mView).setImeOptions(2);
                    break;
                }
                break;
            case 3089282:
                if (str.equals("done")) {
                    ((TextView) this.mView).setImeOptions(6);
                    break;
                }
                break;
            case 3377907:
                if (str.equals("next")) {
                    ((TextView) this.mView).setImeOptions(5);
                    break;
                }
                break;
            case 3526536:
                if (str.equals("send")) {
                    ((TextView) this.mView).setImeOptions(4);
                    break;
                }
                break;
        }
    }

    @LynxProp(name = "line-spacing")
    public void setLineSpacing(Dynamic lineSpacing) {
        Intrinsics.checkNotNullParameter(lineSpacing, "lineSpacing");
        if (lineSpacing.getType() == ReadableType.String) {
            this.c = UnitUtils.toPxWithDisplayMetrics(lineSpacing.asString(), 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, getLynxContext().getScreenMetrics());
        } else {
            if (lineSpacing.getType() != ReadableType.Number && lineSpacing.getType() != ReadableType.Int) {
                return;
            }
            this.c = PixelUtils.dipToPx(lineSpacing.asDouble());
        }
    }

    @LynxProp(name = "placeholder-font-weight")
    public final void setPlaceholderTextWeight(Dynamic dynamic) {
        int i = Integer.MIN_VALUE;
        if (dynamic == null) {
            this.b = Integer.MIN_VALUE;
            return;
        }
        ReadableType type = dynamic.getType();
        if (type != null) {
            int i2 = C2293571EjI.LIZ[type.ordinal()];
            int iAsInt = 700;
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                if (i2 == 4) {
                    if (dynamic.asString().equals("bold")) {
                        i = 700;
                    } else if (dynamic.asString().equals(LiveAudienceAvatarConfig.DEFAULT)) {
                        i = 400;
                    }
                    this.b = i;
                    return;
                }
            } else {
                int iAsInt2 = dynamic.asInt();
                if (iAsInt2 != 0) {
                    if (iAsInt2 != 1) {
                        iAsInt = (dynamic.asInt() - 1) * 100;
                    }
                } else {
                    iAsInt = 400;
                }
                this.b = iAsInt;
                return;
            }
        }
        this.b = Integer.MIN_VALUE;
    }

    @LynxProp(defaultBoolean = true, name = "show-soft-input-on-focus")
    public final void setShowSoftInputOnFocus(boolean z) {
        Activity activity = ContextUtils.getActivity(getLynxContext());
        if (activity != null) {
            if (!z) {
                this.o = true;
                this.n = activity.getWindow().getAttributes().softInputMode & 15;
                activity.getWindow().setSoftInputMode((activity.getWindow().getAttributes().softInputMode ^ 15) | 3);
                ((TextView) this.mView).setShowSoftInputOnFocus(false);
                return;
            }
            this.o = false;
            activity.getWindow().setSoftInputMode((activity.getWindow().getAttributes().softInputMode ^ 15) | this.n);
            ((TextView) this.mView).setShowSoftInputOnFocus(true);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @LynxProp(name = "type")
    public final void setInputType(String str) {
        String str2;
        if (str == null) {
            str2 = "text";
        } else {
            str2 = str;
        }
        switch (str2.hashCode()) {
            case -1034364087:
                if (str2.equals("number")) {
                    ((TextView) this.mView).setInputType(2);
                    break;
                }
                break;
            case 114715:
                if (str2.equals("tel")) {
                    ((TextView) this.mView).setInputType(3);
                    break;
                }
                break;
            case 3556653:
                if (str2.equals("text")) {
                    ((TextView) this.mView).setInputType(1);
                    break;
                }
                break;
            case 95582509:
                if (str2.equals("digit")) {
                    ((TextView) this.mView).setInputType(8194);
                    break;
                }
                break;
            case 96619420:
                if (str2.equals("email")) {
                    ((TextView) this.mView).setInputType(32);
                    break;
                }
                break;
            case 1216985755:
                if (str2.equals("password")) {
                    ((TextView) this.mView).setInputType(128);
                    break;
                }
                break;
        }
        int selectionStart = ((TextView) this.mView).getSelectionStart();
        if (!Intrinsics.areEqual(str, "password")) {
            ((TextView) this.mView).setTransformationMethod(SingleLineTransformationMethod.getInstance());
        } else {
            ((TextView) this.mView).setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        ((EditText) this.mView).setSelection(selectionStart);
        T t2 = this.mView;
        ((TextView) t2).setInputType(((TextView) t2).getInputType() | 524288);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        Typeface typefaceCreate;
        Typeface typeface;
        boolean z;
        super.afterPropsUpdated(stylesDiffMap);
        if (this.f != null) {
            typefaceCreate = TypefaceCache.getTypeface(getLynxContext(), this.f, this.d);
        } else {
            typefaceCreate = null;
        }
        String str = "";
        if (typefaceCreate == null) {
            FontFaceManager fontFaceManager = FontFaceManager.getInstance();
            LynxContext lynxContext = getLynxContext();
            String str2 = this.f;
            if (str2 == null) {
                str2 = "";
            }
            typefaceCreate = fontFaceManager.getTypeface(lynxContext, str2, this.d, null);
            if (typefaceCreate == null) {
                typefaceCreate = Typeface.create(((TextView) this.mView).getTypeface(), this.d);
            }
        }
        int i = Build.VERSION.SDK_INT;
        boolean z2 = true;
        if (i >= 29 && typefaceCreate != null) {
            int weight = typefaceCreate.getWeight();
            int i2 = this.a;
            if (weight != i2) {
                if (this.d == 2) {
                    z = true;
                } else {
                    z = false;
                }
                typefaceCreate = Typeface.create(typefaceCreate, i2, z);
            }
        }
        ((TextView) this.mView).setTypeface(typefaceCreate);
        ((TextView) this.mView).setTextSize(0, this.mFontSize);
        if (this.h == null) {
            ((TextView) this.mView).setHint("");
        } else {
            int i3 = this.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = this.a;
            }
            int i4 = this.e;
            if (i4 == Integer.MIN_VALUE) {
                i4 = this.d;
            }
            String str3 = this.g;
            if (str3 == null) {
                str3 = this.f;
            }
            float f = this.i;
            if (f == Float.MIN_VALUE) {
                f = this.mFontSize;
            }
            if (str3 == null || (typeface = TypefaceCache.getTypeface(getLynxContext(), str3, i4)) == null) {
                FontFaceManager fontFaceManager2 = FontFaceManager.getInstance();
                LynxContext lynxContext2 = getLynxContext();
                if (str3 != null) {
                    str = str3;
                }
                typeface = fontFaceManager2.getTypeface(lynxContext2, str, i4, null);
                if (typeface == null) {
                    typeface = Typeface.create(((TextView) this.mView).getTypeface(), i4);
                }
            }
            if (i >= 29 && typeface != null && typeface.getWeight() != i3) {
                if (i4 != 2) {
                    z2 = false;
                }
                typeface = Typeface.create(typeface, i3, z2);
            }
            SpannableString spannableString = new SpannableString(this.h);
            int length = spannableString.length();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) f, false), 0, length, 33);
            if (typeface != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new FontFamilySpan(typeface), 0, length, 33);
            }
            ((TextView) this.mView).setHint(spannableString);
            ((TextView) this.mView).setHintTextColor(this.j);
        }
        if (i >= 28 && !Float.valueOf(this.c).equals(Float.valueOf(-1.0f))) {
            int fontMetricsInt = ((TextView) this.mView).getPaint().getFontMetricsInt(null);
            ((EditText) this.mView).setLineHeight(Math.max(fontMetricsInt, ((int) this.c) + fontMetricsInt));
        }
    }

    @LynxUIMethod
    public final void blur(ReadableMap readableMap, Callback callback) {
        this.mView.clearFocus();
        if (!this.o) {
            hideSoftInput();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final void onFocusChanged(boolean z, boolean z2) {
        if (!z2) {
            if (z) {
                this.mView.requestFocus();
                if (!this.o) {
                    LJFF();
                    return;
                }
                return;
            }
            this.mView.clearFocus();
            hideSoftInput();
        }
    }

    @LynxUIMethod
    public final void focus(ReadableMap readableMap, Callback callback) {
        if (this.mView.requestFocus()) {
            if (this.o) {
                hideSoftInput();
                return;
            }
            if (LJFF()) {
                if (callback == null) {
                    return;
                }
                callback.invoke(0);
                return;
            } else {
                if (callback == null) {
                    return;
                }
                callback.invoke(1, "fail to show keyboard");
                return;
            }
        }
        if (callback == null) {
            return;
        }
        callback.invoke(1, "fail to focus");
    }

    @LynxUIMethod
    public final void getValue(ReadableMap readableMap, Callback callback) {
        boolean z;
        Editable text = ((AppCompatEditText) this.mView).getText();
        if (text != null) {
            C1CTP c1ctp = (C1CTP) this.mView;
            if (!c1ctp.c) {
                LLog.w("LynxEditText", "InputConnection has not been initialized yet ");
            } else if (c1ctp.b != null) {
                int composingSpanStart = BaseInputConnection.getComposingSpanStart(text);
                int composingSpanEnd = BaseInputConnection.getComposingSpanEnd(text);
                if (composingSpanStart != -1 && composingSpanEnd != -1) {
                    z = true;
                }
            }
            z = false;
        } else {
            z = false;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        CharSequence text2 = ((AppCompatEditText) this.mView).getText();
        if (text2 == null) {
            text2 = "";
        }
        javaOnlyMap.put("value", text2);
        javaOnlyMap.put("cursorBegin", Integer.valueOf(((TextView) this.mView).getSelectionStart()));
        javaOnlyMap.put("cursorEnd", Integer.valueOf(((TextView) this.mView).getSelectionStart()));
        javaOnlyMap.put("composing", Boolean.valueOf(z));
        if (callback != null) {
            callback.invoke(0);
        }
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
        if (((AppCompatEditText) this.mView).getText() != null) {
            Editable text = ((AppCompatEditText) this.mView).getText();
            Intrinsics.checkNotNull(text);
            int length = text.length();
            if (length != -1 && i <= length && i2 <= length && i >= 0 && i2 >= 0) {
                ((EditText) this.mView).setSelection(i, i2);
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

    @LynxUIMethod
    public final void setValue(ReadableMap readableMap, Callback callback) {
        String string;
        int i;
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
        if (readableMap.hasKey("cursor")) {
            i = readableMap.getInt("cursor");
        } else {
            i = -1;
        }
        if (((AppCompatEditText) this.mView).getText() == null) {
            ((TextView) this.mView).setText(string);
        } else {
            Editable text = ((AppCompatEditText) this.mView).getText();
            Intrinsics.checkNotNull(text);
            Editable text2 = ((AppCompatEditText) this.mView).getText();
            Intrinsics.checkNotNull(text2);
            text.replace(0, text2.length(), string);
        }
        if (i != -1) {
            ((EditText) this.mView).setSelection(i);
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }
}
