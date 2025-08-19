package com.ss.android.ugc.aweme.feed.component;

import X.C1690660tzJ;
import X.C2127808Fd;
import X.C422390GaY;
import X.InterfaceC1021000cZD;
import X.InterfaceC1659530tB6;
import Y.ACallableS0S0001100_9;
import Y.ACallableS0S1002000_9;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlayHelper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.experiment.FeedWarnBackChooseBestVideoShowExp;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.warmboot.exp.FeedWarmBootOptDeleteTime;
import com.ss.android.ugc.aweme.feed.warmboot.exp.FeedWarmBootOptLeaveNum;
import com.ss.android.ugc.aweme.feed.warmboot.exp.FeedWarmBootSwitchToNextActiveTime;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedWarmBootOptComponent extends AbsFeedComponent {
    public static final /* synthetic */ int v = 0;
    public int j;
    public String k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f9819m;
    public boolean n;
    public final HashSet<String> o;
    public int p;
    public final Lazy q;
    public final FeedWarmBootOptComponent$handles$1 r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public long f9820t;
    public boolean u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedWarmBootOptComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Looper.myQueue().removeIdleHandler(this.r);
    }

    public final int LJJZ() {
        FeedUnreadIndexHolder feedUnreadIndexHolder = FeedUnreadIndexHolder.LIZ;
        String eventType = this.a.getFeedParamP().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        feedUnreadIndexHolder.getClass();
        return FeedUnreadIndexHolder.LIZLLL(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f9819m = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.feed.component.FeedWarmBootOptComponent$handles$1] */
    public FeedWarmBootOptComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1;
        this.l = -1L;
        this.o = new HashSet<>();
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 363));
        this.r = new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.feed.component.FeedWarmBootOptComponent$handles$1
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                LifecycleCoroutineScope lifecycleScope;
                Fragment fragment = this.LIZ.getFragment();
                if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                    lifecycleScope.launchWhenResumed(new FeedWarmBootOptComponent$handles$1$queueIdle$1$1(this.LIZ, null));
                    return false;
                }
                return false;
            }
        };
        this.s = 819200L;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        super.onPageSelected(i);
        if (this.p - i == 1 && this.u) {
            if (FeedWarnBackChooseBestVideoShowExp.LIZ()) {
                Task.callInBackground(new ACallableS0S0001100_9(this.f9820t, 2));
            } else {
                Task.callInBackground(new ACallableS0S0001100_9(1, this.f9820t, 3));
            }
        }
        this.u = false;
        this.p = i;
        this.f9819m = Math.max(i, this.f9819m);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
            this.o.add(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (AppMonitor.INSTANCE.isAppBackground()) {
            EnsureManager.ensureNotReachHere("background onResume");
            return;
        }
        boolean z = BgPlayHelper.LIZ;
        if (BgPlayHelper.LIZ(getCurrentAweme())) {
            return;
        }
        System.currentTimeMillis();
        if ((ActivityStack.getTopActivity() instanceof IMainActivity) && this.n) {
            this.f9820t = System.currentTimeMillis() - this.l;
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            if (listV3.isEmpty()) {
                this.n = false;
                return;
            }
            Task.callInBackground(new ACallableS0S0001100_9(1, this.f9820t, 1));
            String str = "";
            if (this.f9820t > ((Number) FeedWarmBootSwitchToNextActiveTime.LIZ.getValue()).intValue()) {
                if (FeedWarnBackChooseBestVideoShowExp.LIZ()) {
                    int i = this.j;
                    if (i < 0) {
                        String str2 = this.k;
                        if (str2 == null) {
                            str2 = "other";
                        }
                        Task.callInBackground(new ACallableS0S1002000_9(2, str2, 0));
                    } else {
                        int iMax = Math.max(i, LJJLIL());
                        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
                        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                            verticalViewPagerLJFF.LJJIL(iMax, false);
                        }
                        this.u = true;
                        Task.callInBackground(new ACallableS0S1002000_9(1, "", 0));
                    }
                } else {
                    int iLJJZ = LJJZ();
                    if (iLJJZ <= 0) {
                        C422390GaY.LIZ(2, 1, "unread");
                    } else {
                        Aweme item = this.a.feedDataContext().getItem(iLJJZ);
                        HashSet<String> hashSet = this.o;
                        if (item == null || (aid2 = item.getAid()) == null) {
                            aid2 = "";
                        }
                        if (hashSet.contains(aid2)) {
                            EnsureManager.ensureNotReachHere("already read this");
                            C422390GaY.LIZ(2, 1, "aweme_has_read");
                        } else {
                            int iMax2 = Math.max(iLJJZ, LJJLIL());
                            VerticalViewPager verticalViewPagerLJFF2 = this.a.feedViewPagerContext().LJFF();
                            if ((verticalViewPagerLJFF2 instanceof VerticalViewPager) && verticalViewPagerLJFF2 != null) {
                                verticalViewPagerLJFF2.LJJIL(iMax2, false);
                            }
                            this.u = true;
                            C422390GaY.LIZ(1, 1, "");
                        }
                    }
                }
            } else if (FeedWarnBackChooseBestVideoShowExp.LIZ()) {
                Task.callInBackground(new ACallableS0S1002000_9(2, "duration_not_enough", 0));
            } else {
                C422390GaY.LIZ(2, 1, "duration_not_enough");
            }
            if (this.f9820t >= ((Number) FeedWarmBootOptDeleteTime.LIZ.getValue()).intValue()) {
                C2127808Fd c2127808Fd = new C2127808Fd();
                HashSet<String> hashSet2 = new HashSet<>();
                int size = listV3.size() - ((Number) FeedWarmBootOptLeaveNum.LIZ.getValue()).intValue();
                for (int iLJJLIL = LJJLIL() + 1; iLJJLIL < size; iLJJLIL++) {
                    String aid3 = listV3.get(iLJJLIL).getAid();
                    if (aid3 != null) {
                        hashSet2.add(aid3);
                    }
                }
                if (hashSet2.size() > 0) {
                    c2127808Fd.LIZ.LJFF = hashSet2;
                    Aweme currentAweme = getCurrentAweme();
                    if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
                        str = aid;
                    }
                    c2127808Fd.LIZ.LIZLLL = str;
                    int iLJJLIL2 = LJJLIL();
                    DeleteParams deleteParams = c2127808Fd.LIZ;
                    deleteParams.LIZJ = iLJJLIL2;
                    deleteParams.LIZIZ = 4;
                    deleteParams.LIZ = 1;
                    IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
                    DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
                    Intrinsics.checkNotNullExpressionValue(deleteParamsLIZ, "build(...)");
                    iFeedDataContextFeedDataContext.LIZ(deleteParamsLIZ, "none");
                }
            }
            if (LJJLIL() >= this.a.feedDataContext().v3().size() - 3) {
                this.a.feedDataContext().LJII(new InterfaceC1021000cZD() { // from class: X.094m
                    @Override // X.InterfaceC1021000cZD
                    public final void LIZ(FeedItemList originData, FeedItemList newData) {
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(originData, "originData");
                        Intrinsics.checkNotNullParameter(newData, "newData");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("originData  ");
                        List<Aweme> items = originData.getItems();
                        Integer numValueOf2 = null;
                        if (items != null) {
                            numValueOf = Integer.valueOf(items.size());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" newData: ");
                        List<Aweme> items2 = newData.getItems();
                        if (items2 != null) {
                            numValueOf2 = Integer.valueOf(items2.size());
                        }
                        sb.append(numValueOf2);
                        ALog.i("FeedWarmBoot", StringBuilderCache.release(sb));
                    }
                });
            }
        }
        this.n = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Looper.myQueue().addIdleHandler(this.r);
    }
}
