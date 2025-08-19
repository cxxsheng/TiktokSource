package com.bytedance.android.xr.business.ab;

import X.C1824630xTO;
import X.C1824650xTQ;
import X.C1827570xY8;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_voip_on_the_call_opt_settings")
/* loaded from: classes31.dex */
public final class SettingsCallBusyDialogConfig {

    @Group(isDefault = true)
    public static final C1824630xTO LIZ = new C1824630xTO(new C1824650xTQ(new C1827570xY8("确认接听通话", "当前正在观看直播，接听通话会退出当前直播间，是否继续接听", "确认接听", "再想想"), new C1827570xY8("确认发起通话", "当前正在观看直播，发起通话会退出当前直播间，是否继续发起", "继续发起", "再想想")), new C1824650xTQ(new C1827570xY8("确认接听通话", "当前正在通话，接听通话会结束当前通话，是否继续接听", "继续接听", "再想想"), new C1827570xY8("确认发起通话", "当前正在通话，发起通话会结束当前通话，是否继续发起", "继续发起", "再想想")), new C1824650xTQ(new C1827570xY8("确认接听通话", "接听通话会退出当前页，是否继续接听", "继续接听", "再想想"), new C1827570xY8("确认发起通话", "发起通话会退出当前页，是否继续发起", "继续发起", "再想想")), new C1824650xTQ(new C1827570xY8("确认接听通话", "接听电话会退出当前与AI分身的通话，是否继续接听", "继续接听", "再想想"), new C1827570xY8("确认发起通话", "发起通话会退出当前与AI分身的通话，是否继续发起", "继续发起", "再想想")));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(36));

    public static C1824630xTO LIZ() {
        return (C1824630xTO) LIZIZ.getValue();
    }
}
