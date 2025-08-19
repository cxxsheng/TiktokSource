package com.ss.android.ugc.aweme.shortvideo.infini.aicommon;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAiCommonData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAiCommonData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniAiCommonData> CREATOR = new Parcelable.Creator<InfiniAiCommonData>() { // from class: X.0Tlc
        @Override // android.os.Parcelable.Creator
        public final InfiniAiCommonData[] newArray(int i) {
            return new InfiniAiCommonData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAiCommonData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniAiCommonData((LinkedList) parcel.readSerializable(), (LinkedList) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readFloat());
        }
    };

    @CCG(draftName = "conflict_stack", owner = "xiongcen")
    public final LinkedList<InfiniAIEditConflictData> conflictStack;

    @CCG(draftName = "crop_main_track_path", owner = "niudongkai")
    public String cropMainTrackPath;

    @CCG(draftName = "crop_target_scale", owner = "oujunli")
    public float cropScale;

    @CCG(draftName = "crop_target_path", owner = "niudongkai")
    public String cropTargetPath;

    @CCG(draftName = "recoverDataStack", owner = "cuibohan.1")
    public LinkedList<InfiniAiRecoverData> recoverDataStack;

    @Deprecated(message = "3220版本添加，3240版本废弃，由各个业务自己保存需要恢复的数据，不删除是担心草稿恢复字段名复用但类型不一致出问题，顺便还需要处理草稿恢复的数据")
    public static /* synthetic */ void getRecoverDataStack$annotations() {
    }

    public final InfiniAiCommonData copy(LinkedList<InfiniAiRecoverData> recoverDataStack, LinkedList<InfiniAIEditConflictData> conflictStack, String str, String str2, float f) {
        Intrinsics.checkNotNullParameter(recoverDataStack, "recoverDataStack");
        Intrinsics.checkNotNullParameter(conflictStack, "conflictStack");
        return new InfiniAiCommonData(recoverDataStack, conflictStack, str, str2, f);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAiCommonData)) {
            return false;
        }
        InfiniAiCommonData infiniAiCommonData = (InfiniAiCommonData) obj;
        return Intrinsics.areEqual(this.recoverDataStack, infiniAiCommonData.recoverDataStack) && Intrinsics.areEqual(this.conflictStack, infiniAiCommonData.conflictStack) && Intrinsics.areEqual(this.cropMainTrackPath, infiniAiCommonData.cropMainTrackPath) && Intrinsics.areEqual(this.cropTargetPath, infiniAiCommonData.cropTargetPath) && Float.compare(this.cropScale, infiniAiCommonData.cropScale) == 0;
    }

    public int hashCode() {
        int iHashCode = ((this.recoverDataStack.hashCode() * 31) + this.conflictStack.hashCode()) * 31;
        String str = this.cropMainTrackPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cropTargetPath;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.cropScale);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAiCommonData(recoverDataStack=");
        sb.append(this.recoverDataStack);
        sb.append(", conflictStack=");
        sb.append(this.conflictStack);
        sb.append(", cropMainTrackPath=");
        sb.append(this.cropMainTrackPath);
        sb.append(", cropTargetPath=");
        sb.append(this.cropTargetPath);
        sb.append(", cropScale=");
        sb.append(this.cropScale);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.recoverDataStack);
        dest.writeSerializable(this.conflictStack);
        dest.writeString(this.cropMainTrackPath);
        dest.writeString(this.cropTargetPath);
        dest.writeFloat(this.cropScale);
    }

    public final LinkedList<InfiniAIEditConflictData> getConflictStack() {
        return this.conflictStack;
    }

    public final String getCropMainTrackPath() {
        return this.cropMainTrackPath;
    }

    public final float getCropScale() {
        return this.cropScale;
    }

    public final String getCropTargetPath() {
        return this.cropTargetPath;
    }

    public final LinkedList<InfiniAiRecoverData> getRecoverDataStack() {
        return this.recoverDataStack;
    }

    public InfiniAiCommonData() {
        this(new LinkedList(), new LinkedList(), "", "", 0.0f);
    }

    public final void setCropMainTrackPath(String str) {
        this.cropMainTrackPath = str;
    }

    public final void setCropScale(float f) {
        this.cropScale = f;
    }

    public final void setCropTargetPath(String str) {
        this.cropTargetPath = str;
    }

    public final void setRecoverDataStack(LinkedList<InfiniAiRecoverData> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        this.recoverDataStack = linkedList;
    }

    @Deprecated(message = "3220版本添加，3240版本废弃", replaceWith = @ReplaceWith(expression = "InfiniAIEditConflictApi", imports = {}))
    public final boolean hasAiEffect(int i) {
        if (getRecoverData(i) != null) {
            return true;
        }
        return false;
    }

    @Deprecated(message = "3220版本添加，3240版本废弃", replaceWith = @ReplaceWith(expression = "InfiniAIEditConflictApi", imports = {}))
    public final InfiniAiRecoverData getRecoverData(int i) {
        InfiniAiRecoverData next;
        Iterator<InfiniAiRecoverData> it = this.recoverDataStack.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getType() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Deprecated(message = "3220版本添加，3240版本废弃", replaceWith = @ReplaceWith(expression = "InfiniAIEditConflictApi", imports = {}))
    public final boolean canRecover(int i) {
        InfiniAiRecoverData infiniAiRecoverData = (InfiniAiRecoverData) CollectionsKt___CollectionsKt.lastOrNull((List) this.recoverDataStack);
        boolean z = true;
        if (infiniAiRecoverData == null || infiniAiRecoverData.getType() != i || infiniAiRecoverData.getRecoveryData() == null) {
            z = false;
        }
        ToolsLogBusiness.AIEditing aIEditing = ToolsLogBusiness.AIEditing.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canRecover:");
        sb.append(z);
        sb.append("! lastRecoveryData: ");
        sb.append(infiniAiRecoverData);
        ToolsLogUtil.e(aIEditing, StringBuilderCache.release(sb));
        return z;
    }

    public InfiniAiCommonData(LinkedList<InfiniAiRecoverData> recoverDataStack, LinkedList<InfiniAIEditConflictData> conflictStack, String str, String str2, float f) {
        Intrinsics.checkNotNullParameter(recoverDataStack, "recoverDataStack");
        Intrinsics.checkNotNullParameter(conflictStack, "conflictStack");
        this.recoverDataStack = recoverDataStack;
        this.conflictStack = conflictStack;
        this.cropMainTrackPath = str;
        this.cropTargetPath = str2;
        this.cropScale = f;
    }
}
