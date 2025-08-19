package com.ss.android.ugc.effectmanager.effect.model;

/* loaded from: classes24.dex */
public final class EffectBeanAb {
    public static final EffectBeanAb INSTANCE = new EffectBeanAb();
    public static boolean isFixEffectParcelRequirements = true;
    public static boolean isFixEffectParcelTypes = true;
    public static boolean isFixEffectModelNames = true;

    public final boolean isFixEffectModelNames() {
        return isFixEffectModelNames;
    }

    public final boolean isFixEffectParcelRequirements() {
        return isFixEffectParcelRequirements;
    }

    public final boolean isFixEffectParcelTypes() {
        return isFixEffectParcelTypes;
    }

    public final void setFixEffectModelNames(boolean z) {
        isFixEffectModelNames = z;
    }

    public final void setFixEffectParcelRequirements(boolean z) {
        isFixEffectParcelRequirements = z;
    }

    public final void setFixEffectParcelTypes(boolean z) {
        isFixEffectParcelTypes = z;
    }
}
