package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LoraUgcPrompt implements Parcelable, Serializable {
    public static final Parcelable.Creator<LoraUgcPrompt> CREATOR = new Parcelable.Creator<LoraUgcPrompt>() { // from class: X.0GLy
        @Override // android.os.Parcelable.Creator
        public final LoraUgcPrompt[] newArray(int i) {
            return new LoraUgcPrompt[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LoraUgcPrompt createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AigcPromptStruct.CREATOR.createFromParcel(parcel));
                }
            }
            return new LoraUgcPrompt(arrayList, parcel.readString());
        }
    };

    @SerializedName("negative_text")
    public final String negativePrompts;

    @SerializedName("ugc_text")
    public final List<AigcPromptStruct> prompts;

    public final LoraUgcPrompt copy(List<AigcPromptStruct> list, String str) {
        return new LoraUgcPrompt(list, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoraUgcPrompt)) {
            return false;
        }
        LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) obj;
        return Intrinsics.areEqual(this.prompts, loraUgcPrompt.prompts) && Intrinsics.areEqual(this.negativePrompts, loraUgcPrompt.negativePrompts);
    }

    public int hashCode() {
        List<AigcPromptStruct> list = this.prompts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.negativePrompts;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraUgcPrompt(prompts=");
        sb.append(this.prompts);
        sb.append(", negativePrompts=");
        sb.append(this.negativePrompts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<AigcPromptStruct> list = this.prompts;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AigcPromptStruct> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeString(this.negativePrompts);
    }

    public final String getNegativeText() {
        return this.negativePrompts;
    }

    public final String getNegativeTextImpl() {
        return this.negativePrompts;
    }

    public final List<AigcPromptStruct> getUgcText() {
        return this.prompts;
    }

    public final List<AigcPromptStruct> getUgcTextImpl() {
        return this.prompts;
    }

    public LoraUgcPrompt() {
        this(null, null);
    }

    public LoraUgcPrompt(List<AigcPromptStruct> list, String str) {
        this.prompts = list;
        this.negativePrompts = str;
    }
}
