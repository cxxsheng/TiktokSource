package com.ss.android.ugc.aweme.di;

import X.C2246701Cpt;
import com.ss.android.ugc.aweme.notice.api.LivePushService;

/* loaded from: classes13.dex */
public class LivePushServiceImpl implements LivePushService {
    public static volatile LivePushServiceImpl LIZIZ;
    public final C2246701Cpt LIZ;

    public static LivePushServiceImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (LivePushServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LivePushServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void addUnclickedCount() {
        this.LIZ.addUnclickedCount();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void clearUnclickedCount() {
        this.LIZ.clearUnclickedCount();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void showLivePushWithSmartClient() {
        this.LIZ.getClass();
    }

    public LivePushServiceImpl() {
        if (C2246701Cpt.LIZLLL == null) {
            synchronized (C2246701Cpt.class) {
                if (C2246701Cpt.LIZLLL == null) {
                    C2246701Cpt.LIZLLL = new C2246701Cpt();
                }
            }
        }
        this.LIZ = C2246701Cpt.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void setCanShowLiveInnerPush(boolean z) {
        this.LIZ.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.LivePushService
    public final void showReservationLivePush(String str) {
        this.LIZ.showReservationLivePush(str);
    }
}
