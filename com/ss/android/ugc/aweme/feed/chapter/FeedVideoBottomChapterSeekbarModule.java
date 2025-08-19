package com.ss.android.ugc.aweme.feed.chapter;

import X.C1672480tVz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedVideoBottomChapterSeekbarModule extends QUIModule {
    public int a;
    public final FeedVideoBottomChapterSeekbarPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoBottomChapterSeekbarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public FeedVideoBottomChapterSeekbarModule() {
        super(R.id.wdw);
        this.b = new FeedVideoBottomChapterSeekbarPresenter(new ALambdaS864S0100000_33(this, 291));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment r0 = com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment.INSTANCE
            boolean r0 = r0.getEnable()
            r2 = 0
            if (r0 == 0) goto L46
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LIZ
            r3 = r5
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r3 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            boolean r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LJFF(r0)
            if (r0 == 0) goto L46
            X.19UD r1 = X.C19UD.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            r1.getClass()
            boolean r0 = X.C19UD.LJI(r0)
            if (r0 != 0) goto L43
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            int r1 = r0.chapterType
            r0 = 1
            if (r1 != r0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            java.util.List<com.ss.ugc.aweme.ChapterInfo> r0 = r0.chapterList
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L43
        L42:
            r2 = 4
        L43:
            r4.a = r2
            return r2
        L46:
            int r0 = X.C1672480tVz.LIZ
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r5
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.getAweme()
            java.lang.String r0 = r5.getEventType()
            boolean r0 = X.C1672480tVz.LIZ(r1, r0)
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            boolean r0 = X.C1672480tVz.LIZIZ(r0)
            if (r0 != 0) goto L43
            goto L42
        L63:
            r2 = 8
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.FeedVideoBottomChapterSeekbarModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ChapterOuterSeekBar chapterOuterSeekBar = new ChapterOuterSeekBar(context, null, 6);
        chapterOuterSeekBar.setId(R.id.dd9);
        SceneContextHookUtil.setViewInvokePoint(chapterOuterSeekBar, "com.ss.android.ugc.aweme.feed.chapter.FeedVideoBottomChapterSeekbarModule.onCreateView()");
        chapterOuterSeekBar.setFromPortrait(true);
        chapterOuterSeekBar.setProgressColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f06068e));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C1672480tVz.LIZ);
        layoutParams.addRule(10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chapterOuterSeekBar, layoutParams);
        return chapterOuterSeekBar;
    }
}
