package com.tt.miniapp.component.nativeview.liveplayer.bean;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LivePlayerModelUpdater {
    public static final LivePlayerModelUpdater INSTANCE = new LivePlayerModelUpdater();

    public final void updateModel(LivePlayerModel oldModel, LivePlayerModel newModel) {
        Intrinsics.checkNotNullParameter(oldModel, "oldModel");
        Intrinsics.checkNotNullParameter(newModel, "newModel");
        boolean z = newModel.hasHidden;
        if (z) {
            oldModel.hidden = newModel.hidden;
            oldModel.hasHidden = z;
        }
        boolean z2 = newModel.hasZIndex;
        if (z2) {
            oldModel.zIndex = newModel.zIndex;
            oldModel.hasZIndex = z2;
        }
        boolean z3 = newModel.hasSrc;
        if (z3) {
            oldModel.src = newModel.src;
            oldModel.hasSrc = z3;
        }
        boolean z4 = newModel.hasAutoplay;
        if (z4) {
            oldModel.autoplay = newModel.autoplay;
            oldModel.hasAutoplay = z4;
        }
        boolean z5 = newModel.hasOrientation;
        if (z5) {
            oldModel.orientation = newModel.orientation;
            oldModel.hasOrientation = z5;
        }
        boolean z6 = newModel.hasPosition;
        if (z6) {
            oldModel.position = newModel.position;
            oldModel.hasPosition = z6;
        }
        boolean z7 = newModel.hasMuted;
        if (z7) {
            oldModel.hasMuted = z7;
            oldModel.muted = newModel.muted;
        }
        boolean z8 = newModel.hasObjectFit;
        if (z8) {
            oldModel.hasObjectFit = z8;
            oldModel.objectFit = newModel.objectFit;
        }
        boolean z9 = newModel.hasFixed;
        if (z9) {
            oldModel.hasFixed = z9;
            oldModel.fixed = newModel.fixed;
        }
        boolean z10 = newModel.hasSignature;
        if (z10) {
            oldModel.hasSignature = z10;
            oldModel.signature = newModel.signature;
        }
        boolean z11 = newModel.hasShowCastingButton;
        if (z11) {
            oldModel.hasShowCastingButton = z11;
            oldModel.showCastingButton = newModel.showCastingButton;
        }
        boolean z12 = newModel.hasShowLoading;
        if (z12) {
            oldModel.hasShowLoading = z12;
            oldModel.showLoading = newModel.showLoading;
        }
        oldModel.data = newModel.data;
    }
}
