package com.ss.android.ugc.aweme.apibean;

import X.C1348590l5a;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class CommentBarAnchor {

    @SerializedName("author")
    public String author;

    @SerializedName("bonus_content")
    public String bonusContent;

    @SerializedName("comment_anchor_type")
    public int commentAnchorType;

    @SerializedName("cover_urls")
    public List<String> coverUrls;

    @SerializedName("guide_content")
    public String guideContent;

    @SerializedName("hit_strategy")
    public Integer hitStrategy;

    @SerializedName("hit_strategy_v2")
    public Long hitStrategyV2;

    @SerializedName("is_open_url")
    public boolean isOpenUrl;

    @SerializedName("luna_sid")
    public String lunaSongId;

    @SerializedName("media_type")
    public String mediaType;

    @SerializedName("middle_page_color")
    public String middlePageColor;

    @SerializedName("music_detail_clip_id")
    public String musicDetailClipId;

    @SerializedName("music_name")
    public String musicName;

    @SerializedName("mv_meta_song_id")
    public String mvMetaSongId;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("title_pre")
    public String preTitle;

    public final String getAuthor() {
        return this.author;
    }

    public final String getBonusContent() {
        return this.bonusContent;
    }

    public final int getCommentAnchorType() {
        return this.commentAnchorType;
    }

    public final List<String> getCoverUrls() {
        return this.coverUrls;
    }

    public final String getGuideContent() {
        return this.guideContent;
    }

    public final Integer getHitStrategy() {
        return this.hitStrategy;
    }

    public final Long getHitStrategyV2() {
        return this.hitStrategyV2;
    }

    public final String getLunaSongId() {
        return this.lunaSongId;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    /* renamed from: getMiddlePageColor, reason: collision with other method in class */
    public final String m809getMiddlePageColor() {
        return this.middlePageColor;
    }

    public final String getMusicDetailClipId() {
        return this.musicDetailClipId;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public final String getMvMetaSongId() {
        return this.mvMetaSongId;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getPreTitle() {
        return this.preTitle;
    }

    public final boolean isOpenUrl() {
        return this.isOpenUrl;
    }

    public final String getLogMVId() {
        String str;
        if (!Intrinsics.areEqual(this.mediaType, NetMediaType.MV.getServerValue()) || (str = this.lunaSongId) == null) {
            return "";
        }
        return str;
    }

    public final String getLogMetaSongId() {
        String str;
        if (Intrinsics.areEqual(this.mediaType, NetMediaType.MV.getServerValue())) {
            str = this.mvMetaSongId;
        } else {
            str = this.lunaSongId;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final C1348590l5a getMiddlePageColor() {
        String str = this.middlePageColor;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("gradient_effect_start", "1C1C1E");
            String strOptString2 = jSONObject.optString("gradient_effect_end", "2C2C2E");
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(strOptString);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(strOptString2);
            return new C1348590l5a(strRelease, StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.api24.com265", "gmidpagcol", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void setAuthor(String str) {
        this.author = str;
    }

    public final void setBonusContent(String str) {
        this.bonusContent = str;
    }

    public final void setCommentAnchorType(int i) {
        this.commentAnchorType = i;
    }

    public final void setCoverUrls(List<String> list) {
        this.coverUrls = list;
    }

    public final void setGuideContent(String str) {
        this.guideContent = str;
    }

    public final void setHitStrategy(Integer num) {
        this.hitStrategy = num;
    }

    public final void setHitStrategyV2(Long l) {
        this.hitStrategyV2 = l;
    }

    public final void setLunaSongId(String str) {
        this.lunaSongId = str;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setMiddlePageColor(String str) {
        this.middlePageColor = str;
    }

    public final void setMusicDetailClipId(String str) {
        this.musicDetailClipId = str;
    }

    public final void setMusicName(String str) {
        this.musicName = str;
    }

    public final void setMvMetaSongId(String str) {
        this.mvMetaSongId = str;
    }

    public final void setOpenUrl(boolean z) {
        this.isOpenUrl = z;
    }

    public final void setPreTitle(String str) {
        this.preTitle = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }
}
