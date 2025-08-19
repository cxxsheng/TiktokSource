package com.ss.android.ugc.aweme.services.publish;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class HotSpotTagPublishModel {
    public final String id;
    public final String tag;

    private Object[] getObjects() {
        return new Object[]{this.tag, this.id};
    }

    public final HotSpotTagPublishModel copy(String tag, String id) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(id, "id");
        return new HotSpotTagPublishModel(tag, id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HotSpotTagPublishModel) {
            return CheckNpe.checkEqual(((HotSpotTagPublishModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HotSpotTagPublishModel:%s,%s", getObjects());
    }

    public final String getId() {
        return this.id;
    }

    public final String getTag() {
        return this.tag;
    }

    public HotSpotTagPublishModel(String tag, String id) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(id, "id");
        this.tag = tag;
        this.id = id;
    }
}
