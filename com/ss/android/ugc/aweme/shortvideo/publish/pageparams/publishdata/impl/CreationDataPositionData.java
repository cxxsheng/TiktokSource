package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C764120TrT;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.model.POIExtraModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPositionData;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CreationDataPositionData implements PositionData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Parcelable.Creator<CreationDataPositionData> CREATOR;
    public final CreationData creationData;
    public final POIExtraModel poiIndirect$receiver;
    public final C764120TrT poiModel$delegate;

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

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getCity() {
        return this.creationData.city;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getLatitude() {
        return this.creationData.latitude;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getLongitude() {
        return this.creationData.longitude;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public String getPoiData() {
        return this.creationData.poiData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public PoiIndirect getPoiIndirect() {
        return this.poiIndirect$receiver.getPoiIndirectModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public HashMap<String, String> getPoiServerMobParam() {
        return this.creationData.poiServerMobParam;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public POIModel getPoiModel() {
        return (POIModel) this.poiModel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreationDataPositionData.class, "poiModel", "getPoiModel()Lcom/ss/ugc/aweme/poi/POIModel;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        CREATOR = new Parcelable.Creator<CreationDataPositionData>() { // from class: X.0TKr
            @Override // android.os.Parcelable.Creator
            public final CreationDataPositionData[] newArray(int i) {
                return new CreationDataPositionData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CreationDataPositionData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CreationDataPositionData((CreationData) parcel.readParcelable(CreationDataPositionData.class.getClassLoader()));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setCity(String str) {
        this.creationData.city = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setLatitude(String str) {
        this.creationData.latitude = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setLongitude(String str) {
        this.creationData.longitude = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiData(String str) {
        this.creationData.poiData = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiIndirect(PoiIndirect poiIndirect) {
        this.poiIndirect$receiver.setPoiIndirectModel(poiIndirect);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiServerMobParam(HashMap<String, String> map) {
        this.creationData.poiServerMobParam = map;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData
    public void setPoiModel(POIModel pOIModel) {
        this.poiModel$delegate.setValue(this, $$delegatedProperties[0], pOIModel);
    }

    public CreationDataPositionData(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
        this.poiModel$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 178), new ALambdaS849S0100000_18(this, 130));
        this.poiIndirect$receiver = creationData.getPoiExtraModel();
    }
}
