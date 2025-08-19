package com.ss.android.ugc.aweme.cert.settings;

import X.C491001ov;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("cert_face_cycle_ui_config")
/* loaded from: classes.dex */
public final class CertFaceCycleUiSettings {

    @Group
    public static final C491001ov LIZ = new C491001ov(CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CertFaceCycleUiSettings$config$2) new Function0<C491001ov>() { // from class: com.ss.android.ugc.aweme.cert.settings.CertFaceCycleUiSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C491001ov invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C491001ov c491001ov = CertFaceCycleUiSettings.LIZ;
            C491001ov c491001ov2 = (C491001ov) settingsManager.getValueSafely("cert_face_cycle_ui_config", C491001ov.class, c491001ov);
            if (c491001ov2 != null) {
                return c491001ov2;
            }
            return c491001ov;
        }
    });
}
