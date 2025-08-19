package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FeedLiveShareContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("avatar_url_list")
    public List<? extends UrlModel> avatarUrlList;

    @SerializedName("owner_name")
    public String ownerName;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("room_owner_id")
    public String roomOwnerId;

    @SerializedName("room_owner_sec_id")
    public String roomOwnerSecId;

    @SerializedName("room_user_count")
    public int roomUserCount;

    @SerializedName("room_status")
    public int status;

    @SerializedName("room_type")
    public long roomType = 1;

    @SerializedName("link_days")
    public Long linkDays = 0L;

    @SerializedName("link_seconds")
    public Long linkSeconds = 0L;

    @JvmStatic
    public static final FeedLiveShareContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final List<UrlModel> getAvatarUrlList() {
        return this.avatarUrlList;
    }

    public final Long getLinkDays() {
        return this.linkDays;
    }

    public final Long getLinkSeconds() {
        return this.linkSeconds;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getRoomOwnerId() {
        return this.roomOwnerId;
    }

    public final String getRoomOwnerSecId() {
        return this.roomOwnerSecId;
    }

    public final long getRoomType() {
        return this.roomType;
    }

    public final int getRoomUserCount() {
        return this.roomUserCount;
    }

    public final int getStatus() {
        return this.status;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113f9e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void setAvatarUrlList(List<? extends UrlModel> list) {
        this.avatarUrlList = list;
    }

    public final void setLinkDays(Long l) {
        this.linkDays = l;
    }

    public final void setLinkSeconds(Long l) {
        this.linkSeconds = l;
    }

    public final void setOwnerName(String str) {
        this.ownerName = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setRoomOwnerId(String str) {
        this.roomOwnerId = str;
    }

    public final void setRoomOwnerSecId(String str) {
        this.roomOwnerSecId = str;
    }

    public final void setRoomType(long j) {
        this.roomType = j;
    }

    public final void setRoomUserCount(int i) {
        this.roomUserCount = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public static final class Companion {
        @JvmStatic
        public final FeedLiveShareContent fromSharePackage(SharePackage sharePackage) {
            int size;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            FeedLiveShareContent feedLiveShareContent = new FeedLiveShareContent();
            feedLiveShareContent.setRoomId(sharePackage.getIdentifier());
            feedLiveShareContent.setRoomOwnerId(sharePackage.getExtras().getString("live_id"));
            feedLiveShareContent.setRoomOwnerSecId(sharePackage.getExtras().getString("sec_user_id"));
            feedLiveShareContent.setOwnerName(sharePackage.getExtras().getString("author_name"));
            feedLiveShareContent.setRoomType(sharePackage.getExtras().getLong("feed_live_share_privacy", -1L));
            Serializable serializable = sharePackage.getExtras().getSerializable("avatar_list");
            try {
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.base.model.UrlModel>");
                feedLiveShareContent.setAvatarUrlList((List) serializable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.fee326", "fshpac", "java/lang/Exception", ProfileManager.VERSION);
                feedLiveShareContent.setAvatarUrlList(CollectionsKt__CollectionsKt.emptyList());
            }
            List<UrlModel> avatarUrlList = feedLiveShareContent.getAvatarUrlList();
            if (avatarUrlList != null) {
                size = avatarUrlList.size();
            } else {
                size = 0;
            }
            feedLiveShareContent.setRoomUserCount(size);
            return feedLiveShareContent;
        }
    }
}
