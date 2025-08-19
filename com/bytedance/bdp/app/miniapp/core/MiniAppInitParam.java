package com.bytedance.bdp.app.miniapp.core;

import X.C483220IqT;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.app.miniapp.core.MiniAppInitParam;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppInitParam implements Parcelable {
    public static final C483220IqT CREATOR = new Parcelable.Creator<MiniAppInitParam>() { // from class: X.0IqT
        @Override // android.os.Parcelable.Creator
        public final MiniAppInitParam[] newArray(int i) {
            return new MiniAppInitParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MiniAppInitParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MiniAppInitParam(parcel);
        }
    };
    public final String a;
    public final String b;
    public final long c;
    public SchemaInfo mSchemaInfo;
    public BdpStartUpParam mStartUpParam;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final SchemaInfo LIZ() {
        return this.mSchemaInfo;
    }

    public final BdpStartUpParam LIZIZ() {
        return this.mStartUpParam;
    }

    public MiniAppInitParam() {
        this.b = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppInitParam(String mTriggerFrom) {
        this();
        Intrinsics.checkNotNullParameter(mTriggerFrom, "mTriggerFrom");
        this.a = mTriggerFrom;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppInitParam(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.a = parcel.readString();
        this.mSchemaInfo = (SchemaInfo) parcel.readParcelable(SchemaInfo.class.getClassLoader());
        this.b = String.valueOf(parcel.readString());
        this.c = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeParcelable(this.mSchemaInfo, i);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppInitParam(String mTriggerFrom, BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo) {
        this();
        Intrinsics.checkNotNullParameter(mTriggerFrom, "mTriggerFrom");
        this.a = mTriggerFrom;
        this.mStartUpParam = bdpStartUpParam;
        this.mSchemaInfo = schemaInfo;
    }
}
