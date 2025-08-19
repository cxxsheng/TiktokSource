package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.StrangerMsgPullReasonConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_stranger_pull_param_opt")
/* loaded from: classes.dex */
public final class ImSdkStrangerMsgPullExperiments {
    public static final ImSdkStrangerMsgPullExperiments INSTANCE = new ImSdkStrangerMsgPullExperiments();

    @Group(isDefault = true)
    public static final StrangerMsgPullReasonConfig DEFAULT = new StrangerMsgPullReasonConfig(false, CollectionsKt__CollectionsKt.arrayListOf(0, 3, 4));
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy((ImSdkStrangerMsgPullExperiments$config$2) new Function0<StrangerMsgPullReasonConfig>() { // from class: com.bytedance.ies.im.core.exp.ImSdkStrangerMsgPullExperiments$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ StrangerMsgPullReasonConfig invoke() {
            ABManager aBManager = ABManager.getInstance();
            StrangerMsgPullReasonConfig strangerMsgPullReasonConfig = ImSdkStrangerMsgPullExperiments.DEFAULT;
            StrangerMsgPullReasonConfig strangerMsgPullReasonConfig2 = (StrangerMsgPullReasonConfig) aBManager.getValueSafely(true, "im_stranger_pull_param_opt", 31744, StrangerMsgPullReasonConfig.class, strangerMsgPullReasonConfig);
            if (strangerMsgPullReasonConfig2 != null) {
                return strangerMsgPullReasonConfig2;
            }
            return strangerMsgPullReasonConfig;
        }
    });

    public final StrangerMsgPullReasonConfig getConfig() {
        return (StrangerMsgPullReasonConfig) config$delegate.getValue();
    }
}
