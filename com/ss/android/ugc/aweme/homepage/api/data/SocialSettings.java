package com.ss.android.ugc.aweme.homepage.api.data;

import X.C02ZX;
import X.C650802Zb;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SocialSettings extends BaseResponse {

    @SerializedName("enable_landing_v1")
    public final boolean a;

    @SerializedName("landing_tab_v2")
    public final String b;

    @SerializedName("landing_to_nearby")
    public final boolean c;

    @SerializedName("nearby_post_icon_url")
    public final UrlModel d;

    @SerializedName("nearby_bubble_icon_url")
    public final UrlModel e;

    @SerializedName("nearby_post_text")
    public final String f;

    @SerializedName("is_hometown")
    public final boolean g;

    @SerializedName("resource_groups")
    public final C02ZX h;

    @SerializedName("user_type")
    public final int i;

    @SerializedName("nearby_dot_info")
    public final List<NearbyTabDotInfo> j;

    @SerializedName("cache_cfg")
    public final C650802Zb k;

    @SerializedName("follow_feed_scuttle_unfold_type")
    public final int l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialSettings)) {
            return false;
        }
        SocialSettings socialSettings = (SocialSettings) obj;
        return this.a == socialSettings.a && Intrinsics.areEqual(this.b, socialSettings.b) && this.c == socialSettings.c && Intrinsics.areEqual(this.d, socialSettings.d) && Intrinsics.areEqual(this.e, socialSettings.e) && Intrinsics.areEqual(this.f, socialSettings.f) && this.g == socialSettings.g && Intrinsics.areEqual(this.h, socialSettings.h) && this.i == socialSettings.i && Intrinsics.areEqual(this.j, socialSettings.j) && Intrinsics.areEqual(this.k, socialSettings.k) && this.l == socialSettings.l;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        String str = this.b;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
        UrlModel urlModel = this.d;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.e;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.g ? 1231 : 1237)) * 31;
        C02ZX c02zx = this.h;
        int iHashCode5 = (((iHashCode4 + (c02zx == null ? 0 : c02zx.hashCode())) * 31) + this.i) * 31;
        List<NearbyTabDotInfo> list = this.j;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        C650802Zb c650802Zb = this.k;
        return ((iHashCode6 + (c650802Zb != null ? c650802Zb.hashCode() : 0)) * 31) + this.l;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return "SocialSettings(enableLandingV1=" + this.a + ", landingTabV2=" + this.b + ", landingToNearby=" + this.c + ", nearbyPostIconUrl=" + this.d + ", nearbyBubbleIconUrl=" + this.e + ", nearbyPostText=" + this.f + ", isHometown=" + this.g + ", resourceGroup=" + this.h + ", userType=" + this.i + ", nearbyDotInfo=" + this.j + ", feedCacheCfg=" + this.k + ", followSkylightFoldStrategy=" + this.l + ')';
    }

    public SocialSettings(boolean z, String str, boolean z2, UrlModel urlModel, UrlModel urlModel2, String str2, boolean z3, C02ZX c02zx, int i, List<NearbyTabDotInfo> list, C650802Zb c650802Zb, int i2) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = urlModel;
        this.e = urlModel2;
        this.f = str2;
        this.g = z3;
        this.h = c02zx;
        this.i = i;
        this.j = list;
        this.k = c650802Zb;
        this.l = i2;
    }
}
