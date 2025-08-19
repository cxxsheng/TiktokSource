package com.ss.android.ugc.aweme.poi.photopage.model;

import X.C207623166g;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AlbumStruct extends BaseResponse {

    @SerializedName("tab_info")
    public final List<TabInfo> a;

    @SerializedName("category_info")
    public final AlbumPageInfo b;

    @SerializedName("photos_report_schema")
    public final String c;

    @SerializedName("gallery_header_lynx_schema")
    public final String d;

    @SerializedName("gallery_bottom_lynx_schema")
    public final String e;

    @SerializedName("max_report_number")
    public Integer f;

    @SerializedName("lynx_top_bar_url")
    public String g;

    @SerializedName("lynx_top_bar_data")
    public String h;

    @SerializedName("lynx_bottom_bar_url")
    public String i;

    @SerializedName("lynx_bottom_bar_data")
    public String j;

    @SerializedName("hide_album_upload_button")
    public boolean k;

    @SerializedName("page_type_info")
    public List<Object> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("video_struct")
    public List<C207623166g> f11735m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumStruct)) {
            return false;
        }
        AlbumStruct albumStruct = (AlbumStruct) obj;
        return Intrinsics.areEqual(this.a, albumStruct.a) && Intrinsics.areEqual(this.b, albumStruct.b) && Intrinsics.areEqual(this.c, albumStruct.c) && Intrinsics.areEqual(this.d, albumStruct.d) && Intrinsics.areEqual(this.e, albumStruct.e) && Intrinsics.areEqual(this.f, albumStruct.f) && Intrinsics.areEqual(this.g, albumStruct.g) && Intrinsics.areEqual(this.h, albumStruct.h) && Intrinsics.areEqual(this.i, albumStruct.i) && Intrinsics.areEqual(this.j, albumStruct.j) && this.k == albumStruct.k && Intrinsics.areEqual(this.l, albumStruct.l) && Intrinsics.areEqual(this.f11735m, albumStruct.f11735m);
    }

    public final int hashCode() {
        List<TabInfo> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        AlbumPageInfo albumPageInfo = this.b;
        int iHashCode2 = (iHashCode + (albumPageInfo == null ? 0 : albumPageInfo.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode10 = (((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.k ? 1231 : 1237)) * 31;
        List<Object> list2 = this.l;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C207623166g> list3 = this.f11735m;
        return iHashCode11 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return "AlbumStruct(tabInfo=" + this.a + ", albumInfo=" + this.b + ", photosReportSchema=" + this.c + ", galleryHeaderLynx=" + this.d + ", galleryBottomLynx=" + this.e + ", maxErrorPhotoNum=" + this.f + ", topLynxUrl=" + this.g + ", topLynxData=" + this.h + ", bottomLynxUrl=" + this.i + ", bottomLynxData=" + this.j + ", hideAlbumUploadButton=" + this.k + ", pageTypeInfo=" + this.l + ", videoStruct=" + this.f11735m + ')';
    }

    public final AlbumPageInfo LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.j;
    }

    public final String LJJLIIJ() {
        return this.i;
    }

    public final String LJJLJ() {
        return this.e;
    }

    public final String LJJLJLI() {
        return this.d;
    }

    public final boolean LJJLL() {
        return this.k;
    }

    public final Integer LJJZ() {
        return this.f;
    }

    public final String LJJZZI() {
        return this.c;
    }

    public final List<TabInfo> LJJZZIII() {
        return this.a;
    }

    public final String LJLI() {
        return this.h;
    }

    public final String LJLIIL() {
        return this.g;
    }

    public final List<C207623166g> LJLIL() {
        return this.f11735m;
    }

    public AlbumStruct() {
        this(null, null, null, null, null, 5, null, null, null, null, false, null, null);
    }

    public AlbumStruct(List<TabInfo> list, AlbumPageInfo albumPageInfo, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, boolean z, List<Object> list2, List<C207623166g> list3) {
        this.a = list;
        this.b = albumPageInfo;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = num;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = z;
        this.l = list2;
        this.f11735m = list3;
    }
}
