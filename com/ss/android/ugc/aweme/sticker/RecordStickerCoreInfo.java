package com.ss.android.ugc.aweme.sticker;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordStickerCoreInfo {
    public final FaceStickerBean LIZ;
    public final ArrayList<AVChallenge> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordStickerCoreInfo)) {
            return false;
        }
        RecordStickerCoreInfo recordStickerCoreInfo = (RecordStickerCoreInfo) obj;
        return Intrinsics.areEqual(this.LIZ, recordStickerCoreInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, recordStickerCoreInfo.LIZIZ) && this.LIZJ == recordStickerCoreInfo.LIZJ && this.LIZLLL == recordStickerCoreInfo.LIZLLL;
    }

    public int hashCode() {
        FaceStickerBean faceStickerBean = this.LIZ;
        int iHashCode = (faceStickerBean == null ? 0 : faceStickerBean.hashCode()) * 31;
        ArrayList<AVChallenge> arrayList = this.LIZIZ;
        return ((((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordStickerCoreInfo(currentSticker=");
        sb.append(this.LIZ);
        sb.append(", currentChallenges=");
        sb.append(this.LIZIZ);
        sb.append(", isUploadTypeSticker=");
        sb.append(this.LIZJ);
        sb.append(", isTextTypeSticker=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public RecordStickerCoreInfo() {
        this(null, null, false, false);
    }

    public RecordStickerCoreInfo(FaceStickerBean faceStickerBean, ArrayList<AVChallenge> arrayList, boolean z, boolean z2) {
        this.LIZ = faceStickerBean;
        this.LIZIZ = arrayList;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
