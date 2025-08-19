package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import X.C0Z4H;
import X.C0Z4V;
import X.C0ZHL;
import X.C1197360h9f;
import X.C1200890hFM;
import X.C1201970hH6;
import X.C1203130hIy;
import X.C1203760hJz;
import X.C1205140hMD;
import X.C1205590hMw;
import X.C857303Gm;
import X.C874120YAt;
import X.C894450YwC;
import X.C897600Z3b;
import X.C897820Z3x;
import X.C898510Z6o;
import X.InterfaceC1197140h9J;
import X.InterfaceC1197340h9d;
import X.InterfaceC1200350hEU;
import X.InterfaceC1203780hK1;
import X.InterfaceC1203970hKK;
import X.InterfaceC1204510hLC;
import X.InterfaceC1204910hLq;
import X.InterfaceC1204940hLt;
import X.InterfaceC1205100hM9;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC897020Z0v;
import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.ResetScene;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold.FoldStatus;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.SearchAiKeepLiveStructGenerate;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class SearchAiCommandHandleViewModule extends BaseModule implements InterfaceC1205100hM9 {
    public final C897600Z3b d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.InterfaceC1205100hM9
    public final C897600Z3b getConfig() {
        return this.d;
    }

    public final C0Z4V I0() {
        return (C0Z4V) this.f.getValue();
    }

    public final SearchAiStreamControlManageVM L0() {
        return (SearchAiStreamControlManageVM) this.e.getValue();
    }

    public final InterfaceC1203780hK1 J0() {
        C1205140hMD c1205140hMD;
        C0Z4V c0z4vI0 = I0();
        if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null) {
            return c1205140hMD.LJ();
        }
        return null;
    }

    public final C898510Z6o K0() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887880Ylb) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        if (interfaceC887880Ylb == null) {
            return null;
        }
        return interfaceC887880Ylb.h();
    }

    public SearchAiCommandHandleViewModule(C897600Z3b config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 705));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 703));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 704));
    }

    public static void N0(List list) {
        if (SearchTool.LJIIJJI()) {
            try {
                StringBuilder sb = new StringBuilder();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AiStreamCommand aiStreamCommand = (AiStreamCommand) it.next();
                    AnswerUtilsKt.LJIILIIL(aiStreamCommand.getDisplay(), sb);
                    if (AnswerUtilsKt.LIZIZ(aiStreamCommand.getDisplay())) {
                        sb.append("is_end");
                    }
                    sb.append("\n");
                }
                Lazy lazy = SearchTool.LIZ;
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                SearchTool.LIZIZ(string);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.fee36.SearchAiCommandHandleViewModule", "sdei", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.InterfaceC1205100hM9
    public final void LLIIII(AiStreamCommand command) {
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        Intrinsics.checkNotNullParameter(command, "command");
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = L0();
        if (searchAiStreamControlManageVML0 != null) {
            searchAiStreamControlManageVML0.al1(command);
        }
        Integer dataToken = command.getDataToken();
        C1205140hMD c1205140hMD2 = null;
        if (dataToken != null) {
            int iIntValue = dataToken.intValue();
            C0Z4V c0z4vI0 = I0();
            if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iIntValue);
            } else {
                aiCardClientDataHolderLJLIL = null;
            }
        } else {
            aiCardClientDataHolderLJLIL = null;
        }
        SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
        C898510Z6o c898510Z6oK0 = K0();
        C0Z4V c0z4vI02 = I0();
        if (c0z4vI02 != null) {
            c1205140hMD2 = c0z4vI02.b;
        }
        searchAiKeepLiveStructGenerate.LIZJ(command, aiCardClientDataHolderLJLIL, c898510Z6oK0, c1205140hMD2, this.d, true);
        SearchAiStreamControlManageVM searchAiStreamControlManageVML02 = L0();
        if (searchAiStreamControlManageVML02 != null) {
            searchAiStreamControlManageVML02.Zk1(command);
        }
    }

    @Override // X.InterfaceC1205100hM9
    public final boolean LLILLL(AiStreamCommand command) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(command, "command");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = L0();
        if (searchAiStreamControlManageVML0 != null) {
            searchAiStreamControlManageVML0.al1(command);
        }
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
            if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                C897820Z3x.LIZ(recyclerViewAbstractE, interfaceC891850Ys0.LJJIJL(), new ALambdaS249S0300000_26(this, command, booleanRef, 18));
            }
        }
        return booleanRef.element;
    }

    @Override // X.InterfaceC1205100hM9
    public final void h0(AiStreamCommand command) {
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        Intrinsics.checkNotNullParameter(command, "command");
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = L0();
        if (searchAiStreamControlManageVML0 != null) {
            searchAiStreamControlManageVML0.al1(command);
        }
        Integer dataToken = command.getDataToken();
        C1205140hMD c1205140hMD2 = null;
        if (dataToken != null) {
            int iIntValue = dataToken.intValue();
            C0Z4V c0z4vI0 = I0();
            if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(iIntValue);
            } else {
                aiCardClientDataHolderLJLIL = null;
            }
        } else {
            aiCardClientDataHolderLJLIL = null;
        }
        SearchAiKeepLiveStructGenerate searchAiKeepLiveStructGenerate = SearchAiKeepLiveStructGenerate.LIZIZ;
        C898510Z6o c898510Z6oK0 = K0();
        C0Z4V c0z4vI02 = I0();
        if (c0z4vI02 != null) {
            c1205140hMD2 = c0z4vI02.b;
        }
        searchAiKeepLiveStructGenerate.LIZLLL(command, aiCardClientDataHolderLJLIL, c898510Z6oK0, c1205140hMD2, this.d, true);
        SearchAiStreamControlManageVM searchAiStreamControlManageVML02 = L0();
        if (searchAiStreamControlManageVML02 != null) {
            searchAiStreamControlManageVML02.Zk1(command);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        NextLiveData<C1201970hH6> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        NextLiveData<C1200890hFM> nextLiveData3;
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = L0();
        if (searchAiStreamControlManageVML0 != null && (mutableLiveData2 = searchAiStreamControlManageVML0.g) != null) {
            mutableLiveData2.observe(moduleContext.LIZIZ, new C857303Gm(new ALambdaS910S0100000_26(this, 350)));
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVML02 = L0();
        if (searchAiStreamControlManageVML02 != null && (mutableLiveData = searchAiStreamControlManageVML02.h) != null) {
            mutableLiveData.observe(moduleContext.LIZIZ, new C857303Gm(new ALambdaS499S0200000_26(this, moduleContext, 54)));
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
        if (!(next instanceof InterfaceC1197140h9J)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(moduleContext, this, 10));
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
        InterfaceC897020Z0v interfaceC897020Z0v = (InterfaceC897020Z0v) next2;
        if (interfaceC897020Z0v != null) {
            interfaceC897020Z0v.G(moduleContext.LIZIZ, new AObjectS82S0200000_26(moduleContext, this, 11));
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC1197140h9J) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof InterfaceC1197140h9J)) {
            next3 = null;
        }
        InterfaceC897020Z0v interfaceC897020Z0v2 = (InterfaceC897020Z0v) next3;
        if (interfaceC897020Z0v2 != null) {
            interfaceC897020Z0v2.LLJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 134));
        }
        C1203130hIy c1203130hIy = (C1203130hIy) this.g.getValue();
        if (c1203130hIy != null && (nextLiveData3 = c1203130hIy.a) != null) {
            nextLiveData3.observe(moduleContext.LIZIZ, new C857303Gm(new ALambdaS910S0100000_26(this, 351)));
        }
        C1203130hIy c1203130hIy2 = (C1203130hIy) this.g.getValue();
        if (c1203130hIy2 != null && (nextLiveData2 = c1203130hIy2.b) != null) {
            nextLiveData2.observe(moduleContext.LIZIZ, new C857303Gm(new ALambdaS910S0100000_26(this, 352)));
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVML03 = L0();
        if (searchAiStreamControlManageVML03 != null && (nextLiveData = searchAiStreamControlManageVML03.a) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C857303Gm(new ALambdaS499S0200000_26(this, moduleContext, 55)));
        }
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof InterfaceC1204940hLt) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof InterfaceC1204940hLt) {
            obj = next4;
        }
        InterfaceC1204940hLt interfaceC1204940hLt = (InterfaceC1204940hLt) obj;
        if (interfaceC1204940hLt != null) {
            interfaceC1204940hLt.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee  */
    @Override // X.InterfaceC1205100hM9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLZ(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r10, java.lang.String r11, java.util.List<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview.SearchAiCommandHandleViewModule.LLZ(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder, java.lang.String, java.util.List, boolean):void");
    }

    public final void M0(int i, String str, Map map, boolean z) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        Object data;
        C874120YAt c874120YAt;
        Object next;
        C874120YAt c874120YAt2;
        Object next2;
        SearchAiStreamViewModel searchAiStreamViewModelDl1;
        C874120YAt c874120YAt3;
        Object next3;
        BusinessDataItem businessDataItem;
        C898510Z6o c898510Z6oK0;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        String str2 = str;
        C0Z4V c0z4vI0 = I0();
        if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(i)) != null) {
            FeedStructModel feedStructModel = aiCardClientDataHolderLJLIL.h;
            if (feedStructModel != null && (c898510Z6oK0 = K0()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oK0)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.LJIILL(feedStructModel);
            }
            aiCardClientDataHolderLJLIL.h = null;
            aiCardClientDataHolderLJLIL.i = null;
            aiCardClientDataHolderLJLIL.LJIIIIZZ().clear();
            C1203760hJz.LIZIZ();
            FeedStructModel feedStructModel2 = aiCardClientDataHolderLJLIL.f;
            if (feedStructModel2 != null && (businessDataItem = feedStructModel2.getBusinessDataItem()) != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if (data instanceof SearchAiQueryData) {
                SearchAiQueryData searchAiQueryData = (SearchAiQueryData) data;
                AiQueryBubbleInfo bubbleInfo = searchAiQueryData.getBubbleInfo();
                if (bubbleInfo != null) {
                    bubbleInfo.setBoundingBox(null);
                }
                AiQueryBubbleInfo bubbleInfo2 = searchAiQueryData.getBubbleInfo();
                if (bubbleInfo2 != null) {
                    bubbleInfo2.setAppendQueryInfo(null);
                }
                AiQueryBubbleInfo bubbleInfo3 = searchAiQueryData.getBubbleInfo();
                if (bubbleInfo3 != null) {
                    bubbleInfo3.setNeedImageAnimation(false);
                }
            }
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (c874120YAt3 = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt3.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3 instanceof InterfaceC1203970hKK) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                if (!(next3 instanceof InterfaceC1203970hKK)) {
                    next3 = null;
                }
                InterfaceC1203970hKK interfaceC1203970hKK = (InterfaceC1203970hKK) next3;
                if (interfaceC1203970hKK != null) {
                    interfaceC1203970hKK.LLLZZIL(aiCardClientDataHolderLJLIL);
                }
            }
            SearchAiStreamControlManageVM searchAiStreamControlManageVML0 = L0();
            if (searchAiStreamControlManageVML0 != null) {
                searchAiStreamControlManageVML0.fl1(aiCardClientDataHolderLJLIL.c);
            }
            SearchAiStreamControlManageVM searchAiStreamControlManageVML02 = L0();
            if (searchAiStreamControlManageVML02 != null && (searchAiStreamViewModelDl1 = searchAiStreamControlManageVML02.dl1()) != null) {
                searchAiStreamViewModelDl1.al1(Integer.valueOf(aiCardClientDataHolderLJLIL.a));
            }
            aiCardClientDataHolderLJLIL.d = aiCardClientDataHolderLJLIL.c;
            aiCardClientDataHolderLJLIL.h = null;
            aiCardClientDataHolderLJLIL.i = null;
            aiCardClientDataHolderLJLIL.u = false;
            aiCardClientDataHolderLJLIL.j = null;
            aiCardClientDataHolderLJLIL.LJI().clear();
            aiCardClientDataHolderLJLIL.LJIIIIZZ().clear();
            ((Map) aiCardClientDataHolderLJLIL.z.getValue()).clear();
            aiCardClientDataHolderLJLIL.B = false;
            aiCardClientDataHolderLJLIL.r = false;
            ((Map) aiCardClientDataHolderLJLIL.G.getValue()).clear();
            ((Map) aiCardClientDataHolderLJLIL.H.getValue()).clear();
            ((Map) aiCardClientDataHolderLJLIL.y.getValue()).clear();
            ((Map) aiCardClientDataHolderLJLIL.I.getValue()).clear();
            aiCardClientDataHolderLJLIL.LIZLLL().clear();
            aiCardClientDataHolderLJLIL.l = FoldStatus.UNFOLD;
            C1205590hMw c1205590hMwLIZIZ = aiCardClientDataHolderLJLIL.LIZIZ();
            c1205590hMwLIZIZ.LIZIZ = false;
            c1205590hMwLIZIZ.LIZ = new AiStatusRecordInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, 0, null, null, null, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, 0L, 0L, 0L, 0, "", 0L, 0L, 0L, 0, "", 0L, 0L, 0, 0, 0, 0, 0, 0, null, "", 0, null, 1, 0, false, 0L, 0L, 0L, 0L, 0L, new HashMap(), new HashMap(), new HashMap(), null, null, null);
            c1205590hMwLIZIZ.LIZJ.clear();
            aiCardClientDataHolderLJLIL.f12005m = System.currentTimeMillis();
            aiCardClientDataHolderLJLIL.n = QueryState.LOADING;
            aiCardClientDataHolderLJLIL.s = null;
            ((Map) aiCardClientDataHolderLJLIL.A.getValue()).clear();
            aiCardClientDataHolderLJLIL.C = false;
            aiCardClientDataHolderLJLIL.E = false;
            aiCardClientDataHolderLJLIL.M = null;
            aiCardClientDataHolderLJLIL.F = -1;
            Iterator<T> it2 = aiCardClientDataHolderLJLIL.LIZJ().iterator();
            while (it2.hasNext()) {
                ((InterfaceC1204910hLq) it2.next()).LJI(ResetScene.DATA_HOLDER, map);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1205590hMw c1205590hMwLIZIZ2 = aiCardClientDataHolderLJLIL.LIZIZ();
            if (c1205590hMwLIZIZ2 != null) {
                c1205590hMwLIZIZ2.LJIIIIZZ = Long.valueOf(jCurrentTimeMillis);
            }
            AiStatusRecordInfo aiStatusRecordInfoLJII = aiCardClientDataHolderLJLIL.LJII();
            if (aiStatusRecordInfoLJII != null) {
                aiStatusRecordInfoLJII.setTs_send(jCurrentTimeMillis);
            }
            C894450YwC.LIZJ(System.currentTimeMillis(), "ai_chat");
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (c874120YAt2 = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it3 = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (next2 instanceof InterfaceC1204510hLC) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC1204510hLC)) {
                    next2 = null;
                }
                InterfaceC1204510hLC interfaceC1204510hLC = (InterfaceC1204510hLC) next2;
                if (interfaceC1204510hLC != null) {
                    interfaceC1204510hLC.LJLLL(aiCardClientDataHolderLJLIL);
                }
            }
            SearchAiStreamControlManageVM searchAiStreamControlManageVML03 = L0();
            if (searchAiStreamControlManageVML03 != null) {
                searchAiStreamControlManageVML03.gl1(null);
            }
            if (z) {
                aiCardClientDataHolderLJLIL.b.LIZJ = null;
            }
            C1197360h9f c1197360h9f = aiCardClientDataHolderLJLIL.b;
            c1197360h9f.LJIIL = true;
            Map<String, Object> linkedHashMap = c1197360h9f.LIZLLL;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (c874120YAt = c0zhlB03.LIZLLL) != null) {
                Iterator<T> it4 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (next instanceof InterfaceC1200350hEU) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC1200350hEU)) {
                    next = null;
                }
                InterfaceC1197340h9d interfaceC1197340h9d = (InterfaceC1197340h9d) next;
                if (interfaceC1197340h9d != null) {
                    if (str2 == null && (str2 = aiCardClientDataHolderLJLIL.o) == null) {
                        str2 = "";
                    }
                    interfaceC1197340h9d.x0(aiCardClientDataHolderLJLIL, str2, linkedHashMap, null);
                }
            }
        }
    }
}
