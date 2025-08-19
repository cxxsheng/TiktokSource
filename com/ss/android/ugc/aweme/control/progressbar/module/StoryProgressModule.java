package com.ss.android.ugc.aweme.control.progressbar.module;

import X.C14L0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.aggregation.story.module.FamiliarLayoutServiceImpl;
import com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter;
import com.ss.android.ugc.aweme.control.progressbar.presenter.StoryListProgressPresenter;
import com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class StoryProgressModule extends QUIModule {
    public final String a;
    public final BaseStoryProgressPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "story_progress_module";
    }

    public BaseStoryProgressPresenter LJIIZILJ() {
        return this.b;
    }

    public StoryProgressModule() {
        this(-1, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return LJIIZILJ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r1.QY(r0) >= 2) goto L24;
     */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            r7 = this;
            r6 = 8
            if (r8 == 0) goto L109
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto L109
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r8 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r8
            androidx.fragment.app.Fragment r4 = r8.fragment
            boolean r0 = r8.LJJJLL()
            r5 = 0
            r3 = 0
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = X.C21629519e6.LJJJLIIL(r0)
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r2 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService r1 = r2.getFamiliar24StoryService()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = r1.LJIIIZ(r0)
            if (r0 == 0) goto L64
            if (r4 == 0) goto L64
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            if (r0 == 0) goto L64
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto L64
            boolean r0 = r4.isDetached()
            if (r0 != 0) goto L64
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r2 = r2.getFamiliarStoryService()
            java.lang.String r1 = r8.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0t8P r1 = r2.LJIIL(r4, r4, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJJJJI()
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.getAid()
        L5d:
            int r1 = r1.QY(r0)
            r0 = 2
            if (r1 < r0) goto L86
        L64:
            java.lang.String r2 = r7.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            if (r0 == 0) goto L74
            java.lang.String r3 = r0.getAid()
        L74:
            r1.append(r3)
            java.lang.String r0 = " visibility 0, isStoryListPlayer"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r2, r0)
            return r5
        L84:
            r0 = r3
            goto L5d
        L86:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = X.C21629519e6.LJJJZ(r0)
            if (r0 == 0) goto Lc4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 != 0) goto Lc4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = X.C21629519e6.LJJLIIIJ(r0)
            if (r0 != 0) goto Lc4
            java.lang.String r2 = r7.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            if (r0 == 0) goto Lb4
            java.lang.String r3 = r0.getAid()
        Lb4:
            r1.append(r3)
            java.lang.String r0 = " visibility 0, is new Story"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r2, r0)
            return r5
        Lc4:
            java.lang.String r2 = r7.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            if (r0 == 0) goto L107
            java.lang.String r0 = r0.getAid()
        Ld4:
            r1.append(r0)
            java.lang.String r0 = ", visibility 8, isStory: "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            if (r0 == 0) goto Lea
            boolean r0 = r0.isStory()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        Lea:
            r1.append(r3)
            java.lang.String r0 = ", isNotPhoto: "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            r0 = r0 ^ 1
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r2, r0)
            return r6
        L107:
            r0 = r3
            goto Ld4
        L109:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.control.progressbar.module.StoryProgressModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    public StoryProgressModule(int i, boolean z) {
        BaseStoryProgressPresenter storyProgressPresenter;
        super(i);
        this.a = "StoryProgressModule";
        if (z) {
            storyProgressPresenter = new StoryListProgressPresenter();
        } else {
            storyProgressPresenter = new StoryProgressPresenter();
        }
        this.b = storyProgressPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, FamiliarLayoutServiceImpl.LJ().LIZJ());
    }
}
