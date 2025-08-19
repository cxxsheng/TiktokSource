package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AnchorNoteModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AnchorNoteModel> CREATOR = new Creator();

    @SerializedName("anchor_change_code")
    public String anchorChangeCode;

    @SerializedName("anchor_change_msg")
    public String anchorChangeMsg;

    @SerializedName("anchor_code_meaning")
    public String anchorCodeMeaning;

    @SerializedName("anchor_field_map")
    public ArrayList<ArrayList<String>> anchorFieldMap;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.anchorChangeCode);
        dest.writeString(this.anchorCodeMeaning);
        dest.writeString(this.anchorChangeMsg);
        ArrayList<ArrayList<String>> arrayList = this.anchorFieldMap;
        if (arrayList == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(arrayList.size());
        Iterator<ArrayList<String>> it = arrayList.iterator();
        while (it.hasNext()) {
            dest.writeStringList(it.next());
        }
    }

    public final String getAnchorChangeCode() {
        return this.anchorChangeCode;
    }

    public final String getAnchorChangeMsg() {
        return this.anchorChangeMsg;
    }

    public final String getAnchorCodeMeaning() {
        return this.anchorCodeMeaning;
    }

    public final ArrayList<ArrayList<String>> getAnchorFieldMap() {
        return this.anchorFieldMap;
    }

    public AnchorNoteModel() {
        this("", "", "", new ArrayList());
    }

    public final boolean getLastFieldMapIsNullOrEmpty() {
        ArrayList<ArrayList<String>> arrayList;
        ArrayList arrayList2;
        String str;
        ArrayList<ArrayList<String>> arrayList3;
        ArrayList arrayList4;
        String str2;
        ArrayList<ArrayList<String>> arrayList5 = this.anchorFieldMap;
        if (arrayList5 != null && !arrayList5.isEmpty() && (arrayList = this.anchorFieldMap) != null && (arrayList2 = (ArrayList) CollectionsKt___CollectionsKt.last((List) arrayList)) != null && (str = (String) arrayList2.get(2)) != null && str.length() != 0 && ((arrayList3 = this.anchorFieldMap) == null || (arrayList4 = (ArrayList) CollectionsKt___CollectionsKt.last((List) arrayList3)) == null || (str2 = (String) arrayList4.get(2)) == null || !str2.equals("{}"))) {
            return false;
        }
        return true;
    }

    public static final class Creator implements Parcelable.Creator<AnchorNoteModel> {
        @Override // android.os.Parcelable.Creator
        public final AnchorNoteModel[] newArray(int i) {
            return new AnchorNoteModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AnchorNoteModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.createStringArrayList());
                }
            }
            return new AnchorNoteModel(string, string2, string3, arrayList);
        }
    }

    public final void setAnchorChangeCode(String str) {
        this.anchorChangeCode = str;
    }

    public final void setAnchorChangeMsg(String str) {
        this.anchorChangeMsg = str;
    }

    public final void setAnchorCodeMeaning(String str) {
        this.anchorCodeMeaning = str;
    }

    public final void setAnchorFieldMap(ArrayList<ArrayList<String>> arrayList) {
        this.anchorFieldMap = arrayList;
    }

    public AnchorNoteModel(String str, String str2, String str3, ArrayList<ArrayList<String>> arrayList) {
        this.anchorChangeCode = str;
        this.anchorCodeMeaning = str2;
        this.anchorChangeMsg = str3;
        this.anchorFieldMap = arrayList;
    }
}
