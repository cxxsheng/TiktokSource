package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ChapterShareContent extends BaseContent {

    @SerializedName("chapter_info")
    public ChapterInfo chapterInfo;

    @SerializedName("content_thumb")
    public ContentThumb contentThumb;

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("author_nick_name")
    public String authorNickName = "";

    @SerializedName("aweme_id")
    public String awemeId = "0";

    @SerializedName("item_mask_status")
    public String itemMaskStatus = "";

    @SerializedName("media_type")
    public Integer mediaType = 0;
    public transient Integer chapterStatus = Integer.valueOf(ChapterStatus.VALID.getValue());

    public final String getAuthorNickName() {
        return this.authorNickName;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final ChapterInfo getChapterInfo() {
        return this.chapterInfo;
    }

    public final Integer getChapterStatus() {
        return this.chapterStatus;
    }

    public final ContentThumb getContentThumb() {
        return this.contentThumb;
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getItemMaskStatus() {
        return this.itemMaskStatus;
    }

    public final Integer getMediaType() {
        return this.mediaType;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("chapter");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LIZJ()) + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144ba);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void setAuthorNickName(String str) {
        this.authorNickName = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setChapterInfo(ChapterInfo chapterInfo) {
        this.chapterInfo = chapterInfo;
    }

    public final void setChapterStatus(Integer num) {
        this.chapterStatus = num;
    }

    public final void setContentThumb(ContentThumb contentThumb) {
        this.contentThumb = contentThumb;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setItemMaskStatus(String str) {
        this.itemMaskStatus = str;
    }

    public final void setMediaType(Integer num) {
        this.mediaType = num;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1144bb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final class Companion {
        public static final Companion INSTANCE = new Companion();

        @JvmStatic
        public static final ChapterShareContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ChapterShareContent chapterShareContent = new ChapterShareContent();
            chapterShareContent.setAuthorNickName(sharePackage.getExtras().getString("author_name", ""));
            Bundle extras = sharePackage.getExtras();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getAwemeChapter().LIZJ();
            chapterShareContent.setAwemeId(extras.getString("aid"));
            Bundle extras2 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LJIIIIZZ();
            String string = extras2.getString("im_share_chapter_title", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Bundle extras3 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LIZ();
            String string2 = extras3.getString("im_share_chapter_detail", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Bundle extras4 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LIZLLL();
            int i = extras4.getInt("im_share_chapter_start_time", 0);
            Bundle extras5 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LJIIIZ();
            int i2 = extras5.getInt("im_share_chapter_timestamp", 0);
            Bundle extras6 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LIZIZ();
            String string3 = extras6.getString("im_share_chapter_cover_url", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Bundle extras7 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LJIIL();
            int i3 = extras7.getInt("chapter_share_index", -1);
            Bundle extras8 = sharePackage.getExtras();
            platformAbility.getAwemeChapter().LJ();
            chapterShareContent.setChapterInfo(new ChapterInfo(i, string3, string2, string, i2, i3, Integer.valueOf(extras8.getInt("is_recommend_chapter", 0))));
            Serializable serializable = sharePackage.getExtras().getSerializable("aweme_cover_list");
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            chapterShareContent.setCoverUrl(new IMUrlModel(urlModel));
            chapterShareContent.setMediaType(Integer.valueOf(sharePackage.getExtras().getInt("media_type", 3)));
            chapterShareContent.setItemMaskStatus(sharePackage.getExtras().getString("item_mask_status", ""));
            chapterShareContent.type = 15400;
            return chapterShareContent;
        }
    }
}
