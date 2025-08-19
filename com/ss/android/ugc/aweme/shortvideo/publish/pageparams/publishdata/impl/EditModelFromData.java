package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C764120TrT;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelFromData;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class EditModelFromData implements FromData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Parcelable.Creator<EditModelFromData> CREATOR;
    public final VideoPublishEditModel editModel;
    public final C764120TrT isFromDraft$delegate;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromBindAweme() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromNotes() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromNotesWithoutSkip() {
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editModel, i);
    }

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromCrash() {
        return this.editModel.isFromCrash();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData
    public boolean isFromThirdPartApp() {
        return this.editModel.isFromShareLink;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(EditModelFromData.class, "isFromDraft", "isFromDraft()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        CREATOR = new Parcelable.Creator<EditModelFromData>() { // from class: X.0TKu
            @Override // android.os.Parcelable.Creator
            public final EditModelFromData[] newArray(int i) {
                return new EditModelFromData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final EditModelFromData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EditModelFromData((VideoPublishEditModel) parcel.readParcelable(EditModelFromData.class.getClassLoader()));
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

    public EditModelFromData(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
        this.isFromDraft$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 182), new ALambdaS849S0100000_18(this, 134));
    }
}
