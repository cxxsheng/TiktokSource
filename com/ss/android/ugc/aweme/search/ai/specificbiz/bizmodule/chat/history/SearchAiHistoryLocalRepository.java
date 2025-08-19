package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history;

import X.AbstractC1203350hJK;
import X.C1197360h9f;
import X.C1197370h9g;
import X.C1200360hEV;
import X.C1200470hEg;
import X.C1200500hEj;
import X.C1202570hI4;
import X.C1203760hJz;
import X.C1203930hKG;
import X.C1203960hKJ;
import X.C1204280hKp;
import X.C1205260hMP;
import X.C1210650hV6;
import X.C1748690vUu;
import X.C888630Ymo;
import X.C898510Z6o;
import X.C899950ZCc;
import X.InterfaceC1202680hIF;
import X.InterfaceC1202760hIN;
import X.InterfaceC1203780hK1;
import X.InterfaceC1203940hKH;
import X.InterfaceC1204960hLv;
import X.InterfaceC500160Jch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiHistoryUpdateInterval;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModelExt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryVideoBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS108S1200000_26;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes20.dex */
public final class SearchAiHistoryLocalRepository implements InterfaceC1202760hIN {
    public final SearchAiViewModel LIZ;
    public final InterfaceC1203940hKH LIZIZ;

    @Override // X.InterfaceC1202760hIN
    public final boolean LJI() {
        return this.LIZIZ.LJI();
    }

    @Override // X.InterfaceC1202760hIN
    public final String[] LJIIIZ() {
        return this.LIZIZ.LJIIIZ();
    }

    @Override // X.InterfaceC1202760hIN
    public final void LJFF() {
        this.LIZIZ.clearAll();
        SearchAiViewModel searchAiViewModel = this.LIZ;
        if (searchAiViewModel != null) {
            searchAiViewModel.I = false;
            AbstractC1203350hJK abstractC1203350hJK = searchAiViewModel.c;
            if (abstractC1203350hJK != null) {
                abstractC1203350hJK.LIZJ();
            }
        }
    }

    @Override // X.InterfaceC1202760hIN
    public final boolean LIZJ() {
        if ((C1210650hV6.LIZ() - this.LIZIZ.LJIJJLI()) / 1000 > ((Number) SearchAiHistoryUpdateInterval.LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1202760hIN
    public final SearchAiHistoryModelExt LJIIIIZZ(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        return this.LIZIZ.LJIIIIZZ(clientId);
    }

    public static String LJIIJ(FeedStructModel feedStructModel) {
        Object data;
        AiConversationSearchInfo conversationInfo;
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (!(data instanceof InterfaceC1204960hLv) || (conversationInfo = ((InterfaceC1204960hLv) data).getConversationInfo()) == null) {
            return null;
        }
        return conversationInfo.getSearchId();
    }

    public SearchAiHistoryLocalRepository(SearchAiViewModel searchAiViewModel) {
        InterfaceC1203940hKH c1205260hMP;
        AbstractC1203350hJK abstractC1203350hJK;
        this.LIZ = searchAiViewModel;
        if (SearchTool.LJIIJJI() && C1203960hKJ.LIZIZ) {
            c1205260hMP = new InterfaceC1203940hKH() { // from class: X.0hKI
                @Override // X.InterfaceC1203940hKH
                public final List<String> LIZ(String str) {
                    return null;
                }

                @Override // X.InterfaceC1203940hKH
                public final boolean LJI() {
                    return false;
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJII(String clientId, Map<String, ? extends List<String>> contentMap) {
                    Intrinsics.checkNotNullParameter(clientId, "clientId");
                    Intrinsics.checkNotNullParameter(contentMap, "contentMap");
                }

                @Override // X.InterfaceC1203940hKH
                public final SearchAiHistoryModelExt LJIIIIZZ(String clientId) {
                    Intrinsics.checkNotNullParameter(clientId, "clientId");
                    return null;
                }

                @Override // X.InterfaceC1203940hKH
                public final String[] LJIIIZ() {
                    return new String[0];
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJIIJ(String clientId) {
                    Intrinsics.checkNotNullParameter(clientId, "clientId");
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJIIL(LinkedHashMap<SearchAiHistoryModel, SearchAiHistoryModel> qaMap) {
                    Intrinsics.checkNotNullParameter(qaMap, "qaMap");
                }

                @Override // X.InterfaceC1203940hKH
                public final String LJIILIIL(SearchAiHistoryModel query, long j) {
                    Intrinsics.checkNotNullParameter(query, "query");
                    return "";
                }

                @Override // X.InterfaceC1203940hKH
                public final boolean LJIILJJIL(String str) {
                    return false;
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJIILL(String clientId) {
                    Intrinsics.checkNotNullParameter(clientId, "clientId");
                }

                @Override // X.InterfaceC1203940hKH
                public final SearchAiHistoryModel LJIILLIIL(String clientId) {
                    Intrinsics.checkNotNullParameter(clientId, "clientId");
                    return null;
                }

                @Override // X.InterfaceC1203940hKH
                public final Map<String, List<String>> LJIIZILJ(String str) {
                    return null;
                }

                @Override // X.InterfaceC1203940hKH
                public final boolean LJIJ() {
                    return true;
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJIJI(long j) {
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJIJJ(SearchAiHistoryModel answer) {
                    Intrinsics.checkNotNullParameter(answer, "answer");
                }

                @Override // X.InterfaceC1203940hKH
                public final long LJIJJLI() {
                    return 0L;
                }

                @Override // X.InterfaceC1203940hKH
                public final void LJIL(SearchAiHistoryModel query) {
                    Intrinsics.checkNotNullParameter(query, "query");
                }

                @Override // X.InterfaceC1203940hKH
                public final void clearAll() {
                }

                @Override // X.InterfaceC1203940hKH
                public final List<SearchAiHistoryModel> LJIIJJI(long j, boolean z) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            };
        } else if (searchAiViewModel == null || (abstractC1203350hJK = searchAiViewModel.c) == null || (c1205260hMP = abstractC1203350hJK.LIZLLL()) == null) {
            c1205260hMP = new C1205260hMP();
        }
        this.LIZIZ = c1205260hMP;
    }

    public static boolean LJIIL(FeedStructModel feedStructModel) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999666) {
            return true;
        }
        return false;
    }

    public static C898510Z6o LJIILIIL(FeedStructModel feedStructModel) {
        int iIntValue;
        Object data;
        JsonObject log;
        int iIntValue2;
        String asString;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZ2;
        JsonElement jsonElement2;
        JsonObject jsonObjectLIZ3;
        JsonElement jsonElement3;
        String strLIZJ;
        Integer intOrNull;
        Integer type;
        C899950ZCc c899950ZCc = C899950ZCc.LIZ;
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        int asInt = 0;
        if (businessDataItem != null && (type = businessDataItem.getType()) != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
        String asString2 = null;
        if (businessDataItem2 != null) {
            data = businessDataItem2.getData();
        } else {
            data = null;
        }
        BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
        if (businessDataItem3 != null) {
            log = businessDataItem3.getLog();
        } else {
            log = null;
        }
        Integer layoutType = feedStructModel.getLayoutType();
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null && (strLIZJ = renderInfoItem.LIZJ()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZJ)) != null) {
            iIntValue2 = intOrNull.intValue();
        } else {
            iIntValue2 = 0;
        }
        RenderInfoItem renderInfoItem2 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem2 != null && (jsonObjectLIZ3 = renderInfoItem2.LIZ()) != null && (jsonElement3 = jsonObjectLIZ3.get("type")) != null) {
            asInt = jsonElement3.getAsInt();
        }
        RenderInfoItem renderInfoItem3 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem3 != null && (jsonObjectLIZ2 = renderInfoItem3.LIZ()) != null && (jsonElement2 = jsonObjectLIZ2.get("schema")) != null) {
            asString = jsonElement2.getAsString();
        } else {
            asString = null;
        }
        RenderInfoItem renderInfoItem4 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem4 != null && (jsonObjectLIZ = renderInfoItem4.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null) {
            asString2 = jsonElement.getAsString();
        }
        return c899950ZCc.LJIIIIZZ(iIntValue, data, log, layoutType, iIntValue2, asInt, asString, asString2);
    }

    @Override // X.InterfaceC1202760hIN
    public final void LIZLLL(FeedModel data) {
        FeedModel message;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LIZIZ.LJIJ()) {
            return;
        }
        FlatFeedModelToListHelperKt.LJIIIIZZ(data).i = true;
        HashSet hashSet = new HashSet();
        LinkedHashMap<SearchAiHistoryModel, SearchAiHistoryModel> linkedHashMap = new LinkedHashMap<>();
        SearchAiHistoryModel searchAiHistoryModelLJIILLIIL = null;
        SearchAiHistoryModel searchAiHistoryModel = null;
        String str = null;
        SearchAiHistoryModel searchAiHistoryModel2 = null;
        for (FeedStructModel feedStructModel : data.getFlatList()) {
            String strLJIIJ = LJIIJ(feedStructModel);
            if (LJIIL(feedStructModel)) {
                SearchAiHistoryModel searchAiHistoryModelLJIILLIIL2 = LJIILLIIL(null, feedStructModel, null);
                linkedHashMap.put(searchAiHistoryModelLJIILLIIL2, null);
                searchAiHistoryModel2 = searchAiHistoryModel;
                searchAiHistoryModel = searchAiHistoryModelLJIILLIIL2;
            } else if (str != null && Intrinsics.areEqual(strLJIIJ, str)) {
                if (!CollectionsKt___CollectionsKt.contains(hashSet, feedStructModel.m1036getParent()) && searchAiHistoryModelLJIILLIIL != null && (message = searchAiHistoryModelLJIILLIIL.getMessage()) != null) {
                    message.merge(LJIILIIL(feedStructModel));
                }
            } else if (strLJIIJ != null) {
                if (searchAiHistoryModelLJIILLIIL != null && searchAiHistoryModel2 != null) {
                    linkedHashMap.put(searchAiHistoryModel2, searchAiHistoryModelLJIILLIIL);
                }
                FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
                if (feedStructModelM1036getParent != null && C888630Ymo.LIZ(feedStructModelM1036getParent)) {
                    FeedStructModel feedStructModelM1036getParent2 = feedStructModel.m1036getParent();
                    Intrinsics.checkNotNull(feedStructModelM1036getParent2);
                    hashSet.add(feedStructModelM1036getParent2);
                    searchAiHistoryModelLJIILLIIL = LJIIZILJ(data, feedStructModel, null);
                } else {
                    searchAiHistoryModelLJIILLIIL = LJIILLIIL(null, feedStructModel, null);
                }
                str = strLJIIJ;
            }
        }
        if (searchAiHistoryModelLJIILLIIL != null && searchAiHistoryModel != null) {
            Intrinsics.checkNotNull(searchAiHistoryModelLJIILLIIL);
            linkedHashMap.put(searchAiHistoryModel, searchAiHistoryModelLJIILLIIL);
        }
        if (linkedHashMap.size() > 0) {
            this.LIZIZ.LJIIL(linkedHashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1202760hIN
    public final void LIZ(AiCardClientDataHolder clientDataHolder) {
        FeedModel feedModelCopy;
        String conversationId;
        Integer conversationRank;
        Object data;
        AiQueryBubbleInfo bubbleInfo;
        Object data2;
        SearchAiQueryData searchAiQueryData;
        UrlModel imageInfo;
        C1200360hEV c1200360hEV;
        UrlModel imageInfo2;
        AiQueryBoundingBox boundingBox;
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        BusinessDataItem businessDataItem;
        SearchAiQueryData searchAiQueryData2;
        BusinessDataItem businessDataItem2;
        CopyOnWriteArrayList<FeedStructModel> children;
        FeedStructModel feedStructModelCopyTree;
        Intrinsics.checkNotNullParameter(clientDataHolder, "clientDataHolder");
        C898510Z6o c898510Z6o = clientDataHolder.j;
        if (c898510Z6o != null && (feedModelCopy = c898510Z6o.copy()) != null) {
            FlatFeedModelToListHelperKt.LJIIIIZZ(feedModelCopy).i = true;
            feedModelCopy.setBusinessData(new CopyOnWriteArrayList<>());
            feedModelCopy.setRenderInfo(new CopyOnWriteArrayList<>());
            FeedStructModel feedStructModel = new FeedStructModel();
            feedStructModel.setId("00");
            feedStructModel.setLayoutType(1);
            feedStructModel.setChildren(new CopyOnWriteArrayList<>());
            feedModelCopy.setStruct(feedStructModel);
            FeedStructModel feedStructModel2 = clientDataHolder.i;
            UrlModel urlModel = null;
            if (feedStructModel2 != null && (feedStructModelCopyTree = feedStructModel2.copyTree(AFLambdaS384S0000000_26.get$arr$(75))) != null) {
                FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModelCopy);
                FeedStructModel struct = feedModelCopy.getStruct();
                Intrinsics.checkNotNull(struct);
                flatFeedModelToListHelperLJIIIIZZ.LIZ(struct).LJ(feedStructModelCopyTree);
            }
            feedModelCopy.getFlatList();
            ArrayList arrayList = new ArrayList();
            FeedStructModel struct2 = feedModelCopy.getStruct();
            if (struct2 != null) {
                struct2.traverseNew(new ALambdaS905S0100000_21(arrayList, (ArrayList<FeedStructModel>) 153));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FeedStructModel feedStructModel3 = (FeedStructModel) it.next();
                FeedStructModel feedStructModelM1036getParent = feedStructModel3.m1036getParent();
                if (feedStructModelM1036getParent != null && (children = feedStructModelM1036getParent.getChildren()) != null) {
                    children.remove(feedStructModel3);
                }
            }
            FeedStructModel struct3 = feedModelCopy.getStruct();
            if (struct3 != null) {
                struct3.traverseLeafNode(new ALambdaS910S0100000_26(clientDataHolder, 268));
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FeedStructModel struct4 = feedModelCopy.getStruct();
            if (struct4 != null) {
                struct4.traverseLeafNode(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 744));
            }
            if (objectRef.element != 0 && !Intrinsics.areEqual(clientDataHolder.s, Boolean.TRUE)) {
                InterfaceC1203940hKH interfaceC1203940hKH = this.LIZIZ;
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                interfaceC1203940hKH.LJIJJ(LJIILLIIL(feedModelCopy, (FeedStructModel) t2, clientDataHolder.p));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateQueryAnswer, keyStruct == null, searchId=");
                sb.append(clientDataHolder.c);
                C1200500hEj.LIZLLL(StringBuilderCache.release(sb));
                String str = clientDataHolder.p;
                if (str != null) {
                    this.LIZIZ.LJIILL(str);
                }
            }
            String str2 = clientDataHolder.p;
            if (str2 != null) {
                InterfaceC1203940hKH interfaceC1203940hKH2 = this.LIZIZ;
                Intrinsics.checkNotNull(str2);
                SearchAiHistoryModel searchAiHistoryModelLJIILLIIL = interfaceC1203940hKH2.LJIILLIIL(str2);
                if (searchAiHistoryModelLJIILLIIL != null) {
                    searchAiHistoryModelLJIILLIIL.setSendStatus(clientDataHolder.n.name());
                    AiConversationInfo aiConversationInfo = clientDataHolder.q;
                    if (aiConversationInfo != null) {
                        conversationId = aiConversationInfo.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    searchAiHistoryModelLJIILLIIL.setConversationId(conversationId);
                    AiConversationInfo aiConversationInfo2 = clientDataHolder.q;
                    if (aiConversationInfo2 != null) {
                        conversationRank = aiConversationInfo2.getConversationRank();
                    } else {
                        conversationRank = null;
                    }
                    searchAiHistoryModelLJIILLIIL.setConversationRank(conversationRank);
                    FeedStructModel feedStructModel4 = clientDataHolder.f;
                    if (feedStructModel4 != null && (businessDataItem2 = feedStructModel4.getBusinessDataItem()) != null) {
                        data = businessDataItem2.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof SearchAiQueryData) && (searchAiQueryData2 = (SearchAiQueryData) data) != null) {
                        bubbleInfo = searchAiQueryData2.getBubbleInfo();
                    } else {
                        bubbleInfo = null;
                    }
                    FeedModel message = searchAiHistoryModelLJIILLIIL.getMessage();
                    if (message != null && (businessData = message.getBusinessData()) != null && (businessDataItem = (BusinessDataItem) CollectionsKt___CollectionsKt.firstOrNull((List) businessData)) != null) {
                        data2 = businessDataItem.getData();
                    } else {
                        data2 = null;
                    }
                    if ((data2 instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data2) != null) {
                        searchAiQueryData.setConversationId(searchAiHistoryModelLJIILLIIL.getConversationId());
                        AiQueryBubbleInfo bubbleInfo2 = searchAiQueryData.getBubbleInfo();
                        if (bubbleInfo2 != null) {
                            bubbleInfo2.setConversationRank(searchAiHistoryModelLJIILLIIL.getConversationRank());
                        }
                        AiQueryBubbleInfo bubbleInfo3 = searchAiQueryData.getBubbleInfo();
                        if (bubbleInfo3 != null) {
                            bubbleInfo3.setSearchId(clientDataHolder.c);
                        }
                        AiQueryBubbleInfo bubbleInfo4 = searchAiQueryData.getBubbleInfo();
                        if (bubbleInfo4 != null) {
                            if (bubbleInfo != null) {
                                boundingBox = bubbleInfo.getBoundingBox();
                            } else {
                                boundingBox = null;
                            }
                            bubbleInfo4.setBoundingBox(boundingBox);
                        }
                        AiQueryBubbleInfo bubbleInfo5 = searchAiQueryData.getBubbleInfo();
                        if (bubbleInfo5 != null) {
                            if (bubbleInfo == null || (imageInfo2 = bubbleInfo.getImageInfo()) == null) {
                                C1200360hEV c1200360hEV2 = clientDataHolder.b.LJ;
                                if (c1200360hEV2 != null) {
                                    imageInfo2 = c1200360hEV2.LIZIZ;
                                } else {
                                    imageInfo2 = null;
                                }
                            }
                            bubbleInfo5.setImageInfo(imageInfo2);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(" save answer, bubbleInfo?.imageInfo?=");
                        if (bubbleInfo != null) {
                            imageInfo = bubbleInfo.getImageInfo();
                        } else {
                            imageInfo = null;
                        }
                        sb2.append(imageInfo);
                        sb2.append("  query=");
                        C1197360h9f c1197360h9f = clientDataHolder.b;
                        if (c1197360h9f != null && (c1200360hEV = c1197360h9f.LJ) != null) {
                            urlModel = c1200360hEV.LIZIZ;
                        }
                        sb2.append(urlModel);
                        StringBuilderCache.release(sb2);
                    }
                    SearchAiHistoryModelExt ext = searchAiHistoryModelLJIILLIIL.getExt();
                    if (ext != null) {
                        ext.setSearchId(clientDataHolder.c);
                    }
                    SearchAiHistoryModelExt ext2 = searchAiHistoryModelLJIILLIIL.getExt();
                    if (ext2 != null) {
                        ext2.setSearchSource(clientDataHolder.o);
                    }
                    SearchAiHistoryModelExt ext3 = searchAiHistoryModelLJIILLIIL.getExt();
                    if (ext3 != null) {
                        ext3.setAnswerEmpty(clientDataHolder.s);
                    }
                    SearchAiHistoryModelExt ext4 = searchAiHistoryModelLJIILLIIL.getExt();
                    if (ext4 != null) {
                        ext4.setRenderStatusMap((Map) clientDataHolder.A.getValue());
                    }
                    this.LIZIZ.LJIILIIL(searchAiHistoryModelLJIILLIIL, TimeManager.inst().getCurrentTimeStamp());
                }
            }
        }
    }

    @Override // X.InterfaceC1202760hIN
    public final void LJII(String clientId, Map<String, ? extends List<String>> contentMap) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        this.LIZIZ.LJII(clientId, contentMap);
    }

    @Override // X.InterfaceC1202760hIN
    public final void LJ(C898510Z6o query, QueryState state) {
        Object data;
        AiCardClientDataHolder localData;
        Long ts;
        String conversationId;
        Integer conversationRank;
        String str;
        String str2;
        String str3;
        C1197360h9f c1197360h9f;
        C1197360h9f c1197360h9f2;
        AiConversationInfo aiConversationInfo;
        AiConversationInfo aiConversationInfo2;
        BusinessDataItem businessDataItem;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(state, "state");
        SearchAiHistoryModel searchAiHistoryModel = new SearchAiHistoryModel();
        searchAiHistoryModel.setType(666779);
        searchAiHistoryModel.setSendStatus(state.name());
        searchAiHistoryModel.setMessage(query);
        CopyOnWriteArrayList<BusinessDataItem> businessData = query.getBusinessData();
        Object obj = null;
        type = null;
        Type type = null;
        if (businessData != null && (businessDataItem = (BusinessDataItem) CollectionsKt___CollectionsKt.firstOrNull((List) businessData)) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof SearchAiQueryData) {
            SearchAiQueryData searchAiQueryData = (SearchAiQueryData) data;
            AiQueryBubbleInfo bubbleInfo = searchAiQueryData.getBubbleInfo();
            if (bubbleInfo != null) {
                ts = bubbleInfo.getTs();
            } else {
                ts = null;
            }
            searchAiHistoryModel.setCreateTime(ts);
            AiCardClientDataHolder localData2 = searchAiQueryData.getLocalData();
            if (localData2 != null && (aiConversationInfo2 = localData2.q) != null) {
                conversationId = aiConversationInfo2.getConversationId();
            } else {
                conversationId = null;
            }
            searchAiHistoryModel.setConversationId(conversationId);
            AiCardClientDataHolder localData3 = searchAiQueryData.getLocalData();
            if (localData3 != null && (aiConversationInfo = localData3.q) != null) {
                conversationRank = aiConversationInfo.getConversationRank();
            } else {
                conversationRank = null;
            }
            searchAiHistoryModel.setConversationRank(conversationRank);
            AiCardClientDataHolder localData4 = searchAiQueryData.getLocalData();
            if (localData4 != null) {
                str = localData4.p;
            } else {
                str = null;
            }
            searchAiHistoryModel.setClientId(str);
            SearchAiHistoryModelExt searchAiHistoryModelExt = new SearchAiHistoryModelExt();
            AiCardClientDataHolder localData5 = searchAiQueryData.getLocalData();
            if (localData5 != null) {
                str2 = localData5.o;
            } else {
                str2 = null;
            }
            searchAiHistoryModelExt.setSearchSource(str2);
            AiCardClientDataHolder localData6 = searchAiQueryData.getLocalData();
            if (localData6 != null && (c1197360h9f2 = localData6.b) != null) {
                str3 = c1197360h9f2.LIZJ;
            } else {
                str3 = null;
            }
            searchAiHistoryModelExt.setClientServerExtra(str3);
            AiCardClientDataHolder localData7 = searchAiQueryData.getLocalData();
            if (localData7 != null && (c1197360h9f = localData7.b) != null) {
                type = c1197360h9f.LIZIZ;
            }
            searchAiHistoryModelExt.setSendQueryType(type);
            searchAiHistoryModel.setExt(searchAiHistoryModelExt);
            obj = data;
        }
        String strLJIILIIL = this.LIZIZ.LJIILIIL(searchAiHistoryModel, TimeManager.inst().getCurrentTimeStamp());
        SearchAiQueryData searchAiQueryData2 = (SearchAiQueryData) obj;
        if (searchAiQueryData2 != null && (localData = searchAiQueryData2.getLocalData()) != null) {
            localData.p = strLJIILIIL;
        }
    }

    @Override // X.InterfaceC1202760hIN
    public final void LIZIZ(C898510Z6o data, List toUpdateKey) {
        Object next;
        String clientId;
        String clientId2;
        SearchAiHistoryModel searchAiHistoryModelLJIILLIIL;
        String clientId3;
        String clientId4;
        String clientId5;
        FeedModel message;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toUpdateKey, "toUpdateKey");
        this.LIZIZ.LJIJI(C1210650hV6.LIZ());
        FlatFeedModelToListHelperKt.LJIIIIZZ(data).i = true;
        HashSet hashSet = new HashSet();
        SearchAiHistoryModel searchAiHistoryModelLJIILLIIL2 = null;
        String str = null;
        for (FeedStructModel feedStructModel : data.getFlatList()) {
            String strLJIIJ = LJIIJ(feedStructModel);
            Iterator it = toUpdateKey.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SearchAiHistoryUpdateRequestItem) next).getSearchId(), strLJIIJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SearchAiHistoryUpdateRequestItem searchAiHistoryUpdateRequestItem = (SearchAiHistoryUpdateRequestItem) next;
            InterfaceC1203940hKH interfaceC1203940hKH = this.LIZIZ;
            if (searchAiHistoryUpdateRequestItem != null) {
                clientId = searchAiHistoryUpdateRequestItem.getClientId();
            } else {
                clientId = null;
            }
            if (interfaceC1203940hKH.LJIILJJIL(clientId)) {
                if (LJIIL(feedStructModel)) {
                    if (searchAiHistoryUpdateRequestItem != null && (clientId2 = searchAiHistoryUpdateRequestItem.getClientId()) != null && (searchAiHistoryModelLJIILLIIL = this.LIZIZ.LJIILLIIL(clientId2)) != null) {
                        searchAiHistoryModelLJIILLIIL.setMessage(LJIILIIL(feedStructModel));
                        this.LIZIZ.LJIL(searchAiHistoryModelLJIILLIIL);
                    }
                } else if (str != null && Intrinsics.areEqual(strLJIIJ, str)) {
                    if (!CollectionsKt___CollectionsKt.contains(hashSet, feedStructModel.m1036getParent()) && searchAiHistoryModelLJIILLIIL2 != null && (message = searchAiHistoryModelLJIILLIIL2.getMessage()) != null) {
                        message.merge(LJIILIIL(feedStructModel));
                    }
                } else if (strLJIIJ != null) {
                    if (searchAiHistoryModelLJIILLIIL2 != null && (clientId5 = searchAiHistoryModelLJIILLIIL2.getClientId()) != null) {
                        this.LIZIZ.LJIJJ(searchAiHistoryModelLJIILLIIL2);
                        this.LIZIZ.LJII(clientId5, MapsKt__MapsKt.emptyMap());
                        this.LIZIZ.LJIIJ(clientId5);
                    }
                    FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
                    if (feedStructModelM1036getParent != null && C888630Ymo.LIZ(feedStructModelM1036getParent)) {
                        FeedStructModel feedStructModelM1036getParent2 = feedStructModel.m1036getParent();
                        Intrinsics.checkNotNull(feedStructModelM1036getParent2);
                        hashSet.add(feedStructModelM1036getParent2);
                        if (searchAiHistoryUpdateRequestItem != null) {
                            clientId4 = searchAiHistoryUpdateRequestItem.getClientId();
                        } else {
                            clientId4 = null;
                        }
                        searchAiHistoryModelLJIILLIIL2 = LJIIZILJ(data, feedStructModel, clientId4);
                    } else {
                        if (searchAiHistoryUpdateRequestItem != null) {
                            clientId3 = searchAiHistoryUpdateRequestItem.getClientId();
                        } else {
                            clientId3 = null;
                        }
                        searchAiHistoryModelLJIILLIIL2 = LJIILLIIL(null, feedStructModel, clientId3);
                    }
                    str = strLJIIJ;
                }
            }
        }
        if (searchAiHistoryModelLJIILLIIL2 != null) {
            Intrinsics.checkNotNull(searchAiHistoryModelLJIILLIIL2);
            String clientId6 = searchAiHistoryModelLJIILLIIL2.getClientId();
            if (clientId6 != null) {
                this.LIZIZ.LJIJJ(searchAiHistoryModelLJIILLIIL2);
                this.LIZIZ.LJII(clientId6, MapsKt__MapsKt.emptyMap());
                this.LIZIZ.LJIIJ(clientId6);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    @Override // X.InterfaceC1202760hIN
    public final C898510Z6o LJIIJJI(long j, boolean z) {
        SearchAiViewModel searchAiViewModel;
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        Object objValueOf;
        int iHashCode;
        int iHashCode2;
        FeedStructModel feedStructModel;
        FeedStructModel feedStructModel2;
        FeedStructModel feedStructModel3;
        String searchId;
        Object data;
        DynamicCardData dynamicCardData;
        List<String> bytesyncData;
        BusinessDataItem businessDataItem;
        Object data2;
        String query;
        String searchSource;
        String clientServerExtra;
        C1200360hEV c1200360hEV;
        Type typeLIZ;
        String videoId;
        AiCardClientDataHolder aiCardClientDataHolderLIZ;
        Boolean boolIsAnswerEmpty;
        InterfaceC1202680hIF interfaceC1202680hIFYk12;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ2;
        Integer type;
        C1197360h9f c1197360h9f;
        FeedStructModel struct;
        FeedStructModel feedStructModelCopyTree;
        FeedStructModel struct2;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        FeedStructModel feedStructModel4;
        FeedStructModel feedStructModel5;
        FeedStructModel feedStructModel6;
        AiQueryBubbleInfo bubbleInfo;
        Map<String, String> renderStatusMap;
        String searchId2;
        String searchSource2;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        Object objValueOf5;
        AiCardClientDataHolder aiCardClientDataHolderQ0;
        InterfaceC1202680hIF interfaceC1202680hIFYk13;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ3;
        InterfaceC1202680hIF interfaceC1202680hIFYk14;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ4;
        AiQueryVideoBubbleInfo videoInfo;
        AiQueryVideoBubbleInfo videoInfo2;
        UrlModel imageInfo;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C898510Z6o c898510Z6oLJ = C899950ZCc.LJ(C899950ZCc.LIZ);
        ?? r12 = 1;
        FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oLJ).i = true;
        List<SearchAiHistoryModel> listLJIIJJI = this.LIZIZ.LJIIJJI(j, z);
        if (listLJIIJJI.isEmpty()) {
            return c898510Z6oLJ;
        }
        HashMap<String, Map<String, List<String>>> map = new HashMap<>();
        LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap = new LinkedHashMap<>();
        Iterator<T> it = listLJIIJJI.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = null;
            videoCoverInfo = null;
            UrlModel videoCoverInfo = null;
            if (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SearchAiHistoryModel searchAiHistoryModel = (SearchAiHistoryModel) next;
                if (searchAiHistoryModel.getMessage() != null) {
                    FeedModel message = searchAiHistoryModel.getMessage();
                    if (message != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(message)) != null) {
                        flatFeedModelToListHelperLJIIIIZZ.i = r12;
                    }
                    Integer type2 = searchAiHistoryModel.getType();
                    if (type2 != null && type2.intValue() == 666779) {
                        FeedModel message2 = searchAiHistoryModel.getMessage();
                        Intrinsics.checkNotNull(message2);
                        CopyOnWriteArrayList<BusinessDataItem> businessData = message2.getBusinessData();
                        if (businessData != null && (businessDataItem = (BusinessDataItem) CollectionsKt___CollectionsKt.firstOrNull((List) businessData)) != null && (data2 = businessDataItem.getData()) != null && (data2 instanceof SearchAiQueryData)) {
                            SearchAiQueryData searchAiQueryData = (SearchAiQueryData) data2;
                            AiQueryBubbleInfo bubbleInfo2 = searchAiQueryData.getBubbleInfo();
                            if (bubbleInfo2 == null || (query = bubbleInfo2.getQuery()) == null) {
                                query = "";
                            }
                            SearchAiHistoryModelExt ext = searchAiHistoryModel.getExt();
                            if (ext == null || (searchSource = ext.getSearchSource()) == null) {
                                searchSource = "local_history";
                            }
                            SearchAiHistoryModelExt ext2 = searchAiHistoryModel.getExt();
                            if (ext2 != null) {
                                clientServerExtra = ext2.getClientServerExtra();
                            } else {
                                clientServerExtra = null;
                            }
                            AiQueryBubbleInfo bubbleInfo3 = searchAiQueryData.getBubbleInfo();
                            if (bubbleInfo3 != null && (imageInfo = bubbleInfo3.getImageInfo()) != null) {
                                c1200360hEV = new C1200360hEV(null, imageInfo, r12);
                            } else {
                                c1200360hEV = null;
                            }
                            SearchAiHistoryModelExt ext3 = searchAiHistoryModel.getExt();
                            if (ext3 == null || (typeLIZ = ext3.getSendQueryType()) == null) {
                                typeLIZ = C1202570hI4.LIZ(searchAiQueryData.getBubbleInfo());
                            }
                            Long createTime = searchAiHistoryModel.getCreateTime();
                            AiQueryBubbleInfo bubbleInfo4 = searchAiQueryData.getBubbleInfo();
                            if (bubbleInfo4 != null && (videoInfo2 = bubbleInfo4.getVideoInfo()) != null) {
                                videoId = videoInfo2.getVideoId();
                            } else {
                                videoId = null;
                            }
                            AiQueryBubbleInfo bubbleInfo5 = searchAiQueryData.getBubbleInfo();
                            if (bubbleInfo5 != null && (videoInfo = bubbleInfo5.getVideoInfo()) != null) {
                                videoCoverInfo = videoInfo.getVideoCoverInfo();
                            }
                            C1197360h9f c1197360h9f2 = new C1197360h9f(query, searchSource, typeLIZ, clientServerExtra, null, c1200360hEV, new C1197370h9g(videoId, videoCoverInfo), createTime, false, null, false, null, 3856);
                            if (C1203760hJz.LJIIIIZZ(searchAiHistoryModel, c1197360h9f2)) {
                                SearchAiViewModel searchAiViewModel2 = this.LIZ;
                                if (searchAiViewModel2 != null && (interfaceC1202680hIFYk14 = searchAiViewModel2.Yk1()) != null && (interfaceC1203780hK1LJ4 = interfaceC1202680hIFYk14.LJ()) != null) {
                                    Integer numLJFF = C1203760hJz.LJFF();
                                    Intrinsics.checkNotNull(numLJFF);
                                    aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ4.LJLIL(numLJFF.intValue());
                                } else {
                                    aiCardClientDataHolderLJLIL = null;
                                }
                                searchAiQueryData.setLocalData(aiCardClientDataHolderLJLIL);
                                if (searchAiQueryData.getLocalData() == null) {
                                    SearchAiViewModel searchAiViewModel3 = this.LIZ;
                                    if (searchAiViewModel3 != null && (interfaceC1202680hIFYk13 = searchAiViewModel3.Yk1()) != null && (interfaceC1203780hK1LJ3 = interfaceC1202680hIFYk13.LJ()) != null) {
                                        Integer numLJFF2 = C1203760hJz.LJFF();
                                        Intrinsics.checkNotNull(numLJFF2);
                                        aiCardClientDataHolderQ0 = interfaceC1203780hK1LJ3.q0(c1197360h9f2, false, numLJFF2.intValue());
                                    } else {
                                        aiCardClientDataHolderQ0 = null;
                                    }
                                    searchAiQueryData.setLocalData(aiCardClientDataHolderQ0);
                                }
                                i++;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getLocalData: hit query record! index=");
                                sb.append(i2);
                                sb.append(" query=");
                                sb.append(c1197360h9f2.LJIILJJIL);
                                sb.append(" token=");
                                AiCardClientDataHolder localData = searchAiQueryData.getLocalData();
                                if (localData != null) {
                                    objValueOf5 = Integer.valueOf(localData.a);
                                } else {
                                    objValueOf5 = null;
                                }
                                sb.append(objValueOf5);
                                StringBuilderCache.release(sb);
                                AiCardClientDataHolder localData2 = searchAiQueryData.getLocalData();
                                if (localData2 != null) {
                                    localData2.s = Boolean.FALSE;
                                }
                            } else {
                                SearchAiViewModel searchAiViewModel4 = this.LIZ;
                                if (searchAiViewModel4 != null && (interfaceC1202680hIFYk12 = searchAiViewModel4.Yk1()) != null && (interfaceC1203780hK1LJ2 = interfaceC1202680hIFYk12.LJ()) != null) {
                                    aiCardClientDataHolderLIZ = C1200470hEg.LIZ(interfaceC1203780hK1LJ2, c1197360h9f2, 0, 4);
                                } else {
                                    aiCardClientDataHolderLIZ = null;
                                }
                                searchAiQueryData.setLocalData(aiCardClientDataHolderLIZ);
                                AiCardClientDataHolder localData3 = searchAiQueryData.getLocalData();
                                if (localData3 != null) {
                                    SearchAiHistoryModelExt ext4 = searchAiHistoryModel.getExt();
                                    if (ext4 != null) {
                                        boolIsAnswerEmpty = ext4.isAnswerEmpty();
                                    } else {
                                        boolIsAnswerEmpty = null;
                                    }
                                    localData3.s = boolIsAnswerEmpty;
                                }
                            }
                            AiCardClientDataHolder localData4 = searchAiQueryData.getLocalData();
                            if (localData4 != null) {
                                localData4.r = true;
                            }
                            AiCardClientDataHolder localData5 = searchAiQueryData.getLocalData();
                            if (localData5 != null) {
                                linkedHashMap.put(Integer.valueOf(localData5.a), localData5);
                            }
                            AiCardClientDataHolder localData6 = searchAiQueryData.getLocalData();
                            if (localData6 != null) {
                                localData6.p = searchAiHistoryModel.getClientId();
                            }
                            AiCardClientDataHolder localData7 = searchAiQueryData.getLocalData();
                            if (localData7 != null) {
                                SearchAiHistoryModelExt ext5 = searchAiHistoryModel.getExt();
                                if (ext5 != null) {
                                    searchSource2 = ext5.getSearchSource();
                                } else {
                                    searchSource2 = null;
                                }
                                localData7.o = searchSource2;
                            }
                            AiCardClientDataHolder localData8 = searchAiQueryData.getLocalData();
                            if (localData8 != null) {
                                SearchAiHistoryModelExt ext6 = searchAiHistoryModel.getExt();
                                if (ext6 != null) {
                                    searchId2 = ext6.getSearchId();
                                } else {
                                    searchId2 = null;
                                }
                                localData8.c = searchId2;
                            }
                            AiCardClientDataHolder localData9 = searchAiQueryData.getLocalData();
                            if (localData9 != null) {
                                C1204280hKp c1204280hKp = SearchAiHistoryModel.Companion;
                                String sendStatus = searchAiHistoryModel.getSendStatus();
                                QueryState defaultValue = QueryState.LOADING;
                                c1204280hKp.getClass();
                                Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                                if (sendStatus != null) {
                                    switch (sendStatus.hashCode()) {
                                        case -1823987646:
                                            if (sendStatus.equals("STREAMING")) {
                                                defaultValue = QueryState.STREAMING;
                                                break;
                                            }
                                            break;
                                        case -1149187101:
                                            if (sendStatus.equals("SUCCESS")) {
                                                defaultValue = QueryState.SUCCESS;
                                                break;
                                            }
                                            break;
                                        case 66247144:
                                            if (sendStatus.equals("ERROR")) {
                                                defaultValue = QueryState.ERROR;
                                                break;
                                            }
                                            break;
                                        case 1054633244:
                                            sendStatus.equals("LOADING");
                                            break;
                                    }
                                }
                                localData9.LJIIL(defaultValue);
                            }
                            SearchAiHistoryModelExt ext7 = searchAiHistoryModel.getExt();
                            if (ext7 != null && (renderStatusMap = ext7.getRenderStatusMap()) != null) {
                                for (Map.Entry<String, String> entry : renderStatusMap.entrySet()) {
                                    String key = entry.getKey();
                                    String value = entry.getValue();
                                    AiCardClientDataHolder localData10 = searchAiQueryData.getLocalData();
                                    if (localData10 != null && key != null) {
                                        ((Map) localData10.A.getValue()).put(key, value);
                                    }
                                }
                            }
                            AiCardClientDataHolder localData11 = searchAiQueryData.getLocalData();
                            if (localData11 != null) {
                                AiConversationInfo aiConversationInfo = new AiConversationInfo();
                                aiConversationInfo.setConversationId(searchAiHistoryModel.getConversationId());
                                aiConversationInfo.setConversationRank(searchAiHistoryModel.getConversationRank());
                                localData11.q = aiConversationInfo;
                            }
                            if (searchAiHistoryModel.getCreateTime() != null && (bubbleInfo = searchAiQueryData.getBubbleInfo()) != null) {
                                bubbleInfo.setTs(searchAiHistoryModel.getCreateTime());
                            }
                            SearchAiHistoryModel searchAiHistoryModel2 = (SearchAiHistoryModel) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, i3);
                            if (searchAiHistoryModel2 != null && ((type = searchAiHistoryModel2.getType()) == null || type.intValue() != 666779)) {
                                FeedModel message3 = searchAiHistoryModel2.getMessage();
                                if (message3 != null) {
                                    message3.getFlatList();
                                }
                                AiCardClientDataHolder localData12 = searchAiQueryData.getLocalData();
                                if (localData12 != null) {
                                    c1197360h9f = localData12.b;
                                } else {
                                    c1197360h9f = null;
                                }
                                if (C1203760hJz.LJIIIIZZ(searchAiHistoryModel, c1197360h9f)) {
                                    AiCardClientDataHolder localData13 = searchAiQueryData.getLocalData();
                                    if (localData13 != null) {
                                        AiCardClientDataHolder aiCardClientDataHolder = C1203760hJz.LIZ;
                                        if (aiCardClientDataHolder != null) {
                                            feedStructModel6 = aiCardClientDataHolder.h;
                                        } else {
                                            feedStructModel6 = null;
                                        }
                                        localData13.h = feedStructModel6;
                                    }
                                    AiCardClientDataHolder localData14 = searchAiQueryData.getLocalData();
                                    if (localData14 != null) {
                                        AiCardClientDataHolder aiCardClientDataHolder2 = C1203760hJz.LIZ;
                                        if (aiCardClientDataHolder2 != null) {
                                            feedStructModel5 = aiCardClientDataHolder2.i;
                                        } else {
                                            feedStructModel5 = null;
                                        }
                                        localData14.i = feedStructModel5;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("getLocalData: token=");
                                    AiCardClientDataHolder localData15 = searchAiQueryData.getLocalData();
                                    if (localData15 != null) {
                                        objValueOf2 = Integer.valueOf(localData15.a);
                                    } else {
                                        objValueOf2 = null;
                                    }
                                    sb2.append(objValueOf2);
                                    sb2.append(" holder=");
                                    AiCardClientDataHolder localData16 = searchAiQueryData.getLocalData();
                                    if (localData16 != null) {
                                        objValueOf3 = Integer.valueOf(localData16.hashCode());
                                    } else {
                                        objValueOf3 = null;
                                    }
                                    sb2.append(objValueOf3);
                                    sb2.append(" oriStruct=");
                                    AiCardClientDataHolder localData17 = searchAiQueryData.getLocalData();
                                    if (localData17 != null && (feedStructModel4 = localData17.i) != null) {
                                        objValueOf4 = Integer.valueOf(feedStructModel4.hashCode());
                                    } else {
                                        objValueOf4 = null;
                                    }
                                    sb2.append(objValueOf4);
                                    StringBuilderCache.release(sb2);
                                } else {
                                    AiCardClientDataHolder localData18 = searchAiQueryData.getLocalData();
                                    if (localData18 != null) {
                                        FeedModel message4 = searchAiHistoryModel2.getMessage();
                                        if (message4 != null && (struct2 = message4.getStruct()) != null) {
                                            feedStructModelCopyTree = struct2.copyTree(AFLambdaS384S0000000_26.get$arr$(74));
                                        } else {
                                            feedStructModelCopyTree = null;
                                        }
                                        localData18.h = feedStructModelCopyTree;
                                    }
                                    AiCardClientDataHolder localData19 = searchAiQueryData.getLocalData();
                                    if (localData19 != null) {
                                        FeedModel message5 = searchAiHistoryModel2.getMessage();
                                        if (message5 != null) {
                                            struct = message5.getStruct();
                                        } else {
                                            struct = null;
                                        }
                                        localData19.i = struct;
                                    }
                                }
                            }
                        }
                        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ2 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oLJ);
                        FeedModel message6 = searchAiHistoryModel.getMessage();
                        Intrinsics.checkNotNull(message6);
                        flatFeedModelToListHelperLJIIIIZZ2.LIZIZ(message6);
                    } else {
                        String clientId = searchAiHistoryModel.getClientId();
                        SearchAiHistoryModelExt ext8 = searchAiHistoryModel.getExt();
                        if (ext8 != null) {
                            searchId = ext8.getSearchId();
                        } else {
                            searchId = null;
                        }
                        if (C1203760hJz.LJIIIZ(clientId, searchId)) {
                            i++;
                            LJIILL(c898510Z6oLJ, searchAiHistoryModel.getClientId(), map);
                        } else {
                            FeedModel message7 = searchAiHistoryModel.getMessage();
                            if (message7 != null) {
                                boolean z2 = false;
                                for (FeedStructModel feedStructModel7 : message7.getFlatList()) {
                                    BusinessDataItem businessDataItem2 = feedStructModel7.getBusinessDataItem();
                                    if (businessDataItem2 != null) {
                                        data = businessDataItem2.getData();
                                    } else {
                                        data = null;
                                    }
                                    if (data instanceof DynamicCardData) {
                                        dynamicCardData = (DynamicCardData) data;
                                    } else {
                                        dynamicCardData = null;
                                    }
                                    LJIILJJIL(feedStructModel7, searchAiHistoryModel.getClientId(), map, dynamicCardData);
                                    if (AnswerUtilsKt.LJIIIIZZ(feedStructModel7)) {
                                        if (dynamicCardData != null) {
                                            bytesyncData = dynamicCardData.getBytesyncData();
                                        } else {
                                            bytesyncData = null;
                                        }
                                        if (C1748690vUu.LIZIZ(bytesyncData)) {
                                        }
                                    }
                                    z2 = true;
                                }
                                if (z2) {
                                    FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ3 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oLJ);
                                    FeedModel message8 = searchAiHistoryModel.getMessage();
                                    Intrinsics.checkNotNull(message8);
                                    flatFeedModelToListHelperLJIIIIZZ3.LIZIZ(message8);
                                }
                            }
                        }
                    }
                }
                i2 = i3;
                r12 = 1;
            } else {
                if (i == r12) {
                    AiCardClientDataHolder aiCardClientDataHolder3 = linkedHashMap.get(C1203760hJz.LJFF());
                    if (aiCardClientDataHolder3 != null) {
                        AiCardClientDataHolder aiCardClientDataHolder4 = C1203760hJz.LIZ;
                        if (aiCardClientDataHolder4 != null) {
                            feedStructModel2 = aiCardClientDataHolder4.h;
                        } else {
                            feedStructModel2 = null;
                        }
                        aiCardClientDataHolder3.h = feedStructModel2;
                        AiCardClientDataHolder aiCardClientDataHolder5 = C1203760hJz.LIZ;
                        if (aiCardClientDataHolder5 != null) {
                            feedStructModel3 = aiCardClientDataHolder5.i;
                        } else {
                            feedStructModel3 = null;
                        }
                        aiCardClientDataHolder3.i = feedStructModel3;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("     getLocalData:2 default  token=");
                    if (aiCardClientDataHolder3 != null) {
                        objValueOf = Integer.valueOf(aiCardClientDataHolder3.a);
                    } else {
                        objValueOf = null;
                    }
                    sb3.append(objValueOf);
                    sb3.append(" holder=");
                    if (aiCardClientDataHolder3 != null) {
                        iHashCode = aiCardClientDataHolder3.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    sb3.append(iHashCode);
                    sb3.append(" oriStruct=");
                    if (aiCardClientDataHolder3 != null && (feedStructModel = aiCardClientDataHolder3.i) != null) {
                        iHashCode2 = feedStructModel.hashCode();
                    } else {
                        iHashCode2 = 0;
                    }
                    sb3.append(iHashCode2);
                    StringBuilderCache.release(sb3);
                    C1203930hKG c1203930hKGLIZLLL = C1203760hJz.LIZLLL();
                    if (c1203930hKGLIZLLL != null) {
                        str = c1203930hKGLIZLLL.LIZIZ;
                    }
                    LJIILL(c898510Z6oLJ, str, map);
                }
                if ((!linkedHashMap.isEmpty()) && (searchAiViewModel = this.LIZ) != null && (interfaceC1202680hIFYk1 = searchAiViewModel.Yk1()) != null && (interfaceC1203780hK1LJ = interfaceC1202680hIFYk1.LJ()) != null) {
                    interfaceC1203780hK1LJ.LLILII(linkedHashMap);
                }
                return c898510Z6oLJ;
            }
        }
    }

    public final void LJIILL(C898510Z6o c898510Z6o, String str, HashMap<String, Map<String, List<String>>> map) {
        AiCardClientDataHolder aiCardClientDataHolder;
        FeedStructModel feedStructModel;
        FeedStructModel struct = c898510Z6o.getStruct();
        if (struct != null && (aiCardClientDataHolder = C1203760hJz.LIZ) != null && (feedStructModel = aiCardClientDataHolder.h) != null) {
            feedStructModel.traverseLeafNode(new ALambdaS108S1200000_26(this, (SearchAiHistoryLocalRepository) str, (String) map, (HashMap<String, Map<String, List<String>>>) 1));
            FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6o).LIZ(struct).LJ(feedStructModel);
        }
    }

    public static SearchAiHistoryModel LJIILLIIL(FeedModel feedModel, FeedStructModel feedStructModel, String str) {
        Object data;
        Integer conversationRank;
        Integer conversationRank2;
        Long ts;
        String searchId;
        SearchAiHistoryModel searchAiHistoryModel = new SearchAiHistoryModel();
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Integer type = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof SearchAiQueryData) {
            SearchAiQueryData searchAiQueryData = (SearchAiQueryData) data;
            searchAiHistoryModel.setConversationId(searchAiQueryData.getConversationId());
            AiQueryBubbleInfo bubbleInfo = searchAiQueryData.getBubbleInfo();
            if (bubbleInfo != null) {
                conversationRank2 = bubbleInfo.getConversationRank();
            } else {
                conversationRank2 = null;
            }
            searchAiHistoryModel.setConversationRank(conversationRank2);
            AiQueryBubbleInfo bubbleInfo2 = searchAiQueryData.getBubbleInfo();
            if (bubbleInfo2 != null) {
                ts = bubbleInfo2.getTs();
            } else {
                ts = null;
            }
            searchAiHistoryModel.setCreateTime(ts);
            SearchAiHistoryModelExt searchAiHistoryModelExt = new SearchAiHistoryModelExt();
            AiQueryBubbleInfo bubbleInfo3 = searchAiQueryData.getBubbleInfo();
            if (bubbleInfo3 != null) {
                searchId = bubbleInfo3.getSearchId();
            } else {
                searchId = null;
            }
            searchAiHistoryModelExt.setSearchId(searchId);
            searchAiHistoryModel.setExt(searchAiHistoryModelExt);
        } else if (data instanceof InterfaceC1204960hLv) {
            InterfaceC1204960hLv interfaceC1204960hLv = (InterfaceC1204960hLv) data;
            searchAiHistoryModel.setConversationId(interfaceC1204960hLv.getConversationId());
            AiConversationSearchInfo conversationInfo = interfaceC1204960hLv.getConversationInfo();
            if (conversationInfo != null) {
                conversationRank = conversationInfo.getConversationRank();
            } else {
                conversationRank = null;
            }
            searchAiHistoryModel.setConversationRank(conversationRank);
        }
        searchAiHistoryModel.setClientId(str);
        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
        if (businessDataItem2 != null) {
            type = businessDataItem2.getType();
        }
        searchAiHistoryModel.setType(type);
        searchAiHistoryModel.setSendStatus("SUCCESS");
        if (feedModel == null) {
            feedModel = LJIILIIL(feedStructModel);
        }
        searchAiHistoryModel.setMessage(feedModel);
        return searchAiHistoryModel;
    }

    public static SearchAiHistoryModel LJIIZILJ(FeedModel feedModel, FeedStructModel feedStructModel, String str) {
        SearchAiHistoryModel searchAiHistoryModel = new SearchAiHistoryModel();
        searchAiHistoryModel.setClientId(str);
        searchAiHistoryModel.setType(999);
        searchAiHistoryModel.setSendStatus("SUCCESS");
        FeedModel feedModelCopy = feedModel.copy();
        FeedStructModel feedStructModel2 = new FeedStructModel();
        feedStructModel2.setId("00");
        feedStructModel2.setLayoutType(1);
        feedStructModel2.setChildren(new CopyOnWriteArrayList<>());
        CopyOnWriteArrayList<FeedStructModel> children = feedStructModel2.getChildren();
        if (children != null) {
            FeedStructModel feedStructModel3 = new FeedStructModel();
            feedStructModel3.setId("00");
            feedStructModel3.setLayoutType(1);
            feedStructModel3.setChildren(new CopyOnWriteArrayList<>());
            FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
            if (feedStructModelM1036getParent != null) {
                feedStructModelM1036getParent.setFeedModel(feedModel);
            }
            CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModel3.getChildren();
            if (children2 != null) {
                FeedStructModel feedStructModelM1036getParent2 = feedStructModel.m1036getParent();
                Intrinsics.checkNotNull(feedStructModelM1036getParent2);
                children2.add(feedStructModelM1036getParent2.copyTree(AFLambdaS365S0000000_12.get$arr$(625)));
            }
            children.add(feedStructModel3);
        }
        feedModelCopy.setStruct(feedStructModel2);
        CopyOnWriteArrayList<BusinessDataItem> businessData = feedModelCopy.getBusinessData();
        feedModelCopy.setBusinessData(new CopyOnWriteArrayList<>());
        FeedStructModel struct = feedModelCopy.getStruct();
        if (struct != null) {
            struct.traverseNew(new ALambdaS494S0200000_21((CopyOnWriteArrayList) businessData, (CopyOnWriteArrayList<BusinessDataItem>) feedModelCopy, (FeedModel) 44));
        }
        searchAiHistoryModel.setMessage(feedModelCopy);
        return searchAiHistoryModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.ss.ugc.android.cachalot.core.model.FeedStructModel r12, java.lang.String r13, java.util.HashMap<java.lang.String, java.util.Map<java.lang.String, java.util.List<java.lang.String>>> r14, com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryLocalRepository.LJIILJJIL(com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.lang.String, java.util.HashMap, com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData):void");
    }
}
