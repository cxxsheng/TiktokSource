package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel;

import X.C1225570htA;
import X.C1225580htB;
import X.C1894850zIe;
import X.C1894860zIf;
import X.C2139408Jp;
import Y.ACallableS389S0100000_1;
import Y.AContinuationS31S1300000_26;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SearchLongBarScene;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.constant.SuggestWordStateEnum;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarTimeoutDurationExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public class SearchLongBarViewModel extends ViewModel {
    public long a;
    public Integer e;
    public Aweme h;
    public boolean b = true;
    public final NextLiveData<C1225570htA> c = new NextLiveData<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(346));
    public C1894850zIe f = new C1894850zIe();
    public int g = -1;
    public final ConcurrentHashSet<SearchLongBarScene> i = new ConcurrentHashSet<>();
    public final NextLiveData<C2139408Jp> j = new NextLiveData<>();
    public final NextLiveData<C2139408Jp> k = new NextLiveData<>();
    public final NextLiveData<C1225580htB> l = new NextLiveData<>();

    public final String Yk1() {
        return (String) this.d.getValue();
    }

    public final String Zk1() {
        String str;
        C1225570htA value = this.c.getValue();
        if (value == null || (str = value.LIZJ) == null || !(!StringsKt__StringsKt.isBlank(str)) || Intrinsics.areEqual(str, Yk1())) {
            return null;
        }
        return str;
    }

    public final void cl1(String str) {
        this.b = false;
        bl1(str, new SearchLongBarViewModel$requestSuggestWordCold$1(this), null, null, null);
    }

    public final void el1(final C1894850zIe cts) {
        Intrinsics.checkNotNullParameter(cts, "cts");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchLongBarViewModel_timeOutCheckCold");
        Runnable runnable = new Runnable() { // from class: X.0gxg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (cts.LIZ().LIZ()) {
                    return;
                }
                SearchLongBarViewModel searchLongBarViewModel = this;
                searchLongBarViewModel.gl1(SuggestWordStateEnum.TIMEOUT, cts, null, searchLongBarViewModel.Yk1(), null, null, null, "request timeout");
            }
        };
        Lazy lazy = SearchLongBarTimeoutDurationExperiment.LIZ;
        transmitHandler.postDelayed(runnable, ((Number) SearchLongBarTimeoutDurationExperiment.LIZ.getValue()).longValue());
    }

    public final void al1(int i) {
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("state", i);
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilder.appendParam("search_entrance_style", "long_bar_new");
        eventMapBuilder.appendParam("words_source", "search_bar_outer");
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParamIfNotNull("enter_group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show_state", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel", "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel", "mobSuggestWordStatus", "(I)V", "0");
    }

    public final boolean fl1(SearchLongBarScene searchLongBarScene, boolean z) {
        if (searchLongBarScene == null) {
            return this.i.isEmpty();
        }
        if (z) {
            if (!this.i.contains(searchLongBarScene)) {
                this.i.add(searchLongBarScene);
                return true;
            }
            return false;
        }
        if (this.i.contains(searchLongBarScene)) {
            this.i.remove(searchLongBarScene);
            return true;
        }
        return false;
    }

    public final void dl1(Aweme aweme, Function0<Unit> respSuccessFunc, Function0<Boolean> judgeValidFunc) {
        String aid;
        Intrinsics.checkNotNullParameter(respSuccessFunc, "respSuccessFunc");
        Intrinsics.checkNotNullParameter(judgeValidFunc, "judgeValidFunc");
        if (aweme != null && aweme.isAd()) {
            return;
        }
        this.f.cancel();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "0";
        }
        bl1(aid, new SearchLongBarViewModel$requestSuggestWordHot$1(this), respSuccessFunc, judgeValidFunc, aweme);
    }

    public final void bl1(final String str, final Function1<? super C1894850zIe, Unit> timeOutCheck, final Function0<Unit> function0, final Function0<Boolean> function02, final Aweme aweme) {
        Intrinsics.checkNotNullParameter(timeOutCheck, "timeOutCheck");
        final C1894850zIe c1894850zIe = new C1894850zIe();
        this.f = c1894850zIe;
        Task.callInBackground(new Callable() { // from class: X.0gxf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Task taskLLZZ = SearchServiceDelegate.LIZIZ.LLZZ(aweme, str);
                if (taskLLZZ != null) {
                    taskLLZZ.continueWith(new AContinuationS31S1300000_26(function02, this, function0, str, 1), Task.UI_THREAD_EXECUTOR, c1894850zIe.LIZ());
                }
                this.al1(0);
                timeOutCheck.invoke(c1894850zIe);
                return Unit.INSTANCE;
            }
        }, c1894850zIe.LIZ());
    }

    public final void gl1(final SuggestWordStateEnum state, C1894850zIe c1894850zIe, final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        C1894860zIf c1894860zIfLIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel$updateSuggestWord$realUpdate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int priority;
                SuggestWordStateEnum suggestWordStateEnum;
                int priority2 = state.getPriority();
                C1225570htA value = this.c.getValue();
                if (value != null && (suggestWordStateEnum = value.LIZ) != null) {
                    priority = suggestWordStateEnum.getPriority();
                } else {
                    priority = 0;
                }
                if (priority2 > priority) {
                    this.c.setValue(new C1225570htA(state, str, str2, str3, str4, str5, str6));
                }
                return Unit.INSTANCE;
            }
        };
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            function0.invoke();
            return;
        }
        ACallableS389S0100000_1 aCallableS389S0100000_1 = new ACallableS389S0100000_1(function0, 9);
        Executor executor = Task.UI_THREAD_EXECUTOR;
        if (c1894850zIe != null) {
            c1894860zIfLIZ = c1894850zIe.LIZ();
        } else {
            c1894860zIfLIZ = null;
        }
        Task.call(aCallableS389S0100000_1, executor, c1894860zIfLIZ);
    }
}
