package com.ss.android.ugc.gamora.editor.image.bean;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class ImageEditingRootState implements State {
    public boolean isFromTabChooseTab;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isFromTabChooseTab)};
    }

    public final ImageEditingRootState copy(boolean z) {
        return new ImageEditingRootState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageEditingRootState) {
            return CheckNpe.checkEqual(((ImageEditingRootState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageEditingRootState:%s", getObjects());
    }

    public final boolean isFromTabChooseTab() {
        return this.isFromTabChooseTab;
    }

    public ImageEditingRootState() {
        this(false);
    }

    public final void setFromTabChooseTab(boolean z) {
        this.isFromTabChooseTab = z;
    }

    public ImageEditingRootState(boolean z) {
        this.isFromTabChooseTab = z;
    }
}
