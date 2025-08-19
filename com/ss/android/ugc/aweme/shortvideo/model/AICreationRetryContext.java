package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationRetryContext implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationRetryContext> CREATOR = new Creator();

    @SerializedName("aigc_create_way")
    public String aigcCreateWay;

    @SerializedName("creation_id")
    public final String creationId;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("failed_task_id")
    public final String failedTaskId;

    @SerializedName("keywords")
    public List<String> keyWords;

    @SerializedName("need_generate_sticker")
    public boolean needGenerateSticker;

    @SerializedName("publish_model_id")
    public String publishModelId;

    @SerializedName("ref_image_res")
    public List<AigcRefImageResource> refImageResources;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.failedTaskId);
        dest.writeString(this.creationId);
        dest.writeString(this.publishModelId);
        dest.writeStringList(this.keyWords);
        List<AigcRefImageResource> list = this.refImageResources;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AigcRefImageResource> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.effectId);
        dest.writeInt(this.needGenerateSticker ? 1 : 0);
        dest.writeString(this.aigcCreateWay);
    }

    public final String getAigcCreateWay() {
        return this.aigcCreateWay;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getFailedTaskId() {
        return this.failedTaskId;
    }

    public final List<String> getKeyWords() {
        return this.keyWords;
    }

    public final boolean getNeedGenerateSticker() {
        return this.needGenerateSticker;
    }

    public final String getPublishModelId() {
        return this.publishModelId;
    }

    public final List<AigcRefImageResource> getRefImageResources() {
        return this.refImageResources;
    }

    public static final class Creator implements Parcelable.Creator<AICreationRetryContext> {
        @Override // android.os.Parcelable.Creator
        public final AICreationRetryContext[] newArray(int i) {
            return new AICreationRetryContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationRetryContext createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(AICreationRetryContext.class.getClassLoader()));
                }
            }
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AICreationRetryContext(string, string2, string3, arrayListCreateStringArrayList, arrayList, string4, z, parcel.readString());
        }
    }

    public final void setAigcCreateWay(String str) {
        this.aigcCreateWay = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setNeedGenerateSticker(boolean z) {
        this.needGenerateSticker = z;
    }

    public final void setPublishModelId(String str) {
        this.publishModelId = str;
    }

    public final void setRefImageResources(List<AigcRefImageResource> list) {
        this.refImageResources = list;
    }

    public final void setKeyWords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.keyWords = list;
    }

    public AICreationRetryContext(String str, String str2, String str3, List<String> keyWords, List<AigcRefImageResource> list, String str4, boolean z, String str5) {
        Intrinsics.checkNotNullParameter(keyWords, "keyWords");
        this.failedTaskId = str;
        this.creationId = str2;
        this.publishModelId = str3;
        this.keyWords = keyWords;
        this.refImageResources = list;
        this.effectId = str4;
        this.needGenerateSticker = z;
        this.aigcCreateWay = str5;
    }
}
