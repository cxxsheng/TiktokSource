package com.ss.android.ugc.aweme.promotion.api.campaign.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.promotion.api.campaign.util.SocialCampaignExpressParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SocialCampaignExpressParam implements Parcelable {
    public static final Parcelable.Creator<SocialCampaignExpressParam> CREATOR = new Parcelable.Creator<SocialCampaignExpressParam>() { // from class: X.0hrX
        @Override // android.os.Parcelable.Creator
        public final SocialCampaignExpressParam[] newArray(int i) {
            return new SocialCampaignExpressParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SocialCampaignExpressParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SocialCampaignExpressParam(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public String a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialCampaignExpressParam)) {
            return false;
        }
        SocialCampaignExpressParam socialCampaignExpressParam = (SocialCampaignExpressParam) obj;
        return Intrinsics.areEqual(this.a, socialCampaignExpressParam.a) && Intrinsics.areEqual(this.b, socialCampaignExpressParam.b) && Intrinsics.areEqual(this.c, socialCampaignExpressParam.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCampaignExpressParam(activityId=");
        sb.append(this.a);
        sb.append(", topic=");
        sb.append(this.b);
        sb.append(", taskToken=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
    }

    public SocialCampaignExpressParam() {
        this(null, null, null);
    }

    public final boolean LIZ() {
        String str;
        String str2;
        String str3 = this.a;
        if (str3 == null || StringsKt__StringsKt.isBlank(str3) || (str = this.b) == null || StringsKt__StringsKt.isBlank(str) || (str2 = this.c) == null || StringsKt__StringsKt.isBlank(str2)) {
            return false;
        }
        return true;
    }

    public SocialCampaignExpressParam(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
