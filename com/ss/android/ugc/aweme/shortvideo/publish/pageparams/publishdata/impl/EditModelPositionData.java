package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C764120TrT;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPositionData;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class EditModelPositionData implements PositionData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Parcelable.Creator<EditModelPositionData> CREATOR;
    public final VideoPublishEditModel editModel;
    public final C764120TrT poiModel$delegate;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editModel, i);
    }

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getCity() {
        return this.editModel.city;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getLatitude() {
        return this.editModel.latitude;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getLongitude() {
        return this.editModel.longitude;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getPoiData() {
        return this.editModel.poiData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public PoiIndirect getPoiIndirect() {
        return this.editModel.poiIndirect;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public HashMap<String, String> getPoiServerMobParam() {
        return this.editModel.poiServerMobParam;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public POIModel getPoiModel() {
        return (POIModel) this.poiModel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(EditModelPositionData.class, "poiModel", "getPoiModel()Lcom/ss/ugc/aweme/poi/POIModel;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        CREATOR = new Parcelable.Creator<EditModelPositionData>() { // from class: X.0TKs
            @Override // android.os.Parcelable.Creator
            public final EditModelPositionData[] newArray(int i) {
                return new EditModelPositionData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final EditModelPositionData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EditModelPositionData((VideoPublishEditModel) parcel.readParcelable(EditModelPositionData.class.getClassLoader()));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setCity(String str) {
        this.editModel.city = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setLatitude(String str) {
        this.editModel.latitude = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setLongitude(String str) {
        this.editModel.longitude = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiData(String str) {
        this.editModel.poiData = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiIndirect(PoiIndirect poiIndirect) {
        this.editModel.poiIndirect = poiIndirect;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiServerMobParam(HashMap<String, String> map) {
        this.editModel.poiServerMobParam = map;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiModel(POIModel pOIModel) {
        this.poiModel$delegate.setValue(this, $$delegatedProperties[0], pOIModel);
    }

    public EditModelPositionData(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
        this.poiModel$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 183), new ALambdaS849S0100000_18(this, 135));
    }
}
