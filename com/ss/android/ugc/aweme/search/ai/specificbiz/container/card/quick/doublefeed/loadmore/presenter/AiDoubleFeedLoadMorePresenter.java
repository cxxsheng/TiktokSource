package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter;

import X.C0Z4V;
import X.C1200500hEj;
import X.C1205140hMD;
import X.C1207240hPb;
import X.C1208790hS6;
import X.C1208800hS7;
import X.C882050YcC;
import X.C897600Z3b;
import X.C898510Z6o;
import X.InterfaceC1204120hKZ;
import X.InterfaceC1205100hM9;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.FeedModelOperationUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;

/* loaded from: classes20.dex */
public final class AiDoubleFeedLoadMorePresenter extends C882050YcC<C1207240hPb<C1208790hS6>> {
    public View c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 636));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 635));

    @Override // X.C882050YcC
    public final void T(C1207240hPb<C1208790hS6> c1207240hPb) {
        final C1207240hPb<C1208790hS6> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pe3);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$onBind$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AiDoubleFeedLoadMorePresenter$onBind$1.class.getName());
                        LIZ(this, view);
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$onBind$1$2", f = "AiDoubleFeedLoadMorePresenter.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$onBind$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ AiCardClientDataHolder $aiCardClientDataHolder;
                    public final /* synthetic */ List<FeedStructModel> $bufferedList;
                    public final /* synthetic */ int $displayCount;
                    public final /* synthetic */ JSONArray $docList;
                    public final /* synthetic */ FeedStructModel $doubleColumnRootStruct;
                    public final /* synthetic */ FlatFeedModelToListHelper $flatListHelper;
                    public final /* synthetic */ Ref.IntRef $maxOffset;
                    public final /* synthetic */ C1207240hPb<C1208790hS6> $model;
                    public int label;
                    public final /* synthetic */ AiDoubleFeedLoadMorePresenter this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(AiDoubleFeedLoadMorePresenter aiDoubleFeedLoadMorePresenter, Ref.IntRef intRef, C1207240hPb<C1208790hS6> c1207240hPb, JSONArray jSONArray, List<FeedStructModel> list, AiCardClientDataHolder aiCardClientDataHolder, int i, FeedStructModel feedStructModel, FlatFeedModelToListHelper flatFeedModelToListHelper, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.this$0 = aiDoubleFeedLoadMorePresenter;
                        this.$maxOffset = intRef;
                        this.$model = c1207240hPb;
                        this.$docList = jSONArray;
                        this.$bufferedList = list;
                        this.$aiCardClientDataHolder = aiCardClientDataHolder;
                        this.$displayCount = i;
                        this.$doubleColumnRootStruct = feedStructModel;
                        this.$flatListHelper = flatFeedModelToListHelper;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(this.this$0, this.$maxOffset, this.$model, this.$docList, this.$bufferedList, this.$aiCardClientDataHolder, this.$displayCount, this.$doubleColumnRootStruct, this.$flatListHelper, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        C0Z4V c0z4v;
                        C1205140hMD c1205140hMD;
                        InterfaceC1204120hKZ interfaceC1204120hKZLJIJI;
                        FeedStructModel struct;
                        CopyOnWriteArrayList<FeedStructModel> children;
                        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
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
                            AiDoubleFeedLoadMorePresenter aiDoubleFeedLoadMorePresenter = this.this$0;
                            int i2 = this.$maxOffset.element;
                            C1208790hS6 c1208790hS6 = this.$model.c;
                            JSONArray jSONArray = this.$docList;
                            this.label = 1;
                            obj = aiDoubleFeedLoadMorePresenter.W(i2, c1208790hS6, jSONArray, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        List<AiStreamCommand> list = (List) obj;
                        for (AiStreamCommand aiStreamCommand : list) {
                            C898510Z6o containerInfo = aiStreamCommand.getContainerInfo();
                            if (containerInfo != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(containerInfo)) != null) {
                                flatFeedModelToListHelperLJIIIIZZ.i = true;
                            }
                            C898510Z6o containerInfo2 = aiStreamCommand.getContainerInfo();
                            if (containerInfo2 != null) {
                                containerInfo2.getFlatList();
                            }
                        }
                        String str = this.this$0.a;
                        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("本次请求到的个数：");
                        sb.append(list.size());
                        sb.append(' ');
                        C1200500hEj.LIZIZ(str, StringBuilderCache.release(sb));
                        List<FeedStructModel> list2 = this.$bufferedList;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C898510Z6o containerInfo3 = ((AiStreamCommand) it.next()).getContainerInfo();
                            if (containerInfo3 != null && (struct = containerInfo3.getStruct()) != null && (children = struct.getChildren()) != null) {
                                arrayList.add(children);
                            }
                        }
                        list2.addAll(CollectionsKt__IterablesKt.flatten(arrayList));
                        if (this.$aiCardClientDataHolder != null && (c0z4v = (C0Z4V) this.this$0.e.getValue()) != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1204120hKZLJIJI = c1205140hMD.LJIJI()) != null) {
                            interfaceC1204120hKZLJIJI.LJJLIIIJLLLLLLLZ(list, this.$aiCardClientDataHolder);
                        }
                        List<FeedStructModel> listTake = CollectionsKt___CollectionsKt.take(this.$bufferedList, RangesKt___RangesKt.coerceAtMost(this.$displayCount, this.$bufferedList.size()));
                        this.this$0.U(this.$doubleColumnRootStruct, this.$flatListHelper, this.$aiCardClientDataHolder, listTake);
                        this.$bufferedList.removeAll(listTake);
                        this.this$0.V(this.$model.c, this.$doubleColumnRootStruct);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x0155  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x0157  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x0162  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$onBind$1 r20, android.view.View r21) {
                    /*
                        Method dump skipped, instructions count: 789
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$onBind$1.LIZ(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$onBind$1, android.view.View):void");
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(C1208790hS6 c1208790hS6, FeedStructModel feedStructModel) {
        int size;
        int iLJ;
        boolean z;
        CopyOnWriteArrayList<FeedStructModel> children;
        Object data;
        Object data2;
        SearchMixFeed searchMixFeed;
        C1208790hS6 c1208790hS62;
        CopyOnWriteArrayList<FeedStructModel> children2;
        boolean z2 = false;
        if (feedStructModel != null && (children2 = feedStructModel.getChildren()) != null) {
            size = children2.size();
        } else {
            size = 0;
        }
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (c1208790hS62 = (C1208790hS6) c1207240hPb.c) != null) {
            iLJ = c1208790hS62.LJ();
        } else {
            iLJ = 0;
        }
        if (feedStructModel != null && (children = feedStructModel.getChildren()) != null) {
            Iterator<FeedStructModel> it = children.iterator();
            z = true;
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                BusinessDataItem businessDataItem = next.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (data instanceof SearchMixFeed) {
                    BusinessDataItem businessDataItem2 = next.getBusinessDataItem();
                    if (businessDataItem2 != null) {
                        data2 = businessDataItem2.getData();
                    } else {
                        data2 = null;
                    }
                    if ((data2 instanceof SearchMixFeed) && (searchMixFeed = (SearchMixFeed) data2) != null && !searchMixFeed.hasMore) {
                        z = false;
                    }
                }
            }
        } else {
            z = true;
        }
        if (size >= iLJ || !z) {
            z2 = true;
        }
        String str = this.a;
        Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("判断是否满足隐藏条件：result: ");
        sb.append(z2);
        sb.append("。hasDisplayedCount: ");
        sb.append(size);
        sb.append(", maxDisplayedCount: ");
        sb.append(iLJ);
        sb.append(", hasMore: ");
        sb.append(z);
        C1200500hEj.LJII(str, StringBuilderCache.release(sb));
        if (z2) {
            C1208800hS7 c1208800hS7 = (C1208800hS7) this.d.getValue();
            if (c1208800hS7 != null) {
                c1208800hS7.Yk1(c1208790hS6, DoubleFeedLoadMoreStatus.NO_MORE);
                return;
            }
            return;
        }
        C1208800hS7 c1208800hS72 = (C1208800hS7) this.d.getValue();
        if (c1208800hS72 == null) {
            return;
        }
        c1208800hS72.Yk1(c1208790hS6, DoubleFeedLoadMoreStatus.NORMAL);
    }

    public final void U(FeedStructModel feedStructModel, FlatFeedModelToListHelper flatFeedModelToListHelper, AiCardClientDataHolder aiCardClientDataHolder, List<FeedStructModel> list) {
        C897600Z3b config;
        FeedStructModel feedStructModel2;
        FeedModel feedModel;
        C1205140hMD c1205140hMD;
        InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ;
        if (feedStructModel != null) {
            String id = feedStructModel.getId();
            if (id != null) {
                FeedModelOperationUtils.LIZIZ(flatFeedModelToListHelper, id, list);
            }
            FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ = null;
            if (feedStructModel != null) {
                C0Z4V c0z4v = (C0Z4V) this.e.getValue();
                if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1205100hM9LIZIZ = c1205140hMD.LIZIZ()) != null) {
                    config = interfaceC1205100hM9LIZIZ.getConfig();
                } else {
                    config = null;
                }
                SearchAiDataUtil.LIZ(feedStructModel, config);
                String id2 = feedStructModel.getId();
                if (id2 != null) {
                    if (aiCardClientDataHolder != null && (feedStructModel2 = aiCardClientDataHolder.i) != null && (feedModel = feedStructModel2.getFeedModel()) != null) {
                        flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel);
                    }
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FeedStructModel) it.next()).copyTree(AFLambdaS365S0000000_12.get$arr$(633)));
                    }
                    FeedModelOperationUtils.LIZIZ(flatFeedModelToListHelperLJIIIIZZ, id2, arrayList);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object W(int r12, X.C1208790hS6 r13, org.json.JSONArray r14, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand>> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$1
            r9 = r11
            if (r0 == 0) goto L43
            r4 = r15
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$1 r4 = (com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2a
            if (r0 != r1) goto L49
            kotlin.ResultKt.throwOnFailure(r3)
        L23:
            if (r3 != 0) goto L29
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L29:
            return r3
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1 r5 = new com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$commandList$1
            r10 = 0
            r8 = r14
            r6 = r13
            r7 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r4.label = r1
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r4)
            if (r3 != r2) goto L23
            return r2
        L43:
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$1 r4 = new com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter$loadMoreData$1
            r4.<init>(r9, r15)
            goto L13
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter.W(int, X.0hS6, org.json.JSONArray, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
