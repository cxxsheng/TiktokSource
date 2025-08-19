package com.ss.android.ugc.aweme.im.abtest;

import X.C0FEA;
import X.C1726910uvm;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_activity_config_key")
/* loaded from: classes29.dex */
public final class ImGroupActivitySetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1726910uvm LIZ;
    public static final Lazy LIZIZ;

    public static C1726910uvm LIZ() {
        return (C1726910uvm) LIZIZ.getValue();
    }

    static {
        C1726910uvm c1726910uvm = new C1726910uvm();
        c1726910uvm.LJI(C0FEA.LIZ(R.string.__res_0x7f1148b3));
        c1726910uvm.LJIIIIZZ(C0FEA.LIZ(R.string.__res_0x7f113fdc));
        c1726910uvm.LJII(C0FEA.LIZ(R.string.__res_0x7f113ba1));
        LIZ = c1726910uvm;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(ReportExperiment.MASK_REPORT));
    }
}
