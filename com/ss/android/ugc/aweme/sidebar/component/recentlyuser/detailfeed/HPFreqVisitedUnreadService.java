package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

import X.C0LPM;
import X.C140R;
import X.C19471010zp;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HPFreqVisitedUnreadService implements IHPFreqVisitedUnreadService {
    public static volatile HPFreqVisitedUnreadService LIZ;

    public static HPFreqVisitedUnreadService LIZLLL() {
        if (LIZ == null) {
            synchronized (HPFreqVisitedUnreadService.class) {
                if (LIZ == null) {
                    LIZ = new HPFreqVisitedUnreadService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService
    public final IUnwatchStateMachine<String> LIZJ() {
        return C140R.b;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService
    public final void LIZIZ(String itemIdList) {
        Intrinsics.checkNotNullParameter(itemIdList, "itemIdList");
        IFollowingListUnreadService iFollowingListUnreadServiceLJIJI = C19471010zp.LIZIZ.LJIJI();
        if (iFollowingListUnreadServiceLJIJI != null) {
            iFollowingListUnreadServiceLJIJI.onPlayedAsync(itemIdList, 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.detailfeed.IHPFreqVisitedUnreadService
    public final void LIZ(String uid, List<String> expectedList, List<? extends Aweme> actualList) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(expectedList, "expectedList");
        Intrinsics.checkNotNullParameter(actualList, "actualList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : expectedList) {
            if (!(actualList instanceof Collection) || !actualList.isEmpty()) {
                for (Aweme aweme : actualList) {
                    if (C0LPM.LIZJ(aweme)) {
                        zAreEqual = C0LPM.LIZ(aweme).contains(obj);
                    } else {
                        zAreEqual = Intrinsics.areEqual(aweme.getAid(), obj);
                    }
                    if (zAreEqual) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        if (!arrayList.isEmpty()) {
            IFollowingListUnreadService iFollowingListUnreadServiceLJIJI = C19471010zp.LIZIZ.LJIJI();
            if (iFollowingListUnreadServiceLJIJI != null) {
                iFollowingListUnreadServiceLJIJI.onPlayedAsync(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), 0);
            }
            C140R c140r = C140R.b;
            c140r.getClass();
            c140r.a.LJFF(uid, arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Event event = new Event("onItemWatched", System.currentTimeMillis(), null);
                event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("aid", next), TuplesKt.to("uid", uid)));
                EventCenter.enqueueEvent(event);
            }
        }
    }
}
