package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerConfig {

    @SerializedName("audio_focus_refactor")
    public final boolean audioFocusRefactor;

    @SerializedName("audio_room_optimize")
    public final boolean audioRoomOptimize;

    @SerializedName("bpea_enable")
    public final boolean bpeaEnable;

    @SerializedName("check_stream_data_valid")
    public final boolean checkStreamDataValid;

    @SerializedName("enable_network_operate_code_opt")
    public boolean enableNetworkOperateCodeOpt;

    @SerializedName("enable_network_utils_opt")
    public boolean enableNetworkUtilsOpt;

    @SerializedName("enadble_re_pullstream")
    public final boolean enableRePullStream;

    @SerializedName("extra_surface")
    public final boolean extraSurface;

    @SerializedName("extra_surface_rounded_corner")
    public final boolean extraSurfaceRoundedCorner;

    @SerializedName("fg_not_response_audio_focus")
    public final boolean fgNotResponseAudioFocus;

    @SerializedName("fix_background_mute")
    public final boolean fixBackgroundMute;

    @SerializedName("fix_ex_black_screen")
    public final boolean fixExBlackScreen;

    @SerializedName("fix_observer_mem_leak")
    public final boolean fixObserverMemLeak;

    @SerializedName("fix_resolution_init")
    public final boolean fixResolutionInit;

    @SerializedName("fix_search_extra_view")
    public final boolean fixSearchExtraView;

    @SerializedName("fix_surface_callback_is_null_for_reuse_after_release")
    public boolean fixSurfaceCallbackIsNullForReuseAfterRelease;

    @SerializedName("fix_surface_view_clear_when_bind")
    public boolean fixSurfaceViewCLearWhenBind;

    @SerializedName("fold_screen_adapter")
    public final boolean foldScreenAdapt;

    @SerializedName("fold_screen_adapter_v2")
    public final boolean foldScreenAdaptV2;

    @SerializedName("pre_create_surface")
    public final boolean preCreateSurface;

    @SerializedName("print_call_stack")
    public boolean printCallStack;

    @SerializedName("remove_client_when_stop")
    public final boolean removeClientWhenStop;

    @SerializedName("repeat_pull_stream_fix")
    public final boolean repeatPullStreamFix;

    @SerializedName("vr_enable")
    public boolean vrEnable;

    public final boolean getAudioFocusRefactor() {
        return this.audioFocusRefactor;
    }

    public final boolean getAudioRoomOptimize() {
        return this.audioRoomOptimize;
    }

    public final boolean getBpeaEnable() {
        return this.bpeaEnable;
    }

    public final boolean getCheckStreamDataValid() {
        return this.checkStreamDataValid;
    }

    public final boolean getEnableNetworkOperateCodeOpt() {
        return this.enableNetworkOperateCodeOpt;
    }

    public final boolean getEnableNetworkUtilsOpt() {
        return this.enableNetworkUtilsOpt;
    }

    public final boolean getEnableRePullStream() {
        return this.enableRePullStream;
    }

    public final boolean getExtraSurface() {
        return this.extraSurface;
    }

    public final boolean getExtraSurfaceRoundedCorner() {
        return this.extraSurfaceRoundedCorner;
    }

    public final boolean getFgNotResponseAudioFocus() {
        return this.fgNotResponseAudioFocus;
    }

    public final boolean getFixBackgroundMute() {
        return this.fixBackgroundMute;
    }

    public final boolean getFixExBlackScreen() {
        return this.fixExBlackScreen;
    }

    public final boolean getFixObserverMemLeak() {
        return this.fixObserverMemLeak;
    }

    public final boolean getFixResolutionInit() {
        return this.fixResolutionInit;
    }

    public final boolean getFixSearchExtraView() {
        return this.fixSearchExtraView;
    }

    public final boolean getFixSurfaceCallbackIsNullForReuseAfterRelease() {
        return this.fixSurfaceCallbackIsNullForReuseAfterRelease;
    }

    public final boolean getFixSurfaceViewCLearWhenBind() {
        return this.fixSurfaceViewCLearWhenBind;
    }

    public final boolean getFoldScreenAdapt() {
        return this.foldScreenAdapt;
    }

    public final boolean getFoldScreenAdaptV2() {
        return this.foldScreenAdaptV2;
    }

    public final boolean getPreCreateSurface() {
        return this.preCreateSurface;
    }

    public final boolean getPrintCallStack() {
        return this.printCallStack;
    }

    public final boolean getRemoveClientWhenStop() {
        return this.removeClientWhenStop;
    }

    public final boolean getRepeatPullStreamFix() {
        return this.repeatPullStreamFix;
    }

    public final boolean getVrEnable() {
        return this.vrEnable;
    }

    public PlayerConfig() {
        this(true, true, false, true, false, true, true, true, true, true, true, true, true, false, true, false, true, true, true, true, true, false, true, false);
    }

    public final void setEnableNetworkOperateCodeOpt(boolean z) {
        this.enableNetworkOperateCodeOpt = z;
    }

    public final void setEnableNetworkUtilsOpt(boolean z) {
        this.enableNetworkUtilsOpt = z;
    }

    public final void setFixSurfaceCallbackIsNullForReuseAfterRelease(boolean z) {
        this.fixSurfaceCallbackIsNullForReuseAfterRelease = z;
    }

    public final void setFixSurfaceViewCLearWhenBind(boolean z) {
        this.fixSurfaceViewCLearWhenBind = z;
    }

    public final void setPrintCallStack(boolean z) {
        this.printCallStack = z;
    }

    public final void setVrEnable(boolean z) {
        this.vrEnable = z;
    }

    public PlayerConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24) {
        this.enableRePullStream = z;
        this.audioFocusRefactor = z2;
        this.printCallStack = z3;
        this.foldScreenAdapt = z4;
        this.foldScreenAdaptV2 = z5;
        this.removeClientWhenStop = z6;
        this.repeatPullStreamFix = z7;
        this.checkStreamDataValid = z8;
        this.fixObserverMemLeak = z9;
        this.fixBackgroundMute = z10;
        this.fixExBlackScreen = z11;
        this.fixResolutionInit = z12;
        this.audioRoomOptimize = z13;
        this.extraSurface = z14;
        this.extraSurfaceRoundedCorner = z15;
        this.preCreateSurface = z16;
        this.bpeaEnable = z17;
        this.fixSearchExtraView = z18;
        this.fgNotResponseAudioFocus = z19;
        this.vrEnable = z20;
        this.enableNetworkUtilsOpt = z21;
        this.enableNetworkOperateCodeOpt = z22;
        this.fixSurfaceViewCLearWhenBind = z23;
        this.fixSurfaceCallbackIsNullForReuseAfterRelease = z24;
    }
}
