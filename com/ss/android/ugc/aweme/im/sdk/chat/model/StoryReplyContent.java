package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0G0D;
import X.C0MPM;
import X.C1740710vI2;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StoryReplyContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("text")
    public String storyReplyText;

    @SerializedName("story_state")
    public boolean storyState = true;

    @SerializedName("story")
    public StoryContent storyContent = new StoryContent();

    @JvmStatic
    public static final StoryReplyContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    @JvmStatic
    public static final String wrapMessageHint(Message message, String str) {
        return Companion.wrapMessageHint(message, str);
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
        this.msgHint = this.storyReplyText;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        String storyId;
        UrlModel storyCover;
        Integer numValueOf;
        SharePackage sharePackageLIZ = C0MPM.LIZ("story_reply");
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
        public final StoryReplyContent fromSharePackage(SharePackage sharePackage) {
            StoryContent storyContent;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            StoryReplyContent storyReplyContent = new StoryReplyContent();
            storyReplyContent.setStoryReplyText(sharePackage.getExtras().getString("share_text"));
            StoryContent storyContent2 = storyReplyContent.getStoryContent();
            if (storyContent2 != null) {
                storyContent2.setStoryId(sharePackage.getExtras().getString("item_id_string"));
            }
            Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
            if ((serializable instanceof UrlModel) && (storyContent = storyReplyContent.getStoryContent()) != null) {
                storyContent.setStoryCover((UrlModel) serializable);
            }
            StoryContent storyContent3 = storyReplyContent.getStoryContent();
            if (storyContent3 != null) {
                storyContent3.setVideoHeight(sharePackage.getExtras().getInt("aweme_height"));
            }
            StoryContent storyContent4 = storyReplyContent.getStoryContent();
            if (storyContent4 != null) {
                storyContent4.setVideoWidth(sharePackage.getExtras().getInt("aweme_width"));
            }
            return storyReplyContent;
        }

        @JvmStatic
        public final String wrapMessageHint(Message message, String msgHint) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(msgHint, "msgHint");
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (message.isSelf()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(contextLIZJ.getString(R.string.__res_0x7f114b48));
                sb.append(msgHint);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(contextLIZJ.getString(R.string.__res_0x7f114b47));
            sb2.append(msgHint);
            return StringBuilderCache.release(sb2);
        }
    }
}
