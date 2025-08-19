package com.ss.android.ugc.aweme.socialrelation;

import X.C032Q;
import X.C03CR;
import X.C103S;
import X.C10WR;
import X.C10YD;
import X.C2256091DCa;
import X.C381630Er0;
import X.InterfaceC19380410lD;
import X.InterfaceC382680Esh;
import com.ss.android.ugc.aweme.socialrelation.read.MyRelationReadServiceImpl;

/* loaded from: classes44.dex */
public final class SocialRelationServiceImpl implements ISocialRelationService {
    public static volatile SocialRelationServiceImpl LJFF;
    public final MyRelationReadServiceImpl LIZ = MyRelationReadServiceImpl.LIZ;
    public final C381630Er0 LIZIZ = C381630Er0.LIZ;
    public final C2256091DCa LIZJ = C2256091DCa.LIZ;
    public final C103S LIZLLL = C103S.LIZ;
    public final C03CR LJ = C03CR.LIZ;

    public static SocialRelationServiceImpl LJ() {
        if (LJFF == null) {
            synchronized (SocialRelationServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new SocialRelationServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final InterfaceC19380410lD LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final C10YD LIZIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final C10WR LIZJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final InterfaceC382680Esh LIZLLL() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialrelation.ISocialRelationService
    public final C032Q getMobService() {
        return this.LJ;
    }
}
