package com.ss.android.ugc.aweme.ad.insertionad;

import X.C1033020csb;
import X.C14CK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* loaded from: classes36.dex */
public final class AdLongVideoInsertCardServiceImpl implements IAdLongVideoInsertCardService {
    public static AdLongVideoInsertCardServiceImpl LJ() {
        return new AdLongVideoInsertCardServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.ad.insertionad.IAdLongVideoInsertCardService
    public final C14CK LIZJ() {
        return new C14CK();
    }

    public static IAdLongVideoInsertCardService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLongVideoInsertCardService.class, false);
        if (serviceFromMap != null) {
            return (IAdLongVideoInsertCardService) serviceFromMap;
        }
        return new AdLongVideoInsertCardServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.ad.insertionad.IAdLongVideoInsertCardService
    public final void LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1033020csb.LIZ(awemeRawAdLIZIZ, "report", null);
    }

    @Override // com.ss.android.ugc.aweme.ad.insertionad.IAdLongVideoInsertCardService
    public final void LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1033020csb.LIZ(awemeRawAdLIZIZ, "dislike", null);
    }
}
