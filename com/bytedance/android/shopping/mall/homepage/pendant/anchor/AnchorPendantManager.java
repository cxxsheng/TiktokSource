package com.bytedance.android.shopping.mall.homepage.pendant.anchor;

import X.AbstractC582470MmA;
import X.C0N1J;
import X.C0N20;
import X.C589410MxM;
import X.C591540N1x;
import X.C591550N1y;
import X.InterfaceC589480MxT;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.mall.settings.MallSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.UIBody;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class AnchorPendantManager implements InterfaceC589480MxT {
    public static final /* synthetic */ int l = 0;
    public final ViewGroup a;
    public final FrameLayout b;
    public final C0N1J c;
    public final ECAppStateManager d;
    public final AbstractC582470MmA e;
    public final Lazy f;
    public final Lazy g;
    public final C591540N1x h;
    public final Set<AnchorPendant> i;
    public final ConstraintLayout j;
    public int k;

    @Override // X.InterfaceC589480MxT
    public final void LJI(boolean z) {
    }

    static {
        new Object() { // from class: X.0N26
        };
    }

    public final void LJIIL() {
        ViewGroup viewGroup;
        if (this.i.isEmpty()) {
            ViewParent parent = this.j.getParent();
            if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.j);
            }
        }
    }

    public final void LJIIIZ() {
        Object objCreateFailure;
        try {
            LIZ(true);
            this.h.LIZ();
            ECAppStateManager eCAppStateManager = this.d;
            eCAppStateManager.getClass();
            eCAppStateManager.LIZ.remove(this);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.pen1.an.anc30", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public final AnchorPendant LJFF(String str) {
        AnchorPendant next;
        Iterator<AnchorPendant> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.q, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void LIZ(boolean z) {
        Iterator<AnchorPendant> it = this.i.iterator();
        while (it.hasNext()) {
            LJ(it.next());
        }
        this.i.clear();
        if (z) {
            LJIIL();
        }
    }

    public final void LIZLLL(View lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        AnchorPendant anchorPendantLJII = LJII(lynxView);
        if (anchorPendantLJII != null) {
            LJ(anchorPendantLJII);
            this.i.remove(anchorPendantLJII);
        }
        LJIIL();
        Lazy lazy = ECMallLogUtil.LIZ;
        C589410MxM c589410MxM = C589410MxM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss pendent :");
        sb.append(anchorPendantLJII);
        ECMallLogUtil.LIZLLL(c589410MxM, StringBuilderCache.release(sb));
    }

    public final AnchorPendant LJII(View view) {
        AnchorPendant next;
        Iterator<AnchorPendant> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.g.LIZJ, view)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final void LJ(AnchorPendant anchorPendant) {
        RecyclerView recyclerView;
        ECLynxCard eCLynxCard;
        IECLynxCard iECLynxCard = anchorPendant.g.LIZIZ.LIZIZ;
        if ((iECLynxCard instanceof ECLynxCard) && (eCLynxCard = (ECLynxCard) iECLynxCard) != null) {
            ECLynxCard.LJII(eCLynxCard, false, "app", "", false, false, false, 0, false, 248);
        }
        ViewTreeObserver viewTreeObserver = anchorPendant.d.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, anchorPendant.o);
        }
        if (MallSettings.LIZ()) {
            anchorPendant.d.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) anchorPendant.p.getValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(anchorPendant.c, anchorPendant.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(anchorPendant.c, anchorPendant.k);
        View view = anchorPendant.l;
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            recyclerView.removeOnScrollListener(anchorPendant);
        }
        AbstractC582470MmA abstractC582470MmA = anchorPendant.h;
        if (abstractC582470MmA != null) {
            ((ArrayList) abstractC582470MmA.LIZ).remove(anchorPendant);
        }
        anchorPendant.l = null;
        anchorPendant.s = true;
        if (!anchorPendant.g.LJFF && ((Boolean) this.g.getValue()).booleanValue()) {
            anchorPendant.g.LIZIZ.LIZIZ.release();
            return;
        }
        C591540N1x c591540N1x = this.h;
        C591550N1y c591550N1y = anchorPendant.g;
        String schema = c591550N1y.LIZ;
        C0N20 card = c591550N1y.LIZIZ;
        c591540N1x.getClass();
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(card, "card");
        LinkedList<C0N20> linkedList = (LinkedList) ((LinkedHashMap) c591540N1x.LIZ).get(schema);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
        }
        linkedList.offer(card);
        c591540N1x.LIZ.put(schema, linkedList);
    }

    @Override // X.InterfaceC589480MxT
    public final void LIZIZ(int i, int i2) {
        UIBody.UIBodyView uIBodyView;
        LynxView lynxView;
        for (final AnchorPendant anchorPendant : this.i) {
            View view = anchorPendant.g.LIZJ;
            if ((view instanceof LynxView) && (lynxView = (LynxView) view) != null) {
                lynxView.updateScreenMetrics(i, i2);
            }
            TimonTransmit.android_view_View_post(anchorPendant.d, new Runnable() { // from class: X.0N24
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    anchorPendant.LLJJJIL();
                }
            });
            Object obj = anchorPendant.g.LIZIZ.LIZIZ;
            if ((obj instanceof LynxView) && (uIBodyView = (UIBody.UIBodyView) obj) != null) {
                uIBodyView.requestLayout();
            }
        }
    }

    public final boolean LIZJ(String containerID, boolean z) {
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        AnchorPendant anchorPendantLJFF = LJFF(containerID);
        if (anchorPendantLJFF != null) {
            LJ(anchorPendantLJFF);
            this.i.remove(anchorPendantLJFF);
        }
        if (z) {
            LJIIL();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C589410MxM c589410MxM = C589410MxM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss pendent :");
        sb.append(anchorPendantLJFF);
        ECMallLogUtil.LIZLLL(c589410MxM, StringBuilderCache.release(sb));
        if (anchorPendantLJFF != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.util.List<java.lang.Integer> r6, boolean r7) {
        /*
            r5 = this;
            java.util.Set<com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant> r0 = r5.i
            java.util.Iterator r4 = r0.iterator()
        L6:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r3 = r4.next()
            com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant r3 = (com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant) r3
            X.0N1y r0 = r3.g
            java.lang.Integer r0 = r0.LJI
            if (r0 == 0) goto L6
            r2 = 0
            if (r7 == 0) goto L21
            android.view.View r0 = r3.e
            r0.setVisibility(r2)
            goto L6
        L21:
            if (r6 == 0) goto L34
            boolean r0 = r6.contains(r0)
            r1 = 1
            if (r0 != r1) goto L34
        L2a:
            android.view.View r0 = r3.e
            if (r1 != 0) goto L30
            r2 = 8
        L30:
            r0.setVisibility(r2)
            goto L6
        L34:
            r1 = 0
            goto L2a
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager.LJIIJJI(java.util.List, boolean):void");
    }

    public final boolean LJIILIIL(String containerID, String data) {
        C0N20 c0n20;
        IECLynxCard iECLynxCard;
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(data, "data");
        AnchorPendant anchorPendantLJFF = LJFF(containerID);
        if (anchorPendantLJFF == null) {
            return false;
        }
        C591550N1y c591550N1y = anchorPendantLJFF.g;
        if (c591550N1y != null && (c0n20 = c591550N1y.LIZIZ) != null && (iECLynxCard = c0n20.LIZIZ) != null) {
            IECLynxCard.DefaultImpls.updateData$default(iECLynxCard, ECLynxUpdateParam.Companion.fromString(data), false, 2, null);
        }
        return true;
    }

    public static void LJIIIIZZ(AnchorPendantManager anchorPendantManager, boolean z, String pageSource) {
        ECLynxCard eCLynxCard;
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        Set<AnchorPendant> set = anchorPendantManager.i;
        ArrayList arrayList = new ArrayList();
        for (AnchorPendant anchorPendant : set) {
            if (anchorPendant.j) {
                arrayList.add(anchorPendant);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IECLynxCard iECLynxCard = ((AnchorPendant) it.next()).g.LIZIZ.LIZIZ;
            if ((iECLynxCard instanceof ECLynxCard) && (eCLynxCard = (ECLynxCard) iECLynxCard) != null) {
                ECLynxCard.LJII(eCLynxCard, z, "page", pageSource, false, false, false, 0, false, ReportExperiment.MASK_REPORT);
            }
        }
    }

    public AnchorPendantManager(ViewGroup rootView, FrameLayout pendantContainer, C0N1J lynxCardLoader, ECAppStateManager appStateManager, AbstractC582470MmA abstractC582470MmA) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pendantContainer, "pendantContainer");
        Intrinsics.checkNotNullParameter(lynxCardLoader, "lynxCardLoader");
        Intrinsics.checkNotNullParameter(appStateManager, "appStateManager");
        this.a = rootView;
        this.b = pendantContainer;
        this.c = lynxCardLoader;
        this.d = appStateManager;
        this.e = abstractC582470MmA;
        appStateManager.LIZ(this);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(317));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(316));
        this.h = new C591540N1x();
        this.i = new LinkedHashSet();
        this.j = new ConstraintLayout(pendantContainer.getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> LJIIJ(android.view.View r27, X.C0N25 r28, java.lang.String r29, java.lang.String r30, boolean r31, boolean r32, int r33, kotlin.Pair<java.lang.Integer, java.lang.Integer> r34, boolean r35, boolean r36, java.lang.Integer r37) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager.LJIIJ(android.view.View, X.0N25, java.lang.String, java.lang.String, boolean, boolean, int, kotlin.Pair, boolean, boolean, java.lang.Integer):kotlin.Pair");
    }
}
