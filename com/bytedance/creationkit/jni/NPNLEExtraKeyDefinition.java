package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPNLEExtraKeyDefinition {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public static String CUSTOM_INFO_NOT_EDITABLE() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_CUSTOM_INFO_NOT_EDITABLE();
    }

    public static String DYNAMIC_SUMMARY_INFO() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_DYNAMIC_SUMMARY_INFO();
    }

    public static String DYNAMIC_TRANSITION() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_DYNAMIC_TRANSITION();
    }

    public static String ORIGINAL_PRESET_SLOT_ID() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_ORIGINAL_PRESET_SLOT_ID();
    }

    public static String PRESET_BIND_KEY() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_PRESET_BIND_KEY();
    }

    public static String PRESET_VIDEO_TEMPLATE() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_PRESET_VIDEO_TEMPLATE();
    }

    public static String PRE_MVP_WITH_MATTING_ADAPTER() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_PRE_MVP_WITH_MATTING_ADAPTER();
    }

    public static String SCALE_RATIO_FOR_ADAPT_MATTING() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_SCALE_RATIO_FOR_ADAPT_MATTING();
    }

    public static String SLOT_USE_AIGC() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_SLOT_USE_AIGC();
    }

    public static String SPEECH_SPEED() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_SPEECH_SPEED();
    }

    public static String TEMPLATE_RELATIVE_HEIGHT() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TEMPLATE_RELATIVE_HEIGHT();
    }

    public static String TEMPLATE_RELATIVE_WIDTH() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TEMPLATE_RELATIVE_WIDTH();
    }

    public static String TEMPLATE_VIDEO_DURATION() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TEMPLATE_VIDEO_DURATION();
    }

    public static String TIME_CLIP_START_BEFORE_FILL_FRAME() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TIME_CLIP_START_BEFORE_FILL_FRAME();
    }

    public static String TRANSFORM_X_FOR_ADAPT_MATTING() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TRANSFORM_X_FOR_ADAPT_MATTING();
    }

    public static String TRANSFORM_Y_FOR_ADAPT_MATTING() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TRANSFORM_Y_FOR_ADAPT_MATTING();
    }

    public static String TTS_BIND_ID() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TTS_BIND_ID();
    }

    public static String TTS_TIMBRE_ID() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_TTS_TIMBRE_ID();
    }

    public static String UPDATE_CROP_WITH_AIGC_AND_SLOT_CROP() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_UPDATE_CROP_WITH_AIGC_AND_SLOT_CROP();
    }

    public static String VC_ORIGIN_AUDIO_PATH() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_VC_ORIGIN_AUDIO_PATH();
    }

    public static String VC_TIMBRE_ID() {
        return NLEPresetJNI.NPNLEExtraKeyDefinition_VC_TIMBRE_ID();
    }

    public NPNLEExtraKeyDefinition() {
        this(NLEPresetJNI.new_NPNLEExtraKeyDefinition(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPNLEExtraKeyDefinition(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPNLEExtraKeyDefinition nPNLEExtraKeyDefinition) {
        if (nPNLEExtraKeyDefinition == null) {
            return 0L;
        }
        return nPNLEExtraKeyDefinition.swigCPtr;
    }

    public NPNLEExtraKeyDefinition(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
