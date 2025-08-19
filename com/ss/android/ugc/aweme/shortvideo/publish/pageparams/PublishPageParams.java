package com.ss.android.ugc.aweme.shortvideo.publish.pageparams;

import X.C718210Rzc;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPageParams implements Parcelable {
    public static final Parcelable.Creator<PublishPageParams> CREATOR = new Parcelable.Creator<PublishPageParams>() { // from class: X.0T5M
        @Override // android.os.Parcelable.Creator
        public final PublishPageParams[] newArray(int i) {
            return new PublishPageParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishPageParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PublishData publishData = (PublishData) parcel.readParcelable(PublishPageParams.class.getClassLoader());
            OldIntentData oldIntentDataCreateFromParcel = OldIntentData.CREATOR.createFromParcel(parcel);
            StartPublishPageFrom startPublishPageFromValueOf = StartPublishPageFrom.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new PublishPageParams(publishData, oldIntentDataCreateFromParcel, startPublishPageFromValueOf, z);
        }
    };
    public final PublishData a;
    public final OldIntentData b;
    public final StartPublishPageFrom c;
    public final boolean d;

    public /* synthetic */ PublishPageParams() {
        throw null;
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.a, this.b, this.c, Boolean.valueOf(this.d)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishPageParams) {
            return CheckNpe.checkEqual(((PublishPageParams) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishPageParams:%s,%s,%s,%s", LIZIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
        this.b.writeToParcel(dest, i);
        dest.writeString(this.c.name());
        dest.writeInt(this.d ? 1 : 0);
    }

    public final OldIntentData LIZJ() {
        return this.b;
    }

    public final boolean LIZ() {
        String creationId = C718210Rzc.LIZ(this.a).getEditContextModel().getCreationId();
        if (creationId == null || creationId.length() == 0) {
            return false;
        }
        return true;
    }

    public PublishPageParams(PublishData publishData, OldIntentData oldIntentData, StartPublishPageFrom from, boolean z) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(oldIntentData, "oldIntentData");
        Intrinsics.checkNotNullParameter(from, "from");
        this.a = publishData;
        this.b = oldIntentData;
        this.c = from;
        this.d = z;
        Integer num = oldIntentData.a;
        if ((num == null || num.intValue() != 0) && oldIntentData.a != null) {
            publishData.getFromData().setFromDraft(true);
        }
    }
}
