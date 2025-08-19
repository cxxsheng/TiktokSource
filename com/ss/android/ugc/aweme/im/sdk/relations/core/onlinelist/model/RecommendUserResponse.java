package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes31.dex */
public final class RecommendUserResponse extends BaseResponse {
    public static final Parcelable.Creator<RecommendUserResponse> CREATOR = new C445510HSg(RecommendUserResponse.class);

    @SerializedName("display_icon")
    public int a;

    @SerializedName("friends")
    public List<? extends RecommendFriendsInfo> b;

    @SerializedName("promot")
    public PromotInfo c;

    @SerializedName("filter_list")
    public List<TopOnlineListFilterInfo> d;

    @SerializedName("school_info")
    public SchoolInfo e;

    @SerializedName("recommend_group_info")
    public RecommendGroupInfo f;

    @SerializedName("biz_extra")
    public Map<String, String> g;

    @SerializedName("ch_list")
    public List<ChallengeInfo> h;

    @SerializedName("business")
    public final List<IconInfo> i;

    @SerializedName("get_function_icon_err")
    public final boolean j;

    @SerializedName("virtual_avatar_host")
    public VirtualAvatarHost k;

    @SerializedName("update_active_timestamp")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("not_show_user")
    public final ReduceRecommendInfo f10813m;

    @SerializedName("friends_basic_dot")
    public final Map<String, DotInfo> n;

    @SerializedName("cf_unread_count")
    public final Integer o;

    @SerializedName("pitaya_skii_demotion")
    public final boolean p;

    @SerializedName("log_pb")
    public final LogPbBean q;

    public final void LJJZZI() {
        this.e = null;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeTypedList(this.d);
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
        parcel.writeMap(this.g);
        parcel.writeTypedList(this.h);
        parcel.writeTypedList(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.k, i);
        parcel.writeLong(this.l);
        parcel.writeParcelable(this.f10813m, i);
        parcel.writeMap(this.n);
        if (this.o == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.o.intValue());
        }
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.q, i);
    }

    public final Map<String, String> LJJLIIIJLJLI() {
        return this.g;
    }

    public final List<IconInfo> LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final Map<String, DotInfo> LJJLIIJ() {
        return this.n;
    }

    public final PromotInfo LJJLJ() {
        return this.c;
    }

    public final SchoolInfo LJJLJLI() {
        return this.e;
    }

    public final VirtualAvatarHost LJJLL() {
        return this.k;
    }

    public final List<TopOnlineListFilterInfo> getFilterList() {
        return this.d;
    }

    public final List<RecommendFriendsInfo> getFriends() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.q;
    }

    public final ReduceRecommendInfo getNotShowUser() {
        return this.f10813m;
    }

    public final long getUpdateActiveTimeStamp() {
        return this.l;
    }

    public RecommendUserResponse() {
        this.g = new LinkedHashMap();
    }

    public final void LJJZ(List<? extends RecommendFriendsInfo> list) {
        this.b = list;
    }

    public RecommendUserResponse(Parcel parcel) {
        boolean z;
        Integer numValueOf;
        super(parcel);
        this.g = new LinkedHashMap();
        this.a = parcel.readInt();
        this.b = parcel.createTypedArrayList(RecommendFriendsInfo.CREATOR);
        this.c = (PromotInfo) parcel.readParcelable(PromotInfo.class.getClassLoader());
        this.d = parcel.createTypedArrayList(TopOnlineListFilterInfo.CREATOR);
        this.e = (SchoolInfo) parcel.readParcelable(SchoolInfo.class.getClassLoader());
        this.f = (RecommendGroupInfo) parcel.readParcelable(RecommendGroupInfo.class.getClassLoader());
        this.g = parcel.readHashMap(RecommendUserResponse.class.getClassLoader());
        this.h = parcel.createTypedArrayList(ChallengeInfo.CREATOR);
        this.i = parcel.createTypedArrayList(IconInfo.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.k = (VirtualAvatarHost) parcel.readParcelable(VirtualAvatarHost.class.getClassLoader());
        this.l = parcel.readLong();
        this.f10813m = (ReduceRecommendInfo) parcel.readParcelable(ReduceRecommendInfo.class.getClassLoader());
        this.n = parcel.readHashMap(RecommendUserResponse.class.getClassLoader());
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.o = numValueOf;
        this.p = parcel.readByte() != 0;
        this.q = (LogPbBean) parcel.readParcelable(LogPbBean.class.getClassLoader());
    }
}
