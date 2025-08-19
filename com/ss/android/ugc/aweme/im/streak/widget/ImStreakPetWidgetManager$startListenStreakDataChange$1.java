package com.ss.android.ugc.aweme.im.streak.widget;

import X.C0FF8;
import X.C15NB;
import X.C15NF;
import X.C1754620veT;
import X.C552550Lf0;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$startListenStreakDataChange$1", f = "ImStreakPetWidgetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager$startListenStreakDataChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ImStreakPetWidgetManager$startListenStreakDataChange$1(Continuation<? super ImStreakPetWidgetManager$startListenStreakDataChange$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImStreakPetWidgetManager$startListenStreakDataChange$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            for (Map.Entry<String, C15NF> entry : ImStreakPetWidgetManager.LJ.entrySet()) {
                ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                StreakDataRepository.LJIIJJI(entry.getKey(), entry.getValue());
            }
            List<String> listLIZ = C552550Lf0.LIZ();
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZLLL = listLIZ;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "ImStreakPetWidgetManager";
            List<IMUser> listLJIJ = IMUserRepository.LJIJ(userRequestParam);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJ, 10));
            Iterator<T> it = listLJIJ.iterator();
            while (it.hasNext()) {
                arrayList.add(C1754620veT.LIZJ(((IMUser) it.next()).getUid()));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                C15NF c15nf = new C15NF() { // from class: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$startListenStreakDataChange$1$2$listener$1
                    @Override // X.C15NF
                    public final void LIZ(String conversationId, C15NB data) {
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        Intrinsics.checkNotNullParameter(data, "data");
                        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                        ALambdaS159S1100000_34 aLambdaS159S1100000_34 = new ALambdaS159S1100000_34(conversationId, data, 11);
                        streakDataFinder.getClass();
                        StreakDataFinder.LIZJ(conversationId, aLambdaS159S1100000_34, false);
                    }
                };
                ImStreakPetWidgetManager.LJ.put(str, c15nf);
                StreakDataRepository.LJIIIIZZ(str, c15nf, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
