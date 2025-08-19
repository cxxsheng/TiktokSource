package com.huawei.hms.kit.awareness.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;

/* loaded from: classes43.dex */
public class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new Parcelable.Creator<f>() { // from class: com.huawei.hms.kit.awareness.a.a.f.1
        public <T extends Parcelable> T a(String str, Parcel parcel) throws NoSuchFieldException {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
                if (!Parcelable.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                    return null;
                }
                Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("CREATOR");
                if ((field.getModifiers() & 8) == 0 || !Parcelable.Creator.class.isAssignableFrom(field.getType())) {
                    return null;
                }
                Parcelable.Creator creator = (Parcelable.Creator) field.get(null);
                if (creator == null) {
                    return null;
                }
                return (T) creator.createFromParcel(parcel);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                return null;
            }
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            String string = parcel.readString();
            parcel.setDataPosition(iDataPosition);
            return (f) a(string, parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i) {
            return new f[i];
        }
    };
    public int b;

    public f() {
        this.b = 10009;
    }

    public f(Parcel parcel) {
        parcel.readString();
    }

    public static <T extends f> T a(f fVar, Class<T> cls) {
        if (fVar == null) {
            return null;
        }
        try {
            return cls.cast(fVar);
        } catch (ClassCastException unused) {
            com.huawei.hms.kit.awareness.b.a.c.d("InternalResult", "result cast fail!", new Object[0]);
            return null;
        }
    }

    public void a(int i) {
        this.b = i;
    }

    public int c() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getClass().getName());
    }
}
