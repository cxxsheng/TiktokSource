package com.ss.android.ugc.aweme.im.sdk.chat;

import X.C1740710vI2;
import android.text.InputFilter;
import android.text.Spanned;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes24.dex */
public class ToastLengthFilter implements InputFilter {
    public final int a;

    public ToastLengthFilter(int i) {
        this.a = i;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length = this.a - (spanned.length() - (i4 - i3));
        if (length <= 0) {
            UIUtils.displayToast(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11442a));
            return "";
        }
        if (length >= i2 - i) {
            return null;
        }
        int i5 = length + i;
        if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
            UIUtils.displayToast(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11442a));
            return "";
        }
        return charSequence.subSequence(i, i5);
    }
}
