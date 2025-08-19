package com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache;

import X.InterfaceC1005780cAf;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiCardCacheManager {
    public final int LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(798));

    public final InterfaceC1005780cAf LIZIZ() {
        return (InterfaceC1005780cAf) this.LIZIZ.getValue();
    }

    public final void LIZJ() {
        InterfaceC1005780cAf interfaceC1005780cAfLIZIZ;
        int i = this.LIZ;
        if (i == 2) {
            InterfaceC1005780cAf interfaceC1005780cAfLIZIZ2 = LIZIZ();
            if (interfaceC1005780cAfLIZIZ2 != null) {
                interfaceC1005780cAfLIZIZ2.LIZ();
                return;
            }
            return;
        }
        if (i != 1 || (interfaceC1005780cAfLIZIZ = LIZIZ()) == null) {
            return;
        }
        interfaceC1005780cAfLIZIZ.LJFF();
    }

    public PoiCardCacheManager(int i) {
        this.LIZ = i;
    }

    public final void LIZ(LifeNoticeStruct lifeNoticeStruct, NearbySyncData syncData, int i) {
        InterfaceC1005780cAf interfaceC1005780cAfLIZIZ;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        if (lifeNoticeStruct == null) {
            return;
        }
        LifeNoticeStruct lifeNoticeStructCopy = lifeNoticeStruct.copy(lifeNoticeStruct.noticeType, lifeNoticeStruct.rawData, lifeNoticeStruct.logId, lifeNoticeStruct.timeStamp, lifeNoticeStruct.bizId, lifeNoticeStruct.actionType, lifeNoticeStruct.templateType, lifeNoticeStruct.deleteCollectCardAid, lifeNoticeStruct.bubbleData, lifeNoticeStruct.linkType, lifeNoticeStruct.leaveCardAid, lifeNoticeStruct.nearbyData);
        lifeNoticeStructCopy.setCacheSource(Integer.valueOf(i));
        int i2 = this.LIZ;
        if (i2 == 2) {
            InterfaceC1005780cAf interfaceC1005780cAfLIZIZ2 = LIZIZ();
            if (interfaceC1005780cAfLIZIZ2 != null) {
                interfaceC1005780cAfLIZIZ2.LJII(lifeNoticeStructCopy, syncData);
                return;
            }
            return;
        }
        if (i2 != 1 || (interfaceC1005780cAfLIZIZ = LIZIZ()) == null) {
            return;
        }
        interfaceC1005780cAfLIZIZ.LIZLLL(lifeNoticeStructCopy, syncData);
    }
}
