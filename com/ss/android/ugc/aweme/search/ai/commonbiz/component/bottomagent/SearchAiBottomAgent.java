package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent;

import X.C05RP;
import X.C099T;
import X.C099Y;
import X.C1203370hJM;
import X.C1203510hJa;
import X.C1203530hJc;
import X.C1203670hJq;
import X.C1203680hJr;
import X.C1204110hKY;
import X.C938603ev;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputImageModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import defpackage.d2;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes20.dex */
public final class SearchAiBottomAgent {
    public final FragmentActivity LIZ;
    public final RecyclerView LIZIZ;
    public final Keva LIZJ;
    public final Gson LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Set<? extends ActionStrategy> LJII;
    public final Lazy LJIIIIZZ;
    public final MediatorLiveData<Boolean> LJIIIZ;

    public final C1203530hJc LIZ() {
        return (C1203530hJc) this.LJIIIIZZ.getValue();
    }

    public final SearchAiViewModel LIZIZ() {
        return (SearchAiViewModel) this.LJ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent.LIZLLL():void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$2", f = "SearchAiBottomAgent.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchAiBottomAgent.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiBottomAgent searchAiBottomAgent = SearchAiBottomAgent.this;
                this.label = 1;
                if (searchAiBottomAgent.LIZJ(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$1
            if (r0 == 0) goto Lb0
            r5 = r8
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$1 r5 = (com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb0
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r6 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L79
            if (r0 != r2) goto Lb7
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent r5 = (com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent) r5
            kotlin.ResultKt.throwOnFailure(r6)
        L27:
            g2 r6 = (defpackage.g2) r6
            if (r6 == 0) goto L76
            f2 r0 = r6.LIZ()
            if (r0 == 0) goto L76
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L77
            r0 = 1
        L38:
            java.lang.String r4 = "agent_list_response"
            if (r0 == 0) goto L56
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L56
            X.0hJc r0 = r5.LIZ()
            r0.updateData(r1)
            com.bytedance.keva.Keva r1 = r5.LIZJ
            com.google.gson.Gson r0 = r5.LIZLLL
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r6)
            r1.storeString(r4, r0)
        L56:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handle : save content: "
            r2.append(r0)
            com.bytedance.keva.Keva r1 = r5.LIZJ
            java.lang.String r0 = ""
            java.lang.String r0 = r1.getString(r4, r0)
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "SearchAiBottomAgent"
            X.C1200500hEj.LJ(r0, r1, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L76:
            r1 = r3
        L77:
            r0 = 0
            goto L38
        L79:
            kotlin.ResultKt.throwOnFailure(r6)
            X.0hJc r1 = r7.LIZ()
            kotlin.Lazy r0 = r7.LJI
            java.lang.Object r0 = r0.getValue()
            g2 r0 = (defpackage.g2) r0
            if (r0 == 0) goto Lab
            f2 r0 = r0.LIZ()
            if (r0 == 0) goto Lab
            java.util.List r0 = r0.LIZ()
        L94:
            r1.updateData(r0)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$response$1 r0 = new com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$response$1
            r0.<init>(r3)
            r5.L$0 = r7
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r6 != r4) goto Lad
            return r4
        Lab:
            r0 = r3
            goto L94
        Lad:
            r5 = r7
            goto L27
        Lb0:
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$1 r5 = new com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$1
            r5.<init>(r7, r8)
            goto L12
        Lb7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public SearchAiBottomAgent(final FragmentActivity activity, RecyclerView agentRecyclerView) {
        SearchAiViewModel searchAiViewModelLIZIZ;
        NextLiveData nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        SearchAIInputEditBar searchAIInputEditBar;
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Float> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(agentRecyclerView, "agentRecyclerView");
        this.LIZ = activity;
        this.LIZIZ = agentRecyclerView;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_search_agent", 1);
        Gson gson = GsonHolder.LIZIZ().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        this.LIZLLL = gson;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 464));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 462));
        this.LJFF = lazy;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 463));
        final ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 460);
        final SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
        this.LJII = SetsKt__SetsKt.setOf((Object[]) new ActionStrategy[]{new ActionStrategy(activity, aLambdaS857S0100000_26) { // from class: X.0hJb
            public final Function0<Unit> LIZ;

            @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
            public final ActionStrategy.ActionType getActionType() {
                return ActionStrategy.ActionType.Inspiration;
            }

            @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
            public final void LIZ(d2 agent) {
                Intrinsics.checkNotNullParameter(agent, "agent");
                this.LIZ.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(aLambdaS857S0100000_26, "onClick");
                this.LIZ = aLambdaS857S0100000_26;
            }
        }, new C1203370hJM(activity), new C1203670hJq(new ShootExecutor(activity)), new C1203680hJr(new ShootExecutor(activity)), new C1203510hJa(activity), new ActionStrategy(searchAiViewModelLIZIZ2) { // from class: X.0hJL
            public final SearchAiViewModel LIZ;

            @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
            public final ActionStrategy.ActionType getActionType() {
                return ActionStrategy.ActionType.DeepSeek;
            }

            {
                this.LIZ = searchAiViewModelLIZIZ2;
            }

            @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
            public final void LIZ(d2 agent) {
                AbstractC1203350hJK abstractC1203350hJK;
                SearchAIInputEditBar searchAIInputEditBar2;
                DeepSeekStateManager deepSeekStateManager;
                String aigcModelName;
                UserModelConfig userModelConfig;
                MutableLiveData<Boolean> mutableLiveData6;
                Intrinsics.checkNotNullParameter(agent, "agent");
                SearchAiViewModel searchAiViewModel = this.LIZ;
                if (searchAiViewModel != null && (mutableLiveData6 = searchAiViewModel.k) != null) {
                    mutableLiveData6.setValue(Boolean.TRUE);
                }
                SearchAiViewModel searchAiViewModel2 = this.LIZ;
                if (searchAiViewModel2 != null && (deepSeekStateManager = searchAiViewModel2.F) != null) {
                    UserModelConfig userModelConfig2 = searchAiViewModel2.l;
                    Boolean aigcDeepModelEnable = null;
                    if (userModelConfig2 != null) {
                        aigcModelName = userModelConfig2.getAigcModelName();
                    } else {
                        aigcModelName = null;
                    }
                    SearchAiViewModel searchAiViewModel3 = this.LIZ;
                    if (searchAiViewModel3 != null && (userModelConfig = searchAiViewModel3.l) != null) {
                        aigcDeepModelEnable = userModelConfig.getAigcDeepModelEnable();
                    }
                    DeepSeekStateManager.LJ(deepSeekStateManager, aigcModelName, aigcDeepModelEnable, 4);
                }
                SearchAiViewModel searchAiViewModel4 = this.LIZ;
                if (searchAiViewModel4 != null && (searchAIInputEditBar2 = searchAiViewModel4.E) != null && searchAIInputEditBar2.LJIILL.getVisibility() == 0) {
                    searchAIInputEditBar2.LJIILLIIL();
                }
                SearchAiViewModel searchAiViewModel5 = this.LIZ;
                if (searchAiViewModel5 != null && (abstractC1203350hJK = searchAiViewModel5.c) != null && abstractC1203350hJK.LJII()) {
                    DeepSeekStateManager.LJIILIIL.storeBoolean("click_deep_seek_agent", true);
                }
            }
        }});
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 461));
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.LJIIIZ = mediatorLiveData;
        SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
        if (searchAiViewModelLIZIZ3 != null && (mutableLiveData5 = searchAiViewModelLIZIZ3.k) != null) {
            mediatorLiveData.addSource(mutableLiveData5, new C099Y(new ALambdaS910S0100000_26(this, 236)));
        }
        agentRecyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
        agentRecyclerView.addItemDecoration(new C05RP((int) C938603ev.LIZ(8), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.transparent), false, 12));
        agentRecyclerView.setAdapter(LIZ());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass2(null), 2, null);
        mediatorLiveData.observe(activity, new C099Y(new ALambdaS910S0100000_26(this, 237)));
        C1204110hKY c1204110hKY = (C1204110hKY) lazy.getValue();
        if (c1204110hKY != null && (mutableLiveData4 = c1204110hKY.c) != null) {
            mutableLiveData4.observe(activity, new C099Y(new ALambdaS910S0100000_26(this, 238)));
        }
        SearchAiViewModel searchAiViewModelLIZIZ4 = LIZIZ();
        if (searchAiViewModelLIZIZ4 != null && (searchAIInputEditBar = searchAiViewModelLIZIZ4.E) != null && (searchAIInputImageModuleLJIIIIZZ = searchAIInputEditBar.LJIIIIZZ()) != null && (mutableLiveData3 = searchAIInputImageModuleLJIIIIZZ.LJIIJJI) != null) {
            mediatorLiveData.addSource(mutableLiveData3, new C099Y(new ALambdaS910S0100000_26(this, 239)));
        }
        SearchAiViewModel searchAiViewModelLIZIZ5 = LIZIZ();
        if (searchAiViewModelLIZIZ5 != null && (mutableLiveData2 = searchAiViewModelLIZIZ5.h) != null) {
            mediatorLiveData.addSource(mutableLiveData2, new C099Y(new ALambdaS910S0100000_26(this, ReportExperiment.MASK_REPORT)));
        }
        SearchAiViewModel searchAiViewModelLIZIZ6 = LIZIZ();
        if (searchAiViewModelLIZIZ6 != null && (mutableLiveData = searchAiViewModelLIZIZ6.j) != null) {
            mediatorLiveData.addSource(mutableLiveData, new C099Y(new ALambdaS910S0100000_26(this, 241)));
        }
        C1204110hKY c1204110hKY2 = (C1204110hKY) lazy.getValue();
        if (c1204110hKY2 != null && (nextLiveData2 = c1204110hKY2.d) != null) {
            mediatorLiveData.addSource(nextLiveData2, new C099Y(new ALambdaS910S0100000_26(this, 242)));
        }
        if (C099T.LIZ() && SearchIterationCodeSettings.LIZIZ("ai_actionbar_show_when_deep_think_open") && (searchAiViewModelLIZIZ = LIZIZ()) != null && (nextLiveData = searchAiViewModelLIZIZ.d) != null) {
            mediatorLiveData.addSource(nextLiveData, new C099Y(new ALambdaS910S0100000_26(this, 243)));
        }
    }
}
