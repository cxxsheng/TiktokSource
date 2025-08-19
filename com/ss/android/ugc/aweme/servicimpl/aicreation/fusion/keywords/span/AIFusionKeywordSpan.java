package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span;

import X.C2248641Ct1;
import X.C419680GQx;
import X.C421410GXo;
import X.InterfaceC421460GXt;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS179S1100000_2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes2.dex */
public final class AIFusionKeywordSpan extends CharacterStyle implements InterfaceC421460GXt {
    public final C419680GQx a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIFusionKeywordSpan:%s", this.a);
    }

    public AIFusionKeywordSpan(C419680GQx keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.a = keyword;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        C2248641Ct1.LIZIZ(new ALambdaS840S0100000_9(textPaint, 126));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIFusionKeywordSpan)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AIFusionKeywordSpan) obj).a}, new Object[]{this.a});
    }

    @Override // X.InterfaceC421460GXt
    public final boolean LIZ(Spannable text) {
        Intrinsics.checkNotNullParameter(text, "text");
        final int spanStart = text.getSpanStart(this);
        final int spanEnd = text.getSpanEnd(this);
        C421410GXo.LIZLLL(new Function0<String>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.AIFusionKeywordSpan$isDirty$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkSpan ");
                sb.append(this.this$0.a.LIZ);
                sb.append(' ');
                sb.append(spanStart);
                sb.append(' ');
                sb.append(spanEnd);
                return StringBuilderCache.release(sb);
            }
        }, false);
        if (spanStart >= 0 && spanEnd >= 0) {
            String string = text.subSequence(spanStart, spanEnd).toString();
            if (!Intrinsics.areEqual(string, this.a.LIZ)) {
                C421410GXo.LIZLLL(new ALambdaS105S1000000_7(string, 95), false);
                return true;
            }
            Character orNull = StringsKt___StringsKt.getOrNull(text, spanStart - 1);
            C421410GXo.LIZLLL(new ALambdaS179S1100000_2(string, orNull, 1), false);
            if (orNull != null && !C421410GXo.LIZIZ(orNull.charValue())) {
                return true;
            }
            Character orNull2 = StringsKt___StringsKt.getOrNull(text, spanEnd);
            C421410GXo.LIZLLL(new ALambdaS179S1100000_2(string, orNull2, 2), false);
            if (orNull2 != null && !C421410GXo.LIZIZ(orNull2.charValue())) {
                return true;
            }
        }
        return false;
    }
}
