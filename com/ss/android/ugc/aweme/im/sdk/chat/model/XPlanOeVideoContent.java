package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanOeVideoContent extends XPlanCardContent {
    public String oeState = GeckoXAdapter.INVALID_BUCKET_ID;
    public StoryVideoContent storyVideoContent;

    public final String getOeState() {
        return this.oeState;
    }

    public final StoryVideoContent getStoryVideoContent() {
        return this.storyVideoContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        String hint;
        if (TextUtils.isEmpty(getHint())) {
            hint = C0FEA.LIZ(R.string.__res_0x7f114d40);
        } else {
            hint = getHint();
            Intrinsics.checkNotNull(hint);
        }
        this.msgHint = hint;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPlanOeVideoCardContent(storyVideoContent=");
        sb.append(this.storyVideoContent);
        sb.append(", oeState=");
        sb.append(this.oeState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setOeState(String str) {
        this.oeState = str;
    }

    public final void setStoryVideoContent(StoryVideoContent storyVideoContent) {
        this.storyVideoContent = storyVideoContent;
    }
}
