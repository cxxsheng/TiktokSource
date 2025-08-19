package com.ss.android.ugc.aweme.setting.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.model.PrivacyListSettingInfoModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivacySettingInfoResponse extends BaseResponse {

    @SerializedName("block_list_settings")
    public final PrivacyListSettingInfoModel a;

    @SerializedName("not_show_list_settings")
    public final PrivacyListSettingInfoModel b;

    @SerializedName("not_see_list_settings")
    public final PrivacyListSettingInfoModel c;

    @SerializedName("recent_dislike_list_settings")
    public final PrivacyListSettingInfoModel d;

    @SerializedName("not_show_24story_list_settings")
    public final PrivacyListSettingInfoModel e;

    @SerializedName("not_see_24story_list_settings")
    public final PrivacyListSettingInfoModel f;

    @SerializedName("not_show_include_24story_list_settings")
    public final PrivacyListSettingInfoModel g;

    @SerializedName("not_see_include_24story_list_settings")
    public final PrivacyListSettingInfoModel h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacySettingInfoResponse)) {
            return false;
        }
        PrivacySettingInfoResponse privacySettingInfoResponse = (PrivacySettingInfoResponse) obj;
        return Intrinsics.areEqual(this.a, privacySettingInfoResponse.a) && Intrinsics.areEqual(this.b, privacySettingInfoResponse.b) && Intrinsics.areEqual(this.c, privacySettingInfoResponse.c) && Intrinsics.areEqual(this.d, privacySettingInfoResponse.d) && Intrinsics.areEqual(this.e, privacySettingInfoResponse.e) && Intrinsics.areEqual(this.f, privacySettingInfoResponse.f) && Intrinsics.areEqual(this.g, privacySettingInfoResponse.g) && Intrinsics.areEqual(this.h, privacySettingInfoResponse.h);
    }

    public final int hashCode() {
        PrivacyListSettingInfoModel privacyListSettingInfoModel = this.a;
        int iHashCode = (privacyListSettingInfoModel == null ? 0 : privacyListSettingInfoModel.hashCode()) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel2 = this.b;
        int iHashCode2 = (iHashCode + (privacyListSettingInfoModel2 == null ? 0 : privacyListSettingInfoModel2.hashCode())) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel3 = this.c;
        int iHashCode3 = (iHashCode2 + (privacyListSettingInfoModel3 == null ? 0 : privacyListSettingInfoModel3.hashCode())) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel4 = this.d;
        int iHashCode4 = (iHashCode3 + (privacyListSettingInfoModel4 == null ? 0 : privacyListSettingInfoModel4.hashCode())) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel5 = this.e;
        int iHashCode5 = (iHashCode4 + (privacyListSettingInfoModel5 == null ? 0 : privacyListSettingInfoModel5.hashCode())) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel6 = this.f;
        int iHashCode6 = (iHashCode5 + (privacyListSettingInfoModel6 == null ? 0 : privacyListSettingInfoModel6.hashCode())) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel7 = this.g;
        int iHashCode7 = (iHashCode6 + (privacyListSettingInfoModel7 == null ? 0 : privacyListSettingInfoModel7.hashCode())) * 31;
        PrivacyListSettingInfoModel privacyListSettingInfoModel8 = this.h;
        return iHashCode7 + (privacyListSettingInfoModel8 != null ? privacyListSettingInfoModel8.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacySettingInfoResponse(blockListSettingInfo=");
        sb.append(this.a);
        sb.append(", canNotSeeListSettingInfo=");
        sb.append(this.b);
        sb.append(", NotSeeHimListSettingInfo=");
        sb.append(this.c);
        sb.append(", recentRemovedFriendListSettingInfo=");
        sb.append(this.d);
        sb.append(", notShow24StoryListSettingInfo=");
        sb.append(this.e);
        sb.append(", notSee24StoryListSettingInfo=");
        sb.append(this.f);
        sb.append(", notShowInclude24StoryListSettingInfo=");
        sb.append(this.g);
        sb.append(", notSeeInclude24StoryListSettingInfo=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PrivacyListSettingInfoModel LJJLIIIJLJLI() {
        return this.a;
    }

    public final PrivacyListSettingInfoModel LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final PrivacyListSettingInfoModel LJJLIIJ() {
        return this.f;
    }

    public final PrivacyListSettingInfoModel LJJLJ() {
        return this.c;
    }

    public final PrivacyListSettingInfoModel LJJLJLI() {
        return this.h;
    }

    public final PrivacyListSettingInfoModel LJJLL() {
        return this.e;
    }

    public final PrivacyListSettingInfoModel LJJZ() {
        return this.g;
    }

    public final PrivacyListSettingInfoModel LJJZZI() {
        return this.d;
    }

    public PrivacySettingInfoResponse(PrivacyListSettingInfoModel privacyListSettingInfoModel, PrivacyListSettingInfoModel privacyListSettingInfoModel2, PrivacyListSettingInfoModel privacyListSettingInfoModel3, PrivacyListSettingInfoModel privacyListSettingInfoModel4, PrivacyListSettingInfoModel privacyListSettingInfoModel5, PrivacyListSettingInfoModel privacyListSettingInfoModel6, PrivacyListSettingInfoModel privacyListSettingInfoModel7, PrivacyListSettingInfoModel privacyListSettingInfoModel8) {
        this.a = privacyListSettingInfoModel;
        this.b = privacyListSettingInfoModel2;
        this.c = privacyListSettingInfoModel3;
        this.d = privacyListSettingInfoModel4;
        this.e = privacyListSettingInfoModel5;
        this.f = privacyListSettingInfoModel6;
        this.g = privacyListSettingInfoModel7;
        this.h = privacyListSettingInfoModel8;
    }
}
