package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeatureStruct implements Serializable {

    @SerializedName("feature")
    public final String feature;

    @SerializedName("picPath")
    public final String picPath;

    public final FeatureStruct copy(String str, String str2) {
        return new FeatureStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureStruct)) {
            return false;
        }
        FeatureStruct featureStruct = (FeatureStruct) obj;
        return Intrinsics.areEqual(this.feature, featureStruct.feature) && Intrinsics.areEqual(this.picPath, featureStruct.picPath);
    }

    public int hashCode() {
        String str = this.feature;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.picPath;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureStruct(feature=");
        sb.append(this.feature);
        sb.append(", picPath=");
        sb.append(this.picPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeature() {
        return this.feature;
    }

    public final String getPicPath() {
        return this.picPath;
    }

    public FeatureStruct() {
        this("", "");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final SenseEnum convertToSenseType() {
        String str = this.feature;
        if (str != null) {
            switch (str.hashCode()) {
                case -1365463638:
                    if (str.equals("eyebrows")) {
                        return SenseEnum.SenseEyebrow;
                    }
                    break;
                case 3128418:
                    if (str.equals("eyes")) {
                        return SenseEnum.SenseEye;
                    }
                    break;
                case 3135069:
                    if (str.equals("face")) {
                        return SenseEnum.SenseFaceFeature;
                    }
                    break;
                case 3387347:
                    if (str.equals("nose")) {
                        return SenseEnum.SenseNose;
                    }
                    break;
                case 104086727:
                    if (str.equals("mouth")) {
                        return SenseEnum.SenseMouth;
                    }
                    break;
            }
        }
        return SenseEnum.Unknown;
    }

    public FeatureStruct(String str, String str2) {
        this.feature = str;
        this.picPath = str2;
    }
}
