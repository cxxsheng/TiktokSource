package com.ss.android.ugc.aweme.services.share_story.cloud;

import com.ss.android.ugc.aweme.familiar.canvas.Content;
import com.ss.android.ugc.aweme.familiar.canvas.CustomLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class ICloudCompileManagerKt {
    public static final ICloudCompileManager getCloudCompileManager(DynamicLayout dynamicLayout) {
        Intrinsics.checkNotNullParameter(dynamicLayout, "<this>");
        if (Intrinsics.areEqual(dynamicLayout.getPageID(), "feedSharePostscriptEnhanced")) {
            return new FeedShareV2CloudManager(dynamicLayout);
        }
        return null;
    }

    public static final CloudCacheKey toCloudCacheKey(CustomLayout customLayout, String type) {
        Content content;
        String titleInfo;
        Intrinsics.checkNotNullParameter(customLayout, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        List<Content> content2 = customLayout.getComponent().getContent();
        String stickerText = null;
        if (content2 == null || (content = (Content) CollectionsKt___CollectionsKt.firstOrNull((List) content2)) == null) {
            return null;
        }
        CloudCacheKey cloudCacheKey = new CloudCacheKey();
        cloudCacheKey.setAuthorName(content.getAuthorName());
        String titleInfo2 = content.getTitleInfo();
        if (titleInfo2 != null && !StringsKt__StringsKt.isBlank(titleInfo2)) {
            titleInfo = content.getTitleInfo();
        } else {
            titleInfo = null;
        }
        cloudCacheKey.setTitleInfo(titleInfo);
        cloudCacheKey.setVersion("1.0");
        String stickerText2 = customLayout.getStickerText();
        if (stickerText2 != null && !StringsKt__StringsKt.isBlank(stickerText2)) {
            stickerText = customLayout.getStickerText();
        }
        cloudCacheKey.setCaption(stickerText);
        cloudCacheKey.setType(type);
        return cloudCacheKey;
    }
}
