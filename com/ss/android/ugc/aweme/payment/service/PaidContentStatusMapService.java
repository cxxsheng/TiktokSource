package com.ss.android.ugc.aweme.payment.service;

import X.C1691750u14;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaidContentStatusMapService implements IPaidContentStatusMapService {
    public static volatile PaidContentStatusMapService LIZ;

    public static PaidContentStatusMapService LJIIJJI() {
        if (LIZ == null) {
            synchronized (PaidContentStatusMapService.class) {
                if (LIZ == null) {
                    LIZ = new PaidContentStatusMapService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJI() {
        PaidContentStatusMap.INSTANCE.getClass();
        return PaidContentStatusMap.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJIIIZ() {
        return PaidContentStatusMap.INSTANCE.getPaidVip();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final void LJIIJ() {
        PaidContentStatusMap.INSTANCE.getClass();
        PaidContentStatusMap.LJII();
        PaidContentStatusMap.LJFF = true;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZJ(String str) {
        return PaidContentStatusMap.INSTANCE.containInPaidAllContent(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZLLL(String str) {
        return PaidContentStatusMap.INSTANCE.containInPaidSingleVideo(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return PaidContentStatusMap.INSTANCE.containInPaidMultipleVideo(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZIZ(String str) {
        PaidContentStatusMap.INSTANCE.getClass();
        if (str == null || str.length() == 0) {
            return false;
        }
        PaidContentStatusMap.LJII();
        return PaidContentStatusMap.LJ.contains(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            return ((C1691750u14) ViewModelProviders.of(activity).get(C1691750u14.class)).l;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            ((C1691750u14) ViewModelProviders.of(activity).get(C1691750u14.class)).l = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJIIIIZZ(String str, long j) {
        return PaidContentStatusMap.INSTANCE.containInPaidMultipleVideo(str, j);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final void LJFF(int i, String str, String str2, List<Integer> list) {
        PaidContentStatusMap.INSTANCE.getClass();
        PaidContentStatusMap.LJIIJ(i, str, str2, null, list);
    }
}
