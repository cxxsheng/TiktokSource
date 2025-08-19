package com.ss.android.ugc.aweme.qrcode.experiment;

import X.C21327818Rt;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("scan_code_config_v1")
/* loaded from: classes40.dex */
public final class ScanCodeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(845));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(844));

    public static C21327818Rt LIZ() {
        C21327818Rt c21327818Rt = (C21327818Rt) LIZ.getValue();
        if (c21327818Rt == null) {
            return (C21327818Rt) LIZIZ.getValue();
        }
        return c21327818Rt;
    }
}
