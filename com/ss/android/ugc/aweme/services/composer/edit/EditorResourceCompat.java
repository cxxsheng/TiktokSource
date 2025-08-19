package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorResource;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorResourceCompat extends EditorResource {
    public static final Parcelable.Creator<EditorResourceCompat> CREATOR = new Creator();

    @SerializedName("audio_path")
    public String audioPath;

    public static final class Creator implements Parcelable.Creator<EditorResourceCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorResourceCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditorResourceCompat(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorResourceCompat[] newArray(int i) {
            return new EditorResourceCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.EditorResource, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.audioPath);
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public EditorResourceCompat() {
        this(null);
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public EditorResourceCompat(String str) {
        super(null, null, null, null, null, null);
        this.audioPath = str;
    }
}
