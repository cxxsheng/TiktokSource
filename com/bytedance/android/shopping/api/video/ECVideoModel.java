package com.bytedance.android.shopping.api.video;

import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import com.google.gson.JsonElement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECVideoModel {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final List<ECPlayItem> LIZLLL;
    public final List<ECPlayItem> LJ;
    public final ECPlayerOptions LJFF;
    public final long LJI;
    public final float LJII;
    public final List<JsonElement> LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final List<ExplainReplaySubTitle> LJIIJJI;
    public final IECSubTitleListener LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECVideoModel)) {
            return false;
        }
        ECVideoModel eCVideoModel = (ECVideoModel) obj;
        return Intrinsics.areEqual(this.LIZ, eCVideoModel.LIZ) && this.LIZIZ == eCVideoModel.LIZIZ && Intrinsics.areEqual(this.LIZJ, eCVideoModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCVideoModel.LIZLLL) && Intrinsics.areEqual(this.LJ, eCVideoModel.LJ) && Intrinsics.areEqual(this.LJFF, eCVideoModel.LJFF) && this.LJI == eCVideoModel.LJI && Float.compare(this.LJII, eCVideoModel.LJII) == 0 && Intrinsics.areEqual(this.LJIIIIZZ, eCVideoModel.LJIIIIZZ) && this.LJIIIZ == eCVideoModel.LJIIIZ && this.LJIIJ == eCVideoModel.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, eCVideoModel.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, eCVideoModel.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        List<ECPlayItem> list = this.LJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ECPlayerOptions eCPlayerOptions = this.LJFF;
        int iHashCode4 = eCPlayerOptions == null ? 0 : eCPlayerOptions.hashCode();
        long j2 = this.LJI;
        int iFloatToIntBits = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.LJII)) * 31;
        List<JsonElement> list2 = this.LJIIIIZZ;
        int iHashCode5 = (((((iFloatToIntBits + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        List<ExplainReplaySubTitle> list3 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        IECSubTitleListener iECSubTitleListener = this.LJIIL;
        return iHashCode6 + (iECSubTitleListener != null ? iECSubTitleListener.hashCode() : 0);
    }

    public final String toString() {
        return "ECVideoModel(key=" + this.LIZ + ", duration=" + this.LIZIZ + ", ratio=" + this.LIZJ + ", playItems=" + this.LIZLLL + ", selectablePlayItems=" + this.LJ + ", playerOptions=" + this.LJFF + ", cdnUrlExpired=" + this.LJI + ", aspectRatio=" + this.LJII + ", videoThumbs=" + this.LJIIIIZZ + ", height=" + this.LJIIIZ + ", width=" + this.LJIIJ + ", subTitle=" + this.LJIIJJI + ", subTitleCallback=" + this.LJIIL + ')';
    }

    public final long getDuration() {
        return this.LIZIZ;
    }

    public final String getKey() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECVideoModel(String key, long j, String str, List<ECPlayItem> playItems, List<ECPlayItem> list, ECPlayerOptions eCPlayerOptions, long j2, float f, List<? extends JsonElement> list2, int i, int i2, List<ExplainReplaySubTitle> list3, IECSubTitleListener iECSubTitleListener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(playItems, "playItems");
        this.LIZ = key;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = playItems;
        this.LJ = list;
        this.LJFF = eCPlayerOptions;
        this.LJI = j2;
        this.LJII = f;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = list3;
        this.LJIIL = iECSubTitleListener;
    }
}
