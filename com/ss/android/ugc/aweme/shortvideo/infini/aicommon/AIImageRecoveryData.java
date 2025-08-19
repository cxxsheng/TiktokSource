package com.ss.android.ugc.aweme.shortvideo.infini.aicommon;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIImageRecoveryData implements Serializable {

    @CCG(draftName = "clip_uuid", owner = "pengzipei")
    public final String clipUUID;

    @CCG(draftName = "crop_decoration", owner = "pengzipei")
    public final ClipCropDecoration cropDecoration;

    @CCG(draftName = "generic_template_decoration", owner = "pengzipei")
    public final ClipGenericTemplateDecoration genericTemplateDecoration;

    @CCG(draftName = "fileUrl", owner = "pengzipei")
    public final InfiniClipOriginalData originalData;

    @CCG(draftName = "transform_decoration", owner = "pengzipei")
    public final ClipTransformDecoration transformDecoration;

    @CCG(draftName = "trim_decoration", owner = "xiongcen")
    public final ClipTrimDecoration trimDecoration;

    public final AIImageRecoveryData copy(String clipUUID, InfiniClipOriginalData originalData, ClipTransformDecoration transformDecoration, ClipCropDecoration cropDecoration, ClipGenericTemplateDecoration clipGenericTemplateDecoration, ClipTrimDecoration clipTrimDecoration) {
        Intrinsics.checkNotNullParameter(clipUUID, "clipUUID");
        Intrinsics.checkNotNullParameter(originalData, "originalData");
        Intrinsics.checkNotNullParameter(transformDecoration, "transformDecoration");
        Intrinsics.checkNotNullParameter(cropDecoration, "cropDecoration");
        return new AIImageRecoveryData(clipUUID, originalData, transformDecoration, cropDecoration, clipGenericTemplateDecoration, clipTrimDecoration);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIImageRecoveryData)) {
            return false;
        }
        AIImageRecoveryData aIImageRecoveryData = (AIImageRecoveryData) obj;
        return Intrinsics.areEqual(this.clipUUID, aIImageRecoveryData.clipUUID) && Intrinsics.areEqual(this.originalData, aIImageRecoveryData.originalData) && Intrinsics.areEqual(this.transformDecoration, aIImageRecoveryData.transformDecoration) && Intrinsics.areEqual(this.cropDecoration, aIImageRecoveryData.cropDecoration) && Intrinsics.areEqual(this.genericTemplateDecoration, aIImageRecoveryData.genericTemplateDecoration) && Intrinsics.areEqual(this.trimDecoration, aIImageRecoveryData.trimDecoration);
    }

    public int hashCode() {
        int iHashCode = ((((((this.clipUUID.hashCode() * 31) + this.originalData.hashCode()) * 31) + this.transformDecoration.hashCode()) * 31) + this.cropDecoration.hashCode()) * 31;
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = this.genericTemplateDecoration;
        int iHashCode2 = (iHashCode + (clipGenericTemplateDecoration == null ? 0 : clipGenericTemplateDecoration.hashCode())) * 31;
        ClipTrimDecoration clipTrimDecoration = this.trimDecoration;
        return iHashCode2 + (clipTrimDecoration != null ? clipTrimDecoration.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIImageRecoveryData(clipUUID=");
        sb.append(this.clipUUID);
        sb.append(", originalData=");
        sb.append(this.originalData);
        sb.append(", transformDecoration=");
        sb.append(this.transformDecoration);
        sb.append(", cropDecoration=");
        sb.append(this.cropDecoration);
        sb.append(", genericTemplateDecoration=");
        sb.append(this.genericTemplateDecoration);
        sb.append(", trimDecoration=");
        sb.append(this.trimDecoration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClipUUID() {
        return this.clipUUID;
    }

    public final ClipCropDecoration getCropDecoration() {
        return this.cropDecoration;
    }

    public final ClipGenericTemplateDecoration getGenericTemplateDecoration() {
        return this.genericTemplateDecoration;
    }

    public final InfiniClipOriginalData getOriginalData() {
        return this.originalData;
    }

    public final ClipTransformDecoration getTransformDecoration() {
        return this.transformDecoration;
    }

    public final ClipTrimDecoration getTrimDecoration() {
        return this.trimDecoration;
    }

    public AIImageRecoveryData(String clipUUID, InfiniClipOriginalData originalData, ClipTransformDecoration transformDecoration, ClipCropDecoration cropDecoration, ClipGenericTemplateDecoration clipGenericTemplateDecoration, ClipTrimDecoration clipTrimDecoration) {
        Intrinsics.checkNotNullParameter(clipUUID, "clipUUID");
        Intrinsics.checkNotNullParameter(originalData, "originalData");
        Intrinsics.checkNotNullParameter(transformDecoration, "transformDecoration");
        Intrinsics.checkNotNullParameter(cropDecoration, "cropDecoration");
        this.clipUUID = clipUUID;
        this.originalData = originalData;
        this.transformDecoration = transformDecoration;
        this.cropDecoration = cropDecoration;
        this.genericTemplateDecoration = clipGenericTemplateDecoration;
        this.trimDecoration = clipTrimDecoration;
    }
}
