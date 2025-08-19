package com.ss.android.ugc.aweme.account.business.popview;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("sub_account_backup_dialog")
/* loaded from: classes13.dex */
public final class SubAccountBackupDialogSettings {

    @Group(isDefault = true, value = "default")
    public static final SubAccountConfigData LIZ = new SubAccountConfigData(false, "手机号绑定", "根据相关法律法规要求，辅助手机号关联功能即将下线，为保障你后续正常登录使用，请尽快绑定新的常用手机号。", 0, 0, false, "辅助手机号解绑", "根据相关法律法规要求，辅助手机号相关功能即将下线。平台建议你解绑当前帐号所绑定的辅助手机号", "。", 0, 0, "绑定常用手机号", "当前帐号仅绑定辅助手机号，基于法律法规要求，请尽快绑定常用手机号。", "辅助手机号解绑", "辅助手机号相关功能即将下线。平台建议你解绑当前帐号所绑定的辅助手机号", "。");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(ReportExperiment.MASK_REPORT));

    public static SubAccountConfigData LIZ() {
        return (SubAccountConfigData) LIZIZ.getValue();
    }
}
