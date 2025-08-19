package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold;

import X.C03QN;
import X.C0Z4V;
import X.C0Z4X;
import X.C0ZHL;
import X.C1200500hEj;
import X.C1205140hMD;
import X.C873903Mw;
import X.C886840Yjv;
import X.C888020Ylp;
import X.C897600Z3b;
import X.C897680Z3j;
import X.C897690Z3k;
import X.C897700Z3l;
import X.C897740Z3p;
import X.C898510Z6o;
import X.InterfaceC1194620h5F;
import X.InterfaceC1203780hK1;
import X.InterfaceC1205100hM9;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes15.dex */
public final class SearchAiCardFoldModule extends BaseModule implements InterfaceC1194620h5F {
    public final C897600Z3b d;
    public C0Z4V e;
    public CachalotFeedViewModule f;
    public final Map<String, FeedStructModel> g = new LinkedHashMap();

    public SearchAiCardFoldModule(C897600Z3b c897600Z3b) {
        this.d = c897600Z3b;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        MutableLiveData<AiCardClientDataHolder> mutableLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.e = C0Z4X.LIZ(moduleContext.LIZIZ);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof CachalotFeedViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotFeedViewModule)) {
            next = null;
        }
        this.f = (CachalotFeedViewModule) next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) != null && (mutableLiveData = searchAiStreamControlManageVMLIZ.c) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C873903Mw(new ALambdaS494S0200000_21(this, moduleContext, 45)));
        }
        EventBusWrapper.safeRegisterOnCreate(this, moduleContext.LIZIZ);
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void handleScrollAndSwitch(C897700Z3l event) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        C0Z4V c0z4v = this.e;
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(event.LIZJ, true)) != null) {
            if (event.LIZLLL) {
                if (event.LJ) {
                    CachalotFeedViewModule cachalotFeedViewModule = this.f;
                    if (cachalotFeedViewModule != null && (interfaceC884120YfXLJJLIIIJJIZ2 = cachalotFeedViewModule.LJJLIIIJJIZ()) != null) {
                        ((C897740Z3p) interfaceC884120YfXLJJLIIIJJIZ2).LIZ(0, 0);
                    }
                } else {
                    CachalotFeedViewModule cachalotFeedViewModule2 = this.f;
                    if (cachalotFeedViewModule2 != null && (interfaceC884120YfXLJJLIIIJJIZ = cachalotFeedViewModule2.LJJLIIIJJIZ()) != null) {
                        ((C897740Z3p) interfaceC884120YfXLJJLIIIJJIZ).scrollToPositionWithOffset(0, 0);
                    }
                }
            }
            LLI(aiCardClientDataHolderLLLLLJIL, event.LIZ, event.LIZIZ);
        }
    }

    @Override // X.InterfaceC1194620h5F
    public final void LJJJJZI(AiCardClientDataHolder data) {
        FeedStructModel feedStructModel;
        String str;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        C898510Z6o c898510Z6oK0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.l == FoldStatus.UNFOLD || (feedStructModel = data.h) == null || (str = data.c) == null) {
            return;
        }
        CachalotFeedViewModule cachalotFeedViewModule = this.f;
        if (cachalotFeedViewModule != null && (c898510Z6oK0 = cachalotFeedViewModule.K0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oK0)) != null) {
            FeedStructModel feedStructModelLIZIZ = (FeedStructModel) ((LinkedHashMap) this.g).get(str);
            if (feedStructModelLIZIZ == null) {
                C886840Yjv c886840Yjv = new C886840Yjv();
                c886840Yjv.LIZ = 666369;
                c886840Yjv.LIZIZ = data;
                c886840Yjv.LIZLLL = "999890";
                feedStructModelLIZIZ = FlatFeedModelToListHelperKt.LIZIZ(c886840Yjv, "local");
                this.g.put(str, feedStructModelLIZIZ);
            }
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModelLIZIZ);
            if (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ = false;
            }
        } else {
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = null;
        }
        AFLambdaS379S0000000_21 aFLambdaS379S0000000_21 = AFLambdaS379S0000000_21.get$arr$(65);
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
        if (children != null) {
            Iterator<FeedStructModel> it = children.iterator();
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                CopyOnWriteArrayList<FeedStructModel> children2 = next.getChildren();
                if (children2 != null && !children2.isEmpty()) {
                    Intrinsics.checkNotNull(next);
                    ArrayList arrayList2 = new ArrayList();
                    next.traverseLeafNode(new ALambdaS485S0200000_12(aFLambdaS379S0000000_21, (Function1<? super FeedStructModel, Boolean>) arrayList2, (List<FeedStructModel>) 263));
                    CopyOnWriteArrayList<FeedStructModel> children3 = next.getChildren();
                    if (children3 != null && arrayList2.size() == children3.size()) {
                        arrayList.add(next);
                    } else {
                        FeedStructModel feedStructModel2 = new FeedStructModel();
                        CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                        copyOnWriteArrayList.addAll(arrayList2);
                        feedStructModel2.setChildren(copyOnWriteArrayList);
                        feedStructModel2.setLayoutInfo(next.getLayoutInfo());
                        feedStructModel2.setLayoutType(next.getLayoutType());
                        feedStructModel2.setRenderId(next.getRenderId());
                        feedStructModel2.setId(next.getId());
                        arrayList.add(feedStructModel2);
                    }
                } else {
                    Intrinsics.checkNotNull(next);
                    if (((Boolean) aFLambdaS379S0000000_21.invoke(next)).booleanValue()) {
                        arrayList.add(next);
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            FeedStructModel feedStructModel3 = (FeedStructModel) it2.next();
            if (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZJ(feedStructModel3);
            }
        }
        if (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ != null) {
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
        }
        FoldStatus foldStatus = FoldStatus.UNFOLD;
        Intrinsics.checkNotNullParameter(foldStatus, "<set-?>");
        data.l = foldStatus;
    }

    @Override // X.InterfaceC1194620h5F
    public final void n(AiCardClientDataHolder data) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        FeedStructModel feedStructModel;
        C1205140hMD c1205140hMD2;
        C1205140hMD c1205140hMD3;
        InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ;
        C898510Z6o c898510Z6oK0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        FeedStructModel struct;
        CopyOnWriteArrayList<FeedStructModel> children;
        UiInfo uiInfoLIZLLL;
        Integer numLIZIZ;
        Integer numLIZ;
        String cardTypeName;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.c;
        if (str == null || data.l == FoldStatus.FOLD) {
            return;
        }
        List<AiStreamCommand> listLJI = data.LJI();
        if (!listLJI.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJI) {
                if (Intrinsics.areEqual(((AiStreamCommand) obj).getCmd(), "NewCard")) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AiStreamCommand aiStreamCommand = (AiStreamCommand) it.next();
                    C898510Z6o containerInfo = aiStreamCommand.getContainerInfo();
                    if (containerInfo != null && (struct = containerInfo.getStruct()) != null && (children = struct.getChildren()) != null) {
                        Iterator<FeedStructModel> it2 = children.iterator();
                        boolean z = false;
                        while (it2.hasNext()) {
                            FeedStructModel next = it2.next();
                            RenderInfoItem renderInfoItem = next.getRenderInfoItem();
                            if (renderInfoItem != null && (uiInfoLIZLLL = renderInfoItem.LIZLLL()) != null && (((numLIZIZ = uiInfoLIZLLL.LIZIZ()) != null && numLIZIZ.intValue() == 1) || ((numLIZ = uiInfoLIZLLL.LIZ()) != null && numLIZ.intValue() == 1))) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("foldCmd: cardTypeName=");
                                RenderInfoItem renderInfoItem2 = next.getRenderInfoItem();
                                if (renderInfoItem2 != null) {
                                    cardTypeName = renderInfoItem2.getCardTypeName();
                                } else {
                                    cardTypeName = null;
                                }
                                sb.append(cardTypeName);
                                sb.append(" need remove");
                                C1200500hEj.LIZIZ("SearchAiCardFoldModule", StringBuilderCache.release(sb));
                                z = true;
                            }
                        }
                        if (z) {
                            C03QN.LIZ(listLJI, new ALambdaS910S0100000_26(aiStreamCommand, 338));
                        }
                    }
                }
            }
        }
        C0Z4V c0z4v = this.e;
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(str, true)) != null && (feedStructModel = aiCardClientDataHolderLLLLLJIL.h) != null) {
            AFLambdaS379S0000000_21 aFLambdaS379S0000000_21 = AFLambdaS379S0000000_21.get$arr$(64);
            ArrayList arrayList2 = new ArrayList();
            feedStructModel.traverseLeafNode(new ALambdaS485S0200000_12(aFLambdaS379S0000000_21, (Function1<? super FeedStructModel, Boolean>) arrayList2, (List<FeedStructModel>) 263));
            if (arrayList2.isEmpty()) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                FeedStructModel feedStructModel2 = (FeedStructModel) it3.next();
                FeedStructModel feedStructModelLJ = AnswerUtilsKt.LJ(feedStructModel2);
                if (feedStructModelLJ != null && !arrayList3.contains(feedStructModelLJ)) {
                    arrayList3.add(feedStructModelLJ);
                }
                CachalotFeedViewModule cachalotFeedViewModule = this.f;
                if (cachalotFeedViewModule != null && (c898510Z6oK0 = cachalotFeedViewModule.K0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oK0)) != null) {
                    flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel2).remove();
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                FeedStructModel feedStructModel3 = (FeedStructModel) it4.next();
                SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
                C0Z4V c0z4v2 = this.e;
                if (c0z4v2 != null) {
                    c1205140hMD2 = c0z4v2.b;
                } else {
                    c1205140hMD2 = null;
                }
                C897600Z3b config = this.d;
                if (config == null) {
                    if (c0z4v2 != null && (c1205140hMD3 = c0z4v2.b) != null && (interfaceC1205100hM9LIZIZ = c1205140hMD3.LIZIZ()) != null) {
                        config = interfaceC1205100hM9LIZIZ.getConfig();
                    } else {
                        config = null;
                    }
                }
                searchAiKeepLiveStructGenerate.getClass();
                SearchAiKeepLiveStructGenerate.LJIIIIZZ(feedStructModel3, c1205140hMD2, config, true, false);
            }
            FoldStatus foldStatus = FoldStatus.FOLD;
            Intrinsics.checkNotNullParameter(foldStatus, "<set-?>");
            data.l = foldStatus;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1194620h5F
    public final void LLI(AiCardClientDataHolder data, final String fromId, final String toId) {
        final FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        FlatFeedModelToListHelper flatFeedModelToListHelper;
        C1205140hMD c1205140hMD;
        InterfaceC1205100hM9 interfaceC1205100hM9LIZIZ;
        C1205140hMD c1205140hMD2;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880YlbLJII;
        C898510Z6o c898510Z6oH;
        FragmentActivity fragmentActivity;
        C897690Z3k c897690Z3kLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        Intrinsics.checkNotNullParameter(toId, "toId");
        if (data.i == null) {
            return;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c897690Z3kLIZ = C897680Z3j.LIZ(fragmentActivity)) != null) {
            c897690Z3kLIZ.a.setValue(toId);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        C0Z4V c0z4v = this.e;
        if (c0z4v != null && (c1205140hMD2 = c0z4v.b) != null && (interfaceC887880YlbLJII = c1205140hMD2.LJII()) != null && (c898510Z6oH = interfaceC887880YlbLJII.h()) != null) {
            flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH);
        } else {
            flatFeedModelToListHelperLJIIIIZZ = null;
        }
        FeedStructModel feedStructModel = data.i;
        if (feedStructModel != null) {
            flatFeedModelToListHelper = flatFeedModelToListHelperLJIIIIZZ;
            feedStructModel.traverseNew(new Function1<FeedStructModel, Boolean>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold.SearchAiCardFoldModule$switchCard$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
                /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.ugc.android.cachalot.core.model.FeedStructModel] */
                /* JADX WARN: Type inference failed for: r1v3 */
                /* JADX WARN: Type inference failed for: r1v4, types: [T, com.ss.ugc.android.cachalot.core.model.NodeEditTransaction] */
                /* JADX WARN: Type inference failed for: r1v6 */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(com.ss.ugc.android.cachalot.core.model.FeedStructModel r6) {
                    /*
                        r5 = this;
                        com.ss.ugc.android.cachalot.core.model.FeedStructModel r6 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r6
                        java.lang.String r0 = "oStruct"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJFF(r6)
                        if (r0 == 0) goto L61
                        java.lang.String r1 = r2
                        java.lang.String r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJFF(r6)
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L1e
                        java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r0 = r3
                        r0.add(r6)
                    L1e:
                        java.lang.String r1 = r4
                        java.lang.String r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJFF(r6)
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L61
                        java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r0 = r5
                        r0.add(r6)
                        java.lang.String r1 = r6.getId()
                        if (r1 == 0) goto L61
                        kotlin.jvm.internal.Ref$ObjectRef<com.ss.ugc.android.cachalot.core.model.NodeEditTransaction> r4 = r6
                        com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper r0 = r7
                        kotlin.jvm.internal.Ref$ObjectRef<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r3 = r8
                        r2 = 0
                        if (r0 == 0) goto L66
                        com.ss.ugc.android.cachalot.core.model.NodeEditTransaction r1 = r0.LJ(r1)
                        com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r1.getAnchor()
                        if (r0 == 0) goto L64
                        r0 = 1
                    L49:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L66
                    L53:
                        r4.element = r1
                        if (r1 == 0) goto L5b
                        com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = r1.getAnchor()
                    L5b:
                        com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJ(r2)
                        r3.element = r0
                    L61:
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        return r0
                    L64:
                        r0 = 0
                        goto L49
                    L66:
                        r1 = r2
                        goto L53
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold.SearchAiCardFoldModule$switchCard$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
        } else {
            flatFeedModelToListHelper = flatFeedModelToListHelperLJIIIIZZ;
        }
        NodeEditTransaction nodeEditTransaction = (NodeEditTransaction) objectRef.element;
        if (nodeEditTransaction != null) {
            nodeEditTransaction.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from ");
        sb.append(fromId);
        sb.append(" to ");
        sb.append(toId);
        sb.append(" addCardList size:");
        sb.append(arrayList.size());
        sb.append(" [");
        C897600Z3b config = null;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, AFLambdaS365S0000000_12.get$arr$(634), 30, null));
        sb.append("]\n removeCardList size:");
        sb.append(arrayList2.size());
        sb.append(" [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, ", ", null, null, 0, null, AFLambdaS365S0000000_12.get$arr$(635), 30, null));
        sb.append(']');
        C1200500hEj.LIZIZ("SearchAiCardFoldModule", StringBuilderCache.release(sb));
        for (FeedStructModel feedStructModel2 : CollectionsKt___CollectionsKt.reversed(arrayList)) {
            NodeEditTransaction nodeEditTransaction2 = (NodeEditTransaction) objectRef.element;
            if (nodeEditTransaction2 != null) {
                nodeEditTransaction2.LIZIZ(feedStructModel2.copyTree(AFLambdaS365S0000000_12.get$arr$(636)));
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String id = ((FeedStructModel) it.next()).getId();
            if (id != null && flatFeedModelToListHelper != null) {
                NodeEditTransaction nodeEditTransactionLJ = flatFeedModelToListHelper.LJ(id);
                if (nodeEditTransactionLJ.getAnchor() != null) {
                    nodeEditTransactionLJ.remove();
                }
            }
        }
        NodeEditTransaction nodeEditTransaction3 = (NodeEditTransaction) objectRef.element;
        if (nodeEditTransaction3 != null) {
            nodeEditTransaction3.commit();
        }
        FeedStructModel feedStructModel3 = (FeedStructModel) objectRef2.element;
        if (feedStructModel3 != null) {
            C0Z4V c0z4v2 = this.e;
            if (c0z4v2 != null && (c1205140hMD = c0z4v2.b) != null && (interfaceC1205100hM9LIZIZ = c1205140hMD.LIZIZ()) != null) {
                config = interfaceC1205100hM9LIZIZ.getConfig();
            }
            SearchAiDataUtil.LIZJ(feedStructModel3, config);
        }
    }
}
