package com.ss.android.ugc.aweme.openplatform.settings;

import X.C0LCV;
import X.C0LCW;
import X.C0LDN;
import X.C0LEH;
import X.C0LEJ;
import X.C544190LFu;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareConfigBean {

    @SerializedName("back_config")
    public final C544190LFu backConfig;

    @SerializedName("composer_client_key_black_list")
    public final List<String> composerClientKeyBlackList;

    @SerializedName("convert_uri_to_real_path_config")
    public final C0LDN convertUriToRealPathConfig;

    @SerializedName("get_mime_content_timeout")
    public final int getMimeContentTimeout;

    @SerializedName("h5_share")
    public final H5Share h5Share;

    @SerializedName("jsb_config")
    public final C0LEJ jsbConfig;

    @SerializedName("luna_client_key")
    public final String[] lunaClientKey;

    @SerializedName("multi_image_config")
    public final C0LCW multiImageConfig;

    @SerializedName("new_share_config")
    public final NewShareConfig newShareConfig;

    @SerializedName("anchor_config")
    public final C0LEH openAnchorConfig;

    @SerializedName("permission_config")
    public final C0LCV permissionConfig;

    @SerializedName("read_shoot_way_from_extra_client_key_list")
    public final List<String> readShootWayFromExtraClientKeyList;

    @SerializedName("remove_open_platform_client_key_list")
    public final List<String> removeOpenPlatformClientKeyList;

    @SerializedName("share_daily_config")
    public final ShareDailyConfig shareDailyConfig;

    @SerializedName("share_multi_media_with_open_camera")
    public final int shareMultiMediaWithOpenCamera;

    @SerializedName("share_to_publish_with_open_camera")
    public final int shareToPublishWithOpenCamera;

    @SerializedName("share_with_open_camera")
    public final int shareWithOpenCamera;

    @SerializedName("support_live_photo")
    public final int supportLivePhoto;

    public final C544190LFu getBackConfig() {
        return this.backConfig;
    }

    public final List<String> getComposerClientKeyBlackList() {
        return this.composerClientKeyBlackList;
    }

    public final C0LDN getConvertUriToRealPathConfig() {
        return this.convertUriToRealPathConfig;
    }

    public final int getGetMimeContentTimeout() {
        return this.getMimeContentTimeout;
    }

    public final H5Share getH5Share() {
        return this.h5Share;
    }

    public final C0LEJ getJsbConfig() {
        return this.jsbConfig;
    }

    public final String[] getLunaClientKey() {
        return this.lunaClientKey;
    }

    public final C0LCW getMultiImageConfig() {
        return this.multiImageConfig;
    }

    public final NewShareConfig getNewShareConfig() {
        return this.newShareConfig;
    }

    public final C0LEH getOpenAnchorConfig() {
        return this.openAnchorConfig;
    }

    public final C0LCV getPermissionConfig() {
        return this.permissionConfig;
    }

    public final List<String> getReadShootWayFromExtraClientKeyList() {
        return this.readShootWayFromExtraClientKeyList;
    }

    public final List<String> getRemoveOpenPlatformClientKeyList() {
        return this.removeOpenPlatformClientKeyList;
    }

    public final ShareDailyConfig getShareDailyConfig() {
        return this.shareDailyConfig;
    }

    public final int getShareMultiMediaWithOpenCamera() {
        return this.shareMultiMediaWithOpenCamera;
    }

    public final int getShareToPublishWithOpenCamera() {
        return this.shareToPublishWithOpenCamera;
    }

    public final int getShareWithOpenCamera() {
        return this.shareWithOpenCamera;
    }

    public final int getSupportLivePhoto() {
        return this.supportLivePhoto;
    }

    public int hashCode() {
        return Arrays.hashCode(this.lunaClientKey);
    }

    public ShareConfigBean() {
        this(new String[]{"awqcjhzz0qmqvi7i"}, new NewShareConfig(1, new StickerConfig(1, 1, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("1231970", "945714", "949088", "949086", "949087", "949085", "943416", "934324", "934322", "934326", "945708", "945710", "945712"), 1, 20, 0), new TitleConfig(1, 1000, 1, 1), new ArrayList(), 0), new H5Share(10, 30, 1, 20, 300, 1, "返回活动页"), new ShareDailyConfig(1, 5, 1, 1, "settings", "查看详情", CollectionsKt__CollectionsKt.mutableListOf("microapp", "h5"), 0.4f, 0.9f, 1, 1, 0, 1, 1), 10, new C0LEH(1, "aweme://lynxview_popup/?channel=open_match_lynx&bundle=pages/talent_promotion/template.js&url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fopen_match_lynx%2Fpages%2Ftalent_promotion%2Ftemplate.js&container_bg_color=ffffff&loading_bg_color=ffffff&mountSelfType=&title=%E5%85%A5%E9%A9%BB%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%8E%A8%E5%B9%BF%E8%AE%A1%E5%88%92", "投稿前请先完成入驻", 1), null, CollectionsKt__CollectionsKt.mutableListOf("aw7c4z4ej0o3efzd", "awalog7vmd2q8zym"), 1, 1, 1, new C0LCV(), CollectionsKt__CollectionsKt.mutableListOf("awli4y4n2of8jsz1", "awputikpi6ubuvj7"), new C0LDN(), new C0LEJ(), new C0LCW(), 1, new C544190LFu());
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ShareConfigBean.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.openplatform.settings.ShareConfigBean");
        if (Arrays.equals(this.lunaClientKey, ((ShareConfigBean) obj).lunaClientKey)) {
            return true;
        }
        return false;
    }

    public ShareConfigBean(String[] strArr, NewShareConfig newShareConfig, H5Share h5Share, ShareDailyConfig shareDailyConfig, int i, C0LEH c0leh, List<String> list, List<String> list2, int i2, int i3, int i4, C0LCV c0lcv, List<String> list3, C0LDN c0ldn, C0LEJ c0lej, C0LCW c0lcw, int i5, C544190LFu backConfig) {
        Intrinsics.checkNotNullParameter(backConfig, "backConfig");
        this.lunaClientKey = strArr;
        this.newShareConfig = newShareConfig;
        this.h5Share = h5Share;
        this.shareDailyConfig = shareDailyConfig;
        this.getMimeContentTimeout = i;
        this.openAnchorConfig = c0leh;
        this.composerClientKeyBlackList = list;
        this.removeOpenPlatformClientKeyList = list2;
        this.shareWithOpenCamera = i2;
        this.shareMultiMediaWithOpenCamera = i3;
        this.shareToPublishWithOpenCamera = i4;
        this.permissionConfig = c0lcv;
        this.readShootWayFromExtraClientKeyList = list3;
        this.convertUriToRealPathConfig = c0ldn;
        this.jsbConfig = c0lej;
        this.multiImageConfig = c0lcw;
        this.supportLivePhoto = i5;
        this.backConfig = backConfig;
    }
}
