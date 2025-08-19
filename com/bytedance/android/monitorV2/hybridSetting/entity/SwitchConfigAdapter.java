package com.bytedance.android.monitorV2.hybridSetting.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfigAdapter;
import com.bytedance.android.monitorV2.hybridSetting.entity.parcel.AbstractParcelableAdapter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class SwitchConfigAdapter extends AbstractParcelableAdapter {
    public static final Parcelable.Creator<SwitchConfigAdapter> CREATOR = new Parcelable.Creator<SwitchConfigAdapter>() { // from class: X.1GZ0
        @Override // android.os.Parcelable.Creator
        public final SwitchConfigAdapter[] newArray(int i) {
            return new SwitchConfigAdapter[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SwitchConfigAdapter createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new SwitchConfigAdapter(source);
        }
    };
    public final long a;

    public SwitchConfigAdapter() {
    }

    public SwitchConfigAdapter(Parcel parcel) {
        this();
        this.a = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
    }
}
