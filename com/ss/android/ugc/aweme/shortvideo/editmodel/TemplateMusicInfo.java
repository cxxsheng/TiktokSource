package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TemplateMusicInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<TemplateMusicInfo> CREATOR = new Parcelable.Creator<TemplateMusicInfo>() { // from class: X.0Sgj
        @Override // android.os.Parcelable.Creator
        public final TemplateMusicInfo[] newArray(int i) {
            return new TemplateMusicInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TemplateMusicInfo createFromParcel(Parcel parcel) {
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
            return new TemplateMusicInfo(boolValueOf, parcel.readFloat());
        }
    };

    @SerializedName("is_using_template_music")
    public Boolean isUsingTemplateMusic;

    @SerializedName("origin_voice")
    public float originVoice;

    public final TemplateMusicInfo copy(Boolean bool, float f) {
        return new TemplateMusicInfo(bool, f);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateMusicInfo)) {
            return false;
        }
        TemplateMusicInfo templateMusicInfo = (TemplateMusicInfo) obj;
        return Intrinsics.areEqual(this.isUsingTemplateMusic, templateMusicInfo.isUsingTemplateMusic) && Float.compare(this.originVoice, templateMusicInfo.originVoice) == 0;
    }

    public int hashCode() {
        Boolean bool = this.isUsingTemplateMusic;
        return ((bool == null ? 0 : bool.hashCode()) * 31) + Float.floatToIntBits(this.originVoice);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateMusicInfo(isUsingTemplateMusic=");
        sb.append(this.isUsingTemplateMusic);
        sb.append(", originVoice=");
        sb.append(this.originVoice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isUsingTemplateMusic;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeFloat(this.originVoice);
    }

    public final float getOriginVoice() {
        return this.originVoice;
    }

    public final Boolean isUsingTemplateMusic() {
        return this.isUsingTemplateMusic;
    }

    public TemplateMusicInfo() {
        this(null, 0.0f);
    }

    public final void setOriginVoice(float f) {
        this.originVoice = f;
    }

    public final void setUsingTemplateMusic(Boolean bool) {
        this.isUsingTemplateMusic = bool;
    }

    public TemplateMusicInfo(Boolean bool, float f) {
        this.isUsingTemplateMusic = bool;
        this.originVoice = f;
    }
}
