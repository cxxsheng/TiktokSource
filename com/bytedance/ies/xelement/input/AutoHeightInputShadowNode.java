package com.bytedance.ies.xelement.input;

import X.C1559460qZh;
import X.C1CNT;
import X.C2293351Eiw;
import android.text.Editable;
import android.util.DisplayMetrics;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AutoHeightInputShadowNode extends TextShadowNode {
    public int a;
    public int b;
    public float c = Float.MAX_VALUE;
    public float d = Float.MAX_VALUE;
    public float e = Float.MAX_VALUE;
    public C2293351Eiw f;

    public final boolean LIZIZ() {
        C2293351Eiw c2293351Eiw = this.f;
        if (c2293351Eiw != null) {
            Intrinsics.checkNotNull(c2293351Eiw);
            if (c2293351Eiw.getMaxHeight() >= 0) {
                C2293351Eiw c2293351Eiw2 = this.f;
                Intrinsics.checkNotNull(c2293351Eiw2);
                if (c2293351Eiw2.getMinHeight() >= 0) {
                    int iMin = Math.min(Math.max(this.b, this.a), (int) this.c);
                    C2293351Eiw c2293351Eiw3 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw3);
                    if (c2293351Eiw3.getHeight() != iMin) {
                        markDirty();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void LIZ() {
        C2293351Eiw c2293351Eiw = this.f;
        if (c2293351Eiw != null) {
            Intrinsics.checkNotNull(c2293351Eiw);
            if (c2293351Eiw.getMaxHeight() >= 0) {
                C2293351Eiw c2293351Eiw2 = this.f;
                Intrinsics.checkNotNull(c2293351Eiw2);
                if (c2293351Eiw2.getMinHeight() >= 0) {
                    C2293351Eiw c2293351Eiw3 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw3);
                    if (c2293351Eiw3.getHint() == null) {
                        return;
                    }
                    C2293351Eiw c2293351Eiw4 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw4);
                    CharSequence hint = c2293351Eiw4.getHint();
                    Intrinsics.checkNotNullExpressionValue(hint, "mEditText!!.hint");
                    C2293351Eiw c2293351Eiw5 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw5);
                    this.a = C1CNT.LIZ(hint, c2293351Eiw5, (int) this.e).getHeight();
                    C2293351Eiw c2293351Eiw6 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw6);
                    int minHeight = c2293351Eiw6.getMinHeight();
                    C2293351Eiw c2293351Eiw7 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw7);
                    int maxHeight = c2293351Eiw7.getMaxHeight();
                    int iMax = Math.max(this.a, minHeight);
                    this.a = iMax;
                    this.a = Math.min(iMax, maxHeight);
                }
            }
        }
    }

    public final void LIZJ() {
        C2293351Eiw c2293351Eiw = this.f;
        if (c2293351Eiw != null) {
            Intrinsics.checkNotNull(c2293351Eiw);
            if (c2293351Eiw.getMaxHeight() >= 0) {
                C2293351Eiw c2293351Eiw2 = this.f;
                Intrinsics.checkNotNull(c2293351Eiw2);
                if (c2293351Eiw2.getMinHeight() >= 0) {
                    C2293351Eiw c2293351Eiw3 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw3);
                    if (c2293351Eiw3.getEditableText() == null) {
                        return;
                    }
                    C2293351Eiw c2293351Eiw4 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw4);
                    Editable editableText = c2293351Eiw4.getEditableText();
                    Intrinsics.checkNotNullExpressionValue(editableText, "mEditText!!.editableText");
                    C2293351Eiw c2293351Eiw5 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw5);
                    this.b = C1CNT.LIZ(editableText, c2293351Eiw5, (int) this.e).getHeight();
                    C2293351Eiw c2293351Eiw6 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw6);
                    int minHeight = c2293351Eiw6.getMinHeight();
                    C2293351Eiw c2293351Eiw7 = this.f;
                    Intrinsics.checkNotNull(c2293351Eiw7);
                    int maxHeight = c2293351Eiw7.getMaxHeight();
                    int iMax = Math.max(this.b, minHeight);
                    this.b = iMax;
                    this.b = Math.min(iMax, maxHeight);
                }
            }
        }
    }

    @LynxProp(name = "font-size")
    public final void setFontTextSize(Dynamic dynamic) {
        DisplayMetrics screenMetrics = null;
        if (dynamic == null) {
            LynxContext lynxContext = this.mContext;
            if (lynxContext != null) {
                screenMetrics = lynxContext.getScreenMetrics();
            }
            setFontSize(UnitUtils.toPxWithDisplayMetrics("14px", 0.0f, 0.0f, 0.0f, 0.0f, screenMetrics));
            return;
        }
        ReadableType type = dynamic.getType();
        if (type != null) {
            int i = C1559460qZh.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    String strAsString = dynamic.asString();
                    LynxContext lynxContext2 = this.mContext;
                    if (lynxContext2 != null) {
                        screenMetrics = lynxContext2.getScreenMetrics();
                    }
                    setFontSize(UnitUtils.toPxWithDisplayMetrics(strAsString, 0.0f, 0.0f, 0.0f, 0.0f, screenMetrics));
                    return;
                }
                return;
            }
            setFontSize((float) dynamic.asDouble());
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public final long measure(LayoutNode node, float f, MeasureMode widthMode, float f2, MeasureMode heightMode) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(widthMode, "widthMode");
        Intrinsics.checkNotNullParameter(heightMode, "heightMode");
        this.d = f2;
        this.e = f;
        MeasureMode measureMode = MeasureMode.EXACTLY;
        if (heightMode == measureMode && widthMode == measureMode) {
            this.c = Float.MAX_VALUE;
            return MeasureOutput.make(f, f2);
        }
        LIZJ();
        LIZ();
        float fMax = Math.max(this.b, this.a);
        this.d = fMax;
        if (heightMode == MeasureMode.UNDEFINED) {
            this.c = Float.MAX_VALUE;
        } else if (heightMode == MeasureMode.AT_MOST) {
            this.c = f2;
            this.d = Math.min(fMax, f2);
        }
        return MeasureOutput.make(f, this.d);
    }
}
