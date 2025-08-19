package com.ss.android.ugc.aweme.feed.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("aweme_detail_action_type_config")
/* loaded from: classes12.dex */
public final class AwemeDetailActionTypeSettings {

    @Group(isDefault = true, value = "默认场景")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("yumme_week_recommend", "yumme_month_author");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(517));
}
