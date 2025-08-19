package kotlin.jvm.internal;

import X.C2179081A9v;
import X.C2345921GlX;
import X.C321390Cc2;
import X.C622090OLk;
import X.C622230OLy;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryRecyclerView;
import com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.monitor.thread.CollectInfo;
import com.tt.miniapp.monitor.thread.DurationStatistics;
import com.tt.miniapp.monitor.thread.LooperMonitorHolder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ALambdaS46S0500000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0500000_51 aLambdaS46S0500000_51, Object obj) {
        BdpTask.Stage it = (BdpTask.Stage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == BdpTask.Stage.FINISH) {
            T t2 = ((Ref.ObjectRef) aLambdaS46S0500000_51.l4).element;
            Intrinsics.checkNotNull(t2);
            ((DurationStatistics) ((Map.Entry) aLambdaS46S0500000_51.l2).getValue()).updateOnce(((BdpTask) t2).getElapsedTimeDurationUs()[1].longValue(), -1L);
            ((AtomicInteger) aLambdaS46S0500000_51.l1).decrementAndGet();
            if (((AtomicInteger) aLambdaS46S0500000_51.l1).get() == 0) {
                ((PuppetValue) aLambdaS46S0500000_51.l3).resume((HashMap) aLambdaS46S0500000_51.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0500000_51 aLambdaS46S0500000_51, Object obj) {
        long jLongValue;
        Long startUpTimeMs;
        ((DurationStatistics) aLambdaS46S0500000_51.l2).updateOnce(((Number) obj).longValue(), -1L);
        HashMap map = (HashMap) aLambdaS46S0500000_51.l0;
        Object key = ((Map.Entry) aLambdaS46S0500000_51.l3).getKey();
        CollectInfo collectInfo = new CollectInfo(((LooperMonitorHolder) ((Map.Entry) aLambdaS46S0500000_51.l3).getValue()).name, (DurationStatistics) aLambdaS46S0500000_51.l2);
        Map.Entry entry = (Map.Entry) aLambdaS46S0500000_51.l3;
        collectInfo.appContext = ((LooperMonitorHolder) entry.getValue()).appContext;
        BdpAppContext bdpAppContext = ((LooperMonitorHolder) entry.getValue()).appContext;
        if (bdpAppContext != null && (startUpTimeMs = bdpAppContext.getStartUpTimeMs()) != null) {
            jLongValue = startUpTimeMs.longValue();
        } else {
            jLongValue = ((LooperMonitorHolder) entry.getValue()).createTimeMs;
        }
        collectInfo.contextStartUpTimeMs = Long.valueOf(jLongValue);
        map.put(key, collectInfo);
        ((AtomicInteger) aLambdaS46S0500000_51.l1).decrementAndGet();
        if (((AtomicInteger) aLambdaS46S0500000_51.l1).get() == 0) {
            ((PuppetValue) aLambdaS46S0500000_51.l4).resume((HashMap) aLambdaS46S0500000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0500000_51 aLambdaS46S0500000_51, Object obj) {
        LinearLayoutManager linearLayoutManager;
        int left;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C2179081A9v.LIZ[((CategoryExpandView) aLambdaS46S0500000_51.l4).f.ordinal()];
        if (i != 1) {
            if (i == 2) {
                CategoryExpandView categoryExpandView = (CategoryExpandView) aLambdaS46S0500000_51.l4;
                C622090OLk c622090OLk = (C622090OLk) aLambdaS46S0500000_51.l3;
                categoryExpandView.getClass();
                new C622230OLy("livesdk_list_tab_more_click", c622090OLk).LJII("c19983.d324484");
                ((CategoryExpandView) aLambdaS46S0500000_51.l4).E1((CategoryRecyclerView) aLambdaS46S0500000_51.l0, (FrameLayout) aLambdaS46S0500000_51.l1, (RelativeLayout) aLambdaS46S0500000_51.l2);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            CategoryExpandView categoryExpandView2 = (CategoryExpandView) aLambdaS46S0500000_51.l4;
            C622090OLk c622090OLk2 = (C622090OLk) aLambdaS46S0500000_51.l3;
            categoryExpandView2.getClass();
            new C622230OLy("livesdk_list_tab_more_click", c622090OLk2).LJII("c19983.d324484");
            CategoryExpandView categoryExpandView3 = (CategoryExpandView) aLambdaS46S0500000_51.l4;
            CategoryRecyclerView categoryRecyclerView = (CategoryRecyclerView) aLambdaS46S0500000_51.l0;
            FrameLayout frameLayout = (FrameLayout) aLambdaS46S0500000_51.l1;
            RelativeLayout relativeLayout = (RelativeLayout) aLambdaS46S0500000_51.l2;
            categoryExpandView3.getClass();
            if (relativeLayout != null) {
                if (frameLayout.indexOfChild(categoryExpandView3) != -1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, categoryExpandView3);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(3, R.id.i3p);
                layoutParams.addRule(1, R.id.oyl);
                relativeLayout.addView(categoryExpandView3, layoutParams);
                categoryExpandView3.d.setBackgroundColor(-1);
                ECColorUtils.INSTANCE.getClass();
                categoryExpandView3.setBackgroundColor(ECColorUtils.LIZ("#80000000", 0));
                categoryExpandView3.b.setBackgroundResource(R.drawable.__res_0x7f081a32);
                View view = categoryExpandView3.b;
                int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(12);
                Intrinsics.checkNotNullParameter(view, "<this>");
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iLIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                }
                categoryExpandView3.c.setVisibility(0);
                categoryExpandView3.e.setVisibility(0);
                RecyclerView.LayoutManager layoutManager = categoryRecyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    Integer numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition());
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(linearLayoutManager.findFirstVisibleItemPosition());
                    if (viewFindViewByPosition != null) {
                        left = viewFindViewByPosition.getLeft();
                    } else {
                        left = 0;
                    }
                    categoryExpandView3.h = new Pair<>(numValueOf, Integer.valueOf(left));
                }
                if (frameLayout.indexOfChild(categoryRecyclerView) != -1) {
                    categoryExpandView3.g = Integer.valueOf(frameLayout.indexOfChild(categoryRecyclerView));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, categoryRecyclerView);
                }
                categoryExpandView3.e.addView(categoryRecyclerView, new FrameLayout.LayoutParams(-1, -2));
                final Context context = categoryExpandView3.getContext();
                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(context) { // from class: com.bytedance.android.livesdk.livecommerce.iron.ui.tab.CategoryExpandView$showExpandLayout$3
                    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams3) {
                        return new FlexboxLayoutManager.LayoutParams(layoutParams3);
                    }
                };
                flexboxLayoutManager.setFlexDirection(0);
                categoryRecyclerView.setLayoutManager(flexboxLayoutManager);
                C2345921GlX c2345921GlX = C2345921GlX.LIZ;
                int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(8);
                int iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(0);
                c2345921GlX.getClass();
                RecyclerView.ItemDecoration decoration = C2345921GlX.LIZIZ(3, iLIZJ2, iLIZJ3, true, true);
                Intrinsics.checkNotNullParameter(decoration, "decoration");
                categoryRecyclerView.LJJ();
                categoryRecyclerView.addItemDecoration(decoration);
                C321390Cc2.LIZIZ(categoryExpandView3, null, null, new ALambdaS125S0400000_51(categoryExpandView3, categoryRecyclerView, frameLayout, relativeLayout, 0));
                categoryExpandView3.f = CategoryExpandView.State.STATE_EXPANDED;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0500000_51(DurationStatistics durationStatistics, DurationStatistics durationStatistics2, HashMap<String, CollectInfo> map, Map.Entry<String, LooperMonitorHolder> entry, AtomicInteger atomicInteger, PuppetValue<HashMap<String, CollectInfo>> puppetValue) {
        super(1);
        this.$t = puppetValue;
        this.l2 = durationStatistics;
        this.l0 = durationStatistics2;
        this.l3 = map;
        this.l1 = entry;
        this.l4 = atomicInteger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0500000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<BdpTask> objectRef2, Map.Entry<BdpTask.TaskType, DurationStatistics> entry, AtomicInteger atomicInteger, PuppetValue<HashMap<String, CollectInfo>> puppetValue, HashMap<String, CollectInfo> map) {
        super(1);
        this.$t = map;
        this.l4 = objectRef;
        this.l2 = objectRef2;
        this.l1 = entry;
        this.l3 = atomicInteger;
        this.l0 = puppetValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0500000_51(CategoryExpandView categoryExpandView, C622090OLk c622090OLk, CategoryRecyclerView categoryRecyclerView, FrameLayout frameLayout, RelativeLayout relativeLayout, int i) {
        super(1);
        this.$t = i;
        this.l4 = categoryExpandView;
        this.l3 = c622090OLk;
        this.l0 = categoryRecyclerView;
        this.l1 = frameLayout;
        this.l2 = relativeLayout;
    }
}
