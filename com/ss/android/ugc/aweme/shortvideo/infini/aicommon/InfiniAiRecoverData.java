package com.ss.android.ugc.aweme.shortvideo.infini.aicommon;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiRecoverData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "3220版本添加，3240版本废弃，不删除是担心草稿恢复字段名复用但类型不一致出问题，顺便还需要处理草稿恢复的数据")
/* loaded from: classes11.dex */
public final class InfiniAiRecoverData implements Parcelable, Serializable {

    @CCG(draftName = "recover_data", owner = "cuibohan.1")
    public AIImageRecoveryData recoveryData;

    @CCG(draftName = "ai_recover_type", owner = "cuibohan.1")
    public int type;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<InfiniAiRecoverData> CREATOR = new Parcelable.Creator<InfiniAiRecoverData>() { // from class: X.0Tli
        @Override // android.os.Parcelable.Creator
        public final InfiniAiRecoverData[] newArray(int i) {
            return new InfiniAiRecoverData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAiRecoverData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniAiRecoverData(parcel.readInt(), (AIImageRecoveryData) parcel.readSerializable());
        }
    };

    public static final class Companion {
    }

    @Deprecated(message = "3220版本添加，3240版本废弃，不删除是担心草稿恢复字段名复用但类型不一致出问题，顺便还需要处理草稿恢复的数据")
    public static /* synthetic */ void getRecoveryData$annotations() {
    }

    @Deprecated(message = "3220版本添加，3240版本废弃，不删除是担心草稿恢复字段名复用但类型不一致出问题，顺便还需要处理草稿恢复的数据")
    public static /* synthetic */ void getType$annotations() {
    }

    public final InfiniAiRecoverData copy(int i, AIImageRecoveryData aIImageRecoveryData) {
        return new InfiniAiRecoverData(i, aIImageRecoveryData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAiRecoverData)) {
            return false;
        }
        InfiniAiRecoverData infiniAiRecoverData = (InfiniAiRecoverData) obj;
        return this.type == infiniAiRecoverData.type && Intrinsics.areEqual(this.recoveryData, infiniAiRecoverData.recoveryData);
    }

    public int hashCode() {
        int i = this.type * 31;
        AIImageRecoveryData aIImageRecoveryData = this.recoveryData;
        return i + (aIImageRecoveryData == null ? 0 : aIImageRecoveryData.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAiRecoverData(type=");
        sb.append(this.type);
        sb.append(", recoveryData=");
        sb.append(this.recoveryData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.type);
        dest.writeSerializable(this.recoveryData);
    }

    public final AIImageRecoveryData getRecoveryData() {
        return this.recoveryData;
    }

    public final int getType() {
        return this.type;
    }

    public InfiniAiRecoverData() {
        this(1, null);
    }

    public final void setRecoveryData(AIImageRecoveryData aIImageRecoveryData) {
        this.recoveryData = aIImageRecoveryData;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public InfiniAiRecoverData(int i, AIImageRecoveryData aIImageRecoveryData) {
        this.type = i;
        this.recoveryData = aIImageRecoveryData;
    }
}
