package com.ss.android.ugc.aweme.im.abtest;

import X.C0L1A;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.client.IMEnum;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("im_file_message_config_android")
/* loaded from: classes5.dex */
public final class SettingsFileMessageConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C0L1A LIZ = new C0L1A(9, 10485760, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(IMEnum.ConversationType.SINGLE_CHAT), Integer.valueOf(IMEnum.ConversationType.GROUP_CHAT)}), 600000, 259200000, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"doc", "docx", "xls", "xlsx", "csv", "ppt", "pptx", "pdf"}), true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 104}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(175));

    public static C0L1A LIZ() {
        return (C0L1A) LIZIZ.getValue();
    }

    public static boolean LIZIZ(int i) {
        return LIZ().LJFF().contains(Integer.valueOf(i));
    }
}
