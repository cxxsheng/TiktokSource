package com.ss.android.ugc.aweme.discover.commodity.api;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class AladdinStruct implements Serializable {

    @SerializedName("custom_max_height")
    public final Integer customMaxHeight;

    @SerializedName("dynamic_patch")
    public final DynamicPatch dynamicPatch;

    @SerializedName("is_auto_play")
    public final Boolean isAutoPlay;

    @SerializedName("is_native_report_show")
    public final boolean isNativeReportShow;

    @SerializedName("is_wrap_height")
    public final Boolean isWrapHeight;

    @SerializedName("log_info")
    public final Map<String, Object> logInfo;

    @SerializedName("need_play_finish")
    public final Boolean needPlayFinish;

    public final AladdinStruct copy(Map<String, ? extends Object> map, Integer num, DynamicPatch dynamicPatch, Boolean bool, Boolean bool2, Boolean bool3, boolean z) {
        return new AladdinStruct(map, num, dynamicPatch, bool, bool2, bool3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AladdinStruct)) {
            return false;
        }
        AladdinStruct aladdinStruct = (AladdinStruct) obj;
        return Intrinsics.areEqual(this.logInfo, aladdinStruct.logInfo) && Intrinsics.areEqual(this.customMaxHeight, aladdinStruct.customMaxHeight) && Intrinsics.areEqual(this.dynamicPatch, aladdinStruct.dynamicPatch) && Intrinsics.areEqual(this.isAutoPlay, aladdinStruct.isAutoPlay) && Intrinsics.areEqual(this.needPlayFinish, aladdinStruct.needPlayFinish) && Intrinsics.areEqual(this.isWrapHeight, aladdinStruct.isWrapHeight) && this.isNativeReportShow == aladdinStruct.isNativeReportShow;
    }

    public int hashCode() {
        Map<String, Object> map = this.logInfo;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Integer num = this.customMaxHeight;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        DynamicPatch dynamicPatch = this.dynamicPatch;
        int iHashCode3 = (iHashCode2 + (dynamicPatch == null ? 0 : dynamicPatch.hashCode())) * 31;
        Boolean bool = this.isAutoPlay;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.needPlayFinish;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isWrapHeight;
        return ((iHashCode5 + (bool3 != null ? bool3.hashCode() : 0)) * 31) + (this.isNativeReportShow ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AladdinStruct(logInfo=");
        sb.append(this.logInfo);
        sb.append(", customMaxHeight=");
        sb.append(this.customMaxHeight);
        sb.append(", dynamicPatch=");
        sb.append(this.dynamicPatch);
        sb.append(", isAutoPlay=");
        sb.append(this.isAutoPlay);
        sb.append(", needPlayFinish=");
        sb.append(this.needPlayFinish);
        sb.append(", isWrapHeight=");
        sb.append(this.isWrapHeight);
        sb.append(", isNativeReportShow=");
        sb.append(this.isNativeReportShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCustomMaxHeight() {
        return this.customMaxHeight;
    }

    public final DynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }

    public final Boolean getNeedPlayFinish() {
        return this.needPlayFinish;
    }

    public final Boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public final boolean isNativeReportShow() {
        return this.isNativeReportShow;
    }

    public final Boolean isWrapHeight() {
        return this.isWrapHeight;
    }

    public AladdinStruct() {
        this(null, 0, null, null, null, null, false);
    }

    public final KiwiStruct asKiwiStruct() {
        return new KiwiStruct(this.logInfo, this.customMaxHeight, this.dynamicPatch, this.isAutoPlay, this.needPlayFinish, this.isWrapHeight, this.isNativeReportShow, true);
    }

    public final Integer getLynxShowHeight() {
        Integer num = this.customMaxHeight;
        if (num != null) {
            return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return null;
    }

    public AladdinStruct(Map<String, ? extends Object> map, Integer num, DynamicPatch dynamicPatch, Boolean bool, Boolean bool2, Boolean bool3, boolean z) {
        this.logInfo = map;
        this.customMaxHeight = num;
        this.dynamicPatch = dynamicPatch;
        this.isAutoPlay = bool;
        this.needPlayFinish = bool2;
        this.isWrapHeight = bool3;
        this.isNativeReportShow = z;
    }
}
