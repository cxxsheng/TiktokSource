package com.ss.android.ugc.aweme.commerce.sdk.preload;

import X.C215288197b;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public final class ShopAnchorPreload implements IShopAnchorPreload {
    public static volatile ShopAnchorPreload LJI;
    public int LIZ;
    public Integer LIZLLL;
    public boolean LJFF;
    public final LRUCache<String, Boolean> LIZIZ = new LRUCache<>(100);
    public String LIZJ = "";
    public String LJ = "";

    public static ShopAnchorPreload LJFF() {
        if (LJI == null) {
            synchronized (ShopAnchorPreload.class) {
                if (LJI == null) {
                    LJI = new ShopAnchorPreload();
                }
            }
        }
        return LJI;
    }

    public static IShopAnchorPreload LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShopAnchorPreload.class, false);
        if (serviceFromMap != null) {
            return (IShopAnchorPreload) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload
    public final void LIZIZ(Aweme aweme) {
        String aid;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, this.LJ)) {
            ECALogService eCALogService = ECALogService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable evening peak ");
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            sb.append(aid2);
            eCALogService.logINFO("anchor_inner_preload", StringBuilderCache.release(sb));
            this.LJFF = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload
    public final void LIZLLL(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Boolean boolLIZIZ = this.LIZIZ.LIZIZ(sourceId);
        if (boolLIZIZ != null && boolLIZIZ.booleanValue()) {
            return;
        }
        if (this.LIZ < ((Number) ShopAnchorPreloadFrequencyLimitExp.LIZ.getValue()).intValue()) {
            LegoPreloadManager.handlePreload("shopping_anchor_show");
            this.LIZ++;
            this.LIZIZ.LIZJ(sourceId, Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload
    public final void LIZJ(Aweme aweme, Integer num) {
        String aid;
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set delay time: aweme=");
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", delaytime=");
        sb.append(num);
        eCALogService.logINFO("anchor_inner_preload", StringBuilderCache.release(sb));
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        this.LJ = aid2;
        this.LIZLLL = num;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload
    public final void LIZ(Aweme aweme, long j, String sourceId) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        if (this.LIZLLL != null && Intrinsics.areEqual(aweme.getAid(), this.LJ)) {
            numValueOf = this.LIZLLL;
        } else {
            numValueOf = Integer.valueOf(((Number) ShopAnchorPreloadPlayTimeLimitExp.LIZ.getValue()).intValue());
        }
        if ((numValueOf != null && j < numValueOf.intValue() * 1000) || Intrinsics.areEqual(sourceId, this.LIZJ)) {
            return;
        }
        this.LIZJ = sourceId;
        if (!C215288197b.LIZIZ.LJI(aweme)) {
            return;
        }
        Boolean boolLIZIZ = this.LIZIZ.LIZIZ(sourceId);
        if (boolLIZIZ != null && boolLIZIZ.booleanValue()) {
            return;
        }
        if (!this.LJFF) {
            String str = new SimpleDateFormat("HH").format(new Date());
            if (str != null) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(str));
            } else {
                numValueOf2 = null;
            }
            IntRange intRange = new IntRange(19, 22);
            if (numValueOf2 != null && intRange.contains(numValueOf2.intValue())) {
                return;
            }
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle preload, ");
        sb.append(aweme.getAid());
        sb.append("， curTimeLimit = ");
        sb.append(numValueOf);
        eCALogService.logINFO("anchor_inner_preload", StringBuilderCache.release(sb));
        if (((Boolean) ShopInflowPreload.LIZ.getValue()).booleanValue()) {
            CommerceService.createICommerceServicebyMonsterPlugin(true).anchorPreloadInnerFlow();
        } else {
            LegoPreloadManager.handlePreload("shopping_video_play_after_n");
        }
        this.LIZIZ.LIZJ(sourceId, Boolean.TRUE);
    }
}
