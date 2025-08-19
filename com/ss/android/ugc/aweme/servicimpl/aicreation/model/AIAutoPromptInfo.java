package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIAutoPromptInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIAutoPromptInfo> CREATOR = new Parcelable.Creator<AIAutoPromptInfo>() { // from class: X.0Fgx
        @Override // android.os.Parcelable.Creator
        public final AIAutoPromptInfo[] newArray(int i) {
            return new AIAutoPromptInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIAutoPromptInfo createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(AIAutoPromptInfo.class.getClassLoader()));
                }
            }
            return new AIAutoPromptInfo(string, arrayList, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String aiAutoExtra;

    @SerializedName("intent_workflow")
    public final String intentWorkflow;

    @SerializedName("post_process_id_list")
    public final List<UGCFusionPostProcessResource> postProcessIdList;

    @SerializedName("prompt")
    public final String prompt;

    public final AIAutoPromptInfo copy(String str, List<UGCFusionPostProcessResource> list, String str2, String str3) {
        return new AIAutoPromptInfo(str, list, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIAutoPromptInfo)) {
            return false;
        }
        AIAutoPromptInfo aIAutoPromptInfo = (AIAutoPromptInfo) obj;
        return Intrinsics.areEqual(this.intentWorkflow, aIAutoPromptInfo.intentWorkflow) && Intrinsics.areEqual(this.postProcessIdList, aIAutoPromptInfo.postProcessIdList) && Intrinsics.areEqual(this.aiAutoExtra, aIAutoPromptInfo.aiAutoExtra) && Intrinsics.areEqual(this.prompt, aIAutoPromptInfo.prompt);
    }

    public int hashCode() {
        String str = this.intentWorkflow;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<UGCFusionPostProcessResource> list = this.postProcessIdList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.aiAutoExtra;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.prompt;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIAutoPromptInfo(intentWorkflow=");
        sb.append(this.intentWorkflow);
        sb.append(", postProcessIdList=");
        sb.append(this.postProcessIdList);
        sb.append(", aiAutoExtra=");
        sb.append(this.aiAutoExtra);
        sb.append(", prompt=");
        sb.append(this.prompt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.intentWorkflow);
        List<UGCFusionPostProcessResource> list = this.postProcessIdList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<UGCFusionPostProcessResource> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.aiAutoExtra);
        dest.writeString(this.prompt);
    }

    public final String getAiAutoExtra() {
        return this.aiAutoExtra;
    }

    public final String getIntentWorkflow() {
        return this.intentWorkflow;
    }

    public final List<UGCFusionPostProcessResource> getPostProcessIdList() {
        return this.postProcessIdList;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public AIAutoPromptInfo() {
        this("", CollectionsKt__CollectionsKt.emptyList(), "", "");
    }

    public AIAutoPromptInfo(String str, List<UGCFusionPostProcessResource> list, String str2, String str3) {
        this.intentWorkflow = str;
        this.postProcessIdList = list;
        this.aiAutoExtra = str2;
        this.prompt = str3;
    }
}
