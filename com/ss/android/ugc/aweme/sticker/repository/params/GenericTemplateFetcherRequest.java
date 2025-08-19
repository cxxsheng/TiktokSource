package com.ss.android.ugc.aweme.sticker.repository.params;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GenericTemplateFetcherRequest {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public final MaterialFeatureSource LJIIIZ;
    public final String LJIIJ;

    public GenericTemplateFetcherRequest() {
        this(false, null, false, 0L, 0L, null, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplateFetcherRequest)) {
            return false;
        }
        GenericTemplateFetcherRequest genericTemplateFetcherRequest = (GenericTemplateFetcherRequest) obj;
        return Intrinsics.areEqual(this.LIZ, genericTemplateFetcherRequest.LIZ) && this.LIZIZ == genericTemplateFetcherRequest.LIZIZ && Intrinsics.areEqual(this.LIZJ, genericTemplateFetcherRequest.LIZJ) && this.LIZLLL == genericTemplateFetcherRequest.LIZLLL && this.LJ == genericTemplateFetcherRequest.LJ && this.LJFF == genericTemplateFetcherRequest.LJFF && this.LJI == genericTemplateFetcherRequest.LJI && this.LJII == genericTemplateFetcherRequest.LJII && this.LJIIIIZZ == genericTemplateFetcherRequest.LJIIIIZZ && this.LJIIIZ == genericTemplateFetcherRequest.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, genericTemplateFetcherRequest.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        int i = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        int i2 = (((iHashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int iHashCode3 = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str3 = this.LJIIJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "GenericTemplateFetcherRequest(name=" + this.LIZ + ", fetchDefaultEffect=" + this.LIZIZ + ", imageUrl=" + this.LIZJ + ", needRefresh=" + this.LIZLLL + ", notSupportTemplate=" + this.LJ + ", startFetchTime=" + this.LJFF + ", imageUrlDuration=" + this.LJI + ", getMaterialsFeature=" + this.LJII + ", isFirstRequest=" + this.LJIIIIZZ + ", featureSource=" + this.LJIIIZ + ", retryFetchPanelName=" + this.LJIIJ + ')';
    }

    public final boolean getFetchDefaultEffect() {
        return this.LIZIZ;
    }

    public final boolean getGetMaterialsFeature() {
        return this.LJII;
    }

    public final String getImageUrl() {
        return this.LIZJ;
    }

    public final long getImageUrlDuration() {
        return this.LJI;
    }

    public final long getStartFetchTime() {
        return this.LJFF;
    }

    public final boolean isFirstRequest() {
        return this.LJIIIIZZ;
    }

    public GenericTemplateFetcherRequest(boolean z, String str, boolean z2, long j, long j2, MaterialFeatureSource featureSource, String str2, int i) {
        boolean z3;
        z = (i & 2) != 0 ? false : z;
        str = (i & 4) != 0 ? null : str;
        if ((i & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z2 = (i & 16) != 0 ? false : z2;
        j = (i & 32) != 0 ? System.currentTimeMillis() : j;
        j2 = (i & 64) != 0 ? 0L : j2;
        featureSource = (i & 512) != 0 ? MaterialFeatureSource.Preset : featureSource;
        str2 = (i & 1024) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.LIZ = null;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = z3;
        this.LJ = z2;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = featureSource;
        this.LJIIJ = str2;
    }
}
