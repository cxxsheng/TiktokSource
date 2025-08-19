package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@SettingsKey("detail_load_latest_whitelist")
/* loaded from: classes4.dex */
public final class DetailLoadLatestSetting {
    public static final ArrayList<String> LIZ;

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("from_feeds_operate_optimized");
        LIZ = arrayListArrayListOf;
        LIZIZ = arrayListArrayListOf;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(399));
    }
}
