package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import X.AbstractC881410YbA;
import X.AbstractC892640YtH;
import X.C012A;
import X.C013S;
import X.C0Y9X;
import X.C0YN2;
import X.C0YQD;
import X.C0YSS;
import X.C1220080hkJ;
import X.C882290Yca;
import X.C883010Ydk;
import X.C889280Ynr;
import X.C889430Yo6;
import X.C889450Yo8;
import X.C889660YoT;
import X.C890430Ypi;
import X.C893960YvP;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import X.InterfaceC889500YoD;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import X.InterfaceC892650YtI;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.absettings.SearchAutoPlayStaticBlacklist;
import com.ss.android.ugc.aweme.discover.absettings.SearchLynxActiveEventFixExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchLynxSwitchTabActiveEventExperiment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDeprecateAutoPlayWhiteListExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfig;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfigExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.MixAutoPlayAbility;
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
public final class MixAutoPlayAbility extends AbstractC892640YtH implements WeakHandler.IHandler {
    public static final /* synthetic */ int n = 0;
    public final WeakHandler c;
    public boolean d;
    public boolean e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final AObjectS159S0100000_21 l;

    /* renamed from: m, reason: collision with root package name */
    public final C889450Yo8 f12101m;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "MixAutoPlayAbility";
    }

    public final int LJIJ() {
        AbsSearchViewHolder absSearchViewHolderLJIL = LJIL();
        if (absSearchViewHolderLJIL != null) {
            return absSearchViewHolderLJIL.j2();
        }
        return -1;
    }

    public final SearchDynamicPatch LJIJI() {
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            return C889660YoT.LIZIZ(c893960YvP);
        }
        return null;
    }

    public final a0 LJIJJ() {
        AbsSearchViewHolder absSearchViewHolderLJIL = LJIL();
        if (absSearchViewHolderLJIL != null) {
            return absSearchViewHolderLJIL.l2();
        }
        return null;
    }

    public final FragmentActivity LJIILLIIL() {
        Context context;
        Lazy lazy = SearchTools.LIZ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            context = dynamicCardContextLJIIJJI.a;
        } else {
            context = null;
        }
        return SearchTools.LJIIIIZZ(context);
    }

    public final AbsSearchViewHolder LJIL() {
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

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Yo8] */
    public MixAutoPlayAbility() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "MixAutoPlayAbility_<init>_mHandler");
        this.c = weakHandler;
        this.e = true;
        this.f = 1;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 947));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 948));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 946));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 944));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 945));
        this.l = new AObjectS159S0100000_21(this, 336);
        this.f12101m = new AbstractC881410YbA() { // from class: X.0Yo8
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
                this.b.LJJII(1, false);
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJJLI() {
                MixAutoPlayAbility mixAutoPlayAbility = this.b;
                if (mixAutoPlayAbility.d) {
                    mixAutoPlayAbility.LJJII(0, false);
                }
            }

            @Override // X.InterfaceC873680Y9b
            public final void LJIIIZ() {
                MixAutoPlayAbility mixAutoPlayAbility = this.b;
                if (mixAutoPlayAbility.d) {
                    mixAutoPlayAbility.LJJII(1, false);
                    ((ScrollStateObserver) mixAutoPlayAbility.j.getValue()).LJIIIZ();
                }
            }
        };
    }

    public final InterfaceC889180Ynh LJIJJLI() {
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
        sb.append(LJIJ());
        sb.append(' ');
        StringBuilderCache.release(sb);
        return interfaceC889180Ynh;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        Boolean staticCardNotPlay;
        boolean z;
        String cardTypeName;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        Intrinsics.checkNotNull(dynamicCardContextLJIIJJI);
        if (Intrinsics.areEqual(dynamicCardContextLJIIJJI.d, "general")) {
            SearchDynamicPatch searchDynamicPatchLJIJI = LJIJI();
            AbsSearchViewHolder absSearchViewHolder = null;
            if (searchDynamicPatchLJIJI != null) {
                staticCardNotPlay = searchDynamicPatchLJIJI.getStaticCardNotPlay();
            } else {
                staticCardNotPlay = null;
            }
            boolean z2 = true;
            if (((SearchAutoPlayConfig) SearchAutoPlayConfigExperiment.LIZIZ.getValue()).getFilterStaticCard() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (searchDynamicPatchLJIJI != null) {
                cardTypeName = searchDynamicPatchLJIJI.getCardTypeName();
            } else {
                cardTypeName = "";
            }
            if (z || SearchAutoPlayStaticBlacklist.LIZ().contains(cardTypeName) || ((C882290Yca.LIZ(searchDynamicPatchLJIJI) || ((C883010Ydk.LIZ(searchDynamicPatchLJIJI) && !Intrinsics.areEqual(staticCardNotPlay, Boolean.TRUE)) || C882290Yca.LIZIZ(searchDynamicPatchLJIJI))) && !SearchDeprecateAutoPlayWhiteListExperiment.LIZ())) {
                z2 = false;
            }
            AbsSearchViewHolder absSearchViewHolderLJIL = LJIL();
            if (absSearchViewHolderLJIL != null) {
                absSearchViewHolderLJIL.h2(LJIJJ());
                absSearchViewHolder = absSearchViewHolderLJIL;
            }
            if (SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) {
                if (absSearchViewHolder != null) {
                    absSearchViewHolder.p2();
                }
                if (!z2) {
                    this.e = false;
                    return;
                }
                return;
            }
            if (z2 || absSearchViewHolder == null) {
                return;
            }
            absSearchViewHolder.p2();
        }
    }

    public final void LJJIII() {
        a0 a0VarLJIJJ;
        SearchResultActivity searchResultActivity;
        if (((Boolean) SearchLynxSwitchTabActiveEventExperiment.LIZ.getValue()).booleanValue()) {
            QmiHandler.removeMessages2(this.c, 1);
        }
        SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(LJIILLIIL());
        InterfaceC873680Y9b interfaceC873680Y9bLl1 = null;
        if (searchImmersiveHelperLIZ != null) {
            interfaceC873680Y9bLl1 = searchImmersiveHelperLIZ.ll1();
        }
        if (LJIJ() == 0 && interfaceC873680Y9bLl1 != null) {
            interfaceC873680Y9bLl1.releaseMedia();
        }
        InterfaceC889180Ynh interfaceC889180YnhLJIJJLI = LJIJJLI();
        if ((interfaceC889180YnhLJIJJLI == null || interfaceC889180YnhLJIJJLI.n2() == null) && (a0VarLJIJJ = LJIJJ()) != null) {
            a0VarLJIJJ.LJIJJ((ScrollStateObserver) this.j.getValue());
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.LLLII((C889430Yo6) this.i.getValue());
        }
        ((LiveData) this.k.getValue()).removeObserver(this.l);
        SearchMediaCenter.LIZ.LJIJ(this.f12101m);
        if (!SearchIterationCodeSettings.LIZIZ("fix_lynx_card_resign_active_on_detach")) {
            LJJII(1, false);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1) {
            SearchMediaCenter.LIZ.LJIILJJIL(this.f12101m);
        }
    }

    public final void LJJI(InterfaceC873680Y9b interfaceC873680Y9b) {
        InterfaceC889500YoD interfaceC889500YoD;
        DynamicDocument dynamicDocument;
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZLLL(this.f12101m);
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        InterfaceC892650YtI interfaceC892650YtI = null;
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
            interfaceC892650YtI = dynamicDocument.d;
        }
        if ((interfaceC892650YtI instanceof InterfaceC889500YoD) && (interfaceC889500YoD = (InterfaceC889500YoD) interfaceC892650YtI) != null) {
            interfaceC889500YoD.LJII(interfaceC873680Y9b);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        AbsSearchViewHolder absSearchViewHolderLJIL;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        Intrinsics.checkNotNull(dynamicCardContextLJIIJJI);
        DynamicDocument dynamicDocument = dynamicCardContextLJIIJJI.c;
        Intrinsics.checkNotNullParameter(dynamicDocument, "<this>");
        a0 a0Var = (a0) dynamicDocument.LIZ("extra_value_auto_play_manager");
        if (a0Var != null && (absSearchViewHolderLJIL = LJIL()) != null) {
            absSearchViewHolderLJIL.r2(a0Var);
        }
    }

    public final boolean LJIILL(SearchDynamicPatch searchDynamicPatch) {
        if (C013S.LIZ) {
            if ((C882290Yca.LIZIZ(searchDynamicPatch) || SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) && this.e) {
                return true;
            }
            return false;
        }
        if (C882290Yca.LIZIZ(searchDynamicPatch)) {
            return true;
        }
        if (SearchDeprecateAutoPlayWhiteListExperiment.LIZ() && this.e) {
            return true;
        }
        return false;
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

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (LJIJJ() == null) {
            return;
        }
        EventBusWrapper.register(this);
        SearchDynamicPatch searchDynamicPatchLJIJI = LJIJI();
        if (searchDynamicPatchLJIJI != null && LJIILL(searchDynamicPatchLJIJI)) {
            LJJIFFI(false);
        }
        LiveData liveData = (LiveData) this.g.getValue();
        FragmentActivity fragmentActivityLJIILLIIL = LJIILLIIL();
        Intrinsics.checkNotNull(fragmentActivityLJIILLIIL);
        liveData.observe(fragmentActivityLJIILLIIL, (Observer) this.h.getValue());
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        EventBusWrapper.unregister(this);
        if (LJIJJ() == null) {
            return;
        }
        SearchDynamicPatch searchDynamicPatchLJIJI = LJIJI();
        if (searchDynamicPatchLJIJI != null && LJIILL(searchDynamicPatchLJIJI)) {
            LJJIII();
        }
        ((LiveData) this.g.getValue()).removeObserver((Observer) this.h.getValue());
        this.f = 1;
    }

    @Subscribe
    public final void updatePlayObserverPros(C889280Ynr event) {
        boolean z;
        a0 a0VarLJIJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && event.LIZ == dynamicCardContextLJIIJJI.LIZLLL() && !(z = event.LIZIZ)) {
            this.e = z;
            ScrollStateObserver scrollStateObserver = (ScrollStateObserver) this.j.getValue();
            if (scrollStateObserver != null && (a0VarLJIJJ = LJIJJ()) != null) {
                a0VarLJIJJ.LJIJJ(scrollStateObserver);
            }
            a0 a0VarLJIJJ2 = LJIJJ();
            if (a0VarLJIJJ2 != null) {
                a0VarLJIJJ2.LJIILL();
            }
        }
    }

    public final void LJJIFFI(boolean z) {
        ScrollStateObserver scrollStateObserverN2;
        InterfaceC873680Y9b interfaceC873680Y9bLJIIJ;
        SearchResultActivity searchResultActivity;
        InterfaceC889180Ynh interfaceC889180YnhLJIJJLI = LJIJJLI();
        String simpleName = null;
        if (interfaceC889180YnhLJIJJLI != null) {
            scrollStateObserverN2 = interfaceC889180YnhLJIJJLI.n2();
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
        sb.append(LJIJ());
        StringBuilderCache.release(sb);
        if (scrollStateObserverN2 != null && SearchDeprecateAutoPlayWhiteListExperiment.LIZ()) {
            boolean z2 = scrollStateObserverN2 instanceof C0Y9X;
            scrollStateObserverN2.d = (ScrollStateObserver) this.j.getValue();
        } else {
            a0 a0VarLJIJJ = LJIJJ();
            if (a0VarLJIJJ != null) {
                a0VarLJIJJ.LJIJI((ScrollStateObserver) this.j.getValue());
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) currentActivity) != null) {
            searchResultActivity.e((C889430Yo6) this.i.getValue());
        }
        LiveData liveData = (LiveData) this.k.getValue();
        FragmentActivity fragmentActivityLJIILLIIL = LJIILLIIL();
        Intrinsics.checkNotNull(fragmentActivityLJIILLIIL);
        liveData.observe(fragmentActivityLJIILLIIL, this.l);
        InterfaceC889180Ynh interfaceC889180YnhLJIJJLI2 = LJIJJLI();
        if (interfaceC889180YnhLJIJJLI2 != null && (interfaceC873680Y9bLJIIJ = interfaceC889180YnhLJIJJLI2.LJIIJ()) != null) {
            this.f12101m.a = new WeakReference<>(interfaceC873680Y9bLJIIJ);
        }
        if (z && ((Boolean) SearchLynxSwitchTabActiveEventExperiment.LIZ.getValue()).booleanValue()) {
            this.c.sendEmptyMessage(1);
        } else {
            SearchMediaCenter.LIZ.LJIILJJIL(this.f12101m);
        }
    }

    public final void LJJII(int i, boolean z) {
        final InterfaceC873680Y9b interfaceC873680Y9bLl1;
        final boolean z2;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ;
        SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(LJIILLIIL());
        if (searchImmersiveHelperLIZ != null) {
            interfaceC873680Y9bLl1 = searchImmersiveHelperLIZ.ll1();
        } else {
            interfaceC873680Y9bLl1 = null;
        }
        if (LJIJ() == 0 && interfaceC873680Y9bLl1 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f == i && ((!z && z2) || SearchLynxActiveEventFixExperiment.LIZ())) {
            return;
        }
        this.f = i;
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
        Runnable runnable = new Runnable() { // from class: X.0YoB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z2) {
                    this.LJJI(interfaceC873680Y9bLl1);
                } else {
                    this.LJJI(null);
                }
            }
        };
        if (C012A.LIZ) {
            Lazy lazy = SearchTools.LIZ;
            SearchTools.LJIIJJI().post(runnable);
        } else {
            runnable.run();
        }
    }
}
