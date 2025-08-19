package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C0MXO;
import X.C1740710vI2;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ShareCloseFriendContent extends BaseContent implements C0MXO {
    public static final Companion Companion = new Companion();

    @SerializedName("content_name")
    public String contentName;

    @SerializedName("content_source")
    public String contentSource;

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("itemId")
    public String itemId;

    @SerializedName("item_mask_status")
    public int itemMaskStatus;

    @SerializedName("mask_url")
    public UrlModel maskUrl;

    @SerializedName("now_post_type")
    public int nowPostType;

    @SerializedName("publish_time")
    public long publishTimestamp;

    @SerializedName("secUID")
    public String secUid;

    @SerializedName("uid")
    public String uid;

    @SerializedName("cover_height")
    public int height = -1;

    @SerializedName("cover_width")
    public int width = -1;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra = new LinkedHashMap();

    @JvmStatic
    public static final ShareCloseFriendContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    @Override // X.C0MXO
    public float getMediaCoverHeight() {
        return this.height;
    }

    @Override // X.C0MXO
    public float getMediaCoverWidth() {
        return this.width;
    }

    public final String getContentName() {
        return this.contentName;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getItemMaskStatus() {
        return this.itemMaskStatus;
    }

    public final UrlModel getMaskUrl() {
        return this.maskUrl;
    }

    @Override // X.C0MXO
    public UrlModel getMediaCoverUrl() {
        return this.coverUrl;
    }

    public final int getNowPostType() {
        return this.nowPostType;
    }

    public final long getPublishTimestamp() {
        return this.publishTimestamp;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return getCloseFriendsMsgHint();
    }

    public final boolean isPic() {
        if (this.type == 10800) {
            return true;
        }
        return false;
    }

    public final String getShoutImPushType() {
        Integer intOrNull;
        String str;
        Map<String, String> map = this.extra;
        if (map != null && (str = map.get("cf_item_type")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        return PlatformAbility.LIZIZ.getMoment().LJIJJ(intOrNull);
    }

    public final boolean isMomentShout() {
        Integer intOrNull;
        String str;
        Map<String, String> map = this.extra;
        if (map != null && (str = map.get("cf_item_type")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        return PlatformAbility.LIZIZ.getMoment().LJJJJLL(intOrNull);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("close_friend");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putInt("moment_aweme_type", this.type);
        extras.putInt("aweme_height", this.height);
        extras.putInt("aweme_width", this.width);
        extras.putString("aid", this.itemId);
        extras.putString("user_id", this.uid);
        extras.putString("sec_user_id", this.secUid);
        extras.putSerializable("video_cover", this.coverUrl);
        extras.putString("author_name", this.contentName);
        extras.putString("content_source", this.contentSource);
        extras.putInt("now_post_type", this.nowPostType);
        Map<String, String> mapEmptyMap = this.extra;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        extras.putSerializable("close_friend_extra", new HashMap(mapEmptyMap));
        return sharePackageLIZ;
    }

    public final String getCloseFriendsMsgHint() throws Resources.NotFoundException {
        if (isMomentShout()) {
            if (IMShareMsgHintV2OptExp.LIZ()) {
                Resources resources = C1740710vI2.LIZJ().getResources();
                PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                String string = resources.getString(R.string.__res_0x7f111320, "喊话");
                Intrinsics.checkNotNull(string);
                return string;
            }
            Resources resources2 = C1740710vI2.LIZJ().getResources();
            PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
            String string2 = resources2.getString(R.string.__res_0x7f11131f, "喊话");
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (IMShareMsgHintV2OptExp.LIZ()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            return platformAbility.getBrand().getString(R.string.__res_0x7f11131e, platformAbility.getBrand().getDefaultMapForMoment());
        }
        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
        return platformAbility2.getBrand().getString(R.string.__res_0x7f11131d, platformAbility2.getBrand().getDefaultMapForMoment());
    }

    public final void setContentName(String str) {
        this.contentName = str;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setItemMaskStatus(int i) {
        this.itemMaskStatus = i;
    }

    public final void setMaskUrl(UrlModel urlModel) {
        this.maskUrl = urlModel;
    }

    public final void setNowPostType(int i) {
        this.nowPostType = i;
    }

    public final void setPublishTimestamp(long j) {
        this.publishTimestamp = j;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) throws Resources.NotFoundException {
        if (isMomentShout()) {
            if (i != 0) {
                Resources resources = C1740710vI2.LIZJ().getResources();
                PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                String string = resources.getString(R.string.__res_0x7f111320, "喊话");
                Intrinsics.checkNotNull(string);
                return string;
            }
            Resources resources2 = C1740710vI2.LIZJ().getResources();
            PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
            String string2 = resources2.getString(R.string.__res_0x7f11131f, "喊话");
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (i != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            return platformAbility.getBrand().getString(R.string.__res_0x7f11131e, platformAbility.getBrand().getDefaultMapForMoment());
        }
        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
        return platformAbility2.getBrand().getString(R.string.__res_0x7f11131d, platformAbility2.getBrand().getDefaultMapForMoment());
    }

    public static final class Companion {
        @JvmStatic
        public final ShareCloseFriendContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareCloseFriendContent shareCloseFriendContent = new ShareCloseFriendContent();
            shareCloseFriendContent.type = sharePackage.getExtras().getInt("moment_aweme_type", 10800);
            shareCloseFriendContent.setHeight(sharePackage.getExtras().getInt("aweme_height", -1));
            shareCloseFriendContent.setWidth(sharePackage.getExtras().getInt("aweme_width", -1));
            shareCloseFriendContent.setItemId(sharePackage.getExtras().getString("aid", ""));
            shareCloseFriendContent.setUid(sharePackage.getExtras().getString("user_id", ""));
            shareCloseFriendContent.setSecUid(sharePackage.getExtras().getString("sec_user_id", ""));
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            Map<String, String> map = null;
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            shareCloseFriendContent.setCoverUrl(urlModel);
            shareCloseFriendContent.setContentName(sharePackage.getExtras().getString("author_name", ""));
            shareCloseFriendContent.setContentSource(sharePackage.getExtras().getString("content_source", ""));
            shareCloseFriendContent.setNowPostType(sharePackage.getExtras().getInt("now_post_type", -1));
            Serializable serializable2 = sharePackage.getExtras().getSerializable("close_friend_extra");
            if (serializable2 instanceof Map) {
                map = (Map) serializable2;
            }
            shareCloseFriendContent.setExtra(map);
            return shareCloseFriendContent;
        }
    }
}
