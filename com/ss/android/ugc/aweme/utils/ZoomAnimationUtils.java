package com.ss.android.ugc.aweme.utils;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;

/* loaded from: classes5.dex */
public final class ZoomAnimationUtils {

    public static class ZoomInfo implements Parcelable {
        public static final Parcelable.Creator<ZoomInfo> CREATOR = new Parcelable.Creator<ZoomInfo>() { // from class: X.0L3H
            @Override // android.os.Parcelable.Creator
            public final ZoomAnimationUtils.ZoomInfo[] newArray(int i) {
                return new ZoomAnimationUtils.ZoomInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ZoomAnimationUtils.ZoomInfo createFromParcel(Parcel parcel) {
                return new ZoomAnimationUtils.ZoomInfo(parcel);
            }
        };
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public ZoomInfo(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
        }

        public ZoomInfo(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    public static ZoomInfo LIZ(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return new ZoomInfo(iArr[0], iArr[1], view.getWidth(), view.getHeight());
    }
}
