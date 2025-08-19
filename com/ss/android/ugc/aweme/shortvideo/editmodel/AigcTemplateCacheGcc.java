package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateCacheGcc;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcTemplateCacheGcc implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcTemplateCacheGcc> CREATOR = new Parcelable.Creator<AigcTemplateCacheGcc>() { // from class: X.0Ffx
        @Override // android.os.Parcelable.Creator
        public final AigcTemplateCacheGcc[] newArray(int i) {
            return new AigcTemplateCacheGcc[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcTemplateCacheGcc createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(AigcTemplateCacheGcc.class.getClassLoader()));
                }
            }
            return new AigcTemplateCacheGcc(string, arrayList);
        }
    };

    @SerializedName("cache_list")
    public final List<AigcItem> aigcCacheList;

    @SerializedName("template_id")
    public final String templateId;

    public final AigcTemplateCacheGcc copy(String str, List<AigcItem> list) {
        return new AigcTemplateCacheGcc(str, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcTemplateCacheGcc)) {
            return false;
        }
        AigcTemplateCacheGcc aigcTemplateCacheGcc = (AigcTemplateCacheGcc) obj;
        return Intrinsics.areEqual(this.templateId, aigcTemplateCacheGcc.templateId) && Intrinsics.areEqual(this.aigcCacheList, aigcTemplateCacheGcc.aigcCacheList);
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AigcItem> list = this.aigcCacheList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTemplateCacheGcc(templateId=");
        sb.append(this.templateId);
        sb.append(", aigcCacheList=");
        sb.append(this.aigcCacheList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.templateId);
        List<AigcItem> list = this.aigcCacheList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AigcItem> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final List<AigcItem> getAigcCacheList() {
        return this.aigcCacheList;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public AigcTemplateCacheGcc() {
        this(null, null);
    }

    public AigcTemplateCacheGcc(String str, List<AigcItem> list) {
        this.templateId = str;
        this.aigcCacheList = list;
    }
}
