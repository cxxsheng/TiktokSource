package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class PreviewSmartBtnState implements State {
    public final boolean enable;
    public final boolean shouldShowSmartVideoBtn;
    public final boolean show;
    public final boolean showNote;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), Boolean.valueOf(this.enable), Boolean.valueOf(this.shouldShowSmartVideoBtn), Boolean.valueOf(this.showNote)};
    }

    public final PreviewSmartBtnState copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new PreviewSmartBtnState(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreviewSmartBtnState) {
            return CheckNpe.checkEqual(((PreviewSmartBtnState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreviewSmartBtnState:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getShouldShowSmartVideoBtn() {
        return this.shouldShowSmartVideoBtn;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final boolean getShowNote() {
        return this.showNote;
    }

    public PreviewSmartBtnState() {
        this(false, false, false, false);
    }

    public PreviewSmartBtnState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.show = z;
        this.enable = z2;
        this.shouldShowSmartVideoBtn = z3;
        this.showNote = z4;
    }
}
