package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C0FF8;
import X.C1754620veT;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.IMColorEmotionItem;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class RecommendFriendsInfo extends BaseInfo {
    public static final Parcelable.Creator<RecommendFriendsInfo> CREATOR = new C445510HSg(RecommendFriendsInfo.class);

    @SerializedName("url")
    public String b;

    @SerializedName("name")
    public String c;

    @SerializedName("uid")
    public long d;

    @SerializedName("sec_uid")
    public String e;

    @SerializedName("conversation_id")
    public String f;

    @SerializedName("active_time")
    public long g;

    @SerializedName("conv_type")
    public int h;

    @SerializedName("conv_active_info")
    public GroupActiveInfo i;

    @SerializedName("is_wish")
    public boolean j;

    @SerializedName("sub_icon")
    public RecommendFriendSubIcon k;

    @SerializedName("color_emotion")
    public IMColorEmotionItem l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("virtual_avatar")
    public VirtualAvatarGuest f10811m;

    @SerializedName("moment")
    public Moment n;

    @SerializedName("together_info")
    public ShareFeed o;

    @SerializedName("is_mention_user")
    public boolean p;

    @SerializedName("is_share_user")
    public boolean q;

    @SerializedName("color_ring_info")
    public ColorRingInfo r;

    @SerializedName("friend_unread_background")
    public FriendUnreadBackground s;

    /* renamed from: t, reason: collision with root package name */
    public transient boolean f10812t;
    public transient boolean u;
    public transient String v;
    public transient String w;
    public transient boolean x;
    public transient Boolean y;

    public final void LJJIII() {
        this.j = false;
    }

    public final void LJJIIZ() {
        this.n = null;
    }

    public final void LJJIJIIJI() {
        this.o = null;
    }

    public final void LJJIJIIJIL() {
        this.k = null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long LJ() {
        return this.g;
    }

    public final ColorRingInfo LJFF() {
        return this.r;
    }

    public final int LJI() {
        return this.h;
    }

    public final String LJII() {
        return this.f;
    }

    public final FriendUnreadBackground LJIIIIZZ() {
        return this.s;
    }

    public final GroupActiveInfo LJIIIZ() {
        return this.i;
    }

    public final String LJIIL() {
        return this.e;
    }

    public final ShareFeed LJIILIIL() {
        return this.o;
    }

    public final RecommendFriendSubIcon LJIILJJIL() {
        return this.k;
    }

    public final long LJIILL() {
        return this.d;
    }

    public final String LJIIZILJ() {
        return this.b;
    }

    public final VirtualAvatarGuest LJIJ() {
        return this.f10811m;
    }

    public final boolean LJIJI() {
        return this.j;
    }

    public final boolean LJIJJ() {
        return this.j;
    }

    public final boolean LJJ() {
        return this.p;
    }

    public final boolean LJJI() {
        return this.q;
    }

    public final String getName() {
        return this.c;
    }

    public final boolean LJJIFFI() {
        if (this.h == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIJJLI() {
        if (this.h == 2) {
            return true;
        }
        return false;
    }

    public RecommendFriendsInfo() {
        this.e = "";
        this.h = 1;
        this.v = "";
        this.w = "";
        this.y = Boolean.FALSE;
    }

    public final boolean LJIL() {
        String strLJFF;
        RecommendFriendSubIcon recommendFriendSubIcon = this.k;
        Integer numLJI = null;
        if (recommendFriendSubIcon != null) {
            strLJFF = recommendFriendSubIcon.LJFF();
        } else {
            strLJFF = null;
        }
        RecommendFriendSubIcon recommendFriendSubIcon2 = this.k;
        if (recommendFriendSubIcon2 != null) {
            numLJI = recommendFriendSubIcon2.LJI();
        }
        if (!TextUtils.isEmpty(strLJFF) && numLJI != null && numLJI.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.g);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final TopRecommendUserModel LJJIL() {
        long jLongValue;
        UserVirtualCharacterStruct userVirtualCharacterStructLIZ = null;
        TopRecommendUserModel topRecommendUserModel = new TopRecommendUserModel(null, null, "", null, false, false, null, null, null);
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        String str = this.e;
        if (str == null) {
            str = "";
        }
        Long lLJIIJ = UserActiveStatusManager.LJIIJ(str);
        if (lLJIIJ != null) {
            jLongValue = lLJIIJ.longValue();
        } else {
            jLongValue = 0;
        }
        topRecommendUserModel.setActive(((Boolean) UserActiveStatusManager.LJJII(jLongValue).getFirst()).booleanValue());
        topRecommendUserModel.setColorEmotion(this.l);
        topRecommendUserModel.setConversationId(this.f);
        topRecommendUserModel.setBirthday(this.j);
        topRecommendUserModel.setName(this.c);
        topRecommendUserModel.setSecUid(this.e);
        VirtualAvatarGuest virtualAvatarGuest = this.f10811m;
        UserVirtualEmotionStruct userVirtualEmotionStructLIZIZ = null;
        if (virtualAvatarGuest != null) {
            userVirtualCharacterStructLIZ = virtualAvatarGuest.LIZ();
        }
        topRecommendUserModel.setVirtualAvatar(userVirtualCharacterStructLIZ);
        VirtualAvatarGuest virtualAvatarGuest2 = this.f10811m;
        if (virtualAvatarGuest2 != null) {
            userVirtualEmotionStructLIZIZ = virtualAvatarGuest2.LIZIZ();
        }
        topRecommendUserModel.setVirtualEmotion(userVirtualEmotionStructLIZIZ);
        topRecommendUserModel.setUrl(this.b);
        return topRecommendUserModel;
    }

    public final void LJJII(long j) {
        this.g = j;
    }

    public final void LJJIIJ(String str) {
        this.f = str;
    }

    public final void LJJIIJZLJL(GroupActiveInfo groupActiveInfo) {
        this.i = groupActiveInfo;
    }

    public final void LJJIIZI(String str) {
        this.c = str;
    }

    public final void LJJIJ(String str) {
        this.e = str;
    }

    public final void LJJIJIL(long j) {
        this.d = j;
    }

    public final void LJJIJL(String str) {
        this.b = str;
    }

    public final void LJJIJLIJ(VirtualAvatarGuest virtualAvatarGuest) {
        this.f10811m = virtualAvatarGuest;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public boolean LIZIZ(Object obj) {
        if ((obj instanceof RecommendFriendsInfo) && Intrinsics.areEqual(this.e, ((RecommendFriendsInfo) obj).e)) {
            return true;
        }
        return false;
    }

    public final IMUser LJIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String strLJIILLIIL = LJIILLIIL(true);
        if (strLJIILLIIL.length() == 0) {
            return null;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strLJIILLIIL;
        userRequestParam.LIZIZ = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(source);
        sb.append("-RecommendFriendsInfo-getIMUser");
        c0ff8.LIZJ(StringBuilderCache.release(sb));
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        return IMUserRepository.LJJIFFI(c0ff8.LIZ);
    }

    public final IMUser LJIIJJI(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String strLJIILLIIL = LJIILLIIL(false);
        if (strLJIILLIIL.length() == 0) {
            return null;
        }
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strLJIILLIIL;
        userRequestParam.LIZIZ = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(source);
        sb.append("-RecommendFriendsInfo-getIMUser");
        c0ff8.LIZJ(StringBuilderCache.release(sb));
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        return IMUserRepository.LJJ(c0ff8.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public boolean LIZ(Object obj) {
        if (obj instanceof RecommendFriendsInfo) {
            RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) obj;
            if (Intrinsics.areEqual(this.v, recommendFriendsInfo.v) && Intrinsics.areEqual(this.b, recommendFriendsInfo.b) && Intrinsics.areEqual(this.c, recommendFriendsInfo.c) && Intrinsics.areEqual(this.e, recommendFriendsInfo.e) && Intrinsics.areEqual(this.f, recommendFriendsInfo.f) && this.g == recommendFriendsInfo.g && this.x == recommendFriendsInfo.x && LIZLLL(this.k, recommendFriendsInfo.k) && LIZLLL(this.f10811m, recommendFriendsInfo.f10811m) && LIZLLL(this.r, recommendFriendsInfo.r) && LIZLLL(this.s, recommendFriendsInfo.s)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZJ(RecommendFriendsInfo recommendFriendsInfo) {
        Intrinsics.checkNotNullParameter(recommendFriendsInfo, "recommendFriendsInfo");
        this.b = recommendFriendsInfo.b;
        this.v = recommendFriendsInfo.v;
        this.c = recommendFriendsInfo.c;
        this.d = recommendFriendsInfo.d;
        this.e = recommendFriendsInfo.e;
        this.f = recommendFriendsInfo.f;
        this.g = recommendFriendsInfo.g;
        this.i = recommendFriendsInfo.i;
        this.h = recommendFriendsInfo.h;
        this.j = recommendFriendsInfo.j;
        this.k = recommendFriendsInfo.k;
        this.l = recommendFriendsInfo.l;
        this.n = recommendFriendsInfo.n;
        this.o = recommendFriendsInfo.o;
        this.f10811m = recommendFriendsInfo.f10811m;
        this.q = recommendFriendsInfo.q;
        this.p = recommendFriendsInfo.p;
        this.r = recommendFriendsInfo.r;
        this.s = recommendFriendsInfo.s;
    }

    public final String LJIILLIIL(boolean z) {
        UserRequestParam.Scene scene;
        String uid;
        if (this.d > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RecommendFriendsInfo#getUid by uid field, uid=");
            sb.append(this.d);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return String.valueOf(this.d);
        }
        long jLJ = C1754620veT.LJ(this.f);
        if (jLJ > 0) {
            uid = String.valueOf(jLJ);
        } else {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.e;
            if (z) {
                scene = UserRequestParam.Scene.CACHE_DB;
            } else {
                scene = UserRequestParam.Scene.CACHE;
            }
            c0ff8.LIZIZ(scene);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "RecommendFriendInfo-getUid";
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
            if (iMUserLJJIFFI != null) {
                uid = iMUserLJJIFFI.getUid();
            }
            return "";
        }
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public RecommendFriendsInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.e = "";
        this.h = 1;
        this.v = "";
        this.w = "";
        this.y = Boolean.FALSE;
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readLong();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readLong();
        this.h = parcel.readInt();
        this.i = (GroupActiveInfo) parcel.readParcelable(GroupActiveInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.k = (RecommendFriendSubIcon) parcel.readParcelable(RecommendFriendSubIcon.class.getClassLoader());
        this.l = (IMColorEmotionItem) parcel.readParcelable(IMColorEmotionItem.class.getClassLoader());
        this.f10811m = (VirtualAvatarGuest) parcel.readParcelable(VirtualAvatarGuest.class.getClassLoader());
        this.n = (Moment) parcel.readParcelable(Moment.class.getClassLoader());
        this.o = (ShareFeed) parcel.readParcelable(ShareFeed.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p = z2;
        this.q = parcel.readByte() != 0;
        this.r = (ColorRingInfo) parcel.readParcelable(ColorRingInfo.class.getClassLoader());
        this.s = (FriendUnreadBackground) parcel.readParcelable(FriendUnreadBackground.class.getClassLoader());
    }

    public static boolean LIZLLL(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeLong(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeLong(this.g);
        parcel.writeInt(this.h);
        parcel.writeParcelable(this.i, i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.k, i);
        parcel.writeParcelable(this.l, i);
        parcel.writeParcelable(this.f10811m, i);
        parcel.writeParcelable(this.n, i);
        parcel.writeParcelable(this.o, i);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.r, i);
        parcel.writeParcelable(this.s, i);
    }
}
