package com.bytedance.aweme.smart_client_api;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SmartClientPackageExtraParam {
    public final String extString;
    public final float[] inputParams;
    public final List<SmartClientPackageBuffer> packageBufferList;

    public final SmartClientPackageExtraParam copy(String extString, List<SmartClientPackageBuffer> list, float[] fArr) {
        Intrinsics.checkNotNullParameter(extString, "extString");
        return new SmartClientPackageExtraParam(extString, list, fArr);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartClientPackageExtraParam(extString=");
        sb.append(this.extString);
        sb.append(", packageBufferList=");
        sb.append(this.packageBufferList);
        sb.append(", inputParams=");
        sb.append(Arrays.toString(this.inputParams));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtString() {
        return this.extString;
    }

    public final float[] getInputParams() {
        return this.inputParams;
    }

    public final List<SmartClientPackageBuffer> getPackageBufferList() {
        return this.packageBufferList;
    }

    public SmartClientPackageExtraParam() {
        this("{}", null, null);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = this.extString.hashCode() * 31;
        List<SmartClientPackageBuffer> list = this.packageBufferList;
        int iHashCode3 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode2 + iHashCode) * 31;
        float[] fArr = this.inputParams;
        if (fArr != null) {
            iHashCode3 = Arrays.hashCode(fArr);
        }
        return i + iHashCode3;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(SmartClientPackageExtraParam.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam");
        SmartClientPackageExtraParam smartClientPackageExtraParam = (SmartClientPackageExtraParam) obj;
        if (!Intrinsics.areEqual(this.extString, smartClientPackageExtraParam.extString) || !Intrinsics.areEqual(this.packageBufferList, smartClientPackageExtraParam.packageBufferList)) {
            return false;
        }
        float[] fArr = this.inputParams;
        if (fArr != null) {
            float[] fArr2 = smartClientPackageExtraParam.inputParams;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (smartClientPackageExtraParam.inputParams != null) {
            return false;
        }
        return true;
    }

    public SmartClientPackageExtraParam(String extString, List<SmartClientPackageBuffer> list, float[] fArr) {
        Intrinsics.checkNotNullParameter(extString, "extString");
        this.extString = extString;
        this.packageBufferList = list;
        this.inputParams = fArr;
    }
}
