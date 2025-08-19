package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordPresetResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordPresetResource> CREATOR = new Creator();
    public boolean autoApplyEffect;
    public Effect customizedProp;
    public final String customizedPropId;
    public Effect effect;
    public final String effectId;
    public List<? extends Effect> effectList;
    public String effectSocialData;
    public HashMap<String, String> extraMap;
    public final String imageTemplateId;
    public final List<String> insertPropIds;
    public final String lastGroupId;
    public String musicId;
    public MusicModel musicModel;

    public final RecordPresetResource copy(String str, Effect effect, String str2, MusicModel musicModel, String str3, String str4, Effect effect2, String str5, List<String> list, List<? extends Effect> list2, String str6, HashMap<String, String> map) {
        return new RecordPresetResource(str, effect, str2, musicModel, str3, str4, effect2, str5, list, list2, str6, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        return "RecordPresetResource(effectId=" + this.effectId + ", effect=" + this.effect + ", musicId=" + this.musicId + ", musicModel=" + this.musicModel + ", lastGroupId=" + this.lastGroupId + ", customizedPropId=" + this.customizedPropId + ", customizedProp=" + this.customizedProp + ", imageTemplateId=" + this.imageTemplateId + ", insertPropIds=" + this.insertPropIds + ", effectList=" + this.effectList + ", effectSocialData=" + this.effectSocialData + ", extraMap=" + this.extraMap + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeParcelable(this.effect, i);
        dest.writeString(this.musicId);
        dest.writeSerializable(this.musicModel);
        dest.writeString(this.lastGroupId);
        dest.writeString(this.customizedPropId);
        dest.writeParcelable(this.customizedProp, i);
        dest.writeString(this.imageTemplateId);
        dest.writeStringList(this.insertPropIds);
        List<? extends Effect> list = this.effectList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<? extends Effect> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.effectSocialData);
        HashMap<String, String> map = this.extraMap;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final boolean getAutoApplyEffect() {
        return this.autoApplyEffect;
    }

    public final Effect getCustomizedProp() {
        return this.customizedProp;
    }

    public final String getCustomizedPropId() {
        return this.customizedPropId;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final List<Effect> getEffectList() {
        return this.effectList;
    }

    public final String getEffectSocialData() {
        return this.effectSocialData;
    }

    public final HashMap<String, String> getExtraMap() {
        return this.extraMap;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final List<String> getInsertPropIds() {
        return this.insertPropIds;
    }

    public final String getLastGroupId() {
        return this.lastGroupId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final MusicModel getMusicModel() {
        return this.musicModel;
    }

    public final boolean containsMusic() {
        if (this.musicId == null && this.musicModel == null) {
            return false;
        }
        return true;
    }

    public RecordPresetResource() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final List<String> getCompatEffectIds() {
        return LIZ(this.insertPropIds, this.effectId, AFLambdaS415S0000000_2.get$arr$(40));
    }

    public final List<Effect> getCompatEffectList() {
        return LIZ(this.effectList, this.effect, AFLambdaS421S0000000_8.get$arr$(91));
    }

    public final String getEffectIdOrNull() {
        if (!containsEffect()) {
            return null;
        }
        Effect effect = this.effect;
        if (effect != null) {
            return effect.getEffectId();
        }
        String str = this.effectId;
        if (str == null) {
            return null;
        }
        return str;
    }

    public final String getMusicIdOrNull() {
        if (!containsMusic()) {
            return null;
        }
        MusicModel musicModel = this.musicModel;
        if (musicModel != null) {
            return musicModel.getMusicId();
        }
        String str = this.musicId;
        if (str == null) {
            return null;
        }
        return str;
    }

    public final boolean containsEffect() {
        String str = this.effectId;
        if ((str == null || str.length() == 0) && this.effect == null) {
            String str2 = this.customizedPropId;
            if ((str2 == null || str2.length() == 0) && this.customizedProp == null) {
                List<String> list = this.insertPropIds;
                if (list == null || list.isEmpty()) {
                    List<? extends Effect> list2 = this.effectList;
                    if (list2 == null || list2.isEmpty()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean isEmpty() {
        String str = this.effectId;
        if ((str != null && str.length() != 0) || this.effect != null) {
            return false;
        }
        String str2 = this.musicId;
        if ((str2 != null && str2.length() != 0) || this.musicModel != null) {
            return false;
        }
        List<String> list = this.insertPropIds;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        List<? extends Effect> list2 = this.effectList;
        if ((list2 != null && !list2.isEmpty()) || this.effectSocialData != null || this.extraMap != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        String str = this.effectId;
        int iHashCode7 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        Effect effect = this.effect;
        if (effect != null) {
            iHashCode2 = effect.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i = iHashCode + iHashCode2;
        String str2 = this.musicId;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i2 = i + iHashCode3;
        MusicModel musicModel = this.musicModel;
        if (musicModel != null) {
            iHashCode4 = musicModel.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i3 = i2 + iHashCode4;
        String str3 = this.lastGroupId;
        if (str3 != null) {
            iHashCode5 = str3.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i4 = i3 + iHashCode5;
        String str4 = this.customizedPropId;
        if (str4 != null) {
            iHashCode6 = str4.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i5 = i4 + iHashCode6;
        Effect effect2 = this.customizedProp;
        if (effect2 != null) {
            iHashCode7 = effect2.hashCode();
        }
        return i5 + iHashCode7;
    }

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<RecordPresetResource> {
        @Override // android.os.Parcelable.Creator
        public final RecordPresetResource[] newArray(int i) {
            return new RecordPresetResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordPresetResource createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(RecordPresetResource.class.getClassLoader());
            String string2 = parcel.readString();
            MusicModel musicModel = (MusicModel) parcel.readSerializable();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Effect effect2 = (Effect) parcel.readParcelable(RecordPresetResource.class.getClassLoader());
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            HashMap map = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(RecordPresetResource.class.getClassLoader()));
                }
            }
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                map = new HashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new RecordPresetResource(string, effect, string2, musicModel, string3, string4, effect2, string5, arrayListCreateStringArrayList, arrayList, string6, map);
        }
    }

    public final void setAutoApplyEffect(boolean z) {
        this.autoApplyEffect = z;
    }

    public final void setCustomizedProp(Effect effect) {
        this.customizedProp = effect;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setEffectList(List<? extends Effect> list) {
        this.effectList = list;
    }

    public final void setEffectSocialData(String str) {
        this.effectSocialData = str;
    }

    public final void setExtraMap(HashMap<String, String> map) {
        this.extraMap = map;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicModel(MusicModel musicModel) {
        this.musicModel = musicModel;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RecordPresetResource)) {
            return false;
        }
        RecordPresetResource recordPresetResource = (RecordPresetResource) obj;
        if (!Intrinsics.areEqual(recordPresetResource.effect, this.effect) || !Intrinsics.areEqual(recordPresetResource.effectId, this.effectId) || !Intrinsics.areEqual(recordPresetResource.musicId, this.musicId) || !Intrinsics.areEqual(recordPresetResource.musicModel, this.musicModel) || !Intrinsics.areEqual(recordPresetResource.lastGroupId, this.lastGroupId) || !Intrinsics.areEqual(recordPresetResource.customizedPropId, this.customizedPropId) || !Intrinsics.areEqual(recordPresetResource.customizedProp, this.customizedProp)) {
            return false;
        }
        return true;
    }

    public static List LIZ(List list, Object obj, Function2 function2) {
        if (obj == null && list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (obj != null && !Intrinsics.areEqual(obj, "")) {
            arrayList.add(obj);
        }
        if (list != null) {
            for (Object obj2 : list) {
                if (((Boolean) function2.invoke(obj, obj2)).booleanValue()) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public RecordPresetResource(String str, Effect effect, String str2, MusicModel musicModel, String str3, String str4, Effect effect2, String str5, List<String> list, List<? extends Effect> list2, String str6, HashMap<String, String> map) {
        this.effectId = str;
        this.effect = effect;
        this.musicId = str2;
        this.musicModel = musicModel;
        this.lastGroupId = str3;
        this.customizedPropId = str4;
        this.customizedProp = effect2;
        this.imageTemplateId = str5;
        this.insertPropIds = list;
        this.effectList = list2;
        this.effectSocialData = str6;
        this.extraMap = map;
        this.autoApplyEffect = true;
    }
}
