package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0G0D;
import X.C0MPM;
import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SelfStoryReplyContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("text")
    public String storyReplyText;

    @SerializedName("story_state")
    public boolean storyState = true;

    @SerializedName("story")
    public StoryContent storyContent = new StoryContent();

    @JvmStatic
    public static final SelfStoryReplyContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final StoryContent getStoryContent() {
        return this.storyContent;
    }

    public final String getStoryReplyText() {
        return this.storyReplyText;
    }

    public final boolean getStoryState() {
        return this.storyState;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        super.tryInit();
        this.msgHint = this.storyReplyText;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        String storyId;
        UrlModel storyCover;
        Integer numValueOf;
        SharePackage sharePackageLIZ = C0MPM.LIZ("story_self_reply");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putString("share_text", this.storyReplyText);
        StoryContent storyContent = this.storyContent;
        Integer numValueOf2 = null;
        if (storyContent != null) {
            storyId = storyContent.getStoryId();
        } else {
            storyId = null;
        }
        extras.putString("item_id_string", storyId);
        StoryContent storyContent2 = this.storyContent;
        if (storyContent2 != null) {
            storyCover = storyContent2.getStoryCover();
        } else {
            storyCover = null;
        }
        extras.putSerializable("video_cover", storyCover);
        StoryContent storyContent3 = this.storyContent;
        if (storyContent3 != null) {
            numValueOf = Integer.valueOf(storyContent3.getVideoWidth());
        } else {
            numValueOf = null;
        }
        extras.putInt("aweme_width", C0G0D.LJI(numValueOf));
        StoryContent storyContent4 = this.storyContent;
        if (storyContent4 != null) {
            numValueOf2 = Integer.valueOf(storyContent4.getVideoHeight());
        }
        extras.putInt("aweme_height", C0G0D.LJI(numValueOf2));
        return sharePackageLIZ;
    }

    public final void setStoryContent(StoryContent storyContent) {
        this.storyContent = storyContent;
    }

    public final void setStoryReplyText(String str) {
        this.storyReplyText = str;
    }

    public final void setStoryState(boolean z) {
        this.storyState = z;
    }

    public static final class Companion {
        @JvmStatic
        public final SelfStoryReplyContent fromSharePackage(SharePackage sharePackage) {
            StoryContent storyContent;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            SelfStoryReplyContent selfStoryReplyContent = new SelfStoryReplyContent();
            selfStoryReplyContent.setStoryReplyText(sharePackage.getExtras().getString("share_text"));
            StoryContent storyContent2 = selfStoryReplyContent.getStoryContent();
            if (storyContent2 != null) {
                storyContent2.setStoryId(sharePackage.getExtras().getString("item_id_string"));
            }
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            if ((serializable instanceof UrlModel) && (storyContent = selfStoryReplyContent.getStoryContent()) != null) {
                storyContent.setStoryCover((UrlModel) serializable);
            }
            StoryContent storyContent3 = selfStoryReplyContent.getStoryContent();
            if (storyContent3 != null) {
                storyContent3.setVideoHeight(sharePackage.getExtras().getInt("aweme_height"));
            }
            StoryContent storyContent4 = selfStoryReplyContent.getStoryContent();
            if (storyContent4 != null) {
                storyContent4.setVideoWidth(sharePackage.getExtras().getInt("aweme_width"));
            }
            return selfStoryReplyContent;
        }
    }
}
