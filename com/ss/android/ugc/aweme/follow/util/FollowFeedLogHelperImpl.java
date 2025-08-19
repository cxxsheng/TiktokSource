package com.ss.android.ugc.aweme.follow.util;

import X.AbstractC21647719h2;
import X.C20217913x0;
import X.C202447143e;
import X.C2397141Ilx;
import X.C565630M0g;
import X.InterfaceC202448143f;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedLogHelperImpl implements FollowFeedLogHelper {
    public static volatile FollowFeedLogHelperImpl LIZ;

    public static FollowFeedLogHelperImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (FollowFeedLogHelperImpl.class) {
                if (LIZ == null) {
                    LIZ = new FollowFeedLogHelperImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final void LIZJ() {
        C20217913x0.LJFF = true;
        C20217913x0.LJI = true;
    }

    public static FollowFeedLogHelper LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FollowFeedLogHelper.class, false);
        if (serviceFromMap != null) {
            return (FollowFeedLogHelper) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final C202447143e LIZIZ() {
        int showCount;
        AhaUtil.Companion companion = AhaUtil.Companion;
        companion.activity().getClass();
        if (ActivityStack.getMainActivity() == null) {
            return new C202447143e();
        }
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        companion.activity().getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        Intrinsics.checkNotNull(mainActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) mainActivity);
        C202447143e c202447143e = new C202447143e();
        if (abstractC21647719h2LIZ.Vl1()) {
            c202447143e.LIZ = 1;
        } else if (abstractC21647719h2LIZ.Wl1()) {
            c202447143e.LIZ = 4;
        } else if (abstractC21647719h2LIZ.Ul1()) {
            c202447143e.LIZ = 2;
            InterfaceC202448143f interfaceC202448143f = abstractC21647719h2LIZ.s;
            if (interfaceC202448143f != null) {
                showCount = interfaceC202448143f.getShowCount();
            } else {
                showCount = 0;
            }
            c202447143e.LIZIZ = showCount;
        } else {
            c202447143e.LIZ = 0;
        }
        companion.activity().getClass();
        Activity mainActivity2 = ActivityStack.getMainActivity();
        if (mainActivity2 instanceof IMainActivity) {
            if (abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
                if (MainActivityTabServiceImpl.LJI().isUnderMainTab(mainActivity2)) {
                    c202447143e.LIZLLL = 1;
                    c202447143e.LIZJ = C2397141Ilx.LIZIZ.LJJJJI() ? 1 : 0;
                }
            } else {
                c202447143e.LIZLLL = 0;
            }
        }
        Intrinsics.checkNotNull(c202447143e);
        return c202447143e;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final void LIZ(long j) {
        C20217913x0.LIZJ = j;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final void LIZLLL(int i) {
        C20217913x0.LIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final void LJI(long j) {
        C20217913x0.LIZLLL = j;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final void LJFF(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        C20217913x0.LIZIZ = requestId;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final String LJII(int i) {
        return C20217913x0.LIZIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.FollowFeedLogHelper
    public final void LJ(int i, int i2) {
        C20217913x0.LJ.put(i, Integer.valueOf(i2));
    }
}
