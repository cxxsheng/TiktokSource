package com.ss.android.ugc.aweme.services.share_story.cloud;

import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class FeedShareV2CloudManager implements ICloudCompileManager {
    public final DynamicLayout layout;

    @Override // com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManager
    public DynamicLayout getLayout() {
        return this.layout;
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManager
    public boolean isSupportCloudCompile() {
        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(getLayout(), "postscriptText");
        if (imageView != null) {
            if (!StringsKt__StringsKt.isBlank(imageView.getUrl())) {
                return false;
            }
            String postscript = ImageViewExtraExtKt.getPostscript(imageView);
            if (postscript != null && !StringsKt__StringsKt.isBlank(postscript)) {
                return false;
            }
            return true;
        }
        return Intrinsics.areEqual(getLayout().getUiVersion(), "non_postscript");
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManager
    public CloudCacheKey cloudCacheKey() {
        String content;
        String postscript;
        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(getLayout(), "postscriptText");
        TextView textView = (TextView) DynamicLayoutExtKt.findViewById(getLayout(), "originalUserName");
        String uniqueId = null;
        if (textView != null) {
            content = textView.getContent();
        } else {
            content = null;
        }
        ImageView imageView2 = (ImageView) DynamicLayoutExtKt.findViewById(getLayout(), "originalUserPortrait");
        CloudCacheKey cloudCacheKey = new CloudCacheKey();
        cloudCacheKey.setAuthorName(String.valueOf(content));
        String str = "";
        cloudCacheKey.setTitleInfo("");
        String uiVersion = getLayout().getUiVersion();
        if (uiVersion == null) {
            uiVersion = "1.0";
        }
        cloudCacheKey.setVersion(uiVersion);
        if (imageView != null && (postscript = ImageViewExtraExtKt.getPostscript(imageView)) != null) {
            str = postscript;
        }
        cloudCacheKey.setCaption(str);
        String pageID = getLayout().getPageID();
        if (pageID == null) {
            pageID = "quick_share";
        }
        cloudCacheKey.setType(pageID);
        if (imageView2 != null) {
            uniqueId = ImageViewExtraExtKt.getUniqueId(imageView2);
        }
        cloudCacheKey.setExtra(uniqueId);
        return cloudCacheKey;
    }

    public FeedShareV2CloudManager(DynamicLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.layout = layout;
    }
}
