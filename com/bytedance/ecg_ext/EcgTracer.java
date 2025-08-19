package com.bytedance.ecg_ext;

import X.C1757010viK;
import X.C1G5A;
import X.C1G5B;
import X.C1G5C;
import X.C1G5E;
import X.C1G5G;
import X.C1G5I;
import X.C1G5J;
import X.C1G5P;
import X.C960030ays;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ecg_engine.api.trace.StatusCode;
import com.bytedance.ecg_engine.buz.BuzTracerProvider;
import com.bytedance.ecg_engine.sdk.trace.SdkSpan;
import com.bytedance.ecg_ext.EcgTracer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EcgTracer implements Parcelable, Serializable {
    public static final long serialVersionUID = 1;
    public final String _uuid;
    public static final C1757010viK Companion = new Object() { // from class: X.0viK
    };
    public static final Parcelable.Creator<EcgTracer> CREATOR = new Parcelable.Creator<EcgTracer>() { // from class: X.0viJ
        @Override // android.os.Parcelable.Creator
        public final EcgTracer[] newArray(int i) {
            return new EcgTracer[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EcgTracer createFromParcel(Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new EcgTracer(in.readString());
        }
    };

    private Object[] getObjects() {
        return new Object[]{this._uuid};
    }

    public final EcgTracer copy(String _uuid) {
        Intrinsics.checkNotNullParameter(_uuid, "_uuid");
        return new EcgTracer(_uuid);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcgTracer) {
            return CheckNpe.checkEqual(((EcgTracer) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcgTracer:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this._uuid);
    }

    public final String get_uuid() {
        return this._uuid;
    }

    public final void end() {
        Map<String, C1G5C> map = C960030ays.LIZ;
        C1G5C c1g5c = (C1G5C) ((LinkedHashMap) map).get(this._uuid);
        if (c1g5c != null) {
            c1g5c.LJI(StatusCode.OK);
            c1g5c.end();
            map.remove(this._uuid);
        }
    }

    public EcgTracer(String _uuid) {
        Intrinsics.checkNotNullParameter(_uuid, "_uuid");
        this._uuid = _uuid;
    }

    public final void fail(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Map<String, C1G5C> map = C960030ays.LIZ;
        C1G5C c1g5c = (C1G5C) ((LinkedHashMap) map).get(this._uuid);
        if (c1g5c != null) {
            c1g5c.LIZJ(StatusCode.ERROR, errorMsg);
            c1g5c.end();
            map.remove(this._uuid);
        }
    }

    public final void event(String stepName, C1G5G attrs) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        C1G5C c1g5c = (C1G5C) ((LinkedHashMap) C960030ays.LIZ).get(this._uuid);
        if (c1g5c != null) {
            c1g5c.LJFF(stepName, attrs);
        }
    }

    public final void setAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1G5C c1g5c = (C1G5C) ((LinkedHashMap) C960030ays.LIZ).get(this._uuid);
        if (c1g5c != null) {
            c1g5c.setAttribute(key, value);
        }
    }

    public final void event(String stepName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        C1G5C c1g5c = (C1G5C) ((LinkedHashMap) C960030ays.LIZ).get(this._uuid);
        if (c1g5c != null) {
            if (map == null) {
                c1g5c.LIZIZ(stepName);
                return;
            }
            C1G5I c1g5i = new C1G5I();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                c1g5i.LIZIZ(C1G5E.LIZ(key), entry.getValue());
            }
            C1G5J c1g5jLIZ = c1g5i.LIZ();
            Intrinsics.checkNotNullExpressionValue(c1g5jLIZ, "attrs.build()");
            c1g5c.LJFF(stepName, c1g5jLIZ);
        }
    }

    public final void step(String stepName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Map<String, C1G5C> map2 = C960030ays.LIZ;
        C1G5C c1g5c = (C1G5C) ((LinkedHashMap) map2).get(this._uuid);
        if (c1g5c != null) {
            C1G5P c1g5p = ((SdkSpan) c1g5c).LJII;
            Intrinsics.checkNotNullExpressionValue(c1g5p, "(parent as SdkSpan).instrumentationScopeInfo");
            String strLIZ = c1g5p.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "(parent as SdkSpan).instrumentationScopeInfo.name");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "UUID.randomUUID().toString()");
            EcgTracer ecgTracer = new EcgTracer(string);
            String str = ecgTracer.get_uuid();
            C1G5A c1g5aLIZ = new BuzTracerProvider(strLIZ).LIZ().LIZ(stepName);
            Intrinsics.checkNotNullExpressionValue(c1g5aLIZ, "BuzTracerProvider(module…r().spanBuilder(taskName)");
            C1G5B.LIZIZ(c1g5aLIZ, (C1G5C) ((LinkedHashMap) map2).get(get_uuid()));
            C1G5C c1g5cLIZIZ = c1g5aLIZ.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(c1g5cLIZIZ, "BuzTracerProvider(module…[it._uuid] }).startSpan()");
            map2.put(str, c1g5cLIZIZ);
            if (map != null) {
                C1G5C c1g5c2 = (C1G5C) ((LinkedHashMap) map2).get(ecgTracer._uuid);
                if (c1g5c2 != null) {
                    C1G5B.LIZ(c1g5c2, map);
                }
            }
            ecgTracer.end();
        }
    }
}
