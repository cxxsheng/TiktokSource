package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.clientai;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClientAiFeatureConfig {
    public final String businessKey;
    public final String businessName;
    public final String featureName;
    public final List<String> pathList;
    public final String sequenceName;

    public final ClientAiFeatureConfig copy(String businessName, String businessKey, String str, String str2, List<String> list) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        return new ClientAiFeatureConfig(businessName, businessKey, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientAiFeatureConfig)) {
            return false;
        }
        ClientAiFeatureConfig clientAiFeatureConfig = (ClientAiFeatureConfig) obj;
        return Intrinsics.areEqual(this.businessName, clientAiFeatureConfig.businessName) && Intrinsics.areEqual(this.businessKey, clientAiFeatureConfig.businessKey) && Intrinsics.areEqual(this.featureName, clientAiFeatureConfig.featureName) && Intrinsics.areEqual(this.sequenceName, clientAiFeatureConfig.sequenceName) && Intrinsics.areEqual(this.pathList, clientAiFeatureConfig.pathList);
    }

    public int hashCode() {
        int iHashCode = ((this.businessName.hashCode() * 31) + this.businessKey.hashCode()) * 31;
        String str = this.featureName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sequenceName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.pathList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientAiFeatureConfig(businessName=");
        sb.append(this.businessName);
        sb.append(", businessKey=");
        sb.append(this.businessKey);
        sb.append(", featureName=");
        sb.append(this.featureName);
        sb.append(", sequenceName=");
        sb.append(this.sequenceName);
        sb.append(", pathList=");
        sb.append(this.pathList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBusinessKey() {
        return this.businessKey;
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final List<String> getPathList() {
        return this.pathList;
    }

    public final String getSequenceName() {
        return this.sequenceName;
    }

    public ClientAiFeatureConfig() {
        this("", "", "", "", CollectionsKt__CollectionsKt.emptyList());
    }

    public ClientAiFeatureConfig(String businessName, String businessKey, String str, String str2, List<String> list) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        this.businessName = businessName;
        this.businessKey = businessKey;
        this.featureName = str;
        this.sequenceName = str2;
        this.pathList = list;
    }
}
