package com.ss.android.ugc.aweme.tc21.picture;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImageInfo {

    @SerializedName("avatar")
    public final String avatar;

    @SerializedName("background_pic")
    public final String background_pic;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("guide_text1")
    public final String guide_text1;

    @SerializedName("guide_text2")
    public final String guide_text2;

    @SerializedName("guide_text3")
    public final String guide_text3;

    @SerializedName("hidden_watermark_info")
    public final String hidden_watermark_info;

    @SerializedName("logo_url")
    public final String logo_url;

    @SerializedName("nick_name")
    public final String nick_name;

    @SerializedName("qrcode")
    public final String qrcode;

    @SerializedName("save_element")
    public final ViewInfo save_element;

    @SerializedName("share_scene")
    public final String share_scene;

    @SerializedName("show_element")
    public final ViewInfo show_element;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ImageInfo copy(String avatar, String background_pic, String content, String guide_text1, String guide_text2, String guide_text3, String nick_name, String qrcode, String share_scene, String title, String logo_url, String hidden_watermark_info, ViewInfo viewInfo, ViewInfo viewInfo2) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(background_pic, "background_pic");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(guide_text1, "guide_text1");
        Intrinsics.checkNotNullParameter(guide_text2, "guide_text2");
        Intrinsics.checkNotNullParameter(guide_text3, "guide_text3");
        Intrinsics.checkNotNullParameter(nick_name, "nick_name");
        Intrinsics.checkNotNullParameter(qrcode, "qrcode");
        Intrinsics.checkNotNullParameter(share_scene, "share_scene");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(logo_url, "logo_url");
        Intrinsics.checkNotNullParameter(hidden_watermark_info, "hidden_watermark_info");
        return new ImageInfo(avatar, background_pic, content, guide_text1, guide_text2, guide_text3, nick_name, qrcode, share_scene, title, logo_url, hidden_watermark_info, viewInfo, viewInfo2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        return Intrinsics.areEqual(this.avatar, imageInfo.avatar) && Intrinsics.areEqual(this.background_pic, imageInfo.background_pic) && Intrinsics.areEqual(this.content, imageInfo.content) && Intrinsics.areEqual(this.guide_text1, imageInfo.guide_text1) && Intrinsics.areEqual(this.guide_text2, imageInfo.guide_text2) && Intrinsics.areEqual(this.guide_text3, imageInfo.guide_text3) && Intrinsics.areEqual(this.nick_name, imageInfo.nick_name) && Intrinsics.areEqual(this.qrcode, imageInfo.qrcode) && Intrinsics.areEqual(this.share_scene, imageInfo.share_scene) && Intrinsics.areEqual(this.title, imageInfo.title) && Intrinsics.areEqual(this.logo_url, imageInfo.logo_url) && Intrinsics.areEqual(this.hidden_watermark_info, imageInfo.hidden_watermark_info) && Intrinsics.areEqual(this.save_element, imageInfo.save_element) && Intrinsics.areEqual(this.show_element, imageInfo.show_element);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.avatar.hashCode() * 31) + this.background_pic.hashCode()) * 31) + this.content.hashCode()) * 31) + this.guide_text1.hashCode()) * 31) + this.guide_text2.hashCode()) * 31) + this.guide_text3.hashCode()) * 31) + this.nick_name.hashCode()) * 31) + this.qrcode.hashCode()) * 31) + this.share_scene.hashCode()) * 31) + this.title.hashCode()) * 31) + this.logo_url.hashCode()) * 31) + this.hidden_watermark_info.hashCode()) * 31;
        ViewInfo viewInfo = this.save_element;
        int iHashCode2 = (iHashCode + (viewInfo == null ? 0 : viewInfo.hashCode())) * 31;
        ViewInfo viewInfo2 = this.show_element;
        return iHashCode2 + (viewInfo2 != null ? viewInfo2.hashCode() : 0);
    }

    public String toString() {
        return "ImageInfo(avatar=" + this.avatar + ", background_pic=" + this.background_pic + ", content=" + this.content + ", guide_text1=" + this.guide_text1 + ", guide_text2=" + this.guide_text2 + ", guide_text3=" + this.guide_text3 + ", nick_name=" + this.nick_name + ", qrcode=" + this.qrcode + ", share_scene=" + this.share_scene + ", title=" + this.title + ", logo_url=" + this.logo_url + ", hidden_watermark_info=" + this.hidden_watermark_info + ", save_element=" + this.save_element + ", show_element=" + this.show_element + ')';
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBackground_pic() {
        return this.background_pic;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGuide_text1() {
        return this.guide_text1;
    }

    public final String getGuide_text2() {
        return this.guide_text2;
    }

    public final String getGuide_text3() {
        return this.guide_text3;
    }

    public final String getHidden_watermark_info() {
        return this.hidden_watermark_info;
    }

    public final String getLogo_url() {
        return this.logo_url;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final String getQrcode() {
        return this.qrcode;
    }

    public final ViewInfo getSave_element() {
        return this.save_element;
    }

    public final String getShare_scene() {
        return this.share_scene;
    }

    public final ViewInfo getShow_element() {
        return this.show_element;
    }

    public final String getTitle() {
        return this.title;
    }

    public ImageInfo(String avatar, String background_pic, String content, String guide_text1, String guide_text2, String guide_text3, String nick_name, String qrcode, String share_scene, String title, String logo_url, String hidden_watermark_info, ViewInfo viewInfo, ViewInfo viewInfo2) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(background_pic, "background_pic");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(guide_text1, "guide_text1");
        Intrinsics.checkNotNullParameter(guide_text2, "guide_text2");
        Intrinsics.checkNotNullParameter(guide_text3, "guide_text3");
        Intrinsics.checkNotNullParameter(nick_name, "nick_name");
        Intrinsics.checkNotNullParameter(qrcode, "qrcode");
        Intrinsics.checkNotNullParameter(share_scene, "share_scene");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(logo_url, "logo_url");
        Intrinsics.checkNotNullParameter(hidden_watermark_info, "hidden_watermark_info");
        this.avatar = avatar;
        this.background_pic = background_pic;
        this.content = content;
        this.guide_text1 = guide_text1;
        this.guide_text2 = guide_text2;
        this.guide_text3 = guide_text3;
        this.nick_name = nick_name;
        this.qrcode = qrcode;
        this.share_scene = share_scene;
        this.title = title;
        this.logo_url = logo_url;
        this.hidden_watermark_info = hidden_watermark_info;
        this.save_element = viewInfo;
        this.show_element = viewInfo2;
    }
}
