package com.ss.android.ugc.aweme.aicreation;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueMobParams;
import com.ss.android.ugc.aweme.aicreation.AILoraScene;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationQueueMobParams implements Parcelable {
    public static final Parcelable.Creator<AICreationQueueMobParams> CREATOR = new Parcelable.Creator<AICreationQueueMobParams>() { // from class: X.0GOb
        @Override // android.os.Parcelable.Creator
        public final AICreationQueueMobParams[] newArray(int i) {
            return new AICreationQueueMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationQueueMobParams createFromParcel(Parcel parcel) {
            AILoraScene aILoraSceneValueOf;
            Integer numValueOf;
            boolean z;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Integer numValueOf3 = null;
            if (parcel.readInt() == 0) {
                aILoraSceneValueOf = null;
            } else {
                aILoraSceneValueOf = AILoraScene.valueOf(parcel.readString());
            }
            CreativeRecommendMobModel creativeRecommendMobModel = (CreativeRecommendMobModel) parcel.readParcelable(AICreationQueueMobParams.class.getClassLoader());
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string11 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            return new AICreationQueueMobParams(string, string2, string3, string4, string5, string6, aILoraSceneValueOf, creativeRecommendMobModel, string7, string8, string9, string10, numValueOf, string11, z, string12, string13, numValueOf2, numValueOf3, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final AILoraScene g;
    public final CreativeRecommendMobModel h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f8548m;
    public final String n;
    public final boolean o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final String f8549t;
    public final String u;
    public final String v;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationQueueMobParams)) {
            return false;
        }
        AICreationQueueMobParams aICreationQueueMobParams = (AICreationQueueMobParams) obj;
        return Intrinsics.areEqual(this.a, aICreationQueueMobParams.a) && Intrinsics.areEqual(this.b, aICreationQueueMobParams.b) && Intrinsics.areEqual(this.c, aICreationQueueMobParams.c) && Intrinsics.areEqual(this.d, aICreationQueueMobParams.d) && Intrinsics.areEqual(this.e, aICreationQueueMobParams.e) && Intrinsics.areEqual(this.f, aICreationQueueMobParams.f) && this.g == aICreationQueueMobParams.g && Intrinsics.areEqual(this.h, aICreationQueueMobParams.h) && Intrinsics.areEqual(this.i, aICreationQueueMobParams.i) && Intrinsics.areEqual(this.j, aICreationQueueMobParams.j) && Intrinsics.areEqual(this.k, aICreationQueueMobParams.k) && Intrinsics.areEqual(this.l, aICreationQueueMobParams.l) && Intrinsics.areEqual(this.f8548m, aICreationQueueMobParams.f8548m) && Intrinsics.areEqual(this.n, aICreationQueueMobParams.n) && this.o == aICreationQueueMobParams.o && Intrinsics.areEqual(this.p, aICreationQueueMobParams.p) && Intrinsics.areEqual(this.q, aICreationQueueMobParams.q) && Intrinsics.areEqual(this.r, aICreationQueueMobParams.r) && Intrinsics.areEqual(this.s, aICreationQueueMobParams.s) && Intrinsics.areEqual(this.f8549t, aICreationQueueMobParams.f8549t) && Intrinsics.areEqual(this.u, aICreationQueueMobParams.u) && Intrinsics.areEqual(this.v, aICreationQueueMobParams.v);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        AILoraScene aILoraScene = this.g;
        int iHashCode7 = (iHashCode6 + (aILoraScene == null ? 0 : aILoraScene.hashCode())) * 31;
        CreativeRecommendMobModel creativeRecommendMobModel = this.h;
        int iHashCode8 = (iHashCode7 + (creativeRecommendMobModel == null ? 0 : creativeRecommendMobModel.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.k;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.l;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.f8548m;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        String str11 = this.n;
        int iHashCode14 = (((iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31) + (this.o ? 1231 : 1237)) * 31;
        String str12 = this.p;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.q;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num2 = this.r;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.s;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str14 = this.f8549t;
        int iHashCode19 = (((iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31) + this.u.hashCode()) * 31;
        String str15 = this.v;
        return iHashCode19 + (str15 != null ? str15.hashCode() : 0);
    }

    public final String toString() {
        return "AICreationQueueMobParams(shootWay=" + this.a + ", propId=" + this.b + ", originalPropId=" + this.c + ", aiType=" + this.d + ", enterFrom=" + this.e + ", tabName=" + this.f + ", aiLoraScene=" + this.g + ", recommendMobModel=" + this.h + ", shootEnterFrom=" + this.i + ", lastGroupId=" + this.j + ", fromGroupId=" + this.k + ", aiEntrance=" + this.l + ", aigcEstimatedDuration=" + this.f8548m + ", unifyGeneratedMode=" + this.n + ", isMultiContent=" + this.o + ", mixType=" + this.p + ", roleIdList=" + this.q + ", roleCount=" + this.r + ", aiLoraMaterialType=" + this.s + ", serverTaskId=" + this.f8549t + ", isDefaultProp=" + this.u + ", effectExtra=" + this.v + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        AILoraScene aILoraScene = this.g;
        if (aILoraScene == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aILoraScene.name());
        }
        dest.writeParcelable(this.h, i);
        dest.writeString(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        dest.writeString(this.l);
        Integer num = this.f8548m;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.n);
        dest.writeInt(this.o ? 1 : 0);
        dest.writeString(this.p);
        dest.writeString(this.q);
        Integer num2 = this.r;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.s;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.f8549t);
        dest.writeString(this.u);
        dest.writeString(this.v);
    }

    public final AILoraScene getAiLoraScene() {
        return this.g;
    }

    public final String getAiType() {
        return this.d;
    }

    public final String getEnterFrom() {
        return this.e;
    }

    public final String getFromGroupId() {
        return this.k;
    }

    public final String getLastGroupId() {
        return this.j;
    }

    public final String getOriginalPropId() {
        return this.c;
    }

    public final String getPropId() {
        return this.b;
    }

    public final CreativeRecommendMobModel getRecommendMobModel() {
        return this.h;
    }

    public final String getServerTaskId() {
        return this.f8549t;
    }

    public final String getShootEnterFrom() {
        return this.i;
    }

    public final String getShootWay() {
        return this.a;
    }

    public final String getTabName() {
        return this.f;
    }

    public /* synthetic */ AICreationQueueMobParams(String str, String str2, String str3, String str4, String str5, String str6, AILoraScene aILoraScene, CreativeRecommendMobModel creativeRecommendMobModel, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : aILoraScene, (i & 128) != 0 ? null : creativeRecommendMobModel, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, null, null, false, null, (65536 & i) != 0 ? null : str11, null, null, null, (1048576 & i) != 0 ? "0" : str12, (i & 2097152) != 0 ? null : str13);
    }

    public AICreationQueueMobParams(String str, String str2, String str3, String str4, String str5, String str6, AILoraScene aILoraScene, CreativeRecommendMobModel creativeRecommendMobModel, String str7, String str8, String str9, String str10, Integer num, String str11, boolean z, String str12, String str13, Integer num2, Integer num3, String str14, String isDefaultProp, String str15) {
        Intrinsics.checkNotNullParameter(isDefaultProp, "isDefaultProp");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = aILoraScene;
        this.h = creativeRecommendMobModel;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.f8548m = num;
        this.n = str11;
        this.o = z;
        this.p = str12;
        this.q = str13;
        this.r = num2;
        this.s = num3;
        this.f8549t = str14;
        this.u = isDefaultProp;
        this.v = str15;
    }
}
