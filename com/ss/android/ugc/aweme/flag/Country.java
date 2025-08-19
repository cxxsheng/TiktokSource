package com.ss.android.ugc.aweme.flag;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Country implements Serializable {

    @SerializedName("chinese_name")
    public final String chinese_name;

    @SerializedName("eng_name")
    public final String eng_name;

    @SerializedName("image_url")
    public final String image_url;

    @SerializedName("key")
    public final String key;

    @SerializedName("md5")
    public final String md5;

    public final Object[] LIZ() {
        return new Object[]{this.key, this.chinese_name, this.eng_name, this.md5, this.image_url};
    }

    public final Country copy(String key, String chinese_name, String eng_name, String md5, String image_url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(chinese_name, "chinese_name");
        Intrinsics.checkNotNullParameter(eng_name, "eng_name");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(image_url, "image_url");
        return new Country(key, chinese_name, eng_name, md5, image_url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Country) {
            return CheckNpe.checkEqual(((Country) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Country:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getChinese_name() {
        return this.chinese_name;
    }

    public final String getEng_name() {
        return this.eng_name;
    }

    public final String getImage_url() {
        return this.image_url;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMd5() {
        return this.md5;
    }

    public Country(String key, String chinese_name, String eng_name, String md5, String image_url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(chinese_name, "chinese_name");
        Intrinsics.checkNotNullParameter(eng_name, "eng_name");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(image_url, "image_url");
        this.key = key;
        this.chinese_name = chinese_name;
        this.eng_name = eng_name;
        this.md5 = md5;
        this.image_url = image_url;
    }
}
