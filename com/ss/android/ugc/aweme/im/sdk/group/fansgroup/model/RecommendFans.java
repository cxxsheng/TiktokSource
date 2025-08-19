package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C0FED;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;

/* loaded from: classes54.dex */
public final class RecommendFans {

    @SerializedName("uid")
    public final Long LIZ;

    @SerializedName("sec_uid")
    public final String LIZIZ;

    @SerializedName("nickname")
    public final String LIZJ;

    @SerializedName("short_id")
    public final String LIZLLL;

    @SerializedName("contact_name")
    public final String LJ;

    @SerializedName("unique_id")
    public final String LJFF;

    @SerializedName("remark_name")
    public final String LJI;

    @SerializedName("avatar_thumb")
    public final UrlModel LJII;

    @SerializedName("tag_info")
    public final List<String> LJIIIIZZ;

    @SerializedName("tag_info_new")
    public final List<C0FED> LJIIIZ;

    public static final class IMUserWithTag extends IMUser {

        @SerializedName("tag_info")
        public List<String> tagInfo;

        @SerializedName("tag_info_new")
        public List<C0FED> tagInfoNew;

        public final List<String> getTagInfo() {
            return this.tagInfo;
        }

        public final List<C0FED> getTagInfoNew() {
            return this.tagInfoNew;
        }

        public final void setTagInfo(List<String> list) {
            this.tagInfo = list;
        }

        public final void setTagInfoNew(List<C0FED> list) {
            this.tagInfoNew = list;
        }
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }

    public final IMUser LIZ() {
        IMUser iMUser = new IMUser();
        iMUser.setRemarkName(this.LJI);
        iMUser.setNickName(this.LIZJ);
        iMUser.setSecUid(this.LIZIZ);
        iMUser.setShortId(this.LIZLLL);
        iMUser.setContactName(this.LJ);
        iMUser.setUniqueId(this.LJFF);
        iMUser.setAvatarThumb(this.LJII);
        iMUser.setUid(String.valueOf(this.LIZ));
        iMUser.setSecUid(this.LIZIZ);
        return iMUser;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid ");
        sb.append(this.LIZ);
        sb.append(" username ");
        sb.append(this.LIZJ);
        sb.append(" avatar ");
        sb.append(this.LJII);
        return StringBuilderCache.release(sb);
    }

    public final IMUserWithTag LIZIZ() {
        IMUserWithTag iMUserWithTag = new IMUserWithTag();
        iMUserWithTag.setRemarkName(this.LJI);
        iMUserWithTag.setNickName(this.LIZJ);
        iMUserWithTag.setSecUid(this.LIZIZ);
        iMUserWithTag.setShortId(this.LIZLLL);
        iMUserWithTag.setContactName(this.LJ);
        iMUserWithTag.setUniqueId(this.LJFF);
        iMUserWithTag.setAvatarThumb(this.LJII);
        iMUserWithTag.setUid(String.valueOf(this.LIZ));
        iMUserWithTag.setSecUid(this.LIZIZ);
        iMUserWithTag.setTagInfo(this.LJIIIIZZ);
        iMUserWithTag.setTagInfoNew(this.LJIIIZ);
        return iMUserWithTag;
    }
}
