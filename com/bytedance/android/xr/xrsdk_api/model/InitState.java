package com.bytedance.android.xr.xrsdk_api.model;

import X.C967840bBT;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class InitState {
    public static final C967840bBT Companion = new Object() { // from class: X.0bBT
    };
    public int entrance_type;
    public int open_sticker_panel;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.open_sticker_panel), Integer.valueOf(this.entrance_type)};
    }

    public final InitState copy(int i, int i2) {
        return new InitState(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InitState) {
            return CheckNpe.checkEqual(((InitState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InitState:%s,%s", getObjects());
    }

    public final int getEntrance_type() {
        return this.entrance_type;
    }

    public final int getOpen_sticker_panel() {
        return this.open_sticker_panel;
    }

    public InitState() {
        this(0, 0);
    }

    public final void setEntrance_type(int i) {
        this.entrance_type = i;
    }

    public final void setOpen_sticker_panel(int i) {
        this.open_sticker_panel = i;
    }

    public InitState(int i, int i2) {
        this.open_sticker_panel = i;
        this.entrance_type = i2;
    }
}
