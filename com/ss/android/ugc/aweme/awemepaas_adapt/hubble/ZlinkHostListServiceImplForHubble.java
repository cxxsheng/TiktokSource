package com.ss.android.ugc.aweme.awemepaas_adapt.hubble;

import X.C03PS;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* loaded from: classes12.dex */
public final class ZlinkHostListServiceImplForHubble implements IZlinkHostListService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IZlinkHostListService
    public List<String> getHostList() {
        return ArraysKt___ArraysKt.toList(C03PS.LIZ);
    }
}
