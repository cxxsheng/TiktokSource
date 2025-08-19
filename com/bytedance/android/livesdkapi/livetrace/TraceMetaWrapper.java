package com.bytedance.android.livesdkapi.livetrace;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class TraceMetaWrapper {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final Map<String, Object> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TraceMetaWrapper)) {
            return false;
        }
        TraceMetaWrapper traceMetaWrapper = (TraceMetaWrapper) obj;
        return Intrinsics.areEqual(this.LIZ, traceMetaWrapper.LIZ) && Intrinsics.areEqual(this.LIZIZ, traceMetaWrapper.LIZIZ) && Intrinsics.areEqual(this.LIZJ, traceMetaWrapper.LIZJ) && Intrinsics.areEqual(this.LIZLLL, traceMetaWrapper.LIZLLL) && Intrinsics.areEqual(this.LJ, traceMetaWrapper.LJ) && Intrinsics.areEqual(this.LJFF, traceMetaWrapper.LJFF) && Intrinsics.areEqual(this.LJI, traceMetaWrapper.LJI) && Intrinsics.areEqual(this.LJII, traceMetaWrapper.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, traceMetaWrapper.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, traceMetaWrapper.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, traceMetaWrapper.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, traceMetaWrapper.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJJI;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "TraceMetaWrapper(eventType=" + this.LIZ + ", businessType=" + this.LIZIZ + ", traceId=" + this.LIZJ + ", logId=" + this.LIZLLL + ", productId=" + this.LJ + ", step=" + this.LJFF + ", roomId=" + this.LJI + ", anchorId=" + this.LJII + ", userId=" + this.LJIIIIZZ + ", statusCode=" + this.LJIIIZ + ", statusMsg=" + this.LJIIJ + ", index=" + this.LJIIJJI + ')';
    }

    public static final class Builder {
        public final String LIZ;
        public final String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public String LJII;
        public String LJIIIIZZ;
        public Integer LJIIIZ;
        public String LJIIJ;
        public Map<String, Object> LJIIJJI;

        public final TraceMetaWrapper build() {
            return new TraceMetaWrapper(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI);
        }

        public final Builder logId(String str) {
            this.LIZLLL = str;
            return this;
        }

        public final Builder productId(String str) {
            this.LJ = str;
            return this;
        }

        public final Builder roomId(String str) {
            this.LJI = str;
            return this;
        }

        public final Builder statusCode(Integer num) {
            this.LJIIIZ = num;
            return this;
        }

        public final Builder statusMsg(String str) {
            this.LJIIJ = str;
            return this;
        }

        public final Builder step(String str) {
            this.LJFF = str;
            return this;
        }

        public final Builder traceId(String str) {
            this.LIZJ = str;
            return this;
        }

        public final Builder userId(String str) {
            this.LJIIIIZZ = str;
            return this;
        }

        public final Builder index(Map<String, Object> index) {
            Intrinsics.checkNotNullParameter(index, "index");
            this.LJIIJJI = index;
            return this;
        }

        public Builder(String eventType, String businessType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(businessType, "businessType");
            this.LIZ = eventType;
            this.LIZIZ = businessType;
        }
    }

    public TraceMetaWrapper() {
        this("", "", null, null, null, null, null, null, null, null, null, null);
    }

    public static final class Companion {
        @JvmStatic
        public final Builder builder(String eventType, String businessType) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(businessType, "businessType");
            return new Builder(eventType, businessType);
        }
    }

    public TraceMetaWrapper(String eventType, String businessType, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = eventType;
        this.LIZIZ = businessType;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = num;
        this.LJIIJ = str8;
        this.LJIIJJI = map;
    }
}
