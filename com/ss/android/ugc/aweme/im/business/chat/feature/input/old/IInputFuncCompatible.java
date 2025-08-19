package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.InterfaceC1717710ugw;
import android.text.Editable;
import android.widget.EditText;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface IInputFuncCompatible extends ExposeApi {
    void addInputText(String str);

    void addTextChangeListener(InterfaceC1717710ugw interfaceC1717710ugw);

    Editable getEditText();

    int getEditTextLength();

    EditText getEditTextView();

    boolean isSendClear();
}
