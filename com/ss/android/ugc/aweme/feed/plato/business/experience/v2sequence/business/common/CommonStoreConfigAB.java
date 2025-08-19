package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@ABKey("fanta_common_store_config")
/* loaded from: classes.dex */
public final class CommonStoreConfigAB {

    @Group(isDefault = true, value = "default")
    public static final CommonStoreConfigData LIZ = new CommonStoreConfigData(MapsKt__MapsKt.emptyMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CommonStoreConfigAB$configs$2) new Function0<List<? extends SceneStoreConfig>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common.CommonStoreConfigAB$configs$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends SceneStoreConfig> invoke() {
            ABManager aBManager = ABManager.getInstance();
            CommonStoreConfigData commonStoreConfigData = CommonStoreConfigAB.LIZ;
            CommonStoreConfigData commonStoreConfigData2 = (CommonStoreConfigData) aBManager.getValueSafely(true, "fanta_common_store_config", 31744, CommonStoreConfigData.class, commonStoreConfigData);
            if (commonStoreConfigData2 == null) {
                CommonStoreConfigData commonStoreConfigData3 = CommonStoreConfigAB.LIZ;
            } else {
                commonStoreConfigData = commonStoreConfigData2;
            }
            return CollectionsKt___CollectionsKt.toList(commonStoreConfigData.getConfigMap().values());
        }
    });
}
