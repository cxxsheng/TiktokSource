package com.ss.android.ugc.aweme.im.abtest;

import X.C15LD;
import X.C15LE;
import X.C501100JeD;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("im_chatting_status_popup_settings")
/* loaded from: classes38.dex */
public final class ImPresentStateConfig {

    @Group(isDefault = true, value = "默认开启")
    public static final C15LE LIZ = new C15LE(new C15LD(ResUtilKt.getString(R.string.__res_0x7f111308), ResUtilKt.getString(R.string.__res_0x7f111306), ResUtilKt.getString(R.string.__res_0x7f111305)), new C501100JeD(ResUtilKt.getString(R.string.__res_0x7f111308), ResUtilKt.getString(R.string.__res_0x7f111307), ResUtilKt.getString(R.string.__res_0x7f118395)));

    public static C15LE LIZ() {
        return (C15LE) LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS340S0000000_42.get$arr$(129)).getValue();
    }
}
