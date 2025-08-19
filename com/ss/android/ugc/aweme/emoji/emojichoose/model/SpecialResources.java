package com.ss.android.ugc.aweme.emoji.emojichoose.model;

import X.C445510HSg;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.Relation;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SpecialResources implements Serializable, InterfaceC1735810vA8<SpecialResources>, Parcelable {
    public static final Parcelable.Creator<SpecialResources> CREATOR = new C445510HSg(SpecialResources.class);

    @SerializedName("in_advance")
    public Boolean advance;

    @SerializedName("config")
    public Map<String, String> config;

    @SerializedName("index_local")
    public Integer index;

    @SerializedName("is_during_activity")
    public boolean isDuringActivity;

    @SerializedName("name")
    public String name;

    @SerializedName("relation")
    public List<Relation> relation;

    @SerializedName("relation_name")
    public List<String> relationNameList;

    @SerializedName("special_resource")
    public String specialResourceUrl;

    @SerializedName("special_resource_zip")
    public String specialResourceZip;

    @SerializedName("special_type")
    public Integer specialType;

    @SerializedName("trigger_type")
    public String triggerType;

    @SerializedName("version")
    public long version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.index == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.index.intValue());
        }
        parcel.writeString(this.name);
        parcel.writeString(this.specialResourceUrl);
        if (this.specialType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.specialType.intValue());
        }
        parcel.writeStringList(this.relationNameList);
        parcel.writeMap(this.config);
        parcel.writeByte(this.isDuringActivity ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.relation);
        parcel.writeString(this.specialResourceZip);
        parcel.writeLong(this.version);
        if (this.advance == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.advance.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.triggerType);
    }

    public SpecialResources() {
    }

    public final Boolean getAdvance() {
        return this.advance;
    }

    public final Map<String, String> getConfig() {
        return this.config;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Relation> getRelation() {
        return this.relation;
    }

    public final List<String> getRelationNameList() {
        return this.relationNameList;
    }

    public final String getSpecialResourceUrl() {
        return this.specialResourceUrl;
    }

    public final String getSpecialResourceZip() {
        return this.specialResourceZip;
    }

    public final Integer getSpecialType() {
        return this.specialType;
    }

    public final String getTriggerType() {
        return this.triggerType;
    }

    public final long getVersion() {
        return this.version;
    }

    public final boolean isDuringActivity() {
        return this.isDuringActivity;
    }

    /* renamed from: cloneDefault, reason: merged with bridge method [inline-methods] */
    public SpecialResources m831cloneDefault() {
        SpecialResources specialResources = new SpecialResources();
        LIZ(specialResources, this);
        return specialResources;
    }

    @Override // X.InterfaceC1735810vA8
    public String buildIndex() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append('_');
        sb.append(this.version);
        return StringBuilderCache.release(sb);
    }

    public boolean canClean() {
        boolean z = false;
        if (!IMInternalProxy.get().getExperimentService().LLIIL() && !Intrinsics.areEqual(this.advance, Boolean.TRUE) && IMInternalProxy.get().getExperimentService().LJJIIZ()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiskOpt 本次特效资源是否清理 it = ");
        sb.append(z);
        sb.append(" name = ");
        sb.append(this.name);
        sb.append(" triggerType = ");
        sb.append(this.triggerType);
        sb.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    public final void setAdvance(Boolean bool) {
        this.advance = bool;
    }

    public final void setConfig(Map<String, String> map) {
        this.config = map;
    }

    public final void setDuringActivity(boolean z) {
        this.isDuringActivity = z;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRelation(List<Relation> list) {
        this.relation = list;
    }

    public final void setRelationNameList(List<String> list) {
        this.relationNameList = list;
    }

    public final void setSpecialResourceUrl(String str) {
        this.specialResourceUrl = str;
    }

    public final void setSpecialResourceZip(String str) {
        this.specialResourceZip = str;
    }

    public final void setSpecialType(Integer num) {
        this.specialType = num;
    }

    public final void setTriggerType(String str) {
        this.triggerType = str;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    @Override // X.InterfaceC1735810vA8
    public void clearWithIndex(int i) {
        LIZ(this, null);
        this.index = Integer.valueOf(i);
    }

    public void fillDataWithIndexNode(SpecialResources indexNode) {
        Intrinsics.checkNotNullParameter(indexNode, "indexNode");
        LIZ(this, indexNode);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1735810vA8
    public SpecialResources buildIndexNode(int i) {
        SpecialResources specialResourcesM831cloneDefault = (SpecialResources) GsonUtil.fromJson(GsonUtil.toJson(this), SpecialResources.class);
        if (specialResourcesM831cloneDefault == null) {
            specialResourcesM831cloneDefault = m831cloneDefault();
        }
        specialResourcesM831cloneDefault.index = Integer.valueOf(i);
        return specialResourcesM831cloneDefault;
    }

    public SpecialResources(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.index = null;
        } else {
            this.index = Integer.valueOf(parcel.readInt());
        }
        this.name = parcel.readString();
        this.specialResourceUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.specialType = null;
        } else {
            this.specialType = Integer.valueOf(parcel.readInt());
        }
        this.relationNameList = parcel.createStringArrayList();
        this.config = parcel.readHashMap(SpecialResources.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isDuringActivity = z;
        this.relation = parcel.createTypedArrayList(Relation.CREATOR);
        this.specialResourceZip = parcel.readString();
        this.version = parcel.readLong();
        if (parcel.readByte() == 0) {
            this.advance = null;
        } else {
            this.advance = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.triggerType = parcel.readString();
    }

    public boolean canDownload(String str) {
        String str2;
        boolean z = false;
        if (!IMInternalProxy.get().getExperimentService().LLIIL() ? Intrinsics.areEqual(this.advance, Boolean.TRUE) || !IMInternalProxy.get().getExperimentService().LJJIIZ() : (str2 = this.triggerType) == null || str2.length() == 0 ? Intrinsics.areEqual(this.advance, Boolean.TRUE) || !IMInternalProxy.get().getExperimentService().LJJIIZ() : StringExtKt.isNotNullOrEmpty(str) && StringExtKt.isNotNullOrEmpty(this.triggerType) && Intrinsics.areEqual(this.triggerType, str)) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiskOpt 本次特效资源是否能下载 it = ");
        sb.append(z);
        sb.append(" name = ");
        sb.append(this.name);
        sb.append(" triggerType = ");
        sb.append(str);
        sb.append(' ');
        IMLog.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    public static void LIZ(SpecialResources specialResources, SpecialResources specialResources2) {
        Integer num;
        String str;
        String str2;
        Integer num2;
        List<String> list;
        Map<String, String> map;
        boolean z;
        List<Relation> list2;
        String str3;
        long j;
        Boolean bool = null;
        if (specialResources2 != null) {
            num = specialResources2.index;
        } else {
            num = null;
        }
        specialResources.index = num;
        if (specialResources2 != null) {
            str = specialResources2.name;
        } else {
            str = null;
        }
        specialResources.name = str;
        if (specialResources2 != null) {
            str2 = specialResources2.specialResourceUrl;
        } else {
            str2 = null;
        }
        specialResources.specialResourceUrl = str2;
        if (specialResources2 != null) {
            num2 = specialResources2.specialType;
        } else {
            num2 = null;
        }
        specialResources.specialType = num2;
        if (specialResources2 != null) {
            list = specialResources2.relationNameList;
        } else {
            list = null;
        }
        specialResources.relationNameList = list;
        if (specialResources2 != null) {
            map = specialResources2.config;
        } else {
            map = null;
        }
        specialResources.config = map;
        if (specialResources2 != null) {
            z = specialResources2.isDuringActivity;
        } else {
            z = false;
        }
        specialResources.isDuringActivity = z;
        if (specialResources2 != null) {
            list2 = specialResources2.relation;
        } else {
            list2 = null;
        }
        specialResources.relation = list2;
        if (specialResources2 != null) {
            str3 = specialResources2.specialResourceZip;
        } else {
            str3 = null;
        }
        specialResources.specialResourceZip = str3;
        if (specialResources2 != null) {
            j = specialResources2.version;
        } else {
            j = 0;
        }
        specialResources.version = j;
        if (specialResources2 != null) {
            bool = specialResources2.advance;
        }
        specialResources.advance = bool;
    }
}
