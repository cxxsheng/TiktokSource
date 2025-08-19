package com.ss.android.ugc.aweme.face2face.event;

import X.C1362160lRT;
import X.C1381620lwr;
import X.C1381850lxE;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FaceAdvertisementActivityInfo extends BaseResponse {

    @SerializedName("activity_id")
    public final String a;

    @SerializedName("activity_name")
    public final String b;

    @SerializedName("emoji_url")
    public final List<String> c;

    @SerializedName("intro_emoji_url")
    public final List<String> d;

    @SerializedName("emoji_switch")
    public final int e;

    @SerializedName("activity_info")
    public final String f;

    @SerializedName("banner_info")
    public final C1362160lRT g;

    @SerializedName("follow_btn_txt")
    public final C1381850lxE h;

    @SerializedName("emoji_animate")
    public final C1381620lwr i;

    @SerializedName("group_desc")
    public final String j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Face2FaceAdvertisementActivityInfo)) {
            return false;
        }
        Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = (Face2FaceAdvertisementActivityInfo) obj;
        return Intrinsics.areEqual(this.a, face2FaceAdvertisementActivityInfo.a) && Intrinsics.areEqual(this.b, face2FaceAdvertisementActivityInfo.b) && Intrinsics.areEqual(this.c, face2FaceAdvertisementActivityInfo.c) && Intrinsics.areEqual(this.d, face2FaceAdvertisementActivityInfo.d) && this.e == face2FaceAdvertisementActivityInfo.e && Intrinsics.areEqual(this.f, face2FaceAdvertisementActivityInfo.f) && Intrinsics.areEqual(this.g, face2FaceAdvertisementActivityInfo.g) && Intrinsics.areEqual(this.h, face2FaceAdvertisementActivityInfo.h) && Intrinsics.areEqual(this.i, face2FaceAdvertisementActivityInfo.i) && Intrinsics.areEqual(this.j, face2FaceAdvertisementActivityInfo.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.d;
        int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.e) * 31;
        String str3 = this.f;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1362160lRT c1362160lRT = this.g;
        int iHashCode6 = (iHashCode5 + (c1362160lRT == null ? 0 : c1362160lRT.hashCode())) * 31;
        C1381850lxE c1381850lxE = this.h;
        int iHashCode7 = (iHashCode6 + (c1381850lxE == null ? 0 : c1381850lxE.hashCode())) * 31;
        C1381620lwr c1381620lwr = this.i;
        int iHashCode8 = (iHashCode7 + (c1381620lwr == null ? 0 : c1381620lwr.hashCode())) * 31;
        String str4 = this.j;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Face2FaceAdvertisementActivityInfo(activity_id=");
        sb.append(this.a);
        sb.append(", activity_name=");
        sb.append(this.b);
        sb.append(", emoji_url=");
        sb.append(this.c);
        sb.append(", intro_emoji_url=");
        sb.append(this.d);
        sb.append(", emoji_switch=");
        sb.append(this.e);
        sb.append(", activity_info=");
        sb.append(this.f);
        sb.append(", banner_info=");
        sb.append(this.g);
        sb.append(", follow_btn_txt=");
        sb.append(this.h);
        sb.append(", emoji_animate=");
        sb.append(this.i);
        sb.append(", groupDesc=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final String LJJLIIJ() {
        return this.b;
    }

    public final C1362160lRT LJJLJ() {
        return this.g;
    }

    public final C1381620lwr LJJLJLI() {
        return this.i;
    }

    public final int LJJLL() {
        return this.e;
    }

    public final List<String> LJJZ() {
        return this.c;
    }

    public final C1381850lxE LJJZZI() {
        return this.h;
    }

    public final String LJJZZIII() {
        return this.j;
    }

    public final List<String> LJLI() {
        return this.d;
    }

    public Face2FaceAdvertisementActivityInfo() {
        this(null, null, null, null, -1, null, null, null, null, null);
    }

    public Face2FaceAdvertisementActivityInfo(String str, String str2, List<String> list, List<String> list2, int i, String str3, C1362160lRT c1362160lRT, C1381850lxE c1381850lxE, C1381620lwr c1381620lwr, String str4) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = list2;
        this.e = i;
        this.f = str3;
        this.g = c1362160lRT;
        this.h = c1381850lxE;
        this.i = c1381620lwr;
        this.j = str4;
    }
}
