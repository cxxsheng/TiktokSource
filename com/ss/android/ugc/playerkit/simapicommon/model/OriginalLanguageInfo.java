package com.ss.android.ugc.playerkit.simapicommon.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OriginalLanguageInfo implements Serializable {
    public final String language;
    public final long languageId;

    public final Object[] LIZ() {
        return new Object[]{this.language, Long.valueOf(this.languageId)};
    }

    public final OriginalLanguageInfo copy(String language, long j) {
        Intrinsics.checkNotNullParameter(language, "language");
        return new OriginalLanguageInfo(language, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OriginalLanguageInfo) {
            return CheckNpe.checkEqual(((OriginalLanguageInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OriginalLanguageInfo:%s,%s", LIZ());
    }

    public final String getLanguage() {
        return this.language;
    }

    public final long getLanguageId() {
        return this.languageId;
    }

    public OriginalLanguageInfo(String language, long j) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.language = language;
        this.languageId = j;
    }
}
