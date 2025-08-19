package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.FlashMobTextReadModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class FlashMobTextReadModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<FlashMobTextReadModel> CREATOR = new Parcelable.Creator<FlashMobTextReadModel>() { // from class: X.0Fl8
        @Override // android.os.Parcelable.Creator
        public final FlashMobTextReadModel[] newArray(int i) {
            return new FlashMobTextReadModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlashMobTextReadModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new FlashMobTextReadModel(boolValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("flash_mob_speak_id")
    public String flashMobSpeakId;

    @SerializedName("has_quick_flash_text_read")
    public Boolean hasQuickFlashTextRead;

    @SerializedName("text_read_key")
    public String textReadKey;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.hasQuickFlashTextRead;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.textReadKey);
        dest.writeString(this.flashMobSpeakId);
    }

    public final String getFlashMobSpeakId() {
        return this.flashMobSpeakId;
    }

    public final Boolean getHasQuickFlashTextRead() {
        return this.hasQuickFlashTextRead;
    }

    public final String getTextReadKey() {
        return this.textReadKey;
    }

    public FlashMobTextReadModel() {
        this(null, null, null);
    }

    public final void setFlashMobSpeakId(String str) {
        this.flashMobSpeakId = str;
    }

    public final void setHasQuickFlashTextRead(Boolean bool) {
        this.hasQuickFlashTextRead = bool;
    }

    public final void setTextReadKey(String str) {
        this.textReadKey = str;
    }

    public FlashMobTextReadModel(Boolean bool, String str, String str2) {
        this.hasQuickFlashTextRead = bool;
        this.textReadKey = str;
        this.flashMobSpeakId = str2;
    }
}
