package com.ss.android.ugc.aweme.appointment.extend;

import X.C790802wB;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAnnounceBtnFactory implements IFeedBottomBtnFactory {
    public static volatile FeedAnnounceBtnFactory LIZJ;
    public final C790802wB LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02wB
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "live_appointment_btn";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static FeedAnnounceBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (FeedAnnounceBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedAnnounceBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new FeedLiveBottomAnnounceModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return ABManager.getInstance().getBooleanValue(true, "live_appointment_guide_migrate", 31744, false);
    }
}
