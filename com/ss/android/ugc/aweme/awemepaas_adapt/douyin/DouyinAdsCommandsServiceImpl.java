package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import X.AbstractC1270940j4L;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IDouyinAdsCommandsService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class DouyinAdsCommandsServiceImpl implements IDouyinAdsCommandsService {
    public static volatile DouyinAdsCommandsServiceImpl LIZ;

    public static DouyinAdsCommandsServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DouyinAdsCommandsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DouyinAdsCommandsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IDouyinAdsCommandsService
    public final List<AbstractC1270940j4L> getCommandList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
