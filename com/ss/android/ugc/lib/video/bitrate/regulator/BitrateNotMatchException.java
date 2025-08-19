package com.ss.android.ugc.lib.video.bitrate.regulator;

/* loaded from: classes36.dex */
public class BitrateNotMatchException extends Exception {
    public final int code;
    public ShiftInfo shiftInfo;

    public int getCode() {
        return this.code;
    }

    public ShiftInfo getShiftInfo() {
        return this.shiftInfo;
    }

    public void setShiftInfo(ShiftInfo shiftInfo) {
        this.shiftInfo = shiftInfo;
    }

    public BitrateNotMatchException(int i, String str) {
        super(str);
        this.code = i;
    }
}
