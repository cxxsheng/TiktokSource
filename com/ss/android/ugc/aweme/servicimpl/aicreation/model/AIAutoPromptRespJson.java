package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptInfo;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptRespJson;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIAutoPromptRespJson implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIAutoPromptRespJson> CREATOR = new Parcelable.Creator<AIAutoPromptRespJson>() { // from class: X.0Fgy
        @Override // android.os.Parcelable.Creator
        public final AIAutoPromptRespJson[] newArray(int i) {
            return new AIAutoPromptRespJson[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIAutoPromptRespJson createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AIAutoPromptInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new AIAutoPromptRespJson(arrayList);
        }
    };

    @SerializedName("ai_auto_prompt_info_list")
    public final List<AIAutoPromptInfo> aiAutoPromptInfoList;

    public final AIAutoPromptRespJson copy(List<AIAutoPromptInfo> list) {
        return new AIAutoPromptRespJson(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AIAutoPromptRespJson) && Intrinsics.areEqual(this.aiAutoPromptInfoList, ((AIAutoPromptRespJson) obj).aiAutoPromptInfoList);
    }

    public int hashCode() {
        List<AIAutoPromptInfo> list = this.aiAutoPromptInfoList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIAutoPromptRespJson(aiAutoPromptInfoList=");
        sb.append(this.aiAutoPromptInfoList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<AIAutoPromptInfo> list = this.aiAutoPromptInfoList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<AIAutoPromptInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
    }

    public final List<AIAutoPromptInfo> getAiAutoPromptInfoList() {
        return this.aiAutoPromptInfoList;
    }

    public AIAutoPromptRespJson() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public AIAutoPromptRespJson(List<AIAutoPromptInfo> list) {
        this.aiAutoPromptInfoList = list;
    }
}
