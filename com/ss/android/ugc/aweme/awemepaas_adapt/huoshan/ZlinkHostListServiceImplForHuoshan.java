package com.ss.android.ugc.aweme.awemepaas_adapt.huoshan;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class ZlinkHostListServiceImplForHuoshan implements IZlinkHostListService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService
    public List<String> getHostList() {
        return CollectionsKt__CollectionsKt.arrayListOf("z.douyin.com", "h.activity-wbsj.com", "m.activity-wbsj.com");
    }
}
