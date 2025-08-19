package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GuideEntity implements Serializable {

    @SerializedName("offset")
    public final int offset;

    @SerializedName("pic")
    public final String pic;

    @SerializedName("url_regular")
    public final String urlRegular;

    public final GuideEntity copy(int i, String str, String str2) {
        return new GuideEntity(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideEntity)) {
            return false;
        }
        GuideEntity guideEntity = (GuideEntity) obj;
        return this.offset == guideEntity.offset && Intrinsics.areEqual(this.urlRegular, guideEntity.urlRegular) && Intrinsics.areEqual(this.pic, guideEntity.pic);
    }

    public int hashCode() {
        int i = this.offset * 31;
        String str = this.urlRegular;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pic;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideEntity(offset=");
        sb.append(this.offset);
        sb.append(", urlRegular=");
        sb.append(this.urlRegular);
        sb.append(", pic=");
        sb.append(this.pic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getOffset() {
        return this.offset;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getUrlRegular() {
        return this.urlRegular;
    }

    public GuideEntity() {
        this(0, null, null);
    }

    public GuideEntity(int i, String str, String str2) {
        this.offset = i;
        this.urlRegular = str;
        this.pic = str2;
    }
}
