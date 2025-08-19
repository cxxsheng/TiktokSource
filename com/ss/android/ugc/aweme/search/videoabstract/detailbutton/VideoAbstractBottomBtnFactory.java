package com.ss.android.ugc.aweme.search.videoabstract.detailbutton;

import X.C1IUN;
import X.C808902z6;
import X.C819860VzB;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractNewSyleExperiment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoAbstractBottomBtnFactory implements IFeedBottomBtnFactory {
    public static volatile VideoAbstractBottomBtnFactory LIZJ;
    public final C808902z6 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02z6
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "video_abstract";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static VideoAbstractBottomBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (VideoAbstractBottomBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new VideoAbstractBottomBtnFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnProtocol getProtocol() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final IFeedBottomBtnBizModule createModule() {
        return new C819860VzB();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("video_abstract");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (C1IUN.LIZJ.d(feedParams.getEventType()) && VideoAbstractNewSyleExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
