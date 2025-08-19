package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraCustomBusinessReEnterOriginalParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationLoraCustomBusinessReEnterOriginalParams> CREATOR = new Parcelable.Creator<AICreationLoraCustomBusinessReEnterOriginalParams>() { // from class: X.0GJ2
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraCustomBusinessReEnterOriginalParams[] newArray(int i) {
            return new AICreationLoraCustomBusinessReEnterOriginalParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraCustomBusinessReEnterOriginalParams createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LoraUgcPrompt loraUgcPrompt = (LoraUgcPrompt) parcel.readParcelable(AICreationLoraCustomBusinessReEnterOriginalParams.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AigcRefImageResource.CREATOR.createFromParcel(parcel));
                }
            }
            return new AICreationLoraCustomBusinessReEnterOriginalParams(loraUgcPrompt, arrayList);
        }
    };

    @SerializedName("original_keywords")
    public final LoraUgcPrompt originalKeywords;

    @SerializedName("original_ref_image")
    public final List<AigcRefImageResource> originalRefImage;

    public final AICreationLoraCustomBusinessReEnterOriginalParams copy(LoraUgcPrompt loraUgcPrompt, List<AigcRefImageResource> list) {
        return new AICreationLoraCustomBusinessReEnterOriginalParams(loraUgcPrompt, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraCustomBusinessReEnterOriginalParams)) {
            return false;
        }
        AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams = (AICreationLoraCustomBusinessReEnterOriginalParams) obj;
        return Intrinsics.areEqual(this.originalKeywords, aICreationLoraCustomBusinessReEnterOriginalParams.originalKeywords) && Intrinsics.areEqual(this.originalRefImage, aICreationLoraCustomBusinessReEnterOriginalParams.originalRefImage);
    }

    public int hashCode() {
        LoraUgcPrompt loraUgcPrompt = this.originalKeywords;
        int iHashCode = (loraUgcPrompt == null ? 0 : loraUgcPrompt.hashCode()) * 31;
        List<AigcRefImageResource> list = this.originalRefImage;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraCustomBusinessReEnterOriginalParams(originalKeywords=");
        sb.append(this.originalKeywords);
        sb.append(", originalRefImage=");
        sb.append(this.originalRefImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.originalKeywords, i);
        List<AigcRefImageResource> list = this.originalRefImage;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AigcRefImageResource> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final LoraUgcPrompt getOriginalKeywords() {
        return this.originalKeywords;
    }

    public final List<AigcRefImageResource> getOriginalRefImage() {
        return this.originalRefImage;
    }

    public AICreationLoraCustomBusinessReEnterOriginalParams() {
        this(null, null);
    }

    public AICreationLoraCustomBusinessReEnterOriginalParams(LoraUgcPrompt loraUgcPrompt, List<AigcRefImageResource> list) {
        this.originalKeywords = loraUgcPrompt;
        this.originalRefImage = list;
    }
}
