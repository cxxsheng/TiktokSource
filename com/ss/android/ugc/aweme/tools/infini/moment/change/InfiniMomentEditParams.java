package com.ss.android.ugc.aweme.tools.infini.moment.change;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams;
import com.ss.android.ugc.aweme.tools.infini.moment.change.InfiniMomentEditParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniMomentEditParams extends InfiniALsBridgeParams {
    public static final Parcelable.Creator<InfiniMomentEditParams> CREATOR = new Parcelable.Creator<InfiniMomentEditParams>() { // from class: X.0RzV
        @Override // android.os.Parcelable.Creator
        public final InfiniMomentEditParams[] newArray(int i) {
            return new InfiniMomentEditParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniMomentEditParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniMomentEditParams((CreationData) parcel.readParcelable(InfiniMomentEditParams.class.getClassLoader()), (InfiniComposer) parcel.readSerializable());
        }
    };
    public CreationData b;
    public final InfiniComposer c;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.b, i);
        dest.writeSerializable(this.c);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams
    public final CreationData LIZ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams
    public final void LIZIZ(CreationData creationData) {
        this.b = creationData;
    }

    public InfiniMomentEditParams(CreationData creationData, InfiniComposer infiniComposer) {
        super(creationData);
        this.b = creationData;
        this.c = infiniComposer;
    }
}
