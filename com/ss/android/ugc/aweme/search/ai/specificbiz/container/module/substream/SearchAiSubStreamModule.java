package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.substream;

import X.C099T;
import X.C0ZHL;
import X.C1172030gUo;
import X.C1189230gwY;
import X.C1189240gwZ;
import X.C1189250gwa;
import X.C1197280h9X;
import X.C1197310h9a;
import X.C1200360hEV;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1201850hGu;
import X.C1202560hI3;
import X.C874120YAt;
import X.C895680YyB;
import X.C898070Z4w;
import X.InterfaceC1197140h9J;
import X.InterfaceC1197200h9P;
import X.InterfaceC1197230h9S;
import Y.AObjectS159S0100000_21;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandArgs;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBoundingBox;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiSubRequestEvent;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiSubStreamModule extends BaseModule implements InterfaceC1197230h9S {
    public SearchAiSubRequestEvent d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, CameraPositionConfigMaxFrameSize.DEFAULT));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 767));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        RequestParamsModule requestParamsModule;
        Object next;
        SseBaseApiNetworkModule sseBaseApiNetworkModuleLJIIJ;
        ?? next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Iterator it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            requestParamsModule = null;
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
        if (!(next instanceof InterfaceC1197140h9J)) {
            next = null;
        }
        InterfaceC1197140h9J interfaceC1197140h9J = (InterfaceC1197140h9J) next;
        if (interfaceC1197140h9J != null) {
            sseBaseApiNetworkModuleLJIIJ = interfaceC1197140h9J.LJIIJ();
            interfaceC1197140h9J.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(sseBaseApiNetworkModuleLJIIJ, 334));
            if (sseBaseApiNetworkModuleLJIIJ != null) {
                sseBaseApiNetworkModuleLJIIJ.LLJJJ(moduleContext.LIZIZ, new Observer() { // from class: X.0hM4
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Fragment fragment;
                        C0Z4V c0z4vLIZ;
                        C1205140hMD c1205140hMD;
                        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
                        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
                        Object obj2;
                        AiStreamCommandData aiStreamCommandData;
                        CopyOnWriteArrayList<AiStreamCommand> data;
                        T next3;
                        String id;
                        C0Z16 c0z16 = (C0Z16) obj;
                        int iLIZ = C0Z0R.LIZ(c0z16.LIZLLL);
                        C0ZHL c0zhlB0 = this.a.B0();
                        T t2 = null;
                        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iLIZ)) != null) {
                            if (aiCardClientDataHolderLJLIL.a < 0) {
                                Lazy lazy = SearchTool.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("try find data holder token=");
                                sb.append(iLIZ);
                                sb.append(" fail, found token=");
                                sb.append(aiCardClientDataHolderLJLIL.a);
                                SearchTool.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            C1184720gpH<?> c1184720gpH = c0z16.LJI;
                            if (c1184720gpH != null) {
                                obj2 = c1184720gpH.LIZIZ;
                            } else {
                                obj2 = null;
                            }
                            if (!(obj2 instanceof AiStreamCommandData) || (aiStreamCommandData = (AiStreamCommandData) obj2) == null || (data = aiStreamCommandData.getData()) == null) {
                                return;
                            }
                            C0ZHL c0zhl = moduleContext;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<AiStreamCommand> it2 = data.iterator();
                            while (it2.hasNext()) {
                                AiStreamCommand next4 = it2.next();
                                AiStreamCommandArgs args = next4.getArgs();
                                if (args != null) {
                                    id = args.getId();
                                } else {
                                    id = null;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("handleCommand: ");
                                sb2.append(next4.getCmd());
                                sb2.append(", id=");
                                sb2.append(id);
                                C1200500hEj.LIZIZ("SearchAiSubStreamModule", StringBuilderCache.release(sb2));
                                if (Intrinsics.areEqual(next4.getCmd(), "Append") && next4.getDisplay() != null && id != null) {
                                    List list = (List) C1205110hMA.LIZ(aiCardClientDataHolderLJLIL.LJIIIIZZ(), id, AFLambdaS300S0000000_4.get$arr$(868));
                                    String displayStr = next4.getDisplayStr();
                                    if (displayStr == null) {
                                        displayStr = "";
                                    }
                                    list.add(displayStr);
                                    List list2 = (List) C1205110hMA.LIZ(linkedHashMap, id, AFLambdaS324S0000000_26.get$arr$(635));
                                    Intrinsics.checkNotNull(next4);
                                    list2.add(next4);
                                }
                            }
                            Iterator<T> it3 = c0zhl.LIZLLL.LIZIZ().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next3 = it3.next();
                                    if (next3 instanceof InterfaceC1205100hM9) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            if (next3 instanceof InterfaceC1205100hM9) {
                                t2 = next3;
                            }
                            InterfaceC1205100hM9 interfaceC1205100hM9 = (InterfaceC1205100hM9) t2;
                            if (interfaceC1205100hM9 == null) {
                                return;
                            }
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                interfaceC1205100hM9.LLZ(aiCardClientDataHolderLJLIL, (String) entry.getKey(), (List) entry.getValue(), false);
                            }
                        }
                    }
                });
                sseBaseApiNetworkModuleLJIIJ.G(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 143));
                sseBaseApiNetworkModuleLJIIJ.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 144));
                sseBaseApiNetworkModuleLJIIJ.E(new InterfaceC1197200h9P() { // from class: X.0h9Q
                    @Override // X.InterfaceC1184650gpA
                    public final Executor LIZ() {
                        Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
                        Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
                        return UI_THREAD_EXECUTOR;
                    }

                    @Override // X.InterfaceC1184650gpA
                    public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                        AiContextViewModel aiContextViewModel;
                        Intrinsics.checkNotNullParameter(requestType, "requestType");
                        Intrinsics.checkNotNullParameter(responseType, "responseType");
                        Intrinsics.checkNotNullParameter(result, "result");
                        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                        if ((result instanceof AiStreamCommandData) && (aiContextViewModel = (AiContextViewModel) this.LIZ.f.getValue()) != null) {
                            aiContextViewModel.dl1(false, (AiStreamCommandData) result);
                        }
                    }
                });
            }
        } else {
            sseBaseApiNetworkModuleLJIIJ = null;
        }
        Iterator it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C1197310h9a) {
                    break;
                }
            } else {
                next2 = 0;
                break;
            }
        }
        if (next2 instanceof C1197310h9a) {
            requestParamsModule = next2;
        }
        RequestParamsModule requestParamsModule2 = requestParamsModule;
        if (requestParamsModule2 != null && sseBaseApiNetworkModuleLJIIJ != null) {
            sseBaseApiNetworkModuleLJIIJ.LJLJJL(requestParamsModule2);
        }
    }

    @Override // X.InterfaceC1197230h9S
    public final void u0(AiCardClientDataHolder dataHolder, Map<String, Object> params) {
        String enterFrom;
        String enterFromSecond;
        C1189230gwY c1189230gwY;
        C874120YAt c874120YAt;
        Object next;
        SseBaseApiNetworkModule sseBaseApiNetworkModuleLJIIJ;
        Map mapYk1;
        Object data;
        SearchAiQueryData searchAiQueryData;
        AiQueryBubbleInfo bubbleInfo;
        AiQueryBoundingBox boundingBox;
        Object objCreateFailure;
        BusinessDataItem businessDataItem;
        FragmentActivity fragmentActivity;
        C1200530hEm c1200530hEmLIZ;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        FragmentActivity fragmentActivity2;
        C1200530hEm c1200530hEmLIZ2;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subRequest start ");
        sb.append(dataHolder.c);
        sb.append(" - ");
        sb.append(params);
        C1200500hEj.LIZIZ("SearchAiSubStreamModule", StringBuilderCache.release(sb));
        C1189240gwZ c1189240gwZ = InterfaceC1197140h9J.A1;
        int i = dataHolder.a;
        String str = dataHolder.b.LJIILJJIL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 == null || (fragmentActivity2 = c0zhlB0.LIZJ) == null || (c1200530hEmLIZ2 = C895680YyB.LIZ(fragmentActivity2)) == null || (c1202560hI3Yk12 = c1200530hEmLIZ2.Yk1()) == null || (enterMobParams2 = c1202560hI3Yk12.LIZ) == null || (enterFrom = enterMobParams2.getEnterFrom()) == null) {
            enterFrom = "";
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (c1200530hEmLIZ = C895680YyB.LIZ(fragmentActivity)) != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFromSecond = enterMobParams.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        C1200360hEV c1200360hEV = dataHolder.b.LJ;
        if (C099T.LIZ()) {
            C1201850hGu.a.getClass();
            boolean zBl1 = C1201850hGu.bl1();
            SearchAiDeepThinkConfigSettings.LIZ.getClass();
            String strLJI = SearchAiDeepThinkConfigSettings.LIZ().LJI();
            if (strLJI != null) {
                str2 = strLJI;
            }
            c1189230gwY = new C1189230gwY(zBl1, str2, C1201850hGu.al1());
        } else {
            c1189230gwY = null;
        }
        C1189250gwa c1189250gwa = new C1189250gwa(i, str, null, enterFrom, null, null, false, null, enterFromSecond, c1200360hEV, c1189230gwY, null, 2272);
        c1189240gwZ.getClass();
        params.putAll(C1189240gwZ.LIZ(c1189250gwa));
        SearchAiSubRequestEvent searchAiSubRequestEvent = new SearchAiSubRequestEvent();
        long jCurrentTimeMillis = System.currentTimeMillis();
        searchAiSubRequestEvent.LJJIFFI = jCurrentTimeMillis;
        searchAiSubRequestEvent.LJJI("request_time", String.valueOf(jCurrentTimeMillis));
        searchAiSubRequestEvent.LJJ(params, true);
        this.d = searchAiSubRequestEvent;
        params.put("_client_request_rank", Integer.valueOf(dataHolder.a));
        if (C1197280h9X.LIZ[dataHolder.b.LIZIZ.ordinal()] == 1) {
            FeedStructModel feedStructModel = dataHolder.f;
            if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null && (bubbleInfo = searchAiQueryData.getBubbleInfo()) != null && (boundingBox = bubbleInfo.getBoundingBox()) != null) {
                try {
                    params.put("bounding_box", C898070Z4w.LIZ.toJson(boundingBox));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.substream.sea326", "subre", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        params.put("cursor", 1);
        AiContextViewModel aiContextViewModel = (AiContextViewModel) this.f.getValue();
        if (aiContextViewModel != null && (mapYk1 = aiContextViewModel.Yk1(dataHolder, false)) != null) {
            params.putAll(mapYk1);
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null && (c874120YAt = c0zhlB03.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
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
            InterfaceC1197140h9J interfaceC1197140h9J = (InterfaceC1197140h9J) obj;
            if (interfaceC1197140h9J != null && (sseBaseApiNetworkModuleLJIIJ = interfaceC1197140h9J.LJIIJ()) != null) {
                sseBaseApiNetworkModuleLJIIJ.K0(new C1172030gUo(SearchRequestTrigger.AI_REFRESH).LIZIZ(), params);
            }
        }
    }
}
