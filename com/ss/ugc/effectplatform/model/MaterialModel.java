package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.MaterialModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MaterialModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MaterialModel> CREATOR = new Parcelable.Creator<MaterialModel>() { // from class: X.0Fg7
        @Override // android.os.Parcelable.Creator
        public final MaterialModel[] newArray(int i) {
            return new MaterialModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MaterialModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new MaterialModel(lValueOf, (Effect) parcel.readParcelable(MaterialModel.class.getClassLoader()));
        }
    };
    public Effect sticker_data;
    public Long use_count;

    public final MaterialModel copy(Long l, Effect effect) {
        return new MaterialModel(l, effect);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialModel)) {
            return false;
        }
        MaterialModel materialModel = (MaterialModel) obj;
        return Intrinsics.areEqual(this.use_count, materialModel.use_count) && Intrinsics.areEqual(this.sticker_data, materialModel.sticker_data);
    }

    public int hashCode() {
        Long l = this.use_count;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Effect effect = this.sticker_data;
        return iHashCode + (effect != null ? effect.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialModel(use_count=");
        sb.append(this.use_count);
        sb.append(", sticker_data=");
        sb.append(this.sticker_data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        Long l = this.use_count;
        if (l == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeLong(l.longValue());
        }
        out.writeParcelable(this.sticker_data, i);
    }

    public final Effect getSticker_data() {
        return this.sticker_data;
    }

    public final Long getUse_count() {
        return this.use_count;
    }

    public MaterialModel() {
        this(null, null);
    }

    public final void setSticker_data(Effect effect) {
        this.sticker_data = effect;
    }

    public final void setUse_count(Long l) {
        this.use_count = l;
    }

    public MaterialModel(Long l, Effect effect) {
        this.use_count = l;
        this.sticker_data = effect;
    }
}
