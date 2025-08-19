package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ShootTogetherImgInfo implements Serializable {

    @SerializedName("resource_url")
    public EncryptUrlModel url;

    public final ShootTogetherImgInfo copy(EncryptUrlModel encryptUrlModel) {
        return new ShootTogetherImgInfo(encryptUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShootTogetherImgInfo) && Intrinsics.areEqual(this.url, ((ShootTogetherImgInfo) obj).url);
    }

    public int hashCode() {
        EncryptUrlModel encryptUrlModel = this.url;
        if (encryptUrlModel == null) {
            return 0;
        }
        return encryptUrlModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherImgInfo(url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EncryptUrlModel getUrl() {
        return this.url;
    }

    public ShootTogetherImgInfo() {
        this(null);
    }

    public final void setUrl(EncryptUrlModel encryptUrlModel) {
        this.url = encryptUrlModel;
    }

    public ShootTogetherImgInfo(EncryptUrlModel encryptUrlModel) {
        this.url = encryptUrlModel;
    }
}
