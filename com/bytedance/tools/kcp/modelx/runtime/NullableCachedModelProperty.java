package com.bytedance.tools.kcp.modelx.runtime;

import X.C21247917yk;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class NullableCachedModelProperty<T> implements Serializable, Parcelable {
    public static final Parcelable.Creator<NullableCachedModelProperty> CREATOR = new C445510HSg(NullableCachedModelProperty.class);
    public final transient FlexDataNode a;
    public final transient C21247917yk b;
    public final transient T c;
    public transient T d;

    public NullableCachedModelProperty(Parcel parcel) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public final T getValue() {
        if (!this.a.contains(this.b)) {
            this.d = null;
            return this.c;
        }
        T t2 = this.d;
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) this.a.get(this.b);
        this.d = t3;
        return t3;
    }

    public final void setValue(T t2) {
        this.a.set(this.b, t2);
        this.d = t2;
    }

    public NullableCachedModelProperty(FlexDataNode dataNode, C21247917yk fieldMeta, T t2) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Intrinsics.checkNotNullParameter(fieldMeta, "fieldMeta");
        this.a = dataNode;
        this.b = fieldMeta;
        this.c = t2;
    }
}
