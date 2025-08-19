package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.C1059370dZ6;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes18.dex */
public final class WordCountConfig implements Serializable {
    public static final C1059370dZ6 Companion = new Object() { // from class: X.0dZ6
    };
    public boolean enable;
    public boolean isAlwaysShow;
    public int style;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.style), Boolean.valueOf(this.isAlwaysShow)};
    }

    public final WordCountConfig copy(boolean z, int i, boolean z2) {
        return new WordCountConfig(z, i, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WordCountConfig) {
            return CheckNpe.checkEqual(((WordCountConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WordCountConfig:%s,%s,%s", LIZ());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getStyle() {
        return this.style;
    }

    public final boolean isAlwaysShow() {
        return this.isAlwaysShow;
    }

    public WordCountConfig() {
        this(true, 0, false);
    }

    public final void setAlwaysShow(boolean z) {
        this.isAlwaysShow = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public WordCountConfig(boolean z, int i, boolean z2) {
        this.enable = z;
        this.style = i;
        this.isAlwaysShow = z2;
    }
}
