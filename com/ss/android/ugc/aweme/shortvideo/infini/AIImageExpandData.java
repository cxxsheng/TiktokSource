package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C760430TlW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIImageExpandData implements Serializable {
    public static final C760430TlW Companion = new Object() { // from class: X.0TlW
    };

    @CCG(draftName = "ai_expand_path", owner = "huangmingfeng.ashen")
    public String imageExpandPath;

    @CCG(draftName = "meta_info", owner = "xiongcen")
    public volatile ArrayList<Pair<String, String>> metaInfo;

    @CCG(draftName = "recovery_data", owner = "pengzipei")
    public AIImageRecoveryData recoveryData;

    @CCG(draftName = "status", owner = "pengzipei")
    public int status;

    public final AIImageExpandData copy(int i, AIImageRecoveryData aIImageRecoveryData, ArrayList<Pair<String, String>> arrayList, String str) {
        return new AIImageExpandData(i, aIImageRecoveryData, arrayList, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIImageExpandData)) {
            return false;
        }
        AIImageExpandData aIImageExpandData = (AIImageExpandData) obj;
        return this.status == aIImageExpandData.status && Intrinsics.areEqual(this.recoveryData, aIImageExpandData.recoveryData) && Intrinsics.areEqual(this.metaInfo, aIImageExpandData.metaInfo) && Intrinsics.areEqual(this.imageExpandPath, aIImageExpandData.imageExpandPath);
    }

    public int hashCode() {
        int i = this.status * 31;
        AIImageRecoveryData aIImageRecoveryData = this.recoveryData;
        int iHashCode = (((i + (aIImageRecoveryData == null ? 0 : aIImageRecoveryData.hashCode())) * 31) + (this.metaInfo == null ? 0 : this.metaInfo.hashCode())) * 31;
        String str = this.imageExpandPath;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIImageExpandData(status=");
        sb.append(this.status);
        sb.append(", recoveryData=");
        sb.append(this.recoveryData);
        sb.append(", metaInfo=");
        sb.append(this.metaInfo);
        sb.append(", imageExpandPath=");
        sb.append(this.imageExpandPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getImageExpandPath() {
        return this.imageExpandPath;
    }

    public final ArrayList<Pair<String, String>> getMetaInfo() {
        return this.metaInfo;
    }

    public final AIImageRecoveryData getRecoveryData() {
        return this.recoveryData;
    }

    public final int getStatus() {
        return this.status;
    }

    public AIImageExpandData() {
        this(0, null, null, null);
    }

    public final void setImageExpandPath(String str) {
        this.imageExpandPath = str;
    }

    public final void setMetaInfo(ArrayList<Pair<String, String>> arrayList) {
        this.metaInfo = arrayList;
    }

    public final void setRecoveryData(AIImageRecoveryData aIImageRecoveryData) {
        this.recoveryData = aIImageRecoveryData;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public AIImageExpandData(int i, AIImageRecoveryData aIImageRecoveryData, ArrayList<Pair<String, String>> arrayList, String str) {
        this.status = i;
        this.recoveryData = aIImageRecoveryData;
        this.metaInfo = arrayList;
        this.imageExpandPath = str;
    }
}
