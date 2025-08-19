package com.ss.android.ugc.aweme.dependence.beauty.data;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BeautifyInfo {

    @SerializedName("id")
    public final String effectId;

    @SerializedName("tags")
    public final List<BeautifyTag> tags;

    private Object[] getObjects() {
        return new Object[]{this.effectId, this.tags};
    }

    public final BeautifyInfo copy(String effectId, List<BeautifyTag> tags) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new BeautifyInfo(effectId, tags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BeautifyInfo) {
            return CheckNpe.checkEqual(((BeautifyInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BeautifyInfo:%s,%s", getObjects());
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final List<BeautifyTag> getTags() {
        return this.tags;
    }

    public BeautifyInfo() {
        this(GeckoXAdapter.INVALID_BUCKET_ID, new ArrayList());
    }

    public BeautifyInfo(String effectId, List<BeautifyTag> tags) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.effectId = effectId;
        this.tags = tags;
    }
}
