package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_creation_lora_use_sync_effectIds_whitelist")
/* loaded from: classes2.dex */
public final class ToolAIGCLoraSupportSyncEffectWhiteList {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(446));

    public static List LIZ() {
        return (List) LIZIZ.getValue();
    }
}
