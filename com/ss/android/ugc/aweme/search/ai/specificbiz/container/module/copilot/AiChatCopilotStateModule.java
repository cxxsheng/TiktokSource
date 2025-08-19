package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot;

import X.C0Z0R;
import X.C0Z16;
import X.C0Z4H;
import X.C0Z4V;
import X.C0ZHD;
import X.C0ZHL;
import X.C1200500hEj;
import X.C1205140hMD;
import X.C1207350hPm;
import X.C1207510hQ2;
import X.C1208440hRX;
import X.C1209030hSU;
import X.C874120YAt;
import X.C884410Yg0;
import X.C896600Yzf;
import X.InterfaceC1184650gpA;
import X.InterfaceC1197140h9J;
import X.InterfaceC1203780hK1;
import X.InterfaceC1204950hLu;
import X.InterfaceC1205450hMi;
import X.InterfaceC1208490hRc;
import X.InterfaceC891850Ys0;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot.AiChatCopilotStateModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.copilot.SearchAiCopilotStateProvider;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.module.copilot.AiCopilotState;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiChatCopilotStateModule extends BaseModule implements InterfaceC1204950hLu, Observer<C0Z16> {
    public final C0ZHD d;
    public final Lazy e;
    public final Lazy f;

    public final SearchAiCopilotStateProvider J0() {
        return (SearchAiCopilotStateProvider) this.f.getValue();
    }

    public final AiContainerScene I0() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        C896600Yzf c896600Yzf;
        AiContainerScene aiContainerScene;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (c896600Yzf = (C896600Yzf) interfaceC891850Ys0.LLZLI(C896600Yzf.class)) != null && (aiContainerScene = c896600Yzf.LIZIZ) != null) {
                return aiContainerScene;
            }
        }
        return AiContainerScene.MAIN_BOT;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        Fragment fragment;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object next;
        C874120YAt c874120YAt2;
        Object next2;
        InterfaceC1205450hMi interfaceC1205450hMi;
        super.onDetach();
        C0ZHL c0zhlB02 = B0();
        Object obj = null;
        if (c0zhlB02 != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
            Iterator<T> it = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC891850Ys0)) {
                next2 = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
            if (interfaceC891850Ys0 != null && (interfaceC1205450hMi = (InterfaceC1205450hMi) interfaceC891850Ys0.LLZLI(InterfaceC1205450hMi.class)) != null) {
                interfaceC1205450hMi.LIZJ(this);
            }
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null && (fragment = c0zhlB03.LIZIZ) != null && (c0zhlB0 = B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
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
                c0z4h.LJJIIZI(fragment, this);
            }
        }
    }

    public final AiCardClientDataHolder K0(Map<String, Object> map) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        int iLIZ = C0Z0R.LIZ(map);
        C0Z4V c0z4v = (C0Z4V) this.e.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
            return interfaceC1203780hK1LJ.LJLIL(iLIZ);
        }
        return null;
    }

    public AiChatCopilotStateModule(C0ZHD moduleConfig) {
        Intrinsics.checkNotNullParameter(moduleConfig, "moduleConfig");
        this.d = moduleConfig;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 678));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 679));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Map<String, Object> map;
        C1207510hQ2 c1207510hQ2;
        C1207510hQ2 c1207510hQ22;
        C0Z16 c0z16 = (C0Z16) obj;
        String str = null;
        if (c0z16 != null && (map = c0z16.LIZLLL) != null) {
            int i = C884410Yg0.LIZ[c0z16.LIZIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    SearchAiCopilotStateProvider searchAiCopilotStateProviderJ0 = J0();
                    AiCardClientDataHolder aiCardClientDataHolderK0 = K0(map);
                    if (aiCardClientDataHolderK0 != null && (c1207510hQ22 = aiCardClientDataHolderK0.g) != null) {
                        str = c1207510hQ22.LIZIZ;
                    }
                    searchAiCopilotStateProviderJ0.LJIIIIZZ(new C1209030hSU(C1207350hPm.LIZ(I0()), AiCopilotState.HIDE, null, null, 60), str);
                    return;
                }
                return;
            }
            AiCardClientDataHolder aiCardClientDataHolderK02 = K0(map);
            if (aiCardClientDataHolderK02 != null && aiCardClientDataHolderK02.E) {
                return;
            }
            SearchAiCopilotStateProvider searchAiCopilotStateProviderJ02 = J0();
            AiCardClientDataHolder aiCardClientDataHolderK03 = K0(map);
            if (aiCardClientDataHolderK03 != null && (c1207510hQ2 = aiCardClientDataHolderK03.g) != null) {
                str = c1207510hQ2.LIZIZ;
            }
            searchAiCopilotStateProviderJ02.LJIIIIZZ(new C1209030hSU("", AiCopilotState.UNKNOWN, null, null, 60), str);
            return;
        }
        C1200500hEj.LJII("AiCopilotState", "AiChatCopilotStateModule onNetworkStateChange requestParams is null");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        InterfaceC1205450hMi interfaceC1205450hMi;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C1200500hEj.LJII("AiCopilotState", "AiChatCopilotStateModule onAllModulesAttached");
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.f(InterfaceC1208490hRc.class, new ALambdaS857S0100000_26(this, 680));
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC1197140h9J)) {
            next2 = null;
        }
        C0Z4H c0z4h = (C0Z4H) next2;
        if (c0z4h != null) {
            c0z4h.E(new InterfaceC1184650gpA() { // from class: X.0hPZ
                @Override // X.InterfaceC1184650gpA
                public final Executor LIZ() {
                    Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
                    Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
                    return UI_THREAD_EXECUTOR;
                }

                @Override // X.InterfaceC1184650gpA
                public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                    String searchId;
                    CopyOnWriteArrayList<AiStreamCommand> data;
                    FeedStructModel struct;
                    CopyOnWriteArrayList<FeedStructModel> children;
                    String cardTypeName;
                    Object data2;
                    String rawData;
                    Object data3;
                    DynamicCardData dynamicCardData;
                    List<String> byteSyncData;
                    List<C1205890hNQ> listLIZIZ;
                    DynamicPatch dynamicPatch;
                    String cardTypeName2;
                    String cardTypeName3;
                    String cardTypeName4;
                    Object data4;
                    C1208130hR2 c1208130hR2LIZLLL;
                    C1207210hPY c1207210hPY;
                    List<C1205890hNQ> listLIZIZ2;
                    CopyOnWriteArrayList<AiStreamCommand> data5;
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(responseType, "responseType");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    if (!(result instanceof AiStreamCommandData)) {
                        return;
                    }
                    AiChatCopilotStateModule aiChatCopilotStateModule = this.LIZ;
                    AiStreamCommandData aiStreamCommandData = (AiStreamCommandData) result;
                    SearchAiCopilotStateProvider searchAiCopilotStateProviderJ0 = aiChatCopilotStateModule.J0();
                    String searchId2 = null;
                    if (aiStreamCommandData != null) {
                        searchId = aiStreamCommandData.getSearchId();
                    } else {
                        searchId = null;
                    }
                    C1208440hRX c1208440hRXLIZIZ = searchAiCopilotStateProviderJ0.LIZIZ(searchId);
                    if (c1208440hRXLIZIZ == null) {
                        c1208440hRXLIZIZ = new C1208440hRX();
                    }
                    boolean z = false;
                    if (aiStreamCommandData != null && (data = aiStreamCommandData.getData()) != null) {
                        Iterator<AiStreamCommand> it3 = data.iterator();
                        while (it3.hasNext()) {
                            AiStreamCommand next5 = it3.next();
                            if ((Intrinsics.areEqual(next5.getCmd(), "NewCard") || Intrinsics.areEqual(next5.getCmd(), "Replace")) && c1208440hRXLIZIZ.LIZ() == null) {
                                C898510Z6o containerInfo = next5.getContainerInfo();
                                if (containerInfo != null && (struct = containerInfo.getStruct()) != null && (children = struct.getChildren()) != null) {
                                    Iterator<FeedStructModel> it4 = children.iterator();
                                    while (it4.hasNext()) {
                                        FeedStructModel next6 = it4.next();
                                        RenderInfoItem renderInfoItem = next6.getRenderInfoItem();
                                        if (renderInfoItem != null) {
                                            cardTypeName = renderInfoItem.getCardTypeName();
                                        } else {
                                            cardTypeName = null;
                                        }
                                        if (!Intrinsics.areEqual(cardTypeName, "ai_chat_message")) {
                                            RenderInfoItem renderInfoItem2 = next6.getRenderInfoItem();
                                            if (renderInfoItem2 != null) {
                                                cardTypeName2 = renderInfoItem2.getCardTypeName();
                                            } else {
                                                cardTypeName2 = null;
                                            }
                                            if (!Intrinsics.areEqual(cardTypeName2, "ai_chat_message_lynx")) {
                                                RenderInfoItem renderInfoItem3 = next6.getRenderInfoItem();
                                                if (renderInfoItem3 != null) {
                                                    cardTypeName3 = renderInfoItem3.getCardTypeName();
                                                } else {
                                                    cardTypeName3 = null;
                                                }
                                                if (!Intrinsics.areEqual(cardTypeName3, "ai_chat_cot")) {
                                                    RenderInfoItem renderInfoItem4 = next6.getRenderInfoItem();
                                                    if (renderInfoItem4 != null) {
                                                        cardTypeName4 = renderInfoItem4.getCardTypeName();
                                                    } else {
                                                        cardTypeName4 = null;
                                                    }
                                                    if (Intrinsics.areEqual(cardTypeName4, "ai_chat_message_na")) {
                                                        BusinessDataItem businessDataItem = next6.getBusinessDataItem();
                                                        if (businessDataItem != null) {
                                                            data4 = businessDataItem.getData();
                                                        } else {
                                                            data4 = null;
                                                        }
                                                        if ((data4 instanceof C1207210hPY) && (c1207210hPY = (C1207210hPY) data4) != null) {
                                                            c1208130hR2LIZLLL = c1207210hPY.LIZLLL();
                                                        } else {
                                                            c1208130hR2LIZLLL = null;
                                                        }
                                                        c1208440hRXLIZIZ.LIZJ(c1208130hR2LIZLLL);
                                                        z = true;
                                                    }
                                                }
                                            }
                                        }
                                        BusinessDataItem businessDataItem2 = next6.getBusinessDataItem();
                                        if (businessDataItem2 != null) {
                                            data2 = businessDataItem2.getData();
                                        } else {
                                            data2 = null;
                                        }
                                        if (!(data2 instanceof DynamicCardData) || (dynamicPatch = (DynamicPatch) data2) == null || (rawData = dynamicPatch.getRawData()) == null) {
                                            rawData = "";
                                        }
                                        c1208440hRXLIZIZ.LIZJ((C1208130hR2) C1207600hQB.LIZIZ(rawData, C1208130hR2.class));
                                        BusinessDataItem businessDataItem3 = next6.getBusinessDataItem();
                                        if (businessDataItem3 != null) {
                                            data3 = businessDataItem3.getData();
                                        } else {
                                            data3 = null;
                                        }
                                        if ((data3 instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data3) != null && (byteSyncData = dynamicCardData.getByteSyncData()) != null && (listLIZIZ = c1208440hRXLIZIZ.LIZIZ()) != null) {
                                            listLIZIZ.addAll(C0Z0Y.LIZ(byteSyncData));
                                        }
                                        z = true;
                                    }
                                }
                            } else if (Intrinsics.areEqual(next5.getCmd(), "Append") && (listLIZIZ2 = c1208440hRXLIZIZ.LIZIZ()) != null && (data5 = aiStreamCommandData.getData()) != null) {
                                ArrayList arrayList = new ArrayList();
                                Iterator<AiStreamCommand> it5 = data5.iterator();
                                while (it5.hasNext()) {
                                    C1205890hNQ displayMsg = it5.next().getDisplayMsg();
                                    if (displayMsg != null) {
                                        arrayList.add(displayMsg);
                                    }
                                }
                                listLIZIZ2.addAll(arrayList);
                                z = true;
                            }
                        }
                        if (z) {
                            SearchAiCopilotStateProvider searchAiCopilotStateProviderJ02 = aiChatCopilotStateModule.J0();
                            if (aiStreamCommandData != null) {
                                searchId2 = aiStreamCommandData.getSearchId();
                            }
                            searchAiCopilotStateProviderJ02.LJIIJ(searchId2, c1208440hRXLIZIZ);
                        }
                    }
                }
            });
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof InterfaceC891850Ys0)) {
            next3 = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) next3;
        if (interfaceC891850Ys02 != null && (interfaceC1205450hMi = (InterfaceC1205450hMi) interfaceC891850Ys02.LLZLI(InterfaceC1205450hMi.class)) != null) {
            interfaceC1205450hMi.LJ(this);
        }
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof InterfaceC1197140h9J) {
            obj = next4;
        }
        C0Z4H c0z4h2 = (C0Z4H) obj;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, this);
        }
    }

    @Override // X.InterfaceC1204950hLu
    public final void LJLJJI(String str, AiStreamState aiStreamState) {
        C1208440hRX c1208440hRXLIZIZ = J0().LIZIZ(str);
        if (str != null && c1208440hRXLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AiChatCopilotStateModule: streamStateChange, update copilot state searchId=");
            sb.append(str);
            sb.append(" streamState=");
            sb.append(aiStreamState);
            C1200500hEj.LJII("AiCopilotState", StringBuilderCache.release(sb));
            J0().LJIIJ(str, c1208440hRXLIZIZ);
        }
    }
}
