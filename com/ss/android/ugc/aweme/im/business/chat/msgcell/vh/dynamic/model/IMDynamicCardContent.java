package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class IMDynamicCardContent extends BaseContent {

    @SerializedName("container_type")
    public int containerType;

    @SerializedName("url")
    public String url = "";

    @SerializedName("fallback_url")
    public String fallbackUrl = "";

    @SerializedName("hint")
    public String hint = "";

    public final int getContainerType() {
        return this.containerType;
    }

    public final String getFallbackUrl() {
        return this.fallbackUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        boolean z;
        String str = this.url;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.hint;
        if (str != null && str.length() != 0) {
            if (StringUtilKt.isNotNullOrEmpty(this.hint)) {
                String str2 = this.hint;
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "[", false, 2, null)) {
                    String str3 = this.hint;
                    Intrinsics.checkNotNull(str3);
                    return str3;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.hint);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}
