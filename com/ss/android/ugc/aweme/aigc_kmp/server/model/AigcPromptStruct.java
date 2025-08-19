package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcPromptStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcPromptStruct> CREATOR = new Parcelable.Creator<AigcPromptStruct>() { // from class: X.0GLz
        @Override // android.os.Parcelable.Creator
        public final AigcPromptStruct[] newArray(int i) {
            return new AigcPromptStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcPromptStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcPromptStruct(parcel.readString(), parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("full_word")
    public final String fullWord;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String text;

    @SerializedName("type")
    public final int type;

    public final AigcPromptStruct copy(String str, int i, String str2) {
        return new AigcPromptStruct(str, i, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcPromptStruct)) {
            return false;
        }
        AigcPromptStruct aigcPromptStruct = (AigcPromptStruct) obj;
        return Intrinsics.areEqual(this.text, aigcPromptStruct.text) && this.type == aigcPromptStruct.type && Intrinsics.areEqual(this.fullWord, aigcPromptStruct.fullWord);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31;
        String str2 = this.fullWord;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcPromptStruct(text=");
        sb.append(this.text);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", fullWord=");
        sb.append(this.fullWord);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeInt(this.type);
        dest.writeString(this.fullWord);
    }

    public final String getContent() {
        return this.text;
    }

    /* renamed from: getContentImpl, reason: collision with other method in class */
    public final String m808getContentImpl() {
        return this.text;
    }

    public final String getFullWord() {
        return this.fullWord;
    }

    public final String getFullWordImpl() {
        return this.fullWord;
    }

    public final int getContentImpl() {
        return this.type;
    }

    public final Integer getType() {
        return Integer.valueOf(this.type);
    }

    public final boolean isExpandable() {
        String str = this.fullWord;
        if (str == null || str.length() == 0 || Intrinsics.areEqual(this.text, this.fullWord)) {
            return false;
        }
        return true;
    }

    public AigcPromptStruct(String str, int i, String str2) {
        this.text = str;
        this.type = i;
        this.fullWord = str2;
    }
}
