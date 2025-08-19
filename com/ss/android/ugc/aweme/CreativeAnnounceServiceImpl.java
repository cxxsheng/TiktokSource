package com.ss.android.ugc.aweme;

import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.ICreativeAnnounceService;
import io.reactivex.Observable;

/* loaded from: classes12.dex */
public final class CreativeAnnounceServiceImpl implements ICreativeAnnounceService {
    public static volatile CreativeAnnounceServiceImpl LIZ;

    public static CreativeAnnounceServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (CreativeAnnounceServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CreativeAnnounceServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.ICreativeAnnounceService
    public final void fetchAnnouncement() {
        LiveOuterService.LLLLLLIL().LLD().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.ICreativeAnnounceService
    public final Observable<Boolean> getAnnouncementObserver() {
        return LiveOuterService.LLLLLLIL().LLD().LIZJ();
    }
}
