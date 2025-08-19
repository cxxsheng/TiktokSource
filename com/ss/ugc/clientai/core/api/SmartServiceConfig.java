package com.ss.ugc.clientai.core.api;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class SmartServiceConfig implements Parcelable {
    public static final Parcelable.Creator<SmartServiceConfig> CREATOR = new C445510HSg(SmartServiceConfig.class);
    public final String a;
    public Map<String, Object> b;
    public Object c;

    public SmartServiceConfig(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readHashMap(SmartServiceConfig.class.getClassLoader());
        this.c = AutoParcelManager.getInstance().LIZIZ(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeMap(this.b);
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Object obj = this.c;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
    }

    public final Map<String, Object> LIZ() {
        Map<String, Object> map = this.b;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        this.b = map2;
        return map2;
    }

    public final String toString() {
        String name;
        StringBuilder sb = new StringBuilder("{");
        if (this.b != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("extConfigMap:");
            sb2.append(this.b);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (this.c != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", extConfigObj:");
            Object obj = this.c;
            if (obj != null) {
                name = obj.getClass().getName();
            } else {
                name = null;
            }
            sb3.append(name);
            sb.append(StringBuilderCache.release(sb3));
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public SmartServiceConfig(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
    }
}
