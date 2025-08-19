package com.ss.android.ugc.aweme.chapter.detailbutton;

import X.C1076060e01;
import X.C1IUN;
import X.C808602z3;
import X.C808802z5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.chapter.VideoChapterDetailBubbleStyleExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoChapterBottomBtnFactory implements IFeedBottomBtnFactory {
    public static volatile VideoChapterBottomBtnFactory LIZJ;
    public final C808602z3 LIZIZ = new IFeedBottomBtnProtocol() { // from class: X.02z3
        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getName() {
            return "video_chapter";
        }

        @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnProtocol
        public final String getGroup() {
            return IFeedBottomBtnProtocol.DefaultImpls.getGroup(this);
        }
    };

    public static VideoChapterBottomBtnFactory LIZ() {
        if (LIZJ == null) {
            synchronized (VideoChapterBottomBtnFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new VideoChapterBottomBtnFactory();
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
        return new C1076060e01();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final List<String> createQIMustId() {
        return CollectionsKt__CollectionsJVMKt.listOf("video_chapter");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnFactory
    public final boolean shouldCreateModule(FeedParam feedParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[shouldCreateModule] ");
        C1IUN c1iun = C1IUN.LIZJ;
        if (c1iun.d(feedParams.getEventType()) && ((Boolean) VideoChapterDetailBubbleStyleExperiment.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C808802z5.LIZ(StringBuilderCache.release(sb), "video_chapter");
        if (c1iun.d(feedParams.getEventType()) && ((Boolean) VideoChapterDetailBubbleStyleExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
