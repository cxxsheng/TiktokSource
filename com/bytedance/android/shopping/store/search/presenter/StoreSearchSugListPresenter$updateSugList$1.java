package com.bytedance.android.shopping.store.search.presenter;

import X.C370501Pg;
import X.C370601Ph;
import X.C612460NtR;
import X.C614780NxB;
import X.C614790NxC;
import X.C614800NxD;
import X.C614810NxE;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.search.repository.dto.LogPbDTO;
import com.bytedance.android.shopping.store.repository.dto.StoreSearchSugResponseDTO;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.store.search.presenter.StoreSearchSugListPresenter$updateSugList$1", f = "StoreSearchSugListPresenter.kt", i = {0}, l = {116, 146}, m = "invokeSuspend", n = {"sugResponse"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class StoreSearchSugListPresenter$updateSugList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C612460NtR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreSearchSugListPresenter$updateSugList$1(C612460NtR c612460NtR, Continuation<? super StoreSearchSugListPresenter$updateSugList$1> continuation) {
        super(2, continuation);
        this.this$0 = c612460NtR;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreSearchSugListPresenter$updateSugList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.shopping.store.search.presenter.StoreSearchSugListPresenter$updateSugList$1$2", f = "StoreSearchSugListPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.shopping.store.search.presenter.StoreSearchSugListPresenter$updateSugList$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<StoreSearchSugResponseDTO> $sugResponse;
        public int label;
        public final /* synthetic */ C612460NtR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<StoreSearchSugResponseDTO> objectRef, C612460NtR c612460NtR, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$sugResponse = objectRef;
            this.this$0 = c612460NtR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$sugResponse, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String imprId;
            String str;
            Integer numBoxInt;
            List<C614790NxC> list;
            String strLIZ;
            Integer numLIZJ;
            String strLIZIZ;
            C370501Pg c370501PgLIZ;
            String strLIZIZ2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                StoreSearchSugResponseDTO storeSearchSugResponseDTO = this.$sugResponse.element;
                if (storeSearchSugResponseDTO != null) {
                    C612460NtR c612460NtR = this.this$0;
                    ShopSearchViewModel shopSearchViewModel = c612460NtR.a;
                    if (shopSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel = null;
                    }
                    QLiveData<C614810NxE> qLiveData = shopSearchViewModel.f7276m;
                    C614810NxE c614810NxE = new C614810NxE();
                    List<C614780NxB> sugList = storeSearchSugResponseDTO.getSugList();
                    if (sugList != null) {
                        for (C614780NxB dto : sugList) {
                            List<C614790NxC> list2 = c614810NxE.LIZ;
                            Intrinsics.checkNotNullParameter(dto, "dto");
                            C614790NxC c614790NxC = new C614790NxC();
                            c614790NxC.LIZ = dto.LIZJ();
                            c614790NxC.LIZIZ = dto.LIZ();
                            C370601Ph c370601PhLIZIZ = dto.LIZIZ();
                            if (c370601PhLIZIZ != null && (c370501PgLIZ = c370601PhLIZIZ.LIZ()) != null && (strLIZIZ2 = c370501PgLIZ.LIZIZ()) != null) {
                                c614790NxC.LIZJ = strLIZIZ2;
                                Integer numLIZJ2 = dto.LIZIZ().LIZ().LIZJ();
                                if (numLIZJ2 != null) {
                                    numLIZJ2.intValue();
                                }
                                Integer numLIZ = dto.LIZIZ().LIZ().LIZ();
                                if (numLIZ != null) {
                                    numLIZ.intValue();
                                }
                            }
                            C614800NxD c614800NxDLIZLLL = dto.LIZLLL();
                            if (c614800NxDLIZLLL != null) {
                                strLIZ = c614800NxDLIZLLL.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            c614790NxC.LIZLLL = strLIZ;
                            C614800NxD c614800NxDLIZLLL2 = dto.LIZLLL();
                            if (c614800NxDLIZLLL2 != null) {
                                numLIZJ = c614800NxDLIZLLL2.LIZJ();
                            } else {
                                numLIZJ = null;
                            }
                            c614790NxC.LJ = numLIZJ;
                            C614800NxD c614800NxDLIZLLL3 = dto.LIZLLL();
                            if (c614800NxDLIZLLL3 != null) {
                                strLIZIZ = c614800NxDLIZLLL3.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            c614790NxC.LJFF = strLIZIZ;
                            ((ArrayList) list2).add(c614790NxC);
                        }
                    }
                    LogPbDTO logPb = storeSearchSugResponseDTO.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    c614810NxE.LIZIZ = imprId;
                    storeSearchSugResponseDTO.getWordsQueryRecord();
                    storeSearchSugResponseDTO.getWordsQueryRecord();
                    qLiveData.setValue(c614810NxE);
                    ShopSearchViewModel shopSearchViewModel2 = c612460NtR.a;
                    if (shopSearchViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel2 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[7];
                    ShopSearchViewModel shopSearchViewModel3 = c612460NtR.a;
                    if (shopSearchViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel3 = null;
                    }
                    C614810NxE value = shopSearchViewModel3.f7276m.getValue();
                    if (value == null || (str = value.LIZIZ) == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("impr_id", str);
                    pairArr[1] = TuplesKt.to("enter_from", "search_store");
                    ShopSearchViewModel shopSearchViewModel4 = c612460NtR.a;
                    if (shopSearchViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel4 = null;
                    }
                    C614810NxE value2 = shopSearchViewModel4.f7276m.getValue();
                    if (value2 != null && (list = value2.LIZ) != null) {
                        numBoxInt = Boxing.boxInt(((ArrayList) list).size());
                    } else {
                        numBoxInt = null;
                    }
                    pairArr[2] = TuplesKt.to("words_num", String.valueOf(numBoxInt));
                    pairArr[3] = TuplesKt.to("words_source", "sug");
                    ShopSearchViewModel shopSearchViewModel5 = c612460NtR.a;
                    if (shopSearchViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel5 = null;
                    }
                    pairArr[4] = TuplesKt.to("raw_query", shopSearchViewModel5.e.getValue());
                    pairArr[5] = TuplesKt.to("rank", GeckoXAdapter.INVALID_BUCKET_ID);
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8121.c72059.d57789", null);
                    btmItemBuilder.withPageFinder(PageFinder.via(c612460NtR.getView()));
                    pairArr[6] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
                    shopSearchViewModel2.doEventAction("trending_show", pairArr);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0225 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.search.presenter.StoreSearchSugListPresenter$updateSugList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
