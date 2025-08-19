package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C1339190kqQ;
import X.C559490LqC;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MusicChartLifecyclerComponent extends AbsFeedComponent {
    public final IDetailFeedContext<DetailFeedParam> j;
    public final MusicChartDetailViewModel k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MusicChartLifecyclerComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicChartLifecyclerComponent(IDetailFeedContext<DetailFeedParam> detailFeedContext) {
        super(detailFeedContext.getFeedContext());
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = detailFeedContext;
        this.k = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(detailFeedContext, 214)).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        Music music;
        C1339190kqQ c1339190kqQ;
        super.onPageSelected(i);
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this.j.getFeedContext().feedDataContext().v3(), i);
        if (aweme != null) {
            MusicChartDetailViewModel musicChartDetailViewModel = this.k;
            synchronized (musicChartDetailViewModel) {
                Aweme aweme2 = (Aweme) musicChartDetailViewModel.j.getValue();
                String aid2 = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                    return;
                }
                Aweme aweme3 = (Aweme) musicChartDetailViewModel.j.getValue();
                musicChartDetailViewModel.dl1(aweme.getAid());
                musicChartDetailViewModel.i.setValue(aweme);
                musicChartDetailViewModel.al1();
                C1339190kqQ c1339190kqQ2 = (C1339190kqQ) musicChartDetailViewModel.l.getValue();
                if (c1339190kqQ2 != null && (music = c1339190kqQ2.LIZ) != null) {
                    long id = music.getId();
                    Music musicLJFF = MusicChartManager.LIZ.LJFF(musicChartDetailViewModel.a, aweme.getAid());
                    if (musicLJFF != null) {
                        long id2 = musicLJFF.getId();
                        if (id != id2 && musicChartDetailViewModel.d.getValue() != 0) {
                            LinkedHashMap linkedHashMap = (LinkedHashMap) musicChartDetailViewModel.d.getValue();
                            if (linkedHashMap != null && (c1339190kqQ = (C1339190kqQ) linkedHashMap.get(String.valueOf(id2))) != null) {
                                String musicId = String.valueOf(id);
                                if (aweme3 != null) {
                                    aid2 = aweme3.getAid();
                                }
                                Intrinsics.checkNotNullParameter(musicId, "musicId");
                                ((HashMap) musicChartDetailViewModel.u.getValue()).put(musicId, aid2);
                                musicChartDetailViewModel.k.setValue(c1339190kqQ);
                                C559490LqC.LIZIZ(10L);
                            }
                        }
                    }
                }
            }
        }
    }
}
