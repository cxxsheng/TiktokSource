package com.ss.android.ugc.aweme.commercialize.service;

import X.C780200UcJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.ab.AdSlideSettleDurationOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedAdSlideServiceImpl implements IFeedAdSlideService {
    public static volatile FeedAdSlideServiceImpl LIZLLL;
    public Aweme LIZ;
    public Aweme LIZIZ;
    public float LIZJ = 1.0f;

    public static FeedAdSlideServiceImpl LJ() {
        if (LIZLLL == null) {
            synchronized (FeedAdSlideServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedAdSlideServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    public static IFeedAdSlideService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdSlideService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdSlideService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdSlideService
    public final void LIZIZ(float f) {
        this.LIZJ = f;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdSlideService
    public final void LJIIJJI(Aweme aweme) {
        this.LIZ = aweme;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdSlideService
    public final void LIZJ(int i, Aweme aweme) {
        if (i == 2) {
            this.LIZIZ = aweme;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedAdSlideService
    public final long LIZ(long j, String scene) {
        boolean z;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Aweme aweme = this.LIZIZ;
        if (aweme != null && aweme.isAd() && !aweme.isLive()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 1;
        } else {
            Aweme aweme2 = this.LIZ;
            if (aweme2 != null && aweme2.isAd() && !aweme2.isLive()) {
                i = 2;
            }
            return j;
        }
        C780200UcJ[] c780200UcJArr = AdSlideSettleDurationOpt.LIZ;
        C780200UcJ[] c780200UcJArr2 = (C780200UcJ[]) AdSlideSettleDurationOpt.LIZIZ.getValue();
        if (c780200UcJArr2 != null) {
            int length = c780200UcJArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                C780200UcJ c780200UcJ = c780200UcJArr2[i2];
                if ((Intrinsics.areEqual(scene, "all") || Intrinsics.areEqual(c780200UcJ.LIZLLL(), scene)) && c780200UcJ.LJFF() > 0) {
                    float f = this.LIZJ;
                    C780200UcJ[] c780200UcJArr3 = (C780200UcJ[]) AdSlideSettleDurationOpt.LIZIZ.getValue();
                    if (c780200UcJArr3 != null) {
                        int length2 = c780200UcJArr3.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                break;
                            }
                            C780200UcJ c780200UcJ2 = c780200UcJArr3[i3];
                            if ((Intrinsics.areEqual(scene, "all") || Intrinsics.areEqual(c780200UcJ2.LIZLLL(), scene)) && ((c780200UcJ2.LJ() == 3 || c780200UcJ2.LJ() == i) && c780200UcJ2.LJFF() > 0)) {
                                int iLJFF = c780200UcJ2.LJFF();
                                if (iLJFF != 1) {
                                    if (iLJFF == 2) {
                                        j = c780200UcJ2.LIZ();
                                    }
                                } else {
                                    j = (long) (j * c780200UcJ2.LIZIZ());
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    j = (long) (f * j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("final duration for sliding ");
                    if (i == 1) {
                        str = "in";
                    } else {
                        str = "out";
                    }
                    sb.append(str);
                    sb.append(" ad is ");
                    sb.append(j);
                    sb.append("ms, curSlideFactor is ");
                    sb.append(this.LIZJ);
                    StringBuilderCache.release(sb);
                } else {
                    i2++;
                }
            }
        }
        return j;
    }
}
