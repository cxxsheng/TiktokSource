package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;

/* loaded from: classes11.dex */
public final class InteractTextMobData {
    public boolean isAutoAdd;
    public List<? extends TextExtraStruct> textExtraList;

    public final List<TextExtraStruct> getTextExtraList() {
        return this.textExtraList;
    }

    public final boolean isAutoAdd() {
        return this.isAutoAdd;
    }

    public InteractTextMobData() {
        this(null, false);
    }

    public final void setAutoAdd(boolean z) {
        this.isAutoAdd = z;
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list) {
        this.textExtraList = list;
    }

    public InteractTextMobData(List<? extends TextExtraStruct> list, boolean z) {
        this.textExtraList = list;
        this.isAutoAdd = z;
    }
}
