package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ICoCreatorEditActivityLauncher$PageParam implements Parcelable {
    public static final Parcelable.Creator<ICoCreatorEditActivityLauncher$PageParam> CREATOR = new Parcelable.Creator<ICoCreatorEditActivityLauncher$PageParam>() { // from class: X.0Gnb
        @Override // android.os.Parcelable.Creator
        public final ICoCreatorEditActivityLauncher$PageParam[] newArray(int i) {
            return new ICoCreatorEditActivityLauncher$PageParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ICoCreatorEditActivityLauncher$PageParam createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            boolean z2;
            CoSettingDataStruct coSettingDataStructCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CoCreateMobParam coCreateMobParamCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(ICoCreatorEditActivityLauncher$PageParam.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() == 0) {
                coSettingDataStructCreateFromParcel = null;
            } else {
                coSettingDataStructCreateFromParcel = CoSettingDataStruct.CREATOR.createFromParcel(parcel);
            }
            CoSettingDataStruct coSettingDataStruct = coSettingDataStructCreateFromParcel;
            if (parcel.readInt() != 0) {
                coCreateMobParamCreateFromParcel = CoCreateMobParam.CREATOR.createFromParcel(parcel);
            }
            return new ICoCreatorEditActivityLauncher$PageParam(arrayList, z, z2, coSettingDataStruct, coCreateMobParamCreateFromParcel);
        }
    };
    public final List<CoCreatorModel> coCreators;
    public final boolean disableEdit;
    public final boolean isImageMode;
    public final CoCreateMobParam mobParams;
    public final CoSettingDataStruct settingData;

    public final ICoCreatorEditActivityLauncher$PageParam copy(List<CoCreatorModel> list, boolean z, boolean z2, CoSettingDataStruct coSettingDataStruct, CoCreateMobParam coCreateMobParam) {
        return new ICoCreatorEditActivityLauncher$PageParam(list, z, z2, coSettingDataStruct, coCreateMobParam);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ICoCreatorEditActivityLauncher$PageParam)) {
            return false;
        }
        ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParam = (ICoCreatorEditActivityLauncher$PageParam) obj;
        return Intrinsics.areEqual(this.coCreators, iCoCreatorEditActivityLauncher$PageParam.coCreators) && this.isImageMode == iCoCreatorEditActivityLauncher$PageParam.isImageMode && this.disableEdit == iCoCreatorEditActivityLauncher$PageParam.disableEdit && Intrinsics.areEqual(this.settingData, iCoCreatorEditActivityLauncher$PageParam.settingData) && Intrinsics.areEqual(this.mobParams, iCoCreatorEditActivityLauncher$PageParam.mobParams);
    }

    public int hashCode() {
        List<CoCreatorModel> list = this.coCreators;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + (this.isImageMode ? 1231 : 1237)) * 31) + (this.disableEdit ? 1231 : 1237)) * 31;
        CoSettingDataStruct coSettingDataStruct = this.settingData;
        int iHashCode2 = (iHashCode + (coSettingDataStruct == null ? 0 : coSettingDataStruct.hashCode())) * 31;
        CoCreateMobParam coCreateMobParam = this.mobParams;
        return iHashCode2 + (coCreateMobParam != null ? coCreateMobParam.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageParam(coCreators=");
        sb.append(this.coCreators);
        sb.append(", isImageMode=");
        sb.append(this.isImageMode);
        sb.append(", disableEdit=");
        sb.append(this.disableEdit);
        sb.append(", settingData=");
        sb.append(this.settingData);
        sb.append(", mobParams=");
        sb.append(this.mobParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<CoCreatorModel> list = this.coCreators;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CoCreatorModel> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeInt(this.isImageMode ? 1 : 0);
        dest.writeInt(this.disableEdit ? 1 : 0);
        CoSettingDataStruct coSettingDataStruct = this.settingData;
        if (coSettingDataStruct == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            coSettingDataStruct.writeToParcel(dest, i);
        }
        CoCreateMobParam coCreateMobParam = this.mobParams;
        if (coCreateMobParam == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            coCreateMobParam.writeToParcel(dest, i);
        }
    }

    public final List<CoCreatorModel> getCoCreators() {
        return this.coCreators;
    }

    public final boolean getDisableEdit() {
        return this.disableEdit;
    }

    public final CoCreateMobParam getMobParams() {
        return this.mobParams;
    }

    public final CoSettingDataStruct getSettingData() {
        return this.settingData;
    }

    public final boolean isImageMode() {
        return this.isImageMode;
    }

    public ICoCreatorEditActivityLauncher$PageParam() {
        this(null, false, false, null, null);
    }

    public ICoCreatorEditActivityLauncher$PageParam(List<CoCreatorModel> list, boolean z, boolean z2, CoSettingDataStruct coSettingDataStruct, CoCreateMobParam coCreateMobParam) {
        this.coCreators = list;
        this.isImageMode = z;
        this.disableEdit = z2;
        this.settingData = coSettingDataStruct;
        this.mobParams = coCreateMobParam;
    }
}
