package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import X.C0Z0S;
import X.C0Z1J;
import X.C0Z1L;
import X.C0ZHL;
import X.C1211880hX5;
import X.C1211900hX7;
import X.C1214800hbn;
import X.C1214830hbq;
import X.C1214840hbr;
import X.C1214890hbw;
import X.C1214900hbx;
import X.C1214930hc0;
import X.C1215060hcD;
import X.C874120YAt;
import X.C898510Z6o;
import X.C938603ev;
import X.InterfaceC1205250hMO;
import X.InterfaceC1209270hSs;
import X.InterfaceC1215000hc7;
import X.InterfaceC1215020hc9;
import X.InterfaceC1215070hcE;
import X.InterfaceC887430Yks;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC900500ZEf;
import Y.ACListenerS39S0200000_26;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardFirstChildFoldExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import com.ss.android.ugc.aweme.search.module.stream.AiStreamExternalState;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class FoldCardManager implements VirtualLayoutManager.ILayoutChildrenChangeListener, C0Z1J {
    public boolean A;
    public SearchCardUiInfo B;
    public View C;
    public View D;
    public View E;
    public LottieAnimationView F;
    public ViewGroup G;
    public ViewGroup H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f9530J;
    public boolean K;
    public int L;
    public final C1214840hbr M;
    public C1215060hcD N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC1215000hc7 f9531O;
    public final HashMap<FeedStructModel, ScrollStateObserver> P;
    public boolean Q;
    public AiStreamExternalState R;
    public final C1211880hX5 S;
    public final C1214830hbq T;
    public final C1214930hc0 U;
    public final C1211900hX7 V;
    public final String a;
    public final C1214890hbw b;
    public JsonObject c;
    public final HashMap<String, ArrayList<InterfaceC1215020hc9>> d;
    public final HashMap<Integer, C1214900hbx> e;
    public InterfaceC891850Ys0<C898510Z6o> f;
    public C0Z1L g;
    public final ArrayList<View> h;
    public final ArrayList<FeedStructModel> i;
    public int j;
    public final HashMap<FeedStructModel, Integer> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f9532m;
    public int n;
    public int o;
    public RecyclerView p;
    public final FoldableData q;
    public C0ZHL r;
    public FeedStructModel s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9533t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    @Override // X.C0Z1J
    public final void LLJLLIL(FeedStructModel feedStructModel) {
    }

    @Override // X.C0Z1J
    public final void LLLLZI(FeedStructModel feedStructModel) {
    }

    public final View LJ() {
        GeneralFeedContainerCore generalFeedContainerCoreLIZLLL = LIZLLL();
        if (generalFeedContainerCoreLIZLLL != null) {
            return generalFeedContainerCoreLIZLLL.findViewByPosition(this.n);
        }
        return null;
    }

    public final GeneralFeedContainerCore LIZLLL() {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.f;
        if (interfaceC891850Ys0 != null) {
            interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
        } else {
            interfaceC896970Z0qA0 = null;
        }
        if (!(interfaceC896970Z0qA0 instanceof GeneralFeedContainerCore)) {
            return null;
        }
        return (GeneralFeedContainerCore) interfaceC896970Z0qA0;
    }

    public final void LJIIL() {
        this.e.clear();
        this.u = false;
        this.v = false;
        this.x = 0;
        this.j = -1;
        this.w = 0;
        this.z = false;
        this.A = false;
        this.P.clear();
        this.s = null;
    }

    public final void LIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.C;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.height == -2) {
            marginLayoutParams.height = this.f9532m;
            View view2 = this.C;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
        }
    }

    public final void LJI() {
        Integer numValueOf;
        LottieAnimationView lottieAnimationView = this.F;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamStateChange finish ");
        LottieAnimationView lottieAnimationView2 = this.F;
        if (lottieAnimationView2 != null) {
            numValueOf = Integer.valueOf(lottieAnimationView2.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    public final void LJIILL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.v) {
            LIZ();
            return;
        }
        if (this.z && !this.u) {
            LIZ();
            return;
        }
        View view = this.C;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null || marginLayoutParams.height == -2) {
            return;
        }
        marginLayoutParams.height = -2;
        View view2 = this.C;
        if (view2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
    }

    public final void LJIIJJI() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        SearchScrollViewController searchScrollViewControllerD;
        LJIIL();
        View view = this.C;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.D;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.E;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.F;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        C0ZHL c0zhl = this.r;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC900500ZEf) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC900500ZEf) {
                obj = next;
            }
            InterfaceC900500ZEf interfaceC900500ZEf = (InterfaceC900500ZEf) obj;
            if (interfaceC900500ZEf != null && (searchScrollViewControllerD = interfaceC900500ZEf.d()) != null) {
                searchScrollViewControllerD.c = false;
            }
        }
    }

    public final void LJIILIIL() {
        Integer numValueOf;
        LottieAnimationView lottieAnimationView = this.F;
        if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 8) {
            LottieAnimationView lottieAnimationView2 = this.F;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView3 = this.F;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setProgress(0.0f);
            }
            LottieAnimationView lottieAnimationView4 = this.F;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.playAnimation();
            }
        }
        LottieAnimationView lottieAnimationView5 = this.F;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setVisibility(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamStateChange loading ");
        LottieAnimationView lottieAnimationView6 = this.F;
        if (lottieAnimationView6 != null) {
            numValueOf = Integer.valueOf(lottieAnimationView6.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    public final void LJIJ() {
        FeedModel feedModel;
        List<FeedStructModel> flatList;
        GeneralFeedContainerCore generalFeedContainerCoreLIZLLL;
        Integer numLLZZJLIL;
        GeneralFeedContainerCore generalFeedContainerCoreLIZLLL2 = LIZLLL();
        FeedStructModel feedStructModel = null;
        if (generalFeedContainerCoreLIZLLL2 != null && (feedModel = generalFeedContainerCoreLIZLLL2.s) != null && (flatList = feedModel.getFlatList()) != null) {
            for (FeedStructModel feedStructModel2 : flatList) {
                C1214800hbn c1214800hbn = C1214800hbn.LIZ;
                String str = this.a;
                c1214800hbn.getClass();
                if (C1214800hbn.LJIIIIZZ(feedStructModel2, str)) {
                    feedStructModel = feedStructModel2;
                }
            }
            if (feedStructModel != null && (generalFeedContainerCoreLIZLLL = LIZLLL()) != null && (numLLZZJLIL = generalFeedContainerCoreLIZLLL.LLZZJLIL(feedStructModel)) != null) {
                int iIntValue = numLLZZJLIL.intValue();
                this.n = iIntValue;
                LJIILJJIL(iIntValue);
                if (this.q.isFold()) {
                    C1215060hcD c1215060hcD = this.N;
                    if (c1215060hcD != null) {
                        c1215060hcD.c = this.n;
                        return;
                    }
                    return;
                }
                C1215060hcD c1215060hcD2 = this.N;
                if (c1215060hcD2 == null) {
                    return;
                }
                c1215060hcD2.c = -1;
            }
        }
    }

    public final void LIZJ() {
        Integer numValueOf;
        this.i.clear();
        ArrayList<View> arrayList = this.h;
        if (arrayList != null) {
            Iterator<View> it = arrayList.iterator();
            while (it.hasNext()) {
                View next = it.next();
                C1214800hbn.LIZ.getClass();
                C1214800hbn.LIZ(next);
                LJIIJ("onUnFoldView", new ALambdaS910S0100000_26(next, 88));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expandLayout#searchId:");
                sb.append(this.a);
                sb.append(" insertCardListenerMap.get(searchId):");
                ArrayList<InterfaceC1215020hc9> arrayList2 = this.d.get(this.a);
                if (arrayList2 != null) {
                    numValueOf = Integer.valueOf(arrayList2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                StringBuilderCache.release(sb);
            }
        }
        this.h.clear();
        this.k.clear();
        this.u = false;
        LJIIJ("onExpand", AFLambdaS384S0000000_26.get$arr$(28));
        this.v = true;
        this.u = false;
        LJIJ();
        InterfaceC1215000hc7 interfaceC1215000hc7 = this.f9531O;
        if (interfaceC1215000hc7 != null) {
            interfaceC1215000hc7.LJJIZ();
        }
    }

    public final void LJIILJJIL(int i) {
        FeedStructModel feedStructModelLLZLL;
        int i2 = i + 1;
        this.o = i2;
        GeneralFeedContainerCore generalFeedContainerCoreLIZLLL = LIZLLL();
        if (generalFeedContainerCoreLIZLLL != null && (feedStructModelLLZLL = generalFeedContainerCoreLIZLLL.LLZLL(i2)) != null && LJIIIZ(feedStructModelLLZLL)) {
            this.o = i + 2;
        }
    }

    public static boolean LJIIIZ(FeedStructModel feedStructModel) {
        String asString;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        if (feedStructModel != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        return Intrinsics.areEqual(asString, "ai_bottom_empty_card");
    }

    public final void LJII(C0ZHL c0zhl) throws Throwable {
        C1214890hbw c1214890hbw = this.b;
        if (c1214890hbw != null && !c1214890hbw.LJFF) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c0zhl.LIZ), R.layout.__res_0x7f0d31e6, null, false);
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.MarginLayoutParams(-1, this.l));
        }
        View view = this.D;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    public final boolean isShouldInterceptHeightSpec(View view) {
        String string;
        Object tag;
        Object tag2;
        String string2 = null;
        if (view != null && (tag2 = view.getTag(R.id.xhc)) != null) {
            string = tag2.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "top_one_card")) {
            if (view != null && (tag = view.getTag(R.id.xhb)) != null) {
                string2 = tag.toString();
            }
            if (Intrinsics.areEqual(string2, this.a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ(C0ZHL c0zhl) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c0zhl.LIZ), R.layout.__res_0x7f0d31e9, null, false);
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.button);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.C;
        if (view != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aww);
        } else {
            lottieAnimationView = null;
        }
        this.F = lottieAnimationView;
        View view2 = this.C;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.MarginLayoutParams(-1, -2));
        }
        View view3 = this.C;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.E;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS39S0200000_26(this, c0zhl, 6));
        }
        C1214890hbw c1214890hbw = this.b;
        if (c1214890hbw != null) {
            this.f9532m = (int) C938603ev.LIZ(c1214890hbw.LIZJ);
        }
        C1214890hbw c1214890hbw2 = this.b;
        if (c1214890hbw2 != null && !c1214890hbw2.LIZLLL) {
            LJI();
            this.F = null;
        }
    }

    public final void LJIILLIIL(boolean z) {
        final boolean z2;
        boolean z3;
        final Ref.IntRef intRef = new Ref.IntRef();
        C1214800hbn c1214800hbn = C1214800hbn.LIZ;
        HashMap<Integer, C1214900hbx> map = this.e;
        String str = this.a;
        c1214800hbn.getClass();
        boolean z4 = false;
        int iLIZJ = C1214800hbn.LIZJ(str, map, false);
        intRef.element = iLIZJ;
        if (iLIZJ != this.j || z) {
            this.j = iLIZJ;
            if (iLIZJ < this.q.getFoldHeight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!this.v && !z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.u = z3;
            if (this.w != -1 || z) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (this.v || z2) {
                    z4 = true;
                }
                booleanRef.element = z4;
                final Ref.IntRef intRef2 = new Ref.IntRef();
                intRef2.element = this.q.getFoldHeight() - intRef.element;
                LJIIJ("onInsertCard", new Function1<InterfaceC1215020hc9, Unit>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager$updateInsertStatus$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1215020hc9 interfaceC1215020hc9) {
                        InterfaceC1215020hc9 interfaceC1215020hc92 = interfaceC1215020hc9;
                        if (interfaceC1215020hc92 != null) {
                            interfaceC1215020hc92.LIZIZ(intRef2.element, booleanRef.element);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    @Override // X.C0Z1J
    public final void LLJIJIL(FeedStructModel feedStructModel) {
        C874120YAt c874120YAt;
        Object next;
        a0 scrollStateManager;
        ViewGroup.LayoutParams layoutParams = null;
        if (feedStructModel != null) {
            C1214800hbn c1214800hbn = C1214800hbn.LIZ;
            String str = this.a;
            c1214800hbn.getClass();
            if (C1214800hbn.LJIIIIZZ(feedStructModel, str)) {
                C0ZHL c0zhl = this.r;
                if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC887430Yks) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC887430Yks)) {
                        next = null;
                    }
                    InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) next;
                    if (interfaceC887430Yks != null && (scrollStateManager = interfaceC887430Yks.getScrollStateManager()) != null) {
                        scrollStateManager.LJIJJ(this.P.get(feedStructModel));
                    }
                }
                this.P.remove(feedStructModel);
            }
        }
        if (Intrinsics.areEqual(this.s, feedStructModel)) {
            View viewLJ = LJ();
            if (viewLJ != null && (layoutParams = viewLJ.getLayoutParams()) != null) {
                layoutParams.height = 0;
            }
            View viewLJ2 = LJ();
            if (viewLJ2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJ2, layoutParams);
            }
            this.A = true;
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    public final void onLayoutChildrenChanged(LinearLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (this.y && this.f9533t && !this.v) {
            C1214800hbn.LIZ.getClass();
            Map mapLJ = C1214800hbn.LJ(layoutManager);
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int i = this.n;
            if (i != -1 && i < iFindFirstVisibleItemPosition) {
                if (!C1214800hbn.LJIIIZ((View) ((HashMap) mapLJ).get(Integer.valueOf(iFindFirstVisibleItemPosition)), this.a)) {
                    return;
                }
            }
            if (!this.q.isFold()) {
                return;
            }
            C1214800hbn.LJIIJJI(this.e, mapLJ, LIZLLL(), this.a);
            LJIILLIIL(false);
        }
    }

    @Override // X.C0Z1J
    public final void v(FeedStructModel feedStructModel) {
        ICachalotCard iCachalotCardLJJIII;
        View view;
        int iHashCode;
        CachalotCard cachalotCard;
        C874120YAt c874120YAt;
        Object next;
        a0 scrollStateManager;
        if (feedStructModel != null) {
            C1214800hbn c1214800hbn = C1214800hbn.LIZ;
            String str = this.a;
            c1214800hbn.getClass();
            if (C1214800hbn.LJIIIIZZ(feedStructModel, str)) {
                InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.f;
                Object obj = null;
                if (interfaceC891850Ys0 != null) {
                    iCachalotCardLJJIII = interfaceC891850Ys0.LJJIII(feedStructModel);
                } else {
                    iCachalotCardLJJIII = null;
                }
                if ((iCachalotCardLJJIII instanceof CachalotCard) && (cachalotCard = (CachalotCard) iCachalotCardLJJIII) != null) {
                    view = cachalotCard.getView();
                    if (view != null) {
                        C0Z0S c0z0s = new C0Z0S(view);
                        c0z0s.e = true;
                        C0ZHL c0zhl = this.r;
                        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                            Iterator<T> it = c874120YAt.LIZIZ().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof InterfaceC887430Yks) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (next instanceof InterfaceC887430Yks) {
                                obj = next;
                            }
                            InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) obj;
                            if (interfaceC887430Yks != null && (scrollStateManager = interfaceC887430Yks.getScrollStateManager()) != null) {
                                scrollStateManager.LJIJI(c0z0s);
                            }
                        }
                        this.P.put(feedStructModel, c0z0s);
                    }
                } else {
                    view = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCardAttach ");
                if (view != null) {
                    iHashCode = view.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                StringBuilderCache.release(sb);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(boolean r8) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager.LJIIZILJ(boolean):void");
    }

    public final SearchCardUiInfo LIZIZ(SearchCardUiInfo searchCardUiInfo, SearchCardUiInfo searchCardUiInfo2) {
        Intrinsics.checkNotNullParameter(searchCardUiInfo, "<this>");
        if (searchCardUiInfo2 == null) {
            return searchCardUiInfo;
        }
        searchCardUiInfo.setInBackGround(searchCardUiInfo2.isInBackGround());
        searchCardUiInfo.setInRectangleBackground(searchCardUiInfo2.isInRectangleBackground());
        searchCardUiInfo.setMarginStart(searchCardUiInfo2.getMarginStart());
        searchCardUiInfo.setMarginEnd(searchCardUiInfo2.getMarginEnd());
        return searchCardUiInfo;
    }

    public final void LJIIJ(String scene, Function1<? super InterfaceC1215020hc9, Unit> listenerCallback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listenerCallback, "listenerCallback");
        ArrayList<InterfaceC1215020hc9> arrayList = this.d.get(this.a);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                listenerCallback.invoke(it.next());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0hbr] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0hX5] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0hbq] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0hc0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0hX7] */
    public FoldCardManager(String searchId, C1214890hbw c1214890hbw) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.a = searchId;
        this.b = c1214890hbw;
        this.d = new HashMap<>();
        this.e = new HashMap<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = -1;
        this.k = new HashMap<>();
        this.l = (int) C938603ev.LIZ(36);
        this.f9532m = (int) C938603ev.LIZ(32);
        this.n = -1;
        this.o = -1;
        this.q = new FoldableData();
        this.M = new InterfaceC1215070hcE() { // from class: X.0hbr
            @Override // X.InterfaceC1215070hcE
            public final Integer LIZIZ(int i) {
                return null;
            }

            @Override // X.InterfaceC1215070hcE
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1215070hcE
            public final void LIZ() {
                View view = this.LIZ.C;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // X.InterfaceC1215070hcE
            public final void LJFF() {
                View view = this.LIZ.D;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // X.InterfaceC1215070hcE
            public final void LJ(int i) {
                FoldCardManager foldCardManager = this.LIZ;
                C1214890hbw c1214890hbw2 = foldCardManager.b;
                if (c1214890hbw2 != null && (!c1214890hbw2.LIZIZ || !c1214890hbw2.LJFF)) {
                    View view = foldCardManager.D;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (foldCardManager.y && foldCardManager.f9533t) {
                    View view2 = foldCardManager.D;
                    if (view2 != null) {
                        view2.setTranslationY(i);
                    }
                    FoldCardManager foldCardManager2 = this.LIZ;
                    if (foldCardManager2.y) {
                        View view3 = foldCardManager2.D;
                        if (view3 != null) {
                            view3.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    View view4 = foldCardManager2.D;
                    if (view4 == null) {
                        return;
                    }
                    view4.setVisibility(4);
                }
            }

            @Override // X.InterfaceC1215070hcE
            public final void LIZLLL(int i, int i2) {
                boolean z;
                View view;
                View view2;
                ViewGroup.LayoutParams layoutParams;
                View view3;
                View view4;
                FoldCardManager foldCardManager = this.LIZ;
                C1214890hbw c1214890hbw2 = foldCardManager.b;
                int measuredHeight = 0;
                if (c1214890hbw2 != null && !c1214890hbw2.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && foldCardManager.f9533t) {
                    if (foldCardManager.y) {
                        Integer numValueOf = null;
                        if (foldCardManager.v) {
                            View view5 = foldCardManager.E;
                            if (view5 != null) {
                                view5.setVisibility(4);
                            }
                            LottieAnimationView lottieAnimationView = this.LIZ.F;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.setVisibility(8);
                            }
                            FoldCardManager foldCardManager2 = this.LIZ;
                            C1214890hbw c1214890hbw3 = foldCardManager2.b;
                            if (c1214890hbw3 != null && !c1214890hbw3.LJ && (view4 = foldCardManager2.C) != null) {
                                view4.setVisibility(0);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onExpandBottomChanged1 ");
                            LottieAnimationView lottieAnimationView2 = this.LIZ.F;
                            if (lottieAnimationView2 != null) {
                                numValueOf = Integer.valueOf(lottieAnimationView2.getVisibility());
                            }
                            sb.append(numValueOf);
                            StringBuilderCache.release(sb);
                        } else if (!foldCardManager.u) {
                            View view6 = foldCardManager.E;
                            if (view6 != null) {
                                view6.setVisibility(4);
                            }
                            LottieAnimationView lottieAnimationView3 = this.LIZ.F;
                            if (lottieAnimationView3 != null) {
                                lottieAnimationView3.setVisibility(8);
                            }
                            FoldCardManager foldCardManager3 = this.LIZ;
                            C1214890hbw c1214890hbw4 = foldCardManager3.b;
                            if (c1214890hbw4 != null && !c1214890hbw4.LJ && (view2 = foldCardManager3.C) != null) {
                                view2.setVisibility(8);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onExpandBottomChanged2 ");
                            LottieAnimationView lottieAnimationView4 = this.LIZ.F;
                            if (lottieAnimationView4 != null) {
                                numValueOf = Integer.valueOf(lottieAnimationView4.getVisibility());
                            }
                            sb2.append(numValueOf);
                            StringBuilderCache.release(sb2);
                        } else {
                            View view7 = foldCardManager.E;
                            if (view7 != null) {
                                view7.setVisibility(0);
                            }
                            FoldCardManager foldCardManager4 = this.LIZ;
                            C1214890hbw c1214890hbw5 = foldCardManager4.b;
                            if (c1214890hbw5 != null && !c1214890hbw5.LJ && (view = foldCardManager4.C) != null) {
                                view.setVisibility(0);
                            }
                            FoldCardManager foldCardManager5 = this.LIZ;
                            if (!foldCardManager5.K) {
                                foldCardManager5.K = true;
                                Integer numValueOf2 = Integer.valueOf(i);
                                FoldCardManager foldCardManager6 = this.LIZ;
                                C886450YjI.LIZIZ("add_all", numValueOf2, foldCardManager6.c, foldCardManager6.r);
                            }
                            FoldCardManager foldCardManager7 = this.LIZ;
                            AiStreamExternalState aiStreamExternalState = foldCardManager7.R;
                            if (aiStreamExternalState != AiStreamExternalState.LOADING && aiStreamExternalState != AiStreamExternalState.STREAMING) {
                                foldCardManager7.LJI();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("updateExpandButtonAnim2 ");
                                LottieAnimationView lottieAnimationView5 = foldCardManager7.F;
                                if (lottieAnimationView5 != null) {
                                    numValueOf = Integer.valueOf(lottieAnimationView5.getVisibility());
                                }
                                sb3.append(numValueOf);
                                StringBuilderCache.release(sb3);
                            } else {
                                if (foldCardManager7.u) {
                                    foldCardManager7.LJIILIIL();
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("updateExpandButtonAnim1 ");
                                LottieAnimationView lottieAnimationView6 = foldCardManager7.F;
                                if (lottieAnimationView6 != null) {
                                    numValueOf = Integer.valueOf(lottieAnimationView6.getVisibility());
                                }
                                sb4.append(numValueOf);
                                StringBuilderCache.release(sb4);
                            }
                        }
                        this.LIZ.LJIILL();
                        FoldCardManager foldCardManager8 = this.LIZ;
                        C1214890hbw c1214890hbw6 = foldCardManager8.b;
                        if (c1214890hbw6 != null && c1214890hbw6.LJ && (view3 = foldCardManager8.C) != null) {
                            view3.setVisibility(0);
                        }
                        View view8 = this.LIZ.C;
                        if (view8 != null && (layoutParams = view8.getLayoutParams()) != null && layoutParams.height >= 0) {
                            View view9 = this.LIZ.C;
                            if (view9 != null) {
                                view9.setTranslationY(i2 - r0.f9532m);
                                return;
                            }
                            return;
                        }
                        View view10 = this.LIZ.C;
                        if (view10 != null) {
                            view10.measure(0, 0);
                        }
                        View view11 = this.LIZ.C;
                        if (view11 != null) {
                            measuredHeight = view11.getMeasuredHeight();
                        }
                        View view12 = this.LIZ.C;
                        if (view12 == null) {
                            return;
                        }
                        view12.setTranslationY(i2 - measuredHeight);
                        return;
                    }
                    return;
                }
                View view13 = foldCardManager.C;
                if (view13 != null) {
                    view13.setVisibility(8);
                }
            }
        };
        this.P = new HashMap<>();
        this.S = new InterfaceC1209270hSs() { // from class: X.0hX5
            @Override // X.InterfaceC1209270hSs
            public final void o(C1209030hSU c1209030hSU) {
                AiCopilotState aiCopilotState;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCopilotStateChange state=");
                AiCopilotState aiCopilotState2 = null;
                if (c1209030hSU != null) {
                    aiCopilotState = c1209030hSU.LIZIZ;
                } else {
                    aiCopilotState = null;
                }
                sb.append(aiCopilotState);
                StringBuilderCache.release(sb);
                if (c1209030hSU != null) {
                    aiCopilotState2 = c1209030hSU.LIZIZ;
                }
                if (aiCopilotState2 == AiCopilotState.DEEP_SEARCHING) {
                    this.a.I = true;
                }
            }
        };
        this.T = new RecyclerView.AdapterDataObserver() { // from class: X.0hbq
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                this.LIZ.LJIIZILJ(false);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LJIIZILJ(false);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LJIIZILJ(false);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onItemRangeRemoved(int r14, int r15) {
                /*
                    r13 = this;
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r2 = r13.LIZ
                    boolean r0 = r2.y
                    if (r0 != 0) goto L7
                    return
                L7:
                    X.0hbn r1 = X.C1214800hbn.LIZ
                    com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore r10 = r2.LIZLLL()
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r0 = r13.LIZ
                    java.util.HashMap<java.lang.Integer, X.0hbx> r9 = r0.e
                    java.lang.String r8 = r0.a
                    r1.getClass()
                    java.lang.String r0 = "topOneCardHeightMap"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>()
                    r4 = 0
                    r2 = 0
                    if (r10 == 0) goto L5a
                    com.ss.ugc.android.cachalot.core.model.FeedStructModel r7 = r10.LLZLL(r4)
                    com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r10.s
                    if (r0 == 0) goto L5b
                    java.util.List r0 = r0.getFlatList()
                    if (r0 == 0) goto L5b
                    java.util.Iterator r12 = r0.iterator()
                    r6 = 0
                    r11 = 0
                L38:
                    boolean r0 = r12.hasNext()
                    if (r0 == 0) goto L5c
                    java.lang.Object r3 = r12.next()
                    int r1 = r11 + 1
                    if (r11 >= 0) goto L49
                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                L49:
                    com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
                    X.0hbn r0 = X.C1214800hbn.LIZ
                    r0.getClass()
                    boolean r0 = X.C1214800hbn.LJIIIIZZ(r3, r8)
                    if (r0 == 0) goto L58
                    r6 = r11
                    r7 = r3
                L58:
                    r11 = r1
                    goto L38
                L5a:
                    r7 = r2
                L5b:
                    r6 = 0
                L5c:
                    boolean r0 = X.C1214800hbn.LJIIIIZZ(r7, r8)
                    if (r0 == 0) goto L77
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    r5.put(r0, r7)
                    int r6 = r6 + 1
                    if (r10 == 0) goto L75
                    com.ss.ugc.android.cachalot.core.model.FeedStructModel r7 = r10.LLZLL(r6)
                    goto L5c
                L75:
                    r7 = r2
                    goto L5c
                L77:
                    r0 = 1
                    int r6 = r6 - r0
                    if (r14 <= r6) goto Lb5
                    r3 = 0
                L7c:
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r0 = r13.LIZ
                    r0.LJIIZILJ(r4)
                    if (r3 == 0) goto Lb2
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardRemoveCardBanAnimationExp.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto Lb2
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r0 = r13.LIZ
                    androidx.recyclerview.widget.RecyclerView r0 = r0.p
                    if (r0 == 0) goto Lb3
                    androidx.recyclerview.widget.RecyclerView$ItemAnimator r3 = r0.getItemAnimator()
                L9b:
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r0 = r13.LIZ
                    androidx.recyclerview.widget.RecyclerView r0 = r0.p
                    if (r0 == 0) goto La4
                    r0.setItemAnimator(r2)
                La4:
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager r2 = r13.LIZ
                    androidx.recyclerview.widget.RecyclerView r1 = r2.p
                    if (r1 == 0) goto Lb2
                    X.0hc4 r0 = new X.0hc4
                    r0.<init>()
                    t.TimonTransmit.android_view_View_post(r1, r0)
                Lb2:
                    return
                Lb3:
                    r3 = r2
                    goto L9b
                Lb5:
                    java.util.Set r0 = r9.entrySet()
                    java.util.Iterator r1 = r0.iterator()
                    r3 = 0
                Lbe:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L7c
                    java.lang.Object r0 = r1.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r0 = r0.getValue()
                    X.0hbx r0 = (X.C1214900hbx) r0
                    com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.LIZJ
                    boolean r0 = r5.containsValue(r0)
                    if (r0 != 0) goto Lbe
                    r1.remove()
                    r3 = 1
                    goto Lbe
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1214830hbq.onItemRangeRemoved(int, int):void");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LJIIZILJ(false);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                super.onItemRangeChanged(i, i2, obj);
                this.LIZ.LJIIZILJ(false);
            }
        };
        this.U = new JsEventSubscriber() { // from class: X.0hc0
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String string2 = null;
                if (params != null) {
                    string2 = params.getString("clickType");
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (string = params2.getString("searchId")) != null && Intrinsics.areEqual(string, this.a.a)) {
                    if (Intrinsics.areEqual(string2, "expand")) {
                        this.a.LIZJ();
                    } else {
                        Intrinsics.areEqual(string2, "fold");
                    }
                }
            }
        };
        this.V = new InterfaceC1205250hMO() { // from class: X.0hX7
            @Override // X.InterfaceC1205250hMO
            public final void LIZ(AiStreamExternalState aiStreamExternalState) {
                FoldCardManager foldCardManager = this.LIZ;
                foldCardManager.R = aiStreamExternalState;
                if (aiStreamExternalState != null) {
                    switch (C1205210hMK.LIZ[aiStreamExternalState.ordinal()]) {
                        case 1:
                        case 2:
                            if (foldCardManager.u) {
                                foldCardManager.LJIILIIL();
                                return;
                            }
                            return;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            foldCardManager.LJI();
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
        };
    }

    public final int LJFF(Context context, RecyclerView recyclerView, boolean z) {
        Integer numValueOf;
        C1214800hbn.LIZ.getClass();
        int[] iArr = new int[2];
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
        }
        int i = iArr[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recycleview.height:");
        if (recyclerView != null) {
            numValueOf = Integer.valueOf(recyclerView.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" yPosition:");
        sb.append(i);
        sb.append(" UIUtils.getScreenHeight(moduleContext?.context):");
        sb.append(UIUtils.getScreenHeight(context));
        StringBuilderCache.release(sb);
        int screenHeight = UIUtils.getScreenHeight(context) - i;
        if (z) {
            int i2 = this.L;
            if (i2 > 0) {
                return i2;
            }
            return screenHeight;
        }
        this.L = screenHeight;
        return screenHeight;
    }

    @Override // X.C0Z1J
    public final void LLF(FeedStructModel feedStructModel, View view, Integer num) {
        String string;
        Object data;
        Object data2;
        DynamicCardData dynamicCardData;
        Object data3;
        SearchMixFeed searchMixFeed;
        ViewGroup viewGroup;
        Object tag;
        if ((this.y || (num != null && num.intValue() == 0)) && feedStructModel != null) {
            C1214800hbn c1214800hbn = C1214800hbn.LIZ;
            String str = this.a;
            c1214800hbn.getClass();
            if (C1214800hbn.LJIIIIZZ(feedStructModel, str)) {
                SearchCardUiInfo searchCardUiInfo = null;
                if (view != null && (tag = view.getTag(R.id.xhb)) != null) {
                    string = tag.toString();
                } else {
                    string = null;
                }
                if (StringExtKt.isNotNullOrEmpty(string) && !Intrinsics.areEqual(string, this.a) && (view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    C1214800hbn.LJIIJ(viewGroup);
                }
                if (view != null) {
                    view.setTag(R.id.xhc, "top_one_card");
                    view.setTag(R.id.xhb, this.a);
                }
                if (SearchTopOneCardFirstChildFoldExp.LIZ() && this.k.containsKey(feedStructModel)) {
                    if (view != null) {
                        view.setTag(R.id.xhd, this.k.get(feedStructModel));
                        if (this.i.contains(feedStructModel)) {
                            this.h.add(view);
                        }
                    }
                } else if (view != null) {
                    if (this.i.contains(feedStructModel) && !this.h.contains(view)) {
                        this.h.add(view);
                    }
                }
                if (LJIIIZ(feedStructModel)) {
                    if (view != null) {
                        view.setTag(R.id.xha, "top_one_bottom_empty_card_tag");
                    }
                    this.s = feedStructModel;
                }
                if (this.B != null) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    if (data instanceof SearchMixFeed) {
                        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem2 != null) {
                            data3 = businessDataItem2.getData();
                        } else {
                            data3 = null;
                        }
                        if ((data3 instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data3) != null) {
                            SearchCardUiInfo cardUiInfo = searchMixFeed.getCardUiInfo();
                            if (cardUiInfo != null) {
                                LIZIZ(cardUiInfo, this.B);
                                searchCardUiInfo = cardUiInfo;
                            }
                            searchMixFeed.setUiInfo(searchCardUiInfo);
                            return;
                        }
                        return;
                    }
                    if (!(data instanceof DynamicCardData)) {
                        return;
                    }
                    BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem3 != null) {
                        data2 = businessDataItem3.getData();
                    } else {
                        data2 = null;
                    }
                    if (!(data2 instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) data2) == null) {
                        return;
                    }
                    SearchCardUiInfo uiInfo = dynamicCardData.getUiInfo();
                    if (uiInfo != null) {
                        LIZIZ(uiInfo, this.B);
                        searchCardUiInfo = uiInfo;
                    }
                    dynamicCardData.setUiInfo(searchCardUiInfo);
                }
            }
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    public final int measureChildBefore(int i, View view, int i2, LinearLayoutManager layoutManager) {
        String string;
        Object tag;
        int i3;
        int initHeight;
        Integer reAnswerHeight;
        int i4;
        Object tag2;
        Object tag3;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (this.y) {
            String string2 = null;
            if (view != null && (tag3 = view.getTag(R.id.xhc)) != null) {
                string = tag3.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "top_one_card")) {
                if (view != null) {
                    tag = view.getTag(R.id.xha);
                } else {
                    tag = null;
                }
                if (Intrinsics.areEqual(String.valueOf(tag), "top_one_bottom_empty_card_tag")) {
                    if (view != null && (tag2 = view.getTag(R.id.xhb)) != null) {
                        string2 = tag2.toString();
                    }
                    if (Intrinsics.areEqual(string2, this.a)) {
                        C1214800hbn.LIZ.getClass();
                        Map mapLJ = C1214800hbn.LJ(layoutManager);
                        View.MeasureSpec.getMode(i);
                        View.MeasureSpec.getSize(i);
                        int i5 = 0;
                        if (this.z || (!this.I && this.A)) {
                            i = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                            C1215060hcD c1215060hcD = this.N;
                            if (c1215060hcD != null) {
                                if (this.s != null) {
                                    i3 = this.n - 1;
                                } else {
                                    i3 = this.n;
                                }
                                c1215060hcD.c = i3;
                            }
                        } else {
                            C1214800hbn.LJIIJJI(this.e, mapLJ, LIZLLL(), this.a);
                            FoldableData foldData = this.q;
                            HashMap<Integer, C1214900hbx> topOneCardHeightMap = this.e;
                            String str = this.a;
                            Boolean bool = this.f9530J;
                            Intrinsics.checkNotNullParameter(foldData, "foldData");
                            Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
                            int iLIZJ = C1214800hbn.LIZJ(str, topOneCardHeightMap, false);
                            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                                Integer deepReAnswerHeight = foldData.getDeepReAnswerHeight();
                                if (deepReAnswerHeight != null) {
                                    initHeight = deepReAnswerHeight.intValue();
                                } else {
                                    initHeight = foldData.getInitHeight();
                                }
                            } else if (Intrinsics.areEqual(bool, Boolean.FALSE) && (reAnswerHeight = foldData.getReAnswerHeight()) != null) {
                                initHeight = reAnswerHeight.intValue();
                            } else {
                                initHeight = foldData.getInitHeight();
                            }
                            int i6 = initHeight - iLIZJ;
                            if (i6 >= 0) {
                                i5 = i6;
                            }
                            i = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                            if (i5 == 0) {
                                C1215060hcD c1215060hcD2 = this.N;
                                if (c1215060hcD2 != null) {
                                    if (this.s != null) {
                                        i4 = this.n - 1;
                                    } else {
                                        i4 = this.n;
                                    }
                                    c1215060hcD2.c = i4;
                                    return i;
                                }
                            } else {
                                C1215060hcD c1215060hcD3 = this.N;
                                if (c1215060hcD3 != null) {
                                    c1215060hcD3.c = this.n;
                                    return i;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void measureChildAfter(android.view.View r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager.measureChildAfter(android.view.View, int, int, int):void");
    }
}
