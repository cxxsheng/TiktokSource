package com.ss.android.ugc.aweme.services.binding;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MaterialBindingData implements Serializable {

    @SerializedName("bind_type")
    public final String bindType;

    @SerializedName("data_type")
    public final Integer dataType;

    @SerializedName("effect")
    public final Effect effect;

    @SerializedName("extra_config")
    public final String extraConfig;

    @SerializedName("flash_mob_sticker")
    public final InteractStickerStruct flashMobSticker;

    @SerializedName("id")
    public final String id;

    @SerializedName("music_info")
    public final Music musicInfo;

    @SerializedName("mv_info")
    public final MvModel mvInfo;

    @SerializedName("source_list")
    public final List<MaterialBindingDataSource> sourceList;

    public final MaterialBindingData copy(String str, Integer num, List<MaterialBindingDataSource> list, String str2, InteractStickerStruct interactStickerStruct, Effect effect, MvModel mvModel, Music music, String str3) {
        return new MaterialBindingData(str, num, list, str2, interactStickerStruct, effect, mvModel, music, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialBindingData)) {
            return false;
        }
        MaterialBindingData materialBindingData = (MaterialBindingData) obj;
        return Intrinsics.areEqual(this.id, materialBindingData.id) && Intrinsics.areEqual(this.dataType, materialBindingData.dataType) && Intrinsics.areEqual(this.sourceList, materialBindingData.sourceList) && Intrinsics.areEqual(this.bindType, materialBindingData.bindType) && Intrinsics.areEqual(this.flashMobSticker, materialBindingData.flashMobSticker) && Intrinsics.areEqual(this.effect, materialBindingData.effect) && Intrinsics.areEqual(this.mvInfo, materialBindingData.mvInfo) && Intrinsics.areEqual(this.musicInfo, materialBindingData.musicInfo) && Intrinsics.areEqual(this.extraConfig, materialBindingData.extraConfig);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.dataType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<MaterialBindingDataSource> list = this.sourceList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.bindType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct = this.flashMobSticker;
        int iHashCode5 = (iHashCode4 + (interactStickerStruct == null ? 0 : interactStickerStruct.hashCode())) * 31;
        Effect effect = this.effect;
        int iHashCode6 = (iHashCode5 + (effect == null ? 0 : effect.hashCode())) * 31;
        MvModel mvModel = this.mvInfo;
        int iHashCode7 = (iHashCode6 + (mvModel == null ? 0 : mvModel.hashCode())) * 31;
        Music music = this.musicInfo;
        int iHashCode8 = (iHashCode7 + (music == null ? 0 : music.hashCode())) * 31;
        String str3 = this.extraConfig;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialBindingData(id=");
        sb.append(this.id);
        sb.append(", dataType=");
        sb.append(this.dataType);
        sb.append(", sourceList=");
        sb.append(this.sourceList);
        sb.append(", bindType=");
        sb.append(this.bindType);
        sb.append(", flashMobSticker=");
        sb.append(this.flashMobSticker);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", mvInfo=");
        sb.append(this.mvInfo);
        sb.append(", musicInfo=");
        sb.append(this.musicInfo);
        sb.append(", extraConfig=");
        sb.append(this.extraConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBindType() {
        return this.bindType;
    }

    public final Integer getDataType() {
        return this.dataType;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final InteractStickerStruct getFlashMobSticker() {
        return this.flashMobSticker;
    }

    public final String getId() {
        return this.id;
    }

    public final Music getMusicInfo() {
        return this.musicInfo;
    }

    public final MvModel getMvInfo() {
        return this.mvInfo;
    }

    public final List<MaterialBindingDataSource> getSourceList() {
        return this.sourceList;
    }

    public MaterialBindingData() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public MaterialBindingData(String str, Integer num, List<MaterialBindingDataSource> list, String str2, InteractStickerStruct interactStickerStruct, Effect effect, MvModel mvModel, Music music, String str3) {
        this.id = str;
        this.dataType = num;
        this.sourceList = list;
        this.bindType = str2;
        this.flashMobSticker = interactStickerStruct;
        this.effect = effect;
        this.mvInfo = mvModel;
        this.musicInfo = music;
        this.extraConfig = str3;
    }
}
