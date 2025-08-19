package com.bytedance.pitaya.api.feature.store;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PTYFeatureQuery implements ReflectionCall {
    public final String extParams;
    public final String featureName;
    public final int n;
    public final int queryType;
    public final String returnFeatureName;
    public final int returnType;
    public final String subFeatureName;

    public final PTYFeatureQuery copy(String returnFeatureName, String featureName, String str, int i, int i2, int i3, String str2) {
        Intrinsics.checkNotNullParameter(returnFeatureName, "returnFeatureName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return new PTYFeatureQuery(returnFeatureName, featureName, str, i, i2, i3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYFeatureQuery)) {
            return false;
        }
        PTYFeatureQuery pTYFeatureQuery = (PTYFeatureQuery) obj;
        return Intrinsics.areEqual(this.returnFeatureName, pTYFeatureQuery.returnFeatureName) && Intrinsics.areEqual(this.featureName, pTYFeatureQuery.featureName) && Intrinsics.areEqual(this.subFeatureName, pTYFeatureQuery.subFeatureName) && this.n == pTYFeatureQuery.n && this.queryType == pTYFeatureQuery.queryType && this.returnType == pTYFeatureQuery.returnType && Intrinsics.areEqual(this.extParams, pTYFeatureQuery.extParams);
    }

    public int hashCode() {
        int iHashCode = ((this.returnFeatureName.hashCode() * 31) + this.featureName.hashCode()) * 31;
        String str = this.subFeatureName;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.n) * 31) + this.queryType) * 31) + this.returnType) * 31;
        String str2 = this.extParams;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYFeatureQuery(returnFeatureName=");
        sb.append(this.returnFeatureName);
        sb.append(", featureName=");
        sb.append(this.featureName);
        sb.append(", subFeatureName=");
        sb.append(this.subFeatureName);
        sb.append(", n=");
        sb.append(this.n);
        sb.append(", queryType=");
        sb.append(this.queryType);
        sb.append(", returnType=");
        sb.append(this.returnType);
        sb.append(", extParams=");
        sb.append(this.extParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtParams() {
        return this.extParams;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final int getN() {
        return this.n;
    }

    public final int getQueryType() {
        return this.queryType;
    }

    public final String getReturnFeatureName() {
        return this.returnFeatureName;
    }

    public final int getReturnType() {
        return this.returnType;
    }

    public final String getSubFeatureName() {
        return this.subFeatureName;
    }

    public PTYFeatureQuery(String returnFeatureName, String featureName, String str, int i, int i2, int i3, String str2) {
        Intrinsics.checkNotNullParameter(returnFeatureName, "returnFeatureName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        this.returnFeatureName = returnFeatureName;
        this.featureName = featureName;
        this.subFeatureName = str;
        this.n = i;
        this.queryType = i2;
        this.returnType = i3;
        this.extParams = str2;
    }
}
