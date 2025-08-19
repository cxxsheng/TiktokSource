package com.ss.android.ugc.aweme.filter;

import X.C694540R6b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.filter.StrArray;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class StrArray implements Parcelable, Serializable {
    public static final Parcelable.Creator<StrArray> CREATOR = new Parcelable.Creator<StrArray>() { // from class: X.0R6b
        @Override // android.os.Parcelable.Creator
        public final StrArray[] newArray(int i) {
            return new StrArray[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StrArray createFromParcel(Parcel parcel) {
            return new StrArray(parcel, null);
        }
    };
    public List<String> mItems;
    public List<Integer> numbers;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void reset() {
        this.mItems.clear();
        this.numbers.clear();
    }

    public void addIndex() {
        int size = this.mItems.size();
        if (size > 0) {
            this.numbers.add(Integer.valueOf(size - 1));
        }
    }

    public void removeLast() {
        if (!this.mItems.isEmpty()) {
            this.mItems.remove(r1.size() - 1);
        }
    }

    public StrArray() {
        this.mItems = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.numbers = arrayList;
        arrayList.add(-1);
    }

    public void removeLastArray() {
        int size = this.mItems.size();
        int size2 = this.numbers.size();
        if (size > 0 && size2 > 1) {
            int iIntValue = this.numbers.get(size2 - 2).intValue();
            for (int i = size - 1; i > iIntValue; i--) {
                this.mItems.remove(i);
            }
            this.numbers.remove(size2 - 1);
        }
    }

    public String toString() {
        if (this.mItems.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.mItems.get(i));
            if (i != size - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public void add(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mItems.add(str);
        }
    }

    public static StrArray from(String str) {
        StrArray strArray = new StrArray();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                strArray.add(str2);
            }
        }
        return strArray;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.mItems);
        parcel.writeList(this.numbers);
    }

    public StrArray(Parcel parcel, C694540R6b c694540R6b) {
        this.numbers = new ArrayList();
        this.mItems = parcel.createStringArrayList();
        parcel.readList(this.numbers, Integer.class.getClassLoader());
    }
}
