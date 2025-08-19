package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.C0YD0;
import X.C1181120gjT;
import X.C21629419e5;
import X.C2290971Ef6;
import X.C873440Y8d;
import X.C876030YIc;
import X.C878160YQh;
import X.C881650YbY;
import X.InterfaceC2290371Ee8;
import X.InterfaceC873680Y9b;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.ILynxCommodityGrid;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public final class CommodityGridChildPlayManager implements InterfaceC873680Y9b, InterfaceC2290371Ee8, View.OnAttachStateChangeListener {
    public final CommodityGridData a;
    public final CommodityGrid b;
    public final CommodityGridPlayManager c;
    public C881650YbY d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C2290971Ef6 h;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "contextPause()");
        if (!LIZJ()) {
            return;
        }
        LIZIZ(AFLambdaS379S0000000_21.get$arr$(110));
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "contextResume()");
        if (!LIZJ()) {
            return;
        }
        LIZIZ(AFLambdaS379S0000000_21.get$arr$(111));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "validCheck()");
        if (((RecyclerView) this.b.getView()).getLayoutManager() == null || ((ViewGroup) this.b.getView()).getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "pauseMedia()");
        ((a0) this.f.getValue()).LJIJ();
        if (!LIZJ()) {
            return;
        }
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "pauseAll()");
        if (LIZJ()) {
            LIZIZ(AFLambdaS379S0000000_21.get$arr$(112));
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        Long delayStartPlay;
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "playMedia()");
        ILynxCommodityGrid.PlayConfig playConfig = this.a.LJI;
        if (playConfig != null && (delayStartPlay = playConfig.getDelayStartPlay()) != null) {
            final long jLongValue = delayStartPlay.longValue();
            if (jLongValue > 0) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Eex
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((a0) this.a.f.getValue()).LJIILLIIL(jLongValue);
                    }
                });
                return;
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Eey
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((a0) this.a.f.getValue()).LJIILL();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("container(): ");
        sb.append(this.b.getView());
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
        return this.b.getView();
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "releaseMedia()");
        ((a0) this.f.getValue()).LIZ();
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "pauseAll()");
        if (LIZJ()) {
            LIZIZ(AFLambdaS379S0000000_21.get$arr$(112));
        }
    }

    @Override // X.InterfaceC2290371Ee8
    public final void LIZ(ILynxCommodityGrid.ActiveArea activeArea) {
        Intrinsics.checkNotNullParameter(activeArea, "activeArea");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActiveAreaChange(");
        sb.append(activeArea);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewOnAttachStateChangeListenerC1220090hkK viewOnAttachStateChangeListenerC1220090hkK = (ViewOnAttachStateChangeListenerC1220090hkK) this.e.getValue();
        viewOnAttachStateChangeListenerC1220090hkK.getClass();
        viewOnAttachStateChangeListenerC1220090hkK.LIZ();
        EventBusWrapper.register(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ((ViewOnAttachStateChangeListenerC1220090hkK) this.e.getValue()).onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
    }

    public final void LIZIZ(Function1<? super C0YD0, ? extends Object> function1) {
        List<Integer> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doForChildren(");
        sb.append(function1);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null && (list = c0yd0.LJIIIIZZ) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((Number) it.next()).intValue());
                if (c0yd0LIZIZ != null) {
                    function1.invoke(c0yd0LIZIZ);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.view.View] */
    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        C0YD0 c0yd0;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!ViewCompat.isAttachedToWindow(this.b.getView())) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                Context context = this.b.getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(context);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            } else {
                return;
            }
        }
        if (event.LIZ == 21) {
            if (this.b.getView() != 0) {
                C878160YQh.LIZ.LIZ(null);
            }
            Object obj = event.LIZIZ;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && aweme.getAid() != null && aweme.getAwemeType() != 106 && (c0yd0 = this.a.LIZ) != null && (dynamicPatch = c0yd0.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                int size = awemeList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        if (Intrinsics.areEqual(awemeList.get(i).getAid(), aweme.getAid())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("findAwemePosition(");
                            sb.append(i);
                            sb.append(')');
                            C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
                            if (i < 0) {
                                return;
                            }
                        } else {
                            i++;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
                this.h.LIZ = System.currentTimeMillis();
                C2290971Ef6 c2290971Ef6 = this.h;
                c2290971Ef6.LIZIZ = i;
                c2290971Ef6.getClass();
            }
        }
    }

    public CommodityGridChildPlayManager(CommodityGridData commodityGridData, CommodityGrid commodityGrid, CommodityGridPlayManager commodityGridPlayManager, CommodityGridPlayManager parentPlayManager) {
        Intrinsics.checkNotNullParameter(commodityGridData, "commodityGridData");
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        Intrinsics.checkNotNullParameter(parentPlayManager, "parentPlayManager");
        this.a = commodityGridData;
        this.b = commodityGrid;
        this.c = parentPlayManager;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 243));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 244));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 245));
        this.h = new C2290971Ef6();
    }
}
