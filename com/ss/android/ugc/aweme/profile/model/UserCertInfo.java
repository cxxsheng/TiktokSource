package com.ss.android.ugc.aweme.profile.model;

import X.C09E0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UserCertInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("is_biz_account")
    public final Integer isBizAccount;

    @SerializedName("label_style")
    public final Integer labelStyle;

    @SerializedName("label_text")
    public final String labelText;

    public final UserCertInfo copy(Integer num, Integer num2, String str) {
        return new UserCertInfo(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserCertInfo)) {
            return false;
        }
        UserCertInfo userCertInfo = (UserCertInfo) obj;
        return Intrinsics.areEqual(this.isBizAccount, userCertInfo.isBizAccount) && Intrinsics.areEqual(this.labelStyle, userCertInfo.labelStyle) && Intrinsics.areEqual(this.labelText, userCertInfo.labelText);
    }

    public int hashCode() {
        Integer num = this.isBizAccount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.labelStyle;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.labelText;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserCertInfo(isBizAccount=");
        sb.append(this.isBizAccount);
        sb.append(", labelStyle=");
        sb.append(this.labelStyle);
        sb.append(", labelText=");
        sb.append(this.labelText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getLabelStyle() {
        return this.labelStyle;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final Integer isBizAccount() {
        return this.isBizAccount;
    }

    public UserCertInfo() {
        this(null, null, null);
    }

    /* loaded from: classes13.dex */
    public static final class Companion {
        public final UserCertInfo fromJsonString(String str) {
            try {
                return (UserCertInfo) GsonProtectorUtils.fromJson(C09E0.LIZ(), str, UserCertInfo.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.use85", "fjstr", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public UserCertInfo(Integer num, Integer num2, String str) {
        this.isBizAccount = num;
        this.labelStyle = num2;
        this.labelText = str;
    }
}
