package com.tt.miniapp.component.nativeview;

/* loaded from: classes4.dex */
public interface InputComponent {
    int getCursor();

    int getRangeToBottom();

    String getType();

    String getValue();

    boolean hasFocus();

    boolean isAdjustPosition();

    boolean isAutoBlur();

    boolean isFixed();

    void setValue(String str);
}
