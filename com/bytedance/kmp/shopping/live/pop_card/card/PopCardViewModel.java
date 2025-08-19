package com.bytedance.kmp.shopping.live.pop_card.card;

import X.AbstractC384930EwK;
import X.C0FG4;
import X.C0FG5;
import X.C0FG6;
import X.C0FG7;
import X.C0FGA;
import X.C0FGB;
import X.C0FGG;
import X.C389030F7a;
import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.common.ScatterManager;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor;
import com.bytedance.kmp.shopping.live.pop_card.opt.PopCardPreloadUtils;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardApi;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonElement;

/* loaded from: classes54.dex */
public final class PopCardViewModel {
    public final CoroutineScope LIZ;
    public final LiveRoomInfo LIZIZ;
    public final MutableStateFlow<C0FG4> LIZJ;
    public final StateFlow<C0FG4> LIZLLL;
    public final MutableSharedFlow<AbstractC384930EwK> LJ;
    public final SharedFlow LJFF;
    public final PopCardRepository LJI;
    public List<C0FGB> LJII;
    public final IntentProcessor LJIIIIZZ;
    public final PopCardPreloadUtils LJIIIZ;
    public final ScatterManager LJIIJ;

    public final void LJ(AbstractC384930EwK effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new PopCardViewModel$send$1(this, effect, null), 3, null);
    }

    public final void LIZ(C0FG7 intent) {
        String str;
        Intrinsics.checkNotNullParameter(intent, "intent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch: ");
        sb.append(Reflection.getOrCreateKotlinClass(intent.getClass()).getSimpleName());
        String str2 = null;
        C389030F7a.LIZ(StringBuilderCache.release(sb), null);
        if (intent instanceof C0FGG) {
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, CoroutineStart.UNDISPATCHED, new PopCardViewModel$handleShowIntent$1(this, ((C0FGG) intent).LIZ, null), 1, null);
            return;
        }
        if (intent instanceof C0FGA) {
            C0FGB c0fgb = ((C0FGA) intent).LIZ;
            C0FGB c0fgb2 = this.LIZJ.getValue().LIZ;
            if (c0fgb2 != null) {
                str = c0fgb2.LIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, c0fgb.LIZ)) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleUpdateIntent: update current card ");
            sb2.append(c0fgb.LIZ);
            C389030F7a.LIZ(StringBuilderCache.release(sb2), null);
            this.LIZJ.setValue(new C0FG4(c0fgb, 2));
            return;
        }
        if (intent instanceof C0FG5) {
            C0FG5 c0fg5 = (C0FG5) intent;
            String str3 = c0fg5.LIZ;
            boolean z = c0fg5.LIZIZ;
            C0FGB c0fgb3 = this.LIZJ.getValue().LIZ;
            if (str3 == null) {
                C389030F7a.LIZ("handleHideIntent: hide null card", null);
                BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, CoroutineStart.UNDISPATCHED, new PopCardViewModel$handleHideIntent$1(this, null), 1, null);
                return;
            }
            if (c0fgb3 != null) {
                str2 = c0fgb3.LIZ;
            }
            if (!Intrinsics.areEqual(str2, str3)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, CoroutineStart.UNDISPATCHED, new PopCardViewModel$handleHideIntent$2(str3, this, c0fgb3, z, null), 1, null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LIZJ(String intentType, String str) {
        Intrinsics.checkNotNullParameter(intentType, "intentType");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, CoroutineStart.UNDISPATCHED, new PopCardViewModel$handleRawIntent$1(this, intentType, str, null), 1, null);
    }

    public PopCardViewModel(CoroutineScope scope, LiveRoomInfo liveRoomInfo) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        this.LIZ = scope;
        this.LIZIZ = liveRoomInfo;
        MutableStateFlow<C0FG4> MutableStateFlow = StateFlowKt.MutableStateFlow(new C0FG4((C0FGB) null, 3));
        this.LIZJ = MutableStateFlow;
        this.LIZLLL = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<AbstractC384930EwK> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.LJ = mutableSharedFlowMutableSharedFlow$default;
        this.LJFF = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        PopCardRepository popCardRepository = new PopCardRepository(new PopCardApi(), new PopCardCacheManager());
        this.LJI = popCardRepository;
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIIZZ = new IntentProcessor(this);
        this.LJIIIZ = new PopCardPreloadUtils(liveRoomInfo, popCardRepository);
        this.LJIIJ = new ScatterManager(scope);
    }

    public final Job LJFF(long j, long j2, Function3<? super Long, ? super Function0<Unit>, ? super Continuation<? super Unit>, ? extends Object> onTick) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        return BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new PopCardViewModel$startCountdown$1(j2, j, onTick, 1000L, null), 3, null);
    }

    public static Object LIZLLL(PopCardViewModel popCardViewModel, String str, CardScene cardScene, final Map map, final Function1 function1, Continuation continuation, int i) {
        final Function1 function12 = null;
        if ((i & 4) != 0) {
            map = null;
        }
        Object objCollect = PopCardRepository.LIZIZ(popCardViewModel.LJI, str, popCardViewModel.LIZIZ, cardScene, null, true, null, null, 104).collect(new FlowCollector() { // from class: X.0FG3
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation<? super Unit> continuation2) {
                Result result = (Result) obj;
                Object objM1875unboximpl = result.m1875unboximpl();
                Function1<C0FGB, Unit> function13 = function1;
                Map<String, JsonElement> mapEmptyMap = map;
                if (Result.m1873isSuccessimpl(objM1875unboximpl)) {
                    C0FGB c0fgb = (C0FGB) objM1875unboximpl;
                    Card card = c0fgb.LIZIZ;
                    if (card != null) {
                        Map<String, JsonElement> map2 = card.LIZJ;
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        map2.putAll(mapEmptyMap);
                        Map<String, JsonElement> map3 = card.LIZIZ;
                        if (map3 != null) {
                            map3.putAll(card.LIZJ);
                        }
                    }
                    function13.invoke(c0fgb);
                }
                Object objM1875unboximpl2 = result.m1875unboximpl();
                Function1<Throwable, Unit> function14 = function12;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objM1875unboximpl2);
                if (thM1869exceptionOrNullimpl != null) {
                    C389030F7a.LIZIZ("getCardData", String.valueOf(thM1869exceptionOrNullimpl.getMessage()));
                    if (function14 != null) {
                        function14.invoke(thM1869exceptionOrNullimpl);
                    }
                }
                return Unit.INSTANCE;
            }
        }, continuation);
        if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objCollect;
    }

    public static Object LIZIZ(PopCardViewModel popCardViewModel, CardScene cardScene, ECPopProductInfo eCPopProductInfo, String str, Map map, Map map2, C0FG6 c0fg6, Function2 function2, Function3 function3, Continuation continuation, int i) {
        Function3 popCardViewModel$fetchCardData$2 = function3;
        C0FG6 c0fg62 = c0fg6;
        Map map3 = map2;
        Map map4 = map;
        String str2 = str;
        ECPopProductInfo eCPopProductInfo2 = eCPopProductInfo;
        if ((i & 2) != 0) {
            eCPopProductInfo2 = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map4 = null;
        }
        if ((i & 16) != 0) {
            map3 = null;
        }
        if ((i & 32) != 0) {
            c0fg62 = null;
        }
        if ((i & 128) != 0) {
            popCardViewModel$fetchCardData$2 = new PopCardViewModel$fetchCardData$2(null);
        }
        popCardViewModel.getClass();
        PopCardViewModel$fetchCardData$fetchLogic$1 popCardViewModel$fetchCardData$fetchLogic$1 = new PopCardViewModel$fetchCardData$fetchLogic$1(popCardViewModel, cardScene, eCPopProductInfo2, str2, map4, map3, function2, popCardViewModel$fetchCardData$2, null);
        if (c0fg62 != null) {
            popCardViewModel.LJIIJ.LIZ(c0fg62.LIZ, c0fg62.LIZIZ, c0fg62.LIZJ, new PopCardViewModel$fetchCardData$3(popCardViewModel$fetchCardData$fetchLogic$1, null));
            return Unit.INSTANCE;
        }
        Object objInvoke = popCardViewModel$fetchCardData$fetchLogic$1.invoke((Continuation<? super Unit>) continuation);
        if (objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objInvoke;
        }
        return Unit.INSTANCE;
    }
}
