package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CoverTopLeftCorner implements Serializable, Parcelable {
    public static final Parcelable.Creator<CoverTopLeftCorner> CREATOR = new C445510HSg(CoverTopLeftCorner.class);
    public final Lazy bizLogExtra$delegate;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("id")
    public final Long id;

    @SerializedName("resident_type")
    public final int residentType;

    @SerializedName("scheme")
    public final String scheme;

    @SerializedName("source")
    public final String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;
    public final Lazy uniqueId$delegate;

    public final CoverTopLeftCorner copy(String str, Long l, String str2, String str3, String str4, int i, String str5) {
        return new CoverTopLeftCorner(str, l, str2, str3, str4, i, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverTopLeftCorner)) {
            return false;
        }
        CoverTopLeftCorner coverTopLeftCorner = (CoverTopLeftCorner) obj;
        return Intrinsics.areEqual(this.source, coverTopLeftCorner.source) && Intrinsics.areEqual(this.id, coverTopLeftCorner.id) && Intrinsics.areEqual(this.icon, coverTopLeftCorner.icon) && Intrinsics.areEqual(this.title, coverTopLeftCorner.title) && Intrinsics.areEqual(this.scheme, coverTopLeftCorner.scheme) && this.residentType == coverTopLeftCorner.residentType && Intrinsics.areEqual(this.extra, coverTopLeftCorner.extra);
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.id;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scheme;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.residentType) * 31;
        String str5 = this.extra;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverTopLeftCorner(source=");
        sb.append(this.source);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", residentType=");
        sb.append(this.residentType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.source);
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.icon);
        parcel.writeString(this.title);
        parcel.writeString(this.scheme);
        parcel.writeInt(this.residentType);
        parcel.writeString(this.extra);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Long getId() {
        return this.id;
    }

    public final int getResidentType() {
        return this.residentType;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public CoverTopLeftCorner() {
        this(null, null, null, null, null, -1, null);
    }

    public final String getBizLogExtra() {
        return (String) this.bizLogExtra$delegate.getValue();
    }

    public final String getUniqueId() {
        return (String) this.uniqueId$delegate.getValue();
    }

    public final String getDisableExtra() {
        try {
            if (this.extra == null) {
                return "";
            }
            String strOptString = new JSONObject(this.extra).optString("disable_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.cov14", "gdis4ex", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public CoverTopLeftCorner(Parcel parcel) {
        Long lValueOf;
        this(null, null, null, null, null, -1, null);
        this.source = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.id = lValueOf;
        this.icon = parcel.readString();
        this.title = parcel.readString();
        this.scheme = parcel.readString();
        this.residentType = parcel.readInt();
        this.extra = parcel.readString();
    }

    public CoverTopLeftCorner(String str, Long l, String str2, String str3, String str4, int i, String str5) {
        this.source = str;
        this.id = l;
        this.icon = str2;
        this.title = str3;
        this.scheme = str4;
        this.residentType = i;
        this.extra = str5;
        this.uniqueId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 624));
        this.bizLogExtra$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 623));
    }
}
