package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom;

import X.C03UJ;
import X.C0K20;
import X.C0Z65;
import X.C1202010hHA;
import X.C1202270hHa;
import X.C1202530hI0;
import X.C900590ZEo;
import X.C938603ev;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiRemoveCommendExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiChatFeedViewBottom {
    public final C0Z65 LIZ;
    public final Function0<FragmentActivity> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Function3<Integer, Integer, Integer, Unit> LJFF;
    public final Function3<Integer, Integer, Integer, Unit> LJI;
    public final float LJII;
    public final float LJIIIIZZ;

    public final C1202270hHa LIZJ() {
        return (C1202270hHa) this.LIZLLL.getValue();
    }

    public final boolean LIZLLL() {
        int assignmentPosition;
        int assignmentPosition2;
        int height;
        int iComputeVerticalScrollRange;
        int iComputeVerticalScrollExtent;
        int i;
        boolean z;
        MutableLiveData<Boolean> mutableLiveData;
        C0Z65 c0z65 = this.LIZ;
        if (c0z65 != null) {
            int itemCount = c0z65.getItemCount() - 1;
            int iFindLastVisibleItemPosition = c0z65.findLastVisibleItemPosition();
            int firstVisibleItemPosition = c0z65.getFirstVisibleItemPosition();
            int iLJIIJJI = c0z65.LJIIJJI();
            CachalotCard cachalotCard = (CachalotCard) CollectionsKt___CollectionsKt.firstOrNull((List) c0z65.LLZZZZ());
            int iComputeVerticalScrollOffset = -1;
            if (cachalotCard != null) {
                assignmentPosition = cachalotCard.getAssignmentPosition();
            } else {
                assignmentPosition = -1;
            }
            CachalotCard cachalotCard2 = (CachalotCard) CollectionsKt___CollectionsKt.lastOrNull((List) c0z65.LLZZZZ());
            if (cachalotCard2 != null) {
                assignmentPosition2 = cachalotCard2.getAssignmentPosition();
            } else {
                assignmentPosition2 = -1;
            }
            if (iFindLastVisibleItemPosition < assignmentPosition2) {
                iFindLastVisibleItemPosition = assignmentPosition2;
            }
            if (firstVisibleItemPosition != -1) {
                if (firstVisibleItemPosition > assignmentPosition) {
                    firstVisibleItemPosition = assignmentPosition;
                }
                if (firstVisibleItemPosition == 0 && iFindLastVisibleItemPosition == itemCount && assignmentPosition2 == iLJIIJJI) {
                    return true;
                }
            }
            RecyclerView recyclerView = c0z65.getRecyclerView();
            if (recyclerView != null) {
                height = recyclerView.getHeight();
            } else {
                height = 0;
            }
            RecyclerView recyclerView2 = c0z65.getRecyclerView();
            if (recyclerView2 != null) {
                iComputeVerticalScrollRange = recyclerView2.computeVerticalScrollRange();
            } else {
                iComputeVerticalScrollRange = 0;
            }
            RecyclerView recyclerView3 = c0z65.getRecyclerView();
            if (recyclerView3 != null) {
                iComputeVerticalScrollExtent = recyclerView3.computeVerticalScrollExtent();
            } else {
                iComputeVerticalScrollExtent = 0;
            }
            RecyclerView recyclerView4 = c0z65.getRecyclerView();
            if (recyclerView4 != null) {
                iComputeVerticalScrollOffset = recyclerView4.computeVerticalScrollOffset();
            }
            int i2 = iComputeVerticalScrollRange - iComputeVerticalScrollExtent;
            Keva keva = C03UJ.LIZ;
            if (keva != null) {
                i = keva.getInt("key_searchaibase_keyboardheight", 0);
            } else {
                i = 0;
            }
            C1202270hHa c1202270hHaLIZJ = LIZJ();
            if ((c1202270hHaLIZJ == null || (mutableLiveData = c1202270hHaLIZJ.c) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) && ((!(z = C1202530hI0.LIZ) && iComputeVerticalScrollOffset < i && iLJIIJJI >= itemCount) || ((z && i2 < i && iComputeVerticalScrollRange > 10) || (iComputeVerticalScrollRange < height && iComputeVerticalScrollRange > 10)))) {
                return true;
            }
        }
        return false;
    }

    public final void LJ() {
        int assignmentPosition;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        FeedModel data;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        BusinessDataItem businessDataItem;
        Integer type;
        MutableLiveData<Boolean> mutableLiveData7;
        C0Z65 c0z65 = this.LIZ;
        if (c0z65 != null) {
            C1202270hHa c1202270hHaLIZJ = LIZJ();
            int i = 0;
            if (c1202270hHaLIZJ != null && c1202270hHaLIZJ.e) {
                return;
            }
            C1202270hHa c1202270hHaLIZJ2 = LIZJ();
            if (c1202270hHaLIZJ2 != null && (mutableLiveData7 = c1202270hHaLIZJ2.c) != null && Intrinsics.areEqual(mutableLiveData7.getValue(), Boolean.TRUE)) {
                return;
            }
            if (!SearchAiRemoveCommendExperiment.LIZ() && (data = c0z65.getData()) != null && (flatList = data.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList)) != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null && (type = businessDataItem.getType()) != null && type.intValue() == 666981) {
                i = 1;
            }
            int itemCount = (c0z65.getItemCount() - 1) - i;
            int iFindLastVisibleItemPosition = c0z65.findLastVisibleItemPosition();
            CachalotCard cachalotCard = (CachalotCard) CollectionsKt___CollectionsKt.lastOrNull((List) c0z65.LLZZZZ());
            if (cachalotCard != null) {
                assignmentPosition = cachalotCard.getAssignmentPosition();
            } else {
                assignmentPosition = -1;
            }
            if (iFindLastVisibleItemPosition < assignmentPosition) {
                iFindLastVisibleItemPosition = assignmentPosition;
            }
            if (iFindLastVisibleItemPosition == -1) {
                return;
            }
            if (itemCount < iFindLastVisibleItemPosition) {
                C1202270hHa c1202270hHaLIZJ3 = LIZJ();
                if (c1202270hHaLIZJ3 != null && (mutableLiveData6 = c1202270hHaLIZJ3.a) != null) {
                    mutableLiveData6.setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (itemCount == iFindLastVisibleItemPosition) {
                float fI = c0z65.i(itemCount);
                if (fI > this.LJIIIIZZ) {
                    C1202270hHa c1202270hHaLIZJ4 = LIZJ();
                    if (c1202270hHaLIZJ4 == null || (mutableLiveData5 = c1202270hHaLIZJ4.a) == null) {
                        return;
                    }
                    mutableLiveData5.setValue(Boolean.FALSE);
                    return;
                }
                if ((itemCount > 6 || fI >= (-this.LJII)) && !LIZLLL()) {
                    C1202270hHa c1202270hHaLIZJ5 = LIZJ();
                    if (c1202270hHaLIZJ5 == null || (mutableLiveData3 = c1202270hHaLIZJ5.a) == null) {
                        return;
                    }
                    mutableLiveData3.setValue(Boolean.TRUE);
                    return;
                }
                C1202270hHa c1202270hHaLIZJ6 = LIZJ();
                if (c1202270hHaLIZJ6 != null && (mutableLiveData4 = c1202270hHaLIZJ6.a) != null) {
                    mutableLiveData4.setValue(null);
                    return;
                }
                return;
            }
            if (c0z65.i(itemCount) <= 0) {
                return;
            }
            if (LIZLLL()) {
                C1202270hHa c1202270hHaLIZJ7 = LIZJ();
                if (c1202270hHaLIZJ7 != null && (mutableLiveData2 = c1202270hHaLIZJ7.a) != null) {
                    mutableLiveData2.setValue(null);
                    return;
                }
                return;
            }
            C1202270hHa c1202270hHaLIZJ8 = LIZJ();
            if (c1202270hHaLIZJ8 == null || (mutableLiveData = c1202270hHaLIZJ8.a) == null) {
                return;
            }
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    public final void LJFF(Fragment fragment) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        NextLiveData<SearchAiQueryData> nextLiveData;
        MutableLiveData<Boolean> mutableLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1202270hHa c1202270hHaLIZJ = LIZJ();
        if (c1202270hHaLIZJ != null && (mutableLiveData3 = c1202270hHaLIZJ.g) != null) {
            mutableLiveData3.observe(fragment, new C0K20(new ALambdaS905S0100000_21(this, 154)));
        }
        C1202010hHA c1202010hHA = (C1202010hHA) this.LJ.getValue();
        if (c1202010hHA != null && (nextLiveData = c1202010hHA.a) != null) {
            nextLiveData.observe(fragment, new C0K20(new ALambdaS910S0100000_26(this, 301)));
        }
        C1202270hHa c1202270hHaLIZJ2 = LIZJ();
        if (c1202270hHaLIZJ2 != null && (mutableLiveData2 = c1202270hHaLIZJ2.c) != null) {
            mutableLiveData2.observe(fragment, new C0K20(new ALambdaS910S0100000_26(this, 299)));
        }
        C1202270hHa c1202270hHaLIZJ3 = LIZJ();
        if (c1202270hHaLIZJ3 != null && (mutableLiveData = c1202270hHaLIZJ3.d) != null) {
            mutableLiveData.observe(fragment, new C0K20(new ALambdaS910S0100000_26(this, 300)));
        }
        C0Z65 c0z65 = this.LIZ;
        if (c0z65 != null) {
            c0z65.E(new View.OnLayoutChangeListener() { // from class: X.0hKw
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.a.LJ();
                }
            });
        }
        C0Z65 c0z652 = this.LIZ;
        if (c0z652 != null) {
            c0z652.J(new C900590ZEo() { // from class: X.0hKv
                @Override // X.C900590ZEo, X.C0ZFA
                public final void LIZIZ(int i, int i2) {
                    this.b.LJ();
                }
            });
        }
    }

    public final void LIZIZ(int i, boolean z) {
        if (i <= 0) {
            return;
        }
        if (z) {
            C0Z65 c0z65 = this.LIZ;
            if (c0z65 != null) {
                c0z65.smoothScrollBy(0, i);
                return;
            }
            return;
        }
        C0Z65 c0z652 = this.LIZ;
        if (c0z652 == null) {
            return;
        }
        c0z652.scrollBy(0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchAiChatFeedViewBottom(C0Z65 c0z65, Function0<? extends FragmentActivity> getActivity, Function0<Unit> updateViewPadding) {
        Intrinsics.checkNotNullParameter(getActivity, "getActivity");
        Intrinsics.checkNotNullParameter(updateViewPadding, "updateViewPadding");
        this.LIZ = c0z65;
        this.LIZIZ = getActivity;
        this.LIZJ = updateViewPadding;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 558));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 557));
        this.LJFF = new ALambdaS1012S0100000_26(this, 8);
        this.LJI = new ALambdaS1012S0100000_26(this, 9);
        this.LJII = C938603ev.LIZ(50);
        this.LJIIIIZZ = C938603ev.LIZ(70);
    }

    public static void LIZ(final SearchAiChatFeedViewBottom searchAiChatFeedViewBottom, final boolean z, int i) {
        int i2;
        int bottom;
        int top;
        final int bottom2;
        List<FeedStructModel> flatList;
        List listReversed;
        FeedStructModel feedStructModel;
        FeedModel data;
        List<FeedStructModel> flatList2;
        FeedStructModel feedStructModel2;
        BusinessDataItem businessDataItem;
        Integer type;
        if ((i & 1) != 0) {
            z = false;
        }
        final C0Z65 c0z65 = searchAiChatFeedViewBottom.LIZ;
        if (c0z65 != null) {
            if (!SearchAiRemoveCommendExperiment.LIZ() && (data = c0z65.getData()) != null && (flatList2 = data.getFlatList()) != null && (feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) flatList2)) != null && (businessDataItem = feedStructModel2.getBusinessDataItem()) != null && (type = businessDataItem.getType()) != null && type.intValue() == 666981) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            final int itemCount = (c0z65.getItemCount() - 1) - i2;
            View viewFindViewByPosition = c0z65.findViewByPosition(itemCount);
            if (viewFindViewByPosition != null) {
                bottom = viewFindViewByPosition.getBottom();
            } else {
                bottom = 0;
            }
            View viewFindViewByPosition2 = c0z65.findViewByPosition(itemCount);
            if (viewFindViewByPosition2 != null) {
                top = viewFindViewByPosition2.getTop();
            } else {
                top = 0;
            }
            RecyclerView recyclerView = c0z65.getRecyclerView();
            if (recyclerView != null) {
                bottom2 = recyclerView.getBottom();
            } else {
                bottom2 = 0;
            }
            try {
                if (bottom == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("    2doScrollToNodeBottomAttachList() called ,viewBottom=0: stickToTop=");
                    sb.append(false);
                    sb.append(" lastCardTop=");
                    sb.append((Object) null);
                    sb.append(' ');
                    StringBuilderCache.release(sb);
                    FeedModel data2 = c0z65.getData();
                    if (data2 != null && (flatList = data2.getFlatList()) != null && (listReversed = CollectionsKt___CollectionsKt.reversed(flatList)) != null && (feedStructModel = (FeedStructModel) listReversed.get(i2)) != null) {
                        c0z65.LJJIJIIJI(feedStructModel, 0);
                    }
                    ThreadExtensionKt.postOnUiThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom.SearchAiChatFeedViewBottom$doScrollToNodeBottomAttachList$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            int bottom3;
                            View viewFindViewByPosition3 = c0z65.findViewByPosition(itemCount);
                            if (viewFindViewByPosition3 != null) {
                                bottom3 = viewFindViewByPosition3.getBottom();
                            } else {
                                bottom3 = 0;
                            }
                            int i3 = bottom3 - bottom2;
                            if (bottom3 != 0) {
                                searchAiChatFeedViewBottom.LIZIZ(i3, z);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                int i3 = bottom - bottom2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("    doScrollToNodeBottomAttachList: top=");
                sb2.append(top);
                sb2.append(" offset=");
                sb2.append(i3);
                sb2.append("  index=");
                sb2.append(itemCount);
                sb2.append(" lastCardTop=");
                sb2.append((Object) null);
                StringBuilderCache.release(sb2);
                searchAiChatFeedViewBottom.LIZIZ(i3, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.bot.SearchAiChatFeedViewBottom", "doScrollToNodeBottomAttachList", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
