package com.larus.business.markdown.api.citation;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ICitationHandler$Companion$CitationInfo {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ICitationHandler$Companion$CitationInfo) {
            return CheckNpe.checkEqual(((ICitationHandler$Companion$CitationInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ICitationHandler$Companion$CitationInfo:%s,%s", LIZ());
    }

    public final String getContent() {
        return this.LIZ;
    }

    public ICitationHandler$Companion$CitationInfo(String content, String url) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = content;
        this.LIZIZ = url;
    }
}
