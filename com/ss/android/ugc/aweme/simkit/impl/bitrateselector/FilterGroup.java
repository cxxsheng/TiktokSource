package com.ss.android.ugc.aweme.simkit.impl.bitrateselector;

import X.C13NN;
import X.C13NO;
import X.C20059413Tx;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.VDecodeComplexity;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FilterGroup {

    @SerializedName("bitrate_range")
    public final int[] bitrateRange;

    @SerializedName("codec")
    public final List<Integer> codecList;

    @SerializedName("decode_complexity_filter")
    public final C13NN decodeComplexityFilter;

    @SerializedName("fps_range")
    public final int[] fpsRange;

    @SerializedName("height_range")
    public final int[] heightRange;

    @SerializedName("min_width_range")
    public final int[] minWidthRange;

    @SerializedName("quality_range")
    public final int[] qualityRange;

    @SerializedName("video_container_width_range")
    public final float[] videoContainerWidthRange;

    @SerializedName("width_range")
    public final int[] widthRange;

    public final FilterGroup copy(int[] iArr, List<Integer> list, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, float[] fArr, C13NN c13nn) {
        return new FilterGroup(iArr, list, iArr2, iArr3, iArr4, iArr5, iArr6, fArr, c13nn);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterGroup)) {
            return false;
        }
        FilterGroup filterGroup = (FilterGroup) obj;
        return Intrinsics.areEqual(this.qualityRange, filterGroup.qualityRange) && Intrinsics.areEqual(this.codecList, filterGroup.codecList) && Intrinsics.areEqual(this.fpsRange, filterGroup.fpsRange) && Intrinsics.areEqual(this.bitrateRange, filterGroup.bitrateRange) && Intrinsics.areEqual(this.minWidthRange, filterGroup.minWidthRange) && Intrinsics.areEqual(this.widthRange, filterGroup.widthRange) && Intrinsics.areEqual(this.heightRange, filterGroup.heightRange) && Intrinsics.areEqual(this.videoContainerWidthRange, filterGroup.videoContainerWidthRange) && Intrinsics.areEqual(this.decodeComplexityFilter, filterGroup.decodeComplexityFilter);
    }

    public int hashCode() {
        int[] iArr = this.qualityRange;
        int iHashCode = (iArr == null ? 0 : Arrays.hashCode(iArr)) * 31;
        List<Integer> list = this.codecList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        int[] iArr2 = this.fpsRange;
        int iHashCode3 = (iHashCode2 + (iArr2 == null ? 0 : Arrays.hashCode(iArr2))) * 31;
        int[] iArr3 = this.bitrateRange;
        int iHashCode4 = (iHashCode3 + (iArr3 == null ? 0 : Arrays.hashCode(iArr3))) * 31;
        int[] iArr4 = this.minWidthRange;
        int iHashCode5 = (iHashCode4 + (iArr4 == null ? 0 : Arrays.hashCode(iArr4))) * 31;
        int[] iArr5 = this.widthRange;
        int iHashCode6 = (iHashCode5 + (iArr5 == null ? 0 : Arrays.hashCode(iArr5))) * 31;
        int[] iArr6 = this.heightRange;
        int iHashCode7 = (iHashCode6 + (iArr6 == null ? 0 : Arrays.hashCode(iArr6))) * 31;
        float[] fArr = this.videoContainerWidthRange;
        int iHashCode8 = (iHashCode7 + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31;
        C13NN c13nn = this.decodeComplexityFilter;
        return iHashCode8 + (c13nn != null ? c13nn.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterGroup(qualityRange=");
        sb.append(Arrays.toString(this.qualityRange));
        sb.append(", codecList=");
        sb.append(this.codecList);
        sb.append(", fpsRange=");
        sb.append(Arrays.toString(this.fpsRange));
        sb.append(", bitrateRange=");
        sb.append(Arrays.toString(this.bitrateRange));
        sb.append(", minWidthRange=");
        sb.append(Arrays.toString(this.minWidthRange));
        sb.append(", widthRange=");
        sb.append(Arrays.toString(this.widthRange));
        sb.append(", heightRange=");
        sb.append(Arrays.toString(this.heightRange));
        sb.append(", videoContainerWidthRange=");
        sb.append(Arrays.toString(this.videoContainerWidthRange));
        sb.append(", decodeComplexityFilter=");
        sb.append(this.decodeComplexityFilter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int[] getBitrateRange() {
        return this.bitrateRange;
    }

    public final List<Integer> getCodecList() {
        return this.codecList;
    }

    public final C13NN getDecodeComplexityFilter() {
        return this.decodeComplexityFilter;
    }

    public final int[] getFpsRange() {
        return this.fpsRange;
    }

    public final int[] getHeightRange() {
        return this.heightRange;
    }

    public final int[] getMinWidthRange() {
        return this.minWidthRange;
    }

    public final int[] getQualityRange() {
        return this.qualityRange;
    }

    public final float[] getVideoContainerWidthRange() {
        return this.videoContainerWidthRange;
    }

    public final int[] getWidthRange() {
        return this.widthRange;
    }

    private final boolean isBitrateInRange(int i) {
        return isInRange(this.bitrateRange, i);
    }

    private final boolean isDecodeComplexityInRange(C13NO c13no) {
        return isInRange(this.decodeComplexityFilter, c13no);
    }

    private final boolean isFpsInRange(int i) {
        return isInRange(this.fpsRange, i);
    }

    private final boolean isHeightInRange(int i) {
        return isInRange(this.heightRange, i);
    }

    private final boolean isMinWidthInRange(int i) {
        return isInRange(this.minWidthRange, i);
    }

    private final boolean isQualityInRange(int i) {
        return isInRange(this.qualityRange, i);
    }

    private final boolean isWidthInRange(int i) {
        return isInRange(this.widthRange, i);
    }

    private final boolean hasContainsCodec(int i) {
        List<Integer> list = this.codecList;
        if (list != null) {
            return list.contains(Integer.valueOf(i));
        }
        return true;
    }

    public final <T extends C13NO> boolean isMatch(T t2) {
        boolean z = false;
        if (t2 == null) {
            return false;
        }
        if (isQualityInRange(t2.getQualityType()) && hasContainsCodec(t2.isBytevc1()) && isFpsInRange((int) t2.getFps()) && isMinWidthInRange(Math.min(t2.getVideoWidth(), t2.getVideoHeight())) && isWidthInRange(t2.getVideoWidth()) && isHeightInRange(t2.getVideoHeight()) && isBitrateInRange(t2.getBitRate()) && isVideoInContainerRange(t2.getVideoWidth(), t2.getVideoHeight()) && isDecodeComplexityInRange(t2)) {
            z = true;
        }
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(": ");
            sb.append(FilterKt.LIZIZ(t2));
            sb.append(" ==> ");
            sb.append(z);
            StringBuilderCache.release(sb);
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isInRange(int[] r6, int r7) {
        /*
            r5 = this;
            r4 = 0
            r3 = 1
            if (r6 == 0) goto L11
            int r1 = r6.length
            r0 = 2
            if (r1 != r0) goto L11
            r2 = r6[r4]
            r1 = -1
            if (r2 != r1) goto L13
            r0 = r6[r3]
            if (r0 != r1) goto L21
        L11:
            r4 = 1
        L12:
            return r4
        L13:
            if (r2 == r1) goto L21
            r0 = r6[r3]
            if (r0 != r1) goto L1c
            if (r2 > r7) goto L12
            goto L11
        L1c:
            if (r2 > r7) goto L12
            if (r7 > r0) goto L12
            goto L11
        L21:
            r0 = r6[r3]
            if (r7 > r0) goto L12
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.simkit.impl.bitrateselector.FilterGroup.isInRange(int[], int):boolean");
    }

    private final boolean isVideoInContainerRange(int i, int i2) {
        float[] fArr = this.videoContainerWidthRange;
        if (fArr == null || fArr.length != 2) {
            return true;
        }
        if (ScreenUtils.LIZ(C20059413Tx.LIZ) > ScreenUtils.getScreenHeight(C20059413Tx.LIZ)) {
            return isInRange(multiply(this.videoContainerWidthRange, ScreenUtils.getScreenHeight(C20059413Tx.LIZ)), i2);
        }
        return isInRange(multiply(this.videoContainerWidthRange, ScreenUtils.LIZ(C20059413Tx.LIZ)), i);
    }

    private final float[] multiply(float[] fArr, float f) {
        if (f > 0.0f && fArr != null && fArr.length != 0) {
            float[] fArr2 = new float[fArr.length];
            int length = fArr.length;
            for (int i = 0; i < length; i++) {
                float f2 = fArr[i];
                if (f2 == -1.0f) {
                    fArr2[i] = -1.0f;
                } else {
                    fArr2[i] = f2 * f;
                }
            }
            return fArr2;
        }
        return fArr;
    }

    private final boolean isInRange(float[] fArr, float f) {
        if (fArr != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(", value = ");
            sb.append(f);
            ArraysKt___ArraysKt.joinToString$default(fArr, (CharSequence) null, (CharSequence) "FloatArray = ", (CharSequence) StringBuilderCache.release(sb), 0, (CharSequence) null, (Function1) null, 57, (Object) null);
            if (fArr != null && fArr.length == 2) {
                float f2 = fArr[0];
                if (f2 != -1.0f || fArr[1] != -1.0f) {
                    if (f2 == -1.0f) {
                        if (f > fArr[1]) {
                            return false;
                        }
                    } else {
                        float f3 = fArr[1];
                        if (f3 == -1.0f) {
                            if (f2 > f) {
                                return false;
                            }
                        } else if (f2 > f || f > f3) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private final boolean isInRange(C13NN c13nn, C13NO c13no) {
        SimVideoExtra simVideoExtra;
        VDecodeComplexity vDecodeComplexity;
        if (!(c13no instanceof SimBitRate) || c13nn == null || !c13nn.LJ() || (simVideoExtra = ((SimBitRate) c13no).getSimVideoExtra()) == null || (vDecodeComplexity = simVideoExtra.getVDecodeComplexity()) == null || !vDecodeComplexity.valid()) {
            return true;
        }
        return isInRange(c13nn.LIZIZ(), (vDecodeComplexity.getPredDecodeComplexity() * c13nn.LIZ()) + (vDecodeComplexity.getRecDecodeComplexity() * c13nn.LIZJ()) + (vDecodeComplexity.getResolutionComplexity() * c13nn.LIZLLL()));
    }

    public FilterGroup(int[] iArr, List<Integer> list, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, float[] fArr, C13NN c13nn) {
        this.qualityRange = iArr;
        this.codecList = list;
        this.fpsRange = iArr2;
        this.bitrateRange = iArr3;
        this.minWidthRange = iArr4;
        this.widthRange = iArr5;
        this.heightRange = iArr6;
        this.videoContainerWidthRange = fArr;
        this.decodeComplexityFilter = c13nn;
    }
}
