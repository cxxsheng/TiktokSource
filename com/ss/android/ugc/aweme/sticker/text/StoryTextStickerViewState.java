package com.ss.android.ugc.aweme.sticker.text;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class StoryTextStickerViewState implements State {
    public final boolean inTimeEditView;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.inTimeEditView)};
    }

    public final StoryTextStickerViewState copy(boolean z) {
        return new StoryTextStickerViewState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StoryTextStickerViewState) {
            return CheckNpe.checkEqual(((StoryTextStickerViewState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StoryTextStickerViewState:%s", getObjects());
    }

    public final boolean getInTimeEditView() {
        return this.inTimeEditView;
    }

    public StoryTextStickerViewState() {
        this(false);
    }

    public StoryTextStickerViewState(boolean z) {
        this.inTimeEditView = z;
    }
}
