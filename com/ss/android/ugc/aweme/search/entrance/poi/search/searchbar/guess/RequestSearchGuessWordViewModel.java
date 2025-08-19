package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess;

import X.C013V;
import X.C1189600gx9;
import Y.AContinuationS307S0200000_21;
import android.os.Handler;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.entrance.poi.experiment.GroupBuySearchBoxWordRenderPriorityExp;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess.PoiSuggestWordsApi;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.utils.ForceDoFrameMessage;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class RequestSearchGuessWordViewModel extends ViewModel {
    public static final /* synthetic */ int a = 0;

    public static void Yk1(C1189600gx9 lifeSearchParams, String str, Function2 consumer, Function1 function1) {
        Intrinsics.checkNotNullParameter(lifeSearchParams, "lifeSearchParams");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (C013V.LIZ) {
            final ALambdaS494S0200000_21 aLambdaS494S0200000_21 = new ALambdaS494S0200000_21(function1, (Function1<? super Exception, Unit>) consumer, (Function2<? super List<Word>, ? super SuggestWordResponse, Unit>) 59);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            if (((Boolean) GroupBuySearchBoxWordRenderPriorityExp.LIZIZ.getValue()).booleanValue()) {
                PoiSuggestWordsApi.LIZ.getClass();
                PoiSuggestWordsApi.Companion.LIZ().getPoiSearchBarSuggestWords(lifeSearchParams.LIZ, lifeSearchParams.LIZIZ, lifeSearchParams.LIZJ, lifeSearchParams.LIZLLL, str).continueWith(new Continuation() { // from class: X.02e0
                    @Override // bolts.Continuation
                    public final Object then(final Task task) {
                        Handler mainThreadHandler = GoldBoosterKtxKt.getMainThreadHandler();
                        final Function1<Task<SuggestWordResponse>, Unit> function12 = aLambdaS494S0200000_21;
                        AsyncStackHandler.postAtFrontOfQueue(mainThreadHandler, new Runnable() { // from class: X.02aT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1<Task<SuggestWordResponse>, Unit> function13 = function12;
                                Task<SuggestWordResponse> task2 = task;
                                Intrinsics.checkNotNull(task2);
                                function13.invoke(task2);
                                ForceDoFrameMessage.LIZ();
                            }
                        });
                        return Unit.INSTANCE;
                    }
                });
                return;
            } else if (((Boolean) GroupBuySearchBoxWordRenderPriorityExp.LIZJ.getValue()).booleanValue()) {
                PoiSuggestWordsApi.LIZ.getClass();
                PoiSuggestWordsApi.Companion.LIZ().getPoiSearchBarSuggestWords(lifeSearchParams.LIZ, lifeSearchParams.LIZIZ, lifeSearchParams.LIZJ, lifeSearchParams.LIZLLL, str).continueWith(new Continuation() { // from class: X.02dn
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        Function1<Task<SuggestWordResponse>, Unit> function12 = aLambdaS494S0200000_21;
                        Intrinsics.checkNotNull(task);
                        function12.invoke(task);
                        ForceDoFrameMessage.LIZ();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            } else {
                PoiSuggestWordsApi.LIZ.getClass();
                PoiSuggestWordsApi.Companion.LIZ().getPoiSearchBarSuggestWords(lifeSearchParams.LIZ, lifeSearchParams.LIZIZ, lifeSearchParams.LIZJ, lifeSearchParams.LIZLLL, str).continueWith(new Continuation() { // from class: X.02dp
                    @Override // bolts.Continuation
                    public final Object then(final Task task) {
                        Ref.ObjectRef<C2028907qO> objectRef2 = objectRef;
                        final Function1<Task<SuggestWordResponse>, Unit> function12 = aLambdaS494S0200000_21;
                        new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess.RequestSearchGuessWordViewModel$doRequestSuggestWord$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                Function1<Task<SuggestWordResponse>, Unit> function13 = function12;
                                Task<SuggestWordResponse> task2 = task;
                                Intrinsics.checkNotNull(task2);
                                function13.invoke(task2);
                                return Unit.INSTANCE;
                            }
                        };
                        objectRef2.element = null;
                        return task.getResult();
                    }
                }).continueWith((Continuation<TContinuationResult, TContinuationResult>) new Continuation() { // from class: X.02do
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        C2028907qO c2028907qO = objectRef.element;
                        if (c2028907qO != null) {
                            c2028907qO.getClass();
                        }
                        Function1<Task<SuggestWordResponse>, Unit> function12 = aLambdaS494S0200000_21;
                        Intrinsics.checkNotNull(task);
                        function12.invoke(task);
                        ForceDoFrameMessage.LIZ();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        PoiSuggestWordsApi.LIZ.getClass();
        PoiSuggestWordsApi.Companion.LIZ().getPoiSearchBarSuggestWords(lifeSearchParams.LIZ, lifeSearchParams.LIZIZ, lifeSearchParams.LIZJ, lifeSearchParams.LIZLLL, str).continueWith(new AContinuationS307S0200000_21(function1, consumer, 2), Task.UI_THREAD_EXECUTOR);
    }
}
