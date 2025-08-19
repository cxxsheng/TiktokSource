package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_pull_user_msg_sampling")
/* loaded from: classes.dex */
public final class GetUserRequestMsgSampleSetting {
    public static final GetUserRequestMsgSampleSetting INSTANCE = new GetUserRequestMsgSampleSetting();

    @Group(isDefault = true, value = "默认采样")
    public static final double DEFAULT = 0.001d;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((GetUserRequestMsgSampleSetting$value$2) new Function0<Double>() { // from class: com.bytedance.ies.im.core.opt.GetUserRequestMsgSampleSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Double invoke() {
            return Double.valueOf(SettingsManager.getInstance().getDoubleValue("im_pull_user_msg_sampling", 0.001d));
        }
    });

    public final double getDEFAULT() {
        return DEFAULT;
    }

    public final double getValue() {
        return ((Number) value$delegate.getValue()).doubleValue();
    }
}
