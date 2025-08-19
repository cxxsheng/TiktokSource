package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.C0Y11;
import X.C0YD0;
import X.C0YSS;
import X.C1181120gjT;
import X.C1220080hkJ;
import X.C21629419e5;
import X.C873440Y8d;
import X.C875950YHu;
import X.C876030YIc;
import X.C878160YQh;
import X.InterfaceC2290701Eef;
import X.InterfaceC2290711Eeg;
import X.InterfaceC2290721Eeh;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.RunnableC2290921Ef1;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.ILynxCommodityGrid;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public final class CommodityGridPlayManager implements InterfaceC2290701Eef, InterfaceC2290711Eeg, InterfaceC873680Y9b, a0.c, View.OnAttachStateChangeListener, InterfaceC2290721Eeh {
    public final CommodityGridData a;
    public final CommodityGrid b;
    public boolean c;
    public a0 d;
    public InterfaceC872300Y3t e;
    public C0Y11 f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    public final CommodityGridChildPlayManager LJ() {
        return (CommodityGridChildPlayManager) this.h.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C1181120gjT.LIZLLL("SearchListPlayManager", "contextResume()");
        LJ().LJJLI();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        C1181120gjT.LIZLLL("SearchListPlayManager", "container()");
        return LJ().LJJLIIIJLLLLLLLZ();
    }

    @Override // X.InterfaceC2290711Eeg
    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsAutoPlayChange(");
        sb.append(true);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C1181120gjT.LIZLLL("SearchListPlayManager", "releaseMedia()");
        if (this.a.LJIIZILJ) {
            this.c = false;
        }
        LJ().releaseMedia();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    public final void LIZLLL() {
        View view;
        C1181120gjT.LIZLLL("SearchListPlayManager", "attachAutoPlay()");
        Object parent = this.b.getView().getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(view);
            LJFF(c0yssLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attach auto play ");
            sb.append(c0yssLIZ);
            C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C875950YHu c875950YHu;
        C1181120gjT.LIZLLL("SearchListPlayManager", "contextPause()");
        if (this.a.LJIIZILJ) {
            this.c = false;
        }
        LJ().LJIIIIZZ();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C875950YHu c875950YHu;
        C1181120gjT.LIZLLL("SearchListPlayManager", "pauseMedia()");
        if (this.a.LJIIZILJ) {
            this.c = false;
        }
        LJ().LJIIIZ();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null && (c875950YHu = c0yd0.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        boolean z;
        if (this.a.LJIIZILJ && this.c) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableListeningScroll(): ");
        sb.append(z);
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C0Y11 c0y11;
        C1181120gjT.LIZLLL("SearchListPlayManager", "playMedia()");
        this.c = true;
        CommodityGridData commodityGridData = this.a;
        if (!commodityGridData.LJIILJJIL) {
            return;
        }
        if (commodityGridData.LJIIZILJ) {
            this.c = true;
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this);
        LJ().LJJLIIIJLJLI();
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null) {
            List<Aweme> awemeList = c0yd0.LIZ.getAwemeList();
            if (awemeList != null && awemeList.size() > 0 && (c0y11 = this.f) != null) {
                c0y11.IU(awemeList.get(0));
            }
            C875950YHu c875950YHu = c0yd0.LJIIJJI;
            if (c875950YHu != null) {
                c875950YHu.LIZ();
                c875950YHu.onFirstFrame();
            }
        }
    }

    @Override // X.InterfaceC2290701Eef
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActiveChange(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        if (z && this.a.LJIJJLI) {
            LIZLLL();
            C1181120gjT.LIZLLL("SearchListPlayManager", "tryAutoPlay()");
            ThreadUtils.runOnUiThread(new RunnableC2290921Ef1(this));
        } else {
            C1181120gjT.LIZLLL("SearchListPlayManager", "detachAutoPlay()");
            LJFF(null);
        }
    }

    public final void LJFF(C0YSS c0yss) {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAutoBean(");
        sb.append(c0yss);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        LJIIIZ();
        C0Y11 c0y11 = null;
        if (c0yss != null) {
            a0Var = c0yss.LIZ;
        } else {
            a0Var = null;
        }
        this.d = a0Var;
        if (c0yss != null) {
            interfaceC872300Y3t = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t = null;
        }
        this.e = interfaceC872300Y3t;
        if (c0yss != null) {
            c0y11 = c0yss.LIZJ;
        }
        this.f = c0y11;
    }

    @Override // X.InterfaceC2290721Eeh
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionIdChange(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this.b.getView());
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(this));
            this.a.LIZ = c0yd0LIZIZ;
            Integer num = c0yd0LIZIZ.LJIJ;
            if (num != null) {
                ((SearchMultiVideoScrollObserver) this.g.getValue()).l = num.intValue();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Integer playWithoutCover;
        Intrinsics.checkNotNullParameter(v, "v");
        EventBusWrapper.register(this);
        if (this.a.LJIILJJIL) {
            LIZLLL();
        }
        ILynxCommodityGrid.PlayConfig playConfig = this.a.LJI;
        if (playConfig != null && (playWithoutCover = playConfig.getPlayWithoutCover()) != null && playWithoutCover.intValue() == 1) {
            ((ScrollStateObserver) this.g.getValue()).e = true;
        }
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIJI((ScrollStateObserver) this.g.getValue());
        }
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        a0 a0Var2 = this.d;
        if (a0Var2 != null) {
            a0Var2.LJII();
        }
        LJ().onViewAttachedToWindow(v);
        C1181120gjT.LIZLLL("SearchListPlayManager", "tryAutoPlay()");
        ThreadUtils.runOnUiThread(new RunnableC2290921Ef1(this));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDetachedFromWindow(");
        sb.append(v);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListPlayManager", StringBuilderCache.release(sb));
        EventBusWrapper.unregister(this);
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIJJ((ScrollStateObserver) this.g.getValue());
        }
        SearchMediaCenter.LIZ.LJIJ(this);
        if (this.a.LJIIZILJ) {
            releaseMedia();
        }
        LJ().onViewDetachedFromWindow(v);
        C1181120gjT.LIZLLL("SearchListPlayManager", "detachAutoPlay()");
        LJFF(null);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        String aid;
        C0YD0 c0yd0;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a.LJIJJLI) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                LynxContext lynxContext = this.b.getLynxContext();
                Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(lynxContext);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            }
            if (event.LIZ != 21 || !event.LJIIJ) {
                return;
            }
            if (LJJLIIIJLLLLLLLZ() != null) {
                C878160YQh.LIZ.LIZ(null);
            }
            Object obj = event.LIZIZ;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && aweme.getAid() != null && aweme.getAwemeType() != 106 && (aid = aweme.getAid()) != null && (c0yd0 = this.a.LIZ) != null && (dynamicPatch = c0yd0.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
                int size = awemeList.size();
                for (int i = 0; i < size; i++) {
                    String aid2 = awemeList.get(i).getAid();
                    if (aid2 != null && TextUtils.equals(aid2, aid)) {
                        return;
                    }
                }
                awemeList.size();
            }
        }
    }

    public CommodityGridPlayManager(CommodityGridData commodityGridData, CommodityGrid commodityGrid) {
        Intrinsics.checkNotNullParameter(commodityGridData, "commodityGridData");
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        this.a = commodityGridData;
        this.b = commodityGrid;
        this.c = !commodityGridData.LJIIZILJ;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1059));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 247));
        C1181120gjT.LIZLLL("SearchListPlayManager", "init()");
        commodityGrid.setCommodityGridPlayManager(this);
        commodityGridData.LJIILL = this;
        commodityGridData.LJIJ = this;
        commodityGridData.LJIL = this;
        commodityGridData.LJIIIIZZ = this;
    }
}
