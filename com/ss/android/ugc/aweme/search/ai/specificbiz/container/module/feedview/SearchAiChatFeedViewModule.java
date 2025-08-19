package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C0Z65;
import X.C0Z6B;
import X.C0Z6S;
import X.C0Z6V;
import X.C0ZF9;
import X.C0ZHL;
import X.C1196770h8i;
import X.C1200500hEj;
import X.C1201890hGy;
import X.C1227850hwq;
import X.C517580KBl;
import X.C857203Gl;
import X.C894550YwM;
import X.C897740Z3p;
import X.C898510Z6o;
import X.C899950ZCc;
import X.C942103fU;
import X.InterfaceC1203810hK4;
import X.InterfaceC1204960hLv;
import X.InterfaceC1297170jke;
import X.InterfaceC884120YfX;
import Y.AObjectS77S0200000_21;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiComputingOptimizeExp;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom.SearchAiChatFeedViewBottom;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.utils.SearchAiFoldAndPadUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchAiChatFeedViewModule extends GeneralCachalotFeedViewModule implements InterfaceC1203810hK4 {
    public final C1196770h8i<C898510Z6o> D;
    public SearchAiChatFeedViewBottom E;
    public C898510Z6o F;
    public final C0Z6B G;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule
    public final String Z0() {
        return "a1128.b91781";
    }

    public SearchAiChatFeedViewModule() {
        this(null);
    }

    @Override // X.InterfaceC1203810hK4
    public final void LJJJJIZL() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJJJIZL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        Transition transition;
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        Object returnTransition = null;
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            returnTransition = fragment.getReturnTransition();
        }
        if ((returnTransition instanceof Transition) && (transition = (Transition) returnTransition) != null) {
            transition.addListener(new TransitionListenerAdapter() { // from class: X.0Z6T
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition2) {
                    Intrinsics.checkNotNullParameter(transition2, "transition");
                    super/*com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule*/.onDetach();
                }
            });
            Intrinsics.checkNotNull(transition);
        } else {
            super.onDetach();
        }
    }

    @Override // X.InterfaceC1203810hK4
    public final void resetData() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.clearData();
        }
        C898510Z6o c898510Z6oLJ = C899950ZCc.LJ(C899950ZCc.LIZ);
        this.F = c898510Z6oLJ;
        FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oLJ).i = true;
        c1();
        C0Z65 c0z652 = this.f;
        if (c0z652 != null) {
            c0z652.t(this.F);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1() {
        /*
            r5 = this;
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiRemoveCommendExperiment.LIZ()
            if (r0 != 0) goto L27
            X.0ZHL r0 = r5.B0()
            r1 = 0
            if (r0 == 0) goto L15
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L15
            X.0hEm r1 = X.C895680YyB.LIZ(r0)
        L15:
            r2 = 0
            if (r1 == 0) goto L70
            X.0hI3 r0 = r1.Yk1()
            if (r0 == 0) goto L70
            X.0hI8 r0 = r0.LIZJ
            if (r0 == 0) goto L70
            int r1 = r0.LIZLLL
            r0 = 2
            if (r1 != r0) goto L70
        L27:
            boolean r0 = X.C942103fU.LIZ
            if (r0 == 0) goto L5e
            r0 = 40
            float r0 = X.C938603ev.LIZ(r0)
            int r2 = (int) r0
        L32:
            boolean r0 = com.ss.ugc.android.cachalot.core.ab.SeparateLayoutHelperFromflatListOptimize.LIZ()
            if (r0 != 0) goto L56
            X.0Z6o r0 = r5.F
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = r0.getStruct()
            if (r4 == 0) goto L56
            kotlin.Pair r3 = new kotlin.Pair
            int r0 = X.C850710XIs.LIZLLL(r2)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "padding_bottom"
            r3.<init>(r0, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r3)
            r4.setLayoutInfo(r0)
        L56:
            X.0Z65 r0 = r5.f
            if (r0 == 0) goto L5d
            r0.T(r2)
        L5d:
            return
        L5e:
            r0 = 12
            float r0 = X.C938603ev.LIZ(r0)
            int r2 = (int) r0
            boolean r0 = X.C0Z97.LIZJ
            if (r0 == 0) goto L32
            r0 = 47
            float r0 = X.C938603ev.LIZ(r0)
            goto L99
        L70:
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto L32
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = X.C517580KBl.LIZ(r0)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar r0 = r0.E
            if (r0 == 0) goto L32
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.LJIIZILJ
            int r2 = r0.getHeight()
            if (r2 > 0) goto L93
            r0 = 82
            float r0 = X.C938603ev.LIZ(r0)
            int r2 = (int) r0
        L93:
            r0 = 100
            float r0 = X.C938603ev.LIZ(r0)
        L99:
            int r0 = (int) r0
            int r2 = r2 + r0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiChatFeedViewModule.c1():void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void LLLLZLLLI(boolean z) {
        super.LLLLZLLLI(false);
    }

    @Override // X.InterfaceC1203810hK4
    public final void LLLIIII(C898510Z6o card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.D.LJIIIIZZ(card);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void U0(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        boolean z = C942103fU.LIZ;
        if (!C942103fU.LIZ) {
            super.U0(moduleContext);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Z6B] */
    public SearchAiChatFeedViewModule(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
        this.D = new C1196770h8i<>();
        this.F = C899950ZCc.LJ(C899950ZCc.LIZ);
        this.G = new InterfaceC1297170jke() { // from class: X.0Z6B
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                int iRoundToInt;
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                float width = windowSizeUpdate.LIZIZ.getWidth();
                Lazy lazy = SearchAiFoldAndPadUtils.LIZ;
                float fLIZ = 1.0f - SearchAiFoldAndPadUtils.LIZ(Float.valueOf(width));
                int i = 0;
                if (fLIZ != 0.0f && (iRoundToInt = MathKt__MathJVMKt.roundToInt((windowSizeUpdate.LIZIZ.LIZJ * fLIZ) / 2.0f)) > 0) {
                    i = iRoundToInt;
                }
                C0Z65 c0z65 = this.LIZ.f;
                if (c0z65 != null) {
                    c0z65.F(Integer.valueOf(i), null, Integer.valueOf(i), null);
                }
            }
        };
    }

    @Override // X.InterfaceC1203810hK4
    public final void LLLLZ(C894550YwM event) {
        CachalotContext cachalotContextLJIJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIJJ = c0z65.LJIJJ()) != null) {
            cachalotContextLJIJJ.LJI(event);
        }
    }

    @Override // X.InterfaceC1203810hK4
    public final void Q(FeedStructModel feedStructModel) {
        C898510Z6o c898510Z6o;
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        if (this.F.getFlatList().isEmpty()) {
            FeedModel feedModel = feedStructModel.getFeedModel();
            if ((feedModel instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) feedModel) != null) {
                LJJIIJ(c898510Z6o);
                return;
            }
            return;
        }
        FeedStructModel feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) this.F.getFlatList());
        if (feedStructModel2 == null) {
            return;
        }
        FlatFeedModelToListHelperKt.LJIIIIZZ(this.F).LIZ(feedStructModel2).LIZJ(feedStructModel);
    }

    @Override // X.InterfaceC1203810hK4
    public final boolean b0(Function1<? super FeedStructModel, Boolean> receiver) {
        final RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (recyclerView = c0z65.getRecyclerView()) != null) {
            final ALambdaS244S0300000_21 aLambdaS244S0300000_21 = new ALambdaS244S0300000_21(this, (SearchAiChatFeedViewModule) receiver, (Function1<? super FeedStructModel, Boolean>) booleanRef, (Ref.BooleanRef) 13);
            new Runnable() { // from class: X.0Z3y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!((Boolean) AiComputingOptimizeExp.LIZ.getValue()).booleanValue() ? recyclerView.isComputingLayout() || recyclerView.getScrollState() != 0 : recyclerView.isComputingLayout()) {
                        TimonTransmit.android_view_View_post(recyclerView, this);
                    } else {
                        aLambdaS244S0300000_21.invoke(recyclerView);
                    }
                }
            }.run();
        }
        return booleanRef.element;
    }

    @Override // X.InterfaceC1203810hK4
    public final void LJLIIIL(int i) {
        Object next;
        Integer type;
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.F.getFlatList()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                BusinessDataItem businessDataItem = ((FeedStructModel) next).getBusinessDataItem();
                if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final FeedStructModel feedStructModel = (FeedStructModel) next;
        if (feedStructModel != null) {
            InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                ((C897740Z3p) interfaceC884120YfXLJJLIIIJJIZ).LLZLI(feedStructModel, 0);
            }
            C1200500hEj.LIZIZ("ChatFeedViewModule", "scrollLastQueryToTop trigger post: scrollChildToTop");
            TimonTransmit.android_view_View_post(LJJIJL(), new Runnable() { // from class: X.0Z52
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C874120YAt c874120YAt;
                    Object obj;
                    Object next2;
                    InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ2;
                    C1200500hEj.LIZIZ("ChatFeedViewModule", "afterLoadLatestData start scrollChildToTop");
                    C0ZHL c0zhlB0 = this.a.B0();
                    if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            obj = null;
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (next2 instanceof InterfaceC891850Ys0) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        if (next2 instanceof InterfaceC891850Ys0) {
                            obj = next2;
                        }
                        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                        if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ2 = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                            interfaceC884120YfXLJJLIIIJJIZ2.LLZLI(feedStructModel, 0);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        FragmentActivity fragmentActivity;
        SearchAiViewModel searchAiViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        RecyclerView recyclerView;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        resetData();
        c1();
        View view = null;
        if (SearchAiFoldAndPadUtils.LIZJ()) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
                view = fragment.getView();
            }
            C1227850hwq c1227850hwq = new C1227850hwq(view);
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C0Z6B c0z6b = this.G;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJ(c1227850hwq, true, c0z6b);
        }
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.f0();
        }
        C0Z65 c0z652 = this.f;
        if (c0z652 != null && (recyclerView = c0z652.getRecyclerView()) != null) {
            recyclerView.setOverScrollMode(0);
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (searchAiViewModelLIZ = C517580KBl.LIZ(fragmentActivity)) != null && (mutableLiveData = searchAiViewModelLIZ.q) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C857203Gl(new ALambdaS905S0100000_21(this, 161)));
        }
        SearchAiChatFeedViewBottom searchAiChatFeedViewBottom = this.E;
        if (searchAiChatFeedViewBottom != null) {
            searchAiChatFeedViewBottom.LJFF(moduleContext.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            java.lang.String r1 = "onCreate"
            java.lang.String r0 = "business"
            boolean r0 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r4, r1, r0)
            super.onCreate(r5)
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r0)
            X.0ZHL r0 = r4.B0()
            r3 = 0
            if (r0 == 0) goto L6b
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L6b
            X.0ZHL r0 = r4.B0()
            if (r0 == 0) goto L6b
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L6b
            X.0hEm r0 = X.C895680YyB.LIZ(r0)
            if (r0 == 0) goto L6b
            X.0hI3 r1 = r0.Yk1()
            if (r1 == 0) goto L6c
            X.0hI8 r0 = r1.LIZJ
            if (r0 == 0) goto L6c
            boolean r2 = r0.LJ
        L35:
            X.0hI8 r0 = r1.LIZJ
            if (r0 == 0) goto L3b
            java.lang.String r3 = r0.LJFF
        L3b:
            X.0Z65 r0 = r4.f
            if (r0 == 0) goto L4a
            com.ss.ugc.android.cachalot.core.CachalotContext r1 = r0.LJIJJ()
            if (r1 == 0) goto L4a
            java.lang.String r0 = "transition_name"
            r1.LIZJ(r0, r3)
        L4a:
            if (r2 == 0) goto L6a
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L6a
            X.0Z65 r0 = r4.f
            if (r0 == 0) goto L6a
            androidx.recyclerview.widget.RecyclerView r2 = r0.getRecyclerView()
            if (r2 == 0) goto L6a
            android.view.ViewTreeObserver r1 = r2.getViewTreeObserver()
            if (r1 == 0) goto L6a
            X.0Z6R r0 = new X.0Z6R
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(r1, r0)
        L6a:
            return
        L6b:
            r1 = r3
        L6c:
            r2 = 0
            if (r1 == 0) goto L3b
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiChatFeedViewModule.onCreate(android.os.Bundle):void");
    }

    @Override // X.InterfaceC1203810hK4
    public final void r(int i) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C0Z65 c0z65;
        FeedModel data;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        for (FeedStructModel feedStructModel : this.F.getFlatList()) {
            RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
            if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == i && (c0z65 = this.f) != null && (data = c0z65.getData()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(data)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.LJIILL(feedStructModel);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        C1201890hGy c1201890hGyLIZ;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (!C942103fU.LIZ && (c1201890hGyLIZ = C0Z6S.LIZ(moduleContext.LIZJ)) != null) {
            c1201890hGyLIZ.b = BtmSDK.INSTANCE.getPageId(PageFinder.via(moduleContext.LIZIZ));
        }
        f(C0Z6V.class, new ALambdaS852S0100000_21(this, 856));
        this.E = new SearchAiChatFeedViewBottom(this.f, new ALambdaS852S0100000_21(moduleContext, 857), new SearchAiChatFeedViewModule$onAttach$3(this));
    }

    @Override // X.InterfaceC1203810hK4
    public final void LJJIJLIJ(boolean z) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        int bindPosition;
        LinearLayoutManager linearLayoutManager;
        int height;
        List<CachalotCard<?>> listLLZZZZ;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (recyclerView = c0z65.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            int itemCount = adapter.getItemCount();
            int height2 = recyclerView.getHeight();
            C0Z65 c0z652 = this.f;
            int bindPosition2 = -1;
            if (c0z652 != null && (listLLZZZZ = c0z652.LLZZZZ()) != null) {
                Iterator<T> it = listLLZZZZ.iterator();
                bindPosition = -1;
                while (it.hasNext()) {
                    CachalotCard cachalotCard = (CachalotCard) it.next();
                    if (cachalotCard.getView().getBottom() <= height2) {
                        bindPosition2 = cachalotCard.getBindPosition();
                    }
                    bindPosition = cachalotCard.getBindPosition();
                }
            } else {
                bindPosition = -1;
            }
            int i = itemCount - 1;
            if (bindPosition2 == i) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iMax = 0;
                if (bindPosition == i) {
                    View childAt = linearLayoutManager.getChildAt(linearLayoutManager.getChildCount() - 1);
                    if (childAt != null) {
                        height = childAt.getHeight();
                    } else {
                        height = 0;
                    }
                    iMax = Math.max(height - recyclerView.getHeight(), 0);
                }
                c1();
                recyclerView.stopScroll();
                if (z) {
                    InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = LJJLIIIJJIZ();
                    if (interfaceC884120YfXLJJLIIIJJIZ != null) {
                        interfaceC884120YfXLJJLIIIJJIZ.LIZ(bindPosition, -iMax);
                        return;
                    }
                    return;
                }
                linearLayoutManager.scrollToPositionWithOffset(i, -iMax);
            }
        }
    }

    @Override // X.InterfaceC1203810hK4
    public final boolean LLLZZ(FeedStructModel feedStructModel) {
        Object data;
        Object data2;
        Object data3;
        String searchId;
        Object data4;
        String searchId2;
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        for (FeedStructModel feedStructModel2 : this.F.getFlatList()) {
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if (data instanceof InterfaceC1204960hLv) {
                BusinessDataItem businessDataItem2 = feedStructModel2.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data2 = businessDataItem2.getData();
                } else {
                    data2 = null;
                }
                if (data2 instanceof InterfaceC1204960hLv) {
                    BusinessDataItem businessDataItem3 = feedStructModel2.getBusinessDataItem();
                    if (businessDataItem3 != null) {
                        data3 = businessDataItem3.getData();
                    } else {
                        data3 = null;
                    }
                    Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.ai.IAISearchData");
                    AiConversationSearchInfo conversationInfo = ((InterfaceC1204960hLv) data3).getConversationInfo();
                    if (conversationInfo != null) {
                        searchId = conversationInfo.getSearchId();
                    } else {
                        searchId = null;
                    }
                    BusinessDataItem businessDataItem4 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem4 != null) {
                        data4 = businessDataItem4.getData();
                    } else {
                        data4 = null;
                    }
                    Intrinsics.checkNotNull(data4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.ai.IAISearchData");
                    AiConversationSearchInfo conversationInfo2 = ((InterfaceC1204960hLv) data4).getConversationInfo();
                    if (conversationInfo2 != null) {
                        searchId2 = conversationInfo2.getSearchId();
                    } else {
                        searchId2 = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(searchId) && StringsKt__StringsJVMKt.equals$default(searchId, searchId2, false, 2, null)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return this.F.getFlatList().contains(feedStructModel);
    }

    @Override // X.InterfaceC1203810hK4
    public final void LJJIJIIJI(FeedStructModel node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJIJIIJI(node, i);
        }
    }

    @Override // X.InterfaceC1203810hK4
    public final void LJJJJ(FeedStructModel node, C0ZF9 c0zf9) {
        Intrinsics.checkNotNullParameter(node, "node");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJJJ(node, c0zf9);
        }
    }

    @Override // X.InterfaceC1203810hK4
    public final void LJJZZIII(Fragment lifecycleOwner, AObjectS77S0200000_21 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.D.LIZ(lifecycleOwner, observer);
    }

    @Override // X.C0Z6I
    public final void Y0(Context context, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = C942103fU.LIZ;
        if (C942103fU.LIZ) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060004));
        } else {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0617e2));
        }
    }
}
