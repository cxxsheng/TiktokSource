package com.ss.android.ugc.aweme.poi.anchor.settings;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PoiVideoSettingEntity implements Parcelable {
    public static final Parcelable.Creator<PoiVideoSettingEntity> CREATOR = new C445510HSg(PoiVideoSettingEntity.class);

    @SerializedName("poi_publish_promotion_list_lynx_view")
    public final String a;

    @SerializedName("enable_android_m_event_tag")
    public final Boolean b;

    @SerializedName("poi_life_anchor_enable_new_minor_tag_layout")
    public final Boolean c;

    @SerializedName("photo_publish_support_goods")
    public final Boolean d;

    @SerializedName("poi_anchor_guide_bubble_disabled")
    public final Boolean e;

    @SerializedName("poi_publish_title_schema")
    public final String f;

    @SerializedName("poi_publish_pages")
    public final List<PublishPageItem> g;

    @SerializedName("forbidden_btm_for_publish")
    public final Boolean h;

    @SerializedName("enable_publish_refresh_anchor_list")
    public final Boolean i;

    @SerializedName("poi_anchor_change_second_line_width")
    public final Boolean j;

    @SerializedName("poi_distance_from_aweme_model")
    public final Boolean k;

    @SerializedName("video_predownload_gecko_config")
    public final VideoPredownloadGeckoConfig l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("poi_video_gecko_prefetch_config")
    public final PoiVideoGeckoPrefetchConfig f11668m;

    @SerializedName("poi_list_query_add_keys")
    public final List<String> n;

    @SerializedName("location_permission_control_exif")
    public final Boolean o;

    @SerializedName("poi_video_fix_caogao_tab_id")
    public final Boolean p;

    @SerializedName("poi_base64_remove_enter")
    public final Boolean q;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiVideoSettingEntity)) {
            return false;
        }
        PoiVideoSettingEntity poiVideoSettingEntity = (PoiVideoSettingEntity) obj;
        return Intrinsics.areEqual(this.a, poiVideoSettingEntity.a) && Intrinsics.areEqual(this.b, poiVideoSettingEntity.b) && Intrinsics.areEqual(this.c, poiVideoSettingEntity.c) && Intrinsics.areEqual(this.d, poiVideoSettingEntity.d) && Intrinsics.areEqual(this.e, poiVideoSettingEntity.e) && Intrinsics.areEqual(this.f, poiVideoSettingEntity.f) && Intrinsics.areEqual(this.g, poiVideoSettingEntity.g) && Intrinsics.areEqual(this.h, poiVideoSettingEntity.h) && Intrinsics.areEqual(this.i, poiVideoSettingEntity.i) && Intrinsics.areEqual(this.j, poiVideoSettingEntity.j) && Intrinsics.areEqual(this.k, poiVideoSettingEntity.k) && Intrinsics.areEqual(this.l, poiVideoSettingEntity.l) && Intrinsics.areEqual(this.f11668m, poiVideoSettingEntity.f11668m) && Intrinsics.areEqual(this.n, poiVideoSettingEntity.n) && Intrinsics.areEqual(this.o, poiVideoSettingEntity.o) && Intrinsics.areEqual(this.p, poiVideoSettingEntity.p) && Intrinsics.areEqual(this.q, poiVideoSettingEntity.q);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.c;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.d;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.e;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PublishPageItem> list = this.g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool5 = this.h;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.i;
        int iHashCode9 = (iHashCode8 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.j;
        int iHashCode10 = (iHashCode9 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.k;
        int iHashCode11 = (iHashCode10 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        VideoPredownloadGeckoConfig videoPredownloadGeckoConfig = this.l;
        int iHashCode12 = (iHashCode11 + (videoPredownloadGeckoConfig == null ? 0 : videoPredownloadGeckoConfig.hashCode())) * 31;
        PoiVideoGeckoPrefetchConfig poiVideoGeckoPrefetchConfig = this.f11668m;
        int iHashCode13 = (iHashCode12 + (poiVideoGeckoPrefetchConfig == null ? 0 : poiVideoGeckoPrefetchConfig.hashCode())) * 31;
        List<String> list2 = this.n;
        int iHashCode14 = (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool9 = this.o;
        int iHashCode15 = (iHashCode14 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.p;
        int iHashCode16 = (iHashCode15 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.q;
        return iHashCode16 + (bool11 != null ? bool11.hashCode() : 0);
    }

    public final String toString() {
        return "PoiVideoSettingEntity(poiPublishPromotionListLynxView=" + this.a + ", enableEventTagOnAnchorM=" + this.b + ", enableNewMinorTagLayout=" + this.c + ", photoPublishSupportGoods=" + this.d + ", popupViewDisable=" + this.e + ", poiPublishTitleSchema=" + this.f + ", poiPublishPages=" + this.g + ", forbiddenBtmForPublish=" + this.h + ", enablePublishRefreshAnchorList=" + this.i + ", enablePoiAnchorChangeSecondLineWidth=" + this.j + ", poiDistanceFromAwemeModel=" + this.k + ", videoPredownloadGeckoConfig=" + this.l + ", poiVideoGeckoPrefetchOnLaunchConfig=" + this.f11668m + ", poiListQueryAddKeys=" + this.n + ", locationPermissionControlExif=" + this.o + ", poiVideoFixCaogaoTabId=" + this.p + ", poiBase64RemoveEnter=" + this.q + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.b.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.c.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.d.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.e.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.f);
        parcel.writeTypedList(this.g);
        if (this.h == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.h.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.i == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.i.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.j == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.j.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.k == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.k.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.l, i);
        parcel.writeParcelable(this.f11668m, i);
        parcel.writeStringList(this.n);
        if (this.o == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.o.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.p == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.p.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.q == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.q.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public final Boolean LIZ() {
        return this.b;
    }

    public final Boolean LIZIZ() {
        return this.c;
    }

    public final Boolean LIZJ() {
        return this.j;
    }

    public final Boolean LIZLLL() {
        return this.i;
    }

    public final Boolean LJ() {
        return this.h;
    }

    public final Boolean LJFF() {
        return this.o;
    }

    public final Boolean LJI() {
        return this.q;
    }

    public final Boolean LJII() {
        return this.k;
    }

    public final List<String> LJIIIIZZ() {
        return this.n;
    }

    public final List<PublishPageItem> LJIIIZ() {
        return this.g;
    }

    public final String LJIIJ() {
        return this.a;
    }

    public final String LJIIJJI() {
        return this.f;
    }

    public final Boolean LJIIL() {
        return this.p;
    }

    public final PoiVideoGeckoPrefetchConfig LJIILIIL() {
        return this.f11668m;
    }

    public final Boolean LJIILJJIL() {
        return this.e;
    }

    public final VideoPredownloadGeckoConfig LJIILL() {
        return this.l;
    }

    public PoiVideoSettingEntity() {
        this(null, Boolean.TRUE, Boolean.TRUE, Boolean.FALSE, Boolean.FALSE, null, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null, null, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
    }

    public PoiVideoSettingEntity(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        this(null, Boolean.TRUE, Boolean.TRUE, Boolean.FALSE, Boolean.FALSE, null, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null, null, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
        this.a = parcel.readString();
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.b = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.c = Boolean.valueOf(z2);
        }
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.d = Boolean.valueOf(z3);
        }
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            if (parcel.readByte() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.e = Boolean.valueOf(z4);
        }
        this.f = parcel.readString();
        this.g = parcel.createTypedArrayList(PublishPageItem.CREATOR);
        if (parcel.readByte() == 0) {
            this.h = null;
        } else {
            if (parcel.readByte() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.h = Boolean.valueOf(z5);
        }
        if (parcel.readByte() == 0) {
            this.i = null;
        } else {
            if (parcel.readByte() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.i = Boolean.valueOf(z6);
        }
        if (parcel.readByte() == 0) {
            this.j = null;
        } else {
            if (parcel.readByte() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.j = Boolean.valueOf(z7);
        }
        if (parcel.readByte() == 0) {
            this.k = null;
        } else {
            if (parcel.readByte() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.k = Boolean.valueOf(z8);
        }
        this.l = (VideoPredownloadGeckoConfig) parcel.readParcelable(VideoPredownloadGeckoConfig.class.getClassLoader());
        this.f11668m = (PoiVideoGeckoPrefetchConfig) parcel.readParcelable(PoiVideoGeckoPrefetchConfig.class.getClassLoader());
        this.n = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            this.o = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.o = Boolean.valueOf(z9);
        }
        if (parcel.readByte() == 0) {
            this.p = null;
        } else {
            if (parcel.readByte() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.p = Boolean.valueOf(z10);
        }
        if (parcel.readByte() == 0) {
            this.q = null;
        } else {
            this.q = Boolean.valueOf(parcel.readByte() != 0);
        }
    }

    public PoiVideoSettingEntity(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, List<PublishPageItem> list, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, VideoPredownloadGeckoConfig videoPredownloadGeckoConfig, PoiVideoGeckoPrefetchConfig poiVideoGeckoPrefetchConfig, List<String> list2, Boolean bool9, Boolean bool10, Boolean bool11) {
        this.a = str;
        this.b = bool;
        this.c = bool2;
        this.d = bool3;
        this.e = bool4;
        this.f = str2;
        this.g = list;
        this.h = bool5;
        this.i = bool6;
        this.j = bool7;
        this.k = bool8;
        this.l = videoPredownloadGeckoConfig;
        this.f11668m = poiVideoGeckoPrefetchConfig;
        this.n = list2;
        this.o = bool9;
        this.p = bool10;
        this.q = bool11;
    }
}
