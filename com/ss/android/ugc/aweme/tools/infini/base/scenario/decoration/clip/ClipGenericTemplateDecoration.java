package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipGenericTemplateDecoration implements IClipDecoration, Serializable {

    @SerializedName("recommend_material_id")
    public final String recommendMaterialId;

    public final ClipGenericTemplateDecoration copy(String recommendMaterialId) {
        Intrinsics.checkNotNullParameter(recommendMaterialId, "recommendMaterialId");
        return new ClipGenericTemplateDecoration(recommendMaterialId);
    }

    public final String getRecommendMaterialId() {
        return this.recommendMaterialId;
    }

    public int hashCode() {
        return Objects.hash(this.recommendMaterialId);
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipGenericTemplateDecoration:%s", this.recommendMaterialId);
    }

    public ClipGenericTemplateDecoration(String recommendMaterialId) {
        Intrinsics.checkNotNullParameter(recommendMaterialId, "recommendMaterialId");
        this.recommendMaterialId = recommendMaterialId;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        clip.setExtra("recommend_material_id", this.recommendMaterialId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipGenericTemplateDecoration)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ClipGenericTemplateDecoration) obj).recommendMaterialId}, new Object[]{this.recommendMaterialId});
    }
}
