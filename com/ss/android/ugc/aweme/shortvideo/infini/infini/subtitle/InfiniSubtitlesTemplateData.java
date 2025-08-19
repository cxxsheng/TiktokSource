package com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.subtitle.MiniDraftModel;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class InfiniSubtitlesTemplateData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniSubtitlesTemplateData> CREATOR = new Parcelable.Creator<InfiniSubtitlesTemplateData>() { // from class: X.0eYL
        @Override // android.os.Parcelable.Creator
        public final InfiniSubtitlesTemplateData[] newArray(int i) {
            return new InfiniSubtitlesTemplateData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniSubtitlesTemplateData createFromParcel(Parcel parcel) {
            ConcurrentHashMap concurrentHashMap;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SubtitlesTemplateInfo subtitlesTemplateInfo = (SubtitlesTemplateInfo) parcel.readSerializable();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                concurrentHashMap = null;
            } else {
                int i = parcel.readInt();
                concurrentHashMap = new ConcurrentHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    concurrentHashMap.put(parcel.readString(), parcel.readSerializable());
                }
            }
            int i3 = parcel.readInt();
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                concurrentHashMap2.put(parcel.readString(), parcel.readSerializable());
            }
            int i5 = parcel.readInt();
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                String string4 = parcel.readString();
                int i7 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList2.add(parcel.readSerializable());
                }
                concurrentHashMap3.put(string4, arrayList2);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i9 = parcel.readInt();
                arrayList = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList.add(FrameFaceResult.CREATOR.createFromParcel(parcel));
                }
            }
            int i11 = parcel.readInt();
            ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                concurrentHashMap4.put(parcel.readString(), parcel.readParcelable(InfiniSubtitlesTemplateData.class.getClassLoader()));
            }
            return new InfiniSubtitlesTemplateData(subtitlesTemplateInfo, string, string2, string3, concurrentHashMap, concurrentHashMap2, concurrentHashMap3, arrayList, concurrentHashMap4);
        }
    };

    @SerializedName("mini_draft_data")
    public String currentLanguageOld;

    @SerializedName("subtitle_current_slots_type")
    public String currentSlotsType;

    @SerializedName("face_info")
    public ArrayList<FrameFaceResult> faceInfo;

    @SerializedName("mini_draft_model_map")
    public ConcurrentHashMap<String, MiniDraftModel> miniDraftModelMap;

    @SerializedName("subtitle_language")
    public String originalLanguageOld;

    @SerializedName("subtitle_slot_to_language")
    public ConcurrentHashMap<String, LanguageData> slotToLanguage;

    @SerializedName("subtitle_lists")
    public ConcurrentHashMap<String, ArrayList<UtteranceWithWords>> subtitleLists;

    @SerializedName("subtitle_result")
    public ConcurrentHashMap<String, SubmitAudioBody> subtitleResult;

    @SerializedName("template_info")
    public SubtitlesTemplateInfo templateInfo;

    private final ConcurrentHashMap<String, SubmitAudioBody> component6() {
        return this.subtitleResult;
    }

    private final ConcurrentHashMap<String, ArrayList<UtteranceWithWords>> component7() {
        return this.subtitleLists;
    }

    public final InfiniSubtitlesTemplateData copy(SubtitlesTemplateInfo subtitlesTemplateInfo, String str, String str2, String str3, ConcurrentHashMap<String, LanguageData> concurrentHashMap, ConcurrentHashMap<String, SubmitAudioBody> subtitleResult, ConcurrentHashMap<String, ArrayList<UtteranceWithWords>> subtitleLists, ArrayList<FrameFaceResult> arrayList, ConcurrentHashMap<String, MiniDraftModel> miniDraftModelMap) {
        Intrinsics.checkNotNullParameter(subtitleResult, "subtitleResult");
        Intrinsics.checkNotNullParameter(subtitleLists, "subtitleLists");
        Intrinsics.checkNotNullParameter(miniDraftModelMap, "miniDraftModelMap");
        return new InfiniSubtitlesTemplateData(subtitlesTemplateInfo, str, str2, str3, concurrentHashMap, subtitleResult, subtitleLists, arrayList, miniDraftModelMap);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniSubtitlesTemplateData)) {
            return false;
        }
        InfiniSubtitlesTemplateData infiniSubtitlesTemplateData = (InfiniSubtitlesTemplateData) obj;
        return Intrinsics.areEqual(this.templateInfo, infiniSubtitlesTemplateData.templateInfo) && Intrinsics.areEqual(this.currentLanguageOld, infiniSubtitlesTemplateData.currentLanguageOld) && Intrinsics.areEqual(this.originalLanguageOld, infiniSubtitlesTemplateData.originalLanguageOld) && Intrinsics.areEqual(this.currentSlotsType, infiniSubtitlesTemplateData.currentSlotsType) && Intrinsics.areEqual(this.slotToLanguage, infiniSubtitlesTemplateData.slotToLanguage) && Intrinsics.areEqual(this.subtitleResult, infiniSubtitlesTemplateData.subtitleResult) && Intrinsics.areEqual(this.subtitleLists, infiniSubtitlesTemplateData.subtitleLists) && Intrinsics.areEqual(this.faceInfo, infiniSubtitlesTemplateData.faceInfo) && Intrinsics.areEqual(this.miniDraftModelMap, infiniSubtitlesTemplateData.miniDraftModelMap);
    }

    public int hashCode() {
        SubtitlesTemplateInfo subtitlesTemplateInfo = this.templateInfo;
        int iHashCode = (subtitlesTemplateInfo == null ? 0 : subtitlesTemplateInfo.hashCode()) * 31;
        String str = this.currentLanguageOld;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originalLanguageOld;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currentSlotsType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ConcurrentHashMap<String, LanguageData> concurrentHashMap = this.slotToLanguage;
        int iHashCode5 = (((((iHashCode4 + (concurrentHashMap == null ? 0 : concurrentHashMap.hashCode())) * 31) + this.subtitleResult.hashCode()) * 31) + this.subtitleLists.hashCode()) * 31;
        ArrayList<FrameFaceResult> arrayList = this.faceInfo;
        return ((iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + this.miniDraftModelMap.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSubtitlesTemplateData(templateInfo=");
        sb.append(this.templateInfo);
        sb.append(", currentLanguageOld=");
        sb.append(this.currentLanguageOld);
        sb.append(", originalLanguageOld=");
        sb.append(this.originalLanguageOld);
        sb.append(", currentSlotsType=");
        sb.append(this.currentSlotsType);
        sb.append(", slotToLanguage=");
        sb.append(this.slotToLanguage);
        sb.append(", subtitleResult=");
        sb.append(this.subtitleResult);
        sb.append(", subtitleLists=");
        sb.append(this.subtitleLists);
        sb.append(", faceInfo=");
        sb.append(this.faceInfo);
        sb.append(", miniDraftModelMap=");
        sb.append(this.miniDraftModelMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.templateInfo);
        dest.writeString(this.currentLanguageOld);
        dest.writeString(this.originalLanguageOld);
        dest.writeString(this.currentSlotsType);
        ConcurrentHashMap<String, LanguageData> concurrentHashMap = this.slotToLanguage;
        if (concurrentHashMap == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(concurrentHashMap.size());
            for (Map.Entry<String, LanguageData> entry : concurrentHashMap.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeSerializable(entry.getValue());
            }
        }
        ConcurrentHashMap<String, SubmitAudioBody> concurrentHashMap2 = this.subtitleResult;
        dest.writeInt(concurrentHashMap2.size());
        for (Map.Entry<String, SubmitAudioBody> entry2 : concurrentHashMap2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeSerializable(entry2.getValue());
        }
        ConcurrentHashMap<String, ArrayList<UtteranceWithWords>> concurrentHashMap3 = this.subtitleLists;
        dest.writeInt(concurrentHashMap3.size());
        for (Map.Entry<String, ArrayList<UtteranceWithWords>> entry3 : concurrentHashMap3.entrySet()) {
            dest.writeString(entry3.getKey());
            ArrayList<UtteranceWithWords> value = entry3.getValue();
            dest.writeInt(value.size());
            Iterator<UtteranceWithWords> it = value.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        ArrayList<FrameFaceResult> arrayList = this.faceInfo;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<FrameFaceResult> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        ConcurrentHashMap<String, MiniDraftModel> concurrentHashMap4 = this.miniDraftModelMap;
        dest.writeInt(concurrentHashMap4.size());
        for (Map.Entry<String, MiniDraftModel> entry4 : concurrentHashMap4.entrySet()) {
            dest.writeString(entry4.getKey());
            dest.writeParcelable(entry4.getValue(), i);
        }
    }

    public final String getCurrentLanguageOld() {
        return this.currentLanguageOld;
    }

    public final String getCurrentSlotsType() {
        return this.currentSlotsType;
    }

    public final ArrayList<FrameFaceResult> getFaceInfo() {
        return this.faceInfo;
    }

    public final ConcurrentHashMap<String, MiniDraftModel> getMiniDraftModelMap() {
        return this.miniDraftModelMap;
    }

    public final String getOriginalLanguageOld() {
        return this.originalLanguageOld;
    }

    public final ConcurrentHashMap<String, LanguageData> getSlotToLanguage() {
        return this.slotToLanguage;
    }

    public final SubtitlesTemplateInfo getTemplateInfo() {
        return this.templateInfo;
    }

    public InfiniSubtitlesTemplateData() {
        this(null, null, null, null, new ConcurrentHashMap(), new ConcurrentHashMap(), new ConcurrentHashMap(), null, new ConcurrentHashMap());
    }

    public final void setCurrentLanguageOld(String str) {
        this.currentLanguageOld = str;
    }

    public final void setCurrentSlotsType(String str) {
        this.currentSlotsType = str;
    }

    public final void setFaceInfo(ArrayList<FrameFaceResult> arrayList) {
        this.faceInfo = arrayList;
    }

    public final void setOriginalLanguageOld(String str) {
        this.originalLanguageOld = str;
    }

    public final void setSlotToLanguage(ConcurrentHashMap<String, LanguageData> concurrentHashMap) {
        this.slotToLanguage = concurrentHashMap;
    }

    public final void setTemplateInfo(SubtitlesTemplateInfo subtitlesTemplateInfo) {
        this.templateInfo = subtitlesTemplateInfo;
    }

    public final void setMiniDraftModelMap(ConcurrentHashMap<String, MiniDraftModel> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.miniDraftModelMap = concurrentHashMap;
    }

    public final LanguageData getLanguageData(String str) {
        ConcurrentHashMap<String, LanguageData> concurrentHashMap;
        if (str == null || (concurrentHashMap = this.slotToLanguage) == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    public final Map<String, ArrayList<UtteranceWithWords>> allUnifiedSubtitleLists(String defaultSlotsType) {
        Intrinsics.checkNotNullParameter(defaultSlotsType, "defaultSlotsType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ArrayList<UtteranceWithWords>> entry : this.subtitleLists.entrySet()) {
            String key = entry.getKey();
            ArrayList<UtteranceWithWords> value = entry.getValue();
            if (!StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "_", false, 2, (Object) null)) {
                key = getSubtitleKey(defaultSlotsType, key);
                this.subtitleLists.put(key, value);
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    public final Map<String, SubmitAudioBody> allUnifiedSubtitleResults(String defaultSlotsType) {
        Intrinsics.checkNotNullParameter(defaultSlotsType, "defaultSlotsType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, SubmitAudioBody> entry : this.subtitleResult.entrySet()) {
            String key = entry.getKey();
            SubmitAudioBody value = entry.getValue();
            if (!StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "_", false, 2, (Object) null)) {
                key = getSubtitleKey(defaultSlotsType, key);
                this.subtitleResult.put(key, value);
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    private final String getSubtitleKey(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        if (str == null) {
            str = "ORIGINAL";
        }
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final void putLanguageData(String slotsType, LanguageData languageData) {
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        Intrinsics.checkNotNullParameter(languageData, "languageData");
        ConcurrentHashMap<String, LanguageData> concurrentHashMap = this.slotToLanguage;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(slotsType, languageData);
        }
    }

    public final ArrayList<UtteranceWithWords> getSubtitleList(String str, String str2) {
        ArrayList<UtteranceWithWords> arrayList;
        if (str2 != null && str2.length() != 0) {
            String subtitleKey = getSubtitleKey(str, str2);
            if (!this.subtitleLists.containsKey(subtitleKey) && (arrayList = this.subtitleLists.get(str2)) != null) {
                this.subtitleLists.put(subtitleKey, arrayList);
            }
            return this.subtitleLists.get(subtitleKey);
        }
        return null;
    }

    public final SubmitAudioBody getSubtitleResult(String str, String str2) {
        SubmitAudioBody submitAudioBody;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            String subtitleKey = getSubtitleKey(str, str2);
            if (!this.subtitleResult.containsKey(subtitleKey) && (submitAudioBody = this.subtitleResult.get(str2)) != null) {
                this.subtitleResult.put(subtitleKey, submitAudioBody);
            }
            return this.subtitleResult.get(subtitleKey);
        }
        return null;
    }

    public final void putSubtitleList(String slotsType, String language, ArrayList<UtteranceWithWords> value) {
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(value, "value");
        this.subtitleLists.put(getSubtitleKey(slotsType, language), value);
    }

    public final void putSubtitleResult(String slotsType, String language, SubmitAudioBody value) {
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(value, "value");
        this.subtitleResult.put(getSubtitleKey(slotsType, language), value);
    }

    public InfiniSubtitlesTemplateData(SubtitlesTemplateInfo subtitlesTemplateInfo, String str, String str2, String str3, ConcurrentHashMap<String, LanguageData> concurrentHashMap, ConcurrentHashMap<String, SubmitAudioBody> subtitleResult, ConcurrentHashMap<String, ArrayList<UtteranceWithWords>> subtitleLists, ArrayList<FrameFaceResult> arrayList, ConcurrentHashMap<String, MiniDraftModel> miniDraftModelMap) {
        Intrinsics.checkNotNullParameter(subtitleResult, "subtitleResult");
        Intrinsics.checkNotNullParameter(subtitleLists, "subtitleLists");
        Intrinsics.checkNotNullParameter(miniDraftModelMap, "miniDraftModelMap");
        this.templateInfo = subtitlesTemplateInfo;
        this.currentLanguageOld = str;
        this.originalLanguageOld = str2;
        this.currentSlotsType = str3;
        this.slotToLanguage = concurrentHashMap;
        this.subtitleResult = subtitleResult;
        this.subtitleLists = subtitleLists;
        this.faceInfo = arrayList;
        this.miniDraftModelMap = miniDraftModelMap;
    }
}
