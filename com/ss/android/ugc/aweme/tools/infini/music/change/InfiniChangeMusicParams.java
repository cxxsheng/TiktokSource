package com.ss.android.ugc.aweme.tools.infini.music.change;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams;
import com.ss.android.ugc.aweme.tools.infini.music.change.InfiniChangeMusicParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniChangeMusicParams extends InfiniALsBridgeParams {
    public static final Parcelable.Creator<InfiniChangeMusicParams> CREATOR = new Parcelable.Creator<InfiniChangeMusicParams>() { // from class: X.0RzW
        @Override // android.os.Parcelable.Creator
        public final InfiniChangeMusicParams[] newArray(int i) {
            return new InfiniChangeMusicParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniChangeMusicParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniChangeMusicParams((CreationData) parcel.readParcelable(InfiniChangeMusicParams.class.getClassLoader()), (InfiniComposer) parcel.readSerializable());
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

    public InfiniChangeMusicParams(CreationData creationData, InfiniComposer infiniComposer) {
        super(creationData);
        this.b = creationData;
        this.c = infiniComposer;
    }
}
