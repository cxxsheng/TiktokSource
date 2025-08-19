package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C01JQ;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("aweme_homepage_reach_key_block_request_if_scenes_invalid_config")
/* loaded from: classes.dex */
public final class MsgReachBlockRequestByAllScenesExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C01JQ LIZ = new C01JQ(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MsgReachBlockRequestByAllScenesExp$value$2) new Function0<C01JQ>() { // from class: com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBlockRequestByAllScenesExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01JQ invoke() {
            ABManager aBManager = ABManager.getInstance();
            C01JQ c01jq = MsgReachBlockRequestByAllScenesExp.LIZ;
            C01JQ c01jq2 = (C01JQ) aBManager.getValueSafely(true, "aweme_homepage_reach_key_block_request_if_scenes_invalid_config", 31744, C01JQ.class, c01jq);
            if (c01jq2 != null) {
                return c01jq2;
            }
            return c01jq;
        }
    });
}
