package com.ss.android.ugc.aweme.discover.ui;

import X.C1167410gNM;
import X.C1176470gby;
import X.C1178580gfN;
import X.C1181120gjT;
import X.C1211300hW9;
import X.C899580ZAr;
import X.C899750ZBi;
import X.C938603ev;
import X.C960630azq;
import X.HandlerC276560Alv;
import X.RunnableC1176460gbx;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.ui.PopoverGuideHelper;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchColumnChangeTipsShowEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.settings.SearchMultiColumnTipsConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PopoverGuideHelper {
    public static final Lazy<Keva> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(227));
    public static final Lazy<Keva> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(228));
    public final Activity LIZ;
    public final View LIZIZ;
    public Runnable LIZJ;
    public DuxPopover LIZLLL;
    public HandlerC276560Alv LJ;
    public HandlerC276560Alv LJFF;
    public RunnableC1176460gbx LJI;

    public static boolean LIZ() {
        if (!C899750ZBi.LIZ().getBoolean("key_keva_double_column_top_bar_clicked", false) && !C899750ZBi.LIZ().getBoolean("key_keva_double_column_bottom_bar_clicked", false)) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        C899750ZBi.LIZ().storeInt("key_keva_show_guide_column_switch_consume_times", C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_consume_times", 0) + 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTimes is ");
        sb.append(C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_consume_times", 0));
        C1181120gjT.LIZ("PopoverGuideHelper", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(long j) {
        C899750ZBi.LIZ().storeLong("key_keva_show_guide_column_switch_pop_time", j + C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_interval_time", 0L));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePopTime is ");
        sb.append(C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_pop_time", 0L));
        C1181120gjT.LIZ("PopoverGuideHelper", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String str) {
        String str2;
        SearchCommonMobParam searchCommonMobParamLIZ;
        FragmentActivity fragmentActivity;
        C899580ZAr value;
        EventBusWrapper.post(new C960630azq("others"));
        DuxPopover.Builder builder = new DuxPopover.Builder(this.LIZ);
        builder.setBubbleText(str);
        builder.setOutSideTouchable(false);
        builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
        DuxPopover duxPopoverBuild = builder.build();
        this.LIZLLL = duxPopoverBuild;
        float fLIZ = C938603ev.LIZ(25);
        duxPopoverBuild.show(this.LIZIZ, 80, false, duxPopoverBuild.getMeasuredWidth() - fLIZ, (-duxPopoverBuild.getMeasuredWidth()) + DuxPopoverLayout.C + ((int) fLIZ) + ((int) C938603ev.LIZ(5)), (int) C938603ev.LIZ(5));
        Activity activity = this.LIZ;
        String str3 = null;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (value = ((SearchKeywordViewModel) ViewModelProviders.of(fragmentActivity).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null) {
            str2 = value.LIZ;
        } else {
            str2 = null;
        }
        SearchColumnChangeTipsShowEvent searchColumnChangeTipsShowEvent = new SearchColumnChangeTipsShowEvent();
        searchColumnChangeTipsShowEvent.LJJIJIIJI("general_search");
        searchColumnChangeTipsShowEvent.LJJJLZIJ("click_search_anchor");
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str3 = searchCommonMobParamLIZ.LIZ;
        }
        searchColumnChangeTipsShowEvent.LJJLL(str3);
        searchColumnChangeTipsShowEvent.LJJZ(str2);
        searchColumnChangeTipsShowEvent.LJJI("change_method", "top");
        searchColumnChangeTipsShowEvent.LJLIIIL("general");
        searchColumnChangeTipsShowEvent.LJJII(this.LIZIZ, "a1128.b9768.c89583.d0");
        searchColumnChangeTipsShowEvent.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0gbx, java.lang.Runnable] */
    public final void LIZJ(boolean z) {
        boolean z2;
        int i;
        final String str;
        long j;
        LifecycleOwner lifecycleOwner;
        HandlerC276560Alv handlerC276560Alv;
        RunnableC1176460gbx runnableC1176460gbx = this.LJI;
        if (runnableC1176460gbx != null && (handlerC276560Alv = this.LJ) != null) {
            QmiHandler.removeCallbacks2(handlerC276560Alv, runnableC1176460gbx);
        }
        SearchMultiColumnTipsConfig searchMultiColumnTipsConfig = C1176470gby.LIZ;
        C1181120gjT.LIZ("PopoverGuideHelper", "pull SearchMultiColumnTipsConfigSettings");
        if (searchMultiColumnTipsConfig.getVersion() == -1 && C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_cur_version", -1) == -1) {
            return;
        }
        C1181120gjT.LIZ("PopoverGuideHelper", "SearchMultiColumnTipsConfigSettings version is valid");
        int type = searchMultiColumnTipsConfig.getType();
        if (z) {
            if (type == 1) {
                return;
            }
        } else if (type == 2) {
            return;
        }
        C1181120gjT.LIZ("PopoverGuideHelper", "type is valid");
        if (C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_cur_version", -1) < searchMultiColumnTipsConfig.getVersion()) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFetchedNewVersion: ");
        sb.append(z2);
        C1181120gjT.LIZ("PopoverGuideHelper", StringBuilderCache.release(sb));
        boolean z3 = C1167410gNM.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z2) {
            C899750ZBi.LIZ().storeInt("key_keva_show_guide_column_switch_type", searchMultiColumnTipsConfig.getType());
            float f = 3600000;
            C899750ZBi.LIZ().storeLong("key_keva_show_guide_column_switch_interval_time", (long) (searchMultiColumnTipsConfig.getIntervalTime() * f));
            C899750ZBi.LIZ().storeInt("key_keva_show_guide_column_switch_times", searchMultiColumnTipsConfig.getTimes());
            C899750ZBi.LIZ().storeInt("key_keva_show_guide_column_switch_cur_version", searchMultiColumnTipsConfig.getVersion());
            C899750ZBi.LIZ().storeLong("key_keva_show_guide_column_switch_total_time", (long) (searchMultiColumnTipsConfig.getTotalTime() * f));
            C899750ZBi.LIZ().storeLong("key_keva_show_guide_column_switch_end_time", ((long) (searchMultiColumnTipsConfig.getTotalTime() * f)) + jCurrentTimeMillis);
            C899750ZBi.LIZ().storeLong("key_keva_show_guide_column_switch_pop_time", jCurrentTimeMillis);
            i = 0;
            C899750ZBi.LIZ().storeInt("key_keva_show_guide_column_switch_consume_times", 0);
        } else {
            i = 0;
        }
        if (C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_consume_times", i) >= C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_times", i)) {
            return;
        }
        C1181120gjT.LIZ("PopoverGuideHelper", "checkConsumeTimes is valid");
        if (z) {
            str = "切换为单列模式";
        } else if (C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            str = "切换为多列模式";
        } else {
            str = "切换为双列模式";
        }
        if (jCurrentTimeMillis >= C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_end_time", 0L)) {
            LIZIZ(str);
            C899750ZBi.LIZ().storeInt("key_keva_show_guide_column_switch_consume_times", C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_times", 0));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("curTime >= endTime, 消费次数为 ");
            sb2.append(C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_consume_times", 0));
            C1181120gjT.LIZ("PopoverGuideHelper", StringBuilderCache.release(sb2));
            return;
        }
        long j2 = C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_pop_time", 0L);
        if (jCurrentTimeMillis >= j2) {
            LIZIZ(str);
            LIZLLL(jCurrentTimeMillis);
            LJ();
            C1181120gjT.LIZ("PopoverGuideHelper", "curTime >= popTime");
            j = C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_interval_time", 0L);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("curTime < popTime, set popDelay is ");
            j = j2 - jCurrentTimeMillis;
            sb3.append(j);
            C1181120gjT.LIZ("PopoverGuideHelper", StringBuilderCache.release(sb3));
        }
        ComponentCallbacks2 componentCallbacks2 = this.LIZ;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null) {
            HandlerC276560Alv handlerC276560Alv2 = this.LJ;
            if (handlerC276560Alv2 == null) {
                HandlerC276560Alv handlerC276560Alv3 = new HandlerC276560Alv(lifecycleOwner);
                QmiHandler.setName2(handlerC276560Alv3, "PopoverGuideHelper_triggerTipsShownStrategy");
                handlerC276560Alv2 = handlerC276560Alv3;
            }
            this.LJ = handlerC276560Alv2;
            ?? r1 = new Runnable() { // from class: X.0gbx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HandlerC276560Alv handlerC276560Alv4;
                    boolean z4 = C1167410gNM.LIZ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.a.getClass();
                    if (!PopoverGuideHelper.LIZ()) {
                        this.a.getClass();
                        if (C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_consume_times", 0) < C899750ZBi.LIZ().getInt("key_keva_show_guide_column_switch_times", 0) && this.a.LIZIZ.isShown() && jCurrentTimeMillis2 <= C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_end_time", 0L)) {
                            C1181120gjT.LIZ("PopoverGuideHelper", "execute timer success");
                            this.a.LIZIZ(str);
                            this.a.getClass();
                            PopoverGuideHelper.LIZLLL(jCurrentTimeMillis2);
                            this.a.getClass();
                            PopoverGuideHelper.LJ();
                            PopoverGuideHelper popoverGuideHelper = this.a;
                            RunnableC1176460gbx runnableC1176460gbx2 = popoverGuideHelper.LJI;
                            if (runnableC1176460gbx2 != null) {
                                HandlerC276560Alv handlerC276560Alv5 = popoverGuideHelper.LJ;
                                if (handlerC276560Alv5 != null) {
                                    QmiHandler.removeCallbacks2(handlerC276560Alv5, runnableC1176460gbx2);
                                }
                                HandlerC276560Alv handlerC276560Alv6 = popoverGuideHelper.LJ;
                                if (handlerC276560Alv6 != null) {
                                    handlerC276560Alv6.postDelayed(runnableC1176460gbx2, C899750ZBi.LIZ().getLong("key_keva_show_guide_column_switch_interval_time", 0L));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    C1181120gjT.LIZ("PopoverGuideHelper", "execute timer failed");
                    PopoverGuideHelper popoverGuideHelper2 = this.a;
                    RunnableC1176460gbx runnableC1176460gbx3 = popoverGuideHelper2.LJI;
                    if (runnableC1176460gbx3 != null && (handlerC276560Alv4 = popoverGuideHelper2.LJ) != null) {
                        QmiHandler.removeCallbacks2(handlerC276560Alv4, runnableC1176460gbx3);
                    }
                }
            };
            this.LJI = r1;
            if (handlerC276560Alv2 != null) {
                QmiHandler.removeCallbacks2(handlerC276560Alv2, r1);
            }
            HandlerC276560Alv handlerC276560Alv4 = this.LJ;
            if (handlerC276560Alv4 != 0) {
                handlerC276560Alv4.postDelayed(r1, j);
            }
        }
    }

    public PopoverGuideHelper(Activity activity, View anchorView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LIZ = activity;
        this.LIZIZ = anchorView;
    }
}
