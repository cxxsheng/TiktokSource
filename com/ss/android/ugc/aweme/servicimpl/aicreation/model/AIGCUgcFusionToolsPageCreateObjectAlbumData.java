package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import X.C0GIH;
import X.C0GII;
import X.C419480GQd;
import X.InterfaceC419650GQu;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsPageCreateObjectAlbumData implements InterfaceC419650GQu, C0GII {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12254m = 0;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String a;

    @SerializedName("uri")
    public final String b;

    @SerializedName("id")
    public final Long c;

    @SerializedName("face")
    public final Integer d;

    @SerializedName("pet")
    public final Integer e;

    @SerializedName("age")
    public final Integer f;

    @SerializedName("gender")
    public final Integer g;

    @SerializedName("type")
    public final String h;

    @SerializedName("width")
    public final Integer i;

    @SerializedName("height")
    public final Integer j;

    @SerializedName("server_uri")
    public final String k;

    @SerializedName("resize_path")
    public final String l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCUgcFusionToolsPageCreateObjectAlbumData)) {
            return false;
        }
        AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData = (AIGCUgcFusionToolsPageCreateObjectAlbumData) obj;
        return Intrinsics.areEqual(this.a, aIGCUgcFusionToolsPageCreateObjectAlbumData.a) && Intrinsics.areEqual(this.b, aIGCUgcFusionToolsPageCreateObjectAlbumData.b) && Intrinsics.areEqual(this.c, aIGCUgcFusionToolsPageCreateObjectAlbumData.c) && Intrinsics.areEqual(this.d, aIGCUgcFusionToolsPageCreateObjectAlbumData.d) && Intrinsics.areEqual(this.e, aIGCUgcFusionToolsPageCreateObjectAlbumData.e) && Intrinsics.areEqual(this.f, aIGCUgcFusionToolsPageCreateObjectAlbumData.f) && Intrinsics.areEqual(this.g, aIGCUgcFusionToolsPageCreateObjectAlbumData.g) && Intrinsics.areEqual(this.h, aIGCUgcFusionToolsPageCreateObjectAlbumData.h) && Intrinsics.areEqual(this.i, aIGCUgcFusionToolsPageCreateObjectAlbumData.i) && Intrinsics.areEqual(this.j, aIGCUgcFusionToolsPageCreateObjectAlbumData.j) && Intrinsics.areEqual(this.k, aIGCUgcFusionToolsPageCreateObjectAlbumData.k) && Intrinsics.areEqual(this.l, aIGCUgcFusionToolsPageCreateObjectAlbumData.l);
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Long l = this.c;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iHashCode6 = (((iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31) + this.h.hashCode()) * 31;
        Integer num5 = this.i;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.j;
        int iHashCode8 = (iHashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str = this.k;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.l;
        return iHashCode9 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AIGCUgcFusionToolsPageCreateObjectAlbumData(path=" + this.a + ", contentUri=" + this.b + ", contentId=" + this.c + ", faceCount=" + this.d + ", petCount=" + this.e + ", age=" + this.f + ", gender=" + this.g + ", type=" + this.h + ", width=" + this.i + ", height=" + this.j + ", serverUri=" + this.k + ", resizePath=" + this.l + ')';
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type IMAGE;
        public static final Type VIDEO;
        public final String value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("IMAGE", 0, "image");
            IMAGE = type;
            Type type2 = new Type("VIDEO", 1, UGCMonitor.TYPE_VIDEO);
            VIDEO = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final Long LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final Integer LIZLLL() {
        return this.j;
    }

    public final String LJ() {
        return this.l;
    }

    public final String LJFF() {
        return this.k;
    }

    public final String LJI() {
        return this.h;
    }

    public final Integer LJII() {
        return this.i;
    }

    @Override // X.C0GII
    public final Integer getAge() {
        return this.f;
    }

    @Override // X.C0GII
    public final Integer getFaceCount() {
        return this.d;
    }

    @Override // X.C0GII
    public final Integer getGender() {
        return this.g;
    }

    @Override // X.C0GII
    public final String getPath() {
        return this.a;
    }

    @Override // X.C0GII
    public final Integer getPetCount() {
        return this.e;
    }

    @Override // X.InterfaceC419650GQu
    public final AIGCUgcFusionToolsData.ContentType getContentType() {
        if (this instanceof C419480GQd) {
            return AIGCUgcFusionToolsData.ContentType.Portrait;
        }
        return AIGCUgcFusionToolsData.ContentType.Medias;
    }

    @Override // X.C0GII
    public final String generateResourceExtra(AigcResourceExtraType aigcResourceExtraType, String str, String str2, int[] iArr) {
        return C0GIH.LIZ(this, aigcResourceExtraType, str, str2, iArr);
    }

    public static AIGCUgcFusionToolsPageCreateObjectAlbumData LIZ(AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData, String str, String str2, String str3, int i) {
        String contentUri;
        Long l;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String type;
        Integer num5;
        String str4 = str3;
        String str5 = str2;
        String path = str;
        if ((i & 1) != 0) {
            path = aIGCUgcFusionToolsPageCreateObjectAlbumData.a;
        }
        Integer num6 = null;
        if ((i & 2) != 0) {
            contentUri = aIGCUgcFusionToolsPageCreateObjectAlbumData.b;
        } else {
            contentUri = null;
        }
        if ((i & 4) != 0) {
            l = aIGCUgcFusionToolsPageCreateObjectAlbumData.c;
        } else {
            l = null;
        }
        if ((i & 8) != 0) {
            num = aIGCUgcFusionToolsPageCreateObjectAlbumData.d;
        } else {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = aIGCUgcFusionToolsPageCreateObjectAlbumData.e;
        } else {
            num2 = null;
        }
        if ((i & 32) != 0) {
            num3 = aIGCUgcFusionToolsPageCreateObjectAlbumData.f;
        } else {
            num3 = null;
        }
        if ((i & 64) != 0) {
            num4 = aIGCUgcFusionToolsPageCreateObjectAlbumData.g;
        } else {
            num4 = null;
        }
        if ((i & 128) != 0) {
            type = aIGCUgcFusionToolsPageCreateObjectAlbumData.h;
        } else {
            type = null;
        }
        if ((i & 256) != 0) {
            num5 = aIGCUgcFusionToolsPageCreateObjectAlbumData.i;
        } else {
            num5 = null;
        }
        if ((i & 512) != 0) {
            num6 = aIGCUgcFusionToolsPageCreateObjectAlbumData.j;
        }
        if ((i & 1024) != 0) {
            str5 = aIGCUgcFusionToolsPageCreateObjectAlbumData.k;
        }
        if ((i & 2048) != 0) {
            str4 = aIGCUgcFusionToolsPageCreateObjectAlbumData.l;
        }
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        Intrinsics.checkNotNullParameter(type, "type");
        return new AIGCUgcFusionToolsPageCreateObjectAlbumData(path, contentUri, l, num, num2, num3, num4, type, num5, num6, str5, str4);
    }

    public AIGCUgcFusionToolsPageCreateObjectAlbumData(String path, String contentUri, Long l, Integer num, Integer num2, Integer num3, Integer num4, String type, Integer num5, Integer num6, String str, String str2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = path;
        this.b = contentUri;
        this.c = l;
        this.d = num;
        this.e = num2;
        this.f = num3;
        this.g = num4;
        this.h = type;
        this.i = num5;
        this.j = num6;
        this.k = str;
        this.l = str2;
    }
}
