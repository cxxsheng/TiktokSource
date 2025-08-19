package com.bytedance.novel.open_novel_api.container.page;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NovelContainerPageConfig {
    public final INovelContainerEventHandler LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NovelContainerPageConfig:%s", this.LIZ);
    }

    public NovelContainerPageConfig(INovelContainerEventHandler eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.LIZ = eventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelContainerPageConfig)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((NovelContainerPageConfig) obj).LIZ}, new Object[]{this.LIZ});
    }
}
