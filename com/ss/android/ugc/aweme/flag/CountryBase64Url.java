package com.ss.android.ugc.aweme.flag;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CountryBase64Url implements Serializable {

    @SerializedName("chinese_name")
    public final String chinese_name;

    @SerializedName("eng_name")
    public final String eng_name;

    @SerializedName("image_base64")
    public final String image_base64;

    @SerializedName("image_md5")
    public final String image_md5;

    @SerializedName("image_url")
    public final String image_url;

    @SerializedName("key")
    public final String key;

    public final Object[] LIZ() {
        return new Object[]{this.key, this.image_base64, this.chinese_name, this.eng_name, this.image_md5, this.image_url};
    }

    public final CountryBase64Url copy(String key, String image_base64, String chinese_name, String eng_name, String image_md5, String image_url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(image_base64, "image_base64");
        Intrinsics.checkNotNullParameter(chinese_name, "chinese_name");
        Intrinsics.checkNotNullParameter(eng_name, "eng_name");
        Intrinsics.checkNotNullParameter(image_md5, "image_md5");
        Intrinsics.checkNotNullParameter(image_url, "image_url");
        return new CountryBase64Url(key, image_base64, chinese_name, eng_name, image_md5, image_url);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CountryBase64Url) {
            return CheckNpe.checkEqual(((CountryBase64Url) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CountryBase64Url:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getChinese_name() {
        return this.chinese_name;
    }

    public final String getEng_name() {
        return this.eng_name;
    }

    public final String getImage_base64() {
        return this.image_base64;
    }

    public final String getImage_md5() {
        return this.image_md5;
    }

    public final String getImage_url() {
        return this.image_url;
    }

    public final String getKey() {
        return this.key;
    }

    public CountryBase64Url(String key, String image_base64, String chinese_name, String eng_name, String image_md5, String image_url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(image_base64, "image_base64");
        Intrinsics.checkNotNullParameter(chinese_name, "chinese_name");
        Intrinsics.checkNotNullParameter(eng_name, "eng_name");
        Intrinsics.checkNotNullParameter(image_md5, "image_md5");
        Intrinsics.checkNotNullParameter(image_url, "image_url");
        this.key = key;
        this.image_base64 = image_base64;
        this.chinese_name = chinese_name;
        this.eng_name = eng_name;
        this.image_md5 = image_md5;
        this.image_url = image_url;
    }
}
