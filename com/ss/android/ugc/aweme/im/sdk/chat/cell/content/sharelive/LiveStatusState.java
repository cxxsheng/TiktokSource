package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveStatusState extends C05I4 {
    public final Boolean gonePaidLabel;
    public final LiveStatus liveStatus;
    public final String normalLiveText;
    public final String paidLiveText;

    public final LiveStatusState copy(LiveStatus liveStatus, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(liveStatus, "liveStatus");
        return new LiveStatusState(liveStatus, str, str2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveStatusState)) {
            return false;
        }
        LiveStatusState liveStatusState = (LiveStatusState) obj;
        return this.liveStatus == liveStatusState.liveStatus && Intrinsics.areEqual(this.normalLiveText, liveStatusState.normalLiveText) && Intrinsics.areEqual(this.paidLiveText, liveStatusState.paidLiveText) && Intrinsics.areEqual(this.gonePaidLabel, liveStatusState.gonePaidLabel);
    }

    public int hashCode() {
        int iHashCode = this.liveStatus.hashCode() * 31;
        String str = this.normalLiveText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.paidLiveText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.gonePaidLabel;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStatusState(liveStatus=");
        sb.append(this.liveStatus);
        sb.append(", normalLiveText=");
        sb.append(this.normalLiveText);
        sb.append(", paidLiveText=");
        sb.append(this.paidLiveText);
        sb.append(", gonePaidLabel=");
        sb.append(this.gonePaidLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getGonePaidLabel() {
        return this.gonePaidLabel;
    }

    public final LiveStatus getLiveStatus() {
        return this.liveStatus;
    }

    public final String getNormalLiveText() {
        return this.normalLiveText;
    }

    public final String getPaidLiveText() {
        return this.paidLiveText;
    }

    public LiveStatusState() {
        this(LiveStatus.NORMAL_UN_LIVE, "", "", null);
    }

    public LiveStatusState(LiveStatus liveStatus, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(liveStatus, "liveStatus");
        this.liveStatus = liveStatus;
        this.normalLiveText = str;
        this.paidLiveText = str2;
        this.gonePaidLabel = bool;
    }
}
