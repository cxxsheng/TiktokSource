package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page;

import X.C0YZ5;
import X.C0Z91;
import X.C0ZCK;
import X.C0ZFB;
import X.C0ZFC;
import X.C0ZHI;
import X.C0ZHW;
import X.C1063303z2;
import X.C210400kl;
import X.C2146908Mm;
import X.C899820ZBp;
import X.C938603ev;
import X.InterfaceC881310Yb0;
import X.InterfaceC883520YeZ;
import X.InterfaceC890690Yq8;
import X.InterfaceC891850Ys0;
import X.InterfaceC894620YwT;
import X.InterfaceC899010Z8m;
import X.InterfaceC899590ZAs;
import X.InterfaceC900500ZEf;
import X.InterfaceC900710ZFa;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import defpackage.v2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ModuleFeedFragment<T, CONFIG extends PageConfig> extends C0ZHI<CONFIG> {
    @Override // X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/ModuleFeedFragment";
    }

    @Override // X.C0ZHI, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ModuleFeedFragment";
    }

    public static void vV(View view, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        if (C2146908Mm.LIZ(view) != null) {
            PoolUtilKt.removeParent(view);
        }
        if (layoutParams != null) {
            viewGroup.addView(view, layoutParams);
        } else {
            viewGroup.addView(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [X.0ZHW] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.03z2, android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.0Z8m] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.0Yq8] */
    @Override // X.C0ZHI, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C0ZHW c0zhw;
        ?? r10;
        InterfaceC891850Ys0 interfaceC891850Ys0;
        InterfaceC894620YwT interfaceC894620YwT;
        InterfaceC899590ZAs interfaceC899590ZAs;
        InterfaceC900710ZFa interfaceC900710ZFa;
        C0YZ5 c0yz5;
        InterfaceC900500ZEf interfaceC900500ZEf;
        T next;
        T next2;
        InterfaceC883520YeZ interfaceC883520YeZ;
        InterfaceC881310Yb0 interfaceC881310Yb0;
        ViewGroup.LayoutParams layoutParams;
        T t2;
        T next3;
        ?? view;
        C899820ZBp c899820ZBpF;
        C0ZFB c0zfb;
        FrameLayout frameLayoutLLD;
        View viewLLLLIILL;
        View feedView;
        T next4;
        CoordinatorLayout.LayoutParams layoutParams2;
        C0Z91 c0z91O;
        AppBarLayout appBarLayoutLJIILL;
        View viewLIZ;
        View statusView;
        LinearLayout linearLayout;
        ViewGroup viewGroupU;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        Context context = getContext();
        if (context == null) {
            return null;
        }
        ?? r12 = new FrameLayout(context) { // from class: X.03z2
            public final CopyOnWriteArrayList<InterfaceC1063403z3> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = new CopyOnWriteArrayList<>();
            }

            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                Iterator<InterfaceC1063403z3> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().onDispatchTouchEvent(ev);
                }
                return super.dispatchTouchEvent(ev);
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.inp.v.DispatchableFrameLayout", "com_ss_android_ugc_aweme_search_input_view_DispatchableFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        r12.setId(R.id.w6d);
        SceneContextHookUtil.setViewInvokePoint(r12, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r12, new FrameLayout.LayoutParams(-1, -1));
        IModule iModuleLIZ = this.c.LIZ("ViewLayoutModule");
        if (iModuleLIZ instanceof C0ZHW) {
            ?? r11 = (C0ZHW) iModuleLIZ;
            c0zhw = r11;
            if (r11 != 0) {
                r11.J0(r12);
                c0zhw = r11;
            }
        } else {
            c0zhw = null;
        }
        if (C210400kl.LIZ) {
            LinearLayout linearLayout2 = new LinearLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
            linearLayout2.setOrientation(1);
            r10 = linearLayout2;
        } else {
            r10 = r12;
        }
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setId(R.id.w6g);
        SceneContextHookUtil.setViewInvokePoint(linearLayout3, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.ModuleFeedFragment.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, new LinearLayout.LayoutParams(-1, -1));
        linearLayout3.setOrientation(1);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(context);
        IModule iModuleLIZ2 = this.c.LIZ("feed_view");
        if (iModuleLIZ2 instanceof InterfaceC891850Ys0) {
            interfaceC891850Ys0 = (InterfaceC891850Ys0) iModuleLIZ2;
        } else {
            interfaceC891850Ys0 = null;
        }
        IModule iModuleLIZ3 = this.c.LIZ("status_view");
        if (iModuleLIZ3 instanceof InterfaceC894620YwT) {
            interfaceC894620YwT = (InterfaceC894620YwT) iModuleLIZ3;
        } else {
            interfaceC894620YwT = null;
        }
        IModule iModuleLIZ4 = this.c.LIZ("AppbarLayoutModule");
        if (iModuleLIZ4 instanceof InterfaceC899590ZAs) {
            interfaceC899590ZAs = (InterfaceC899590ZAs) iModuleLIZ4;
        } else {
            interfaceC899590ZAs = null;
        }
        IModule iModuleLIZ5 = this.c.LIZ("IFeedTopMaskModule");
        if (iModuleLIZ5 instanceof InterfaceC900710ZFa) {
            interfaceC900710ZFa = (InterfaceC900710ZFa) iModuleLIZ5;
        } else {
            interfaceC900710ZFa = null;
        }
        IModule iModuleLIZ6 = this.c.LIZ("TopBarLayoutModule");
        if (iModuleLIZ6 instanceof C0YZ5) {
            c0yz5 = (C0YZ5) iModuleLIZ6;
        } else {
            c0yz5 = null;
        }
        IModule iModuleLIZ7 = this.c.LIZ("ambient");
        if (iModuleLIZ7 instanceof InterfaceC900500ZEf) {
            interfaceC900500ZEf = (InterfaceC900500ZEf) iModuleLIZ7;
        } else {
            interfaceC900500ZEf = null;
        }
        Iterator<T> it = this.c.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC890690Yq8) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC890690Yq8)) {
            next = null;
        }
        ?? r7 = (InterfaceC890690Yq8) next;
        Iterator<T> it2 = this.c.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC899010Z8m) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC899010Z8m)) {
            next2 = null;
        }
        ?? r6 = (InterfaceC899010Z8m) next2;
        IModule iModuleLIZ8 = this.c.LIZ("SearchMixMultiColumnBottomBarModule");
        if (iModuleLIZ8 instanceof InterfaceC883520YeZ) {
            interfaceC883520YeZ = (InterfaceC883520YeZ) iModuleLIZ8;
        } else {
            interfaceC883520YeZ = null;
        }
        IModule iModuleLIZ9 = this.c.LIZ("SearchMuteModule");
        if (iModuleLIZ9 instanceof InterfaceC881310Yb0) {
            interfaceC881310Yb0 = (InterfaceC881310Yb0) iModuleLIZ9;
        } else {
            interfaceC881310Yb0 = null;
        }
        if (interfaceC900500ZEf != null) {
            FrameLayout frameLayoutLLLZ = interfaceC900500ZEf.LLLZ();
            if (frameLayoutLLLZ != null) {
                vV(frameLayoutLLLZ, r12, null);
            }
            FrameLayout frameLayoutLJZ = interfaceC900500ZEf.LJZ();
            if (frameLayoutLJZ != null) {
                vV(frameLayoutLJZ, r12, null);
            }
            FrameLayout frameLayoutLLLLIILLL = interfaceC900500ZEf.LLLLIILLL();
            if (frameLayoutLLLLIILLL != null) {
                vV(frameLayoutLLLLIILLL, r12, null);
            }
        }
        r12.addView(linearLayout3);
        if (c0yz5 != null && (viewGroupU = c0yz5.U()) != null) {
            vV(viewGroupU, r10, new ViewGroup.LayoutParams(-1, -2));
        }
        if (C210400kl.LIZ) {
            r10.addView(r12);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        linearLayout3.addView(coordinatorLayout, layoutParams3);
        if (c0zhw != null && (linearLayout = c0zhw.f) != null) {
            PoolUtilKt.removeParent(linearLayout);
            linearLayout3.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        }
        if (interfaceC894620YwT != null && (statusView = interfaceC894620YwT.getStatusView()) != null) {
            layoutParams = null;
            vV(statusView, r12, null);
        } else {
            layoutParams = null;
        }
        if (interfaceC900710ZFa != null && (viewLIZ = interfaceC900710ZFa.LIZ()) != null) {
            vV(viewLIZ, coordinatorLayout, layoutParams);
        }
        if (interfaceC899590ZAs != null && (appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL()) != null) {
            vV(appBarLayoutLJIILL, coordinatorLayout, layoutParams);
        }
        if (interfaceC891850Ys0 != null && (feedView = interfaceC891850Ys0.getFeedView()) != null) {
            Iterator<T> it3 = this.c.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next4 = it3.next();
                    if (next4 instanceof C0ZCK) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (!(next4 instanceof C0ZCK)) {
                next4 = null;
            }
            C0ZCK c0zck = (C0ZCK) next4;
            if (c0zck != null && (c0z91O = c0zck.O()) != null) {
                if (C2146908Mm.LIZ(feedView) != null) {
                    PoolUtilKt.removeParent(feedView);
                }
                c0z91O.W.addView(feedView, new ViewGroup.LayoutParams(-1, -1));
                feedView = c0z91O;
            }
            vV(feedView, coordinatorLayout, new ViewGroup.LayoutParams(-1, -1));
            if (interfaceC899590ZAs != null && interfaceC899590ZAs.LJIILL() != null) {
                ViewGroup.LayoutParams layoutParams4 = feedView.getLayoutParams();
                if ((layoutParams4 instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams2.setBehavior(new AppBarLayout.ScrollingViewBehavior());
                }
            }
        }
        if (r7 != 0) {
            r7.LJII(r12, new ALambdaS494S0200000_21((ModuleFeedFragment) this, (C1063303z2) r12, (C1063303z2) 33));
        }
        if (r6 != 0) {
            r6.LJII(r12, new ALambdaS494S0200000_21((ModuleFeedFragment) this, (C1063303z2) r12, (C1063303z2) 34));
        }
        if (interfaceC883520YeZ != null && (viewLLLLIILL = interfaceC883520YeZ.LLLLIILL()) != null) {
            vV(viewLLLLIILL, r12, null);
        }
        IModule iModuleLIZ10 = this.c.LIZ("search_ad_pop");
        if ((iModuleLIZ10 instanceof C0ZFB) && (c0zfb = (C0ZFB) iModuleLIZ10) != null && (frameLayoutLLD = c0zfb.LLD()) != null) {
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams5.gravity = 8388693;
            layoutParams5.bottomMargin = (int) C938603ev.LIZ(40);
            vV(frameLayoutLLD, r12, layoutParams5);
        }
        if (interfaceC881310Yb0 != null && (c899820ZBpF = interfaceC881310Yb0.F()) != null) {
            t2 = null;
            vV(c899820ZBpF, r12, null);
        } else {
            t2 = null;
        }
        Iterator<T> it4 = this.c.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next3 = it4.next();
                if (next3 instanceof C0ZFC) {
                    break;
                }
            } else {
                next3 = t2;
                break;
            }
        }
        if (next3 instanceof C0ZFC) {
            t2 = next3;
        }
        C0ZFC c0zfc = (C0ZFC) t2;
        if (c0zfc != null && (view = c0zfc.getView()) != 0) {
            view.addView(r10);
            return view;
        }
        return r10;
    }
}
