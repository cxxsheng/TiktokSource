package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClipLivePhotoDecoration implements IClipDecoration, Serializable {

    @SerializedName("live_photo_id")
    public final String livePhotoId;

    @SerializedName("live_photo_type")
    public final NLELivePhotoType livePhotoType;

    public final ClipLivePhotoDecoration copy(NLELivePhotoType nLELivePhotoType, String str) {
        return new ClipLivePhotoDecoration(nLELivePhotoType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipLivePhotoDecoration)) {
            return false;
        }
        ClipLivePhotoDecoration clipLivePhotoDecoration = (ClipLivePhotoDecoration) obj;
        return this.livePhotoType == clipLivePhotoDecoration.livePhotoType && Intrinsics.areEqual(this.livePhotoId, clipLivePhotoDecoration.livePhotoId);
    }

    public int hashCode() {
        NLELivePhotoType nLELivePhotoType = this.livePhotoType;
        int iHashCode = (nLELivePhotoType == null ? 0 : nLELivePhotoType.hashCode()) * 31;
        String str = this.livePhotoId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClipLivePhotoDecoration(livePhotoType=");
        sb.append(this.livePhotoType);
        sb.append(", livePhotoId=");
        sb.append(this.livePhotoId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLivePhotoId() {
        return this.livePhotoId;
    }

    public final NLELivePhotoType getLivePhotoType() {
        return this.livePhotoType;
    }

    public ClipLivePhotoDecoration() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        NLELivePhotoType nLELivePhotoType = this.livePhotoType;
        if (nLELivePhotoType != null) {
            clip.LJLIIIL(nLELivePhotoType);
        }
        String str = this.livePhotoId;
        if (str != null) {
            clip.LJLI(str);
        }
    }

    public ClipLivePhotoDecoration(NLELivePhotoType nLELivePhotoType, String str) {
        this.livePhotoType = nLELivePhotoType;
        this.livePhotoId = str;
    }
}
