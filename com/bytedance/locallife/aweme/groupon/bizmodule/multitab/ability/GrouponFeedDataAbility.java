package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability;

import X.AbstractC982700bZR;
import X.C0LQH;
import X.C0LRS;
import X.C547450LSi;
import X.C975950bOY;
import X.C980760bWJ;
import X.C982690bZQ;
import X.C984440bcF;
import X.InterfaceC779410Ub2;
import X.InterfaceC982860bZh;
import X.InterfaceC983730bb6;
import X.InterfaceC984500bcL;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedRefreshOptExp;
import com.ss.android.ugc.aweme.feed.model.Anchor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class GrouponFeedDataAbility extends AbstractC982700bZR implements InterfaceC982860bZh {
    public final CopyOnWriteArrayList<InterfaceC984500bcL> j;
    public final CopyOnWriteArrayList<InterfaceC779410Ub2> k;
    public C0LRS l;

    /* renamed from: m, reason: collision with root package name */
    public C0LRS f7935m;
    public boolean n;

    @Override // X.InterfaceC982860bZh
    public final boolean LJJJI() {
        return this.n;
    }

    @Override // X.InterfaceC982860bZh
    public final C0LRS LJJJJL() {
        return this.l;
    }

    @Override // X.InterfaceC982860bZh
    public final C0LRS LJJJJZ() {
        return this.f7935m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102  */
    @Override // X.InterfaceC982860bZh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL() {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedDataAbility.LJJIJIL():void");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIIIZ(boolean z) {
        this.n = z;
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIIJ(List<NearbyC2CardData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C0LQH.LIZIZ(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedDataAbility(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new CopyOnWriteArrayList<>();
        this.k = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJLIIIIJ(NearbyC2CardData cardData) {
        NearbyC2CardData nearbyC2CardData;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        ArrayList arrayList = new ArrayList(this.c);
        arrayList.remove(cardData);
        C0LRS c0lrs = this.f7935m;
        if (c0lrs != null) {
            nearbyC2CardData = c0lrs.LIZ;
        } else {
            nearbyC2CardData = null;
        }
        if (Intrinsics.areEqual(nearbyC2CardData, cardData)) {
            this.f7935m = null;
        }
        this.l = null;
        this.n = false;
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(arrayList);
        if (nearbyC2FeedDataLJJLIIIJILLIZJL != null) {
            LJJIZ(nearbyC2FeedDataLJJLIIIJILLIZJL);
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIJJ(String str) {
        if (str != null && str.length() != 0) {
            ArrayList arrayList = new ArrayList(this.c);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!Intrinsics.areEqual(((NearbyC2CardData) next).getUniqueId(), str)) {
                    arrayList2.add(next);
                }
            }
            NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
            if (nearbyC2FeedDataLJJLIIIJILLIZJL != null) {
                LJJIZ(nearbyC2FeedDataLJJLIIIJILLIZJL);
            }
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIJJLI(NearbyC2FeedData<NearbyC2CardData> data) {
        List<String> listLIZ;
        String aid;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getExtra() != null && (listLIZ = data.getExtra().LIZ()) != null) {
            for (String str : listLIZ) {
                if (str != null && str.length() != 0) {
                    Iterator<NearbyC2CardData> it = this.c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme aweme = it.next().getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (Intrinsics.areEqual(aid, str)) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIZ(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<ITEM> cardList = data.getCardList();
        String subType = NearbyC2CardSubType.DiamondLynxCard.getSubType();
        if (!(cardList instanceof Collection) || !cardList.isEmpty()) {
            Iterator it = cardList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((NearbyC2CardData) it.next()).getCardSubType(), subType)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : cardList) {
                        if (!Intrinsics.areEqual(((NearbyC2CardData) obj).getCardSubType(), subType)) {
                            arrayList.add(obj);
                        }
                    }
                    cardList.clear();
                    cardList.addAll(arrayList);
                }
            }
        }
        this.h.LJIIJJI.setValue(data);
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJJJ(List<? extends InterfaceC984500bcL> predicates) {
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        if (this.d.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            ArrayList arrayList = new ArrayList(this.c);
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            while (it.hasNext()) {
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
                if (nearbyC2CardData != null) {
                    C984440bcF.LIZ(nearbyC2CardData, predicates, new ALambdaS246S0300000_23(nearbyC2CardData, (NearbyC2CardData) it, (Iterator<? extends NearbyC2CardData>) booleanRef, (Ref.BooleanRef) 7));
                    Aweme aweme = nearbyC2CardData.getAweme();
                    if (aweme != null && aweme.isLive()) {
                        nearbyC2CardData.setNeedReBind(false);
                    }
                }
            }
            if (booleanRef.element && (nearbyC2FeedDataLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(arrayList)) != null) {
                LJJIZ(nearbyC2FeedDataLJJLIIIJILLIZJL);
                return;
            }
            return;
        }
        this.j.addAll(predicates);
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJJLIIL(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isLoadMore() && (!this.c.isEmpty())) {
            ListIterator listIterator = data.getCardList().listIterator();
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasNext()) {
                Aweme aweme = ((NearbyC2CardData) listIterator.next()).getAweme();
                if (aweme != null && !TextUtils.equals(aweme.getAid(), "")) {
                    C975950bOY c975950bOY = C975950bOY.LIZ;
                    String aid = aweme.getAid();
                    List<NearbyC2CardData> list = this.c;
                    c975950bOY.getClass();
                    if (C975950bOY.LIZ(aid, list)) {
                        listIterator.remove();
                        arrayList.add(aweme.getAid());
                    }
                }
            }
        }
    }

    public final NearbyC2FeedData<NearbyC2CardData> LJJLIIIJILLIZJL(List<NearbyC2CardData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        NearbyC2FeedData<NearbyC2CardData> value = this.h.LJIIJJI.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataList) {
            if (obj instanceof NearbyC2CardData) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildFeedDataFromDataList from size[");
        sb.append(dataList.size());
        sb.append("] to size[");
        sb.append(mutableList.size());
        sb.append(']');
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (value != null) {
            return new NearbyC2FeedData<>(mutableList, false, value.getHasMore(), value.isError(), value.getExtra(), 0, null, false, false, null, 0, false, null, null);
        }
        return null;
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJL(InterfaceC779410Ub2 predicate) {
        NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJJLIIIJILLIZJL;
        String aid;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (this.d.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            List removeCondition = CollectionsKt__CollectionsJVMKt.listOf(predicate);
            Intrinsics.checkNotNullParameter(removeCondition, "removeCondition");
            ArrayList arrayList = new ArrayList(this.c);
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            boolean z = false;
            while (it.hasNext()) {
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
                if (C984440bcF.LIZIZ(nearbyC2CardData.getAweme(), removeCondition)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove aweme aid : ");
                    Aweme aweme = nearbyC2CardData.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    CrashlyticsWrapper.log("NearbyC2Feed", StringBuilderCache.release(sb));
                    it.remove();
                    z = true;
                }
                Aweme aweme2 = nearbyC2CardData.getAweme();
                if (aweme2 != null && aweme2.isLive()) {
                    nearbyC2CardData.setNeedReBind(false);
                }
            }
            if (z && (nearbyC2FeedDataLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(arrayList)) != null) {
                LJJIZ(nearbyC2FeedDataLJJLIIIJILLIZJL);
                return;
            }
            return;
        }
        this.k.add(predicate);
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJII(final String str, ArrayList<InterfaceC984500bcL> changeCardData) {
        Intrinsics.checkNotNullParameter(changeCardData, "changeCardData");
        if (str != null && str.length() != 0) {
            changeCardData.add(new InterfaceC984500bcL() { // from class: X.0bh9
                @Override // X.InterfaceC984500bcL
                public final RemoveType LIZ(NearbyC2CardData card) {
                    String idString;
                    Room roomLIZ;
                    IUser iUserAuthor;
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (!card.getHasExposed()) {
                        Aweme aweme = card.getAweme();
                        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (iUserAuthor = roomLIZ.author()) != null) {
                            idString = iUserAuthor.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, str)) {
                            return RemoveType.REMOVE_ALL;
                        }
                    }
                    return RemoveType.NOT_REMOVE;
                }
            });
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIJ(final String str, ArrayList<InterfaceC984500bcL> changeCardData) {
        Intrinsics.checkNotNullParameter(changeCardData, "changeCardData");
        if (str != null && str.length() != 0) {
            changeCardData.add(new InterfaceC984500bcL() { // from class: X.0bea
                @Override // X.InterfaceC984500bcL
                public final RemoveType LIZ(NearbyC2CardData card) {
                    String anchorId;
                    Anchor anchor;
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (!card.getHasExposed()) {
                        Aweme aweme = card.getAweme();
                        if (aweme != null && (anchor = aweme.getAnchor()) != null) {
                            anchorId = anchor.getAnchorId();
                        } else {
                            anchorId = null;
                        }
                        if (Intrinsics.areEqual(anchorId, str)) {
                            return RemoveType.REMOVE_ALL;
                        }
                    }
                    return RemoveType.NOT_REMOVE;
                }
            });
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIL(final String str, ArrayList<InterfaceC984500bcL> changeCardData) {
        Intrinsics.checkNotNullParameter(changeCardData, "changeCardData");
        if (str != null && str.length() != 0) {
            changeCardData.add(new InterfaceC984500bcL() { // from class: X.0bcH
                @Override // X.InterfaceC984500bcL
                public final RemoveType LIZ(NearbyC2CardData card) {
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (Intrinsics.areEqual(card.getUniqueId(), str)) {
                        if (card.getRecommendAfterClickDynamicCard() != null) {
                            return RemoveType.REMOVE_SELF;
                        }
                        return RemoveType.REMOVE_ALL;
                    }
                    if (Intrinsics.areEqual(card.getRecommendAfterClickCardId(), str)) {
                        return RemoveType.REMOVE_RECOMMEND_AFTER;
                    }
                    return RemoveType.NOT_REMOVE;
                }
            });
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIIZ(List<NearbyC2CardData> oldCardList, NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(oldCardList, "oldCardList");
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        Iterator it = oldCardList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                int i2 = i + 1;
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) it.next();
                if (!nearbyC2CardData.getHasExposed()) {
                    break;
                }
                arrayList.add(nearbyC2CardData);
                i = i2;
            } else {
                i = -1;
                break;
            }
        }
        arrayList.addAll(data.getCardList());
        while (i >= 0 && i < oldCardList.size()) {
            NearbyC2CardData nearbyC2CardData2 = oldCardList.get(i);
            if (nearbyC2CardData2.isForceInserted() && i < arrayList.size()) {
                arrayList.add(i, nearbyC2CardData2);
            }
            i++;
        }
        if (arrayList.size() != oldCardList.size()) {
            oldCardList.clear();
            oldCardList.addAll(arrayList);
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIL(boolean z, boolean z2) {
        C2Feed c2Feed;
        OScrollStateHelper oScrollStateHelper;
        String aid;
        String desc;
        boolean z3 = z2;
        int i = 0;
        if (!NearbyC2FeedRefreshOptExp.LIZ()) {
            z3 = false;
        }
        C2Feed c2Feed2 = this.a.LJIILJJIL;
        if (c2Feed2 != null) {
            ArrayList arrayList = new ArrayList();
            List<NearbyC2CardData> list = this.c;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) obj;
                if (nearbyC2CardData instanceof NearbyC2CardData) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("index:");
                    sb.append(i);
                    sb.append(", aweme id:");
                    Aweme aweme = nearbyC2CardData.getAweme();
                    Integer numValueOf = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(", des:");
                    Aweme aweme2 = nearbyC2CardData.getAweme();
                    if (aweme2 != null) {
                        desc = aweme2.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    StringBuilderCache.release(sb);
                    InterfaceC983730bb6 interfaceC983730bb6O4 = this.b.o4();
                    if (interfaceC983730bb6O4 != null) {
                        numValueOf = Integer.valueOf(interfaceC983730bb6O4.Ui());
                    }
                    nearbyC2CardData.updatePositionInData(i, numValueOf);
                    C547450LSi.LIZJ(i, nearbyC2CardData);
                }
                i = i2;
            }
            arrayList.addAll(list);
            C2Feed.feed$default(c2Feed2, arrayList, z, false, z3, 0, 4, null);
        }
        if (z3 && (c2Feed = this.a.LJIILJJIL) != null && (oScrollStateHelper = c2Feed.o) != null) {
            oScrollStateHelper.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
        }
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIILIIL(NearbyC2CardData cardData, int i, int i2) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GrouponFeedDataAbility$insertCardForShowPosition$1(this, new ArrayList(this.c), i, i2, cardData, null), 2, null);
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIFFI(NearbyC2CardData cardData, Integer num, Integer num2) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        ArrayList arrayList = new ArrayList(this.c);
        if (num != null) {
            iIntValue = num.intValue();
        } else if (num2 == null) {
            return;
        } else {
            iIntValue = num2.intValue();
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GrouponFeedDataAbility$insertCardForDataList$1(this, arrayList, iIntValue, cardData, null), 2, null);
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJLI(NearbyC2CardData cardData, String str, String str2) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        C980760bWJ c980760bWJ = this.a.LJIIIIZZ;
        if (c980760bWJ != null && (mutableLiveData = c980760bWJ.i) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return;
        }
        NearbyContainerViewModel nearbyContainerViewModel = this.a.LJII;
        if ((nearbyContainerViewModel != null && !nearbyContainerViewModel.getEnInsertCard()) || this.c.size() <= 1) {
            return;
        }
        NearbyContainerViewModel nearbyContainerViewModel2 = this.a.LJII;
        if (nearbyContainerViewModel2 != null) {
            nearbyContainerViewModel2.setEnInsertCard(false);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GrouponFeedDataAbility$insertCardForPinTop$1(this, str2, new ArrayList(this.c), cardData, str, null), 2, null);
    }
}
