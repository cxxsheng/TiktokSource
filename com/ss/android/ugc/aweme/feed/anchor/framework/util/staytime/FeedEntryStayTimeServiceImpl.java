package com.ss.android.ugc.aweme.feed.anchor.framework.util.staytime;

import X.C21639019fd;
import X.C21642419gB;
import X.InterfaceC21638619fZ;
import X.InterfaceC21642119g8;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.core.service.IFeedEntryStayTimeService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedEntryStayTimeServiceImpl implements IFeedEntryStayTimeService {
    public static volatile FeedEntryStayTimeServiceImpl LIZIZ;
    public final AtomicInteger LIZ = new AtomicInteger(0);

    public static FeedEntryStayTimeServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (FeedEntryStayTimeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedEntryStayTimeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.core.service.IFeedEntryStayTimeService
    public final void LIZ(C21642419gB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String value = params.LIZ.getValue();
        String str = params.LJ;
        String str2 = params.LIZJ;
        DetailPageState detailPageState = params.LIZLLL;
        if (detailPageState == null) {
            detailPageState = DetailPageState.CLOSE_EVENT;
        }
        EventBusWrapper.post(new C21639019fd(value, str, str2, detailPageState, params.LIZIZ));
    }

    @Override // com.ss.android.ugc.aweme.feed.core.service.IFeedEntryStayTimeService
    public final InterfaceC21642119g8 LIZIZ(EntryName enterName, InterfaceC21638619fZ delegate) {
        Intrinsics.checkNotNullParameter(enterName, "enterName");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        final String strValueOf = String.valueOf(this.LIZ.incrementAndGet());
        return new InterfaceC21642119g8() { // from class: X.19gC
            @Override // X.InterfaceC21642119g8
            public final String getId() {
                return strValueOf;
            }
        };
    }
}
