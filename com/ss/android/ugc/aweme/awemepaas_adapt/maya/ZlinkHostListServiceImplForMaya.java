package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class ZlinkHostListServiceImplForMaya implements IZlinkHostListService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService
    public List<String> getHostList() {
        return CollectionsKt__CollectionsKt.arrayListOf("duoshan.zlinkurl.cn", "duoshann.ugurl.cn");
    }
}
