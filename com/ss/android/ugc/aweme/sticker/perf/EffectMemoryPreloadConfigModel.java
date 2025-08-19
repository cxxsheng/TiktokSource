package com.ss.android.ugc.aweme.sticker.perf;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes9.dex */
public final class EffectMemoryPreloadConfigModel {

    @SerializedName("allow_release_memory")
    public boolean allowReleaseMemory;

    @SerializedName("enable_block_same_preload")
    public boolean enableBlockSamePreload;

    @SerializedName("enable_fast_cancel")
    public boolean enableFastCancel;

    @SerializedName("enable_not_start_preload_when_fast_switch")
    public boolean enableNotStartPreloadWhenFastSwitch;

    @SerializedName("enable_preload_on_click")
    public boolean enablePreloadOnClick;

    @SerializedName("panel_first_preload")
    public boolean panelFirstPreload;

    @SerializedName("record_same_preload")
    public boolean recordSamePreload;

    @SerializedName("enable_use_alog")
    public boolean enableUseALog = true;

    @SerializedName("enable_check_exist_after_download")
    public boolean enableCheckExistAfterDownload = true;

    @SerializedName("enable_cancel_change_status")
    public boolean enableCancelChangeStatus = true;

    @SerializedName("start_preload_delay_after_first_frame")
    public int startPreloadDelayAfterFirstFrame = -1;

    @SerializedName("enable_preload_right_one")
    public boolean enablePreloadRightOne = true;

    @SerializedName("min_device_memory_all_mb")
    public int minDeviceMemoryAllMB = -1;

    @SerializedName("min_device_memory_free_mb")
    public int minDeviceMemoryFreeMB = -1;

    @SerializedName("min_fps")
    public float minFps = -1.0f;

    @SerializedName("effect_available_memory")
    public int effectAvailableMemory = UserPublishActiveness.INVALID_VALUE;

    @SerializedName("effect_memory_capacity")
    public int effectMemoryCapacity = UserPublishActiveness.INVALID_VALUE;

    public final boolean getAllowReleaseMemory() {
        return this.allowReleaseMemory;
    }

    public final int getEffectAvailableMemory() {
        return this.effectAvailableMemory;
    }

    public final int getEffectMemoryCapacity() {
        return this.effectMemoryCapacity;
    }

    public final boolean getEnableBlockSamePreload() {
        return this.enableBlockSamePreload;
    }

    public final boolean getEnableCancelChangeStatus() {
        return this.enableCancelChangeStatus;
    }

    public final boolean getEnableCheckExistAfterDownload() {
        return this.enableCheckExistAfterDownload;
    }

    public final boolean getEnableFastCancel() {
        return this.enableFastCancel;
    }

    public final boolean getEnableNotStartPreloadWhenFastSwitch() {
        return this.enableNotStartPreloadWhenFastSwitch;
    }

    public final boolean getEnablePreloadOnClick() {
        return this.enablePreloadOnClick;
    }

    public final boolean getEnablePreloadRightOne() {
        return this.enablePreloadRightOne;
    }

    public final boolean getEnableUseALog() {
        return this.enableUseALog;
    }

    public final int getMinDeviceMemoryAllMB() {
        return this.minDeviceMemoryAllMB;
    }

    public final int getMinDeviceMemoryFreeMB() {
        return this.minDeviceMemoryFreeMB;
    }

    public final float getMinFps() {
        return this.minFps;
    }

    public final boolean getPanelFirstPreload() {
        return this.panelFirstPreload;
    }

    public final boolean getRecordSamePreload() {
        return this.recordSamePreload;
    }

    public final int getStartPreloadDelayAfterFirstFrame() {
        return this.startPreloadDelayAfterFirstFrame;
    }

    public final void setAllowReleaseMemory(boolean z) {
        this.allowReleaseMemory = z;
    }

    public final void setEffectAvailableMemory(int i) {
        this.effectAvailableMemory = i;
    }

    public final void setEffectMemoryCapacity(int i) {
        this.effectMemoryCapacity = i;
    }

    public final void setEnableBlockSamePreload(boolean z) {
        this.enableBlockSamePreload = z;
    }

    public final void setEnableCancelChangeStatus(boolean z) {
        this.enableCancelChangeStatus = z;
    }

    public final void setEnableCheckExistAfterDownload(boolean z) {
        this.enableCheckExistAfterDownload = z;
    }

    public final void setEnableFastCancel(boolean z) {
        this.enableFastCancel = z;
    }

    public final void setEnableNotStartPreloadWhenFastSwitch(boolean z) {
        this.enableNotStartPreloadWhenFastSwitch = z;
    }

    public final void setEnablePreloadOnClick(boolean z) {
        this.enablePreloadOnClick = z;
    }

    public final void setEnablePreloadRightOne(boolean z) {
        this.enablePreloadRightOne = z;
    }

    public final void setEnableUseALog(boolean z) {
        this.enableUseALog = z;
    }

    public final void setMinDeviceMemoryAllMB(int i) {
        this.minDeviceMemoryAllMB = i;
    }

    public final void setMinDeviceMemoryFreeMB(int i) {
        this.minDeviceMemoryFreeMB = i;
    }

    public final void setMinFps(float f) {
        this.minFps = f;
    }

    public final void setPanelFirstPreload(boolean z) {
        this.panelFirstPreload = z;
    }

    public final void setRecordSamePreload(boolean z) {
        this.recordSamePreload = z;
    }

    public final void setStartPreloadDelayAfterFirstFrame(int i) {
        this.startPreloadDelayAfterFirstFrame = i;
    }
}
