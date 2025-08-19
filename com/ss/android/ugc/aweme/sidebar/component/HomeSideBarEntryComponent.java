package com.ss.android.ugc.aweme.sidebar.component;

import X.C0XF5;
import X.C0XPC;
import X.C0XQ8;
import X.C0XQA;
import X.C0XQE;
import X.C0XQG;
import X.C0XQH;
import X.C0XQI;
import X.C0XQK;
import X.C0XQL;
import X.C0XQP;
import X.C0XQR;
import X.C0XQT;
import X.C0XTX;
import X.C0XUX;
import X.C0XUZ;
import X.C1BQX;
import X.C849520XEd;
import X.C852660XQf;
import X.C852740XQn;
import X.C853320XSt;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC852530XPs;
import X.InterfaceC852610XQa;
import Y.ACallableS115S0200000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.tab.ab.NotifyShowBubbleOnTabUncoverExp;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.caption.SideBarCaptionManager;
import com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.data.SideBarEntryLocalDataManager;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class HomeSideBarEntryComponent extends BaseSideBarEntranceComponent implements InterfaceC852530XPs {
    public static final /* synthetic */ int C = 0;
    public final Lazy A;
    public final Lazy B;
    public HomeSideBarContainerViewModel f;
    public C0XQP g;
    public C0XQA h;
    public C0XQK i;
    public C0XTX j;
    public AutoPlayLottieView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public DuxImageView f12670m;
    public DuxImageView n;
    public C0XQ8 o;
    public C0XQE p;
    public C0XQE q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12671t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final boolean LJFF() {
        if (this.o != null) {
            return true;
        }
        return false;
    }

    public final void LJIJJ() {
        ThreadUtils.LIZ((Runnable) this.v.getValue());
        ThreadUtils.LIZ((Runnable) this.u.getValue());
    }

    public final void LJJ() {
        long jLJIILJJIL;
        Lazy lazy = SideBarEntryLocalDataManager.LIZ;
        C0XQ8 c0xq8 = this.o;
        if (c0xq8 != null) {
            jLJIILJJIL = c0xq8.LJIILJJIL();
        } else {
            jLJIILJJIL = 0;
        }
        SideBarEntryLocalDataManager.LIZ().storeLong("lottie_version", jLJIILJJIL);
        LJJI();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIIIZZ() {
        C1BQX c1bqx = C1BQX.LIZIZ;
        c1bqx.LIZLLL("HomeSideBarEntryComponent", "onComponentHide");
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.onLifecyclePause();
        }
        C0XTX c0xtx = this.j;
        if (c0xtx != null) {
            c1bqx.LIZLLL("SideBarEntryVisibilityManager", "onEntryHide");
            c0xtx.LJFF("side_bar_entry_change_visibility", true);
        }
    }

    public final void LJJI() {
        LJIJJ();
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.pauseAnimation();
        }
        C0XF5 c0xf5LJ = LJ();
        if (c0xf5LJ != null) {
            c0xf5LJ.removePendantView(this.a.LIZIZ);
        }
        this.o = null;
        this.l = null;
        this.f12670m = null;
        this.n = null;
        this.k = null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIJ() {
        final C0XQE c0xqe;
        C0XQ8 c0xq8;
        C1BQX c1bqx = C1BQX.LIZIZ;
        c1bqx.LIZLLL("HomeSideBarEntryComponent", "onComponentShow");
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.onLifecycleResume();
        }
        if (SideBarCaptionManager.LJIIZILJ) {
            InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = LIZLLL();
            if (interfaceC829820Wa9LIZLLL != null) {
                interfaceC829820Wa9LIZLLL.LJJJJLI(null, false);
                return;
            }
            return;
        }
        if (this.f12671t && (c0xq8 = this.o) != null) {
            LJJIIJZLJL(c0xq8, true);
        }
        if (this.s && !this.r && (c0xqe = this.p) != null) {
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0XQV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIIJ(c0xqe);
                }
            });
        }
        C0XTX c0xtx = this.j;
        if (c0xtx != null) {
            c1bqx.LIZLLL("SideBarEntryVisibilityManager", "onEntryShow");
            if (c0xtx.LIZJ().hl1() == 0 && Intrinsics.areEqual(c0xtx.LIZJ().getCurrentPagerName(), "page_feed")) {
                c0xtx.LJFF("side_bar_entry_change_visibility", false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILL() {
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL;
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.pauseAnimation();
        }
        C0XQP c0xqp = this.g;
        if (c0xqp != null) {
            c0xqp.LIZ();
        }
        this.g = null;
        C0XQA c0xqa = this.h;
        if (c0xqa != null) {
            c0xqa.LIZ();
        }
        this.h = null;
        C0XQK c0xqk = this.i;
        if (c0xqk != null) {
            c0xqk.LIZ();
        }
        this.i = null;
        this.j = null;
        ThreadUtils.LIZ((Runnable) this.w.getValue());
        LJIJJ();
        InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
        if (interfaceC852610XQaLIZLLL != null) {
            interfaceC852610XQaLIZLLL.LIZLLL((C0XQG) this.x.getValue());
            interfaceC852610XQaLIZLLL.LIZLLL((C0XQI) this.z.getValue());
        }
        C852740XQn c852740XQn = C852740XQn.LIZIZ;
        if (c852740XQn.isEnable()) {
            c852740XQn.LIZ((C0XQT) this.y.getValue());
            c852740XQn.LIZ((C0XQH) this.A.getValue());
        }
        if (IMsgReachSideBarEntranceService.LIZ.Y() && (interfaceC829820Wa9LIZLLL = LIZLLL()) != null) {
            interfaceC829820Wa9LIZLLL.LJJJJZ((InterfaceC565180LzN) this.B.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00e1  */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent.LJIIL():void");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL;
        List<C0XQ8> listLJFF;
        C0XQ8 c0xq8LJ;
        C0XQE c0xqeLIZLLL;
        C0XQL c0xqlLIZJ;
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
            C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
            if (c0xpcBl1 != null && (c0xqlLIZJ = c0xpcBl1.LIZJ()) != null) {
                C0XQP c0xqp = new C0XQP(c0xqlLIZJ, new ALambdaS545S0200000_20(c0xqlLIZJ, this, 88));
                this.g = c0xqp;
                c0xqp.LIZIZ();
            }
            C0XPC c0xpcBl12 = homeSideBarContainerViewModel.bl1();
            if (c0xpcBl12 != null && (c0xqeLIZLLL = c0xpcBl12.LIZLLL()) != null) {
                this.i = new C0XQK(c0xqeLIZLLL, new ALambdaS545S0200000_20(this, c0xqeLIZLLL, 89));
                ThreadUtils.LIZJ(Math.max(c0xqeLIZLLL.LIZJ() * 1000, 2000L), (Runnable) this.w.getValue());
            }
            ArrayList arrayList = new ArrayList();
            C0XPC c0xpcBl13 = homeSideBarContainerViewModel.bl1();
            if (c0xpcBl13 != null && (c0xq8LJ = c0xpcBl13.LJ()) != null) {
                arrayList.add(c0xq8LJ);
            }
            C0XPC c0xpcBl14 = homeSideBarContainerViewModel.bl1();
            if (c0xpcBl14 != null && (listLJFF = c0xpcBl14.LJFF()) != null) {
                arrayList.addAll(listLJFF);
            }
            if (!arrayList.isEmpty()) {
                C0XQA c0xqa = new C0XQA(arrayList, new ALambdaS904S0100000_20(this, 310));
                this.h = c0xqa;
                c0xqa.LIZIZ();
            }
            this.f = homeSideBarContainerViewModel;
            if (NotifyShowBubbleOnTabUncoverExp.LIZ()) {
                this.j = new C0XTX(activity);
            }
        }
        C852740XQn c852740XQn = C852740XQn.LIZIZ;
        if (c852740XQn.isEnable()) {
            c852740XQn.LIZIZ((C0XQT) this.y.getValue());
            c852740XQn.LIZIZ((C0XQH) this.A.getValue());
        }
        InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
        if (interfaceC852610XQaLIZLLL != null) {
            interfaceC852610XQaLIZLLL.LJ(this, (C0XQG) this.x.getValue());
            interfaceC852610XQaLIZLLL.LJ(this, (C0XQI) this.z.getValue());
        }
        if (IMsgReachSideBarEntranceService.LIZ.Y() && (interfaceC829820Wa9LIZLLL = LIZLLL()) != null) {
            interfaceC829820Wa9LIZLLL.LJLJJLL((InterfaceC565180LzN) this.B.getValue());
        }
    }

    public final void LJJIFFI(boolean z) {
        if (this.k != null || this.f12670m != null) {
            if (z) {
                LJJ();
            } else {
                LJJI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILLIIL(int i) {
        LJIJJ();
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            autoPlayLottieView.pauseAnimation();
        }
        this.o = null;
        this.l = null;
        this.f12670m = null;
        this.n = null;
        this.k = null;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie removed by ");
        sb.append(i);
        c1bqx.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb));
    }

    public final void LJIJJLI(boolean z) {
        if (z) {
            DuxImageView duxImageView = this.f12670m;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.n;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.f12670m;
        if (duxImageView3 != null) {
            duxImageView3.setVisibility(8);
        }
        DuxImageView duxImageView4 = this.n;
        if (duxImageView4 == null) {
            return;
        }
        duxImageView4.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSideBarEntryComponent(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 737));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 739));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 740));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 742));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 741));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 743));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 738));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(609));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    @Override // X.InterfaceC852530XPs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "businessId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0XQP r0 = r5.g
            r4 = 0
            if (r0 == 0) goto La9
            X.0XQL r0 = r0.LIZJ
            if (r0 == 0) goto La9
            java.lang.String r0 = r0.LIZ()
        L12:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            java.lang.String r2 = "HomeSideBarEntryComponent"
            if (r0 == 0) goto L2a
            X.0XQP r0 = r5.g
            if (r0 == 0) goto L21
            r0.LIZ()
        L21:
            r5.g = r4
            X.1BQX r1 = X.C1BQX.LIZIZ
            java.lang.String r0 = "remove bubble config"
            r1.LIZLLL(r2, r0)
        L2a:
            X.0XQK r0 = r5.i
            if (r0 == 0) goto La7
            X.0XQE r0 = r0.LIZJ
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.LIZ()
        L36:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r3 = 0
            if (r0 != 0) goto L4b
            X.0XQE r0 = r5.p
            if (r0 == 0) goto La5
            java.lang.String r0 = r0.LIZ()
        L45:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L6a
        L4b:
            X.0XQK r0 = r5.i
            if (r0 == 0) goto L52
            r0.LIZ()
        L52:
            r5.i = r4
            r5.o = r4
            r5.s = r3
            kotlin.Lazy r0 = r5.w
            java.lang.Object r0 = r0.getValue()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZ(r0)
            X.1BQX r1 = X.C1BQX.LIZIZ
            java.lang.String r0 = "remove caption config"
            r1.LIZLLL(r2, r0)
        L6a:
            X.0XQ8 r0 = r5.o
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.LIZIZ()
        L72:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto La2
            r5.LJIJJ()
            com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView r0 = r5.k
            if (r0 == 0) goto L82
            r0.pauseAnimation()
        L82:
            X.0XF5 r1 = r5.LJ()
            if (r1 == 0) goto L8f
            X.0XEd r0 = r5.a
            java.lang.String r0 = r0.LIZIZ
            r1.removePendantView(r0)
        L8f:
            r5.o = r4
            r5.l = r4
            r5.f12670m = r4
            r5.n = r4
            r5.k = r4
            r5.f12671t = r3
            X.1BQX r1 = X.C1BQX.LIZIZ
            java.lang.String r0 = "remove lottie config"
            r1.LIZLLL(r2, r0)
        La2:
            return
        La3:
            r0 = r4
            goto L72
        La5:
            r0 = r4
            goto L45
        La7:
            r0 = r4
            goto L36
        La9:
            r0 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent.LIZ(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJI(View view) {
        String str;
        C0XQ8 c0xq8 = this.o;
        if (c0xq8 != null) {
            c0xq8.LIZIZ();
            String str2 = "";
            Map<String, Object> mapLIZ = c0xq8.LIZ();
            Object obj = null;
            if (mapLIZ != null) {
                obj = mapLIZ.get("activity_name");
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("activity_name", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_video_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobActivityVideoIconClick", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
            String strLJIIJJI = c0xq8.LJIIJJI();
            if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
                Context context = this.a.LIZ.getContext();
                String strLJIIJJI2 = c0xq8.LJIIJJI();
                boolean zLJIIJ = c0xq8.LJIIJ();
                boolean zLJIIIZ = c0xq8.LJIIIZ();
                String strLIZLLL = c0xq8.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                String strLIZIZ = c0xq8.LIZIZ();
                if (strLIZIZ != null) {
                    str2 = strLIZIZ;
                }
                SideBarCaptionManager.Companion.LIZIZ(context, strLJIIJJI2, zLJIIJ, zLJIIIZ, strLIZLLL, "homepage_sidebar", str2, "");
            } else {
                InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = LIZLLL();
                if (interfaceC829820Wa9LIZLLL != null) {
                    String strLIZLLL2 = c0xq8.LIZLLL();
                    String strLIZIZ2 = c0xq8.LIZIZ();
                    if (strLIZIZ2 != null) {
                        str2 = strLIZIZ2;
                    }
                    interfaceC829820Wa9LIZLLL.LJJLIIIJ(strLIZLLL2, str2, false);
                }
            }
            LJIJJ();
            LJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIIZILJ(boolean z) {
        float frame;
        float f;
        C0XQ8 c0xq8 = this.o;
        if (c0xq8 != null && c0xq8.LJII() == 1) {
            AutoPlayLottieView autoPlayLottieView = this.k;
            if (autoPlayLottieView != null) {
                float minFrame = autoPlayLottieView.getMinFrame();
                float maxFrame = autoPlayLottieView.getMaxFrame() - minFrame;
                float frame2 = 0.0f;
                if (maxFrame == 0.0f) {
                    frame = 0.0f;
                } else {
                    frame = (autoPlayLottieView.getFrame() - minFrame) / maxFrame;
                }
                int frame3 = autoPlayLottieView.getFrame();
                LJJIII(autoPlayLottieView, z);
                if (frame >= 0.0f && frame <= 1.0f) {
                    f = frame;
                } else {
                    f = 0.0f;
                }
                float minFrame2 = autoPlayLottieView.getMinFrame();
                autoPlayLottieView.setFrame((int) (minFrame2 + (f * (autoPlayLottieView.getMaxFrame() - minFrame2))));
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onThemeModeChange, lottie infocurProgress=");
                sb.append(frame);
                sb.append(", curFrame=");
                sb.append(frame3);
                sb.append(", afterChangeProgress=");
                float minFrame3 = autoPlayLottieView.getMinFrame();
                float maxFrame2 = autoPlayLottieView.getMaxFrame() - minFrame3;
                if (maxFrame2 != 0.0f) {
                    frame2 = (autoPlayLottieView.getFrame() - minFrame3) / maxFrame2;
                }
                sb.append(frame2);
                sb.append(", afterChangeFrame=");
                sb.append(autoPlayLottieView.getFrame());
                sb.append(", ");
                c1bqx.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb));
            }
            LJIJJLI(z);
        }
    }

    public final void LJJIIJ(final C0XQE c0xqe) {
        boolean z;
        String strLIZ;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZ2;
        String strLJIIJJI = c0xqe.LJIIJJI();
        if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (strLIZ = c0xqe.LIZ()) != null && strLIZ.length() != 0 && (strLIZIZ = c0xqe.LIZIZ()) != null && strLIZIZ.length() != 0) {
            String strLIZ3 = c0xqe.LIZ();
            if (strLIZ3 == null) {
                strLIZ3 = "";
            }
            String strLJIIJJI2 = c0xqe.LJIIJJI();
            if (strLJIIJJI2 == null) {
                strLJIIJJI2 = "";
            }
            List<String> listLJIIJ = c0xqe.LJIIJ();
            C0XQR c0xqrLJIIIZ = c0xqe.LJIIIZ();
            if (c0xqrLJIIIZ != null) {
                strLIZIZ2 = c0xqrLJIIIZ.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            C0XQR c0xqrLJIIIZ2 = c0xqe.LJIIIZ();
            if (c0xqrLJIIIZ2 != null) {
                strLIZ2 = c0xqrLJIIIZ2.LIZ();
            } else {
                strLIZ2 = null;
            }
            C0XUZ c0xuz = new C0XUZ(strLIZ3, strLJIIJJI2, listLJIIJ, strLIZIZ2, strLIZ2, c0xqe.LJI(), c0xqe.LJII(), c0xqe.LJFF(), c0xqe.LJ(), null, 512);
            C0XUX c0xux = new C0XUX() { // from class: X.0XQJ
                @Override // X.C0XUX
                public final void LIZJ(String str) {
                }

                @Override // X.C0XUX
                public final void onClickClose() {
                }

                @Override // X.C0XUX
                public final void LIZ() {
                    HomeSideBarEntryComponent homeSideBarEntryComponent = this.LIZ;
                    homeSideBarEntryComponent.q = homeSideBarEntryComponent.p;
                    Lazy lazy = SideBarEntryLocalDataManager.LIZ;
                    SideBarEntryLocalDataManager.LIZ().storeLong("caption_version", c0xqe.LJIIL());
                    HomeSideBarEntryComponent homeSideBarEntryComponent2 = this.LIZ;
                    homeSideBarEntryComponent2.r = true;
                    homeSideBarEntryComponent2.s = false;
                    homeSideBarEntryComponent2.p = null;
                }

                @Override // X.C0XUX
                public final void LIZIZ(CaptionDismissReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    this.LIZ.q = null;
                }

                @Override // X.C0XUX
                public final void LIZLLL(CaptionShowFailedReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    HomeSideBarEntryComponent homeSideBarEntryComponent = this.LIZ;
                    if (!homeSideBarEntryComponent.r && homeSideBarEntryComponent.p != null) {
                        homeSideBarEntryComponent.s = true;
                    }
                    homeSideBarEntryComponent.q = null;
                }
            };
            SideBarCaptionManager.LJIILLIIL = true;
            C0XF5 c0xf5LJ = LJ();
            if (c0xf5LJ != null) {
                String strLIZIZ3 = c0xqe.LIZIZ();
                if (strLIZIZ3 == null) {
                    strLIZIZ3 = "";
                }
                c0xf5LJ.showCaption(strLIZIZ3, c0xuz, c0xux, null);
                return;
            }
            return;
        }
        this.p = null;
        this.s = false;
    }

    public static void LJJIII(AutoPlayLottieView autoPlayLottieView, boolean z) {
        int iMin;
        int iMax;
        LottieComposition composition = autoPlayLottieView.getComposition();
        if (composition != null) {
            int startFrame = (int) composition.getStartFrame();
            LottieComposition composition2 = autoPlayLottieView.getComposition();
            if (composition2 != null) {
                int endFrame = (int) composition2.getEndFrame();
                if (z) {
                    iMax = Math.max(((startFrame + endFrame) / 2) - 1, startFrame);
                    iMin = startFrame;
                } else {
                    iMin = Math.min(((int) Math.ceil((startFrame + endFrame) / 2.0d)) + 1, endFrame);
                    iMax = endFrame;
                }
                if (iMin > iMax) {
                    return;
                }
                autoPlayLottieView.setMinAndMaxFrame(iMin, iMax);
                C1BQX c1bqx = C1BQX.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setLottieMode, isDarkMode=");
                sb.append(z);
                sb.append(", startFrame=");
                sb.append(startFrame);
                sb.append("endFrame=");
                sb.append(endFrame);
                sb.append(", minFrame=");
                sb.append(iMin);
                sb.append(", maxFrame=");
                sb.append(iMax);
                c1bqx.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJJII(C852660XQf c852660XQf, boolean z) {
        String strLIZIZ;
        Object obj;
        Double d;
        Long lValueOf;
        if (this.k != null || this.f12670m != null) {
            C0XQ8 c0xq8 = this.o;
            Long lValueOf2 = null;
            if (c0xq8 != null) {
                strLIZIZ = c0xq8.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (Intrinsics.areEqual(strLIZIZ, c852660XQf.LIZLLL())) {
                Map<Object, Object> mapLIZJ = c852660XQf.LIZJ();
                if (mapLIZJ != null) {
                    obj = mapLIZJ.get("version");
                } else {
                    obj = null;
                }
                if ((obj instanceof Double) && (d = (Double) obj) != null && (lValueOf = Long.valueOf((long) d.doubleValue())) != null) {
                    C0XQ8 c0xq82 = this.o;
                    if (c0xq82 != null) {
                        lValueOf2 = Long.valueOf(c0xq82.LJIILJJIL());
                    }
                    if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        return;
                    }
                }
                LJJIFFI(z);
            }
        }
    }

    public final void LJJIIJZLJL(final C0XQ8 c0xq8, final boolean z) {
        String strLIZIZ;
        String strLIZIZ2;
        String strLJIIIIZZ;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLottie start, businessId is ");
        Long lValueOf = null;
        if (c0xq8 != null) {
            strLIZIZ = c0xq8.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(" version:");
        if (c0xq8 != null) {
            lValueOf = Long.valueOf(c0xq8.LJIILJJIL());
        }
        sb.append(lValueOf);
        c1bqx.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb));
        if (c0xq8 != null && (strLJIIIIZZ = c0xq8.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0) {
            Task.callInBackground(new ACallableS115S0200000_20(c0xq8, this, 3)).continueWith(new Continuation() { // from class: X.0XEp
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (Intrinsics.areEqual(task.getResult(), Boolean.TRUE)) {
                        final HomeSideBarEntryComponent homeSideBarEntryComponent = this.a;
                        final C0XQ8 c0xq82 = c0xq8;
                        if (!z && (homeSideBarEntryComponent.k != null || homeSideBarEntryComponent.f12670m != null)) {
                            homeSideBarEntryComponent.f12671t = false;
                            C1BQX.LIZIZ.LIZ("HomeSideBarEntryComponent", "showLottie failed: another lottie showing! please check render!");
                        } else {
                            Context context = homeSideBarEntryComponent.a.LIZ.getContext();
                            if (context != null) {
                                AutoPlayLottieView autoPlayLottieView = new AutoPlayLottieView(context, null, 6, 0);
                                autoPlayLottieView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoPlayLottieView, new ViewGroup.LayoutParams(-1, -1));
                                autoPlayLottieView.loop(true);
                                homeSideBarEntryComponent.k = autoPlayLottieView;
                            }
                            homeSideBarEntryComponent.o = c0xq82;
                            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(homeSideBarEntryComponent.a.LIZ.getContext(), c0xq82.LJIIIIZZ());
                            lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.0XEn
                                @Override // com.airbnb.lottie.LottieListener
                                public final void onResult(Object obj) {
                                    Boolean boolValueOf;
                                    long jLJI;
                                    String str;
                                    boolean z2;
                                    LottieComposition lottieComposition = (LottieComposition) obj;
                                    HomeSideBarEntryComponent homeSideBarEntryComponent2 = homeSideBarEntryComponent;
                                    AutoPlayLottieView autoPlayLottieView2 = homeSideBarEntryComponent2.k;
                                    if (autoPlayLottieView2 != null) {
                                        C0XQ8 c0xq83 = c0xq82;
                                        autoPlayLottieView2.setComposition(lottieComposition);
                                        FrameLayout frameLayout = new FrameLayout(autoPlayLottieView2.getContext());
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                                        ViewExtensionsKt.LJIIIZ(autoPlayLottieView2);
                                        frameLayout.addView(autoPlayLottieView2);
                                        homeSideBarEntryComponent2.l = frameLayout;
                                        C0XF5 c0xf5LJ = homeSideBarEntryComponent2.LJ();
                                        Object obj2 = null;
                                        if (c0xf5LJ != null) {
                                            String str2 = homeSideBarEntryComponent2.a.LIZIZ;
                                            String strLIZIZ3 = c0xq83.LIZIZ();
                                            if (strLIZIZ3 == null) {
                                                strLIZIZ3 = "";
                                            }
                                            boolValueOf = Boolean.valueOf(c0xf5LJ.showPendantView(str2, frameLayout, "sidebar_lottie", strLIZIZ3));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                            homeSideBarEntryComponent2.f12671t = false;
                                            if (c0xq83.LJII() == 1) {
                                                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                                if (topTabAbility != null && !topTabAbility.isCurrentDarkMode(false)) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                HomeSideBarEntryComponent.LJJIII(autoPlayLottieView2, !z2);
                                            }
                                            c0xq83.LIZIZ();
                                            Map<String, Object> mapLIZ = c0xq83.LIZ();
                                            if (mapLIZ != null) {
                                                obj2 = mapLIZ.get("activity_name");
                                            }
                                            if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                eventMapBuilderNewBuilder.appendParam("activity_name", str);
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_video_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobActivityVideoIconShow", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                                            }
                                            autoPlayLottieView2.playAnimation();
                                            homeSideBarEntryComponent2.LJIJJ();
                                            long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                                            if (serverTime <= 0) {
                                                TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                                                serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                                            }
                                            if (serverTime >= c0xq83.LIZJ()) {
                                                homeSideBarEntryComponent2.LJJ();
                                            } else {
                                                long jLIZJ = c0xq83.LIZJ() - serverTime;
                                                if (c0xq83.LJIIL() > 0) {
                                                    jLIZJ = RangesKt___RangesKt.coerceAtMost(jLIZJ, c0xq83.LJIIL());
                                                }
                                                String strLJ = c0xq83.LJ();
                                                if (strLJ != null && strLJ.length() != 0 && c0xq83.LJI() > 0 && c0xq83.LJI() < jLIZJ) {
                                                    jLJI = c0xq83.LJI();
                                                } else {
                                                    jLJI = -1;
                                                }
                                                if (jLJI > 0) {
                                                    C1BQX c1bqx2 = C1BQX.LIZIZ;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("degrade runnable delay:");
                                                    sb2.append(jLJI);
                                                    c1bqx2.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb2));
                                                    ThreadUtils.LIZJ(jLJI * 1000, (Runnable) homeSideBarEntryComponent2.u.getValue());
                                                }
                                                if (jLIZJ > 0) {
                                                    C1BQX c1bqx3 = C1BQX.LIZIZ;
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("hide runnable delay:");
                                                    sb3.append(jLIZJ);
                                                    c1bqx3.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb3));
                                                    ThreadUtils.LIZJ(jLIZJ * 1000, (Runnable) homeSideBarEntryComponent2.v.getValue());
                                                }
                                            }
                                        } else {
                                            homeSideBarEntryComponent2.f12671t = true;
                                        }
                                        C1BQX c1bqx4 = C1BQX.LIZIZ;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("showLottie result:");
                                        sb4.append(boolValueOf);
                                        c1bqx4.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb4));
                                    }
                                }
                            });
                            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.0XEo
                                @Override // com.airbnb.lottie.LottieListener
                                public final void onResult(Object obj) {
                                    C1BQX c1bqx2 = C1BQX.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("showLottie failed:");
                                    sb2.append(obj);
                                    c1bqx2.LIZ("HomeSideBarEntryComponent", StringBuilderCache.release(sb2));
                                }
                            });
                        }
                    } else {
                        this.a.f12671t = false;
                        C1BQX.LIZIZ.LIZLLL("HomeSideBarEntryComponent", "show lottie failed, business not find!");
                        String str = this.a.a.LIZIZ;
                        String strLIZIZ3 = c0xq8.LIZIZ();
                        if (strLIZIZ3 == null) {
                            strLIZIZ3 = "";
                        }
                        SideBarMobHelper.LJIJJ(1, 1, str, strLIZIZ3);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        String str = this.a.LIZIZ;
        if (c0xq8 == null || (strLIZIZ2 = c0xq8.LIZIZ()) == null) {
            strLIZIZ2 = "";
        }
        SideBarMobHelper.LJIJJ(1, 3, str, strLIZIZ2);
    }
}
