package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.C0Y11;
import X.C0YD0;
import X.C0YSS;
import X.C1181120gjT;
import X.C1220080hkJ;
import X.C21629419e5;
import X.C2290181Edp;
import X.C873440Y8d;
import X.C875950YHu;
import X.C876030YIc;
import X.C878160YQh;
import X.InterfaceC2290231Edu;
import X.InterfaceC2290251Edw;
import X.InterfaceC2290271Edy;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.RunnableC2290941Ef3;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public final class SearchStackPlayManager implements InterfaceC2290251Edw, InterfaceC873680Y9b, a0.c, View.OnAttachStateChangeListener, InterfaceC2290271Edy, InterfaceC2290231Edu {
    public final C2290181Edp a;
    public final XSearchStackList b;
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

    @Override // X.InterfaceC2290231Edu
    public final void destroy() {
        EventBusWrapper.unregister(this);
    }

    public final SearchStackChildPlayManager LIZLLL() {
        return (SearchStackChildPlayManager) this.h.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C1181120gjT.LIZLLL("SearchStackPlayManager", "contextResume()");
        LIZLLL().LJJLI();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return LIZLLL().LJJLIIIJLLLLLLLZ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C1181120gjT.LIZLLL("SearchStackPlayManager", "releaseMedia()");
        if (this.a.LJIIJJI) {
            this.c = false;
        }
        LIZLLL().releaseMedia();
        C0Y11 c0y11 = this.f;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    public final void LIZJ() {
        View view;
        C1181120gjT.LIZLLL("SearchStackPlayManager", "attachAutoPlay()");
        Object parent = this.b.getView().getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(view);
            LJ(c0yssLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attach auto play ");
            sb.append(c0yssLIZ);
            C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C875950YHu c875950YHu;
        C1181120gjT.LIZLLL("SearchStackPlayManager", "contextPause()");
        if (this.a.LJIIJJI) {
            this.c = false;
        }
        LIZLLL().LJIIIIZZ();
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
        C1181120gjT.LIZLLL("SearchStackPlayManager", "pauseMedia()");
        if (this.a.LJIIJJI) {
            this.c = false;
        }
        LIZLLL().LJIIIZ();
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
        if (this.a.LJIIJJI && this.c) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableListeningScroll(): ");
        sb.append(z);
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C0Y11 c0y11;
        C1181120gjT.LIZLLL("SearchStackPlayManager", "playMedia()");
        this.c = true;
        C2290181Edp c2290181Edp = this.a;
        if (!c2290181Edp.LJIIIZ) {
            return;
        }
        if (c2290181Edp.LJIIJJI) {
            this.c = true;
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this);
        LIZLLL().LJJLIIIJLJLI();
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

    @Override // X.InterfaceC2290251Edw
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActiveChange(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        if (z && this.a.LJIILJJIL) {
            LIZJ();
            C1181120gjT.LIZLLL("SearchStackPlayManager", "tryAutoPlay()");
            ThreadUtils.runOnUiThread(new RunnableC2290941Ef3(this));
        } else {
            C1181120gjT.LIZLLL("SearchStackPlayManager", "detachAutoPlay()");
            LJ(null);
        }
    }

    public final void LJ(C0YSS c0yss) {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAutoBean(");
        sb.append(c0yss);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2290271Edy
    public final void LIZ(int i) {
        SearchStackLayoutManager searchStackLayoutManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionIdChange(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this.b.getView());
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(this));
            this.a.LIZ = c0yd0LIZIZ;
        }
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.b.getView()).getLayoutManager();
        if ((layoutManager instanceof SearchStackLayoutManager) && (searchStackLayoutManager = (SearchStackLayoutManager) layoutManager) != null) {
            searchStackLayoutManager.s = -1;
        }
        ((RecyclerView) this.b.getView()).scrollToPosition(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewAttachedToWindow(");
        sb.append(v);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        ((RecyclerView) this.b.getView()).scrollToPosition(0);
        if (this.a.LJIIIZ) {
            LIZJ();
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
        LIZLLL().onViewAttachedToWindow(v);
        C1181120gjT.LIZLLL("SearchStackPlayManager", "tryAutoPlay()");
        ThreadUtils.runOnUiThread(new RunnableC2290941Ef3(this));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDetachedFromWindow(");
        sb.append(v);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackPlayManager", StringBuilderCache.release(sb));
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.LJIJJ((ScrollStateObserver) this.g.getValue());
        }
        SearchMediaCenter.LIZ.LJIJ(this);
        if (this.a.LJIIJJI) {
            releaseMedia();
        }
        LIZLLL().onViewDetachedFromWindow(v);
        C1181120gjT.LIZLLL("SearchStackPlayManager", "detachAutoPlay()");
        LJ(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        String aid;
        C0YD0 c0yd0;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(event, "event");
        int size = 0;
        if (!ViewCompat.isAttachedToWindow(this.b.getView())) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                LynxContext lynxContext = this.b.getLynxContext();
                Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(lynxContext);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            } else {
                return;
            }
        }
        if (event.LIZ != 21 || !event.LJIIJ) {
            return;
        }
        if (LJJLIIIJLLLLLLLZ() != null) {
            C878160YQh.LIZ.LIZ(null);
        }
        if (Intrinsics.areEqual(event.LIZJ, "from_mix_video") && Intrinsics.areEqual(event.LIZLLL, "compilation_play")) {
            return;
        }
        Object obj = event.LIZIZ;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && aweme.getAid() != null && aweme.getAwemeType() != 106 && (aid = aweme.getAid()) != null && (c0yd0 = this.a.LIZ) != null && (dynamicPatch = c0yd0.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
            int size2 = awemeList.size();
            while (true) {
                if (size < size2) {
                    String aid2 = awemeList.get(size).getAid();
                    if (aid2 != null && TextUtils.equals(aid2, aid)) {
                        break;
                    } else {
                        size++;
                    }
                } else {
                    size = awemeList.size() - 1;
                    break;
                }
            }
            if (size >= 0 && (layoutManager = ((RecyclerView) this.b.getView()).getLayoutManager()) != null) {
                layoutManager.scrollToPosition(size);
            }
        }
    }

    public SearchStackPlayManager(C2290181Edp searchStackData, XSearchStackList xSearchStackList) {
        Intrinsics.checkNotNullParameter(searchStackData, "searchStackData");
        Intrinsics.checkNotNullParameter(xSearchStackList, "xSearchStackList");
        this.a = searchStackData;
        this.b = xSearchStackList;
        this.c = !searchStackData.LJIIJJI;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 263));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 262));
        xSearchStackList.setSearchStackPlayManager(this);
        searchStackData.LJIIJ = this;
        searchStackData.LJIILL = this;
        searchStackData.LJI = this;
        EventBusWrapper.register(this);
    }
}
