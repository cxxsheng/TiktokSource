package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use CubeConfig instead")
/* loaded from: classes47.dex */
public final class LynxGroupModel {
    public boolean enableCanvas;
    public boolean enableCanvasOptimize;
    public boolean enableDynamicV8;
    public String groupName;
    public String[] jsPaths;
    public boolean shareGroup;

    public final LynxGroupModel copy(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        return new LynxGroupModel(groupName, z, z2, strArr, z3, z4);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxGroupModel(groupName=");
        sb.append(this.groupName);
        sb.append(", shareGroup=");
        sb.append(this.shareGroup);
        sb.append(", enableCanvas=");
        sb.append(this.enableCanvas);
        sb.append(", jsPaths=");
        sb.append(Arrays.toString(this.jsPaths));
        sb.append(", enableDynamicV8=");
        sb.append(this.enableDynamicV8);
        sb.append(", enableCanvasOptimize=");
        sb.append(this.enableCanvasOptimize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableCanvas() {
        return this.enableCanvas;
    }

    public final boolean getEnableCanvasOptimize() {
        return this.enableCanvasOptimize;
    }

    public final boolean getEnableDynamicV8() {
        return this.enableDynamicV8;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String[] getJsPaths() {
        return this.jsPaths;
    }

    public final boolean getShareGroup() {
        return this.shareGroup;
    }

    public LynxGroupModel() {
        this("poi_all_default_lynx_group", true, false, null, false, false);
    }

    public int hashCode() {
        int i;
        int i2;
        int iHashCode;
        int i3;
        int iHashCode2 = this.groupName.hashCode() * 31;
        int i4 = 1231;
        if (this.shareGroup) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i5 = (iHashCode2 + i) * 31;
        if (this.enableCanvas) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i6 = (i5 + i2) * 31;
        String[] strArr = this.jsPaths;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        int i7 = (i6 + iHashCode) * 31;
        if (this.enableDynamicV8) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i8 = (i7 + i3) * 31;
        if (!this.enableCanvasOptimize) {
            i4 = 1237;
        }
        return i8 + i4;
    }

    public final void setEnableCanvas(boolean z) {
        this.enableCanvas = z;
    }

    public final void setEnableCanvasOptimize(boolean z) {
        this.enableCanvasOptimize = z;
    }

    public final void setEnableDynamicV8(boolean z) {
        this.enableDynamicV8 = z;
    }

    public final void setJsPaths(String[] strArr) {
        this.jsPaths = strArr;
    }

    public final void setShareGroup(boolean z) {
        this.shareGroup = z;
    }

    public final void setGroupName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupName = str;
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
        if (!Intrinsics.areEqual(LynxGroupModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.cube.api.model.LynxGroupModel");
        LynxGroupModel lynxGroupModel = (LynxGroupModel) obj;
        if (!Intrinsics.areEqual(this.groupName, lynxGroupModel.groupName) || this.shareGroup != lynxGroupModel.shareGroup || this.enableCanvas != lynxGroupModel.enableCanvas) {
            return false;
        }
        String[] strArr = this.jsPaths;
        if (strArr != null) {
            String[] strArr2 = lynxGroupModel.jsPaths;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (lynxGroupModel.jsPaths != null) {
            return false;
        }
        if (this.enableDynamicV8 == lynxGroupModel.enableDynamicV8 && this.enableCanvasOptimize == lynxGroupModel.enableCanvasOptimize) {
            return true;
        }
        return false;
    }

    public LynxGroupModel(String groupName, boolean z, boolean z2, String[] strArr, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.groupName = groupName;
        this.shareGroup = z;
        this.enableCanvas = z2;
        this.jsPaths = strArr;
        this.enableDynamicV8 = z3;
        this.enableCanvasOptimize = z4;
    }
}
