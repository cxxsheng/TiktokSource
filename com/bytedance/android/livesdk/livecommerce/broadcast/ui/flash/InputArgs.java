package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash;

import X.C15Z0;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class InputArgs implements Serializable {
    public final String autoGenTitle;
    public final String content;
    public final String hint;
    public int inputLimitHigher;
    public int inputLimitLower;
    public final C15Z0 inputToastHigher;
    public final C15Z0 inputToastLower;
    public int inputType;
    public final String label;

    public final String getAutoGenTitle() {
        return this.autoGenTitle;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getHint() {
        return this.hint;
    }

    public final int getInputLimitHigher() {
        return this.inputLimitHigher;
    }

    public final int getInputLimitLower() {
        return this.inputLimitLower;
    }

    public final C15Z0 getInputToastHigher() {
        return this.inputToastHigher;
    }

    public final C15Z0 getInputToastLower() {
        return this.inputToastLower;
    }

    public final int getInputType() {
        return this.inputType;
    }

    public final String getLabel() {
        return this.label;
    }

    public InputArgs() {
        this(null, null, null, 2, null, 20, Integer.MIN_VALUE, null, null);
    }

    public final void setInputLimitHigher(int i) {
        this.inputLimitHigher = i;
    }

    public final void setInputLimitLower(int i) {
        this.inputLimitLower = i;
    }

    public final void setInputType(int i) {
        this.inputType = i;
    }

    public InputArgs(String str, String str2, String str3, int i, String str4, int i2, int i3, C15Z0 c15z0, C15Z0 c15z02) {
        this.hint = str;
        this.content = str2;
        this.autoGenTitle = str3;
        this.inputType = i;
        this.label = str4;
        this.inputLimitHigher = i2;
        this.inputLimitLower = i3;
        this.inputToastHigher = c15z0;
        this.inputToastLower = c15z02;
        if (i2 <= 0) {
            this.inputLimitHigher = 20;
        }
        if (i3 < 0) {
            int i4 = 1;
            if (i != 0 && i != 1) {
                i4 = 0;
            }
            this.inputLimitLower = i4;
        }
    }
}
