package com.bytedance.dux.utils;

import X.C2233441CMx;
import X.C2233451CMy;
import X.InterfaceC1743140vLx;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.EditText;
import android.widget.TextView;
import com.bytedance.dux.api.IDuxEmojiService;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmojiLoadCallbackImpl implements InterfaceC1743140vLx {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public final Reference<TextView> LIZIZ;
    public final Reference<InputFilter> LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1743140vLx
    public final void LIZ() {
        InputFilter inputFilter;
        InputFilter[] filters;
        TextView textView = this.LIZIZ.get();
        if (textView != null && textView.isAttachedToWindow()) {
            if (textView instanceof EditText) {
                Editable editableText = textView.getEditableText();
                int selectionStart = Selection.getSelectionStart(editableText);
                int selectionEnd = Selection.getSelectionEnd(editableText);
                IDuxEmojiService iDuxEmojiService = (IDuxEmojiService) this.LIZLLL.getValue();
                if (iDuxEmojiService != null) {
                    iDuxEmojiService.LIZ(textView, editableText);
                }
                Intrinsics.checkNotNull(editableText);
                C2233441CMx.LIZ(editableText, selectionStart, selectionEnd);
                return;
            }
            Reference<InputFilter> reference = this.LIZJ;
            CharSequence charSequenceLIZ = null;
            if (reference != null) {
                inputFilter = reference.get();
            } else {
                inputFilter = null;
            }
            if (this.LIZ) {
                if (inputFilter != null && (filters = textView.getFilters()) != null) {
                    for (InputFilter inputFilter2 : filters) {
                        if (inputFilter2 != inputFilter) {
                        }
                    }
                    return;
                }
                return;
            }
            CharSequence text = textView.getText();
            IDuxEmojiService iDuxEmojiService2 = (IDuxEmojiService) this.LIZLLL.getValue();
            if (iDuxEmojiService2 != null) {
                charSequenceLIZ = iDuxEmojiService2.LIZ(textView, text);
            }
            if (text == charSequenceLIZ) {
                return;
            }
            int selectionStart2 = Selection.getSelectionStart(charSequenceLIZ);
            int selectionEnd2 = Selection.getSelectionEnd(charSequenceLIZ);
            textView.setText(charSequenceLIZ);
            if (!(charSequenceLIZ instanceof Spannable)) {
                return;
            }
            C2233441CMx.LIZ((Spannable) charSequenceLIZ, selectionStart2, selectionEnd2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EmojiLoadCallbackImpl(TextView textView, C2233451CMy c2233451CMy, int i) {
        boolean z;
        c2233451CMy = (i & 2) != 0 ? null : c2233451CMy;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(textView, c2233451CMy, z);
    }

    public EmojiLoadCallbackImpl(TextView textView, InputFilter inputFilter, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(39));
        this.LIZIZ = new WeakReference(textView);
        if (inputFilter != null) {
            this.LIZJ = new WeakReference(inputFilter);
        }
    }
}
