package com.bytedance.novel.open_novel_api.container.page;

import android.app.Activity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PageContext {
    public final Activity LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageContext) {
            return CheckNpe.checkEqual(((PageContext) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageContext:%s,%s", LIZ());
    }

    public final Activity getActivity() {
        return this.LIZ;
    }

    public final String getUrl() {
        return this.LIZIZ;
    }

    public PageContext(Activity activity, String url) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = activity;
        this.LIZIZ = url;
    }
}
