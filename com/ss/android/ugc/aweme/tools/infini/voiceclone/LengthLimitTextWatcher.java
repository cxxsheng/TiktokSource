package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C765500Tth;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS179S1100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class LengthLimitTextWatcher implements TextWatcher {
    public final EditText a;
    public final int b;
    public final String c;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public LengthLimitTextWatcher(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.a = editText;
        this.b = 5;
        this.c = "字数超出限制";
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (editable != null && StringsKt__StringsKt.trim(editable).length() == 0) {
            this.a.getText().clear();
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Editable text = this.a.getText();
        if (text.length() > this.b) {
            if (this.c.length() > 0) {
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), this.c);
            }
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = (String) IMExtKt.LJIJJLI(new ALambdaS179S1100000_2(this, text.toString(), 3), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
            if (strSubstring == null) {
                strSubstring = text.toString().substring(0, this.b);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            this.a.setText(strSubstring);
            Editable text2 = this.a.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }
}
