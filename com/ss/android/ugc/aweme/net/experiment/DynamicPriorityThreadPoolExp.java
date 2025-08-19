package com.ss.android.ugc.aweme.net.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_thread_priority_dynamic")
/* loaded from: classes21.dex */
public final class DynamicPriorityThreadPoolExp {

    @Group(isDefault = true, value = "默认配置")
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("/aweme/v2/feed/");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1311));
}
