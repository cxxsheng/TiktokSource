package com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ReadTextModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ReadTextModel> CREATOR = new Parcelable.Creator<ReadTextModel>() { // from class: X.0T03
        @Override // android.os.Parcelable.Creator
        public final ReadTextModel[] newArray(int i) {
            return new ReadTextModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReadTextModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ReadTextModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SuppressSaveToDraft
    public final String effectId;

    @SuppressSaveToDraft
    public final String file;

    @SuppressSaveToDraft
    public final String speakerId;

    @SuppressSaveToDraft
    public final String text;

    public final ReadTextModel copy(String text, String speakerId, String str, String str2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        return new ReadTextModel(text, speakerId, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadTextModel(text=");
        sb.append(this.text);
        sb.append(", speakerId=");
        sb.append(this.speakerId);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", file=");
        sb.append(this.file);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeString(this.speakerId);
        dest.writeString(this.effectId);
        dest.writeString(this.file);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getFile() {
        return this.file;
    }

    public final String getSpeakerId() {
        return this.speakerId;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadTextModel)) {
            return false;
        }
        ReadTextModel readTextModel = (ReadTextModel) obj;
        if (Intrinsics.areEqual(this.text, readTextModel.text) && Intrinsics.areEqual(this.speakerId, readTextModel.speakerId) && Intrinsics.areEqual(this.effectId, readTextModel.effectId) && Intrinsics.areEqual(this.file, readTextModel.file)) {
            return true;
        }
        return false;
    }

    public ReadTextModel(String text, String speakerId, String str, String str2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        this.text = text;
        this.speakerId = speakerId;
        this.effectId = str;
        this.file = str2;
    }
}
