package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1745320vPT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class ShareBaseMixContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("video_cover_urls")
    public List<UrlModel> awemeCoverList;

    @SerializedName("cover_items")
    public List<String> awemeIdList;

    @SerializedName("cover_url")
    public UrlModel cover;

    @SerializedName("author_id")
    public String authorId = "";

    @SerializedName("text")
    public String title = "";

    @SerializedName("play_count")
    public Long viewCount = 0L;

    public abstract int getDisplayIcon();

    public abstract String getMsgHint(Message message);

    public abstract String getSimpleTagText();

    public final String getAuthorId() {
        return this.authorId;
    }

    public final List<UrlModel> getAwemeCoverList() {
        return this.awemeCoverList;
    }

    public final List<String> getAwemeIdList() {
        return this.awemeIdList;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getViewCount() {
        return this.viewCount;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeCoverList(List<UrlModel> list) {
        this.awemeCoverList = list;
    }

    public final void setAwemeIdList(List<String> list) {
        this.awemeIdList = list;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setViewCount(Long l) {
        this.viewCount = l;
    }

    public static final class Companion {
        public final boolean isMixInfoInValidate(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return Intrinsics.areEqual(msg.getLocalExt().get("l:mix_content_validate_key"), ProfileManager.VERSION);
        }

        public final void markMaxInfoValidate(Message msg, boolean z) {
            String str;
            Intrinsics.checkNotNullParameter(msg, "msg");
            Map<String, String> localExt = msg.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            if (z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            localExt.put("l:mix_content_validate_key", str);
            C1745320vPT.LIZ().LJIIL(msg, false);
        }
    }
}
