package com.ss.android.vesdk.entities;

/* loaded from: classes30.dex */
public final class VESlamAction {
    public final boolean[] LIZ;
    public final String[] LIZIZ;
    public final VESlamActionType LIZJ;
    public final int[] LIZLLL;

    public enum VESlamActionType {
        DeviceConfig,
        SetInputText,
        NotifyHideKeyBoard,
        SetLanguage
    }

    public VESlamAction(VESlamActionType vESlamActionType, boolean[] zArr, String[] strArr, int[] iArr) {
        this.LIZJ = vESlamActionType;
        this.LIZ = zArr;
        this.LIZIZ = strArr;
        this.LIZLLL = iArr;
    }
}
