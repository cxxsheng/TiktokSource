package com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C384590Evm;
import X.C388910F6o;
import X.InterfaceC371120Ea3;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelSetting;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1", f = "SkyLightOftenWatchComponent.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC371120Ea3 $density;
    public final /* synthetic */ AnonymousClass0974<Boolean> $listIsMove;
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ SkyLightOftenWatchViewModel $oftenWatchVm;
    public final /* synthetic */ C0EV9<C384590Evm> $uiState$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1(LazyListState lazyListState, SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, InterfaceC371120Ea3 interfaceC371120Ea3, AnonymousClass0974<Boolean> anonymousClass0974, C0EV9<C384590Evm> c0ev9, Continuation<? super SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$oftenWatchVm = skyLightOftenWatchViewModel;
        this.$density = interfaceC371120Ea3;
        this.$listIsMove = anonymousClass0974;
        this.$uiState$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1 skyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1 = new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1(this.$listState, this.$oftenWatchVm, this.$density, this.$listIsMove, this.$uiState$delegate, continuation);
        skyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1.L$0 = obj;
        return skyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1;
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
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$listState, 106)));
            final LazyListState lazyListState = this.$listState;
            final SkyLightOftenWatchViewModel skyLightOftenWatchViewModel = this.$oftenWatchVm;
            final InterfaceC371120Ea3 interfaceC371120Ea3 = this.$density;
            final AnonymousClass0974<Boolean> anonymousClass0974 = this.$listIsMove;
            final C0EV9<C384590Evm> c0ev9 = this.$uiState$delegate;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Evl
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String strJoinToString$default;
                    MutableStateFlow<C384530Evg> mutableStateFlow;
                    C384530Evg value;
                    Pair pair = (Pair) obj2;
                    Pair pair2 = (Pair) pair.getFirst();
                    boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
                    if (!booleanRef.element && !zBooleanValue) {
                        List<InterfaceC384620Evp> listLIZ = lazyListState.LJIIIIZZ().LIZ();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                        Iterator<T> it = listLIZ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Boxing.boxInt(((InterfaceC384620Evp) it.next()).getIndex()));
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1(skyLightOftenWatchViewModel, null), 3, null);
                        int iIntValue = ((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).intValue();
                        int size = arrayList.size();
                        HashMap map = new HashMap();
                        map.put("module_name", "live_cover");
                        map.put("total_tab_order", String.valueOf(size));
                        map.put("max_tab_order", String.valueOf(iIntValue));
                        KMPLiveTabMobHelper.LJIIJ("livesdk_tab_cross_slide", map);
                        SkyLightOftenWatchViewModel skyLightOftenWatchViewModel2 = skyLightOftenWatchViewModel;
                        skyLightOftenWatchViewModel2.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("newIndexs: ");
                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                        sb.append(" --- last Indexes: ");
                        List<Integer> list = skyLightOftenWatchViewModel2.LJIIIIZZ.getValue().LIZJ;
                        if (list != null) {
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
                        } else {
                            strJoinToString$default = null;
                        }
                        sb.append(strJoinToString$default);
                        C370440EXn.LIZ("OftenWatch", StringBuilderCache.release(sb));
                        List<Integer> list2 = skyLightOftenWatchViewModel2.LJIIIIZZ.getValue().LIZJ;
                        if (list2 != null) {
                            Iterator<T> it2 = CollectionsKt___CollectionsKt.subtract(arrayList, list2).iterator();
                            while (it2.hasNext()) {
                                int iIntValue2 = ((Number) it2.next()).intValue();
                                List<FeedItem> list3 = skyLightOftenWatchViewModel2.LJIIIIZZ.getValue().LIZ;
                                if (iIntValue2 >= 0 && iIntValue2 < list3.size()) {
                                    KMPLiveTabMobHelper.LJ(iIntValue2, list3.get(iIntValue2));
                                }
                            }
                        }
                        skyLightOftenWatchViewModel2.LJIIIIZZ.getValue().LIZJ = arrayList;
                        SkyLightHistoryViewModel skyLightHistoryViewModel = skyLightOftenWatchViewModel.LJII;
                        if (skyLightHistoryViewModel != null && (mutableStateFlow = skyLightHistoryViewModel.LJFF) != null && (value = mutableStateFlow.getValue()) != null && value.LIZIZ != null) {
                            Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) lazyListState.LJIIIIZZ().LIZ());
                            Intrinsics.checkNotNull(objLastOrNull);
                            int offset = ((InterfaceC384620Evp) objLastOrNull).getOffset();
                            Object objLastOrNull2 = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) lazyListState.LJIIIIZZ().LIZ());
                            Intrinsics.checkNotNull(objLastOrNull2);
                            int size2 = ((InterfaceC384620Evp) objLastOrNull2).getSize();
                            int iLIZJ = lazyListState.LJIIIIZZ().LIZJ();
                            float f = -interfaceC371120Ea3.LJJLIIIJJIZ(60);
                            InterfaceC384620Evp interfaceC384620Evp = (InterfaceC384620Evp) CollectionsKt___CollectionsKt.lastOrNull((List) lazyListState.LJIIIIZZ().LIZ());
                            if (interfaceC384620Evp != null && interfaceC384620Evp.getIndex() == lazyListState.LJIIIIZZ().LIZIZ() - 1) {
                                if ((iLIZJ - size2) - offset > f && !SkyLightOftenWatchComponentKt.LIZIZ(c0ev9).LJ) {
                                    CoroutineScope coroutineScope2 = coroutineScope;
                                    if ((!LiveTabSkyLightTopLabelSetting.LIZ().LIZ) && coroutineScope2 != null) {
                                        C0EV9<C384590Evm> c0ev92 = c0ev9;
                                        KMPLiveTabMobHelper.LJII("my_history_live_cover");
                                        SkyLightOftenWatchComponentKt.LIZIZ(c0ev92).LJ = true;
                                    }
                                }
                                SkyLightOftenWatchComponentKt.LIZIZ(c0ev9).LJ = false;
                            }
                            SkyLightOftenWatchComponentKt.LIZIZ(c0ev9).LJ = false;
                        }
                    }
                    if (((Number) pair2.getSecond()).intValue() != 0) {
                        if (!anonymousClass0974.getValue().booleanValue()) {
                            anonymousClass0974.setValue(Boxing.boxBoolean(true));
                        }
                    } else if (anonymousClass0974.getValue().booleanValue()) {
                        anonymousClass0974.setValue(Boxing.boxBoolean(false));
                    }
                    booleanRef.element = false;
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
