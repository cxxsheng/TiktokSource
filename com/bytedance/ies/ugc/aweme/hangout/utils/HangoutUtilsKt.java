package com.bytedance.ies.ugc.aweme.hangout.utils;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.HangoutCommonLynxCard;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(64));

    public static final Keva LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static final boolean LJII(HangoutFeedRequestParam hangoutFeedRequestParam) {
        if (hangoutFeedRequestParam != null && hangoutFeedRequestParam.getSourceType() == 6) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!LJI(aweme)) {
            if (LJ(aweme) && LIZLLL(aweme.hangoutCardStruct)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(HangoutCardStruct hangoutCardStruct) {
        HangoutCommonLynxCard commonLynxCard;
        if (hangoutCardStruct == null || hangoutCardStruct.getType() != 1000 || (commonLynxCard = hangoutCardStruct.getCommonLynxCard()) == null || commonLynxCard.getSchema() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Aweme aweme) {
        HangoutCardStruct hangoutCardStruct;
        if (aweme == null || aweme.getAwemeType() != 126 || (hangoutCardStruct = aweme.hangoutCardStruct) == null || hangoutCardStruct.getCard() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 150 || aweme.imageRelatedCard == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        HangoutCardStruct hangoutCardStruct;
        HangoutCommonLynxCard commonLynxCard;
        if (aweme == null || (hangoutCardStruct = aweme.hangoutCardStruct) == null || (commonLynxCard = hangoutCardStruct.getCommonLynxCard()) == null || commonLynxCard.getCardType() != 6) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(Aweme aweme) {
        HangoutClientExtra hangoutClientExtra;
        if (aweme == null || (hangoutClientExtra = aweme.getHangoutClientExtra()) == null || hangoutClientExtra.LJFF() == null) {
            return false;
        }
        return true;
    }

    public static void LJIIJJI(RecyclerView recyclerView) {
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            } else if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            } else {
                recyclerView.scrollToPosition(0);
            }
        }
    }

    public static final AfterFeedExtra.SugSource LIZIZ(Aweme aweme) {
        String aid;
        long jCurrentTimeMillis;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() != 0) {
            String aid2 = aweme.getAid();
            Long l = (Long) aweme.getOtherParam("click_timestamp");
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return new AfterFeedExtra.SugSource(aid2, Long.valueOf(jCurrentTimeMillis));
        }
        return null;
    }

    public static final int LJFF(Aweme aweme) {
        String aid;
        HangoutClientExtra hangoutClientExtra;
        Integer numValueOf;
        if (aweme == null || (aid = aweme.getAid()) == null || aid.length() == 0 || (hangoutClientExtra = aweme.getHangoutClientExtra()) == null || (numValueOf = Integer.valueOf(hangoutClientExtra.LJI())) == null || numValueOf.intValue() != 6) {
            return 0;
        }
        return 1;
    }

    public static final <T, U> boolean LJIIJ(List<? extends T> list, List<? extends U> list2, Function2<? super T, ? super U, Boolean> block) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(list2, "list");
        Intrinsics.checkNotNullParameter(block, "block");
        if (list.size() < list2.size()) {
            return false;
        }
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!block.invoke(list.get(i), obj).booleanValue()) {
                return false;
            }
            i = i2;
        }
        return true;
    }

    public static final void LJIIL(Object obj, String key, StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Integer) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('&');
            sb2.append(key);
            sb2.append('=');
            sb2.append(((Number) obj).intValue());
            sb.append(StringBuilderCache.release(sb2));
            return;
        }
        if (obj instanceof Long) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('&');
            sb3.append(key);
            sb3.append('=');
            sb3.append(((Number) obj).longValue());
            sb.append(StringBuilderCache.release(sb3));
            return;
        }
        if (obj instanceof String) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('&');
            sb4.append(key);
            sb4.append('=');
            sb4.append((String) obj);
            sb.append(StringBuilderCache.release(sb4));
            return;
        }
        if (!(obj instanceof Boolean)) {
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append('&');
        sb5.append(key);
        sb5.append('=');
        sb5.append(((Boolean) obj).booleanValue());
        sb.append(StringBuilderCache.release(sb5));
    }
}
