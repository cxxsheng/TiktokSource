package com.ss.android.ugc.aweme.gold.newgold;

import X.C1104540ejx;
import X.C1163120gGR;
import X.C1166480gLr;
import X.C1166530gLw;
import X.C1166560gLz;
import X.C1166630gM6;
import X.C1166650gM8;
import X.C1178580gfN;
import X.C197301121g;
import X.C1IUN;
import X.InterfaceC1163040gGJ;
import Y.AObjectS164S0100000_26;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.goldcoin.GoldTaskCountDownEvent;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchNewGoldTaskViewModel extends ViewModel {
    public static final MutableLiveData<Boolean> w = new MutableLiveData<>(Boolean.FALSE);
    public static Function1<? super JSONObject, Unit> x;
    public Function1<? super JSONObject, Unit> a;
    public boolean b;
    public Integer c;
    public Boolean g;
    public String h;
    public String i;
    public String j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10318m;
    public String n;
    public String o;
    public Disposable q;
    public InterfaceC1163040gGJ r;
    public WeakReference<SearchIntermediateViewModel> u;
    public final AObjectS164S0100000_26 v;
    public final MutableLiveData<Boolean> d = new MutableLiveData<>(Boolean.FALSE);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(372));
    public final List<Runnable> f = new ArrayList();
    public Companion.TaskState p = Companion.TaskState.INITIAL;
    public final AObjectS164S0100000_26 s = new AObjectS164S0100000_26(this, 79);

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10319t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(478));

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class TaskState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ TaskState[] $VALUES;
            public static final TaskState FINISH;
            public static final TaskState INITIAL;
            public static final TaskState RUNNING;
            public static final TaskState RUNNING_WAIT_NEXT;
            public static final TaskState STOP;

            public static EnumEntries<TaskState> getEntries() {
                return $ENTRIES;
            }

            public static TaskState[] values() {
                return (TaskState[]) $VALUES.clone();
            }

            static {
                TaskState taskState = new TaskState("INITIAL", 0);
                INITIAL = taskState;
                TaskState taskState2 = new TaskState("RUNNING", 1);
                RUNNING = taskState2;
                TaskState taskState3 = new TaskState("RUNNING_WAIT_NEXT", 2);
                RUNNING_WAIT_NEXT = taskState3;
                TaskState taskState4 = new TaskState("FINISH", 3);
                FINISH = taskState4;
                TaskState taskState5 = new TaskState("STOP", 4);
                STOP = taskState5;
                TaskState[] taskStateArr = {taskState, taskState2, taskState3, taskState4, taskState5};
                $VALUES = taskStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(taskStateArr);
            }

            public static TaskState valueOf(String str) {
                return (TaskState) Enum.valueOf(TaskState.class, str);
            }

            public TaskState(String str, int i) {
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
        
            if (r0.contains(r1) != false) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam r5) {
            /*
                r4 = 0
                if (r5 == 0) goto L4d
                com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r5.getSearchEnterParam()
            L7:
                boolean r0 = X.C1168140gOX.LJIIJJI(r0)
                r3 = 1
                r2 = 0
                if (r0 != 0) goto L4f
                if (r5 == 0) goto L4b
                com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r5.getSearchEnterParam()
            L15:
                boolean r0 = X.C1168140gOX.LJIILJJIL(r0)
                if (r0 == 0) goto L49
                r1 = 1
            L1c:
                boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.LifeChannelGoldTaskExp.enable()
                if (r0 == 0) goto L48
                if (r1 == 0) goto L48
                com.ss.android.ugc.aweme.settings.SearchLifeEnterFrom r0 = com.ss.android.ugc.aweme.settings.LifeGoldTaskSettings.LIZ
                if (r5 == 0) goto L48
                com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r5.getSearchEnterParam()
                if (r0 == 0) goto L48
                java.lang.String r1 = r0.getEnterSearchFrom()
                if (r1 == 0) goto L48
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.settings.LifeGoldTaskSettings.LIZIZ
                java.lang.Object r0 = r0.getValue()
                com.ss.android.ugc.aweme.settings.SearchLifeEnterFrom r0 = (com.ss.android.ugc.aweme.settings.SearchLifeEnterFrom) r0
                java.util.List r0 = r0.getEnterFromWhiteList()
                if (r0 == 0) goto L48
                boolean r0 = r0.contains(r1)
                if (r0 != 0) goto L4f
            L48:
                return r2
            L49:
                r1 = 0
                goto L1c
            L4b:
                r0 = r4
                goto L15
            L4d:
                r0 = r4
                goto L7
            L4f:
                java.util.List<java.lang.String> r0 = X.C482201nV.LIZ
                if (r0 == 0) goto L60
                if (r5 == 0) goto L59
                java.lang.String r4 = r5.getSearchEnterFromPage()
            L59:
                boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r4)
                if (r0 != 0) goto L60
                return r3
            L60:
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel.Companion.LIZ(com.ss.android.ugc.aweme.search.model.SearchResultParam):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZIZ(X.C1166630gM6 r4, java.lang.String r5, com.ss.android.ugc.aweme.search.model.SearchResultParam r6) {
            /*
                java.lang.String r0 = "task"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.util.List<java.lang.String> r0 = X.C1164440gIZ.LIZ
                java.lang.Integer r0 = r4.LJIIIZ()
                r3 = 1
                r2 = 0
                if (r0 == 0) goto L1f
                java.lang.Integer r0 = r4.LJIIIZ()
                int r1 = r4.LJIIIIZZ()
                if (r0 == 0) goto L30
                int r0 = r0.intValue()
                if (r0 != r1) goto L30
            L1f:
                r1 = 0
            L20:
                r0 = 0
                if (r1 == 0) goto L3e
                if (r6 == 0) goto L29
                com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r6.getSearchEnterParam()
            L29:
                boolean r0 = X.C1168140gOX.LJIIJJI(r0)
                if (r0 != 0) goto L3e
                return r2
            L30:
                java.lang.Integer r0 = r4.LJIIIZ()
                if (r0 == 0) goto L1f
                int r0 = r0.intValue()
                if (r0 != 0) goto L1f
                r1 = 1
                goto L20
            L3e:
                java.lang.Integer r0 = r4.LJIIIZ()
                if (r0 == 0) goto L54
                java.lang.Integer r0 = r4.LJIIIZ()
                int r1 = r4.LJIIIIZZ()
                if (r0 == 0) goto L5b
                int r0 = r0.intValue()
                if (r0 != r1) goto L5b
            L54:
                boolean r0 = X.C1104540ejx.LIZ()
                if (r0 == 0) goto L88
                return r3
            L5b:
                java.lang.Integer r0 = r4.LJIIIZ()
                if (r0 == 0) goto L54
                int r0 = r0.intValue()
                if (r0 != 0) goto L54
                com.ss.android.ugc.aweme.model.SearchGoldFinishLinkInfo r0 = r4.LJFF()
                if (r0 == 0) goto L79
                java.lang.String r0 = r0.getSearchQuery()
                if (r0 == 0) goto L79
                int r0 = r0.length()
                if (r0 != 0) goto L54
            L79:
                if (r6 == 0) goto L93
                java.lang.Boolean r1 = r6.getFirstPassiveSearch()
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L93
                return r2
            L88:
                java.util.ArrayList r0 = r4.LJIIJ()
                if (r0 == 0) goto L92
                boolean r2 = kotlin.collections.CollectionsKt.contains(r0, r5)
            L92:
                return r2
            L93:
                java.util.List<java.lang.String> r0 = X.C1164440gIZ.LIZ
                boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r5)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel.Companion.LIZIZ(X.0gM6, java.lang.String, com.ss.android.ugc.aweme.search.model.SearchResultParam):boolean");
        }
    }

    public final C1163120gGR bl1() {
        return (C1163120gGR) this.e.getValue();
    }

    public final Function1<JSONObject, Unit> al1() {
        if (!C1104540ejx.LIZ() && C1166480gLr.LIZ.LIZIZ() == 1) {
            return x;
        }
        return this.a;
    }

    public final void dl1() {
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((ArrayList) this.f).clear();
    }

    public final void gl1() {
        SearchIntermediateViewModel searchIntermediateViewModel;
        WeakReference<Function0<Unit>> weakReferenceZk1;
        Function0<Unit> function0;
        WeakReference<SearchIntermediateViewModel> weakReference = this.u;
        if (weakReference != null && (searchIntermediateViewModel = weakReference.get()) != null && (weakReferenceZk1 = searchIntermediateViewModel.Zk1()) != null && (function0 = weakReferenceZk1.get()) != null) {
            function0.invoke();
        }
    }

    public SearchNewGoldTaskViewModel() {
        AObjectS164S0100000_26 aObjectS164S0100000_26 = new AObjectS164S0100000_26(this, 78);
        this.v = aObjectS164S0100000_26;
        MutableLiveData<Boolean> mutableLiveData = w;
        mutableLiveData.setValue(Boolean.TRUE);
        mutableLiveData.observeForever(aObjectS164S0100000_26);
    }

    public final void cl1() {
        String str;
        SearchCommonMobParam searchCommonMobParamLIZ;
        if (this.p == Companion.TaskState.RUNNING && !this.l && !this.f10318m) {
            String param = C1IUN.LIZJ.LLLLZI().getGoldTaskTypeParam();
            GoldTaskCountDownEvent goldTaskCountDownEvent = new GoldTaskCountDownEvent();
            String str2 = "0";
            goldTaskCountDownEvent.LJJI("count_down_type", "0");
            Intrinsics.checkNotNullParameter(param, "param");
            goldTaskCountDownEvent.LJJI("task_type", param);
            if (!Intrinsics.areEqual(param, "search_ad")) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            goldTaskCountDownEvent.LJJI("search_ad_coin", str2);
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                str = searchCommonMobParamLIZ.LIZ;
            } else {
                str = null;
            }
            goldTaskCountDownEvent.LJJLL(str);
            goldTaskCountDownEvent.LJJIJIIJI(this.i);
            goldTaskCountDownEvent.LJJJLL(this.j);
            goldTaskCountDownEvent.post();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        cl1();
        this.p = Companion.TaskState.STOP;
        bl1().LIZ();
        InterfaceC1163040gGJ interfaceC1163040gGJ = this.r;
        if (interfaceC1163040gGJ != null) {
            interfaceC1163040gGJ.onCancel();
        }
        bl1().LIZIZ.removeObserver(this.s);
        if (!C1104540ejx.LIZ() && C1166480gLr.LIZ.LIZIZ() == 1) {
            if (x != null) {
                x = null;
            }
        } else {
            this.a = null;
        }
        w.removeObserver(this.v);
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        super.onCleared();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0gM5, android.os.CountDownTimer, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel.el1():void");
    }

    public static void Yk1(SearchIntermediateViewModel intermediateViewModel) {
        WeakReference<Function0<Unit>> weakReferenceZk1;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(intermediateViewModel, "intermediateViewModel");
        if (!C1104540ejx.LIZ() && (weakReferenceZk1 = intermediateViewModel.Zk1()) != null && (function0 = weakReferenceZk1.get()) != null) {
            function0.invoke();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldChangeEvent(C1166560gLz c1166560gLz) {
        if (c1166560gLz == null || !C1104540ejx.LIZ()) {
            return;
        }
        fl1(c1166560gLz.LIZ, null);
        gl1();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldFinishEvent(C1166530gLw c1166530gLw) {
        if (c1166530gLw == null || !C1104540ejx.LIZ()) {
            return;
        }
        fl1(C1166650gM8.d, c1166530gLw.LIZ);
        C197301121g.LIZIZ((List) this.f10319t.getValue(), new ALambdaS910S0100000_26(c1166530gLw, 206));
        gl1();
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0158  */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Zk1(com.ss.android.ugc.aweme.search.model.SearchResultParam r10) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel.Zk1(com.ss.android.ugc.aweme.search.model.SearchResultParam):boolean");
    }

    public final void fl1(C1166630gM6 c1166630gM6, String str) {
        C1166630gM6 c1166630gM62 = c1166630gM6;
        if (!C1166650gM8.f) {
            return;
        }
        if (c1166630gM62 == null) {
            c1166630gM62 = new C1166630gM6(-1, "搜索赚金币", null, "搜索一次并游览15s可得金币", null, null, null, "搜索赚金币", 0, null, 0, null, CameraPositionSearchWaitTime.DEFAULT, 0, 0, 0, 15, 0, false, 10, 40, null);
            c1166630gM62.LJJII(0);
        }
        JSONObject jSONObjectLIZJ = SearchRefactorGoldHelper.LIZJ(null, c1166630gM62, str, 1);
        Function1<JSONObject, Unit> function1Al1 = al1();
        if (function1Al1 != null) {
            function1Al1.invoke(jSONObjectLIZJ);
        }
    }
}
