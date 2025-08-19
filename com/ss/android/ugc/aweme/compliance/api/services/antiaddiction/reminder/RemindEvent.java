package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder;

import X.C1317190kGw;
import X.C1317810kHw;
import X.C1318160kIV;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockLogEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class RemindEvent implements Parcelable {
    public static final Parcelable.Creator<RemindEvent> CREATOR = new Parcelable.Creator<RemindEvent>() { // from class: X.0kHj
        @Override // android.os.Parcelable.Creator
        public final RemindEvent[] newArray(int i) {
            return new RemindEvent[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RemindEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            String string4 = parcel.readString();
            int i3 = parcel.readInt();
            AddictionBlockLogEvent addictionBlockLogEvent = (AddictionBlockLogEvent) parcel.readSerializable();
            int i4 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new RemindEvent(j, string, string2, string3, i, i2, j2, j3, string4, i3, addictionBlockLogEvent, linkedHashMap);
        }
    };

    @SerializedName("event_time")
    public final long a;

    @SerializedName("identifier")
    public final String b;

    @SerializedName("identifierV2")
    public final String c;

    @SerializedName("timezone")
    public final String d;

    @SerializedName("remind")
    public final int e;

    @SerializedName("rule")
    public final int f;

    @SerializedName("time_to_alive")
    public final long g;

    @SerializedName("relax_duration")
    public final long h;

    @SerializedName("extra_tag")
    public final String i;

    @SerializedName("remained_time")
    public final int j;

    @SerializedName("log_event")
    public final AddictionBlockLogEvent k;

    @SerializedName("extra_message")
    public final Map<String, String> l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemindEvent)) {
            return false;
        }
        RemindEvent remindEvent = (RemindEvent) obj;
        return this.a == remindEvent.a && Intrinsics.areEqual(this.b, remindEvent.b) && Intrinsics.areEqual(this.c, remindEvent.c) && Intrinsics.areEqual(this.d, remindEvent.d) && this.e == remindEvent.e && this.f == remindEvent.f && this.g == remindEvent.g && this.h == remindEvent.h && Intrinsics.areEqual(this.i, remindEvent.i) && this.j == remindEvent.j && Intrinsics.areEqual(this.k, remindEvent.k) && Intrinsics.areEqual(this.l, remindEvent.l);
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f) * 31;
        long j2 = this.g;
        long j3 = this.h;
        int iHashCode2 = (((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.i.hashCode()) * 31) + this.j) * 31;
        AddictionBlockLogEvent addictionBlockLogEvent = this.k;
        return ((iHashCode2 + (addictionBlockLogEvent == null ? 0 : addictionBlockLogEvent.hashCode())) * 31) + this.l.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        dest.writeLong(this.g);
        dest.writeLong(this.h);
        dest.writeString(this.i);
        dest.writeInt(this.j);
        dest.writeSerializable(this.k);
        Map<String, String> map = this.l;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final long LIZIZ() {
        return this.a;
    }

    public final String LIZJ() {
        return this.i;
    }

    public final String LJ() {
        return this.b;
    }

    public final String LJFF() {
        return this.c;
    }

    public final AddictionBlockLogEvent LJI() {
        return this.k;
    }

    public final long LJII() {
        return this.h;
    }

    public final int LJIIIIZZ() {
        return this.j;
    }

    public final int LJIIIZ() {
        return this.e;
    }

    public final int LJIIJ() {
        return this.f;
    }

    public final long LJIIJJI() {
        return this.g;
    }

    public final String LJIIL() {
        return this.d;
    }

    public RemindEvent() {
        this(0L, "", "", "", 0, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append('-');
        sb.append(getId());
        return StringBuilderCache.release(sb);
    }

    public final boolean LJIILIIL() {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{3, 2, 4, 5, 16}).contains(Integer.valueOf(this.e));
    }

    public final String getId() {
        String str;
        String strRelease;
        switch (this.e) {
            case 1:
                str = "In App Toast";
                break;
            case 2:
                str = "System Rule Cancellable Page";
                break;
            case 3:
                str = "System Rule Block Page";
                break;
            case 4:
                str = "User Setting Rule Sleep Page";
                break;
            case 5:
                str = "User Setting Rule Relax Page";
                break;
            case 6:
                str = "Certification Page";
                break;
            case 7:
                str = "Teen Block Page";
                break;
            case 8:
            default:
                str = "Unknown";
                break;
            case 9:
                str = "Day Push Time Manager";
                break;
            case 10:
                str = "Day Dialog Time Manager";
                break;
            case 11:
                str = "Week Dialog Time Manager";
                break;
            case 12:
                str = "time lock";
                break;
            case 13:
                str = "anti addict video";
                break;
            case 14:
                str = "weak anti addict video";
                break;
            case 15:
                str = "timing close dialog";
                break;
            case 16:
                str = "User Setting Rule Sleep Page Remind Later";
                break;
        }
        if (!StringsKt__StringsKt.isBlank(this.i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(this.i);
            sb.append(')');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public final String toString() {
        String str;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        C1317190kGw c1317190kGw = RemindType.Companion;
        int i = this.e;
        c1317190kGw.getClass();
        sb.append(C1317190kGw.LIZ(i));
        sb.append(", tag: ");
        sb.append(this.i);
        sb.append(", ");
        C1318160kIV c1318160kIV = RuleType.Companion;
        int i2 = this.f;
        c1318160kIV.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(i2);
        sb2.append(']');
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            str = "unknown";
                        } else {
                            str = "test_only";
                        }
                    } else {
                        str = "certification";
                    }
                } else {
                    str = "user";
                }
            } else {
                str = "system";
            }
        } else {
            str = "none";
        }
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.d);
        String strRelease2 = "";
        if (this.g <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", 有效期: ");
            sb3.append(C1317810kHw.LIZ(new Date(this.g), SimpleDateFormat.getDateTimeInstance(0, 0)));
            strRelease = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease);
        if (this.h > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", 休息时长: ");
            sb4.append(this.h);
            sb4.append(" 秒");
            strRelease2 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease2);
        sb.append(" | ");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public static RemindEvent LIZ(RemindEvent remindEvent, long j) {
        long j2 = remindEvent.a;
        String identifier = remindEvent.b;
        String identifierV2 = remindEvent.c;
        String timezone = remindEvent.d;
        int i = remindEvent.e;
        int i2 = remindEvent.f;
        long j3 = remindEvent.h;
        String extraTag = remindEvent.i;
        int i3 = remindEvent.j;
        AddictionBlockLogEvent addictionBlockLogEvent = remindEvent.k;
        Map<String, String> extraMessage = remindEvent.l;
        remindEvent.getClass();
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(identifierV2, "identifierV2");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        return new RemindEvent(j2, identifier, identifierV2, timezone, i, i2, j, j3, extraTag, i3, addictionBlockLogEvent, extraMessage);
    }

    public RemindEvent(long j, String identifier, String identifierV2, String timezone, int i, int i2, long j2, long j3, String extraTag, int i3, AddictionBlockLogEvent addictionBlockLogEvent, Map<String, String> extraMessage) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(identifierV2, "identifierV2");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        Intrinsics.checkNotNullParameter(extraTag, "extraTag");
        Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
        this.a = j;
        this.b = identifier;
        this.c = identifierV2;
        this.d = timezone;
        this.e = i;
        this.f = i2;
        this.g = j2;
        this.h = j3;
        this.i = extraTag;
        this.j = i3;
        this.k = addictionBlockLogEvent;
        this.l = extraMessage;
    }
}
