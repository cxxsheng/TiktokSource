package com.ss.android.ugc.aweme.playlet.service;

import X.C1691750u14;
import X.C1693570u40;
import X.C1697090u9g;
import X.C1697440uAF;
import X.C1697460uAH;
import X.C554340Lht;
import X.C554370Lhw;
import X.C554400Lhz;
import X.C857520Xdj;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.exp.AdInsertRollback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.experiment.IaaSlideAgainstInsertFix;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.setting.PlayletAdDuplicateExperiment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletDataService implements IPlayletDataService {
    public static volatile PlayletDataService LIZ;

    public static PlayletDataService LJI() {
        if (LIZ == null) {
            synchronized (PlayletDataService.class) {
                if (LIZ == null) {
                    LIZ = new PlayletDataService();
                }
            }
        }
        return LIZ;
    }

    public static IPlayletDataService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletDataService.class, false);
        if (serviceFromMap != null) {
            return (IPlayletDataService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletDataService
    public final NextLiveData LIZJ(FragmentActivity fragmentActivity, String str) {
        boolean zEquals = TextUtils.equals(str, "playlet_detail");
        C857520Xdj.LIZ.getClass();
        return ((SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, zEquals).get(SeriesViewModel.class)).G;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletDataService
    public final boolean LIZ(FragmentActivity fragmentActivity, Aweme aweme) {
        String aid;
        if (fragmentActivity != null && !fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = ((C1693570u40) ViewModelProviders.of(fragmentActivity).get(C1693570u40.class)).a;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (!copyOnWriteArrayList.contains(aid) || !((Boolean) IaaSlideAgainstInsertFix.LIZ.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletDataService
    public final boolean LIZLLL(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        if (fragmentActivity == null || aweme == null) {
            return false;
        }
        boolean zEquals = TextUtils.equals(str, "playlet_detail");
        C857520Xdj.LIZ.getClass();
        return !Intrinsics.areEqual(aweme.getSeriesId(), ((SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, zEquals).get(SeriesViewModel.class)).B);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletDataService
    public final Map LJ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        Map mutableMap;
        int iIntValue;
        String str2 = str;
        if (((Boolean) AdInsertRollback.LIZ.getValue()).booleanValue()) {
            Map<String, String> mapLJII = C1697090u9g.LJII(str2, "insertAdGetMob", null, aweme, null, Boolean.FALSE);
            if (mapLJII == null) {
                mapLJII = MapsKt__MapsKt.emptyMap();
            }
            if (fragmentActivity != null) {
                C1691750u14 c1691750u14 = (C1691750u14) ViewModelProviders.of(fragmentActivity).get(C1691750u14.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('_');
                sb.append(aweme.getSeriesId());
                Integer num = (Integer) ((LinkedHashMap) c1691750u14.k).get(StringBuilderCache.release(sb));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                return MapsKt__MapsKt.plus(mapLJII, TuplesKt.to("ad_rank_idx", String.valueOf(iIntValue)));
            }
            return mapLJII;
        }
        if (str2 == null) {
            str2 = "";
        }
        C1697440uAF c1697440uAF = new C1697440uAF(str2, aweme);
        if (fragmentActivity != null) {
            Map<String, Object> mapLIZ = c1697440uAF.LIZ((C1691750u14) ViewModelProviders.of(fragmentActivity).get(C1691750u14.class));
            if (mapLIZ == null || (mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) == null) {
                return new LinkedHashMap();
            }
            return mutableMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletDataService
    public final int LIZIZ(FragmentActivity fragmentActivity, String str, int i, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (fragmentActivity == null) {
            return -5;
        }
        boolean zEquals = TextUtils.equals(str, "playlet_detail");
        C857520Xdj.LIZ.getClass();
        SeriesViewModel seriesViewModel = (SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, zEquals).get(SeriesViewModel.class);
        seriesViewModel.getClass();
        if (i < 0 || i > ((ArrayList) seriesViewModel.nl1()).size()) {
            return -5;
        }
        if (!((C1697460uAH) PlayletAdDuplicateExperiment.LIZIZ.getValue()).LIZ() && seriesViewModel.Nl1(aweme.getAid()) != null) {
            return -4;
        }
        if (z) {
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(seriesViewModel.nl1(), i);
            if (aweme2 != null && aweme2.isAd() && !Intrinsics.areEqual(aweme2.getAid(), aweme.getAid())) {
                C554370Lhw c554370Lhw = (C554370Lhw) seriesViewModel.ol1().getValue();
                if (c554370Lhw != null) {
                    c554370Lhw.LIZIZ(new C554340Lht(i), "flow_load_more_downwards");
                }
                C554370Lhw c554370Lhw2 = (C554370Lhw) seriesViewModel.ol1().getValue();
                if (c554370Lhw2 != null) {
                    c554370Lhw2.LIZIZ(new C554400Lhz(i, CollectionsKt__CollectionsKt.mutableListOf(aweme)), "flow_load_more_downwards");
                }
            } else {
                return -9;
            }
        } else {
            C554370Lhw c554370Lhw3 = (C554370Lhw) seriesViewModel.ol1().getValue();
            if (c554370Lhw3 != null) {
                c554370Lhw3.LIZIZ(new C554400Lhz(i, CollectionsKt__CollectionsKt.mutableListOf(aweme)), "flow_load_more_downwards");
            }
        }
        AdPlayletExtraInfo adPlayletExtraInfo = aweme.getAdPlayletExtraInfo();
        if (adPlayletExtraInfo != null) {
            adPlayletExtraInfo.setInsertTime(System.currentTimeMillis());
        }
        aweme.setAwemePosition(i);
        seriesViewModel.tl1();
        Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(seriesViewModel.nl1(), i);
        if (!z) {
            if (aweme3 != null && aweme3.isAd()) {
                return 0;
            }
            return -7;
        }
        if (aweme3 != null && aweme3.isAd() && Intrinsics.areEqual(aweme3.getAid(), aweme.getAid())) {
            return 0;
        }
        return -8;
    }
}
