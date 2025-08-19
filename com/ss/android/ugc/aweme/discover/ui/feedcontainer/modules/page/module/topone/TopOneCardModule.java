package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import X.AbstractC2400731Irk;
import X.C0Z0S;
import X.C0Z1J;
import X.C0Z1L;
import X.C0Z4H;
import X.C0Z73;
import X.C0ZHL;
import X.C1191010gzQ;
import X.C1207650hQG;
import X.C1207660hQH;
import X.C1211890hX6;
import X.C1211910hX8;
import X.C1214790hbm;
import X.C1214820hbp;
import X.C1214850hbs;
import X.C1214870hbu;
import X.C1214890hbw;
import X.C1214900hbx;
import X.C1215010hc8;
import X.C1215060hcD;
import X.C2400741Irl;
import X.C2400751Irm;
import X.C874120YAt;
import X.C898510Z6o;
import X.C938603ev;
import X.InterfaceC1191300gzt;
import X.InterfaceC1200810hFE;
import X.InterfaceC1205250hMO;
import X.InterfaceC1208950hSM;
import X.InterfaceC1209270hSs;
import X.InterfaceC1214990hc6;
import X.InterfaceC1215000hc7;
import X.InterfaceC1215020hc9;
import X.InterfaceC1215070hcE;
import X.InterfaceC887430Yks;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import Y.ACListenerS39S0200000_26;
import Y.ACallableS1S1201000_21;
import Y.AObjectS159S0100000_21;
import Y.AObjectS82S0200000_26;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardFirstChildFoldExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardRemoveCardBanAnimationExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardSecondFoldExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneCardExpandBtnAb;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneExpandRepeatClearDataAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneInitOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.status.TopOneFoldStatusManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.ui.ScrollThroughView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.FoldButtonStyleInfo;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import com.ss.android.ugc.aweme.search.module.stream.AiStreamExternalState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0510000_26;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class TopOneCardModule extends BaseModule implements InterfaceC1208950hSM, InterfaceC1214990hc6, VirtualLayoutManager.ILayoutChildrenChangeListener, C0Z1J {
    public View A;
    public ScrollThroughView B;
    public FrameLayout C;
    public View D;
    public View E;
    public View F;
    public TextView G;
    public LottieAnimationView H;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f9534J;
    public C1215010hc8 K;
    public boolean L;
    public boolean M;
    public int N;
    public C1215060hcD P;
    public InterfaceC1215000hc7 Q;
    public boolean S;
    public AiStreamExternalState T;
    public RecyclerView.ItemAnimator U;
    public final C1214890hbw d;
    public JsonObject e;
    public InterfaceC891850Ys0<C898510Z6o> i;
    public C0Z1L j;
    public RecyclerView p;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f9539t;
    public int u;
    public boolean v;
    public String w;
    public boolean x;
    public boolean y;
    public SearchCardUiInfo z;
    public final HashMap<String, ArrayList<InterfaceC1215020hc9>> f = new HashMap<>();
    public final HashMap<Integer, C1214900hbx> g = new HashMap<>();
    public final HashMap<String, InterfaceC1200810hFE> h = new HashMap<>();
    public int k = -1;
    public final int l = (int) C938603ev.LIZ(36);

    /* renamed from: m, reason: collision with root package name */
    public final int f9538m = (int) C938603ev.LIZ(32);
    public int n = -1;
    public int o = -1;
    public final FoldableData q = new FoldableData();
    public final TopOneFoldStatusManager r = new TopOneFoldStatusManager(this);

    /* renamed from: O, reason: collision with root package name */
    public final C1214820hbp f9535O = new InterfaceC1215070hcE() { // from class: X.0hbp
        @Override // X.InterfaceC1215070hcE
        public final void LIZ() {
            View view = this.LIZ.A;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // X.InterfaceC1215070hcE
        public final boolean LIZJ() {
            return this.LIZ.r.LJFF();
        }

        @Override // X.InterfaceC1215070hcE
        public final void LJFF() {
            View view = this.LIZ.D;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // X.InterfaceC1215070hcE
        public final Integer LIZIZ(int i) {
            C1214900hbx c1214900hbx = this.LIZ.g.get(Integer.valueOf(i));
            if (c1214900hbx != null) {
                return Integer.valueOf(c1214900hbx.LIZ);
            }
            return null;
        }

        @Override // X.InterfaceC1215070hcE
        public final void LJ(int i) {
            TopOneCardModule topOneCardModule = this.LIZ;
            C1214890hbw c1214890hbw = topOneCardModule.d;
            if (c1214890hbw != null && !c1214890hbw.LIZIZ) {
                View view = topOneCardModule.D;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            if (topOneCardModule.v && topOneCardModule.s) {
                View view2 = topOneCardModule.D;
                if (view2 != null) {
                    view2.setTranslationY(i);
                }
                TopOneCardModule topOneCardModule2 = this.LIZ;
                if (topOneCardModule2.v) {
                    View view3 = topOneCardModule2.D;
                    if (view3 != null) {
                        view3.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view4 = topOneCardModule2.D;
                if (view4 == null) {
                    return;
                }
                view4.setVisibility(4);
            }
        }

        @Override // X.InterfaceC1215070hcE
        public final void LIZLLL(int i, int i2) {
            boolean z;
            boolean z2;
            View view;
            ViewGroup.LayoutParams layoutParams;
            String str;
            Integer numValueOf;
            TopOneCardModule topOneCardModule = this.LIZ;
            C1214890hbw c1214890hbw = topOneCardModule.d;
            int measuredHeight = 0;
            if (c1214890hbw != null && !c1214890hbw.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            if (!z && topOneCardModule.s) {
                if (topOneCardModule.v) {
                    AbstractC2400731Irk abstractC2400731Irk = topOneCardModule.r.LJ;
                    if (!(abstractC2400731Irk instanceof C2400741Irl) && !(abstractC2400731Irk instanceof C2400751Irm)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Integer numValueOf2 = null;
                    if (!z2 && topOneCardModule.q.isFold()) {
                        if (!this.LIZ.r.LJFF()) {
                            this.LIZ.W0(4);
                            LottieAnimationView lottieAnimationView = this.LIZ.H;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.setVisibility(8);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onExpandBottomChanged2 ");
                            LottieAnimationView lottieAnimationView2 = this.LIZ.H;
                            if (lottieAnimationView2 != null) {
                                numValueOf2 = Integer.valueOf(lottieAnimationView2.getVisibility());
                            }
                            sb.append(numValueOf2);
                            StringBuilderCache.release(sb);
                        } else {
                            this.LIZ.W0(0);
                            if (!this.LIZ.U0()) {
                                TopOneCardModule topOneCardModule2 = this.LIZ;
                                if (topOneCardModule2.V0() && (topOneCardModule2.r.LJ instanceof C2400771Iro)) {
                                    str = "add_more";
                                } else {
                                    str = "add_all";
                                }
                                int foldHeight = this.LIZ.q.getFoldHeight();
                                C1215060hcD c1215060hcD = this.LIZ.P;
                                if (c1215060hcD != null) {
                                    numValueOf = Integer.valueOf(c1215060hcD.c);
                                } else {
                                    numValueOf = null;
                                }
                                TopOneCardModule topOneCardModule3 = this.LIZ;
                                JsonObject jsonObject = topOneCardModule3.e;
                                C0ZHL c0zhlB0 = topOneCardModule3.B0();
                                HashMap<String, Boolean> map = C886450YjI.LIZ;
                                Boolean bool = map.get(str);
                                Boolean bool2 = Boolean.TRUE;
                                if (!Intrinsics.areEqual(bool, bool2)) {
                                    map.put(str, bool2);
                                    C886450YjI.LIZIZ(str, numValueOf, jsonObject, c0zhlB0);
                                    Task.call(new ACallableS1S1201000_21(EventMapBuilder.newBuilder(), str, c0zhlB0, foldHeight, 0), ThreadPoolHelper.getBackgroundExecutor());
                                }
                            }
                            TopOneCardModule topOneCardModule4 = this.LIZ;
                            AiStreamExternalState aiStreamExternalState = topOneCardModule4.T;
                            if (aiStreamExternalState != AiStreamExternalState.LOADING && aiStreamExternalState != AiStreamExternalState.STREAMING) {
                                topOneCardModule4.Q0();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("updateExpandButtonAnim2 ");
                                LottieAnimationView lottieAnimationView3 = topOneCardModule4.H;
                                if (lottieAnimationView3 != null) {
                                    numValueOf2 = Integer.valueOf(lottieAnimationView3.getVisibility());
                                }
                                sb2.append(numValueOf2);
                                StringBuilderCache.release(sb2);
                            } else {
                                if (topOneCardModule4.r.LJFF()) {
                                    topOneCardModule4.X0();
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("updateExpandButtonAnim1 ");
                                LottieAnimationView lottieAnimationView4 = topOneCardModule4.H;
                                if (lottieAnimationView4 != null) {
                                    numValueOf2 = Integer.valueOf(lottieAnimationView4.getVisibility());
                                }
                                sb3.append(numValueOf2);
                                StringBuilderCache.release(sb3);
                            }
                        }
                    } else {
                        this.LIZ.W0(4);
                        LottieAnimationView lottieAnimationView5 = this.LIZ.H;
                        if (lottieAnimationView5 != null) {
                            lottieAnimationView5.setVisibility(8);
                        }
                        this.LIZ.Z0();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onExpandBottomChanged1 ");
                        LottieAnimationView lottieAnimationView6 = this.LIZ.H;
                        if (lottieAnimationView6 != null) {
                            numValueOf2 = Integer.valueOf(lottieAnimationView6.getVisibility());
                        }
                        sb4.append(numValueOf2);
                        StringBuilderCache.release(sb4);
                    }
                    this.LIZ.Z0();
                    View view2 = this.LIZ.A;
                    if ((view2 == null || view2.getVisibility() != 0) && (view = this.LIZ.A) != null) {
                        view.setVisibility(0);
                    }
                    View view3 = this.LIZ.A;
                    if (view3 != null && (layoutParams = view3.getLayoutParams()) != null && layoutParams.height >= 0) {
                        View view4 = this.LIZ.A;
                        if (view4 != null) {
                            view4.setTranslationY(i2 - r0.f9538m);
                            return;
                        }
                        return;
                    }
                    View view5 = this.LIZ.A;
                    if (view5 != null) {
                        view5.measure(0, 0);
                    }
                    View view6 = this.LIZ.A;
                    if (view6 != null) {
                        measuredHeight = view6.getMeasuredHeight();
                    }
                    View view7 = this.LIZ.A;
                    if (view7 == null) {
                        return;
                    }
                    view7.setTranslationY(i2 - measuredHeight);
                    return;
                }
                return;
            }
            View view8 = topOneCardModule.A;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        }
    };
    public final HashMap<FeedStructModel, ScrollStateObserver> R = new HashMap<>();
    public final C1211890hX6 V = new InterfaceC1209270hSs() { // from class: X.0hX6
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
                this.a.M = true;
            }
        }
    };
    public final C1214850hbs W = new RecyclerView.AdapterDataObserver() { // from class: X.0hbs
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            this.LIZ.c1(false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            this.LIZ.c1(false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            this.LIZ.c1(false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            FeedStructModel feedStructModelLLZLL;
            boolean z;
            RecyclerView.ItemAnimator itemAnimator;
            TopOneCardModule topOneCardModule = this.LIZ;
            if (!topOneCardModule.v) {
                return;
            }
            C1214790hbm c1214790hbm = C1214790hbm.LIZ;
            GeneralFeedContainerCore generalFeedContainerCoreM0 = topOneCardModule.M0();
            HashMap<Integer, C1214900hbx> topOneCardHeightMap = this.LIZ.g;
            c1214790hbm.getClass();
            Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
            HashMap map = new HashMap();
            if (generalFeedContainerCoreM0 != null) {
                feedStructModelLLZLL = generalFeedContainerCoreM0.LLZLL(0);
            } else {
                feedStructModelLLZLL = null;
            }
            int i3 = 0;
            while (C1214790hbm.LJIIJ(feedStructModelLLZLL)) {
                Integer numValueOf = Integer.valueOf(i3);
                Intrinsics.checkNotNull(feedStructModelLLZLL);
                map.put(numValueOf, feedStructModelLLZLL);
                i3++;
                if (generalFeedContainerCoreM0 != null) {
                    feedStructModelLLZLL = generalFeedContainerCoreM0.LLZLL(i3);
                } else {
                    feedStructModelLLZLL = null;
                }
            }
            if (i > i3 - 1) {
                z = false;
            } else {
                Iterator<Map.Entry<Integer, C1214900hbx>> it = topOneCardHeightMap.entrySet().iterator();
                z = false;
                while (it.hasNext()) {
                    if (!map.containsValue(it.next().getValue().LIZJ)) {
                        it.remove();
                        z = true;
                    }
                }
            }
            this.LIZ.c1(false);
            if (z && ((Boolean) SearchTopOneCardRemoveCardBanAnimationExp.LIZ.getValue()).booleanValue()) {
                TopOneCardModule topOneCardModule2 = this.LIZ;
                RecyclerView recyclerView = topOneCardModule2.p;
                if (recyclerView != null) {
                    itemAnimator = recyclerView.getItemAnimator();
                } else {
                    itemAnimator = null;
                }
                topOneCardModule2.U = itemAnimator;
                RecyclerView recyclerView2 = this.LIZ.p;
                if (recyclerView2 != null) {
                    recyclerView2.setItemAnimator(null);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            this.LIZ.c1(false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            super.onItemRangeChanged(i, i2, obj);
            this.LIZ.c1(false);
        }
    };

    /* renamed from: X, reason: collision with root package name */
    public final C1211910hX8 f9536X = new JsEventSubscriber() { // from class: X.0hX8
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            String string2;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            String strLJIIIIZZ = null;
            if (params != null) {
                string = params.getString("clickType");
            } else {
                string = null;
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null && (string2 = params2.getString("searchId")) != null) {
                C0ZHL c0zhlB0 = this.a.B0();
                if (c0zhlB0 != null) {
                    strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0);
                }
                if (Intrinsics.areEqual(string2, strLJIIIIZZ)) {
                    if (Intrinsics.areEqual(string, "expand")) {
                        this.a.L0(false);
                    } else {
                        Intrinsics.areEqual(string, "fold");
                    }
                }
            }
        }
    };

    /* renamed from: Y, reason: collision with root package name */
    public final C1214870hbu f9537Y = new InterfaceC1205250hMO() { // from class: X.0hbu
        @Override // X.InterfaceC1205250hMO
        public final void LIZ(AiStreamExternalState aiStreamExternalState) {
            TopOneCardModule topOneCardModule = this.LIZ;
            topOneCardModule.T = aiStreamExternalState;
            if (aiStreamExternalState != null) {
                switch (C1205220hML.LIZ[aiStreamExternalState.ordinal()]) {
                    case 1:
                    case 2:
                        if (topOneCardModule.r.LJFF()) {
                            topOneCardModule.X0();
                            return;
                        }
                        return;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        topOneCardModule.Q0();
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
    };

    @Override // X.C0Z1J
    public final void LLJLLIL(FeedStructModel feedStructModel) {
    }

    @Override // X.C0Z1J
    public final void LLLLZI(FeedStructModel feedStructModel) {
    }

    @Override // X.InterfaceC1208950hSM
    public final boolean LLLLLLZ() {
        return this.r.LJFF();
    }

    public final View N0() {
        GeneralFeedContainerCore generalFeedContainerCoreM0 = M0();
        if (generalFeedContainerCoreM0 != null) {
            return generalFeedContainerCoreM0.findViewByPosition(this.n);
        }
        return null;
    }

    public final void J0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.A;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.height != -2) {
            marginLayoutParams.height = -2;
            View view2 = this.A;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
        }
    }

    @Override // X.InterfaceC1214990hc6
    public final void LLJL() {
        FoldableData foldableData = this.q;
        foldableData.setFoldHeight(foldableData.getExpandHeight());
        RecyclerView recyclerView = this.p;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0hc2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TopOneCardModule topOneCardModule = this.a;
                    TextView textView = topOneCardModule.G;
                    if (textView != null) {
                        textView.setText(topOneCardModule.q.getFoldButtonText());
                    }
                }
            });
        }
        a1(true);
    }

    public final GeneralFeedContainerCore M0() {
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.i;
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

    public final void b1() {
        final RecyclerView.ItemAnimator itemAnimator = this.U;
        if (itemAnimator != null) {
            this.U = null;
            RecyclerView recyclerView = this.p;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0hc5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView2 = this.a.p;
                        if (recyclerView2 != null) {
                            recyclerView2.setItemAnimator(itemAnimator);
                        }
                    }
                });
            }
        }
    }

    public final void I0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.A;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && marginLayoutParams.height == -2) {
            marginLayoutParams.height = this.f9538m;
            View view2 = this.A;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final boolean LLLLJ() {
        View view;
        Rect rect = new Rect();
        if (U0()) {
            view = this.C;
        } else {
            view = this.E;
        }
        if (view != null && view.isShown() && view.getGlobalVisibleRect(rect) && rect.height() > 0 && rect.width() > 0) {
            return true;
        }
        return false;
    }

    public final void Q0() {
        LottieAnimationView lottieAnimationView;
        Integer numValueOf;
        LottieAnimationView lottieAnimationView2 = this.H;
        if ((lottieAnimationView2 == null || lottieAnimationView2.getVisibility() != 8) && (lottieAnimationView = this.H) != null) {
            lottieAnimationView.setVisibility(8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamStateChange finish ");
        LottieAnimationView lottieAnimationView3 = this.H;
        if (lottieAnimationView3 != null) {
            numValueOf = Integer.valueOf(lottieAnimationView3.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    public final boolean U0() {
        String styleId;
        FoldButtonStyleInfo foldButtonStyleInfo = this.q.getFoldButtonStyleInfo();
        if (foldButtonStyleInfo == null || (styleId = foldButtonStyleInfo.getStyleId()) == null) {
            styleId = null;
        }
        if (this.C != null && !TextUtils.isEmpty(styleId) && this.h.containsKey(styleId)) {
            return true;
        }
        return false;
    }

    public final boolean V0() {
        if (this.q.isFold() && this.q.getExpandCount() > 1 && ((Boolean) SearchTopOneCardSecondFoldExp.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void Z0() {
        AbstractC2400731Irk abstractC2400731Irk = this.r.LJ;
        if (!(abstractC2400731Irk instanceof C2400741Irl) && !(abstractC2400731Irk instanceof C2400751Irm) && this.q.isFold()) {
            if (this.x && !this.r.LJFF()) {
                I0();
                return;
            } else {
                J0();
                return;
            }
        }
        I0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C0Z73 c0z73LJJII;
        super.onDetach();
        C0Z1L c0z1l = this.j;
        if (c0z1l != null) {
            c0z1l.LIZ(this);
        }
        GeneralFeedContainerCore generalFeedContainerCoreM0 = M0();
        if (generalFeedContainerCoreM0 != null && (c0z73LJJII = generalFeedContainerCoreM0.LJJII()) != null) {
            c0z73LJJII.unregisterAdapterDataObserver(this.W);
        }
        EventCenter.unregisterJsEventSubscriber("clickDeepThinkCard", this.f9536X);
    }

    public final void resetData() {
        this.g.clear();
        this.r.LJ(0);
        Lazy lazy = TopOneExpandRepeatClearDataAB.LIZ;
        if (((Boolean) TopOneExpandRepeatClearDataAB.LIZ.getValue()).booleanValue()) {
            this.r.LJI();
        }
        this.u = 0;
        this.k = -1;
        this.f9539t = 0;
        this.x = false;
        this.y = false;
        this.R.clear();
        this.L = false;
        b1();
    }

    public final void X0() {
        LottieAnimationView lottieAnimationView;
        Integer numValueOf;
        LottieAnimationView lottieAnimationView2 = this.H;
        if (lottieAnimationView2 != null && lottieAnimationView2.getVisibility() == 8) {
            LottieAnimationView lottieAnimationView3 = this.H;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView4 = this.H;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setProgress(0.0f);
            }
            LottieAnimationView lottieAnimationView5 = this.H;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.playAnimation();
            }
        }
        LottieAnimationView lottieAnimationView6 = this.H;
        if ((lottieAnimationView6 == null || lottieAnimationView6.getVisibility() != 0) && (lottieAnimationView = this.H) != null) {
            lottieAnimationView.setVisibility(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamStateChange loading ");
        LottieAnimationView lottieAnimationView7 = this.H;
        if (lottieAnimationView7 != null) {
            numValueOf = Integer.valueOf(lottieAnimationView7.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    public final void d1() {
        FeedModel feedModel;
        List<FeedStructModel> flatList;
        GeneralFeedContainerCore generalFeedContainerCoreM0;
        Integer numLLZZJLIL;
        GeneralFeedContainerCore generalFeedContainerCoreM02 = M0();
        FeedStructModel feedStructModel = null;
        if (generalFeedContainerCoreM02 != null && (feedModel = generalFeedContainerCoreM02.s) != null && (flatList = feedModel.getFlatList()) != null) {
            for (FeedStructModel feedStructModel2 : flatList) {
                C1214790hbm.LIZ.getClass();
                if (C1214790hbm.LJIIJ(feedStructModel2)) {
                    feedStructModel = feedStructModel2;
                }
            }
            if (feedStructModel != null && (generalFeedContainerCoreM0 = M0()) != null && (numLLZZJLIL = generalFeedContainerCoreM0.LLZZJLIL(feedStructModel)) != null) {
                int iIntValue = numLLZZJLIL.intValue();
                this.n = iIntValue;
                Y0(iIntValue);
                C1215060hcD c1215060hcD = this.P;
                if (c1215060hcD != null) {
                    c1215060hcD.c = this.n;
                }
            }
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJJIJIL(boolean z) {
        L0(z);
    }

    @Override // X.InterfaceC1208950hSM
    public final JsonObject LLJJI(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        return this.e;
    }

    @Override // X.InterfaceC1208950hSM
    public final void C(InterfaceC1200810hFE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.remove("ai_search");
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJJLL(C1207650hQG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.put("ai_search", listener);
    }

    public final void Y0(int i) {
        FeedStructModel feedStructModelLLZLL;
        int i2 = i + 1;
        this.o = i2;
        GeneralFeedContainerCore generalFeedContainerCoreM0 = M0();
        if (generalFeedContainerCoreM0 != null && (feedStructModelLLZLL = generalFeedContainerCoreM0.LLZLL(i2)) != null) {
            C1214790hbm.LIZ.getClass();
            if (C1214790hbm.LJIIIIZZ(feedStructModelLLZLL)) {
                this.o = i + 2;
            }
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    public final boolean isShouldInterceptHeightSpec(View view) {
        String string;
        Object tag;
        if (view != null && (tag = view.getTag(R.id.xhc)) != null) {
            string = tag.toString();
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, "top_one_card");
    }

    public final void L0(boolean z) {
        int i;
        if (!z && V0()) {
            i = 3;
        } else {
            i = 2;
        }
        this.r.LJ(i);
        d1();
        InterfaceC1215000hc7 interfaceC1215000hc7 = this.Q;
        if (interfaceC1215000hc7 != null) {
            interfaceC1215000hc7.LJJIZ();
        }
        b1();
        if (i == 2) {
            ScrollThroughView scrollThroughView = this.B;
            if (scrollThroughView != null) {
                scrollThroughView.setVisibility(8);
            }
            FrameLayout frameLayout = this.C;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public final void R0(C0ZHL c0zhl) throws Throwable {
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

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0hbp] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0hX6] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0hbs] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0hX8] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0hbu] */
    public TopOneCardModule(C1214890hbw c1214890hbw) {
        this.d = c1214890hbw;
    }

    @Override // X.C0Z1J
    public final void LLJIJIL(FeedStructModel feedStructModel) {
        C874120YAt c874120YAt;
        Object next;
        a0 scrollStateManager;
        ViewGroup.LayoutParams layoutParams = null;
        if (feedStructModel != null) {
            C1214790hbm.LIZ.getClass();
            if (C1214790hbm.LJIIJ(feedStructModel)) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
                        scrollStateManager.LJIJJ(this.R.get(feedStructModel));
                    }
                }
                this.R.remove(feedStructModel);
            }
        }
        if (Intrinsics.areEqual(this.r.LJFF, feedStructModel)) {
            View viewN0 = N0();
            if (viewN0 != null && (layoutParams = viewN0.getLayoutParams()) != null) {
                layoutParams.height = 0;
            }
            View viewN02 = N0();
            if (viewN02 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewN02, layoutParams);
            }
            this.y = true;
            b1();
        }
    }

    public final void T0(C0ZHL c0zhl) {
        Object obj;
        Object next;
        Object next2;
        Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(c0zhl.LIZIZ, new AObjectS82S0200000_26(c0zhl, this, 6));
        }
        Iterator<T> it2 = c0zhl.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        C0Z4H c0z4h2 = (C0Z4H) obj;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(c0zhl.LIZIZ, new AObjectS159S0100000_21(this, 302));
        }
    }

    public final void W0(int i) {
        View view;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        ScrollThroughView scrollThroughView;
        if (!TopOneCardFoldOptStyle.LIZ()) {
            if (i == 0) {
                View view2 = this.F;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                View view3 = this.F;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
        }
        if (TopOneCardFoldOptStyle.LIZ() && (scrollThroughView = this.B) != null) {
            scrollThroughView.setVisibility(i);
        }
        View view4 = this.E;
        if ((view4 == null || view4.getVisibility() != i) && (view = this.E) != null) {
            view.setVisibility(i);
        }
        if (U0()) {
            FrameLayout frameLayout3 = this.C;
            if ((frameLayout3 != null && frameLayout3.getVisibility() == i) || (frameLayout2 = this.C) == null) {
                return;
            }
            frameLayout2.setVisibility(i);
            return;
        }
        FrameLayout frameLayout4 = this.C;
        if ((frameLayout4 != null && frameLayout4.getVisibility() == 8) || (frameLayout = this.C) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final void a1(boolean z) {
        boolean z2;
        boolean z3;
        Ref.IntRef intRef = new Ref.IntRef();
        C1214790hbm c1214790hbm = C1214790hbm.LIZ;
        HashMap<Integer, C1214900hbx> map = this.g;
        c1214790hbm.getClass();
        int iLJ = C1214790hbm.LJ(map);
        intRef.element = iLJ;
        if (iLJ != this.k || z) {
            this.k = iLJ;
            boolean z4 = true;
            if (iLJ < this.q.getFoldHeight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.r.LJFF() && z2) {
                this.r.LJ(4);
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            AbstractC2400731Irk abstractC2400731Irk = this.r.LJ;
            if (!(abstractC2400731Irk instanceof C2400741Irl) && !(abstractC2400731Irk instanceof C2400751Irm)) {
                z3 = false;
            } else {
                z3 = true;
            }
            booleanRef.element = z3;
            if (this.f9539t != -1 || z) {
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                if (!booleanRef.element && !z2) {
                    z4 = false;
                }
                booleanRef2.element = z4;
                Ref.IntRef intRef2 = new Ref.IntRef();
                intRef2.element = this.q.getFoldHeight() - intRef.element;
                B("onInsertCard", new ALambdaS1S0510000_26(booleanRef2, booleanRef, z2, this, intRef, intRef2, 0));
            }
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    public final void onLayoutChildrenChanged(LinearLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (this.v && this.s && !(this.r.LJ instanceof C2400741Irl)) {
            C1214790hbm.LIZ.getClass();
            Map mapLJI = C1214790hbm.LJI(layoutManager);
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int i = this.n;
            if (i != -1 && i < iFindFirstVisibleItemPosition) {
                if (!C1214790hbm.LJIIJJI((View) ((HashMap) mapLJI).get(Integer.valueOf(iFindFirstVisibleItemPosition)))) {
                    return;
                }
            }
            if (!this.q.isFold()) {
                return;
            }
            C1214790hbm.LJIILIIL(this.g, mapLJI, M0());
            a1(false);
        }
    }

    public final void S0(C0ZHL c0zhl) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        LottieAnimationView lottieAnimationView;
        FrameLayout frameLayout;
        View view;
        if (TopOneCardFoldOptStyle.LIZJ()) {
            i = R.layout.__res_0x7f0d31ec;
        } else if (TopOneCardFoldOptStyle.LIZIZ()) {
            i = R.layout.__res_0x7f0d31eb;
        } else {
            i = R.layout.__res_0x7f0d31ea;
        }
        ScrollThroughView scrollThroughView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c0zhl.LIZ), i, null, false);
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cuk);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.A;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.h2f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.A;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hlx);
        } else {
            textView = null;
        }
        this.G = textView;
        View view4 = this.A;
        if (view4 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.aww);
        } else {
            lottieAnimationView = null;
        }
        this.H = lottieAnimationView;
        View view5 = this.A;
        if (view5 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.fh4);
        } else {
            frameLayout = null;
        }
        this.C = frameLayout;
        View view6 = this.A;
        if (view6 != null) {
            scrollThroughView = (ScrollThroughView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ja0);
        }
        this.B = scrollThroughView;
        if (scrollThroughView != null) {
            scrollThroughView.setTargetScrollView(this.p);
        }
        View view7 = this.A;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, new ViewGroup.MarginLayoutParams(-1, -2));
        }
        View view8 = this.A;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        if (((Boolean) TopOneCardExpandBtnAb.LIZ.getValue()).booleanValue()) {
            view = this.B;
        } else {
            view = this.E;
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS39S0200000_26(this, c0zhl, 7));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0015, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(boolean r7) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule.c1(boolean):void");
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
            C1214790hbm.LIZ.getClass();
            if (C1214790hbm.LJIIJ(feedStructModel)) {
                InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.i;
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
                        C0ZHL c0zhlB0 = B0();
                        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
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
                        this.R.put(feedStructModel, c0z0s);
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

    /* JADX WARN: Removed duplicated region for block: B:78:0x00fc  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLZIL(X.C0ZHL r5) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule.LLLLLLLZIL(X.0ZHL):void");
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJLLI(String searchId, InterfaceC1215020hc9 addCardListener) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(addCardListener, "addCardListener");
        ArrayList<InterfaceC1215020hc9> arrayList = this.f.get(searchId);
        if (arrayList != null && arrayList.contains(addCardListener)) {
            arrayList.remove(addCardListener);
        }
    }

    @Override // X.InterfaceC1214990hc6
    public final void B(String scene, Function1<? super InterfaceC1215020hc9, Unit> listenerCallback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listenerCallback, "listenerCallback");
        ArrayList<InterfaceC1215020hc9> arrayList = this.f.get(this.w);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                listenerCallback.invoke(it.next());
            }
        }
    }

    public final SearchCardUiInfo K0(SearchCardUiInfo searchCardUiInfo, SearchCardUiInfo searchCardUiInfo2) {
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

    @Override // X.InterfaceC1208950hSM
    public final void LLILIL(Boolean bool, String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.x = false;
        this.y = false;
        this.M = false;
        Z0();
        d1();
        View view = this.A;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.D;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        W0(0);
        LottieAnimationView lottieAnimationView = this.H;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final void LLILZ(String searchId, InterfaceC1215020hc9 addCardListener) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(addCardListener, "addCardListener");
        ArrayList<InterfaceC1215020hc9> arrayList = this.f.get(searchId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f.put(searchId, arrayList);
        }
        if (!arrayList.contains(addCardListener)) {
            arrayList.add(addCardListener);
        }
    }

    public final void P0(C898510Z6o c898510Z6o, Map<String, Object> map) {
        FeedStructModel struct;
        this.s = true;
        C1214790hbm.LIZ.getClass();
        this.w = C1214790hbm.LIZLLL(c898510Z6o);
        this.v = false;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (c898510Z6o != null && (struct = c898510Z6o.getStruct()) != null) {
            struct.traverseNew(new ALambdaS249S0300000_26(booleanRef, (Ref.BooleanRef) this, (TopOneCardModule) map, (Map<String, Object>) 6));
        }
        resetData();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1191300gzt interfaceC1191300gztLLLLLJLJLL;
        View rootView;
        C1191010gzQ c1191010gzQ;
        InterfaceC1191300gzt interfaceC1191300gztLLLLLJLJLL2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        if (!TopOneInitOpt.LIZ()) {
            this.P = new C1215060hcD(this.A, this.D, this.f9535O);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jmv);
            this.I = viewGroup;
            if (viewGroup != null) {
                viewGroup.addView(this.A);
            }
            ViewGroup viewGroup2 = this.I;
            if (viewGroup2 != null) {
                InterfaceC1215000hc7 interfaceC1215000hc7 = this.Q;
                if (interfaceC1215000hc7 != null && (interfaceC1191300gztLLLLLJLJLL2 = interfaceC1215000hc7.LLLLLJLJLL()) != null) {
                    c1191010gzQ = (C1191010gzQ) interfaceC1191300gztLLLLLJLJLL2;
                    c1191010gzQ.getView();
                } else {
                    c1191010gzQ = null;
                }
                viewGroup2.addView(c1191010gzQ);
            }
            ViewGroup viewGroup3 = this.I;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bvk);
            this.f9534J = viewGroup4;
            if (viewGroup4 != null) {
                viewGroup4.addView(this.D);
            }
            ViewGroup viewGroup5 = this.f9534J;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
            InterfaceC1215000hc7 interfaceC1215000hc72 = this.Q;
            if (interfaceC1215000hc72 != null && (interfaceC1191300gztLLLLLJLJLL = interfaceC1215000hc72.LLLLLJLJLL()) != null && (rootView = ((C1191010gzQ) interfaceC1191300gztLLLLLJLJLL).getRootView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new TopOneCardModule$addLoadingTipsClickListener$1(this));
            }
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJLL(String searchId, FeedStructModel lastCardStruct, boolean z) {
        ICachalotCard iCachalotCardLJJIII;
        CachalotCard cachalotCard;
        ICachalotCard iCachalotCardLJJIII2;
        View view;
        CachalotCard cachalotCard2;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(lastCardStruct, "lastCardStruct");
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.i;
        FeedStructModel model = null;
        if (interfaceC891850Ys0 != null) {
            iCachalotCardLJJIII = interfaceC891850Ys0.LJJIII(lastCardStruct);
        } else {
            iCachalotCardLJJIII = null;
        }
        if (iCachalotCardLJJIII instanceof CachalotCard) {
            cachalotCard = (CachalotCard) iCachalotCardLJJIII;
        } else {
            cachalotCard = null;
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys02 = this.i;
        if (interfaceC891850Ys02 != null) {
            iCachalotCardLJJIII2 = interfaceC891850Ys02.LJJIII(lastCardStruct);
        } else {
            iCachalotCardLJJIII2 = null;
        }
        if ((iCachalotCardLJJIII2 instanceof CachalotCard) && (cachalotCard2 = (CachalotCard) iCachalotCardLJJIII2) != null) {
            view = cachalotCard2.getView();
        } else {
            view = null;
        }
        if (cachalotCard != null) {
            model = cachalotCard.getModel();
        }
        if (Intrinsics.areEqual(model, lastCardStruct) && view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
        this.x = true;
        Z0();
        d1();
        if (this.q.getExpandIfLastCardFold() && z) {
            L0(true);
        }
    }

    public final int O0(Context context, RecyclerView recyclerView, boolean z) {
        Integer numValueOf;
        C1214790hbm.LIZ.getClass();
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
            int i2 = this.N;
            if (i2 > 0) {
                return i2;
            }
            return screenHeight;
        }
        this.N = screenHeight;
        return screenHeight;
    }

    @Override // X.C0Z1J
    public final void LLF(FeedStructModel feedStructModel, View view, Integer num) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object data;
        Object data2;
        DynamicCardData dynamicCardData;
        Object data3;
        SearchMixFeed searchMixFeed;
        if ((this.v || (num != null && num.intValue() == 0)) && feedStructModel != null) {
            C1214790hbm.LIZ.getClass();
            if (C1214790hbm.LJIIJ(feedStructModel)) {
                TopOneFoldStatusManager topOneFoldStatusManager = this.r;
                topOneFoldStatusManager.getClass();
                if (view != null) {
                    view.setTag(R.id.xhc, "top_one_card");
                    if (SearchTopOneCardFirstChildFoldExp.LIZ() && topOneFoldStatusManager.LIZLLL.containsKey(feedStructModel)) {
                        view.setTag(R.id.xhd, topOneFoldStatusManager.LIZLLL.get(feedStructModel));
                    }
                    if (CollectionsKt___CollectionsKt.contains(topOneFoldStatusManager.LIZIZ, feedStructModel) && !CollectionsKt___CollectionsKt.contains(topOneFoldStatusManager.LIZJ, view) && !topOneFoldStatusManager.LIZJ.contains(view)) {
                        topOneFoldStatusManager.LIZJ.add(view);
                    }
                    if (C1214790hbm.LJIIIIZZ(feedStructModel)) {
                        view.setTag(R.id.xha, "top_one_bottom_empty_card_tag");
                        topOneFoldStatusManager.LJFF = feedStructModel;
                    }
                }
                ViewGroup.LayoutParams layoutParams = null;
                if (this.z != null) {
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
                                K0(cardUiInfo, this.z);
                            } else {
                                cardUiInfo = null;
                            }
                            searchMixFeed.setUiInfo(cardUiInfo);
                        }
                    } else if (data instanceof DynamicCardData) {
                        BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem3 != null) {
                            data2 = businessDataItem3.getData();
                        } else {
                            data2 = null;
                        }
                        if ((data2 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data2) != null) {
                            SearchCardUiInfo uiInfo = dynamicCardData.getUiInfo();
                            if (uiInfo != null) {
                                K0(uiInfo, this.z);
                            } else {
                                uiInfo = null;
                            }
                            dynamicCardData.setUiInfo(uiInfo);
                        }
                    }
                }
                C1207660hQH.LIZ.getClass();
                if (C1214790hbm.LJIIIIZZ(feedStructModel) && TopOneCardFoldOptStyle.LIZ()) {
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    }
                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                        marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                    }
                    marginLayoutParams.bottomMargin = (int) C938603ev.LIZ(4);
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    }
                }
            }
        }
    }

    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    public final int measureChildBefore(int i, View view, int i2, LinearLayoutManager layoutManager) {
        String string;
        Object tag;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (this.v) {
            Object tag2 = null;
            if (view != null && (tag = view.getTag(R.id.xhc)) != null) {
                string = tag.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "top_one_card")) {
                if (view != null) {
                    tag2 = view.getTag(R.id.xha);
                }
                if (Intrinsics.areEqual(String.valueOf(tag2), "top_one_bottom_empty_card_tag")) {
                    C1214790hbm.LIZ.getClass();
                    Map mapLJI = C1214790hbm.LJI(layoutManager);
                    View.MeasureSpec.getMode(i);
                    View.MeasureSpec.getSize(i);
                    int i3 = 0;
                    if (this.x || (!this.M && this.y)) {
                        return View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                    }
                    C1214790hbm.LJIILIIL(this.g, mapLJI, M0());
                    FoldableData foldData = this.q;
                    HashMap<Integer, C1214900hbx> topOneCardHeightMap = this.g;
                    Intrinsics.checkNotNullParameter(foldData, "foldData");
                    Intrinsics.checkNotNullParameter(topOneCardHeightMap, "topOneCardHeightMap");
                    int initHeight = foldData.getInitHeight() - C1214790hbm.LJ(topOneCardHeightMap);
                    if (initHeight >= 0) {
                        i3 = initHeight;
                    }
                    return View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                }
                return i;
            }
            return i;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x013f  */
    @Override // com.alibaba.android.vlayout.VirtualLayoutManager.ILayoutChildrenChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void measureChildAfter(android.view.View r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneCardModule.measureChildAfter(android.view.View, int, int, int):void");
    }
}
