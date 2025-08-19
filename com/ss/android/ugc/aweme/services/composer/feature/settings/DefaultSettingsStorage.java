package com.ss.android.ugc.aweme.services.composer.feature.settings;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class DefaultSettingsStorage implements ISettingsStorage {
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 539));

    public abstract String getDEFAULT_SETTINGS_REPO();

    private final Keva getKeva() {
        return (Keva) this.keva$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public boolean readBoolean(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getKeva().getBoolean(name, z);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public double readDouble(String name, double d) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getKeva().getDouble(name, d);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public float readFloat(String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getKeva().getFloat(name, f);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public int readInt(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getKeva().getInt(name, i);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public long readLong(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        return getKeva().getLong(name, j);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public void saveBoolean(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        getKeva().storeBoolean(name, z);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public void saveDouble(String name, double d) {
        Intrinsics.checkNotNullParameter(name, "name");
        getKeva().storeDouble(name, d);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public void saveFloat(String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        getKeva().storeFloat(name, f);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public void saveInt(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        getKeva().storeInt(name, i);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public void saveLong(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        getKeva().storeLong(name, j);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public String readString(String name, String defValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String string = getKeva().getString(name, defValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage
    public void saveString(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        getKeva().storeString(name, value);
    }
}
