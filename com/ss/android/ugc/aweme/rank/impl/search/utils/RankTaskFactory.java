package com.ss.android.ugc.aweme.rank.impl.search.utils;

import X.C13GX;
import X.C13H0;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.ISearchRankService;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.ss.android.ugc.aweme.rank.impl.search.handler.PitayaRequestHandler;
import com.ss.android.ugc.aweme.rank.impl.search.handler.SearchAsyncFetchAdRequestHandler;
import com.ss.android.ugc.aweme.rank.impl.search.handler.SearchFeedDataPrepareHandler;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes36.dex */
public final class RankTaskFactory {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final List<C13GX<C13H0>> LIZJ;
    public static final List<C13GX<C13H0>> LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(819));
        LIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(818));
        LIZIZ = lazy2;
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C13GX[]{new SearchFeedDataPrepareHandler((IRankDepend) lazy.getValue()), new PitayaRequestHandler(), new SearchAsyncFetchAdRequestHandler(), new C13GX<C13H0>() { // from class: X.13Gw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GX
            public final void LIZ(C13GY c13gy, C13GW chain) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C13H0 c13h0 = (C13H0) chain.LIZ;
                List<C890590Ypy> listLIZ = C13H0.LIZ(c13h0.LJ);
                List listLIZ2 = C13H0.LIZ(c13h0.LJI);
                ArrayList arrayList = new ArrayList();
                for (C890590Ypy c890590Ypy : listLIZ) {
                    if (c890590Ypy.LIZJ != 3) {
                        arrayList.add(c890590Ypy);
                    }
                }
                arrayList.addAll(listLIZ2);
                C780680Ud5 c780680Ud5 = ((C13H0) chain.LIZ).LJIIIZ;
                if (c780680Ud5 != null) {
                    numValueOf = Integer.valueOf(c780680Ud5.LIZ());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    if (listLIZ.size() - arrayList.size() > 1) {
                        LIZIZ(c13h0, c13gy, chain);
                        return;
                    }
                } else if ((!((C13H0) chain.LIZ).LJIILIIL && arrayList.size() != listLIZ.size()) || (((C13H0) chain.LIZ).LJIILIIL && arrayList.size() - listLIZ.size() > 1)) {
                    LIZIZ(c13h0, c13gy, chain);
                    return;
                }
                c13h0.LJII = arrayList;
                chain.LIZ(c13gy);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZIZ(C13H0 c13h0, C13GY c13gy, C13GW c13gw) {
                Integer numValueOf;
                Lazy lazy3 = SearchTraceUtils.LIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("return_item_list", SearchTraceUtils.LIZIZ(c13h0.LJI));
                C780680Ud5 c780680Ud5 = ((C13H0) c13gw.LIZ).LJIIIZ;
                if (c780680Ud5 != null) {
                    numValueOf = Integer.valueOf(c780680Ud5.LIZ());
                } else {
                    numValueOf = null;
                }
                pairArr[1] = TuplesKt.to("operate_type", String.valueOf(numValueOf));
                pairArr[2] = TuplesKt.to("insert_count", String.valueOf(((C13H0) c13gw.LIZ).LJIILJJIL));
                SearchTraceUtils.LIZ("start_replace_item", c13h0, "start_replace_item", MapsKt__MapsKt.mapOf(pairArr));
                SearchTraceUtils.LIZLLL(c13h0, "重排前后长度不一致，或删除了超过1个元素！取消重排！", ((C13H0) c13gw.LIZ).LJIIIZ);
                if (c13gy != null) {
                    c13gy.LIZ(c13gw, new Exception("重排前后长度不一致，或删除了超过1个元素！取消重排！"));
                }
            }
        }, new C13GX<C13H0>() { // from class: X.13Gx
            public final String LIZ = "ReplaceItemHandler";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GX
            public final void LIZ(final C13GY c13gy, final C13GW chain) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                final C13H0 c13h0 = (C13H0) chain.LIZ;
                List<? extends C890590Ypy> listLIZ = C13H0.LIZ(c13h0.LJII);
                Lazy lazy3 = SearchTraceUtils.LIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("return_item_list", SearchTraceUtils.LIZIZ(c13h0.LJI));
                C780680Ud5 c780680Ud5 = ((C13H0) chain.LIZ).LJIIIZ;
                if (c780680Ud5 != null) {
                    numValueOf = Integer.valueOf(c780680Ud5.LIZ());
                } else {
                    numValueOf = null;
                }
                pairArr[1] = TuplesKt.to("operate_type", String.valueOf(numValueOf));
                pairArr[2] = TuplesKt.to("insert_count", String.valueOf(((C13H0) chain.LIZ).LJIILJJIL));
                SearchTraceUtils.LIZ("start_replace_item", c13h0, "start_replace_item", MapsKt__MapsKt.mapOf(pairArr));
                if (!c13h0.LJIIJ && !listLIZ.isEmpty()) {
                    IRankDepend<C890590Ypy, double[]> searchMixOutFeedRankDepend = ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixOutFeedRankDepend();
                    if (searchMixOutFeedRankDepend != null) {
                        searchMixOutFeedRankDepend.LLLIIIL(listLIZ, new InterfaceC890540Ypt<C890590Ypy>() { // from class: X.13Gz
                            @Override // X.InterfaceC890540Ypt
                            public final void onFailed(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                e.getMessage();
                                Lazy lazy4 = SearchTraceUtils.LIZ;
                                C13H0 c13h02 = c13h0;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "replace_item_failed";
                                }
                                SearchTraceUtils.LIZLLL(c13h02, message, chain.LIZ.LJIIIZ);
                                C13GY<C13GW<C13H0>> c13gy2 = c13gy;
                                if (c13gy2 != null) {
                                    c13gy2.LIZ(chain, e);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC890540Ypt
                            public final void onSuccess(List<? extends C890590Ypy> newList) {
                                Intrinsics.checkNotNullParameter(newList, "newList");
                                c13h0.getClass();
                                c13h0.LJIIIIZZ = newList;
                                if (C20025413Gv.LIZIZ.length() > 0) {
                                    C20025413Gv.LIZ = C20025413Gv.LIZIZ;
                                }
                                C13GY<C13GW<C13H0>> c13gy2 = c13gy;
                                if (c13gy2 != null) {
                                    c13gy2.onSuccess(chain);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replace cancel, taskIsCanceled: ");
                sb.append(c13h0.LJIIJ);
                sb.append(", itemsLength: ");
                sb.append(listLIZ.size());
                String strRelease = StringBuilderCache.release(sb);
                SearchTraceUtils.LIZLLL(c13h0, strRelease, ((C13H0) chain.LIZ).LJIIIZ);
                if (c13gy == null) {
                    return;
                }
                c13gy.LIZ(chain, new Exception(strRelease));
            }
        }});
        LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new C13GX[]{new SearchFeedDataPrepareHandler((IRankDepend) lazy2.getValue()), new PitayaRequestHandler(), new SearchAsyncFetchAdRequestHandler(), new C13GX<C13H0>() { // from class: X.13Gw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GX
            public final void LIZ(C13GY c13gy, C13GW chain) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C13H0 c13h0 = (C13H0) chain.LIZ;
                List<C890590Ypy> listLIZ = C13H0.LIZ(c13h0.LJ);
                List listLIZ2 = C13H0.LIZ(c13h0.LJI);
                ArrayList arrayList = new ArrayList();
                for (C890590Ypy c890590Ypy : listLIZ) {
                    if (c890590Ypy.LIZJ != 3) {
                        arrayList.add(c890590Ypy);
                    }
                }
                arrayList.addAll(listLIZ2);
                C780680Ud5 c780680Ud5 = ((C13H0) chain.LIZ).LJIIIZ;
                if (c780680Ud5 != null) {
                    numValueOf = Integer.valueOf(c780680Ud5.LIZ());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    if (listLIZ.size() - arrayList.size() > 1) {
                        LIZIZ(c13h0, c13gy, chain);
                        return;
                    }
                } else if ((!((C13H0) chain.LIZ).LJIILIIL && arrayList.size() != listLIZ.size()) || (((C13H0) chain.LIZ).LJIILIIL && arrayList.size() - listLIZ.size() > 1)) {
                    LIZIZ(c13h0, c13gy, chain);
                    return;
                }
                c13h0.LJII = arrayList;
                chain.LIZ(c13gy);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZIZ(C13H0 c13h0, C13GY c13gy, C13GW c13gw) {
                Integer numValueOf;
                Lazy lazy3 = SearchTraceUtils.LIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("return_item_list", SearchTraceUtils.LIZIZ(c13h0.LJI));
                C780680Ud5 c780680Ud5 = ((C13H0) c13gw.LIZ).LJIIIZ;
                if (c780680Ud5 != null) {
                    numValueOf = Integer.valueOf(c780680Ud5.LIZ());
                } else {
                    numValueOf = null;
                }
                pairArr[1] = TuplesKt.to("operate_type", String.valueOf(numValueOf));
                pairArr[2] = TuplesKt.to("insert_count", String.valueOf(((C13H0) c13gw.LIZ).LJIILJJIL));
                SearchTraceUtils.LIZ("start_replace_item", c13h0, "start_replace_item", MapsKt__MapsKt.mapOf(pairArr));
                SearchTraceUtils.LIZLLL(c13h0, "重排前后长度不一致，或删除了超过1个元素！取消重排！", ((C13H0) c13gw.LIZ).LJIIIZ);
                if (c13gy != null) {
                    c13gy.LIZ(c13gw, new Exception("重排前后长度不一致，或删除了超过1个元素！取消重排！"));
                }
            }
        }, new C13GX<C13H0>() { // from class: X.13H2
            public final String LIZ = "ReplaceItemHandler";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GX
            public final void LIZ(final C13GY c13gy, final C13GW chain) {
                IRankDepend<C890590Ypy, double[]> searchMixInFeedRankDepend;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C13H0 c13h0 = (C13H0) chain.LIZ;
                List<? extends C890590Ypy> listLIZ = C13H0.LIZ(c13h0.LJII);
                if (!c13h0.LJIIJ && (!listLIZ.isEmpty()) && (searchMixInFeedRankDepend = ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixInFeedRankDepend()) != null) {
                    searchMixInFeedRankDepend.LLLIIIL(listLIZ, new InterfaceC890540Ypt<C890590Ypy>() { // from class: X.13H4
                        @Override // X.InterfaceC890540Ypt
                        public final void onSuccess(List<? extends C890590Ypy> newList) {
                            Intrinsics.checkNotNullParameter(newList, "newList");
                            chain.LIZ(c13gy);
                        }

                        @Override // X.InterfaceC890540Ypt
                        public final void onFailed(Exception e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            e.getMessage();
                            C13GY<C13GW<C13H0>> c13gy2 = c13gy;
                            if (c13gy2 != null) {
                                c13gy2.LIZ(chain, e);
                            }
                        }
                    });
                }
            }
        }, new C13GX<C13H0>() { // from class: X.13Gy
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GX
            public final void LIZ(C13GY c13gy, C13GW chain) {
                List<C890590Ypy> listLJLLLL;
                Object next;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C13H0 c13h0 = (C13H0) chain.LIZ;
                List listLIZ = C13H0.LIZ(c13h0.LJII);
                IRankDepend<C890590Ypy, double[]> searchMixOutFeedRankDepend = ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixOutFeedRankDepend();
                if (searchMixOutFeedRankDepend != null) {
                    listLJLLLL = searchMixOutFeedRankDepend.LJLLLL(UserPublishActiveness.INVALID_VALUE);
                } else {
                    listLJLLLL = null;
                }
                List listLIZ2 = C13H0.LIZ(listLJLLLL);
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    if (listLIZ2 != null && !listLIZ2.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        int size = listLIZ2.size();
                        int i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            C890590Ypy c890590Ypy = (C890590Ypy) listLIZ2.get(i2);
                            if (Intrinsics.areEqual(c890590Ypy.LIZIZ, "0")) {
                                arrayList.add(c890590Ypy);
                            } else if (i < listLIZ.size()) {
                                C890590Ypy c890590Ypy2 = (C890590Ypy) listLIZ.get(i);
                                Iterator it = listLIZ2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (((C890590Ypy) next).LIZIZ.hashCode() == c890590Ypy2.LIZ) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C890590Ypy c890590Ypy3 = (C890590Ypy) next;
                                if (c890590Ypy3 != null && (numValueOf = Integer.valueOf(c890590Ypy3.LIZ)) != null) {
                                    c890590Ypy2.LIZ = numValueOf.intValue();
                                    arrayList.add(c890590Ypy2);
                                    i++;
                                } else if (((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchAsyncFetchAdDepend().LIZ(c890590Ypy2.LIZ)) {
                                    arrayList.add(c890590Ypy2);
                                }
                            }
                        }
                        c13h0.LJII = arrayList;
                        chain.LIZ(c13gy);
                        return;
                    }
                    if (c13gy != null) {
                        c13gy.LIZ(chain, new Exception("外流获取信息失败，无法做Merge操作"));
                        return;
                    }
                    return;
                }
                if (c13gy != null) {
                    c13gy.LIZ(chain, new Exception("内流获取信息失败，无法做Merge操作"));
                }
            }
        }, new C13GX<C13H0>() { // from class: X.13Gx
            public final String LIZ = "ReplaceItemHandler";

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13GX
            public final void LIZ(final C13GY<C13GW<C13H0>> c13gy, final C13GW<C13H0> chain) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(chain, "chain");
                final C13H0 c13h0 = (C13H0) chain.LIZ;
                List<? extends C890590Ypy> listLIZ = C13H0.LIZ(c13h0.LJII);
                Lazy lazy3 = SearchTraceUtils.LIZ;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("return_item_list", SearchTraceUtils.LIZIZ(c13h0.LJI));
                C780680Ud5 c780680Ud5 = ((C13H0) chain.LIZ).LJIIIZ;
                if (c780680Ud5 != null) {
                    numValueOf = Integer.valueOf(c780680Ud5.LIZ());
                } else {
                    numValueOf = null;
                }
                pairArr[1] = TuplesKt.to("operate_type", String.valueOf(numValueOf));
                pairArr[2] = TuplesKt.to("insert_count", String.valueOf(((C13H0) chain.LIZ).LJIILJJIL));
                SearchTraceUtils.LIZ("start_replace_item", c13h0, "start_replace_item", MapsKt__MapsKt.mapOf(pairArr));
                if (!c13h0.LJIIJ && !listLIZ.isEmpty()) {
                    IRankDepend<C890590Ypy, double[]> searchMixOutFeedRankDepend = ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchMixOutFeedRankDepend();
                    if (searchMixOutFeedRankDepend != null) {
                        searchMixOutFeedRankDepend.LLLIIIL(listLIZ, new InterfaceC890540Ypt<C890590Ypy>() { // from class: X.13Gz
                            @Override // X.InterfaceC890540Ypt
                            public final void onFailed(Exception e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                e.getMessage();
                                Lazy lazy4 = SearchTraceUtils.LIZ;
                                C13H0 c13h02 = c13h0;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "replace_item_failed";
                                }
                                SearchTraceUtils.LIZLLL(c13h02, message, chain.LIZ.LJIIIZ);
                                C13GY<C13GW<C13H0>> c13gy2 = c13gy;
                                if (c13gy2 != null) {
                                    c13gy2.LIZ(chain, e);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC890540Ypt
                            public final void onSuccess(List<? extends C890590Ypy> newList) {
                                Intrinsics.checkNotNullParameter(newList, "newList");
                                c13h0.getClass();
                                c13h0.LJIIIIZZ = newList;
                                if (C20025413Gv.LIZIZ.length() > 0) {
                                    C20025413Gv.LIZ = C20025413Gv.LIZIZ;
                                }
                                C13GY<C13GW<C13H0>> c13gy2 = c13gy;
                                if (c13gy2 != null) {
                                    c13gy2.onSuccess(chain);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replace cancel, taskIsCanceled: ");
                sb.append(c13h0.LJIIJ);
                sb.append(", itemsLength: ");
                sb.append(listLIZ.size());
                String strRelease = StringBuilderCache.release(sb);
                SearchTraceUtils.LIZLLL(c13h0, strRelease, ((C13H0) chain.LIZ).LJIIIZ);
                if (c13gy == null) {
                    return;
                }
                c13gy.LIZ(chain, new Exception(strRelease));
            }
        }});
    }
}
