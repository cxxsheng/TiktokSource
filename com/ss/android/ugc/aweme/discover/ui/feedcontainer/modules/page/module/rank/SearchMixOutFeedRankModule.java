package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import X.AbstractC887860YlZ;
import X.C0LNU;
import X.C0Z4H;
import X.C0ZHL;
import X.C874120YAt;
import X.C887760YlP;
import X.C890530Yps;
import X.C890590Ypy;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import Y.AObjectS77S0200000_21;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixOutFeedRankDepend;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchMixOutFeedRankModule extends BaseModule implements IRankDepend<C890590Ypy, double[]> {
    public C0Z4H<C898510Z6o> f;
    public final C0LNU d = new C0LNU();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(83));
    public final C890530Yps g = new w() { // from class: X.0Yps
        @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
        public final void LIZ(int i) {
            Context context = null;
            if (i != 0) {
                if (i == 1) {
                    Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
                    C0ZHL c0zhlB0 = this.LIZ.B0();
                    if (c0zhlB0 != null) {
                        context = c0zhlB0.LIZ;
                    }
                    if (!C886210Yiu.LIZ(context)) {
                        this.LIZ.I0().LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            Lazy<Keva> lazy2 = MultiColumnViewModel.f9482m;
            C0ZHL c0zhlB02 = this.LIZ.B0();
            if (c0zhlB02 != null) {
                context = c0zhlB02.LIZ;
            }
            if (C886210Yiu.LIZ(context)) {
                return;
            }
            this.LIZ.I0().LIZIZ();
        }
    };
    public int h = -1;

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final double[] LJJIJ() {
        return this.d.LIZ;
    }

    public final ISearchOutFeedDelegate I0() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISearchOutFeedDelegate) value;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final int LLLLLLIL() {
        if (!MixMultiColumnExperiment.LIZIZ) {
            return 0;
        }
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        I0().onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        I0().onPause();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C874120YAt c874120YAt;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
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
                recyclerViewAbstractE.LJIIL(this.g);
            }
        }
        this.h = -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.f = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 28));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        SearchMixOutFeedRankDepend searchMixOutFeedRankDepend = SearchMixOutFeedRankDepend.a;
        SearchMixOutFeedRankDepend.b = new WeakReference<>(this);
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
        if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
            recyclerViewAbstractE.LJIILLIIL(this.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final List<C890590Ypy> LJLLLL(int i) throws JSONException {
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        List listTakeLast;
        C890590Ypy c890590YpyLIZ;
        boolean zIsSingleRange;
        Object data;
        C0ZHL c0zhlB0 = B0();
        ArrayList arrayList = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof AbstractC887860YlZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof AbstractC887860YlZ)) {
                next = null;
            }
            AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) next;
            if (abstractC887860YlZ != null && (c898510Z6oH = abstractC887860YlZ.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null && (listTakeLast = CollectionsKt___CollectionsKt.takeLast(flatList, i)) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTakeLast, 10));
                Iterator it2 = listTakeLast.iterator();
                while (it2.hasNext()) {
                    BusinessDataItem businessDataItem = ((FeedStructModel) it2.next()).getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    arrayList2.add(data);
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (next2 instanceof DynamicCardData) {
                        DynamicCardData dynamicCardData = (DynamicCardData) next2;
                        Intrinsics.checkNotNullParameter(dynamicCardData, "dynamicCardData");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("aweme_id", String.valueOf(dynamicCardData.hashCode()));
                        JSONObject itemPitayaParam = dynamicCardData.getItemPitayaParam();
                        if (itemPitayaParam == null) {
                            itemPitayaParam = new JSONObject();
                        }
                        jSONObject.put("item_pitaya_param", itemPitayaParam);
                        jSONObject.put("doc_type", dynamicCardData.getDocType());
                        jSONObject.put("provider_doc_id", dynamicCardData.getProviderDocId());
                        SearchCardUiInfo uiInfo = dynamicCardData.getUiInfo();
                        if (uiInfo != null) {
                            zIsSingleRange = uiInfo.isSingleRange();
                        } else {
                            zIsSingleRange = false;
                        }
                        jSONObject.put("is_single_range", zIsSingleRange);
                        JSONObject jSONObject2 = new JSONObject();
                        int iHashCode = dynamicCardData.hashCode();
                        String inFeedAwemeId = dynamicCardData.getInFeedAwemeId();
                        if (inFeedAwemeId == null) {
                            inFeedAwemeId = "0";
                        }
                        c890590YpyLIZ = new C890590Ypy(iHashCode, inFeedAwemeId, 3, jSONObject, jSONObject2, "dynamic schema", 32);
                    } else if (next2 instanceof SearchMixFeed) {
                        c890590YpyLIZ = C887760YlP.LIZ((SearchMixFeed) next2);
                    } else {
                        c890590YpyLIZ = C887760YlP.LIZ(null);
                    }
                    arrayList3.add(c890590YpyLIZ);
                }
                arrayList = arrayList3;
            }
        }
        double[] dArr = this.d.LIZ;
        if (arrayList != null) {
            Iterator it4 = arrayList.iterator();
            int i2 = 0;
            while (it4.hasNext()) {
                Object next3 = it4.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C890590Ypy c890590Ypy = (C890590Ypy) next3;
                if (i2 < dArr.length) {
                    double d = dArr[i2];
                    c890590Ypy.LJ.put("show_time", Math.abs(d));
                    if (d == 0.0d) {
                        c890590Ypy.LIZJ = 3;
                    } else {
                        c890590Ypy.LIZJ = 1;
                    }
                }
                i2 = i3;
            }
        }
        return arrayList;
    }

    public final void J0(FeedStructModel feedStructModel, FeedStructModel feedStructModel2) {
        Object data;
        String desc;
        Object data2;
        String desc2;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        BaseFlowFeed baseFlowFeed2;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add frontItem: ");
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Object obj = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof SearchMixFeed) && (baseFlowFeed2 = (BaseFlowFeed) data) != null && (aweme2 = baseFlowFeed2.getAweme()) != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(" item: ");
        BusinessDataItem businessDataItem2 = feedStructModel2.getBusinessDataItem();
        if (businessDataItem2 != null) {
            data2 = businessDataItem2.getData();
        } else {
            data2 = null;
        }
        if ((data2 instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data2) != null && (aweme = baseFlowFeed.getAweme()) != null) {
            desc2 = aweme.getDesc();
        } else {
            desc2 = null;
        }
        sb.append(desc2);
        CachalotALog.LJ("SearchRank-HL", StringBuilderCache.release(sb));
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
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
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ(feedStructModel2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        r0 = (X.C890560Ypv) com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchAsyncAdCacheManager.LIZ.get((java.lang.Object) java.lang.Integer.valueOf(r2.LIZ));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (r0 == null) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        r1 = r0.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006a, code lost:
    
        if (r1 == null) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
    
        r8.add(new X.C890550Ypu(r2, r1, true));
        r9.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
    
        if (r11.hasNext() == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        r10 = (kotlin.collections.IndexedValue) r11.next();
        r4 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c1, code lost:
    
        if (r4.hasNext() == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c3, code lost:
    
        r2 = r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d6, code lost:
    
        if (((X.C890550Ypu) r2).LIZ.LIZ != ((X.C890590Ypy) r10.getValue()).LIZ) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d8, code lost:
    
        if (r2 != null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ea, code lost:
    
        if (((X.C890590Ypy) r9.getValue()).LIZ == ((X.C890590Ypy) r10.getValue()).LIZ) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f6, code lost:
    
        if (r14.size() <= (r10.getIndex() + 1)) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x010e, code lost:
    
        if (((X.C890590Ypy) r9.getValue()).LIZ != r14.get(r10.getIndex() + 1).LIZ) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0110, code lost:
    
        r8.add(new X.C890550Ypu((X.C890590Ypy) r10.getValue()));
        r7.add(new com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.ListChangeAction(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.ListChangeAction.Type.DELETE, new X.C890550Ypu((X.C890590Ypy) r10.getValue())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x013f, code lost:
    
        if (r3.size() <= (r9.getIndex() + 1)) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0157, code lost:
    
        if (((X.C890590Ypy) r10.getValue()).LIZ != r3.get(r9.getIndex() + 1).LIZ) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0159, code lost:
    
        r8.add(new X.C890550Ypu((X.C890590Ypy) r9.getValue()));
        r7.add(new com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.ListChangeAction(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.ListChangeAction.Type.DELETE, new X.C890550Ypu((X.C890590Ypy) r9.getValue())));
        r12.next();
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0234  */
    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLIIIL(java.util.List<? extends X.C890590Ypy> r14, X.InterfaceC890540Ypt<X.C890590Ypy> r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixOutFeedRankModule.LLLIIIL(java.util.List, X.0Ypt):void");
    }
}
