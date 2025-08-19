package com.ss.android.ugc.aweme.familiar.service;

import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes24.dex */
public final class BrandService implements IBrandService {
    public static final BrandService INSTANCE = new BrandService();
    public static final Map<String, String> LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("{social_brand}", "时刻"));
    public static final Map<String, String> LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("{social_brand}", "日常"));
    public final /* synthetic */ IBrandService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public final String getString(int i) {
        return this.LIZ.getString(i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public final String getString(int i, Map<String, String> map) {
        return this.LIZ.getString(i, map);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public String getString(String str) {
        return this.LIZ.getString(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IBrandService
    public final String getString(String str, Map<String, String> map) {
        return this.LIZ.getString(str, map);
    }

    public BrandService() {
        IBrandService iBrandServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBrandService.class, false);
        if (serviceFromMap != null) {
            iBrandServiceLIZ = (IBrandService) serviceFromMap;
        } else {
            iBrandServiceLIZ = BrandServiceImpl.LIZ();
        }
        this.LIZ = iBrandServiceLIZ;
    }
}
