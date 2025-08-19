package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.DataConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class DataConfigCompat extends DataConfig {
    public static final Parcelable.Creator<DataConfigCompat> CREATOR = new Creator();
    public AICreationStickerInfo aiCreationStickerInfo;
    public String aigcTypeStr;
    public Effect effect;
    public String imageTemplateId;

    @SerializedName("preset_music")
    public String presetMusic;

    @SerializedName("ugc_lora_data")
    public AIGCUGCLORAData ugcLoraData;

    public static final class Creator implements Parcelable.Creator<DataConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DataConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DataConfigCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DataConfigCompat[] newArray(int i) {
            return new DataConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.DataConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final AICreationStickerInfo getAiCreationStickerInfo() {
        return this.aiCreationStickerInfo;
    }

    public final String getAigcTypeStr() {
        return this.aigcTypeStr;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final String getPresetMusic() {
        return this.presetMusic;
    }

    public final AIGCUGCLORAData getUgcLoraData() {
        return this.ugcLoraData;
    }

    public DataConfigCompat() {
        super(null, null, null, null, null);
    }

    public final void setAiCreationStickerInfo(AICreationStickerInfo aICreationStickerInfo) {
        this.aiCreationStickerInfo = aICreationStickerInfo;
    }

    public final void setAigcTypeStr(String str) {
        this.aigcTypeStr = str;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public final void setPresetMusic(String str) {
        this.presetMusic = str;
    }

    public final void setUgcLoraData(AIGCUGCLORAData aIGCUGCLORAData) {
        this.ugcLoraData = aIGCUGCLORAData;
    }
}
