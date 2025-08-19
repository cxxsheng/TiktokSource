package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data;

import X.C0Z4H;
import X.C0ZHL;
import X.C1200530hEm;
import X.C895680YyB;
import X.C896720Yzr;
import X.InterfaceC1184650gpA;
import X.InterfaceC1197140h9J;
import X.InterfaceC1197200h9P;
import Y.AObjectS77S0200000_21;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.base.Reducer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.data.SearchAiSseDataHandleModule;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class SearchAiSseDataHandleModule extends BaseModule {
    public final C896720Yzr d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    public SearchAiSseDataHandleModule(C896720Yzr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 682));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 855));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 854));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        final C1200530hEm c1200530hEmLIZ = C895680YyB.LIZ(moduleContext.LIZJ);
        if (c1200530hEmLIZ == null) {
            return;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1197140h9J) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.E(new InterfaceC1184650gpA() { // from class: X.0YzC
                @Override // X.InterfaceC1184650gpA
                public final Executor LIZ() {
                    Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
                    Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
                    return UI_THREAD_EXECUTOR;
                }

                @Override // X.InterfaceC1184650gpA
                public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                    AiStreamCommandData aiStreamCommandData;
                    CopyOnWriteArrayList<AiStreamCommand> data;
                    Object data2;
                    Integer type;
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(responseType, "responseType");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    if ((result instanceof AiStreamCommandData) && (data = (aiStreamCommandData = (AiStreamCommandData) result).getData()) != null) {
                        Iterator<AiStreamCommand> it2 = data.iterator();
                        while (it2.hasNext()) {
                            C898510Z6o containerInfo = it2.next().getContainerInfo();
                            if (containerInfo != null) {
                                if (containerInfo.getLogPb() == null) {
                                    containerInfo.setLogPb(new LogPbBean());
                                }
                                LogPbBean logPb = containerInfo.getLogPb();
                                Intrinsics.checkNotNull(logPb);
                                String imprId = logPb.getImprId();
                                if (imprId == null || StringsKt__StringsKt.isBlank(imprId)) {
                                    LogPbBean logPb2 = containerInfo.getLogPb();
                                    Intrinsics.checkNotNull(logPb2);
                                    logPb2.setImprId(aiStreamCommandData.getSearchId());
                                }
                                FlatFeedModelToListHelperKt.LJIIIIZZ(containerInfo).i = true;
                                for (FeedStructModel feedStructModel : containerInfo.getFlatList()) {
                                    feedStructModel.setLogPbBean(containerInfo.getLogPb());
                                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                                    String name = null;
                                    if (businessDataItem != null) {
                                        data2 = businessDataItem.getData();
                                    } else {
                                        data2 = null;
                                    }
                                    if ((data2 instanceof ISearchData) && data2 != null) {
                                        ISearchData iSearchData = (ISearchData) data2;
                                        int iIntValue = -1;
                                        if (iSearchData.getLayoutType() == -1) {
                                            Integer layoutType = feedStructModel.getLayoutType();
                                            if (layoutType != null) {
                                                iIntValue = layoutType.intValue();
                                            }
                                            iSearchData.setLayoutType(iIntValue);
                                        }
                                    }
                                    if (SearchTool.LJIIJJI()) {
                                        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                                        if (businessDataItem2 != null) {
                                            type = businessDataItem2.getType();
                                        } else {
                                            type = null;
                                        }
                                        if (!(data2 instanceof InterfaceC1204960hLv) && !(data2 instanceof C1207320hPj)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("SseSyncDataHandler businessDataItem data ");
                                            if (data2 != null) {
                                                name = data2.getClass().getName();
                                            }
                                            sb.append(name);
                                            sb.append(" data type [");
                                            sb.append(type);
                                            sb.append("] is not DynamicCardData or AiBaseCardInfo");
                                            throw new RuntimeException(StringBuilderCache.release(sb));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            });
            c0z4h.E(new InterfaceC1184650gpA() { // from class: X.0Yzg
                @Override // X.InterfaceC1184650gpA
                public final Executor LIZ() {
                    ExecutorService BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
                    Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
                    return BACKGROUND_EXECUTOR;
                }

                @Override // X.InterfaceC1184650gpA
                public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                    C1205890hNQ c1205890hNQ;
                    String enterFrom;
                    String str;
                    Fragment fragment;
                    SearchResultParam searchResultParam;
                    String searchFrom;
                    EnterMobParams enterMobParams;
                    CopyOnWriteArrayList<BusinessDataItem> businessData;
                    DynamicCardData dynamicCardData;
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(responseType, "responseType");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    if (!(result instanceof AiStreamCommandData)) {
                        return;
                    }
                    AiStreamCommandData aiStreamCommandData = (AiStreamCommandData) result;
                    if (aiStreamCommandData != null) {
                        aiStreamCommandData.setRequestParams(requestParams);
                    }
                    AiStreamCommandData aiStreamCommandData2 = (AiStreamCommandData) result;
                    int iLIZ = C0Z0R.LIZ(aiStreamCommandData2.getRequestParams());
                    CopyOnWriteArrayList<AiStreamCommand> data = aiStreamCommandData2.getData();
                    if (data != null) {
                        C1200530hEm c1200530hEm = c1200530hEmLIZ;
                        SearchAiSseDataHandleModule searchAiSseDataHandleModule = this;
                        Iterator<AiStreamCommand> it2 = data.iterator();
                        while (it2.hasNext()) {
                            AiStreamCommand next2 = it2.next();
                            next2.setDataToken(Integer.valueOf(iLIZ));
                            C898510Z6o containerInfo = next2.getContainerInfo();
                            if (containerInfo != null && (businessData = containerInfo.getBusinessData()) != null) {
                                Iterator<BusinessDataItem> it3 = businessData.iterator();
                                while (it3.hasNext()) {
                                    Object data2 = it3.next().getData();
                                    if ((data2 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data2) != null) {
                                        dynamicCardData.noDivider();
                                        dynamicCardData.setFromAI(true);
                                    }
                                }
                            }
                            C898510Z6o containerInfo2 = next2.getContainerInfo();
                            if (containerInfo2 != null) {
                                ItemMobParam.LJLIL.getClass();
                                ItemMobParam itemMobParam = new ItemMobParam();
                                String searchId = aiStreamCommandData2.getSearchId();
                                String str2 = "";
                                if (searchId == null) {
                                    searchId = "";
                                }
                                itemMobParam.LJIIL = searchId;
                                C1202560hI3 c1202560hI3Yk1 = c1200530hEm.Yk1();
                                if (c1202560hI3Yk1 == null || (enterMobParams = c1202560hI3Yk1.LIZ) == null || (enterFrom = enterMobParams.getEnterFrom()) == null) {
                                    enterFrom = "";
                                }
                                itemMobParam.LJII = enterFrom;
                                searchAiSseDataHandleModule.getClass();
                                Object obj2 = requestParams.get("keyword");
                                if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                                    str = "";
                                }
                                itemMobParam.LJFF = str;
                                IAwemeService iAwemeService = Reducer.LIZ;
                                C0ZHL c0zhlB0 = searchAiSseDataHandleModule.B0();
                                if (c0zhlB0 != null) {
                                    fragment = c0zhlB0.LIZIZ;
                                } else {
                                    fragment = null;
                                }
                                C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
                                if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null && (searchFrom = searchResultParam.getSearchFrom()) != null) {
                                    str2 = searchFrom;
                                }
                                Reducer.LIZ(containerInfo2, str2, aiStreamCommandData2.size(), itemMobParam);
                                containerInfo2.LJIIL();
                                C0YYD.LIZIZ(containerInfo2);
                            }
                            if (Intrinsics.areEqual(next2.getCmd(), "Append") && next2.getDisplay() != null) {
                                try {
                                    c1205890hNQ = (C1205890hNQ) C898070Z4w.LIZ.fromJson(next2.getDisplayStr(), C1205890hNQ.class);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.dat.SearchAiSseDataHandleModule$onAllModulesAttached$1", "the2", "java/lang/Exception", ProfileManager.VERSION);
                                    SearchTool.LIZLLL(e);
                                    SearchTool.LJIIL("SearchCommonCustomCrash", e);
                                    c1205890hNQ = null;
                                }
                                next2.setDisplayMsg(c1205890hNQ);
                            }
                        }
                    }
                }
            });
            c0z4h.E(new InterfaceC1197200h9P() { // from class: X.0hEJ
                @Override // X.InterfaceC1184650gpA
                public final Executor LIZ() {
                    Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
                    Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
                    return UI_THREAD_EXECUTOR;
                }

                @Override // X.InterfaceC1184650gpA
                public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                    Fragment fragment;
                    AiCardClientDataHolder aiCardClientDataHolderLJLIL;
                    C1201890hGy c1201890hGyLIZ;
                    C1200530hEm c1200530hEmLIZ2;
                    String conversationId;
                    AiConversationInfo aiConversationInfo;
                    AiConversationInfo aiConversationInfo2;
                    Fragment fragment2;
                    Object obj2;
                    String str;
                    String asString;
                    AiStreamCommand aiStreamCommand;
                    C898510Z6o containerInfo;
                    CopyOnWriteArrayList<BusinessDataItem> businessData;
                    BusinessDataItem businessDataItem;
                    JsonObject log;
                    JsonElement jsonElement;
                    C1202560hI3 c1202560hI3Yk1;
                    EnterMobParams enterMobParams;
                    FragmentActivity fragmentActivity;
                    FragmentActivity fragmentActivity2;
                    C1205140hMD c1205140hMD;
                    InterfaceC1203780hK1 interfaceC1203780hK1LJ;
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(responseType, "responseType");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    if (!(result instanceof AiStreamCommandData)) {
                        return;
                    }
                    SearchAiSseDataHandleModule searchAiSseDataHandleModule = this.LIZ;
                    AiStreamCommandData result2 = (AiStreamCommandData) result;
                    searchAiSseDataHandleModule.getClass();
                    Intrinsics.checkNotNullParameter(result2, "result");
                    C0ZHL c0zhlB0 = searchAiSseDataHandleModule.B0();
                    if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && C888150Ym2.LIZIZ(fragment) && requestType == RequestType.REFRESH) {
                        int iLIZ = C0Z0R.LIZ(result2.getRequestParams());
                        C0Z4V c0z4v = (C0Z4V) searchAiSseDataHandleModule.g.getValue();
                        String conversationId2 = null;
                        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                            aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iLIZ);
                        } else {
                            aiCardClientDataHolderLJLIL = null;
                        }
                        C0ZHL c0zhlB02 = searchAiSseDataHandleModule.B0();
                        if (c0zhlB02 != null && (fragmentActivity2 = c0zhlB02.LIZJ) != null) {
                            c1201890hGyLIZ = C0Z6S.LIZ(fragmentActivity2);
                        } else {
                            c1201890hGyLIZ = null;
                        }
                        C0ZHL c0zhlB03 = searchAiSseDataHandleModule.B0();
                        if (c0zhlB03 != null && (fragmentActivity = c0zhlB03.LIZJ) != null) {
                            c1200530hEmLIZ2 = C895680YyB.LIZ(fragmentActivity);
                        } else {
                            c1200530hEmLIZ2 = null;
                        }
                        String searchId = result2.getSearchId();
                        String str2 = "";
                        if (searchId == null) {
                            searchId = "";
                        }
                        if (aiCardClientDataHolderLJLIL != null) {
                            aiCardClientDataHolderLJLIL.c = searchId;
                            Map<String, Object> requestParams2 = result2.getRequestParams();
                            if (requestParams2 != null) {
                                obj2 = requestParams2.get("search_source");
                            } else {
                                obj2 = null;
                            }
                            if (obj2 instanceof String) {
                                str = (String) obj2;
                            } else {
                                str = null;
                            }
                            aiCardClientDataHolderLJLIL.o = str;
                            aiCardClientDataHolderLJLIL.LJII().setSearch_id(searchId);
                            AiStatusRecordInfo aiStatusRecordInfoLJII = aiCardClientDataHolderLJLIL.LJII();
                            String str3 = aiCardClientDataHolderLJLIL.o;
                            if (str3 == null) {
                                str3 = "";
                            }
                            aiStatusRecordInfoLJII.setSearch_source(str3);
                            if (c1200530hEmLIZ2 == null || (c1202560hI3Yk1 = c1200530hEmLIZ2.Yk1()) == null || (enterMobParams = c1202560hI3Yk1.LIZ) == null || (asString = enterMobParams.getEnterFrom()) == null || asString.length() == 0) {
                                CopyOnWriteArrayList<AiStreamCommand> data = result2.getData();
                                if (data != null && (aiStreamCommand = (AiStreamCommand) CollectionsKt___CollectionsKt.getOrNull(data, 0)) != null && (containerInfo = aiStreamCommand.getContainerInfo()) != null && (businessData = containerInfo.getBusinessData()) != null && (businessDataItem = (BusinessDataItem) CollectionsKt___CollectionsKt.getOrNull(businessData, 0)) != null && (log = businessDataItem.getLog()) != null && (jsonElement = log.get("enter_from")) != null) {
                                    asString = jsonElement.getAsString();
                                } else {
                                    asString = null;
                                }
                            }
                            AiStatusRecordInfo aiStatusRecordInfoLJII2 = aiCardClientDataHolderLJLIL.LJII();
                            if (asString == null) {
                                asString = "";
                            }
                            aiStatusRecordInfoLJII2.setEnter_from(asString);
                            AiStatusRecordInfo aiStatusRecordInfoLJII3 = aiCardClientDataHolderLJLIL.LJII();
                            String conversationId3 = result2.getConversationId();
                            if (conversationId3 != null) {
                                str2 = conversationId3;
                            }
                            aiStatusRecordInfoLJII3.setConversation_id(str2);
                        }
                        if (searchAiSseDataHandleModule.d.LIZ) {
                            C0ZHL c0zhlB04 = searchAiSseDataHandleModule.B0();
                            if (c0zhlB04 != null) {
                                fragment2 = c0zhlB04.LIZIZ;
                            } else {
                                fragment2 = null;
                            }
                            C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment2);
                            if (c880420YYzLIZ != null) {
                                c880420YYzLIZ.a = searchId;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" localId = ");
                        if (aiCardClientDataHolderLJLIL != null && (aiConversationInfo2 = aiCardClientDataHolderLJLIL.q) != null) {
                            conversationId = aiConversationInfo2.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        sb.append(conversationId);
                        sb.append("  resultId=");
                        sb.append(result2.getConversationId());
                        sb.append("  ");
                        StringBuilderCache.release(sb);
                        if (c1201890hGyLIZ != null) {
                            String conversationId4 = result2.getConversationId();
                            if (aiCardClientDataHolderLJLIL != null && (aiConversationInfo = aiCardClientDataHolderLJLIL.q) != null) {
                                conversationId2 = aiConversationInfo.getConversationId();
                            }
                            c1201890hGyLIZ.d = !Intrinsics.areEqual(conversationId4, conversationId2);
                        }
                        if (aiCardClientDataHolderLJLIL != null) {
                            AiConversationInfo aiConversationInfo3 = new AiConversationInfo();
                            aiConversationInfo3.setConversationId(result2.getConversationId());
                            aiConversationInfo3.setConversationRank(result2.getConversationRank());
                            aiCardClientDataHolderLJLIL.q = aiConversationInfo3;
                        }
                        AiContextViewModel aiContextViewModel = (AiContextViewModel) searchAiSseDataHandleModule.e.getValue();
                        if (aiContextViewModel != null) {
                            aiContextViewModel.dl1(true, result2);
                        }
                        C1203750hJy c1203750hJy = (C1203750hJy) searchAiSseDataHandleModule.f.getValue();
                        if (c1203750hJy != null) {
                            c1203750hJy.g.setValue(result2.getConversationId());
                        }
                    }
                }
            });
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 35));
        }
    }
}
