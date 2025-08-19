package com.ss.avframework.livestreamv2.filter.ve;

import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.cameraalgorithm.TEOneKeyProcessParams;
import com.ss.android.ttvecamera.cameraalgorithm.TERhythmicMotionParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class LiveAlgorithmParam {
    public abstract TECameraAlgorithmParam mappingValue();

    public static final class OneKeyProcess extends LiveAlgorithmParam {
        public String algParams;
        public int cvdetectFrames;
        public boolean enableAfs;
        public boolean enableAlgoConfig;
        public boolean enableAsyncProcess;
        public boolean enableDayScene;
        public boolean enableDenoise;
        public boolean enableHDR;
        public boolean enableHdrV2;
        public boolean enableNightScene;
        public boolean isFirstFrame;
        public int iso;
        public int maxIso;
        public int minIso;

        public final String getAlgParams() {
            return this.algParams;
        }

        public final int getCvdetectFrames() {
            return this.cvdetectFrames;
        }

        public final boolean getEnableAfs() {
            return this.enableAfs;
        }

        public final boolean getEnableAlgoConfig() {
            return this.enableAlgoConfig;
        }

        public final boolean getEnableAsyncProcess() {
            return this.enableAsyncProcess;
        }

        public final boolean getEnableDayScene() {
            return this.enableDayScene;
        }

        public final boolean getEnableDenoise() {
            return this.enableDenoise;
        }

        public final boolean getEnableHDR() {
            return this.enableHDR;
        }

        public final boolean getEnableHdrV2() {
            return this.enableHdrV2;
        }

        public final boolean getEnableNightScene() {
            return this.enableNightScene;
        }

        public final int getIso() {
            return this.iso;
        }

        public final int getMaxIso() {
            return this.maxIso;
        }

        public final int getMinIso() {
            return this.minIso;
        }

        public final boolean isFirstFrame() {
            return this.isFirstFrame;
        }

        public OneKeyProcess() {
            this(false, false, false, true, false, true, true, false, false, 3, 0, 0, 0, "luma_trigger_float=37.8 & over_trigger_float=1 & under_trigger_float=16");
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam
        public TEOneKeyProcessParams mappingValue() {
            TEOneKeyProcessParams tEOneKeyProcessParams = new TEOneKeyProcessParams();
            tEOneKeyProcessParams.enableHDR = this.enableHDR;
            tEOneKeyProcessParams.enableDenoise = this.enableDenoise;
            tEOneKeyProcessParams.enableAfs = this.enableAfs;
            tEOneKeyProcessParams.enableHdrV2 = this.enableHdrV2;
            tEOneKeyProcessParams.enableAsyncProcess = this.enableAsyncProcess;
            tEOneKeyProcessParams.enableDayScene = this.enableDayScene;
            tEOneKeyProcessParams.enableNightScene = this.enableNightScene;
            tEOneKeyProcessParams.algParams = this.algParams;
            tEOneKeyProcessParams.isFirstFrame = this.isFirstFrame;
            tEOneKeyProcessParams.enableAlgoConfig = this.enableAlgoConfig;
            tEOneKeyProcessParams.cvdetectFrames = this.cvdetectFrames;
            tEOneKeyProcessParams.iso = this.iso;
            tEOneKeyProcessParams.maxIso = this.maxIso;
            tEOneKeyProcessParams.minIso = this.minIso;
            return tEOneKeyProcessParams;
        }

        public final void setCvdetectFrames(int i) {
            this.cvdetectFrames = i;
        }

        public final void setEnableAfs(boolean z) {
            this.enableAfs = z;
        }

        public final void setEnableAlgoConfig(boolean z) {
            this.enableAlgoConfig = z;
        }

        public final void setEnableAsyncProcess(boolean z) {
            this.enableAsyncProcess = z;
        }

        public final void setEnableDayScene(boolean z) {
            this.enableDayScene = z;
        }

        public final void setEnableDenoise(boolean z) {
            this.enableDenoise = z;
        }

        public final void setEnableHDR(boolean z) {
            this.enableHDR = z;
        }

        public final void setEnableHdrV2(boolean z) {
            this.enableHdrV2 = z;
        }

        public final void setEnableNightScene(boolean z) {
            this.enableNightScene = z;
        }

        public final void setFirstFrame(boolean z) {
            this.isFirstFrame = z;
        }

        public final void setIso(int i) {
            this.iso = i;
        }

        public final void setMaxIso(int i) {
            this.maxIso = i;
        }

        public final void setMinIso(int i) {
            this.minIso = i;
        }

        public final void setAlgParams(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.algParams = str;
        }

        public OneKeyProcess(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, int i2, int i3, int i4, String algParams) {
            Intrinsics.checkNotNullParameter(algParams, "algParams");
            this.enableHDR = z;
            this.enableDenoise = z2;
            this.enableAfs = z3;
            this.enableHdrV2 = z4;
            this.enableAsyncProcess = z5;
            this.enableDayScene = z6;
            this.enableNightScene = z7;
            this.isFirstFrame = z8;
            this.enableAlgoConfig = z9;
            this.cvdetectFrames = i;
            this.iso = i2;
            this.maxIso = i3;
            this.minIso = i4;
            this.algParams = algParams;
        }
    }

    public static final class RhythmicMotion extends LiveAlgorithmParam {
        public float[] cropList;
        public boolean isOpenOneKeyProcess;
        public boolean isOpenRhythm;
        public float maxAlpha;
        public float maxVelocity;

        public final float[] getCropList() {
            return this.cropList;
        }

        public final float getMaxAlpha() {
            return this.maxAlpha;
        }

        public final float getMaxVelocity() {
            return this.maxVelocity;
        }

        public final boolean isOpenOneKeyProcess() {
            return this.isOpenOneKeyProcess;
        }

        public final boolean isOpenRhythm() {
            return this.isOpenRhythm;
        }

        public RhythmicMotion() {
            this(new float[3], 0.0f, 0.0f);
        }

        @Override // com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam
        public TERhythmicMotionParam mappingValue() {
            TERhythmicMotionParam tERhythmicMotionParam = new TERhythmicMotionParam();
            tERhythmicMotionParam.cropList = this.cropList;
            tERhythmicMotionParam.maxAlpha = this.maxAlpha;
            tERhythmicMotionParam.maxVelocity = this.maxVelocity;
            return tERhythmicMotionParam;
        }

        public final void setMaxAlpha(float f) {
            this.maxAlpha = f;
        }

        public final void setMaxVelocity(float f) {
            this.maxVelocity = f;
        }

        public final void setOpenOneKeyProcess(boolean z) {
            this.isOpenOneKeyProcess = z;
        }

        public final void setOpenRhythm(boolean z) {
            this.isOpenRhythm = z;
        }

        public final void setCropList(float[] fArr) {
            Intrinsics.checkNotNullParameter(fArr, "<set-?>");
            this.cropList = fArr;
        }

        public RhythmicMotion(float[] cropList, float f, float f2) {
            Intrinsics.checkNotNullParameter(cropList, "cropList");
            this.cropList = cropList;
            this.maxAlpha = f;
            this.maxVelocity = f2;
        }
    }
}
