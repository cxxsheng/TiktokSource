package com.ss.android.ugc.aweme.ad.personality;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PersonalityAdResponse implements Serializable {

    @SerializedName("code")
    public final Integer code;

    @SerializedName("data")
    public final PersonalityAdData data;

    @SerializedName("message")
    public final String message;

    public final PersonalityAdResponse copy(PersonalityAdData personalityAdData, Integer num, String str) {
        return new PersonalityAdResponse(personalityAdData, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonalityAdResponse)) {
            return false;
        }
        PersonalityAdResponse personalityAdResponse = (PersonalityAdResponse) obj;
        return Intrinsics.areEqual(this.data, personalityAdResponse.data) && Intrinsics.areEqual(this.code, personalityAdResponse.code) && Intrinsics.areEqual(this.message, personalityAdResponse.message);
    }

    public int hashCode() {
        PersonalityAdData personalityAdData = this.data;
        int iHashCode = (personalityAdData == null ? 0 : personalityAdData.hashCode()) * 31;
        Integer num = this.code;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.message;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PersonalityAdResponse(data=");
        sb.append(this.data);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final PersonalityAdData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public PersonalityAdResponse() {
        this(null, null, null);
    }

    public PersonalityAdResponse(PersonalityAdData personalityAdData, Integer num, String str) {
        this.data = personalityAdData;
        this.code = num;
        this.message = str;
    }
}
