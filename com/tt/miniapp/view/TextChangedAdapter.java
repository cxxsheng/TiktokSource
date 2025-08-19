package com.tt.miniapp.view;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes48.dex */
public class TextChangedAdapter implements TextWatcher {
    public boolean textChanged = true;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        if (i == 0 && i2 == 0 && i3 == 0) {
            z = false;
        } else {
            z = true;
        }
        this.textChanged = z;
    }
}
