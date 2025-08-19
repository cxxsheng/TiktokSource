package com.ss.android.ugc.aweme.services.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creation.PoiInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PublishComposerBizData {
    public final String enterFrom;
    public final String enterMethod;
    public final Map<String, String> passThrough;
    public final PoiInfo poiInfo;
    public final String schema;
    public final String shootWay;

    public final PublishComposerBizData copy(Map<String, String> map, PoiInfo poiInfo, String str, String str2, String str3, String str4) {
        return new PublishComposerBizData(map, poiInfo, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishComposerBizData)) {
            return false;
        }
        PublishComposerBizData publishComposerBizData = (PublishComposerBizData) obj;
        return Intrinsics.areEqual(this.passThrough, publishComposerBizData.passThrough) && Intrinsics.areEqual(this.poiInfo, publishComposerBizData.poiInfo) && Intrinsics.areEqual(this.shootWay, publishComposerBizData.shootWay) && Intrinsics.areEqual(this.enterFrom, publishComposerBizData.enterFrom) && Intrinsics.areEqual(this.enterMethod, publishComposerBizData.enterMethod) && Intrinsics.areEqual(this.schema, publishComposerBizData.schema);
    }

    public int hashCode() {
        Map<String, String> map = this.passThrough;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        PoiInfo poiInfo = this.poiInfo;
        int iHashCode2 = (iHashCode + (poiInfo == null ? 0 : poiInfo.hashCode())) * 31;
        String str = this.shootWay;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterFrom;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterMethod;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishComposerBizData(passThrough=");
        sb.append(this.passThrough);
        sb.append(", poiInfo=");
        sb.append(this.poiInfo);
        sb.append(", shootWay=");
        sb.append(this.shootWay);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Map<String, String> getPassThrough() {
        return this.passThrough;
    }

    public final PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public PublishComposerBizData(Map<String, String> map, PoiInfo poiInfo, String str, String str2, String str3, String str4) {
        this.passThrough = map;
        this.poiInfo = poiInfo;
        this.shootWay = str;
        this.enterFrom = str2;
        this.enterMethod = str3;
        this.schema = str4;
    }
}
