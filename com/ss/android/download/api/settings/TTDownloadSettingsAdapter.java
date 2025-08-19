package com.ss.android.download.api.settings;

import X.InterfaceC19567611aJ;
import X.InterfaceC19585311dA;
import com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class TTDownloadSettingsAdapter extends AbsGsonModelSettingsAdapter<TTDownloadSettingsModel> {
    public static final TTDownloadSettingsAdapter INSTANCE = new TTDownloadSettingsAdapter();

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public String getSettingsKey() {
        return "bda_download_settings_android";
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public Class<TTDownloadSettingsModel> getSettingsModelClass() {
        return TTDownloadSettingsModel.class;
    }

    @Override // com.bytedance.android.ad.sdk.api.settings.AbsGsonModelSettingsAdapter
    public InterfaceC19585311dA obtainSettingsManager() {
        InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(InterfaceC19567611aJ.class));
        if (interfaceC19567611aJ != null) {
            return interfaceC19567611aJ.LIZ();
        }
        return null;
    }
}
