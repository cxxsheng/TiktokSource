package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class StickerPublishModelWrapper implements Serializable {
    public final List<StickerPublishModel> list;

    private Object[] getObjects() {
        return new Object[]{this.list};
    }

    public final StickerPublishModelWrapper copy(List<? extends StickerPublishModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new StickerPublishModelWrapper(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerPublishModelWrapper) {
            return CheckNpe.checkEqual(((StickerPublishModelWrapper) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickerPublishModelWrapper:%s", getObjects());
    }

    public final List<StickerPublishModel> getList() {
        return this.list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerPublishModelWrapper(List<? extends StickerPublishModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }
}
