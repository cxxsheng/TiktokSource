package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.RelaxReminderConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RelaxReminderConfig implements Parcelable {
    public static final Parcelable.Creator<RelaxReminderConfig> CREATOR = new Parcelable.Creator<RelaxReminderConfig>() { // from class: X.0kGi
        @Override // android.os.Parcelable.Creator
        public final RelaxReminderConfig[] newArray(int i) {
            return new RelaxReminderConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RelaxReminderConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RelaxReminderConfig(parcel.readInt(), (RemindEvent) parcel.readParcelable(RelaxReminderConfig.class.getClassLoader()));
        }
    };
    public final int a;
    public final RemindEvent b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RelaxReminderConfig)) {
            return false;
        }
        RelaxReminderConfig relaxReminderConfig = (RelaxReminderConfig) obj;
        return this.a == relaxReminderConfig.a && Intrinsics.areEqual(this.b, relaxReminderConfig.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        RemindEvent remindEvent = this.b;
        return i + (remindEvent == null ? 0 : remindEvent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelaxReminderConfig(style=");
        sb.append(this.a);
        sb.append(", event=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeParcelable(this.b, i);
    }

    public RelaxReminderConfig(int i, RemindEvent remindEvent) {
        this.a = i;
        this.b = remindEvent;
    }
}
