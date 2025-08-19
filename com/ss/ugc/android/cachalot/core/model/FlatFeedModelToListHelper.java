package com.ss.ugc.android.cachalot.core.model;

import X.C0Z1H;
import X.C0Z4Q;
import X.C893910YvK;
import X.C898380Z6b;
import X.C898410Z6e;
import X.InterfaceC898080Z4x;
import X.InterfaceC898430Z6g;
import X.InterfaceC898440Z6h;
import X.InterfaceC898450Z6i;
import X.InterfaceC898490Z6m;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.settings.StickySupportItemGapSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.android.cachalot.api.ICommonSubBusinessData;
import com.ss.ugc.android.cachalot.core.ab.IgnoreExistLayoutHelperAB;
import com.ss.ugc.android.cachalot.core.ab.LayoutInfoUpgradeOptimize;
import com.ss.ugc.android.cachalot.core.ab.SeparateLayoutHelperFromflatListOptimize;
import com.ss.ugc.android.cachalot.core.exception.FlatDataException;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes15.dex */
public final class FlatFeedModelToListHelper implements InterfaceC898440Z6h, InterfaceC898080Z4x, TreeEditApi {
    public final FeedModel a;
    public final Lazy b;
    public boolean c;
    public InterfaceC898440Z6h d;
    public boolean e;
    public InterfaceC898450Z6i f;
    public LayoutHelper g;
    public Integer h;
    public boolean i;
    public final Map<String, BusinessDataItem> j;
    public final Map<String, RenderInfoItem> k;
    public final List<FeedStructModel> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14126m;
    public volatile List<FeedStructModel> n;

    @Override // X.InterfaceC898080Z4x
    public final boolean LJFF() {
        return this.i;
    }

    public final boolean LJIILIIL() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final Map<String, BusinessDataItem> LJIIIZ() {
        if (this.j.isEmpty()) {
            Map<String, BusinessDataItem> map = this.j;
            CopyOnWriteArrayList<BusinessDataItem> businessData = this.a.getBusinessData();
            if (businessData != null) {
                Iterator<BusinessDataItem> it = businessData.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    BusinessDataItem next = it.next();
                    String dataId = next.getDataId();
                    if (!TextUtils.isEmpty(dataId)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("generateDataMap, put data, dataId: ");
                        sb.append(dataId);
                        sb.append(", ");
                        sb.append(System.identityHashCode(next));
                        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(dataId);
                        map.put(dataId, next);
                    }
                }
            }
        }
        return this.j;
    }

    public final Map<String, RenderInfoItem> LJIIJJI() {
        if (this.k.isEmpty()) {
            Map<String, RenderInfoItem> map = this.k;
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = this.a.getRenderInfo();
            if (renderInfo != null) {
                Iterator<RenderInfoItem> it = renderInfo.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    RenderInfoItem next = it.next();
                    String strLIZIZ = next.LIZIZ();
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("generateRenderInfoMap, put renderInfo, renderId: ");
                        sb.append(strLIZIZ);
                        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                        Intrinsics.checkNotNull(strLIZIZ);
                        map.put(strLIZIZ, next);
                    }
                }
            }
        }
        return this.k;
    }

    @Override // X.InterfaceC898080Z4x
    public final List<FeedStructModel> LJI() {
        LayoutHelper layoutHelperLJIIIZ;
        CopyOnWriteArrayList<FeedStructModel> children;
        CopyOnWriteArrayList<FeedStructModel> children2;
        int iIntValue;
        FeedStructModel struct;
        int iIntValue2;
        if (this.c || (!this.e && this.f != null)) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flatList is dirty, reproduce it. shouldUpdate: ");
                sb.append(this.c);
                sb.append(", layoutTypeResolved: ");
                sb.append(this.e);
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do flatList, feedModel: ");
                sb2.append(System.identityHashCode(this.a));
                sb2.append(", feedStructModel: ");
                sb2.append(System.identityHashCode(this.a.getStruct()));
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
                FeedStructModel struct2 = this.a.getStruct();
                if (struct2 != null) {
                    struct2.setUpdateListener(this);
                }
                FeedStructModel struct3 = this.a.getStruct();
                if (struct3 != null) {
                    struct3.setFeedModel(this.a);
                }
                ArrayList arrayList = new ArrayList();
                Integer layoutType = this.h;
                if (layoutType == null) {
                    FeedStructModel struct4 = this.a.getStruct();
                    if (struct4 != null) {
                        layoutType = struct4.getLayoutType();
                    } else {
                        layoutType = null;
                    }
                }
                if (this.f != null) {
                    this.e = true;
                } else {
                    CachalotALog.LJII("FlatFeedModelToListHelper", "flatList, feedLayoutHelperProvider is null", null);
                }
                FeedStructModel struct5 = this.a.getStruct();
                if (struct5 != null) {
                    layoutHelperLJIIIZ = FlatFeedModelToListHelperKt.LJIIIZ(struct5);
                } else {
                    layoutHelperLJIIIZ = null;
                }
                LayoutHelper layoutHelperLJIIIZ2 = this.g;
                if (layoutHelperLJIIIZ2 == null) {
                    if (layoutHelperLJIIIZ == null) {
                        InterfaceC898450Z6i interfaceC898450Z6i = this.f;
                        if (interfaceC898450Z6i != null) {
                            if (layoutType != null) {
                                iIntValue2 = layoutType.intValue();
                            } else {
                                iIntValue2 = 1;
                            }
                            layoutHelperLJIIIZ2 = interfaceC898450Z6i.get(iIntValue2);
                        } else {
                            layoutHelperLJIIIZ2 = null;
                        }
                    } else {
                        layoutHelperLJIIIZ2 = layoutHelperLJIIIZ;
                    }
                }
                FeedStructModel struct6 = this.a.getStruct();
                if (struct6 != null && struct6.getLayoutType() != null && layoutHelperLJIIIZ == null && (struct = this.a.getStruct()) != null) {
                    struct.setLayoutHelper(layoutHelperLJIIIZ2);
                }
                FeedStructModel struct7 = this.a.getStruct();
                if (struct7 != null && (children = struct7.getChildren()) != null) {
                    Iterator<FeedStructModel> it = children.iterator();
                    Integer layoutType2 = layoutType;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        if (next.getLayoutType() == null) {
                            next.setLayoutType(layoutType);
                        }
                        if (!Intrinsics.areEqual(next.getLayoutType(), layoutType2)) {
                            layoutType2 = next.getLayoutType();
                            layoutHelperLJIIIZ2 = FlatFeedModelToListHelperKt.LJIIIZ(next);
                            if (layoutHelperLJIIIZ2 == null) {
                                InterfaceC898450Z6i interfaceC898450Z6i2 = this.f;
                                if (interfaceC898450Z6i2 != null) {
                                    if (layoutType2 != null) {
                                        iIntValue = layoutType2.intValue();
                                    } else {
                                        iIntValue = 1;
                                    }
                                    layoutHelperLJIIIZ2 = interfaceC898450Z6i2.get(iIntValue);
                                } else {
                                    layoutHelperLJIIIZ2 = null;
                                }
                            }
                        }
                        if (next.getChildren() == null || (this.i && (children2 = next.getChildren()) != null && children2.isEmpty())) {
                            FeedStructModel struct8 = this.a.getStruct();
                            Intrinsics.checkNotNull(struct8);
                            LJIIL(next, struct8, layoutType2, layoutHelperLJIIIZ2, arrayList);
                        } else {
                            next.setParent(this.a.getStruct());
                            LJII(next);
                            LJIIIIZZ(next, arrayList, layoutType2, layoutHelperLJIIIZ2);
                        }
                    }
                }
                ((ArrayList) this.l).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    FeedStructModel feedStructModel = (FeedStructModel) it2.next();
                    if (FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel) instanceof InterfaceC898490Z6m) {
                        ((ArrayList) this.l).add(feedStructModel);
                        it2.remove();
                    }
                }
                Lazy lazy = CachalotALog.LIZ;
                this.n = arrayList;
                this.c = false;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("flatList is dirty, try flatList in async thread. shouldUpdate: ");
                sb3.append(this.c);
                sb3.append(", layoutTypeResolved: ");
                sb3.append(this.e);
                CachalotALog.LJII("FlatFeedModelToListHelper", StringBuilderCache.release(sb3), new Throwable());
                CachalotALog.LJII("FlatFeedModelToListHelper", "skip flatList()", null);
                return this.n;
            }
        }
        return this.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.alibaba.android.vlayout.LayoutHelper, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.alibaba.android.vlayout.LayoutHelper] */
    public final List<LayoutHelper> LJIIJ() {
        ArrayList arrayList;
        Map<String, String> layoutInfo;
        Map<String, String> layoutInfo2;
        FeedStructModel feedStructModelM1036getParent;
        Map<String, String> layoutInfo3;
        Map<String, String> layoutInfo4;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        String str;
        Integer intOrNull;
        String str2;
        Integer intOrNull2;
        String str3;
        Integer intOrNull3;
        String str4;
        Integer intOrNull4;
        String str5;
        Integer intOrNull5;
        String str6;
        Integer intOrNull6;
        Integer intOrNull7;
        Integer intOrNull8;
        Integer intOrNull9;
        Integer intOrNull10;
        Integer intOrNull11;
        if (SeparateLayoutHelperFromflatListOptimize.LIZ()) {
            List<FeedStructModel> list = this.n;
            arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            int iIntValue7 = -1;
            Map<String, String> layoutInfo5 = null;
            LayoutHelper layoutHelperLJIIIZ = null;
            for (FeedStructModel feedStructModel : list) {
                Integer layoutType = feedStructModel.getLayoutType();
                if (layoutType == null || iIntValue7 != layoutType.intValue() || !Intrinsics.areEqual(layoutInfo5, feedStructModel.getLayoutInfo())) {
                    Integer layoutType2 = feedStructModel.getLayoutType();
                    if (layoutType2 != null) {
                        iIntValue7 = layoutType2.intValue();
                    } else {
                        iIntValue7 = -1;
                    }
                    layoutInfo5 = feedStructModel.getLayoutInfo();
                    if (FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel) != null && !CollectionsKt___CollectionsKt.contains(hashSet, FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel))) {
                        layoutHelperLJIIIZ = FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel);
                    } else {
                        InterfaceC898450Z6i interfaceC898450Z6i = this.f;
                        if (interfaceC898450Z6i != null) {
                            layoutHelperLJIIIZ = interfaceC898450Z6i.get(iIntValue7);
                        } else {
                            layoutHelperLJIIIZ = null;
                        }
                    }
                    if (layoutHelperLJIIIZ instanceof InterfaceC898430Z6g) {
                        if (StickySupportItemGapSettings.isOpen()) {
                            InterfaceC898430Z6g interfaceC898430Z6g = (InterfaceC898430Z6g) layoutHelperLJIIIZ;
                            Map<String, String> layoutInfo6 = feedStructModel.getLayoutInfo();
                            if (layoutInfo6 != null) {
                                String str7 = layoutInfo6.get("padding_start");
                                if (str7 != null && (intOrNull11 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
                                    iIntValue2 = intOrNull11.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                String str8 = layoutInfo6.get("padding_end");
                                if (str8 != null && (intOrNull10 = StringsKt__StringNumberConversionsKt.toIntOrNull(str8)) != null) {
                                    iIntValue3 = intOrNull10.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                String str9 = layoutInfo6.get("padding_top");
                                if (str9 != null && (intOrNull9 = StringsKt__StringNumberConversionsKt.toIntOrNull(str9)) != null) {
                                    iIntValue4 = intOrNull9.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                String str10 = layoutInfo6.get("padding_bottom");
                                if (str10 != null && (intOrNull8 = StringsKt__StringNumberConversionsKt.toIntOrNull(str10)) != null) {
                                    iIntValue5 = intOrNull8.intValue();
                                } else {
                                    iIntValue5 = 0;
                                }
                                String str11 = layoutInfo6.get("item_gap");
                                if (str11 != null && (intOrNull7 = StringsKt__StringNumberConversionsKt.toIntOrNull(str11)) != null) {
                                    iIntValue = intOrNull7.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                            } else {
                                iIntValue = 0;
                                iIntValue2 = 0;
                                iIntValue3 = 0;
                                iIntValue4 = 0;
                                iIntValue5 = 0;
                            }
                            for (FeedStructModel feedStructModelM1036getParent2 = feedStructModel.m1036getParent(); feedStructModelM1036getParent2 != null; feedStructModelM1036getParent2 = feedStructModelM1036getParent2.m1036getParent()) {
                                Map<String, String> layoutInfo7 = feedStructModelM1036getParent2.getLayoutInfo();
                                if (layoutInfo7 != null) {
                                    if (iIntValue2 == 0 && (str6 = layoutInfo7.get("padding_start")) != null && (intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
                                        iIntValue2 += intOrNull6.intValue();
                                    }
                                    if (iIntValue3 == 0 && (str5 = layoutInfo7.get("padding_end")) != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
                                        iIntValue3 += intOrNull5.intValue();
                                    }
                                    if (iIntValue4 == 0 && (str4 = layoutInfo7.get("padding_top")) != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
                                        iIntValue4 += intOrNull4.intValue();
                                    }
                                    if (iIntValue5 == 0 && (str3 = layoutInfo7.get("padding_bottom")) != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                                        iIntValue5 += intOrNull3.intValue();
                                    }
                                    if (iIntValue == 0 && (str2 = layoutInfo7.get("item_gap")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                                        iIntValue += intOrNull2.intValue();
                                    }
                                }
                            }
                            Map<String, String> layoutInfo8 = feedStructModel.getLayoutInfo();
                            if (layoutInfo8 != null && (str = layoutInfo8.get("force_item_gap")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                                iIntValue6 = intOrNull.intValue();
                            } else {
                                iIntValue6 = -1;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("padding_start", String.valueOf(iIntValue2));
                            linkedHashMap.put("padding_end", String.valueOf(iIntValue3));
                            linkedHashMap.put("padding_top", String.valueOf(iIntValue4));
                            linkedHashMap.put("padding_bottom", String.valueOf(iIntValue5));
                            if (iIntValue6 >= 0) {
                                linkedHashMap.put("item_gap", String.valueOf(iIntValue6));
                            } else {
                                linkedHashMap.put("item_gap", String.valueOf(iIntValue));
                            }
                            interfaceC898430Z6g.LIZ(linkedHashMap);
                        } else {
                            InterfaceC898430Z6g interfaceC898430Z6g2 = (InterfaceC898430Z6g) layoutHelperLJIIIZ;
                            FeedStructModel feedStructModelM1036getParent3 = feedStructModel.m1036getParent();
                            if (feedStructModelM1036getParent3 != null) {
                                layoutInfo4 = feedStructModelM1036getParent3.getLayoutInfo();
                            } else {
                                layoutInfo4 = null;
                            }
                            interfaceC898430Z6g2.LIZ(layoutInfo4);
                        }
                    }
                    if (layoutHelperLJIIIZ != null) {
                        arrayList.add(layoutHelperLJIIIZ);
                        layoutHelperLJIIIZ.setItemCount(0);
                    }
                }
                if (layoutHelperLJIIIZ != null) {
                    layoutHelperLJIIIZ.setItemCount(layoutHelperLJIIIZ.getItemCount() + 1);
                    feedStructModel.setLayoutHelper(layoutHelperLJIIIZ);
                    hashSet.add(layoutHelperLJIIIZ);
                }
            }
        } else {
            List<FeedStructModel> list2 = this.n;
            arrayList = new ArrayList();
            ?? LJIIIZ = 0;
            for (FeedStructModel feedStructModel2 : list2) {
                if (!Intrinsics.areEqual((Object) LJIIIZ, FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel2))) {
                    LJIIIZ = FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel2);
                    Intrinsics.checkNotNull(LJIIIZ);
                    if (LJIIIZ instanceof InterfaceC898430Z6g) {
                        if (StickySupportItemGapSettings.isOpen()) {
                            FeedStructModel feedStructModelM1036getParent4 = feedStructModel2.m1036getParent();
                            if (feedStructModelM1036getParent4 != null && feedStructModelM1036getParent4.getLayoutInfo() != null) {
                                InterfaceC898430Z6g interfaceC898430Z6g3 = (InterfaceC898430Z6g) LJIIIZ;
                                FeedStructModel feedStructModelM1036getParent5 = feedStructModel2.m1036getParent();
                                if (feedStructModelM1036getParent5 != null) {
                                    layoutInfo3 = feedStructModelM1036getParent5.getLayoutInfo();
                                } else {
                                    layoutInfo3 = null;
                                }
                                interfaceC898430Z6g3.LIZ(layoutInfo3);
                            } else {
                                InterfaceC898430Z6g interfaceC898430Z6g4 = (InterfaceC898430Z6g) LJIIIZ;
                                FeedStructModel feedStructModelM1036getParent6 = feedStructModel2.m1036getParent();
                                if (feedStructModelM1036getParent6 != null && (feedStructModelM1036getParent = feedStructModelM1036getParent6.m1036getParent()) != null) {
                                    layoutInfo2 = feedStructModelM1036getParent.getLayoutInfo();
                                } else {
                                    layoutInfo2 = null;
                                }
                                interfaceC898430Z6g4.LIZ(layoutInfo2);
                            }
                        } else {
                            InterfaceC898430Z6g interfaceC898430Z6g5 = (InterfaceC898430Z6g) LJIIIZ;
                            FeedStructModel feedStructModelM1036getParent7 = feedStructModel2.m1036getParent();
                            if (feedStructModelM1036getParent7 != null) {
                                layoutInfo = feedStructModelM1036getParent7.getLayoutInfo();
                            } else {
                                layoutInfo = null;
                            }
                            interfaceC898430Z6g5.LIZ(layoutInfo);
                        }
                    }
                    arrayList.add(LJIIIZ);
                    LJIIIZ.setItemCount(0);
                } else if (LJIIIZ != 0) {
                }
                LJIIIZ.setItemCount(LJIIIZ.getItemCount() + 1);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC898080Z4x
    public final void LIZJ(boolean z) {
        this.i = z;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final FlatFeedModelToListHelper$makeNodeEditTransaction$1 LIZ(FeedStructModel e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return new FlatFeedModelToListHelper$makeNodeEditTransaction$1(e, this);
    }

    public final boolean LJIILL(FeedStructModel e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return LIZ(e).remove();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction LJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return LIZLLL(new ALambdaS63S1000000_12(id, 193));
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction locateByDataId(String dataId) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        return LIZLLL(new ALambdaS72S1000000_21(dataId, 8));
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction locateByFp(String fp) {
        Intrinsics.checkNotNullParameter(fp, "fp");
        return LIZLLL(new ALambdaS72S1000000_21(fp, 9));
    }

    public FlatFeedModelToListHelper(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        this.a = feedModel;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(654));
        this.c = true;
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new ArrayList();
        this.n = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final NodeEditTransaction LIZLLL(Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedList linkedList = new LinkedList();
        FeedStructModel struct = this.a.getStruct();
        if (struct == null) {
            return C898410Z6e.LIZ;
        }
        linkedList.offer(struct);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        struct.traverse(new ALambdaS485S0200000_12(receiver, (Function1<? super FeedStructModel, Boolean>) objectRef, (Ref.ObjectRef<FeedStructModel>) 407));
        FeedStructModel feedStructModel = (FeedStructModel) objectRef.element;
        if (feedStructModel == null) {
            return C898410Z6e.LIZ;
        }
        return new FlatFeedModelToListHelper$makeNodeEditTransaction$1(feedStructModel, this);
    }

    public final NodeEditTransaction LJIILJJIL(FeedStructModel e) {
        String dataId;
        String fp;
        Intrinsics.checkNotNullParameter(e, "e");
        String id = e.getId();
        if ((id == null || id.length() == 0) && (((dataId = e.getDataId()) == null || dataId.length() == 0) && ((fp = e.getFp()) == null || fp.length() == 0))) {
            return C898410Z6e.LIZ;
        }
        return LIZLLL(new ALambdaS905S0100000_21(e, 271));
    }

    @Override // X.InterfaceC898440Z6h
    public final void LJIILLIIL(Set<C898380Z6b> set) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdate, updateOperation != null: ");
        if (set != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        this.c = true;
        InterfaceC898440Z6h interfaceC898440Z6h = this.d;
        if (interfaceC898440Z6h != null) {
            interfaceC898440Z6h.LJIILLIIL(set);
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.model.TreeEditApi
    public final String findFpByDataId(String str) {
        boolean z;
        CopyOnWriteArrayList<BusinessDataItem> businessData = this.a.getBusinessData();
        if (businessData != null && !businessData.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData2 = this.a.getBusinessData();
        Intrinsics.checkNotNull(businessData2);
        Iterator<BusinessDataItem> it = businessData2.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            BusinessDataItem next = it.next();
            if ((next.getData() instanceof ICommonSubBusinessData) && Intrinsics.areEqual(str, next.getDataId())) {
                Object data = next.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.api.ICommonSubBusinessData");
                return ((ICommonSubBusinessData) data).getFp();
            }
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // X.InterfaceC898080Z4x
    public final void LIZIZ(FeedModel nextPageModel) {
        CopyOnWriteArrayList<FeedStructModel> children;
        CopyOnWriteArrayList<FeedStructModel> children2;
        Map<String, String> layoutInfo;
        Map<String, String> mapPlus;
        Map<String, String> layoutInfo2;
        Intrinsics.checkNotNullParameter(nextPageModel, "nextPageModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mergeFeedModel, curFeedModel: ");
        sb.append(System.identityHashCode(this.a));
        sb.append(", nextFeedModel: ");
        sb.append(System.identityHashCode(nextPageModel));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(nextPageModel);
        flatFeedModelToListHelperLJIIIIZZ.f = this.f;
        if (!LJI().isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.last((List) LJI());
            flatFeedModelToListHelperLJIIIIZZ.g = FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel);
            flatFeedModelToListHelperLJIIIIZZ.h = feedStructModel.getLayoutType();
        }
        nextPageModel.getFlatList();
        JsonObject businessConfigJson = nextPageModel.getBusinessConfigJson();
        if (businessConfigJson != null) {
            this.a.setBusinessConfigJson(businessConfigJson);
        }
        JsonElement globalConfigJson = nextPageModel.getGlobalConfigJson();
        if (globalConfigJson != null) {
            this.a.setGlobalConfigJson(globalConfigJson);
        }
        JsonObject extra = nextPageModel.getExtra();
        if (extra != null) {
            this.a.setExtra(extra);
        }
        JsonObject log = nextPageModel.getLog();
        if (log != null) {
            this.a.setLog(log);
        }
        LogPbBean logPb = nextPageModel.getLogPb();
        if (logPb != null) {
            this.a.setLogPb(logPb);
        }
        FeedStructModel struct = nextPageModel.getStruct();
        if (struct != null && (children = struct.getChildren()) != null) {
            Iterator<FeedStructModel> it = children.iterator();
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                next.setParent(this.a.getStruct());
                if (((Boolean) LayoutInfoUpgradeOptimize.LIZ.getValue()).booleanValue()) {
                    if (next.getLayoutInfo() == null) {
                        FeedStructModel struct2 = nextPageModel.getStruct();
                        if (struct2 != null) {
                            layoutInfo2 = struct2.getLayoutInfo();
                        } else {
                            layoutInfo2 = null;
                        }
                        next.setLayoutInfo(layoutInfo2);
                    } else {
                        FeedStructModel struct3 = nextPageModel.getStruct();
                        if (struct3 != null) {
                            layoutInfo = struct3.getLayoutInfo();
                        } else {
                            layoutInfo = null;
                        }
                        Map<String, String> layoutInfo3 = next.getLayoutInfo();
                        if (layoutInfo3 != null) {
                            if (layoutInfo != null && (mapPlus = MapsKt__MapsKt.plus(layoutInfo, layoutInfo3)) != null) {
                                layoutInfo3 = mapPlus;
                            }
                            next.setLayoutInfo(layoutInfo3);
                        }
                    }
                }
                FeedStructModel struct4 = this.a.getStruct();
                if (struct4 != null && (children2 = struct4.getChildren()) != null) {
                    children2.add(next);
                }
            }
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData = this.a.getBusinessData();
        if (businessData != null) {
            Collection<? extends BusinessDataItem> businessData2 = nextPageModel.getBusinessData();
            if (businessData2 == null) {
                businessData2 = CollectionsKt__CollectionsKt.emptyList();
            }
            businessData.addAll(businessData2);
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData3 = nextPageModel.getBusinessData();
        if (businessData3 != null) {
            Iterator<BusinessDataItem> it2 = businessData3.iterator();
            while (it2.hasNext()) {
                BusinessDataItem next2 = it2.next();
                String dataId = next2.getDataId();
                if (dataId != null) {
                    if (((LinkedHashMap) LJIIIZ()).get(dataId) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dataMap overwrite! dataId: ");
                        sb2.append(dataId);
                        CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2), null);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("put to dataMap, dataId: ");
                    sb3.append(dataId);
                    sb3.append(", ");
                    sb3.append(System.identityHashCode(next2));
                    CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb3));
                    LJIIIZ().put(dataId, next2);
                }
            }
        }
        CopyOnWriteArrayList<RenderInfoItem> renderInfo = this.a.getRenderInfo();
        if (renderInfo != null) {
            Collection<? extends RenderInfoItem> renderInfo2 = nextPageModel.getRenderInfo();
            if (renderInfo2 == null) {
                renderInfo2 = CollectionsKt__CollectionsKt.emptyList();
            }
            renderInfo.addAll(renderInfo2);
        }
        CopyOnWriteArrayList<RenderInfoItem> renderInfo3 = nextPageModel.getRenderInfo();
        if (renderInfo3 != null) {
            Iterator<RenderInfoItem> it3 = renderInfo3.iterator();
            while (it3.hasNext()) {
                RenderInfoItem next3 = it3.next();
                String strLIZIZ = next3.LIZIZ();
                if (strLIZIZ != null) {
                    if (((LinkedHashMap) LJIIJJI()).get(strLIZIZ) != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("renderInfoMap overwrite! renderId: ");
                        sb4.append(strLIZIZ);
                        CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb4), null);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("put to renderInfoMap, renderId: ");
                    sb5.append(strLIZIZ);
                    CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb5));
                    LJIIJJI().put(strLIZIZ, next3);
                }
            }
        }
        Iterator<T> it4 = nextPageModel.getFlatList().iterator();
        while (it4.hasNext()) {
            ((FeedStructModel) it4.next()).setFeedModel(this.a);
        }
        ArrayList arrayList = new ArrayList(this.n);
        arrayList.addAll(nextPageModel.getFlatList());
        Iterator it5 = arrayList.iterator();
        int i = 0;
        while (it5.hasNext()) {
            Object next4 = it5.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((FeedStructModel) next4).setIndexInFlatList(Integer.valueOf(i));
            i = i2;
        }
        this.n = arrayList;
        Lazy lazy = CachalotALog.LIZ;
    }

    public final void LJII(FeedStructModel feedStructModel) {
        boolean z;
        Boolean boolValueOf;
        Class<?> cls;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assignBusinessData, feedStructModel: ");
        sb.append(System.identityHashCode(feedStructModel));
        sb.append(", id: ");
        sb.append(feedStructModel.getId());
        sb.append(", dataId: ");
        sb.append(feedStructModel.getDataId());
        sb.append(", renderId: ");
        sb.append(feedStructModel.getRenderId());
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        if (feedStructModel.getDataId() != null && feedStructModel.getBusinessDataItem() == null) {
            CachalotALog.LJ("FlatFeedModelToListHelper", "businessDataItem is null, assign from dataMap");
            Map<String, BusinessDataItem> mapLJIIIZ = LJIIIZ();
            String dataId = feedStructModel.getDataId();
            Intrinsics.checkNotNull(dataId);
            BusinessDataItem businessDataItem = (BusinessDataItem) ((LinkedHashMap) mapLJIIIZ).get(dataId);
            if (businessDataItem != null) {
                if (businessDataItem.getData() != null) {
                    if (businessDataItem.getType() != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("dataItem: ");
                        sb2.append(System.identityHashCode(businessDataItem));
                        sb2.append(", dataItem.type: ");
                        sb2.append(businessDataItem.getType());
                        sb2.append(", dataItem.data.class: ");
                        Object data = businessDataItem.getData();
                        if (data != null) {
                            cls = data.getClass();
                        } else {
                            cls = null;
                        }
                        sb2.append(cls);
                        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
                        businessDataItem.setModel(this.a);
                        feedStructModel.setBusinessDataItem(businessDataItem);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Struct ");
                        sb3.append(feedStructModel.getId());
                        sb3.append(" business_data.type is null for data_id ");
                        sb3.append(feedStructModel.getDataId());
                        sb3.append(", fp ");
                        sb3.append(feedStructModel.getFp());
                        sb3.append('.');
                        throw new FlatDataException(StringBuilderCache.release(sb3), 5);
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Struct ");
                    sb4.append(feedStructModel.getId());
                    sb4.append(" business_data.data is null for data_id ");
                    sb4.append(feedStructModel.getDataId());
                    sb4.append(", fp ");
                    sb4.append(feedStructModel.getFp());
                    sb4.append('.');
                    throw new FlatDataException(StringBuilderCache.release(sb4), 3);
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("assignBusinessData, Struct ");
                sb5.append(feedStructModel.getId());
                sb5.append(" data not found for data_id ");
                sb5.append(feedStructModel.getDataId());
                sb5.append(", fp ");
                sb5.append(feedStructModel.getFp());
                sb5.append('.');
                CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb5), null);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Struct ");
                sb6.append(feedStructModel.getId());
                sb6.append(" data not found for data_id ");
                sb6.append(feedStructModel.getDataId());
                sb6.append(", fp ");
                sb6.append(feedStructModel.getFp());
                sb6.append('.');
                throw new FlatDataException(StringBuilderCache.release(sb6), 1);
            }
        } else if (feedStructModel.getDataId() == null) {
            if (feedStructModel.getChildren() == null) {
                if (!this.i && LJIILIIL()) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Struct(");
                    sb7.append(System.identityHashCode(feedStructModel));
                    sb7.append(") ");
                    sb7.append(feedStructModel.getId());
                    sb7.append(" data_id is null.");
                    throw new FlatDataException(StringBuilderCache.release(sb7), 1);
                }
            } else {
                CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
                if (children != null && children.isEmpty() && !this.i && LJIILIIL()) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("Struct(");
                    sb8.append(System.identityHashCode(feedStructModel));
                    sb8.append(") ");
                    sb8.append(feedStructModel.getId());
                    sb8.append(" data_id is null.");
                    throw new FlatDataException(StringBuilderCache.release(sb8), 1);
                }
            }
        }
        if (feedStructModel.getRenderId() != null && feedStructModel.getRenderInfoItem() == null) {
            CachalotALog.LJ("FlatFeedModelToListHelper", "renderInfoItem is null, assign from renderInfoMap");
            Map<String, RenderInfoItem> mapLJIIJJI = LJIIJJI();
            String renderId = feedStructModel.getRenderId();
            Intrinsics.checkNotNull(renderId);
            feedStructModel.setRenderInfoItem((RenderInfoItem) ((LinkedHashMap) mapLJIIJJI).get(renderId));
            if (!this.i && LJIILIIL() && feedStructModel.getRenderInfoItem() == null) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("Struct(");
                sb9.append(System.identityHashCode(feedStructModel));
                sb9.append(") ");
                sb9.append(feedStructModel.getId());
                sb9.append(" render_info not found for render_id ");
                sb9.append(feedStructModel.getRenderId());
                sb9.append('.');
                throw new FlatDataException(StringBuilderCache.release(sb9), 4);
            }
            return;
        }
        if (feedStructModel.getRenderId() == null) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("cur node children status - it.children == null: ");
            if (feedStructModel.getChildren() == null) {
                z = true;
            } else {
                z = false;
            }
            sb10.append(z);
            sb10.append(", it.children?.isEmpty(): ");
            CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModel.getChildren();
            if (children2 != null) {
                boolValueOf = Boolean.valueOf(children2.isEmpty());
            } else {
                boolValueOf = null;
            }
            sb10.append(boolValueOf);
            CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb10));
            if (feedStructModel.getChildren() == null) {
                if (!this.i) {
                    if (!LJIILIIL()) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("Struct(");
                        sb11.append(System.identityHashCode(feedStructModel));
                        sb11.append(") ");
                        sb11.append(feedStructModel.getId());
                        sb11.append(" render_id is null.");
                        CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb11), null);
                        return;
                    }
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("Struct(");
                    sb12.append(System.identityHashCode(feedStructModel));
                    sb12.append(") ");
                    sb12.append(feedStructModel.getId());
                    sb12.append(" render_id is null.");
                    throw new FlatDataException(StringBuilderCache.release(sb12), 2);
                }
                return;
            }
            CopyOnWriteArrayList<FeedStructModel> children3 = feedStructModel.getChildren();
            if (children3 != null && children3.isEmpty() && !this.i) {
                if (!LJIILIIL()) {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("Struct(");
                    sb13.append(System.identityHashCode(feedStructModel));
                    sb13.append(") ");
                    sb13.append(feedStructModel.getId());
                    sb13.append(" render_id is null.");
                    CachalotALog.LIZJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb13), null);
                    return;
                }
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append("Struct(");
                sb14.append(System.identityHashCode(feedStructModel));
                sb14.append(") ");
                sb14.append(feedStructModel.getId());
                sb14.append(" render_id is null.");
                throw new FlatDataException(StringBuilderCache.release(sb14), 2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.ugc.android.cachalot.core.model.FeedStructModel r13, java.util.List<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r14, java.lang.Integer r15, com.alibaba.android.vlayout.LayoutHelper r16) {
        /*
            r12 = this;
            r10 = r16
            r6 = r12
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = r6.a
            r8 = r13
            r8.setFeedModel(r0)
            java.lang.Integer r2 = r8.getLayoutType()
            r5 = 0
            r1 = 1
            if (r2 == 0) goto Le8
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r15)
            if (r0 != 0) goto Le8
            com.alibaba.android.vlayout.LayoutHelper r10 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJIIIZ(r8)
            if (r10 != 0) goto L29
            X.0Z6i r3 = r6.f
            if (r3 == 0) goto Lfa
            int r0 = r2.intValue()
            com.alibaba.android.vlayout.LayoutHelper r10 = r3.get(r0)
        L29:
            r8.setLayoutHelper(r10)
            java.util.concurrent.CopyOnWriteArrayList r0 = r8.getChildren()
            if (r0 == 0) goto Lfd
            java.util.Iterator r4 = r0.iterator()
            r9 = r2
        L37:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lfd
            java.lang.Object r7 = r4.next()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r7 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r7
            kotlin.Lazy r0 = com.ss.ugc.android.cachalot.core.ab.StaggerFlattenLayoutInfoOptimize.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lcd
            java.util.Map r0 = r7.getLayoutInfo()
            if (r0 != 0) goto L64
            java.util.Map r0 = r8.getLayoutInfo()
            if (r0 == 0) goto L64
            java.util.Map r0 = r8.getLayoutInfo()
            r7.setLayoutInfo(r0)
        L64:
            java.lang.Integer r0 = r7.getLayoutType()
            if (r0 != 0) goto L6d
            r7.setLayoutType(r2)
        L6d:
            java.lang.Integer r0 = r7.getLayoutType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 != 0) goto L8f
            java.lang.Integer r9 = r7.getLayoutType()
            com.alibaba.android.vlayout.LayoutHelper r10 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJIIIZ(r7)
            if (r10 != 0) goto L8f
            X.0Z6i r3 = r6.f
            if (r3 == 0) goto Lcb
            if (r9 == 0) goto Lc9
            int r0 = r9.intValue()
        L8b:
            com.alibaba.android.vlayout.LayoutHelper r10 = r3.get(r0)
        L8f:
            java.util.concurrent.CopyOnWriteArrayList r0 = r7.getChildren()
            r11 = r14
            if (r0 == 0) goto Lac
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lac
            boolean r0 = r6.i
            if (r0 == 0) goto Lb0
            java.util.concurrent.CopyOnWriteArrayList r0 = r7.getChildren()
            if (r0 == 0) goto Lb0
            boolean r0 = r0.isEmpty()
            if (r0 != r1) goto Lb0
        Lac:
            r6.LJIIL(r7, r8, r9, r10, r11)
            goto L37
        Lb0:
            java.util.concurrent.CopyOnWriteArrayList r0 = r7.getChildren()
            if (r0 == 0) goto L37
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L37
            r7.setParent(r8)
            r6.LJII(r7)
            r6.LJIIIIZZ(r7, r11, r9, r10)
            goto L37
        Lc9:
            r0 = 1
            goto L8b
        Lcb:
            r10 = r5
            goto L8f
        Lcd:
            java.util.Map r0 = r7.getLayoutInfo()
            if (r0 != 0) goto L64
            java.util.Map r0 = r8.getLayoutInfo()
            if (r0 == 0) goto L64
            java.util.concurrent.CopyOnWriteArrayList r0 = r7.getChildren()
            if (r0 == 0) goto L64
            java.util.Map r0 = r8.getLayoutInfo()
            r7.setLayoutInfo(r0)
            goto L64
        Le8:
            if (r10 != 0) goto L29
            com.alibaba.android.vlayout.LayoutHelper r10 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJIIIZ(r8)
            if (r10 != 0) goto L29
            X.0Z6i r0 = r6.f
            if (r0 == 0) goto Lfa
            com.alibaba.android.vlayout.LayoutHelper r10 = r0.get(r1)
            goto L29
        Lfa:
            r10 = r5
            goto L29
        Lfd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper.LJIIIIZZ(com.ss.ugc.android.cachalot.core.model.FeedStructModel, java.util.List, java.lang.Integer, com.alibaba.android.vlayout.LayoutHelper):void");
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0082: INVOKE (r5 I:java.lang.String) = (r9 I:com.ss.ugc.android.cachalot.core.model.FeedStructModel) VIRTUAL call: com.ss.ugc.android.cachalot.core.model.FeedStructModel.getDataId():java.lang.String A[MD:():java.lang.String (m)] (LINE:84344962), block:B:20:0x0073 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.ss.ugc.android.cachalot.core.model.FeedStructModel] */
    public final void LJIIL(FeedStructModel feedStructModel, FeedStructModel feedStructModel2, Integer num, LayoutHelper layoutHelper, List<FeedStructModel> list) {
        ?? dataId;
        Integer intOrNull;
        try {
            feedStructModel.setParent(feedStructModel2);
            feedStructModel.setFeedModel(this.a);
            feedStructModel.setLayoutType(num);
            if (layoutHelper != null && (this.f14126m || ((Boolean) IgnoreExistLayoutHelperAB.LIZ.getValue()).booleanValue() || FlatFeedModelToListHelperKt.LJIIIZ(feedStructModel) == null)) {
                feedStructModel.setLayoutHelper(layoutHelper);
            }
            LJII(feedStructModel);
            ArrayList arrayList = (ArrayList) list;
            feedStructModel.setIndexInFlatList(Integer.valueOf(arrayList.size()));
            if (this.i && feedStructModel.getRenderInfoItem() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleLeafNode, renderInfoItem == null for data_id ");
                sb.append(feedStructModel.getDataId());
                sb.append(", fp ");
                sb.append(feedStructModel.getFp());
                sb.append('.');
                CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
                return;
            }
            arrayList.add(feedStructModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.co.mo.fla17", "hlea4nod", "java/lang/Exception", ProfileManager.VERSION);
            ICachalotDowngrade iCachalotDowngrade = C0Z1H.LIZ;
            FeedModel feedModel = this.a;
            String dataId2 = dataId.getDataId();
            String containerName = this.a.getContainerName();
            String businessName = this.a.getBusinessName();
            String dataId3 = dataId.getDataId();
            if (dataId3 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(dataId3);
            } else {
                intOrNull = null;
            }
            C0Z1H.LIZIZ(C0Z1H.LIZ(feedModel, dataId2, containerName, businessName, intOrNull, dataId), 100, C0Z1H.LIZIZ, e);
            CachalotEvent cachalotEventLIZJ = C0Z4Q.LIZJ("cachalot_view_parse", this.a.getContainerName(), 4);
            C893910YvK c893910YvK = new C893910YvK();
            cachalotEventLIZJ.LIZLLL = c893910YvK;
            c893910YvK.LIZ("id", String.valueOf(dataId.getId()));
            C893910YvK c893910YvK2 = cachalotEventLIZJ.LIZLLL;
            if (c893910YvK2 != null) {
                c893910YvK2.LIZ("layout_type", String.valueOf(dataId.getLayoutType()));
            }
            C893910YvK c893910YvK3 = cachalotEventLIZJ.LIZLLL;
            if (c893910YvK3 != null) {
                c893910YvK3.LIZ("data_id", String.valueOf(dataId.getDataId()));
            }
            C893910YvK c893910YvK4 = cachalotEventLIZJ.LIZLLL;
            if (c893910YvK4 != null) {
                c893910YvK4.LIZ("render_id", String.valueOf(dataId.getRenderId()));
            }
            C0Z4Q.LJ(cachalotEventLIZJ, e);
            dataId.setError(e);
        }
    }
}
