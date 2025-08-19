package com.huawei.hms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes42.dex */
public final class DataHolderCreator implements Parcelable.Creator<DataHolder> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public final DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public final DataHolder createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i = 0;
        String[] strArrCreateStringArray = null;
        int i2 = 0;
        int i3 = 0;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleCreateBundle = null;
        while (i <= iValidateObjectHeader && parcel.dataPosition() < iValidateObjectHeader) {
            i++;
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId != 1000) {
                if (fieldId != 1) {
                    if (fieldId != 2) {
                        if (fieldId != 3) {
                            if (fieldId != 4) {
                                SafeParcelReader.skipUnknownField(parcel, header);
                            } else {
                                bundleCreateBundle = SafeParcelReader.createBundle(parcel, header);
                            }
                        } else {
                            i3 = SafeParcelReader.readInt(parcel, header);
                        }
                    } else {
                        cursorWindowArr = (CursorWindow[]) SafeParcelReader.createTypedArray(parcel, header, CursorWindow.CREATOR);
                    }
                } else {
                    strArrCreateStringArray = SafeParcelReader.createStringArray(parcel, header);
                }
            } else {
                i2 = SafeParcelReader.readInt(parcel, header);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new DataHolder(i2, strArrCreateStringArray, cursorWindowArr, i3, bundleCreateBundle);
    }
}
