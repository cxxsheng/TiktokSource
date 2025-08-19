package com.ss.android.ugc.aweme.familiar.canvas;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Image implements Serializable {
    public final Frame frame;
    public final String url;

    public final Object[] LIZ() {
        return new Object[]{this.url, this.frame};
    }

    public final Image copy(String url, Frame frame) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(frame, "frame");
        return new Image(url, frame);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Image) {
            return CheckNpe.checkEqual(((Image) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Image:%s,%s", LIZ());
    }

    public final Frame getFrame() {
        return this.frame;
    }

    public final String getUrl() {
        return this.url;
    }

    public Image(String url, Frame frame) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.url = url;
        this.frame = frame;
    }
}
