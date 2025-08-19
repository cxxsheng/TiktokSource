package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.AbstractC881410YbA;
import X.AbstractC892640YtH;
import X.C012A;
import X.C0YN2;
import X.C0YQD;
import X.C0YSS;
import X.C1220080hkJ;
import X.C883010Ydk;
import X.C889280Ynr;
import X.C889460Yo9;
import X.C889660YoT;
import X.C890430Ypi;
import X.C893960YvP;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import X.InterfaceC889500YoD;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import X.InterfaceC892650YtI;
import android.content.Context;
import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchLynxActiveEventFixExperiment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce.PhotoSearchAutoPlayAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class PhotoSearchAutoPlayAbility extends AbstractC892640YtH {
    public static final /* synthetic */ int h = 0;
    public boolean c;
    public int d = 1;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 957));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 956));
    public final C889460Yo9 g = new AbstractC881410YbA() { // from class: X.0Yo9
        @Override // X.InterfaceC873680Y9b
        public final void LJJLIIIJLJLI() {
        }

        @Override // X.InterfaceC873680Y9b
        public final View LJJLIIIJLLLLLLLZ() {
            return null;
        }

        @Override // X.InterfaceC873680Y9b
        public final void releaseMedia() {
        }

        @Override // X.InterfaceC873680Y9b
        public final void LJIIIIZZ() {
            this.b.LJIJJLI(1, false);
        }

        @Override // X.InterfaceC873680Y9b
        public final void LJJLI() {
            PhotoSearchAutoPlayAbility photoSearchAutoPlayAbility = this.b;
            if (photoSearchAutoPlayAbility.c) {
                photoSearchAutoPlayAbility.LJIJJLI(0, false);
            }
        }

        @Override // X.InterfaceC873680Y9b
        public final void LJIIIZ() {
            PhotoSearchAutoPlayAbility photoSearchAutoPlayAbility = this.b;
            if (photoSearchAutoPlayAbility.c) {
                photoSearchAutoPlayAbility.LJIJJLI(1, false);
                ((ScrollStateObserver) photoSearchAutoPlayAbility.f.getValue()).LJIIIZ();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "PhotoAutoPlayAbility";
    }

    public final int LJIILL() {
        AbsSearchViewHolder absSearchViewHolderLJIJI = LJIJI();
        if (absSearchViewHolderLJIJI != null) {
            return absSearchViewHolderLJIJI.j2();
        }
        return -1;
    }

    public final a0 LJIILLIIL() {
        AbsSearchViewHolder absSearchViewHolderLJIJI = LJIJI();
        if (absSearchViewHolderLJIJI != null) {
            return absSearchViewHolderLJIJI.l2();
        }
        return null;
    }

    public final AbsSearchViewHolder LJIJI() {
        InterfaceC889970Yoy interfaceC889970YoyLIZJ;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
        } else {
            interfaceC889970YoyLIZJ = null;
        }
        if (!(interfaceC889970YoyLIZJ instanceof AbsSearchViewHolder)) {
            return null;
        }
        return (AbsSearchViewHolder) interfaceC889970YoyLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r0 = r4.LJIIJJI()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.d
            java.lang.String r0 = "photo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L48
            X.0YvP r0 = r4.b
            r3 = 0
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r0 = X.C889660YoT.LIZIZ(r0)
            if (r0 == 0) goto L54
            java.lang.Boolean r1 = r0.getStaticCardNotPlay()
        L20:
            boolean r0 = X.C883010Ydk.LIZ(r0)
            if (r0 == 0) goto L51
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L51
            r2 = 0
        L2f:
            com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder r1 = r4.LJIJI()
            if (r1 == 0) goto L3d
            com.ss.android.ugc.aweme.flowfeed.utils.a0 r0 = r4.LJIILLIIL()
            r1.h2(r0)
            r3 = r1
        L3d:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchDeprecateAutoPlayWhiteListExperiment.LIZ()
            if (r0 == 0) goto L49
            if (r3 == 0) goto L48
            r3.p2()
        L48:
            return
        L49:
            if (r2 != 0) goto L48
            if (r3 == 0) goto L48
            r3.p2()
            return
        L51:
            r2 = 1
            goto L2f
        L53:
            r0 = r3
        L54:
            r1 = r3
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce.PhotoSearchAutoPlayAbility.LJII():void");
    }

    public final InterfaceC889180Ynh LJIJ() {
        InterfaceC889180Ynh interfaceC889180Ynh;
        C890430Ypi c890430YpiLJII;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        String simpleName = null;
        if (interfaceC889820YojLJIIJ != null && (c890430YpiLJII = interfaceC889820YojLJIIJ.LJII()) != null) {
            interfaceC889180Ynh = (InterfaceC889180Ynh) C0YN2.LIZIZ(c890430YpiLJII, InterfaceC889180Ynh.class);
        } else {
            interfaceC889180Ynh = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchComponent: ");
        if (interfaceC889180Ynh != null) {
            simpleName = interfaceC889180Ynh.getClass().getSimpleName();
        }
        sb.append(simpleName);
        sb.append(" rank: ");
        sb.append(LJIILL());
        sb.append(' ');
        StringBuilderCache.release(sb);
        return interfaceC889180Ynh;
    }

    public final void LJIJJ(InterfaceC873680Y9b interfaceC873680Y9b) {
        InterfaceC892650YtI interfaceC892650YtI;
        DynamicDocument dynamicDocument;
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this.g);
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
            interfaceC892650YtI = dynamicDocument.d;
        } else {
            interfaceC892650YtI = null;
        }
        Intrinsics.checkNotNull(interfaceC892650YtI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.base.IHostControllerDelegate");
        ((InterfaceC889500YoD) interfaceC892650YtI).LJII(interfaceC873680Y9b);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        AbsSearchViewHolder absSearchViewHolderLJIJI;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        Intrinsics.checkNotNull(dynamicCardContextLJIIJJI);
        DynamicDocument dynamicDocument = dynamicCardContextLJIIJJI.c;
        Intrinsics.checkNotNullParameter(dynamicDocument, "<this>");
        a0 a0Var = (a0) dynamicDocument.LIZ("extra_value_auto_play_manager");
        if (a0Var != null) {
            C893960YvP c893960YvP = this.b;
            if (c893960YvP != null) {
                searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
            } else {
                searchDynamicPatchLIZIZ = null;
            }
            if (C883010Ydk.LIZ(searchDynamicPatchLIZIZ) && (absSearchViewHolderLJIJI = LJIJI()) != null) {
                absSearchViewHolderLJIJI.r2(a0Var);
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        C890430Ypi c890430YpiLJII;
        C0YSS c0yssLIZ;
        a0 a0Var;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && interfaceC889820YojLJIIJ.LJII() != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
            if (interfaceC889820YojLJIIJ2 != null && (c890430YpiLJII = interfaceC889820YojLJIIJ2.LJII()) != null && (c0yssLIZ = C1220080hkJ.LIZ(c890430YpiLJII)) != null && (a0Var = c0yssLIZ.LIZ) != null) {
                a0Var.LJIJ();
                return;
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Subscribe
    public final void updatePlayObserverPros(C889280Ynr event) {
        a0 a0VarLJIILLIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && event.LIZ == dynamicCardContextLJIIJJI.LIZLLL() && !event.LIZIZ) {
            ScrollStateObserver scrollStateObserver = (ScrollStateObserver) this.f.getValue();
            if (scrollStateObserver != null && (a0VarLJIILLIIL = LJIILLIIL()) != null) {
                a0VarLJIILLIIL.LJIJJ(scrollStateObserver);
            }
            a0 a0VarLJIILLIIL2 = LJIILLIIL();
            if (a0VarLJIILLIIL2 != null) {
                a0VarLJIILLIIL2.LJIILL();
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Context context;
        a0 a0VarLJIILLIIL;
        Intrinsics.checkNotNullParameter(v, "v");
        EventBusWrapper.unregister(this);
        if (LJIILLIIL() == null) {
            return;
        }
        C893960YvP c893960YvP = this.b;
        InterfaceC873680Y9b interfaceC873680Y9bLl1 = null;
        if (c893960YvP != null && C889660YoT.LIZIZ(c893960YvP) != null) {
            Lazy lazy = SearchTools.LIZ;
            DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
            if (dynamicCardContextLJIIJJI != null) {
                context = dynamicCardContextLJIIJJI.a;
            } else {
                context = null;
            }
            SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(SearchTools.LJIIIIZZ(context));
            if (searchImmersiveHelperLIZ != null) {
                interfaceC873680Y9bLl1 = searchImmersiveHelperLIZ.ll1();
            }
            if (LJIILL() == 0 && interfaceC873680Y9bLl1 != null) {
                interfaceC873680Y9bLl1.releaseMedia();
            }
            InterfaceC889180Ynh interfaceC889180YnhLJIJ = LJIJ();
            if ((interfaceC889180YnhLJIJ == null || interfaceC889180YnhLJIJ.n2() == null) && (a0VarLJIILLIIL = LJIILLIIL()) != null) {
                a0VarLJIILLIIL.LJIJJ((ScrollStateObserver) this.f.getValue());
            }
            SearchMediaCenter.LIZ.LJIJ(this.g);
        }
        this.d = 1;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        ScrollStateObserver scrollStateObserverN2;
        InterfaceC873680Y9b interfaceC873680Y9bLJIIJ;
        Intrinsics.checkNotNullParameter(v, "v");
        if (LJIILLIIL() == null) {
            return;
        }
        EventBusWrapper.register(this);
        C893960YvP c893960YvP = this.b;
        String simpleName = null;
        if (c893960YvP != null) {
            searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
        } else {
            searchDynamicPatchLIZIZ = null;
        }
        if (C883010Ydk.LIZ(searchDynamicPatchLIZIZ)) {
            InterfaceC889180Ynh interfaceC889180YnhLJIJ = LJIJ();
            if (interfaceC889180YnhLJIJ != null) {
                scrollStateObserverN2 = interfaceC889180YnhLJIJ.n2();
            } else {
                scrollStateObserverN2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("searchElementScrollStateObserver ");
            if (scrollStateObserverN2 != null) {
                simpleName = scrollStateObserverN2.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(" rank:");
            sb.append(LJIILL());
            StringBuilderCache.release(sb);
            if (scrollStateObserverN2 != null) {
                scrollStateObserverN2.d = (ScrollStateObserver) this.f.getValue();
            } else {
                a0 a0VarLJIILLIIL = LJIILLIIL();
                if (a0VarLJIILLIIL != null) {
                    a0VarLJIILLIIL.LJIJI((ScrollStateObserver) this.f.getValue());
                }
            }
            InterfaceC889180Ynh interfaceC889180YnhLJIJ2 = LJIJ();
            if (interfaceC889180YnhLJIJ2 != null && (interfaceC873680Y9bLJIIJ = interfaceC889180YnhLJIJ2.LJIIJ()) != null) {
                this.g.a = new WeakReference<>(interfaceC873680Y9bLJIIJ);
            }
            SearchMediaCenter.LIZ.LJIILJJIL(this.g);
        }
    }

    public final void LJIJJLI(int i, boolean z) {
        Context context;
        final boolean z2;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ;
        Lazy lazy = SearchTools.LIZ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        final InterfaceC873680Y9b interfaceC873680Y9bLl1 = null;
        if (dynamicCardContextLJIIJJI != null) {
            context = dynamicCardContextLJIIJJI.a;
        } else {
            context = null;
        }
        SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(SearchTools.LJIIIIZZ(context));
        if (searchImmersiveHelperLIZ != null) {
            interfaceC873680Y9bLl1 = searchImmersiveHelperLIZ.ll1();
        }
        if (LJIILL() == 0 && interfaceC873680Y9bLl1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.d == i && ((!z && z2) || SearchLynxActiveEventFixExperiment.LIZ())) {
            return;
        }
        this.d = i;
        if (i != 0) {
            if (i == 1 && (interfaceC889820YojLJIIJ = LJIIJ()) != null) {
                interfaceC889820YojLJIIJ.sendEvent("didResignActive", new JSONObject());
                return;
            }
            return;
        }
        InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
        if (interfaceC889820YojLJIIJ2 != null) {
            interfaceC889820YojLJIIJ2.sendEvent("didBecomeActive", new JSONObject());
        }
        Runnable runnable = new Runnable() { // from class: X.0YoC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z2) {
                    this.LJIJJ(interfaceC873680Y9bLl1);
                } else {
                    this.LJIJJ(null);
                }
            }
        };
        if (C012A.LIZ) {
            Lazy lazy2 = SearchTools.LIZ;
            SearchTools.LJIIJJI().post(runnable);
        } else {
            runnable.run();
        }
    }
}
