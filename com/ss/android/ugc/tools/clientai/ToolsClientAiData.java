package com.ss.android.ugc.tools.clientai;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.clientai.ClientAiPredictResult;
import com.ss.android.ugc.tools.clientai.ToolsClientAiData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ToolsClientAiData implements Parcelable {
    public static final Parcelable.Creator<ToolsClientAiData> CREATOR = new Parcelable.Creator<ToolsClientAiData>() { // from class: X.0SfJ
        @Override // android.os.Parcelable.Creator
        public final ToolsClientAiData[] newArray(int i) {
            return new ToolsClientAiData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ToolsClientAiData createFromParcel(Parcel parcel) {
            ClientAiPredictResult clientAiPredictResultCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ClientAiPredictResult clientAiPredictResultCreateFromParcel2 = null;
            if (parcel.readInt() == 0) {
                clientAiPredictResultCreateFromParcel = null;
            } else {
                clientAiPredictResultCreateFromParcel = ClientAiPredictResult.CREATOR.createFromParcel(parcel);
            }
            ClientAiPredictResult clientAiPredictResult = clientAiPredictResultCreateFromParcel;
            if (parcel.readInt() != 0) {
                clientAiPredictResultCreateFromParcel2 = ClientAiPredictResult.CREATOR.createFromParcel(parcel);
            }
            return new ToolsClientAiData(clientAiPredictResult, clientAiPredictResultCreateFromParcel2);
        }
    };
    public ClientAiPredictResult a;
    public ClientAiPredictResult b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolsClientAiData)) {
            return false;
        }
        ToolsClientAiData toolsClientAiData = (ToolsClientAiData) obj;
        return Intrinsics.areEqual(this.a, toolsClientAiData.a) && Intrinsics.areEqual(this.b, toolsClientAiData.b);
    }

    public final int hashCode() {
        ClientAiPredictResult clientAiPredictResult = this.a;
        int iHashCode = (clientAiPredictResult == null ? 0 : clientAiPredictResult.hashCode()) * 31;
        ClientAiPredictResult clientAiPredictResult2 = this.b;
        return iHashCode + (clientAiPredictResult2 != null ? clientAiPredictResult2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolsClientAiData(textPredictResult=");
        sb.append(this.a);
        sb.append(", editMusicPredictResult=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ClientAiPredictResult clientAiPredictResult = this.a;
        if (clientAiPredictResult == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            clientAiPredictResult.writeToParcel(dest, i);
        }
        ClientAiPredictResult clientAiPredictResult2 = this.b;
        if (clientAiPredictResult2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            clientAiPredictResult2.writeToParcel(dest, i);
        }
    }

    public ToolsClientAiData() {
        this(null, null);
    }

    public ToolsClientAiData(ClientAiPredictResult clientAiPredictResult, ClientAiPredictResult clientAiPredictResult2) {
        this.a = clientAiPredictResult;
        this.b = clientAiPredictResult2;
    }
}
