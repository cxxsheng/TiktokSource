package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.cast.entity.play.ResolutionInfo;

/* loaded from: classes50.dex */
public interface ICastSourceUIResolutionCallback {

    public static final class DefaultImpls {
        public static void onResolutionPanelDismiss(ICastSourceUIResolutionCallback iCastSourceUIResolutionCallback) {
        }

        public static void onResolutionPanelShow(ICastSourceUIResolutionCallback iCastSourceUIResolutionCallback) {
        }
    }

    boolean changeResolution(ResolutionInfo resolutionInfo);

    void onResolutionPanelDismiss();

    void onResolutionPanelShow();
}
