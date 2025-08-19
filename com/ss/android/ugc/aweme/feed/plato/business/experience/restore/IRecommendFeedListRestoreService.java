package com.ss.android.ugc.aweme.feed.plato.business.experience.restore;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public interface IRecommendFeedListRestoreService {
    List<String> LIZ();

    FeedItemList LIZIZ(List<String> list);

    void LIZJ();

    boolean LIZLLL(RestoreScene restoreScene, Function0<? extends List<? extends Aweme>> function0);

    boolean LJ();

    void LJFF(int i, long j, List list);

    void LJI();

    void LJII(String str);

    void LJIIIIZZ();
}
