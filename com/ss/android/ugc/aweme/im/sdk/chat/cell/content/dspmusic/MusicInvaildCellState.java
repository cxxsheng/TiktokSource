package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class MusicInvaildCellState extends C05I4 {
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show)};
    }

    public final MusicInvaildCellState copy(boolean z) {
        return new MusicInvaildCellState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicInvaildCellState) {
            return CheckNpe.checkEqual(((MusicInvaildCellState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicInvaildCellState:%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public MusicInvaildCellState() {
        this(false);
    }

    public MusicInvaildCellState(boolean z) {
        this.show = z;
    }
}
