package com.ss.android.ugc.aweme.modules.hotspot;

import X.C1B7T;
import X.C21629519e6;
import X.C2208041BNf;
import X.C2208131BNo;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.modules.hotspot.card.RelatedVideoHotspotNormalCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.RelatedFeedExtraStruct;
import com.ss.ugc.aweme.RelatedVideoHotspotInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.modules.hotspot.RelatedVideoHotspotViewModel$request$1", f = "RelatedVideoHotspotViewModel.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class RelatedVideoHotspotViewModel$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Throwable, Unit> $errorBlock;
    public final /* synthetic */ C2208131BNo $model;
    public final /* synthetic */ QueryType $queryType;
    public final /* synthetic */ Function1<C2208041BNf, Unit> $successBlock;
    public int label;
    public final /* synthetic */ RelatedVideoHotspotViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RelatedVideoHotspotViewModel$request$1(QueryType queryType, RelatedVideoHotspotViewModel relatedVideoHotspotViewModel, C2208131BNo c2208131BNo, Function1<? super Throwable, Unit> function1, Function1<? super C2208041BNf, Unit> function12, Continuation<? super RelatedVideoHotspotViewModel$request$1> continuation) {
        super(2, continuation);
        this.$queryType = queryType;
        this.this$0 = relatedVideoHotspotViewModel;
        this.$errorBlock = function1;
        this.$successBlock = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RelatedVideoHotspotViewModel$request$1(this.$queryType, this.this$0, null, this.$errorBlock, this.$successBlock, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        boolean z;
        boolean z2;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo;
        C2208041BNf value;
        List<C2Model> listEmptyList;
        Object next;
        ?? EmptyList;
        RelatedVideoHotspotInfo relatedVideoHotspotInfo2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                FeedItemList feedItemList = (FeedItemList) obj;
                if (feedItemList != null) {
                    RelatedVideoHotspotViewModel relatedVideoHotspotViewModel = this.this$0;
                    RelatedFeedExtraStruct relatedFeedExtraStruct = feedItemList.relatedFeedExtra;
                    String imprId = null;
                    if (relatedFeedExtraStruct != null) {
                        RelatedVideoHotspotInfo relatedVideoHotspotInfo3 = relatedFeedExtraStruct.hotspot;
                    }
                    relatedVideoHotspotViewModel.getClass();
                    MutableLiveData<Boolean> mutableLiveData = this.this$0.b;
                    RelatedFeedExtraStruct relatedFeedExtraStruct2 = feedItemList.relatedFeedExtra;
                    if (relatedFeedExtraStruct2 != null && (relatedVideoHotspotInfo2 = relatedFeedExtraStruct2.hotspot) != null) {
                        str = relatedVideoHotspotInfo2.timeLine;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mutableLiveData.setValue(Boxing.boxBoolean(z));
                    if (feedItemList.getHasMore() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    RelatedFeedExtraStruct relatedFeedExtraStruct3 = feedItemList.relatedFeedExtra;
                    if (relatedFeedExtraStruct3 != null) {
                        relatedVideoHotspotInfo = relatedFeedExtraStruct3.hotspot;
                    } else {
                        relatedVideoHotspotInfo = null;
                    }
                    RelatedVideoHotspotViewModel relatedVideoHotspotViewModel2 = this.this$0;
                    if (this.$queryType == QueryType.REFRESH || (value = relatedVideoHotspotViewModel2.a.getValue()) == null || (listEmptyList = value.LIZJ) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    QueryType queryType = this.$queryType;
                    relatedVideoHotspotViewModel2.getClass();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayListDistinct = arrayList;
                    if (feedItemList.getItems() != null) {
                        arrayList.addAll(listEmptyList);
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C1B7T) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        TypeIntrinsics.asMutableCollection(arrayList).remove(next);
                        List<Aweme> items = feedItemList.getItems();
                        if (items != null) {
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                            for (Aweme aweme : items) {
                                Intrinsics.checkNotNull(aweme);
                                EmptyList.add(RelatedVideoHotspotViewModel.Yk1(relatedVideoHotspotViewModel2, aweme, feedItemList, false, 4));
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        arrayList.addAll(EmptyList);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            C2Model c2Model = (C2Model) next2;
                            if ((c2Model instanceof RelatedVideoHotspotNormalCardModel) && C21629519e6.LJJLIIJ(((RelatedVideoHotspotNormalCardModel) c2Model).e)) {
                                arrayList2.add(next2);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                        if (queryType == QueryType.REFRESH) {
                            Aweme awemeById = AwemeService.LJIJI().getAwemeById(null);
                            if (awemeById != null) {
                                mutableList.add(0, RelatedVideoHotspotViewModel.Yk1(relatedVideoHotspotViewModel2, awemeById, null, true, 2));
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int i2 = 0;
                            for (Object obj2 : mutableList) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Object objLIZ = (C2Model) obj2;
                                if ((objLIZ instanceof RelatedVideoHotspotNormalCardModel) && i2 != 0) {
                                    objLIZ = RelatedVideoHotspotNormalCardModel.LIZ((RelatedVideoHotspotNormalCardModel) objLIZ, false);
                                }
                                arrayList3.add(objLIZ);
                                i2 = i3;
                            }
                        }
                        if (feedItemList.isHasMore() && RelatedVideoHotspotViewModel.al1(RelatedVideoHotspotNormalCardModel.class, mutableList) != RelatedVideoHotspotViewModel.al1(RelatedVideoHotspotNormalCardModel.class, listEmptyList)) {
                            mutableList.add(new C2Model() { // from class: X.1B7T
                                @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                                public final boolean areItemsTheSame(C2Model c2Model2, C2Model c2Model3) {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                                public final C2FeedPayloads changePayload(C2Model c2Model2) {
                                    return C2Model.DefaultImpls.changePayload(this, c2Model2);
                                }

                                @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
                                public final boolean areContentsTheSame(C2Model c2Model2, C2Model c2Model3) {
                                    return C2Model.DefaultImpls.areContentsTheSame(this, c2Model2, c2Model3);
                                }
                            });
                        }
                        arrayListDistinct = CollectionsKt___CollectionsKt.distinct(mutableList);
                    }
                    LogPbBean logPb = feedItemList.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    }
                    C2208041BNf c2208041BNf = new C2208041BNf(z2, relatedVideoHotspotInfo, arrayListDistinct, imprId);
                    this.this$0.a.setValue(c2208041BNf);
                    Function1<C2208041BNf, Unit> function1 = this.$successBlock;
                    if (function1 != null) {
                        function1.invoke(c2208041BNf);
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$queryType == QueryType.REFRESH) {
            this.this$0.getClass();
        }
        this.this$0.getClass();
        return Unit.INSTANCE;
    }
}
