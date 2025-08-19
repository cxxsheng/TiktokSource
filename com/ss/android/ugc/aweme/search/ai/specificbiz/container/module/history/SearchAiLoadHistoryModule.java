package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C0Z4V;
import X.C0Z65;
import X.C0ZF9;
import X.C0ZHL;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1201890hGy;
import X.C1202560hI3;
import X.C1203760hJz;
import X.C1205140hMD;
import X.C1210650hV6;
import X.C854803Fn;
import X.C874120YAt;
import X.C888150Ym2;
import X.C895680YyB;
import X.C898510Z6o;
import X.C899950ZCc;
import X.C960420azV;
import X.InterfaceC1200350hEU;
import X.InterfaceC1202760hIN;
import X.InterfaceC1203810hK4;
import X.InterfaceC1203970hKK;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiHistoryViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchAiLoadHistoryModule extends BaseModule implements InterfaceC1203970hKK, ActivityStack.OnAppBackGroundListener {
    public boolean e;
    public int g;
    public boolean o;
    public final String d = "LoadHistoryModule";
    public boolean f = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 734));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 732));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 733));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 724));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 729));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12027m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 725));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 731));

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // X.InterfaceC1203970hKK
    public final InterfaceC1202760hIN LJJJLIIL() {
        return L0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        ActivityStack.removeAppBackGroundListener(this);
    }

    public final C0Z4V I0() {
        return (C0Z4V) this.k.getValue();
    }

    public final SearchAiHistoryViewModel K0() {
        return (SearchAiHistoryViewModel) this.l.getValue();
    }

    public final InterfaceC1202760hIN L0() {
        return (InterfaceC1202760hIN) this.n.getValue();
    }

    public final SearchAiViewModel M0() {
        return (SearchAiViewModel) this.h.getValue();
    }

    @Override // X.InterfaceC1203970hKK
    public final boolean z() {
        return L0().LJI();
    }

    @Override // X.InterfaceC1203970hKK
    public final void LLFFF() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SearchAiLoadHistoryModule$clearHistory$1(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.j.getValue();
        if (searchAiStreamControlManageVM != null) {
            searchAiStreamControlManageVM.bl1(new ALambdaS910S0100000_26(this, 365));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVM;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && fragmentActivity.isFinishing() && (searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.j.getValue()) != null) {
            searchAiStreamControlManageVM.bl1(new ALambdaS910S0100000_26(this, 365));
        }
    }

    @Override // X.InterfaceC1203970hKK
    public final void LLIILZL() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt2;
        Object next2;
        if (this.o) {
            FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) C899950ZCc.LIZ.LJI().getFlatList());
            Object obj = null;
            if (feedStructModel != null && (c0zhlB0 = B0()) != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 instanceof InterfaceC1203810hK4) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC1203810hK4)) {
                    next2 = null;
                }
                InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) next2;
                if (interfaceC1203810hK4 != null) {
                    interfaceC1203810hK4.Q(feedStructModel);
                }
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next instanceof InterfaceC1203810hK4) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC1203810hK4) {
                    obj = next;
                }
                InterfaceC1203810hK4 interfaceC1203810hK42 = (InterfaceC1203810hK4) obj;
                if (interfaceC1203810hK42 != null) {
                    interfaceC1203810hK42.r(666981);
                }
            }
        }
    }

    public final boolean T0() {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        List<CachalotCard<?>> listLLZZZZ;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C0Z4V c0z4vI0 = I0();
        if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (listLLZZZZ = interfaceC891850Ys0LJIILIIL.LLZZZZ()) != null) {
            Iterator<T> it = listLLZZZZ.iterator();
            while (it.hasNext()) {
                RenderInfoItem renderInfoItem = ((CachalotCard) it.next()).getModel().getRenderInfoItem();
                if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 666982) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void R0() {
        Fragment fragment;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object next;
        final C0Z65 c0z65;
        FeedModel data;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        FeedModel data2;
        List<FeedStructModel> flatList2;
        FeedStructModel feedStructModel2;
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragment = c0zhlB02.LIZIZ) != null && C888150Ym2.LIZIZ(fragment)) {
            C0Z4V c0z4vI0 = I0();
            Object obj = null;
            if (c0z4vI0 != null && (c1205140hMD = c0z4vI0.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
                interfaceC896970Z0qA0 = interfaceC891850Ys0LJIILIIL.a0();
            } else {
                interfaceC896970Z0qA0 = null;
            }
            if ((interfaceC896970Z0qA0 instanceof C0Z65) && (c0z65 = (C0Z65) interfaceC896970Z0qA0) != null && (data = c0z65.getData()) != null && (flatList = data.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, 0)) != null && (renderInfoItem = feedStructModel.getRenderInfoItem()) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 666982) {
                if (T0() && (data2 = c0z65.getData()) != null && (flatList2 = data2.getFlatList()) != null && (feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList2, 1)) != null) {
                    c0z65.LJJJJ(feedStructModel2, new C0ZF9() { // from class: X.0ZAh
                        @Override // X.C0ZF9
                        public final void onStart() {
                        }

                        @Override // X.C0ZF9
                        public final void onStop() {
                            if (this.LIZ.T0()) {
                                View view = c0z65.getView();
                                final SearchAiLoadHistoryModule searchAiLoadHistoryModule = this.LIZ;
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZAi
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        searchAiLoadHistoryModule.R0();
                                    }
                                });
                                return;
                            }
                            c0z65.LJJJJIZL();
                        }
                    });
                    return;
                }
                return;
            }
            FeedStructModel feedStructModel3 = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) C899950ZCc.LIZ.LJI().getFlatList());
            if (feedStructModel3 == null || (c0zhlB0 = B0()) == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
                return;
            }
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1203810hK4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1203810hK4) {
                obj = next;
            }
            InterfaceC1203810hK4 interfaceC1203810hK4 = (InterfaceC1203810hK4) obj;
            if (interfaceC1203810hK4 == null) {
                return;
            }
            interfaceC1203810hK4.Q(feedStructModel3);
        }
    }

    public final void Q0(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1200500hEj.LJFF(e.getMessage(), e);
        R0();
        S0("加载失败，请稍后重试");
    }

    public final void S0(String str) {
        Context context;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, str, null, null, 0, false, null, false, 252, null);
        }
    }

    public final String J0(Long l) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        if (l != null) {
            String str = simpleDateFormat.format(new Date(l.longValue()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "";
    }

    @Override // X.InterfaceC1203970hKK
    public final void LLLZZIL(AiCardClientDataHolder clientDataHolder) {
        Intrinsics.checkNotNullParameter(clientDataHolder, "clientDataHolder");
        L0().LIZ(clientDataHolder);
        String str = clientDataHolder.p;
        if (str != null) {
            Iterator<Map.Entry<String, List<String>>> it = clientDataHolder.LJIIIIZZ().entrySet().iterator();
            while (it.hasNext()) {
                C1203760hJz.LJIIJ(it.next().getValue());
            }
            L0().LJII(str, clientDataHolder.LJIIIIZZ());
        }
    }

    public final C898510Z6o N0(C898510Z6o c898510Z6o) {
        DynamicCardData dynamicCardData;
        CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6o.getBusinessData();
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                Object data = it.next().getData();
                if ((data instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data) != null) {
                    dynamicCardData.setFromAI(true);
                }
            }
        }
        return c898510Z6o;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        NextLiveData<Pair<AiCardClientDataHolder, C960420azV>> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        SearchAiStreamControlManageVM searchAiStreamControlManageVM = (SearchAiStreamControlManageVM) this.j.getValue();
        if (searchAiStreamControlManageVM != null && (nextLiveData = searchAiStreamControlManageVM.e) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C854803Fn(new ALambdaS910S0100000_26(this, 364)));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        SearchAiHistoryViewModel searchAiHistoryViewModelK0 = K0();
        if (searchAiHistoryViewModelK0 != null) {
            searchAiHistoryViewModelK0.c = Long.valueOf(C1210650hV6.LIZ());
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1200350hEU) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1200350hEU) {
            obj = next;
        }
        InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) obj;
        if (interfaceC1200350hEU != null) {
            interfaceC1200350hEU.p(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 137));
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    public final void P0(int i) {
        boolean z;
        FragmentActivity fragmentActivity;
        C1200530hEm c1200530hEmLIZ;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C0ZHL c0zhlB0 = B0();
        String enterFrom = null;
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c1200530hEmLIZ = C895680YyB.LIZ(fragmentActivity)) != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        C1201890hGy c1201890hGy = (C1201890hGy) this.i.getValue();
        if (c1201890hGy != null && c1201890hGy.a) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_auto", ObjectExtKt.toInt(!z));
        eventMapBuilderNewBuilder.appendParam("page_name", "ai_chat");
        eventMapBuilderNewBuilder.appendParam("load_sort", this.g);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_page_loadmore", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule", "mobNetworkResult", "(I)V", "0");
    }

    public static void O0(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParamIfNotNull("error", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ai_page_history_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule", "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule", "mobHistoryUpdateNetworkResult", "(ILjava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ff  */
    @Override // X.InterfaceC1203970hKK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o0(boolean r15, kotlin.coroutines.Continuation r16) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule.o0(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object U0(com.ss.ugc.android.cachalot.core.model.FeedModel r11, long r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule.U0(com.ss.ugc.android.cachalot.core.model.FeedModel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0206  */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r11v5, types: [T, X.0Z6o, com.ss.ugc.android.cachalot.core.model.FeedModel] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.ss.ugc.android.cachalot.core.model.FeedModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v112, types: [T] */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v125 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.bytedance.ies.abmock.ABManager] */
    @Override // X.InterfaceC1203970hKK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LLJLL(boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, java.lang.String r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 1691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule.LLJLL(boolean, boolean, boolean, boolean, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
