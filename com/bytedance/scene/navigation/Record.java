package com.bytedance.scene.navigation;

import X.AbstractC2275091Dua;
import X.C2269221Dl7;
import X.C2269231Dl8;
import X.InterfaceC2276251DwS;
import X.InterfaceC2276261DwT;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.Record;
import java.util.WeakHashMap;

/* loaded from: classes46.dex */
public class Record implements Parcelable {
    public static final Parcelable.Creator<Record> CREATOR = new Parcelable.Creator<Record>() { // from class: X.1Dus
        @Override // android.os.Parcelable.Creator
        public final Record[] newArray(int i) {
            return new Record[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Record createFromParcel(Parcel parcel) {
            return new Record(parcel);
        }
    };
    public Scene a;
    public boolean b;
    public ActivityStatusRecord c;
    public AbstractC2275091Dua d;
    public Object e;
    public boolean f;
    public Bundle g;
    public InterfaceC2276261DwT h;
    public String i;
    public Configuration j;
    public boolean k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Record() {
    }

    public final void LIZIZ() {
        Scene scene = this.a;
        if (scene != null) {
            if (scene instanceof InterfaceC2276251DwS) {
                WeakHashMap<Scene, C2269231Dl8> weakHashMap = C2269221Dl7.LIZ;
                if (weakHashMap.size() != 0) {
                    weakHashMap.get(scene);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("Scene can't be null");
    }

    public final void LIZJ() {
        Activity activityRequireActivity = this.a.requireActivity();
        ActivityStatusRecord activityStatusRecord = new ActivityStatusRecord();
        Window window = activityRequireActivity.getWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        int i = Build.VERSION.SDK_INT;
        activityStatusRecord.a = window.getStatusBarColor();
        activityStatusRecord.b = window.getNavigationBarColor();
        activityStatusRecord.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        activityStatusRecord.d = window.getAttributes().softInputMode;
        activityStatusRecord.e = window.getAttributes().flags;
        activityStatusRecord.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityRequireActivity);
        if (i >= 30) {
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                activityStatusRecord.g = insetsController.getSystemBarsAppearance();
            } else {
                activityStatusRecord.g = -1;
            }
        }
        this.c = activityStatusRecord;
    }

    public Record(Parcel parcel) {
        boolean z;
        this.c = (ActivityStatusRecord) parcel.readParcelable(ActivityStatusRecord.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        this.i = parcel.readString();
        this.j = (Configuration) parcel.readParcelable(Configuration.class.getClassLoader());
        this.k = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, i);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeString(this.i);
        parcel.writeParcelable(this.j, i);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
    }

    public static Record LIZ(Scene scene, boolean z, AbstractC2275091Dua abstractC2275091Dua) {
        Record record = new Record();
        record.a = scene;
        record.i = scene.getClass().getName();
        record.b = z;
        record.d = abstractC2275091Dua;
        return record;
    }
}
