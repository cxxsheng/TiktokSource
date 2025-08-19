package com.bytedance.scene.navigation;

import android.app.Activity;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Window;
import android.view.WindowInsetsController;
import com.GlobalProxyLancet;
import com.bytedance.scene.navigation.ActivityStatusRecord;

/* loaded from: classes46.dex */
public class ActivityStatusRecord implements Parcelable {
    public static final Parcelable.Creator<ActivityStatusRecord> CREATOR = new Parcelable.Creator<ActivityStatusRecord>() { // from class: X.1DwB
        @Override // android.os.Parcelable.Creator
        public final ActivityStatusRecord[] newArray(int i) {
            return new ActivityStatusRecord[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ActivityStatusRecord createFromParcel(Parcel parcel) {
            return new ActivityStatusRecord(parcel);
        }
    };
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ActivityStatusRecord() {
    }

    public ActivityStatusRecord(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
    }

    public final void LIZ(Activity activity) {
        int i;
        WindowInsetsController insetsController;
        int systemBarsAppearance;
        Window window = activity.getWindow();
        int i2 = Build.VERSION.SDK_INT;
        window.setStatusBarColor(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), this.c);
        window.setSoftInputMode(this.d);
        int i3 = window.getAttributes().flags;
        int i4 = this.e;
        int i5 = ~(i3 & i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, i4 & i5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, i3 & i5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, this.f);
        if (i2 >= 30 && (i = this.g) != -1 && (insetsController = window.getInsetsController()) != null && (systemBarsAppearance = insetsController.getSystemBarsAppearance()) != i) {
            int i6 = i & 8;
            if ((systemBarsAppearance & 8) != i6) {
                if (i6 != 0) {
                    insetsController.setSystemBarsAppearance(8, 8);
                } else {
                    insetsController.setSystemBarsAppearance(0, 8);
                }
            }
            int i7 = i & 16;
            if ((systemBarsAppearance & 16) != i7) {
                if (i7 != 0) {
                    insetsController.setSystemBarsAppearance(16, 16);
                } else {
                    insetsController.setSystemBarsAppearance(0, 16);
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }
}
