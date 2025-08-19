package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.share;

import X.AbstractC893690Yuy;
import X.C0K27;
import X.C0Z41;
import X.C0Z4V;
import X.C0ZHL;
import X.C1203130hIy;
import X.C1205140hMD;
import X.C194700iE;
import X.C2022007pH;
import X.C874120YAt;
import X.C888020Ylp;
import X.C898510Z6o;
import X.C960420azV;
import X.InterfaceC1204180hKf;
import X.InterfaceC887470Ykw;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryBubbleInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.share.SearchAiShareModule;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiShareModule extends BaseModule implements InterfaceC1204180hKf {
    public final C2022007pH d;
    public final Lazy e;
    public final Lazy f;
    public final CopyOnWriteArraySet<String> g;
    public final Lazy h;

    public final ConcurrentHashMap<String, List<String>> K0() {
        return (ConcurrentHashMap) this.h.getValue();
    }

    @Override // X.InterfaceC1204180hKf
    public final void LLIIZ() {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0ZA4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<FeedStructModel> flatList;
                List<String> list;
                List<FeedStructModel> flatList2;
                Integer type;
                SearchAiQueryData searchAiQueryData;
                FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
                this.a.K0().clear();
                C898510Z6o c898510Z6oL0 = this.a.L0();
                if (c898510Z6oL0 != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oL0)) != null) {
                    flatFeedModelToListHelperLJIIIIZZ.i = true;
                }
                C898510Z6o c898510Z6oL02 = this.a.L0();
                if (c898510Z6oL02 != null && (flatList2 = c898510Z6oL02.getFlatList()) != null) {
                    SearchAiShareModule searchAiShareModule = this.a;
                    for (FeedStructModel feedStructModel : flatList2) {
                        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
                            BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                            Object data = null;
                            if (businessDataItem2 != null) {
                                data = businessDataItem2.getData();
                            }
                            if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null) {
                                searchAiShareModule.getClass();
                                String strM0 = SearchAiShareModule.M0(searchAiQueryData);
                                if (strM0 != null && searchAiShareModule.K0().get(strM0) == null) {
                                    searchAiShareModule.K0().put(strM0, new ArrayList());
                                }
                            }
                        }
                    }
                }
                C898510Z6o c898510Z6oL03 = this.a.L0();
                if (c898510Z6oL03 != null && (flatList = c898510Z6oL03.getFlatList()) != null) {
                    SearchAiShareModule searchAiShareModule2 = this.a;
                    for (FeedStructModel feedStructModel2 : flatList) {
                        if (C0Z41.LIZLLL(feedStructModel2)) {
                            String strLIZIZ = C0Z41.LIZIZ(feedStructModel2);
                            String id = feedStructModel2.getId();
                            if (id != null && (list = searchAiShareModule2.K0().get(strLIZIZ)) != null) {
                                list.add(id);
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        C1203130hIy c1203130hIy = (C1203130hIy) this.e.getValue();
        if (c1203130hIy != null) {
            c1203130hIy.d = null;
        }
    }

    public final C898510Z6o L0() {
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

    @Override // X.InterfaceC1204180hKf
    public final String LJLILLLLZI() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.g.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(next);
            if (i < this.g.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String M0(SearchAiQueryData searchAiQueryData) {
        String searchId;
        if (searchAiQueryData != null) {
            AiQueryBubbleInfo bubbleInfo = searchAiQueryData.getBubbleInfo();
            if (bubbleInfo == null || (searchId = bubbleInfo.getSearchId()) == null) {
                AiCardClientDataHolder localData = searchAiQueryData.getLocalData();
                if (localData != null) {
                    return localData.c;
                }
                return null;
            }
            return searchId;
        }
        return null;
    }

    public SearchAiShareModule(C2022007pH config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 762));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 761));
        this.g = new CopyOnWriteArraySet<>();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(820));
    }

    public final boolean N0(String str) {
        C1203130hIy c1203130hIy;
        if (str.length() == 0 || (c1203130hIy = (C1203130hIy) this.e.getValue()) == null || !c1203130hIy.Zk1()) {
            return false;
        }
        return this.g.contains(str);
    }

    public final void P0(FeedStructModel feedStructModel) {
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        ICachalotCard iCachalotCardLLZLLIL;
        AbstractC893690Yuy abstractC893690Yuy;
        C0Z4V c0z4v = (C0Z4V) this.f.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (iCachalotCardLLZLLIL = interfaceC891850Ys0LJIILIIL.LLZLLIL(feedStructModel)) != null) {
            if ((iCachalotCardLLZLLIL instanceof AbstractC893690Yuy) && (abstractC893690Yuy = (AbstractC893690Yuy) iCachalotCardLLZLLIL) != null) {
                abstractC893690Yuy.LJJLIIIJ();
                return;
            }
            return;
        }
        C898510Z6o c898510Z6oL0 = L0();
        if (c898510Z6oL0 == null || (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oL0)) == null) {
            return;
        }
        flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel).update();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        FragmentActivity fragmentActivity;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ;
        NextLiveData<Pair<AiCardClientDataHolder, C960420azV>> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(fragmentActivity)) != null && (nextLiveData = searchAiStreamControlManageVMLIZ.e) != null) {
            nextLiveData.observe(moduleContext.LIZIZ, new C0K27(new ALambdaS910S0100000_26(this, 371)));
        }
        C1203130hIy c1203130hIy = (C1203130hIy) this.e.getValue();
        if (c1203130hIy != null) {
            c1203130hIy.d = new SearchAiShareModule$onAttach$2(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        Object obj;
        Object next;
        NextLiveData<Pair<Boolean, String>> nextLiveData;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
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
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.A("KEY_CARD_SELECTED_SERVICE", new InterfaceC887470Ykw() { // from class: X.0Ylj
                @Override // X.InterfaceC887470Ykw
                public final C1065003zJ LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1065003zJ c1065003zJ = new C1065003zJ(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1065003zJ, new FrameLayout.LayoutParams(-1, -2));
                    return c1065003zJ;
                }

                @Override // X.InterfaceC887470Ykw
                public final void LIZIZ(View view, FeedStructModel model) {
                    Object obj2;
                    Object next2;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(model, "model");
                    Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        obj2 = null;
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (next2 instanceof InterfaceC1204180hKf) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (next2 instanceof InterfaceC1204180hKf) {
                        obj2 = next2;
                    }
                    InterfaceC1204180hKf interfaceC1204180hKf = (InterfaceC1204180hKf) obj2;
                    if (interfaceC1204180hKf != null) {
                        interfaceC1204180hKf.LLLIIL(view, model);
                    }
                }
            });
        }
        C1203130hIy c1203130hIy = (C1203130hIy) this.e.getValue();
        if (c1203130hIy != null && (nextLiveData = c1203130hIy.c) != null) {
            nextLiveData.observe(moduleContext.LIZJ, new C0K27(new ALambdaS910S0100000_26(this, 370)));
        }
    }

    public final int J0(FeedStructModel model) {
        String id;
        List<FeedStructModel> flatList;
        String id2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C0Z41.LIZLLL(model)) {
            return -1;
        }
        String strLIZIZ = C0Z41.LIZIZ(model);
        if (strLIZIZ.length() == 0 || (id = model.getId()) == null || id.length() == 0) {
            return -1;
        }
        if (SearchTool.LJIIJ() && K0().size() > 0) {
            List<String> list = K0().get(strLIZIZ);
            if (list == null) {
                return -1;
            }
            return I0(id, list);
        }
        ArrayList arrayList = new ArrayList();
        C898510Z6o c898510Z6oL0 = L0();
        if (c898510Z6oL0 != null && (flatList = c898510Z6oL0.getFlatList()) != null) {
            for (FeedStructModel feedStructModel : flatList) {
                if (C0Z41.LIZLLL(feedStructModel) && Intrinsics.areEqual(C0Z41.LIZIZ(feedStructModel), strLIZIZ) && (id2 = feedStructModel.getId()) != null) {
                    arrayList.add(id2);
                }
            }
        }
        return I0(id, arrayList);
    }

    @Override // X.InterfaceC1204180hKf
    public final void LLLJL(String str) {
        List<FeedStructModel> flatList;
        Object data;
        FeedStructModel feedStructModelPrevious;
        SearchAiQueryData searchAiQueryData;
        Integer type;
        Object data2;
        SearchAiQueryData searchAiQueryData2;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        if (str != null && str.length() != 0) {
            C898510Z6o c898510Z6oL0 = L0();
            if (c898510Z6oL0 != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oL0)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.i = true;
            }
            C898510Z6o c898510Z6oL02 = L0();
            if (c898510Z6oL02 != null && (flatList = c898510Z6oL02.getFlatList()) != null) {
                ListIterator<FeedStructModel> listIterator = flatList.listIterator(flatList.size());
                while (true) {
                    data = null;
                    if (listIterator.hasPrevious()) {
                        feedStructModelPrevious = listIterator.previous();
                        FeedStructModel feedStructModel = feedStructModelPrevious;
                        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                        if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 666779) {
                            BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                            if (businessDataItem2 != null) {
                                data2 = businessDataItem2.getData();
                            } else {
                                data2 = null;
                            }
                            if (data2 instanceof SearchAiQueryData) {
                                searchAiQueryData2 = (SearchAiQueryData) data2;
                            } else {
                                searchAiQueryData2 = null;
                            }
                            if (Intrinsics.areEqual(M0(searchAiQueryData2), str)) {
                                break;
                            }
                        }
                    } else {
                        feedStructModelPrevious = null;
                        break;
                    }
                }
                FeedStructModel feedStructModel2 = feedStructModelPrevious;
                if (feedStructModel2 != null) {
                    BusinessDataItem businessDataItem3 = feedStructModel2.getBusinessDataItem();
                    if (businessDataItem3 != null) {
                        data = businessDataItem3.getData();
                    }
                    if ((data instanceof SearchAiQueryData) && (searchAiQueryData = (SearchAiQueryData) data) != null) {
                        LLJJJJJIL(searchAiQueryData, true, feedStructModel2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r4 == com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState.LOADING) goto L53;
     */
    @Override // X.InterfaceC1204180hKf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean z0(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData r8) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.share.SearchAiShareModule.z0(com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData):boolean");
    }

    public static int I0(String str, List list) {
        int iIndexOf = list.indexOf(str);
        if (iIndexOf == -1) {
            return -1;
        }
        if (list.size() == 1) {
            return 4;
        }
        if (iIndexOf == 0) {
            return 1;
        }
        if (iIndexOf == list.size() - 1) {
            return 2;
        }
        return 3;
    }

    public static void O0(SearchAiQueryData searchAiQueryData, String str) {
        String query;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logFailReason: query_search_id = ");
        sb.append(M0(searchAiQueryData));
        sb.append(", reason:");
        sb.append(str);
        sb.append(", query:");
        AiQueryBubbleInfo bubbleInfo = searchAiQueryData.getBubbleInfo();
        if (bubbleInfo == null || (query = bubbleInfo.getQuery()) == null) {
            query = "";
        }
        sb.append(query);
        CachalotALog.LJ("SearchAiShareModule", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x012e  */
    @Override // X.InterfaceC1204180hKf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIL(android.view.View r13, com.ss.ugc.android.cachalot.core.model.FeedStructModel r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.share.SearchAiShareModule.LLLIIL(android.view.View, com.ss.ugc.android.cachalot.core.model.FeedStructModel):void");
    }

    @Override // X.InterfaceC1204180hKf
    public final void LLJJJJJIL(SearchAiQueryData data, boolean z, FeedStructModel feedStructModel) {
        List<FeedStructModel> flatList;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ2;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ3;
        Context context;
        Context context2;
        Context context3;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!z0(data)) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (context2 = c0zhlB0.LIZ) != null) {
                String string = context2.getString(R.string.__res_0x7f11782b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null && (context3 = c0zhlB02.LIZ) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context3, string, null, null, 0, false, null, false, 252, null);
                    return;
                }
                return;
            }
            return;
        }
        int size = this.g.size();
        int i = C194700iE.LIZ;
        if (size >= i && !data.isSelected()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("最多分享");
            sb.append(i);
            sb.append("条内容");
            String strRelease = StringBuilderCache.release(sb);
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (context = c0zhlB03.LIZ) != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, strRelease, null, null, 0, false, null, false, 252, null);
                return;
            }
            return;
        }
        data.setSelected(!data.isSelected());
        String strM0 = M0(data);
        if (strM0 != null && strM0.length() != 0) {
            if (data.isSelected()) {
                this.g.add(strM0);
            } else {
                this.g.remove(strM0);
            }
        }
        if (z && feedStructModel != null) {
            C898510Z6o c898510Z6oL0 = L0();
            if (c898510Z6oL0 != null && (flatFeedModelToListHelperLJIIIIZZ3 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oL0)) != null) {
                flatFeedModelToListHelperLJIIIIZZ3.i = true;
            }
            C898510Z6o c898510Z6oL02 = L0();
            if (c898510Z6oL02 != null && (flatFeedModelToListHelperLJIIIIZZ2 = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oL02)) != null) {
                flatFeedModelToListHelperLJIIIIZZ2.LIZ(feedStructModel).update();
            }
        }
        String strM02 = M0(data);
        if (strM02 != null) {
            C898510Z6o c898510Z6oL03 = L0();
            if (c898510Z6oL03 != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oL03)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.i = true;
            }
            C898510Z6o c898510Z6oL04 = L0();
            if (c898510Z6oL04 != null && (flatList = c898510Z6oL04.getFlatList()) != null) {
                for (FeedStructModel feedStructModel2 : flatList) {
                    if (Intrinsics.areEqual(C0Z41.LIZIZ(feedStructModel2), strM02)) {
                        P0(feedStructModel2);
                    }
                }
            }
        }
    }
}
