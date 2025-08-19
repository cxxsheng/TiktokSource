package com.ss.android.ugc.aweme.feed.quick.component.chapter;

import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class ChapterRepeatComponent extends AbsFeedComponent {
    public String j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ChapterRepeatComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterRepeatComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = "";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String desc;
        VideoItemParams videoItemParams;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP: ");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (aweme = videoItemParams.getAweme()) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        if (this.j.length() > 0) {
            ChapterService.Companion.get().LJII(hashCode(), false);
            this.j = "";
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String desc;
        Class<?> cls;
        VideoItemParams videoItemParams;
        Aweme aweme;
        super.onPageSelected(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: ");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        VideoItemParams videoItemParams2 = null;
        if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (aweme = videoItemParams.getAweme()) != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        Fragment fragment = getFragment();
        if (fragment != null && (cls = fragment.getClass()) != null && StringsKt__StringsKt.contains$default((CharSequence) cls.getName(), (CharSequence) "PinchDetail", false, 2, (Object) null)) {
            return;
        }
        ChapterService chapterService = ChapterService.Companion.get();
        IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
        if (currentViewHolderP2 != null) {
            videoItemParams2 = currentViewHolderP2.getVideoItemParams();
        }
        chapterService.LJI(Integer.valueOf(hashCode()), videoItemParams2);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme;
        VideoItemParams videoItemParams2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP: ");
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        String desc = null;
        if (currentViewHolderP != null && (videoItemParams2 = currentViewHolderP.getVideoItemParams()) != null && (aweme2 = videoItemParams2.getAweme()) != null) {
            desc = aweme2.getDesc();
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        ChapterService.Companion companion = ChapterService.Companion;
        Triple<Aweme, Integer, Integer> tripleLIZ = companion.get().LIZ();
        IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
        String str = "";
        if (currentViewHolderP2 == null || (videoItemParams = currentViewHolderP2.getVideoItemParams()) == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (tripleLIZ != null && tripleLIZ.getFirst() != null && Intrinsics.areEqual(tripleLIZ.getFirst().getAid(), aid)) {
            String aid2 = tripleLIZ.getFirst().getAid();
            if (aid2 != null) {
                str = aid2;
            }
            this.j = str;
            companion.get().LJII(hashCode(), true);
        }
    }
}
