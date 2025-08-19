package com.ss.android.ugc.aweme.feed.plato.common.pure_card;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PureCardModeExtentsions {
    public static final PureCardModeExtentsions LIZ = new PureCardModeExtentsions();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PureCardModeExtentsions$list$2) new Function0<List<? extends PureCardModeContributor>>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardModeExtentsions$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends PureCardModeContributor> invoke() {
            PureCardModeContributor.x0.getClass();
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_feed_plato_common_pure_card_PureCardModeContributor = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_common_pure_card_PureCardModeContributor(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_common_pure_card_PureCardModeContributor, "getServices(...)");
            return CollectionsKt___CollectionsKt.sortedWith(setCom_ss_android_ugc_aweme_feed_plato_common_pure_card_PureCardModeContributor, new Comparator() { // from class: X.033g
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(((IFeedExt) t2).getId(), ((IFeedExt) t3).getId());
                }
            });
        }
    });

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (aweme == null) {
            return false;
        }
        LIZ.getClass();
        List list = (List) LIZIZ.getValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((PureCardModeContributor) it.next()).vd(aweme, param)) {
                    return true;
                }
            }
        }
        return false;
    }
}
