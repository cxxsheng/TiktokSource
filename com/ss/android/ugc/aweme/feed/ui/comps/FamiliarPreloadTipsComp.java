package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C0G0D;
import X.C1024650cf6;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C1025260cg5;
import X.C171800eX;
import X.C171900eY;
import X.C225600nD;
import X.C244400qF;
import X.C986103ma;
import X.InterfaceC1024630cf4;
import X.InterfaceC1024800cfL;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarPreloadTipsComp extends FamiliarAbsComp {
    public Pair<String, Integer> o;
    public boolean p;
    public boolean q;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarPreloadTipsComp";
    }

    public final void LJLJL(String str) {
        C986103ma.LIZ("FamiliarPreloadTipsComp", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarPreloadTipsComp(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public final void LJLL(Integer num) {
        LJLJL("展示埋点上报");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "show_tip");
        eventMapBuilderNewBuilder.appendParam("cache_type", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_preload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarPreloadTipsComp", "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarPreloadTipsComp", "mobShow", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1024650cf6 c1024650cf6XT;
        super.onPageSelected(i);
        if (i > 0) {
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
            Boolean boolValueOf = null;
            if (interfaceC1024630cf4LIZLLL != null) {
                c1024650cf6XT = interfaceC1024630cf4LIZLLL.XT();
            } else {
                c1024650cf6XT = null;
            }
            if (c1024650cf6XT instanceof C1024650cf6) {
                if (c1024650cf6XT != null) {
                    boolValueOf = Boolean.valueOf(c1024650cf6XT.LIZIZ);
                }
            } else {
                c1024650cf6XT = null;
            }
            if (C0G0D.LIZLLL(boolValueOf) && c1024650cf6XT != null) {
                C1025260cg5.LIZLLL(c1024650cf6XT);
            }
            this.p = true;
        }
    }

    public final boolean LJLJJLL(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache type: ");
        sb.append(num);
        LJLJL(StringBuilderCache.release(sb));
        int value = FamiliarFeedStashType.PRELOAD.getValue();
        if (num != null && num.intValue() == value) {
            int i = C171800eX.LIZ;
            if (C171800eX.LIZ != 2) {
                return true;
            }
        }
        int value2 = FamiliarFeedStashType.CACHE_UNREAD.getValue();
        if (num != null && num.intValue() == value2) {
            int i2 = C171800eX.LIZ;
            if (C171800eX.LIZ != 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJLLI(Aweme aweme, final Integer num) {
        QArchLiveData<Boolean> qArchLiveData;
        C1025020cfh c1025020cfhLJL;
        QArchLiveData<Boolean> qArchLiveData2;
        C1024650cf6 c1024650cf6XT;
        C1025020cfh c1025020cfhLJL2 = LJL();
        if (c1025020cfhLJL2 != null && (qArchLiveData = c1025020cfhLJL2.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (c1025020cfhLJL = LJL()) != null && (qArchLiveData2 = c1025020cfhLJL.a) != null && Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.TRUE)) {
            int i = C225600nD.LIZ;
            if (i == 1) {
                InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
                C1024650cf6 c1024650cf6 = null;
                if (interfaceC1024630cf4LIZLLL != null) {
                    c1024650cf6XT = interfaceC1024630cf4LIZLLL.XT();
                } else {
                    c1024650cf6XT = null;
                }
                if (c1024650cf6XT instanceof C1024650cf6) {
                    c1024650cf6 = c1024650cf6XT;
                }
                if (aweme != null && aweme.isCanPlay()) {
                    this.q = true;
                    if (c1024650cf6 != null) {
                        c1024650cf6.LJII(new InterfaceC1024800cfL() { // from class: X.0cf5
                            @Override // X.InterfaceC1024800cfL
                            public final void onShow() {
                                this.LIZ.LJLL(num);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            this.q = true;
            FragmentActivity nullableActivity = getNullableActivity();
            if (nullableActivity == null) {
                return;
            }
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            String str = C244400qF.LIZ;
            if (str == null || str.length() == 0) {
                str = "已加载最新作品";
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, nullableActivity, str, null, null, 0, false, null, false, 252, null);
            LJLL(num);
            return;
        }
        LJLJL("onUnreadRefreshResult return, 页面不可见");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        String first;
        Integer second;
        Integer numValueOf;
        String first2;
        String aid;
        String aid2;
        Integer second2;
        String aid3;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRefreshResult, preloadAid=");
        Pair<String, Integer> pair = this.o;
        String aid4 = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append(", type=");
        Pair<String, Integer> pair2 = this.o;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        sb.append(second);
        LJLJL(StringBuilderCache.release(sb));
        int i = C225600nD.LIZ;
        if (i != 1 && i != 2) {
            LJLJL("exp off");
            return;
        }
        if (this.p) {
            LJLJL("hasScrolled, return");
            return;
        }
        if (this.q) {
            LJLJL("hasShowed, return");
            return;
        }
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        int i2 = C171900eY.LIZ;
        if (i2 == 1) {
            Aweme currentItem = this.a.feedDataContext().getCurrentItem();
            if (currentItem != null) {
                aid3 = currentItem.getAid();
            } else {
                aid3 = null;
            }
            if (aweme != null) {
                numValueOf2 = Integer.valueOf(aweme.isFromFamiliarCache());
            } else {
                numValueOf2 = null;
            }
            if (LJLJJLL(numValueOf2)) {
                if (aweme != null) {
                    aid4 = aweme.getAid();
                }
                if (Intrinsics.areEqual(aid3, aid4)) {
                    LJLLI(aweme, numValueOf2);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 0) {
            return;
        }
        Pair<String, Integer> pair3 = this.o;
        if (pair3 != null && (first2 = pair3.getFirst()) != null && first2.length() != 0) {
            Aweme currentItem2 = this.a.feedDataContext().getCurrentItem();
            if (currentItem2 != null) {
                aid = currentItem2.getAid();
            } else {
                aid = null;
            }
            if (aweme != null && aweme.isFromFamiliarCache() == FamiliarFeedStashType.NONE.getValue() && Intrinsics.areEqual(first2, aweme.getAid())) {
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    LJLJL("刷新数据已就绪,提示气泡");
                    Pair<String, Integer> pair4 = this.o;
                    if (pair4 != null) {
                        second2 = pair4.getSecond();
                    } else {
                        second2 = null;
                    }
                    LJLLI(aweme, second2);
                }
            }
            this.o = null;
            return;
        }
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.isFromFamiliarCache());
        } else {
            numValueOf = null;
        }
        if (LJLJJLL(numValueOf)) {
            if (aweme != null) {
                aid4 = aweme.getAid();
            }
            this.o = TuplesKt.to(aid4, numValueOf);
            return;
        }
        this.o = null;
    }
}
