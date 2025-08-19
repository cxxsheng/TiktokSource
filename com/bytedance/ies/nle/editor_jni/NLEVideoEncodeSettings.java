package com.bytedance.ies.nle.editor_jni;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;

/* loaded from: classes49.dex */
public class NLEVideoEncodeSettings {
    public transient boolean LIZ;
    public transient long swigCPtr;

    public final int LIZIZ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_bps_get(this.swigCPtr, this);
    }

    public final boolean LJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableAvInterleave_get(this.swigCPtr, this);
    }

    public final boolean LJFF() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableByteVCRemuxVideo_get(this.swigCPtr, this);
    }

    public final boolean LJI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableHdr10BitEncode_get(this.swigCPtr, this);
    }

    public final boolean LJII() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableHwBufferEncode_get(this.swigCPtr, this);
    }

    public final boolean LJIIIIZZ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableInterLeave_get(this.swigCPtr, this);
    }

    public final boolean LJIIIZ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideo_get(this.swigCPtr, this);
    }

    public final boolean LJIIJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideoForRotation_get(this.swigCPtr, this);
    }

    public final boolean LJIIJJI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideoForShoot_get(this.swigCPtr, this);
    }

    public final int LJIIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideoRes_get(this.swigCPtr, this);
    }

    public final String LJIILL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_externalSettingsJsonStr_get(this.swigCPtr, this);
    }

    public final int LJIILLIIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_fps_get(this.swigCPtr, this);
    }

    public final int LJIIZILJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_gopSize_get(this.swigCPtr, this);
    }

    public final long LJIJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_hw_video_bps_get(this.swigCPtr, this);
    }

    public final float LJIJI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_imageQuality_get(this.swigCPtr, this);
    }

    public final boolean LJIJJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_isSupportHWEncoder_get(this.swigCPtr, this);
    }

    public final String LJIJJLI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mComment_get(this.swigCPtr, this);
    }

    public final boolean LJIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mCompileSoftInfo_get(this.swigCPtr, this);
    }

    public final String LJJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mDescription_get(this.swigCPtr, this);
    }

    public final ArrayList<Integer> LJJI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_getMKeyFramePoints(this.swigCPtr, this);
    }

    public final boolean LJJIFFI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mOptRemuxWithCopy_get(this.swigCPtr, this);
    }

    public final boolean LJJII() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mReEncodeOpt_get(this.swigCPtr, this);
    }

    public final boolean LJJIII() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mRecordingMp4_get(this.swigCPtr, this);
    }

    public final int LJJIIJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_mResolutionAlign_get(this.swigCPtr, this);
    }

    public final Pair<Integer, Integer> LJJIJIIJI() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_getOutputSize(this.swigCPtr, this);
    }

    public final int LJJIJIIJIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_resizeMode_get(this.swigCPtr, this);
    }

    public final float LJJIJIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_resizeX_get(this.swigCPtr, this);
    }

    public final float LJJIJL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_resizeY_get(this.swigCPtr, this);
    }

    public final int LJJIJLIJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_rotate_get(this.swigCPtr, this);
    }

    public final float LJJIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_speed_get(this.swigCPtr, this);
    }

    public final int LJJIZ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_swCRF_get(this.swigCPtr, this);
    }

    public final long LJJJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_swMaxrate_get(this.swigCPtr, this);
    }

    public final int LJJJIL() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_swQP_get(this.swigCPtr, this);
    }

    public final Pair<Integer, Integer> LJJJJ() {
        return NLEMediaJniJNI.NLEVideoEncodeSettings_getWatermarkSize(this.swigCPtr, this);
    }

    public NLEVideoEncodeSettings() {
        this(NLEMediaJniJNI.new_NLEVideoEncodeSettings(), true);
    }

    public final NLE_ENCODE_BITRATE_MODE LIZ() {
        return NLE_ENCODE_BITRATE_MODE.swigToEnum(NLEMediaJniJNI.NLEVideoEncodeSettings_bitrateMode_get(this.swigCPtr, this));
    }

    public final NLE_COMPILE_TYPE LIZLLL() {
        return NLE_COMPILE_TYPE.swigToEnum(NLEMediaJniJNI.NLEVideoEncodeSettings_compileType_get(this.swigCPtr, this));
    }

    public final NLE_ENCODE_PROFILE LJIILIIL() {
        return NLE_ENCODE_PROFILE.swigToEnum(NLEMediaJniJNI.NLEVideoEncodeSettings_encodeProfile_get(this.swigCPtr, this));
    }

    public final NLE_ENCODE_STANDARD LJIILJJIL() {
        return NLE_ENCODE_STANDARD.swigToEnum(NLEMediaJniJNI.NLEVideoEncodeSettings_encodeStandard_get(this.swigCPtr, this));
    }

    public final NLE_ENCODE_PRESET LJJJI() {
        return NLE_ENCODE_PRESET.swigToEnum(NLEMediaJniJNI.NLEVideoEncodeSettings_swPreset_get(this.swigCPtr, this));
    }

    public final NLEVideoCompileEncodeSettings LJJIIJZLJL() {
        long jNLEVideoEncodeSettings_mVideoCompileEncodeSetting_get = NLEMediaJniJNI.NLEVideoEncodeSettings_mVideoCompileEncodeSetting_get(this.swigCPtr, this);
        if (jNLEVideoEncodeSettings_mVideoCompileEncodeSetting_get == 0) {
            return null;
        }
        return new NLEVideoCompileEncodeSettings(jNLEVideoEncodeSettings_mVideoCompileEncodeSetting_get, true);
    }

    public final NLEVideoInvisibleWatermark LJJIIZ() {
        long jNLEVideoEncodeSettings_mVideoInvisibleWatermark_get = NLEMediaJniJNI.NLEVideoEncodeSettings_mVideoInvisibleWatermark_get(this.swigCPtr, this);
        if (jNLEVideoEncodeSettings_mVideoInvisibleWatermark_get == 0) {
            return null;
        }
        return new NLEVideoInvisibleWatermark(jNLEVideoEncodeSettings_mVideoInvisibleWatermark_get, true);
    }

    public final NLEVideoCompileEncodeSettings LJJIIZI() {
        long jNLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_get = NLEMediaJniJNI.NLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_get(this.swigCPtr, this);
        if (jNLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_get == 0) {
            return null;
        }
        return new NLEVideoCompileEncodeSettings(jNLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_get, true);
    }

    public final NLEWatermarkParam LJJIJ() {
        long jNLEVideoEncodeSettings_mWatermarkParam_get = NLEMediaJniJNI.NLEVideoEncodeSettings_mWatermarkParam_get(this.swigCPtr, this);
        if (jNLEVideoEncodeSettings_mWatermarkParam_get == 0) {
            return null;
        }
        return new NLEWatermarkParam(jNLEVideoEncodeSettings_mWatermarkParam_get, true);
    }

    public final void finalize() {
        synchronized (this) {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.LIZ) {
                    this.LIZ = false;
                    NLEMediaJniJNI.delete_NLEVideoEncodeSettings(j);
                }
                this.swigCPtr = 0L;
            }
        }
    }

    public static long LIZJ(NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        if (nLEVideoEncodeSettings == null) {
            return 0L;
        }
        return nLEVideoEncodeSettings.swigCPtr;
    }

    public final void LJJJJIZL(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_bps_set(this.swigCPtr, this, i);
    }

    public final void LJJJJJ(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_colorSpace_set(this.swigCPtr, this, i);
    }

    public final void LJJJJL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableAvInterleave_set(this.swigCPtr, this, z);
    }

    public final void LJJJJLI(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableByteVCRemuxVideo_set(this.swigCPtr, this, z);
    }

    public final void LJJJJLL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableCopyWithMetadata_set(this.swigCPtr, this, z);
    }

    public final void LJJJJZ(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableHdr10BitEncode_set(this.swigCPtr, this, z);
    }

    public final void LJJJJZI(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableHwBufferEncode_set(this.swigCPtr, this, z);
    }

    public final void LJJJLIIL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableInterLeave_set(this.swigCPtr, this, z);
    }

    public final void LJJJLL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableInvisibleWatermark_set(this.swigCPtr, this, z);
    }

    public final void LJJJLZIJ(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideo_set(this.swigCPtr, this, z);
    }

    public final void LJJJZ(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideoForRotation_set(this.swigCPtr, this, z);
    }

    public final void LJJL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideoForShoot_set(this.swigCPtr, this, z);
    }

    public final void LJJLI(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableRemuxVideoRes_set(this.swigCPtr, this, i);
    }

    public final void LJJLIIIIJ(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableSkipByCheckHash_set(this.swigCPtr, this, z);
    }

    public final void LJJLIIIJ(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableUploadDirectly_set(this.swigCPtr, this, z);
    }

    public final void LJJLIIIJILLIZJL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableUploadingWhileCompile_set(this.swigCPtr, this, z);
    }

    public final void LJJLIIIJJI(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_enableUploadingWhileCompileCancelWriteFile_set(this.swigCPtr, this, z);
    }

    public final void LJJLIIIJLJLI(String str) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_externalSettingsJsonStr_set(this.swigCPtr, this, str);
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_fps_set(this.swigCPtr, this, i);
    }

    public final void LJJLIIJ(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_gopSize_set(this.swigCPtr, this, i);
    }

    public final void LJJLIL(long j) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_hw_video_bps_set(this.swigCPtr, this, j);
    }

    public final void LJJLJ(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_ignoreJsonBitrate_set(this.swigCPtr, this, z);
    }

    public final void LJJLJLI(float f) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_imageQuality_set(this.swigCPtr, this, f);
    }

    public final void LJJLL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_isSupportHWEncoder_set(this.swigCPtr, this, z);
    }

    public final void LJJZ(String str) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mComment_set(this.swigCPtr, this, str);
    }

    public final void LJJZZI(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mCompileSoftInfo_set(this.swigCPtr, this, z);
    }

    public final void LJJZZIII(String str) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mDescription_set(this.swigCPtr, this, str);
    }

    public final void LJL(ArrayList<Integer> arrayList) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_setMKeyFramePoints(this.swigCPtr, this, arrayList);
    }

    public final void LJLI(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mOptRemuxWithCopy_set(this.swigCPtr, this, z);
    }

    public final void LJLIIIL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mReEncodeOpt_set(this.swigCPtr, this, z);
    }

    public final void LJLIIL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mRecordingMp4_set(this.swigCPtr, this, z);
    }

    public final void LJLIL(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mResolutionAlign_set(this.swigCPtr, this, i);
    }

    public final void LJLJJLL(HashMap<String, String> map) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_setMetaMap(this.swigCPtr, this, map);
    }

    public final void LJLJL(long j) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_nremuxBitrate_set(this.swigCPtr, this, j);
    }

    public final void LJLJLJ(Pair<Integer, Integer> pair) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_setOutputSize(this.swigCPtr, this, pair);
    }

    public final void LJLJLLL(String str) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_qualityScoreSequenceId_set(this.swigCPtr, this, str);
    }

    public final void LJLL(long j) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_qualityScoreType_set(this.swigCPtr, this, j);
    }

    public final void LJLLI(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_resizeMode_set(this.swigCPtr, this, i);
    }

    public final void LJLLILLLL(float f) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_resizeX_set(this.swigCPtr, this, f);
    }

    public final void LJLLJ(float f) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_resizeY_set(this.swigCPtr, this, f);
    }

    public final void LJLLL(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_rotate_set(this.swigCPtr, this, i);
    }

    public final void LJLLLL(boolean z) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_softwareDecode_set(this.swigCPtr, this, z);
    }

    public final void LJLLLLLL(float f) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_speed_set(this.swigCPtr, this, f);
    }

    public final void LJLZ(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_swCRF_set(this.swigCPtr, this, i);
    }

    public final void LJZ(long j) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_swMaxrate_set(this.swigCPtr, this, j);
    }

    public final void LJZL(int i) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_swQP_set(this.swigCPtr, this, i);
    }

    public final void LL(Pair<Integer, Integer> pair) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_setWatermarkSize(this.swigCPtr, this, pair);
    }

    public final void LJJJJI(NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_bitrateMode_set(this.swigCPtr, this, nle_encode_bitrate_mode.swigValue());
    }

    public final void LJJJJJL(NLE_COMPILE_TYPE nle_compile_type) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_compileType_set(this.swigCPtr, this, nle_compile_type.swigValue());
    }

    public final void LJJLIIIJJIZ(NLE_ENCODE_PROFILE nle_encode_profile) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_encodeProfile_set(this.swigCPtr, this, nle_encode_profile.swigValue());
    }

    public final void LJJLIIIJL(NLE_ENCODE_STANDARD nle_encode_standard) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_encodeStandard_set(this.swigCPtr, this, nle_encode_standard.swigValue());
    }

    public final void LJLILLLLZI(NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mVideoCompileEncodeSetting_set(this.swigCPtr, this, NLEVideoCompileEncodeSettings.LIZ(nLEVideoCompileEncodeSettings), nLEVideoCompileEncodeSettings);
    }

    public final void LJLJI(NLEVideoInvisibleWatermark nLEVideoInvisibleWatermark) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mVideoInvisibleWatermark_set(this.swigCPtr, this, NLEVideoInvisibleWatermark.LIZJ(nLEVideoInvisibleWatermark), nLEVideoInvisibleWatermark);
    }

    public final void LJLJJI(NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_set(this.swigCPtr, this, NLEVideoCompileEncodeSettings.LIZ(nLEVideoCompileEncodeSettings), nLEVideoCompileEncodeSettings);
    }

    public final void LJLJJL(NLEWatermarkParam nLEWatermarkParam) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_mWatermarkParam_set(this.swigCPtr, this, NLEWatermarkParam.LIZ(nLEWatermarkParam), nLEWatermarkParam);
    }

    public final void LJZI(NLE_ENCODE_PRESET nle_encode_preset) {
        NLEMediaJniJNI.NLEVideoEncodeSettings_swPreset_set(this.swigCPtr, this, nle_encode_preset.swigValue());
    }

    public NLEVideoEncodeSettings(long j, boolean z) {
        this.LIZ = z;
        this.swigCPtr = j;
    }
}
