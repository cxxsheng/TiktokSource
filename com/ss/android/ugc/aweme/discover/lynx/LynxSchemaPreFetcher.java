package com.ss.android.ugc.aweme.discover.lynx;

import X.C1165780gKj;
import com.ss.android.ugc.aweme.discover.lynx.abtest.PreloadConfig;
import com.ss.android.ugc.aweme.discover.lynx.abtest.TabPreloadConfig;
import com.ss.android.ugc.aweme.settings.CommodityPreloadConfig;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes20.dex */
public final class LynxSchemaPreFetcher {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(176));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(175));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(174));

    public static CommodityPreloadConfig LIZLLL() {
        return (CommodityPreloadConfig) LIZJ.getValue();
    }

    public static TabPreloadConfig LJ() {
        return (TabPreloadConfig) LIZIZ.getValue();
    }

    public static PreloadConfig LJFF() {
        return (PreloadConfig) LIZ.getValue();
    }

    public static boolean LIZ(int i) {
        CommodityPreloadConfig commodityPreloadConfigLIZLLL;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig photoHeader;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig photoSingle;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig contentDouble;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig onSaleSingle;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig onSaleDouble;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig goodsSingle;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig goodsDouble;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig ecomLive;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig photo;
        TabPreloadConfig live;
        TabPreloadConfig experience;
        TabPreloadConfig music;
        TabPreloadConfig user;
        TabPreloadConfig poi;
        if (i == C1165780gKj.LJ) {
            PreloadConfig preloadConfigLJFF = LJFF();
            if (preloadConfigLJFF != null && (poi = preloadConfigLJFF.getPoi()) != null) {
                return poi.getEnable();
            }
            return false;
        }
        if (i == C1165780gKj.LIZIZ) {
            TabPreloadConfig tabPreloadConfigLJ = LJ();
            if (tabPreloadConfigLJ != null) {
                return tabPreloadConfigLJ.getEnable();
            }
            return false;
        }
        if (i == C1165780gKj.LIZLLL) {
            PreloadConfig preloadConfigLJFF2 = LJFF();
            if (preloadConfigLJFF2 != null && (user = preloadConfigLJFF2.getUser()) != null) {
                return user.getEnable();
            }
            return false;
        }
        if (i == C1165780gKj.LJFF) {
            PreloadConfig preloadConfigLJFF3 = LJFF();
            if (preloadConfigLJFF3 != null && (music = preloadConfigLJFF3.getMusic()) != null) {
                return music.getEnable();
            }
            return false;
        }
        if (i == C1165780gKj.LJIIIZ) {
            PreloadConfig preloadConfigLJFF4 = LJFF();
            if (preloadConfigLJFF4 != null && (experience = preloadConfigLJFF4.getExperience()) != null) {
                return experience.getEnable();
            }
            return false;
        }
        if (i == C1165780gKj.LJIIIIZZ) {
            PreloadConfig preloadConfigLJFF5 = LJFF();
            if (preloadConfigLJFF5 != null && (live = preloadConfigLJFF5.getLive()) != null) {
                return live.getEnable();
            }
            return false;
        }
        if (i == 166) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL2 = LIZLLL();
            if (commodityPreloadConfigLIZLLL2 != null && (photo = commodityPreloadConfigLIZLLL2.getPhoto()) != null) {
                return photo.getEnable();
            }
            return false;
        }
        if (i == 167) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL3 = LIZLLL();
            if (commodityPreloadConfigLIZLLL3 != null && (ecomLive = commodityPreloadConfigLIZLLL3.getEcomLive()) != null) {
                return ecomLive.getEnable();
            }
            return false;
        }
        if (i == 168) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL4 = LIZLLL();
            if (commodityPreloadConfigLIZLLL4 != null && (goodsDouble = commodityPreloadConfigLIZLLL4.getGoodsDouble()) != null) {
                return goodsDouble.getEnable();
            }
            return false;
        }
        if (i == 169) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL5 = LIZLLL();
            if (commodityPreloadConfigLIZLLL5 != null && (goodsSingle = commodityPreloadConfigLIZLLL5.getGoodsSingle()) != null) {
                return goodsSingle.getEnable();
            }
            return false;
        }
        if (i == 170) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL6 = LIZLLL();
            if (commodityPreloadConfigLIZLLL6 != null && (onSaleDouble = commodityPreloadConfigLIZLLL6.getOnSaleDouble()) != null) {
                return onSaleDouble.getEnable();
            }
            return false;
        }
        if (i == 171) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL7 = LIZLLL();
            if (commodityPreloadConfigLIZLLL7 != null && (onSaleSingle = commodityPreloadConfigLIZLLL7.getOnSaleSingle()) != null) {
                return onSaleSingle.getEnable();
            }
            return false;
        }
        if (i == 172) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL8 = LIZLLL();
            if (commodityPreloadConfigLIZLLL8 != null && (contentDouble = commodityPreloadConfigLIZLLL8.getContentDouble()) != null) {
                return contentDouble.getEnable();
            }
            return false;
        }
        if (i == 174) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL9 = LIZLLL();
            if (commodityPreloadConfigLIZLLL9 != null && (photoSingle = commodityPreloadConfigLIZLLL9.getPhotoSingle()) != null) {
                return photoSingle.getEnable();
            }
            return false;
        }
        if (i == 175 && (commodityPreloadConfigLIZLLL = LIZLLL()) != null && (photoHeader = commodityPreloadConfigLIZLLL.getPhotoHeader()) != null) {
            return photoHeader.getEnable();
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        CommodityPreloadConfig commodityPreloadConfigLIZLLL;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig photoHeader;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig photoSingle;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig contentDouble;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig onSaleSingle;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig onSaleDouble;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig goodsSingle;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig goodsDouble;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig ecomLive;
        com.ss.android.ugc.aweme.settings.TabPreloadConfig photo;
        TabPreloadConfig live;
        TabPreloadConfig experience;
        TabPreloadConfig music;
        TabPreloadConfig user;
        TabPreloadConfig poi;
        if (i == C1165780gKj.LJ) {
            PreloadConfig preloadConfigLJFF = LJFF();
            if (preloadConfigLJFF != null && (poi = preloadConfigLJFF.getPoi()) != null) {
                return poi.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == C1165780gKj.LIZIZ) {
            TabPreloadConfig tabPreloadConfigLJ = LJ();
            if (tabPreloadConfigLJ != null) {
                return tabPreloadConfigLJ.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == C1165780gKj.LIZLLL) {
            PreloadConfig preloadConfigLJFF2 = LJFF();
            if (preloadConfigLJFF2 != null && (user = preloadConfigLJFF2.getUser()) != null) {
                return user.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == C1165780gKj.LJFF) {
            PreloadConfig preloadConfigLJFF3 = LJFF();
            if (preloadConfigLJFF3 != null && (music = preloadConfigLJFF3.getMusic()) != null) {
                return music.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == C1165780gKj.LJIIIZ) {
            PreloadConfig preloadConfigLJFF4 = LJFF();
            if (preloadConfigLJFF4 != null && (experience = preloadConfigLJFF4.getExperience()) != null) {
                return experience.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == C1165780gKj.LJIIIIZZ) {
            PreloadConfig preloadConfigLJFF5 = LJFF();
            if (preloadConfigLJFF5 != null && (live = preloadConfigLJFF5.getLive()) != null) {
                return live.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == 166) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL2 = LIZLLL();
            if (commodityPreloadConfigLIZLLL2 != null && (photo = commodityPreloadConfigLIZLLL2.getPhoto()) != null) {
                return photo.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == 167) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL3 = LIZLLL();
            if (commodityPreloadConfigLIZLLL3 != null && (ecomLive = commodityPreloadConfigLIZLLL3.getEcomLive()) != null) {
                return ecomLive.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == 168) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL4 = LIZLLL();
            if (commodityPreloadConfigLIZLLL4 != null && (goodsDouble = commodityPreloadConfigLIZLLL4.getGoodsDouble()) != null) {
                return goodsDouble.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == 169) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL5 = LIZLLL();
            if (commodityPreloadConfigLIZLLL5 != null && (goodsSingle = commodityPreloadConfigLIZLLL5.getGoodsSingle()) != null) {
                return goodsSingle.getEnableRepeatSearch();
            }
            return false;
        }
        if (i == 170) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL6 = LIZLLL();
            if (commodityPreloadConfigLIZLLL6 != null && (onSaleDouble = commodityPreloadConfigLIZLLL6.getOnSaleDouble()) != null) {
                return onSaleDouble.getEnable();
            }
            return false;
        }
        if (i == 171) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL7 = LIZLLL();
            if (commodityPreloadConfigLIZLLL7 != null && (onSaleSingle = commodityPreloadConfigLIZLLL7.getOnSaleSingle()) != null) {
                return onSaleSingle.getEnable();
            }
            return false;
        }
        if (i == 172) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL8 = LIZLLL();
            if (commodityPreloadConfigLIZLLL8 != null && (contentDouble = commodityPreloadConfigLIZLLL8.getContentDouble()) != null) {
                return contentDouble.getEnable();
            }
            return false;
        }
        if (i == 174) {
            CommodityPreloadConfig commodityPreloadConfigLIZLLL9 = LIZLLL();
            if (commodityPreloadConfigLIZLLL9 != null && (photoSingle = commodityPreloadConfigLIZLLL9.getPhotoSingle()) != null) {
                return photoSingle.getEnable();
            }
            return false;
        }
        if (i == 175 && (commodityPreloadConfigLIZLLL = LIZLLL()) != null && (photoHeader = commodityPreloadConfigLIZLLL.getPhotoHeader()) != null) {
            return photoHeader.getEnable();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.ss.android.ugc.aweme.discover.lynx.DataResponse] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.discover.lynx.DataResponse LIZJ(int r9) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.LynxSchemaPreFetcher.LIZJ(int):com.ss.android.ugc.aweme.discover.lynx.DataResponse");
    }
}
