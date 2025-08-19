package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class RecordPropModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordPropModel> CREATOR = new Parcelable.Creator<RecordPropModel>() { // from class: X.0GTF
        @Override // android.os.Parcelable.Creator
        public final RecordPropModel[] newArray(int i) {
            return new RecordPropModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordPropModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(RecordPropModel.class.getClassLoader()));
                }
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            MultiSegmentPropExtra multiSegmentPropExtra = (MultiSegmentPropExtra) parcel.readParcelable(RecordPropModel.class.getClassLoader());
            int i3 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList2.add(parcel.readParcelable(RecordPropModel.class.getClassLoader()));
                }
            }
            return new RecordPropModel(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, arrayList, arrayListCreateStringArrayList, multiSegmentPropExtra, i3, arrayList2, (EditInsertPropParam) parcel.readParcelable(RecordPropModel.class.getClassLoader()), (RecordStickerModel) parcel.readParcelable(RecordPropModel.class.getClassLoader()));
        }
    };
    public List<AIEffectCaptionModel> aiEffectCaptionModelList;
    public String aigcSyncPropPhotoPath;
    public List<CustomizedPropInfo> customPropInfo;
    public EditInsertPropParam editInsertPropParam;
    public String fromCustomizedPropId;
    public String fromPropEffectId;
    public String fromPropEffectParentId;
    public String isAigcSyncPropMode;
    public String isDefaultContent;
    public String isDefaultProp;
    public String isFromDiyProp;
    public MultiSegmentPropExtra multiSegmentPropClipsInfo;
    public int propCardPosition;
    public String propId;
    public String propSearchParams;
    public String propTabType;
    public List<String> recordShowPropIds;
    public RecordStickerModel recordStickerModel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.propSearchParams);
        dest.writeString(this.fromPropEffectId);
        dest.writeString(this.fromCustomizedPropId);
        dest.writeString(this.fromPropEffectParentId);
        dest.writeString(this.isDefaultProp);
        dest.writeString(this.isDefaultContent);
        dest.writeString(this.isFromDiyProp);
        dest.writeString(this.aigcSyncPropPhotoPath);
        dest.writeString(this.isAigcSyncPropMode);
        dest.writeString(this.propId);
        dest.writeString(this.propTabType);
        List<CustomizedPropInfo> list = this.customPropInfo;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CustomizedPropInfo> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeStringList(this.recordShowPropIds);
        dest.writeParcelable(this.multiSegmentPropClipsInfo, i);
        dest.writeInt(this.propCardPosition);
        List<AIEffectCaptionModel> list2 = this.aiEffectCaptionModelList;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<AIEffectCaptionModel> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), i);
            }
        }
        dest.writeParcelable(this.editInsertPropParam, i);
        dest.writeParcelable(this.recordStickerModel, i);
    }

    public final List<AIEffectCaptionModel> getAiEffectCaptionModelList() {
        return this.aiEffectCaptionModelList;
    }

    public final String getAigcSyncPropPhotoPath() {
        return this.aigcSyncPropPhotoPath;
    }

    public final List<CustomizedPropInfo> getCustomPropInfo() {
        return this.customPropInfo;
    }

    public final EditInsertPropParam getEditInsertPropParam() {
        return this.editInsertPropParam;
    }

    public final String getFromCustomizedPropId() {
        return this.fromCustomizedPropId;
    }

    public final String getFromPropEffectId() {
        return this.fromPropEffectId;
    }

    public final String getFromPropEffectParentId() {
        return this.fromPropEffectParentId;
    }

    public final MultiSegmentPropExtra getMultiSegmentPropClipsInfo() {
        return this.multiSegmentPropClipsInfo;
    }

    public final int getPropCardPosition() {
        return this.propCardPosition;
    }

    public final String getPropSearchParams() {
        return this.propSearchParams;
    }

    public final String getPropTabType() {
        return this.propTabType;
    }

    public final List<String> getRecordShowPropIds() {
        return this.recordShowPropIds;
    }

    public final RecordStickerModel getRecordStickerModel() {
        return this.recordStickerModel;
    }

    public final String isAigcSyncPropMode() {
        return this.isAigcSyncPropMode;
    }

    public final String isDefaultContent() {
        return this.isDefaultContent;
    }

    public final String isDefaultProp() {
        return this.isDefaultProp;
    }

    public final String isFromDiyProp() {
        return this.isFromDiyProp;
    }

    public final List<String> getAllRecordShowPropIds() {
        List<String> list = this.recordShowPropIds;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public RecordPropModel() {
        this(null, null, null, null, "0", null, null, null, null, null, null, null, null, null, 1, null, null, null);
    }

    public final String getPropId() {
        String str = this.propId;
        if (Intrinsics.areEqual(str, Constants.ACCEPT_TIME_SEPARATOR_SP) || Intrinsics.areEqual(str, "0") || str == null || str.length() == 0) {
            return "";
        }
        return str;
    }

    public final String getAllCustomPropIds() {
        List<CustomizedPropInfo> list = this.customPropInfo;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CustomizedPropInfo) it.next()).getCustomizedPropId());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str = (String) next;
                if (str != null && str.length() != 0) {
                    arrayList2.add(next);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return "";
    }

    public final String getAllDiyPropIds() {
        List<CustomizedPropInfo> list = this.customPropInfo;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CustomizedPropInfo) it.next()).getDiyType());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str = (String) next;
                if (str != null && str.length() != 0) {
                    arrayList2.add(next);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return "";
    }

    public final void setAiEffectCaptionModelList(List<AIEffectCaptionModel> list) {
        this.aiEffectCaptionModelList = list;
    }

    public final void setAigcSyncPropMode(String str) {
        this.isAigcSyncPropMode = str;
    }

    public final void setAigcSyncPropPhotoPath(String str) {
        this.aigcSyncPropPhotoPath = str;
    }

    public final void setCustomPropInfo(List<CustomizedPropInfo> list) {
        this.customPropInfo = list;
    }

    public final void setDefaultContent(String str) {
        this.isDefaultContent = str;
    }

    public final void setEditInsertPropParam(EditInsertPropParam editInsertPropParam) {
        this.editInsertPropParam = editInsertPropParam;
    }

    public final void setFromCustomizedPropId(String str) {
        this.fromCustomizedPropId = str;
    }

    public final void setFromDiyProp(String str) {
        this.isFromDiyProp = str;
    }

    public final void setFromPropEffectId(String str) {
        this.fromPropEffectId = str;
    }

    public final void setFromPropEffectParentId(String str) {
        this.fromPropEffectParentId = str;
    }

    public final void setMultiSegmentPropClipsInfo(MultiSegmentPropExtra multiSegmentPropExtra) {
        this.multiSegmentPropClipsInfo = multiSegmentPropExtra;
    }

    public final void setPropCardPosition(int i) {
        this.propCardPosition = i;
    }

    public final void setPropId(String str) {
        this.propId = str;
    }

    public final void setPropSearchParams(String str) {
        this.propSearchParams = str;
    }

    public final void setPropTabType(String str) {
        this.propTabType = str;
    }

    public final void setRecordShowPropIds(List<String> list) {
        this.recordShowPropIds = list;
    }

    public final void setRecordStickerModel(RecordStickerModel recordStickerModel) {
        this.recordStickerModel = recordStickerModel;
    }

    public final void setDefaultProp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isDefaultProp = str;
    }

    public RecordPropModel(String str, String str2, String str3, String str4, String isDefaultProp, String str5, String str6, String str7, String str8, String str9, String str10, List<CustomizedPropInfo> list, List<String> list2, MultiSegmentPropExtra multiSegmentPropExtra, int i, List<AIEffectCaptionModel> list3, EditInsertPropParam editInsertPropParam, RecordStickerModel recordStickerModel) {
        Intrinsics.checkNotNullParameter(isDefaultProp, "isDefaultProp");
        this.propSearchParams = str;
        this.fromPropEffectId = str2;
        this.fromCustomizedPropId = str3;
        this.fromPropEffectParentId = str4;
        this.isDefaultProp = isDefaultProp;
        this.isDefaultContent = str5;
        this.isFromDiyProp = str6;
        this.aigcSyncPropPhotoPath = str7;
        this.isAigcSyncPropMode = str8;
        this.propId = str9;
        this.propTabType = str10;
        this.customPropInfo = list;
        this.recordShowPropIds = list2;
        this.multiSegmentPropClipsInfo = multiSegmentPropExtra;
        this.propCardPosition = i;
        this.aiEffectCaptionModelList = list3;
        this.editInsertPropParam = editInsertPropParam;
        this.recordStickerModel = recordStickerModel;
    }
}
