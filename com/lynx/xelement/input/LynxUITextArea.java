package com.lynx.xelement.input;

import X.C1778460wGv;
import X.C1CNS;
import X.C2293421Ej3;
import X.C2293551EjG;
import android.content.Context;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.xelement.input.LynxUITextArea;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxUITextArea extends LynxUIBaseInput {
    public static final /* synthetic */ int u = 0;
    public int q;
    public boolean r;
    public C2293421Ej3 s;

    /* renamed from: t, reason: collision with root package name */
    public final C2293551EjG f8288t;

    public final boolean LJIIJJI() {
        int imeOptions = ((TextView) this.mView).getImeOptions() & 255;
        if (imeOptions != 2 && imeOptions != 3 && imeOptions != 4 && imeOptions != 5 && imeOptions != 6) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput
    public final void LIZ() {
        String strValueOf = String.valueOf(((AppCompatEditText) this.mView).getText());
        T mView = this.mView;
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        Layout layoutLIZ = C1CNS.LIZ(strValueOf, (EditText) mView, getWidth());
        if (layoutLIZ.getHeight() != this.q && !this.r) {
            LJII(layoutLIZ.getHeight());
            this.q = layoutLIZ.getHeight();
            EventEmitter eventEmitter = getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "line");
            lynxDetailEvent.addDetail("line", Integer.valueOf(layoutLIZ.getLineCount()));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput, com.lynx.tasm.behavior.ui.LynxUI
    public final /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Ej3] */
    @LynxProp(defaultInt = 0, name = "maxlines")
    public final void setMaxLines(final int i) {
        ((TextView) this.mView).setMaxLines(i);
        this.s = new InputFilter() { // from class: X.1Ej3
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i2, int i3, Spanned dest, int i4, int i5) {
                boolean z;
                LynxUITextArea this$0 = this.a;
                int i6 = i;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullExpressionValue(source, "source");
                Intrinsics.checkNotNullExpressionValue(dest, "dest");
                this$0.getClass();
                if (i6 != Integer.MAX_VALUE) {
                    CharSequence charSequenceSubSequence = new SpannableStringBuilder(source).subSequence(i2, i3);
                    Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "SpannableStringBuilder(s…).subSequence(start, end)");
                    int i7 = i3;
                    while (i2 < i7) {
                        int i8 = (i2 + i7) / 2;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dest);
                        int i9 = i8 + 1;
                        spannableStringBuilder.replace(i4, i5, charSequenceSubSequence.subSequence(0, i9));
                        T mView = this$0.mView;
                        Intrinsics.checkNotNullExpressionValue(mView, "mView");
                        if (C1CNS.LIZ(spannableStringBuilder, (EditText) mView, this$0.getWidth()).getLineCount() <= i6) {
                            i2 = i9;
                        } else {
                            i7 = i8;
                        }
                    }
                    if (i7 < i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this$0.r = z;
                    return source.subSequence(0, i7);
                }
                return source;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EjG] */
    public LynxUITextArea(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = -1;
        this.f8288t = new InputFilter() { // from class: X.1EjG
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                LynxUITextArea this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.LJIIJJI() && Intrinsics.areEqual(charSequence.toString(), "\n")) {
                    return "";
                }
                return null;
            }
        };
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput
    /* renamed from: LIZIZ */
    public final C1778460wGv createView(Context context) {
        C1778460wGv c1778460wGvCreateView = super.createView(context);
        c1778460wGvCreateView.setHorizontallyScrolling(false);
        c1778460wGvCreateView.setSingleLine(false);
        c1778460wGvCreateView.setGravity(48);
        c1778460wGvCreateView.setPadding(0, 0, 0, 0);
        c1778460wGvCreateView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1EjD
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                LynxUITextArea this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.LJIIJJI()) {
                    this$0.LIZJ();
                    this$0.blur(null, null);
                    return false;
                }
                return false;
            }
        });
        return c1778460wGvCreateView;
    }

    @Override // com.lynx.xelement.input.LynxUIBaseInput, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        C2293421Ej3 c2293421Ej3 = this.s;
        if (c2293421Ej3 != null) {
            ((TextView) this.mView).setFilters(new InputFilter[]{this.f8288t, this.l, c2293421Ej3, this.f8287m});
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ((TextView) this.mView).setFilters(new InputFilter[]{this.f8288t, this.l, this.f8287m});
    }
}
