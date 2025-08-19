package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_newcomer_report_copywriting")
/* loaded from: classes29.dex */
public final class SettingNewMemberReportCopyWritting {

    @Group(isDefault = true, value = "online")
    public static final NewMemberReportCopyWrittingConfig LIZ;
    public static final Lazy LIZIZ;

    public static NewMemberReportCopyWrittingConfig LIZ() {
        return (NewMemberReportCopyWrittingConfig) LIZIZ.getValue();
    }

    static {
        NewMemberReportCopyWrittingConfig newMemberReportCopyWrittingConfig = new NewMemberReportCopyWrittingConfig();
        newMemberReportCopyWrittingConfig.setReportList(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"大家好～", "朋友们好，"}));
        newMemberReportCopyWrittingConfig.setWelcomeList(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"欢迎欢迎～", "欢迎新朋友进群！", "欢迎！"}));
        LIZ = newMemberReportCopyWrittingConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(280));
    }
}
