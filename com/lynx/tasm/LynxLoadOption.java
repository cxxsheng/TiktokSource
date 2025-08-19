package com.lynx.tasm;

/* loaded from: classes26.dex */
public enum LynxLoadOption {
    DUMP_ELEMENT(2),
    RECYCLE_TEMPLATE_BUNDLE(4),
    PROCESS_LAYOUT_WITHOUT_UI_FLUSH(8);

    public int mId;

    public int id() {
        return this.mId;
    }

    LynxLoadOption(int i) {
        this.mId = i;
    }
}
