package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.EditType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class BasicInfoCompat extends EditComposerBasicInfo {
    public static final Parcelable.Creator<BasicInfoCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<BasicInfoCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicInfoCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new BasicInfoCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicInfoCompat[] newArray(int i) {
            return new BasicInfoCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.EditComposerBasicInfo, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public BasicInfoCompat() {
        super(null, null, null, null, null, EditType.EDIT_TYPE_VIDEO, null);
    }
}
