package com.ss.android.ugc.aweme.im.streak.pet.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class PetElfAdapterFoldPadDeviceConfig {

    @SerializedName("enable_adapter_pet_float_window")
    public final boolean enableAdapterPetFloatWindow;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableAdapterPetFloatWindow)};
    }

    public final PetElfAdapterFoldPadDeviceConfig copy(boolean z) {
        return new PetElfAdapterFoldPadDeviceConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PetElfAdapterFoldPadDeviceConfig) {
            return CheckNpe.checkEqual(((PetElfAdapterFoldPadDeviceConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PetElfAdapterFoldPadDeviceConfig:%s", getObjects());
    }

    public final boolean getEnableAdapterPetFloatWindow() {
        return this.enableAdapterPetFloatWindow;
    }

    public PetElfAdapterFoldPadDeviceConfig() {
        this(true);
    }

    public PetElfAdapterFoldPadDeviceConfig(boolean z) {
        this.enableAdapterPetFloatWindow = z;
    }
}
