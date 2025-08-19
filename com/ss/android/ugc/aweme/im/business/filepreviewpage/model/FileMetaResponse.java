package com.ss.android.ugc.aweme.im.business.filepreviewpage.model;

import X.C525280Kc7;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public final class FileMetaResponse extends BaseResponse {

    @SerializedName(MetaBox.TYPE)
    public C525280Kc7 a;

    public final C525280Kc7 LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(' ');
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }
}
