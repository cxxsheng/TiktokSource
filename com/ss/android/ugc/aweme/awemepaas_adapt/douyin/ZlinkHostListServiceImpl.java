package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class ZlinkHostListServiceImpl implements IZlinkHostListService {
    public static volatile ZlinkHostListServiceImpl LIZ;

    public static ZlinkHostListServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ZlinkHostListServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ZlinkHostListServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService
    public final List<String> getHostList() {
        return CollectionsKt__CollectionsKt.arrayListOf("z.douyin.com", "n.douyin.com", "z.activity-wbsj.com", "m.activity-wbsj.com");
    }
}
