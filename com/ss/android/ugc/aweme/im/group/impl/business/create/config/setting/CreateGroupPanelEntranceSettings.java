package com.ss.android.ugc.aweme.im.group.impl.business.create.config.setting;

import X.C958590awY;
import X.C958710awk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("create_group_panel_function_settings")
/* loaded from: classes17.dex */
public final class CreateGroupPanelEntranceSettings {
    public static final C958710awk LIZ;

    @Group(isDefault = true)
    public static final C958710awk LIZIZ;
    public static final Lazy LIZJ;

    static {
        C958710awk c958710awk = new C958710awk(new C958590awY("创建公开群", "用于粉丝与兴趣交流，可公开展示"), new C958590awY("面对面建群", "与朋友面对面输入暗号建群"));
        LIZ = c958710awk;
        LIZIZ = c958710awk;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(676));
    }
}
