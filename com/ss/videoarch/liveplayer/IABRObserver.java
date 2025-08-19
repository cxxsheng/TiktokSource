package com.ss.videoarch.liveplayer;

/* loaded from: classes3.dex */
public interface IABRObserver {

    public enum SwitchPermissionRequestResult {
        APPROVED,
        REJECTED_FOR_FIXED_RESOLUTION,
        REJECTED_FOR_FIXED_SUGGESTED_RESOLUTION_INVALID
    }

    void LJFF(q qVar, v vVar, v vVar2);

    SwitchPermissionRequestResult LJIILIIL(q qVar, v vVar, v vVar2);
}
