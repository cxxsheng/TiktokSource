package com.ss.android.ugc.aweme.memories.data.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.ComposerClipInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MemoriesThemeVideoComposeInfo {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("file_info")
    public final LocalThemeVideoFileInfo LIZ;

    @SerializedName("clips_info")
    public final List<ComposerClipInfo> LIZIZ;

    @SerializedName("music")
    public final AVMusic LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoriesThemeVideoComposeInfo)) {
            return false;
        }
        MemoriesThemeVideoComposeInfo memoriesThemeVideoComposeInfo = (MemoriesThemeVideoComposeInfo) obj;
        return Intrinsics.areEqual(this.LIZ, memoriesThemeVideoComposeInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, memoriesThemeVideoComposeInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, memoriesThemeVideoComposeInfo.LIZJ);
    }

    public final int hashCode() {
        LocalThemeVideoFileInfo localThemeVideoFileInfo = this.LIZ;
        int iHashCode = (localThemeVideoFileInfo == null ? 0 : localThemeVideoFileInfo.hashCode()) * 31;
        List<ComposerClipInfo> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        AVMusic aVMusic = this.LIZJ;
        return iHashCode2 + (aVMusic != null ? aVMusic.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesThemeVideoComposeInfo(localFileInfo=");
        sb.append(this.LIZ);
        sb.append(", clipsInfo=");
        sb.append(this.LIZIZ);
        sb.append(", music=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ComposerClipInfo> LIZIZ() {
        return this.LIZIZ;
    }

    public final LocalThemeVideoFileInfo LIZJ() {
        return this.LIZ;
    }

    public final AVMusic LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LIZ() {
        if (this.LIZ != null && this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public final InfiniComposer LJ() {
        return CreationDslKt.infini(new ALambdaS902S0100000_18(this, 65));
    }

    public MemoriesThemeVideoComposeInfo(LocalThemeVideoFileInfo localThemeVideoFileInfo, List<ComposerClipInfo> list, AVMusic aVMusic) {
        this.LIZ = localThemeVideoFileInfo;
        this.LIZIZ = list;
        this.LIZJ = aVMusic;
    }
}
