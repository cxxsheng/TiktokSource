package com.ss.android.ugc.aweme.contact.synccontactnames.model;

import X.AnonymousClass1025;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("fans_notice_sync_contact_name_config")
/* loaded from: classes33.dex */
public final class FansNoticeSyncContactNameConfigSetting {

    @Group(isDefault = true, value = "默认")
    public static final AnonymousClass1025 LIZ = new AnonymousClass1025(3, 7, 3, "同步通讯录朋友名字", "查找朋友更方便", "一键同步", "已同步通讯录好友");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(173));

    public static AnonymousClass1025 LIZ() {
        return (AnonymousClass1025) LIZIZ.getValue();
    }
}
