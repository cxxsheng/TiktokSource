package com.ss.android.ugc.aweme.cert.settings;

import X.C393501Yc;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("cert_upload_fail_video")
/* loaded from: classes.dex */
public final class CertUploadFailVideoSettings {

    @Group
    public static final C393501Yc LIZ = new C393501Yc(new ArrayList());
    public static final Lazy LIZIZ;
    public static final ArrayList<String> LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((CertUploadFailVideoSettings$value$2) new Function0<C393501Yc>() { // from class: com.ss.android.ugc.aweme.cert.settings.CertUploadFailVideoSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C393501Yc invoke() {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C393501Yc c393501Yc = CertUploadFailVideoSettings.LIZ;
                C393501Yc c393501Yc2 = (C393501Yc) settingsManager.getValueSafely("cert_upload_fail_video", C393501Yc.class, c393501Yc);
                if (c393501Yc2 != null) {
                    return c393501Yc2;
                }
                return c393501Yc;
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C393501Yc) lazy.getValue()).LIZ();
    }
}
