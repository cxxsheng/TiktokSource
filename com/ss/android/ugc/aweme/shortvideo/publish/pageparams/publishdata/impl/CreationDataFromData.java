package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C764120TrT;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataFromData;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CreationDataFromData implements FromData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Parcelable.Creator<CreationDataFromData> CREATOR;
    public final CreationData creationData;
    public final C764120TrT isFromDraft$delegate;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromBindAweme() {
        return CreationReviewerExtKt.LLJLILLLLZIIL(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromCrash() {
        return this.creationData.isFromCrash();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromNotes() {
        return CreationReviewerExtKt.LLLLZLLIL(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromNotesWithoutSkip() {
        return CreationReviewerExtKt.LLLZ(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromThirdPartApp() {
        return this.creationData.getThirdPartyShare().isFromShareLink();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreationDataFromData.class, "isFromDraft", "isFromDraft()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        CREATOR = new Parcelable.Creator<CreationDataFromData>() { // from class: X.0TKt
            @Override // android.os.Parcelable.Creator
            public final CreationDataFromData[] newArray(int i) {
                return new CreationDataFromData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CreationDataFromData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CreationDataFromData((CreationData) parcel.readParcelable(CreationDataFromData.class.getClassLoader()));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromDraft() {
        return ((Boolean) this.isFromDraft$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public void setFromDraft(boolean z) {
        this.isFromDraft$delegate.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    public CreationDataFromData(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
        this.isFromDraft$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 177), new ALambdaS849S0100000_18(this, 129));
    }
}
