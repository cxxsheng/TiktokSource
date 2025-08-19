package com.ss.android.ugc.aweme.shortvideo.ui.component;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class RecordPermissionStates implements State {
    public final boolean allPermissionGrantedState;
    public final boolean audioPermissionState;
    public final boolean cameraPermissionState;
    public final boolean externalStoragePermissionState;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.cameraPermissionState), Boolean.valueOf(this.audioPermissionState), Boolean.valueOf(this.externalStoragePermissionState), Boolean.valueOf(this.allPermissionGrantedState)};
    }

    public final RecordPermissionStates copy(boolean z, boolean z2, boolean z3, boolean z4) {
        return new RecordPermissionStates(z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordPermissionStates) {
            return CheckNpe.checkEqual(((RecordPermissionStates) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordPermissionStates:%s,%s,%s,%s", getObjects());
    }

    public final boolean getAllPermissionGrantedState() {
        return this.allPermissionGrantedState;
    }

    public final boolean getAudioPermissionState() {
        return this.audioPermissionState;
    }

    public final boolean getCameraPermissionState() {
        return this.cameraPermissionState;
    }

    public final boolean getExternalStoragePermissionState() {
        return this.externalStoragePermissionState;
    }

    public RecordPermissionStates() {
        this(false, false, false, false);
    }

    public RecordPermissionStates(boolean z, boolean z2, boolean z3, boolean z4) {
        this.cameraPermissionState = z;
        this.audioPermissionState = z2;
        this.externalStoragePermissionState = z3;
        this.allPermissionGrantedState = z4;
    }
}
