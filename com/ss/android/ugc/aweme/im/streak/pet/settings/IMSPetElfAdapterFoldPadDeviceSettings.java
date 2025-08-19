package com.ss.android.ugc.aweme.im.streak.pet.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("im_pet_elf_adapter_fold_pad_device_settings")
/* loaded from: classes45.dex */
public final class IMSPetElfAdapterFoldPadDeviceSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final PetElfAdapterFoldPadDeviceConfig LIZ = new PetElfAdapterFoldPadDeviceConfig(true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(622));

    public static boolean LIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if ((platformAbility.getPad().isFoldDevice() || platformAbility.getPad().isPad()) && ((PetElfAdapterFoldPadDeviceConfig) LIZIZ.getValue()).getEnableAdapterPetFloatWindow()) {
            return true;
        }
        return false;
    }
}
