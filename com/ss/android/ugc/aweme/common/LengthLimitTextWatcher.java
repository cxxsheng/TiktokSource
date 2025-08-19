package com.ss.android.ugc.aweme.common;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS214S1100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class LengthLimitTextWatcher implements TextWatcher {
    public final EditText a;
    public final int b;
    public final String c;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public LengthLimitTextWatcher(int i, EditText editText, String toastText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        this.a = editText;
        this.b = i;
        this.c = toastText;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Editable text = this.a.getText();
        if (text.length() > this.b) {
            if (this.c.length() > 0) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), this.c);
            }
            int selectionEnd = Selection.getSelectionEnd(text);
            this.a.setText((String) IMExtKt.LJIJJLI(new ALambdaS214S1100000_38(this, text.toString(), 2), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            }));
            Editable text2 = this.a.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }
}
