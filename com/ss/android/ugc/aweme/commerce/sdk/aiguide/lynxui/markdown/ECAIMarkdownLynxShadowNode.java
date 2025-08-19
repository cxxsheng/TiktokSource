package com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown;

import X.C1577590r2w;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.GlobalProxyLancet;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.noties.markwon.Markwon;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECAIMarkdownLynxShadowNode extends TextShadowNode {
    public Integer a;
    public Integer b;
    public String c;
    public Float d;
    public final TextPaint e = new TextPaint();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 130));

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public final boolean isVirtual() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode, com.lynx.tasm.behavior.shadow.ShadowNode
    public final Object getExtraBundle() {
        return new C1577590r2w(this.e, this.c);
    }

    public final void LIZ() {
        Float f;
        String str = this.c;
        if (str != null && (f = this.d) != null) {
            float fFloatValue = f.floatValue();
            Spanned spannedLJ = ((Markwon) this.f.getValue()).LJ(str);
            Intrinsics.checkNotNullExpressionValue(spannedLJ, "toMarkdown(...)");
            StaticLayout staticLayout = new StaticLayout(spannedLJ, this.e, (int) fFloatValue, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            this.a = Integer.valueOf(staticLayout.getWidth());
            this.b = Integer.valueOf(staticLayout.getHeight());
            markDirty();
        }
    }

    @LynxProp(name = MiPushMessage.KEY_CONTENT)
    public final void setContent(String str) {
        if (str != null && !Intrinsics.areEqual(str, this.c)) {
            this.c = str;
            LIZ();
        }
    }

    @LynxProp(name = "font-color")
    public final void setFontColor(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        if (str != null && iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor != this.e.getColor()) {
            this.e.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            LIZ();
        }
    }

    @LynxProp(name = "font-size")
    public final void setFontSize(Integer num) {
        if (num != null && num.intValue() != this.e.getTextSize()) {
            this.e.setTextSize(num.intValue());
            LIZ();
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public final long measure(LayoutNode layoutNode, float f, MeasureMode measureMode, float f2, MeasureMode measureMode2) {
        if (this.d == null) {
            this.d = Float.valueOf(f);
            LIZ();
        }
        this.d = Float.valueOf(f);
        Integer num = this.a;
        Integer num2 = this.b;
        if (num != null && num2 != null) {
            return MeasureOutput.make(num.intValue(), num2.intValue());
        }
        return super.measure(layoutNode, f, measureMode, f2, measureMode2);
    }
}
