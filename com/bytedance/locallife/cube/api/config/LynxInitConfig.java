package com.bytedance.locallife.cube.api.config;

import X.C1539820q41;
import X.C1GF9;
import android.view.View;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.lynx.jsbridge.LynxModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LynxInitConfig {
    public static final C1GF9 Companion = new Object() { // from class: X.1GF9
    };
    public static final ThreadStrategyForRendering DEFAULT_THREAD_STRATEGY = ThreadStrategyForRendering.MULTI_THREADS;
    public String codeCacheSourceUrl;
    public boolean enableCanvas;
    public boolean enableCanvasOptimize;
    public boolean enableDynamicV8;
    public boolean enableJsGroupThread;
    public boolean enableMultiAsyncThread;
    public boolean enableSyncFlush;
    public boolean enableUIFlush;
    public boolean enableVsyncAlignedMessageLoop;
    public Float fontScale;
    public Boolean fontScaleEnable;
    public String groupName;
    public int heightSize;
    public int heightSpecMode;
    public String[] jsPaths;
    public Map<String, Pair<Class<? extends LynxModule>, Object>> lynxModuleMap;
    public Float mobileAdapterScale;
    public Boolean mobileAdapterScaleEnable;
    public boolean presetSafePoint;
    public boolean shareGroup;
    public int threadStrategy;
    public int widthSize;
    public int widthSpecMode;

    public final LynxInitConfig copy(Float f, Boolean bool, Float f2, Boolean bool2, boolean z, boolean z2, String str, boolean z3, boolean z4, String[] strArr, boolean z5, boolean z6, int i, int i2, int i3, int i4, String str2, boolean z7, int i5, boolean z8, Map<String, Pair<Class<? extends LynxModule>, Object>> lynxModuleMap, boolean z9, boolean z10) {
        Intrinsics.checkNotNullParameter(lynxModuleMap, "lynxModuleMap");
        return new LynxInitConfig(f, bool, f2, bool2, z, z2, str, z3, z4, strArr, z5, z6, i, i2, i3, i4, str2, z7, i5, z8, lynxModuleMap, z9, z10);
    }

    public String toString() {
        return "LynxInitConfig(fontScale=" + this.fontScale + ", fontScaleEnable=" + this.fontScaleEnable + ", mobileAdapterScale=" + this.mobileAdapterScale + ", mobileAdapterScaleEnable=" + this.mobileAdapterScaleEnable + ", enableSyncFlush=" + this.enableSyncFlush + ", enableJsGroupThread=" + this.enableJsGroupThread + ", groupName=" + this.groupName + ", shareGroup=" + this.shareGroup + ", enableCanvas=" + this.enableCanvas + ", jsPaths=" + Arrays.toString(this.jsPaths) + ", enableDynamicV8=" + this.enableDynamicV8 + ", enableCanvasOptimize=" + this.enableCanvasOptimize + ", widthSize=" + this.widthSize + ", widthSpecMode=" + this.widthSpecMode + ", heightSize=" + this.heightSize + ", heightSpecMode=" + this.heightSpecMode + ", codeCacheSourceUrl=" + this.codeCacheSourceUrl + ", presetSafePoint=" + this.presetSafePoint + ", threadStrategy=" + this.threadStrategy + ", enableMultiAsyncThread=" + this.enableMultiAsyncThread + ", lynxModuleMap=" + this.lynxModuleMap + ", enableVsyncAlignedMessageLoop=" + this.enableVsyncAlignedMessageLoop + ", enableUIFlush=" + this.enableUIFlush + ')';
    }

    public final String getCodeCacheSourceUrl() {
        return this.codeCacheSourceUrl;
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

    public final boolean getEnableJsGroupThread() {
        return this.enableJsGroupThread;
    }

    public final boolean getEnableMultiAsyncThread() {
        return this.enableMultiAsyncThread;
    }

    public final boolean getEnableSyncFlush() {
        return this.enableSyncFlush;
    }

    public final boolean getEnableUIFlush() {
        return this.enableUIFlush;
    }

    public final boolean getEnableVsyncAlignedMessageLoop() {
        return this.enableVsyncAlignedMessageLoop;
    }

    public final Float getFontScale() {
        return this.fontScale;
    }

    public final Boolean getFontScaleEnable() {
        return this.fontScaleEnable;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final int getHeightSize() {
        return this.heightSize;
    }

    public final int getHeightSpecMode() {
        return this.heightSpecMode;
    }

    public final String[] getJsPaths() {
        return this.jsPaths;
    }

    public final Map<String, Pair<Class<? extends LynxModule>, Object>> getLynxModuleMap() {
        return this.lynxModuleMap;
    }

    public final Float getMobileAdapterScale() {
        return this.mobileAdapterScale;
    }

    public final Boolean getMobileAdapterScaleEnable() {
        return this.mobileAdapterScaleEnable;
    }

    public final boolean getPresetSafePoint() {
        return this.presetSafePoint;
    }

    public final boolean getShareGroup() {
        return this.shareGroup;
    }

    public final int getThreadStrategy() {
        return this.threadStrategy;
    }

    public final int getWidthSize() {
        return this.widthSize;
    }

    public final int getWidthSpecMode() {
        return this.widthSpecMode;
    }

    public final int heightSpec() {
        return View.MeasureSpec.makeMeasureSpec(this.heightSize, this.heightSpecMode);
    }

    public final int widthSpec() {
        return View.MeasureSpec.makeMeasureSpec(this.widthSize, this.widthSpecMode);
    }

    public LynxInitConfig() {
        this(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2;
        int i3;
        int iHashCode4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Float f = this.fontScale;
        int iHashCode5 = 0;
        if (f != null) {
            iHashCode = f.hashCode();
        } else {
            iHashCode = 0;
        }
        int i9 = iHashCode * 31;
        Boolean bool = this.fontScaleEnable;
        if (bool != null) {
            iHashCode2 = bool.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i10 = (i9 + iHashCode2) * 31;
        int i11 = 1231;
        if (this.enableSyncFlush) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i12 = (i10 + i) * 31;
        String str = this.groupName;
        if (str != null) {
            iHashCode3 = str.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i13 = (i12 + iHashCode3) * 31;
        if (this.shareGroup) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i14 = (i13 + i2) * 31;
        if (this.enableCanvas) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i15 = (i14 + i3) * 31;
        String[] strArr = this.jsPaths;
        if (strArr != null) {
            iHashCode4 = Arrays.hashCode(strArr);
        } else {
            iHashCode4 = 0;
        }
        int i16 = (i15 + iHashCode4) * 31;
        if (this.enableDynamicV8) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int i17 = (i16 + i4) * 31;
        if (this.enableCanvasOptimize) {
            i5 = 1231;
        } else {
            i5 = 1237;
        }
        int i18 = (((((((((i17 + i5) * 31) + this.widthSize) * 31) + this.widthSpecMode) * 31) + this.heightSize) * 31) + this.heightSpecMode) * 31;
        String str2 = this.codeCacheSourceUrl;
        if (str2 != null) {
            iHashCode5 = str2.hashCode();
        }
        int i19 = (i18 + iHashCode5) * 31;
        if (this.presetSafePoint) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i20 = (((i19 + i6) * 31) + this.threadStrategy) * 31;
        if (this.enableMultiAsyncThread) {
            i7 = 1231;
        } else {
            i7 = 1237;
        }
        int i21 = (i20 + i7) * 31;
        if (this.enableVsyncAlignedMessageLoop) {
            i8 = 1231;
        } else {
            i8 = 1237;
        }
        int i22 = (i21 + i8) * 31;
        if (!this.enableJsGroupThread) {
            i11 = 1237;
        }
        return i22 + i11;
    }

    public final void setCodeCacheSourceUrl(String str) {
        this.codeCacheSourceUrl = str;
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

    public final void setEnableJsGroupThread(boolean z) {
        this.enableJsGroupThread = z;
    }

    public final void setEnableMultiAsyncThread(boolean z) {
        this.enableMultiAsyncThread = z;
    }

    public final void setEnableSyncFlush(boolean z) {
        this.enableSyncFlush = z;
    }

    public final void setEnableUIFlush(boolean z) {
        this.enableUIFlush = z;
    }

    public final void setEnableVsyncAlignedMessageLoop(boolean z) {
        this.enableVsyncAlignedMessageLoop = z;
    }

    public final void setFontScale(Float f) {
        this.fontScale = f;
    }

    public final void setFontScaleEnable(Boolean bool) {
        this.fontScaleEnable = bool;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final void setHeightSize(int i) {
        this.heightSize = i;
    }

    public final void setHeightSpecMode(int i) {
        this.heightSpecMode = i;
    }

    public final void setJsPaths(String[] strArr) {
        this.jsPaths = strArr;
    }

    public final void setMobileAdapterScale(Float f) {
        this.mobileAdapterScale = f;
    }

    public final void setMobileAdapterScaleEnable(Boolean bool) {
        this.mobileAdapterScaleEnable = bool;
    }

    public final void setPresetSafePoint(boolean z) {
        this.presetSafePoint = z;
    }

    public final void setShareGroup(boolean z) {
        this.shareGroup = z;
    }

    public final void setThreadStrategy(int i) {
        this.threadStrategy = i;
    }

    public final void setWidthSize(int i) {
        this.widthSize = i;
    }

    public final void setWidthSpecMode(int i) {
        this.widthSpecMode = i;
    }

    public final void setLynxModuleMap(Map<String, Pair<Class<? extends LynxModule>, Object>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.lynxModuleMap = map;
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
        if (!Intrinsics.areEqual(LynxInitConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.locallife.cube.api.config.LynxInitConfig");
        LynxInitConfig lynxInitConfig = (LynxInitConfig) obj;
        if (!Intrinsics.areEqual(this.fontScale, lynxInitConfig.fontScale) || !Intrinsics.areEqual(this.fontScaleEnable, lynxInitConfig.fontScaleEnable) || this.enableSyncFlush != lynxInitConfig.enableSyncFlush || !Intrinsics.areEqual(this.groupName, lynxInitConfig.groupName) || this.shareGroup != lynxInitConfig.shareGroup || this.enableCanvas != lynxInitConfig.enableCanvas) {
            return false;
        }
        String[] strArr = this.jsPaths;
        if (strArr != null) {
            String[] strArr2 = lynxInitConfig.jsPaths;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (lynxInitConfig.jsPaths != null) {
            return false;
        }
        if (this.enableDynamicV8 == lynxInitConfig.enableDynamicV8 && this.enableCanvasOptimize == lynxInitConfig.enableCanvasOptimize && this.widthSize == lynxInitConfig.widthSize && this.widthSpecMode == lynxInitConfig.widthSpecMode && this.heightSize == lynxInitConfig.heightSize && this.heightSpecMode == lynxInitConfig.heightSpecMode && Intrinsics.areEqual(this.codeCacheSourceUrl, lynxInitConfig.codeCacheSourceUrl) && this.presetSafePoint == lynxInitConfig.presetSafePoint && this.threadStrategy == lynxInitConfig.threadStrategy && this.enableMultiAsyncThread == lynxInitConfig.enableMultiAsyncThread && this.enableVsyncAlignedMessageLoop == lynxInitConfig.enableVsyncAlignedMessageLoop && this.enableJsGroupThread == lynxInitConfig.enableJsGroupThread) {
            return true;
        }
        return false;
    }

    public final Collection<String> different(LynxInitConfig lynxInitConfig) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ArrayList arrayList = new ArrayList();
        if (lynxInitConfig == null) {
            arrayList.add("LynxInitConfig");
            return arrayList;
        }
        if (!Intrinsics.areEqual(this.fontScale, lynxInitConfig.fontScale)) {
            arrayList.add("LynxInitConfig.fontScale");
        }
        if (!Intrinsics.areEqual(this.fontScaleEnable, lynxInitConfig.fontScaleEnable)) {
            arrayList.add("LynxInitConfig.fontScaleEnable");
        }
        if (this.enableSyncFlush != lynxInitConfig.enableSyncFlush) {
            arrayList.add("LynxInitConfig.enableSyncFlush");
        }
        if (!Intrinsics.areEqual(this.groupName, lynxInitConfig.groupName)) {
            arrayList.add("LynxInitConfig.groupName");
        }
        if (this.shareGroup != lynxInitConfig.shareGroup) {
            arrayList.add("LynxInitConfig.shareGroup");
        }
        if (this.enableCanvas != lynxInitConfig.enableCanvas) {
            arrayList.add("LynxInitConfig.enableCanvas");
        }
        String[] strArr = this.jsPaths;
        Integer numValueOf4 = null;
        if (strArr != null) {
            numValueOf = Integer.valueOf(Arrays.hashCode(strArr));
        } else {
            numValueOf = null;
        }
        String[] strArr2 = lynxInitConfig.jsPaths;
        if (strArr2 != null) {
            numValueOf2 = Integer.valueOf(Arrays.hashCode(strArr2));
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            arrayList.add("LynxInitConfig.jsPaths");
        }
        if (this.enableDynamicV8 != lynxInitConfig.enableDynamicV8) {
            arrayList.add("LynxInitConfig.enableDynamicV8");
        }
        if (this.enableCanvasOptimize != lynxInitConfig.enableCanvasOptimize) {
            arrayList.add("LynxInitConfig.enableCanvasOptimize");
        }
        if (this.widthSize != lynxInitConfig.widthSize) {
            arrayList.add("LynxInitConfig.widthSize");
        }
        if (this.widthSpecMode != lynxInitConfig.widthSpecMode) {
            arrayList.add("LynxInitConfig.widthSpecMode");
        }
        if (this.heightSize != lynxInitConfig.heightSize) {
            arrayList.add("LynxInitConfig.heightSize");
        }
        if (this.heightSpecMode != lynxInitConfig.heightSpecMode) {
            arrayList.add("LynxInitConfig.heightSpecMode");
        }
        String str = this.codeCacheSourceUrl;
        if (str != null) {
            numValueOf3 = Integer.valueOf(str.hashCode());
        } else {
            numValueOf3 = null;
        }
        String str2 = lynxInitConfig.codeCacheSourceUrl;
        if (str2 != null) {
            numValueOf4 = Integer.valueOf(str2.hashCode());
        }
        if (!Intrinsics.areEqual(numValueOf3, numValueOf4)) {
            arrayList.add("LynxInitConfig.codeCacheSourceUrl");
        }
        if (this.presetSafePoint != lynxInitConfig.presetSafePoint) {
            arrayList.add("LynxInitConfig.presetSafePoint");
        }
        if (this.threadStrategy != lynxInitConfig.threadStrategy) {
            arrayList.add("LynxInitConfig.threadStrategy");
        }
        if (this.enableMultiAsyncThread != lynxInitConfig.enableMultiAsyncThread) {
            arrayList.add("LynxInitConfig.enableMultiAsyncThread");
        }
        if (this.enableVsyncAlignedMessageLoop != lynxInitConfig.enableVsyncAlignedMessageLoop) {
            arrayList.add("LynxInitConfig.enableVsyncAlignedMessageLoop");
        }
        if (this.enableJsGroupThread != lynxInitConfig.enableJsGroupThread) {
            arrayList.add("LynxInitConfig.enableJsGroupThread");
        }
        return arrayList;
    }

    public LynxInitConfig(Float f, Boolean bool, Float f2, Boolean bool2, boolean z, boolean z2, String str, boolean z3, boolean z4, String[] strArr, boolean z5, boolean z6, int i, int i2, int i3, int i4, String str2, boolean z7, int i5, boolean z8, Map<String, Pair<Class<? extends LynxModule>, Object>> lynxModuleMap, boolean z9, boolean z10) {
        Intrinsics.checkNotNullParameter(lynxModuleMap, "lynxModuleMap");
        this.fontScale = f;
        this.fontScaleEnable = bool;
        this.mobileAdapterScale = f2;
        this.mobileAdapterScaleEnable = bool2;
        this.enableSyncFlush = z;
        this.enableJsGroupThread = z2;
        this.groupName = str;
        this.shareGroup = z3;
        this.enableCanvas = z4;
        this.jsPaths = strArr;
        this.enableDynamicV8 = z5;
        this.enableCanvasOptimize = z6;
        this.widthSize = i;
        this.widthSpecMode = i2;
        this.heightSize = i3;
        this.heightSpecMode = i4;
        this.codeCacheSourceUrl = str2;
        this.presetSafePoint = z7;
        this.threadStrategy = i5;
        this.enableMultiAsyncThread = z8;
        this.lynxModuleMap = lynxModuleMap;
        this.enableVsyncAlignedMessageLoop = z9;
        this.enableUIFlush = z10;
    }
}
