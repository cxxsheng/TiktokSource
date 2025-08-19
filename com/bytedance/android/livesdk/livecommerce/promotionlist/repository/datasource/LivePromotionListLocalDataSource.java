package com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource;

import X.C0OM2;
import X.C0OP6;
import X.C0OQ3;
import X.C0OUH;
import X.C0OV6;
import X.C2301751EwU;
import X.C2345421Gkj;
import X.C2345571Gky;
import X.C2346331GmC;
import X.C2346701Gmn;
import X.C623230OPu;
import X.C623880OSh;
import X.C624140OTh;
import X.InterfaceC2345491Gkq;
import Y.AComparatorS78S0000000_25;
import android.util.LruCache;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.model.promotion.ECUIPromotionClientData;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryConfig;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$RelatedInfoId;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;

/* loaded from: classes48.dex */
public final class LivePromotionListLocalDataSource implements InterfaceC2345491Gkq {
    public final C0OV6 LIZ;
    public final LivePromotionListLocalDataSourceUpdateDelegate LIZIZ;
    public Function0<? extends List<? extends C0OP6>> LIZJ;
    public C623230OPu LIZLLL;
    public C0OP6 LJFF;
    public C2345421Gkj LJII;
    public PromotionCategory LJIIIIZZ;
    public List<PromotionCategory> LJIIIZ;
    public final C2346701Gmn LJIIL;
    public final LruCache<String, C623230OPu> LJ = new LruCache<>(EComABUtils.liveListCacheTabDataCount());
    public final List<String> LJI = new ArrayList();
    public C2301751EwU LJIIJ = new C2301751EwU(0);
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(27));

    @Override // X.InterfaceC2345491Gkq
    public final void LJFF() {
        this.LJIIIIZZ = null;
    }

    @Override // X.InterfaceC2345491Gkq
    public final LivePromotionListLocalDataSourceUpdateDelegate LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2345491Gkq
    public final C2345421Gkj LJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC2345491Gkq
    public final PromotionCategory LJII() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC2345491Gkq
    public final C0OP6 LJIIJJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2345491Gkq
    public final void LIZJ() {
        this.LIZLLL = null;
        this.LJ.evictAll();
    }

    public final List<C0OP6> LJIILLIIL() {
        PromotionCategory promotionCategory = this.LJIIIIZZ;
        boolean z = false;
        if (promotionCategory != null && !promotionCategory.isAllTab()) {
            z = true;
        }
        if (!z) {
            Function0<? extends List<? extends C0OP6>> function0 = this.LIZJ;
            if (function0 == null) {
                return null;
            }
            return (List) function0.invoke();
        }
        C623230OPu c623230OPu = this.LIZLLL;
        if (c623230OPu == null) {
            return null;
        }
        return c623230OPu.LIZ();
    }

    @Override // X.InterfaceC2345491Gkq
    public final List<C0OP6> LJIIJ() {
        List<? extends C0OP6> listInvoke;
        ArrayList arrayList = new ArrayList();
        Function0<? extends List<? extends C0OP6>> function0 = this.LIZJ;
        if (function0 != null && (listInvoke = function0.invoke()) != null) {
            arrayList.addAll(listInvoke);
        }
        C623230OPu c623230OPu = this.LIZLLL;
        if (c623230OPu != null) {
            arrayList.addAll(c623230OPu.LIZ());
        }
        Iterator<T> it = this.LJ.snapshot().values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((C623230OPu) it.next()).LIZ());
        }
        return arrayList;
    }

    public final List<Pair<String, C623230OPu>> LJIIZILJ() {
        ArrayList arrayList = new ArrayList();
        C623230OPu c623230OPu = this.LIZLLL;
        if (c623230OPu != null) {
            arrayList.add(TuplesKt.to("", c623230OPu));
        }
        Map<String, C623230OPu> mapSnapshot = this.LJ.snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        for (Map.Entry<String, C623230OPu> entry : mapSnapshot.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC2345491Gkq
    public final C623230OPu LIZLLL(String uniqueIndex) {
        Intrinsics.checkNotNullParameter(uniqueIndex, "uniqueIndex");
        if (Intrinsics.areEqual(uniqueIndex, "")) {
            return this.LIZLLL;
        }
        return this.LJ.get(uniqueIndex);
    }

    @Override // X.InterfaceC2345491Gkq
    public final void LJIIIZ(String uniqueIndex) {
        Intrinsics.checkNotNullParameter(uniqueIndex, "uniqueIndex");
        if (Intrinsics.areEqual(uniqueIndex, "")) {
            this.LIZLLL = null;
        } else {
            this.LJ.remove(uniqueIndex);
        }
    }

    public final void LJIJI(String str) {
        List<String> list = this.LJI;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), str)) {
                    return;
                }
            }
        }
        if (str == null) {
            str = "";
        }
        list.add(str);
    }

    @Override // X.InterfaceC2345491Gkq
    public final void LIZIZ(PromotionCategory promotionCategory) {
        String id;
        String categoryType;
        String string;
        String uniqueIndex;
        this.LJIIIIZZ = promotionCategory;
        if (promotionCategory != null) {
            promotionCategory.setSelected(true);
        }
        C0OM2 c0om2 = this.LJIIJ.LIZJ;
        if (c0om2 != null) {
            String name = null;
            if (promotionCategory != null) {
                id = promotionCategory.getId();
            } else {
                id = null;
            }
            c0om2.LIZ = id;
            if (promotionCategory != null) {
                categoryType = promotionCategory.getCategoryType();
            } else {
                categoryType = null;
            }
            c0om2.LIZIZ = categoryType;
            List<PromotionCategory> list = this.LJIIIZ;
            if (list != null) {
                string = Integer.valueOf(Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends PromotionCategory>) list, promotionCategory) + 1).intValue()).toString();
            } else {
                string = null;
            }
            c0om2.LIZJ = string;
            if (promotionCategory != null) {
                uniqueIndex = promotionCategory.getUniqueIndex();
            } else {
                uniqueIndex = null;
            }
            c0om2.LIZLLL = uniqueIndex;
            if (promotionCategory != null) {
                name = promotionCategory.getName();
            }
            c0om2.LJ = name;
        }
    }

    @Override // X.InterfaceC2345491Gkq
    public final void LJI(List<? extends C0OP6> promotions) {
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        for (C0OP6 c0op6 : promotions) {
            ECUIPromotionClientData clientData = c0op6.getClientData();
            C2301751EwU c2301751EwU = this.LJIIJ;
            clientData.LJII = c2301751EwU.LJ;
            c0op6.setPromotionListHeaderLabelNames(c2301751EwU.LIZIZ);
            ECUIPromotionClientData clientData2 = c0op6.getClientData();
            C2301751EwU c2301751EwU2 = this.LJIIJ;
            clientData2.LJI = c2301751EwU2.LIZJ;
            C2346331GmC c2346331GmC = c2301751EwU2.LJFF;
            if (c2346331GmC != null) {
                c0op6.getClientData().LIZJ = c2346331GmC.LIZ;
                c0op6.getClientData().LIZLLL = c2346331GmC.LIZJ;
            }
        }
    }

    public final void LJIILL(List<PromotionCategory> list) {
        for (PromotionCategory promotionCategory : CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.filterNotNull((List) ((CategoryConfig) this.LJIIJJI.getValue()).LIZ.getValue()), new AComparatorS78S0000000_25(16))) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() >= promotionCategory.getNativeIndex()) {
                if (!list.isEmpty()) {
                    Iterator<PromotionCategory> it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getUniqueIndex(), promotionCategory.getUniqueIndex())) {
                            break;
                        }
                    }
                }
                arrayList.add(promotionCategory.getNativeIndex(), promotionCategory);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource] */
    @Override // X.InterfaceC2345491Gkq
    public final List<PromotionCategory> LJIILJJIL(List<PromotionCategory> newCategories) {
        PromotionCategory promotionCategory;
        boolean z;
        Object next;
        boolean needReload;
        Object next2;
        Intrinsics.checkNotNullParameter(newCategories, "newCategories");
        List<PromotionCategory> list = this.LJIIIZ;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((PromotionCategory) next2).getSelected()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            promotionCategory = (PromotionCategory) next2;
        } else {
            promotionCategory = null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.LJIIIZ != null && (!r0.isEmpty())) {
            List<PromotionCategory> list2 = this.LJIIIZ;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : newCategories) {
                PromotionCategory promotionCategory2 = (PromotionCategory) obj;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((PromotionCategory) it2.next()).getUniqueIndex(), promotionCategory2.getUniqueIndex())) {
                            break;
                        }
                    }
                }
                if (!promotionCategory2.getDisableAppend()) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            LJIILL(arrayList);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                PromotionCategory promotionCategory3 = (PromotionCategory) it3.next();
                Iterator it4 = newCategories.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(((PromotionCategory) next).getUniqueIndex(), promotionCategory3.getUniqueIndex())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PromotionCategory promotionCategory4 = (PromotionCategory) next;
                if (promotionCategory4 == null) {
                    C2345571Gky c2345571Gky = PromotionCategory.Companion;
                    String uniqueIndex = promotionCategory3.getUniqueIndex();
                    c2345571Gky.getClass();
                    if (!C2345571Gky.LIZIZ(uniqueIndex) && !C2345571Gky.LIZJ(promotionCategory3.getUniqueIndex())) {
                        promotionCategory3.setHasPromotions(false);
                        promotionCategory3.setNeedReload(true);
                    }
                }
                promotionCategory3.setHasPromotions(true);
                if (promotionCategory4 != null) {
                    needReload = promotionCategory4.getNeedReload();
                } else {
                    needReload = true;
                }
                promotionCategory3.setNeedReload(needReload);
                C2345571Gky c2345571Gky2 = PromotionCategory.Companion;
                String uniqueIndex2 = promotionCategory3.getUniqueIndex();
                c2345571Gky2.getClass();
                if (C2345571Gky.LIZJ(uniqueIndex2)) {
                    promotionCategory3.setNeedReload(false);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                PromotionCategory promotionCategory5 = (PromotionCategory) it5.next();
                if (promotionCategory != null && Intrinsics.areEqual(promotionCategory.getUniqueIndex(), promotionCategory5.getUniqueIndex())) {
                    z = true;
                } else {
                    z = false;
                }
                promotionCategory5.setSelected(z);
            }
            Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
            LiveListTabResortAbility liveListTabResortAbility = (LiveListTabResortAbility) C623880OSh.LIZ().LIZ().get("tab_resort");
            List listLJFF = arrayList;
            if (liveListTabResortAbility != null) {
                listLJFF = liveListTabResortAbility.LJFF(arrayList, false);
            }
            this.LJIIIZ = listLJFF;
            return listLJFF;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public LivePromotionListLocalDataSource(C0OV6 c0ov6, LivePromotionListCacheCenter livePromotionListCacheCenter) {
        Object objCreateFailure;
        this.LIZ = c0ov6;
        this.LIZIZ = new LivePromotionListLocalDataSourceUpdateDelegate(this, livePromotionListCacheCenter);
        try {
            boolean z = EntryController.T1;
            objCreateFailure = new JSONArray(ControllerCenter.LJ(null, null).LJJLIIIJLLLLLLLZ().LIZLLL(IRelatedInfoManager$RelatedInfoId.SEARCH_PRODUCT_ID_LIST.getIdStr(), IRelatedInfoManager$Scene.PROMOTION_LIST));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.rep.dat3.liv516", "chisneedyslo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JSONArray jSONArray = (JSONArray) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        if (jSONArray != null && jSONArray.length() != 0) {
            this.LJIIL = new C2346701Gmn();
        }
    }

    public final void LJIJ(C0OP6 c0op6, List<String> list, boolean z) {
        String promotionId;
        String promotionId2;
        Integer numValueOf;
        ECRoomState eCRoomStateLJJJJZ;
        ECUIPromotionClientData clientData;
        C0OP6 c0op62 = this.LJFF;
        if (c0op62 != null) {
            promotionId = c0op62.getPromotionId();
        } else {
            promotionId = null;
        }
        if (c0op6 != null) {
            promotionId2 = c0op6.getPromotionId();
        } else {
            promotionId2 = null;
        }
        if (!Intrinsics.areEqual(promotionId, promotionId2)) {
            ((ArrayList) this.LJI).clear();
            if (list != null) {
                ((ArrayList) this.LJI).addAll(list);
            }
        }
        this.LJFF = c0op6;
        if (c0op6 != null) {
            c0op6.setExplainType(2);
        }
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_ENABLE_TOP_PROMOTION_APPEND_LISTLEVELSTATE() && c0op6 != null && (clientData = c0op6.getClientData()) != null) {
            clientData.LJI = this.LJIIJ.LIZJ;
        }
        Iterator it = ((ArrayList) LJIIZILJ()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.getFirst();
            C623230OPu c623230OPu = (C623230OPu) pair.getSecond();
            if (!((ArrayList) this.LJI).contains(str)) {
                PromotionCategory.Companion.getClass();
                if (!C2345571Gky.LIZIZ(str)) {
                    C0OV6 c0ov6 = this.LIZ;
                    if (c0ov6 != null && (eCRoomStateLJJJJZ = c0ov6.LJJJJZ()) != null) {
                        numValueOf = Integer.valueOf(eCRoomStateLJJJJZ.getInstantType());
                    } else {
                        numValueOf = null;
                    }
                    if (!C0OUH.LIZ(numValueOf, ECLiveABUtils.INSTANCE.getECOM_LIVE_OTHER_TAB_SHOW_TOP_EXPLAIN_CARD())) {
                        c623230OPu.LIZIZ(null, z);
                    }
                }
            }
            c623230OPu.LIZIZ(c0op6, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    @Override // X.InterfaceC2345491Gkq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.List<X.C0OP6>, java.util.List<X.C0OQ3>> LJIIL(java.lang.String r9, java.lang.String r10, X.C2345421Gkj r11, int r12) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource.LJIIL(java.lang.String, java.lang.String, X.1Gkj, int):kotlin.Pair");
    }

    @Override // X.InterfaceC2345491Gkq
    public final void LJIIIIZZ(String uniqueIndex, List<? extends C0OP6> list, int i, int i2, int i3, List<C0OQ3> removedPromotion) {
        Intrinsics.checkNotNullParameter(uniqueIndex, "uniqueIndex");
        Intrinsics.checkNotNullParameter(removedPromotion, "removedPromotion");
        if (list == null) {
            return;
        }
        if (Intrinsics.areEqual(uniqueIndex, "")) {
            this.LIZLLL = new C623230OPu(i, i2, i3, list, removedPromotion);
        } else {
            this.LJ.put(uniqueIndex, new C623230OPu(i, i2, i3, list, removedPromotion));
        }
    }

    @Override // X.InterfaceC2345491Gkq
    public final void LJIILIIL(boolean z, boolean z2, int i, int i2, String str, boolean z3, List<? extends C0OP6> promotions, Function0<? extends List<? extends C0OP6>> getCurrentPromotions) {
        List<C624140OTh> list;
        int iIntValue;
        C0OP6 c0op6;
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        Intrinsics.checkNotNullParameter(getCurrentPromotions, "getCurrentPromotions");
        if (this.LJIIL != null) {
            Iterator<T> it = promotions.iterator();
            while (it.hasNext()) {
                ((C0OP6) it.next()).setDynamicSlot(null);
            }
        }
        C2346701Gmn c2346701Gmn = this.LJIIL;
        int realIndex = 0;
        if (c2346701Gmn != null) {
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, 0);
            PromotionCategory.Companion.getClass();
            if (C2345571Gky.LIZIZ(str) && iCoerceAtLeast == 0 && (list = c2346701Gmn.LIZ) != null) {
                for (C624140OTh c624140OTh : list) {
                    if (c624140OTh.LIZ() != null && r0.intValue() - 1 >= 0 && promotions.size() > iIntValue && (c0op6 = (C0OP6) CollectionsKt___CollectionsKt.getOrNull(promotions, iIntValue)) != null) {
                        c0op6.setDynamicSlot(c624140OTh);
                    }
                }
            }
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LivePromotionListLocalDataSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUIPromotionByListRawData offset = ");
        sb.append(i2);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        for (C0OP6 c0op62 : promotions) {
            ECUIPromotionClientData clientData = c0op62.getClientData();
            C2301751EwU c2301751EwU = this.LJIIJ;
            clientData.LJII = c2301751EwU.LJ;
            c0op62.setHasFlagShopTag(c2301751EwU.LIZ);
            c0op62.setPromotionListHeaderLabelNames(this.LJIIJ.LIZIZ);
            c0op62.getClientData().LJI = this.LJIIJ.LIZJ;
            c0op62.getClientData().LIZIZ = !z3;
            C2346331GmC c2346331GmC = this.LJIIJ.LJFF;
            if (c2346331GmC != null) {
                c0op62.getClientData().LIZJ = c2346331GmC.LIZ;
                c0op62.getClientData().LIZLLL = c2346331GmC.LIZJ;
            }
        }
        if (z) {
            for (Object obj : promotions) {
                int i3 = realIndex + 1;
                if (realIndex < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0OP6 c0op63 = (C0OP6) obj;
                if (i != 0) {
                    realIndex = c0op63.getRealIndex();
                }
                c0op63.setLocalNum(realIndex);
                realIndex = i3;
            }
            return;
        }
        if (z2) {
            for (Object obj2 : promotions) {
                int i4 = realIndex + 1;
                if (realIndex < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0OP6 c0op64 = (C0OP6) obj2;
                if (i != 0) {
                    realIndex = c0op64.getRealIndex();
                }
                c0op64.setLocalNum(realIndex);
                realIndex = i4;
            }
            return;
        }
        if (i == 0) {
            int i5 = 0;
            for (Object obj3 : promotions) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((C0OP6) obj3).setLocalNum(i5);
                i5 = i6;
            }
            for (Object obj4 : getCurrentPromotions.invoke()) {
                int i7 = realIndex + 1;
                if (realIndex < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((C0OP6) obj4).setLocalNum(realIndex + promotions.size());
                realIndex = i7;
            }
            return;
        }
        for (Object obj5 : promotions) {
            int i8 = realIndex + 1;
            if (realIndex < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0OP6 c0op65 = (C0OP6) obj5;
            c0op65.setLocalNum(c0op65.getRealIndex());
            realIndex = i8;
        }
    }
}
