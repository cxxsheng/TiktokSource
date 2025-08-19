package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.AIGCConfig;
import com.ss.ugc.aweme.creation.AIScene;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AIGCConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIGCConfig> CREATOR = new Parcelable.Creator<AIGCConfig>() { // from class: X.0GRF
        @Override // android.os.Parcelable.Creator
        public final AIGCConfig[] newArray(int i) {
            return new AIGCConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGCConfig createFromParcel(Parcel parcel) {
            AIScene aISceneValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                aISceneValueOf = null;
            } else {
                aISceneValueOf = AIScene.valueOf(parcel.readString());
            }
            return new AIGCConfig(aISceneValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("ai_entrance")
    public String aiEntrance;

    @SerializedName("ai_scene")
    public AIScene aiScene;

    @SerializedName("external_uid")
    public String externalUid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AIScene aIScene = this.aiScene;
        if (aIScene == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aIScene.name());
        }
        dest.writeString(this.aiEntrance);
        dest.writeString(this.externalUid);
    }

    public final String getAiEntrance() {
        return this.aiEntrance;
    }

    public final AIScene getAiScene() {
        return this.aiScene;
    }

    public final String getExternalUid() {
        return this.externalUid;
    }

    public AIGCConfig() {
        this(null, null, null);
    }

    public final void setAiEntrance(String str) {
        this.aiEntrance = str;
    }

    public final void setAiScene(AIScene aIScene) {
        this.aiScene = aIScene;
    }

    public final void setExternalUid(String str) {
        this.externalUid = str;
    }

    public AIGCConfig(AIScene aIScene, String str, String str2) {
        this.aiScene = aIScene;
        this.aiEntrance = str;
        this.externalUid = str2;
    }
}
