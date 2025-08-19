package com.ss.android.ugc.aweme.video.util;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter;
import com.ss.android.ugc.aweme.player.sdk.util.DataFilter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ItemSettleFilterImpl implements ItemSettleFilter {
    public final IAwemeService awemeService = AwemeService.LJIJI();
    public final DataFilter<Integer> dataFilter;
    public final ConcurrentHashMap<String, Boolean> map;

    public ItemSettleFilterImpl() {
        String pagerSlideOptTypeList = PlayerSettingCenter.getPagerSlideOptTypeList();
        Function1<String, Integer> transform = DataFilter.LIZJ;
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.dataFilter = new DataFilter<>(pagerSlideOptTypeList, transform);
        this.map = new ConcurrentHashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter
    public boolean isEnable(String str) {
        int i = this.dataFilter.LIZ;
        boolean zContains = true;
        if (i == 1) {
            return true;
        }
        if (i == 0 || this.awemeService == null || str == null || str.length() == 0) {
            return false;
        }
        if (this.map.contains(str)) {
            Boolean bool = this.map.get(str);
            if (bool != null) {
                return bool.booleanValue();
            }
            return ItemSettleFilter.CC.$default$isEnable(this, str);
        }
        Aweme awemeById = this.awemeService.getAwemeById(str);
        if (awemeById == null) {
            return false;
        }
        DataFilter<Integer> dataFilter = this.dataFilter;
        Integer numValueOf = Integer.valueOf(awemeById.getAwemeType());
        int i2 = dataFilter.LIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 || ((ArrayList) dataFilter.LIZIZ).contains(numValueOf)) {
                    zContains = false;
                }
            } else {
                zContains = ((ArrayList) dataFilter.LIZIZ).contains(numValueOf);
            }
        }
        this.map.put(str, Boolean.valueOf(zContains));
        return zContains;
    }
}
