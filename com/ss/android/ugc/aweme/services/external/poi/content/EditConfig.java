package com.ss.android.ugc.aweme.services.external.poi.content;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class EditConfig {
    public final boolean needLoadMusic;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needLoadMusic)};
    }

    public final EditConfig copy(boolean z) {
        return new EditConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EditConfig) {
            return CheckNpe.checkEqual(((EditConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EditConfig:%s", getObjects());
    }

    public final boolean getNeedLoadMusic() {
        return this.needLoadMusic;
    }

    public EditConfig() {
        this(false);
    }

    public EditConfig(boolean z) {
        this.needLoadMusic = z;
    }
}
