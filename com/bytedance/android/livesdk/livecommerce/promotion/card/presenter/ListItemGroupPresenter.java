package com.bytedance.android.livesdk.livecommerce.promotion.card.presenter;

import X.C0BPP;
import X.C0OOT;
import X.C0OOW;
import X.C2214481Bf1;
import X.C2346221Gm1;
import X.C621580OJl;
import X.InterfaceC622900OOn;
import X.InterfaceC622950OOs;
import X.InterfaceC623140OPl;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCardArgument;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemButtonModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemInfoWidgetContainer;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemPriceAreaModule;
import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECTagAndSalePointWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ListItemGroupPresenter extends QPresenter {
    public final LivePromotionCardArgs a;
    public final Map<PromotionCardModuleName, Integer> b;
    public C0OOT c;
    public PromotionCardItem d;
    public Disposable e;
    public boolean f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        release();
    }

    public final void U() {
        ListItemButtonModule listItemButtonModule = (ListItemButtonModule) getQuery().find(R.id.oq__res_0x7f0a627d).view();
        PromotionCardItem promotionCardItem = this.d;
        if (promotionCardItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem = null;
        }
        listItemButtonModule.LIZIZ(promotionCardItem);
    }

    public final void release() {
        if (this.f) {
            this.g = true;
        }
        T(false);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        ((ListItemPriceAreaModule) getQuery().find(R.id.e1p).view()).LIZJ();
        ((ListItemInfoWidgetContainer) getQuery().find(R.id.pih).view()).LIZLLL();
        ((ListItemInfoWidgetContainer) getQuery().find(R.id.pq9).view()).LIZLLL();
        getQuery().find(R.id.ort).view().getClass();
    }

    public final void onClick() {
        String strAppendIndexIfInList;
        String str;
        PromotionCardItem promotionCardItem = this.d;
        PromotionCardItem promotionCardItem2 = null;
        if (promotionCardItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem = null;
        }
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        int ironIndex = eCUIPromotion.getIronIndex();
        LivePromotionCardArgument.BtmInfo btmInfo = this.a.getBtmInfo();
        if (btmInfo != null) {
            strAppendIndexIfInList = btmInfo.appendIndexIfInList(new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotion.card.presenter.ListItemGroupPresenter$onClick$btm$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LivePromotionCardArgument.BtmInfo) obj).getItemBtm();
                }
            }, ironIndex);
        } else {
            strAppendIndexIfInList = null;
        }
        if (strAppendIndexIfInList == null) {
            str = "";
        } else {
            str = strAppendIndexIfInList;
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.TRUE);
        btmItemBuilder.withView(getView());
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(getView()), strAppendIndexIfInList);
        LivePromotionCardArgs livePromotionCardArgs = this.a;
        PromotionCardItem promotionCardItem3 = this.d;
        if (promotionCardItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem3 = null;
        }
        livePromotionCardArgs.LIZ(promotionCardItem3.a, "blank", true, strAppendIndexIfInList, btmItemBuilder, getView());
        IPromotionJumpDispatcher iPromotionJumpDispatcher = this.a.LJI;
        Context context = getQContext().context();
        PromotionCardItem promotionCardItem4 = this.d;
        if (promotionCardItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
        } else {
            promotionCardItem2 = promotionCardItem4;
        }
        iPromotionJumpDispatcher.LJII(context, "blank", promotionCardItem2.a.b, btmModelLIZLLL, null, getView(), null);
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Live").LIZLLL(MapsKt__MapsKt.mapOf(TuplesKt.to("promotion_id", eCUIPromotion.getPromotionId()), TuplesKt.to("product_id", eCUIPromotion.getProductId())), "good_list", "cell_blank");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W() {
        boolean zAreEqual;
        InterfaceC622900OOn interfaceC622900OOnLIZ;
        boolean z;
        InterfaceC623140OPl parentContainer;
        boolean z2 = true;
        if (this.c == null) {
            C0OOT c0oot = new C0OOT(getQContext().context(), this.a);
            this.c = c0oot;
            List<? extends InterfaceC623140OPl> list = CollectionsKt__CollectionsKt.listOf((Object[]) new ListItemInfoWidgetContainer[]{getQuery().find(R.id.pih).view(), getQuery().find(R.id.pq9).view()});
            Intrinsics.checkNotNullParameter(list, "list");
            c0oot.LIZIZ = list;
        }
        PromotionCardItem promotionCardItem = this.d;
        C0OOT c0oot2 = null;
        if (promotionCardItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem = null;
        }
        IPromotionUIConfig.Style styleLIZ = promotionCardItem.c.LIZ(PromotionCardModuleName.InfoAreaModule);
        if (styleLIZ != null) {
            zAreEqual = Intrinsics.areEqual(styleLIZ.isVisibility(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C0OOT c0oot3 = this.c;
            if (c0oot3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                c0oot2 = c0oot3;
            }
            Iterator<T> it = c0oot2.LIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC623140OPl) it.next()).hide();
            }
            return;
        }
        C0OOT c0oot4 = this.c;
        if (c0oot4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            c0oot4 = null;
        }
        PromotionCardItem promotionCardItem2 = this.d;
        if (promotionCardItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem2 = null;
        }
        C621580OJl data = promotionCardItem2.a;
        ALambdaS951S0100000_14 aLambdaS951S0100000_14 = new ALambdaS951S0100000_14(this, 12);
        c0oot4.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        boolean zLIZIZ = c0oot4.LJFF.LIZIZ(data);
        boolean zLIZIZ2 = c0oot4.LJI.LIZIZ(data);
        boolean zLIZIZ3 = c0oot4.LJII.LIZIZ(data);
        boolean zLIZIZ4 = c0oot4.LJIIIIZZ.LIZIZ(data);
        boolean zLIZIZ5 = c0oot4.LJIIIZ.LIZIZ(data);
        InterfaceC622900OOn interfaceC622900OOnLIZ2 = c0oot4.LIZLLL;
        if (!interfaceC622900OOnLIZ2.LIZIZ(data)) {
            interfaceC622900OOnLIZ2 = c0oot4.LJ;
            if (!interfaceC622900OOnLIZ2.LIZIZ(data)) {
                interfaceC622900OOnLIZ2 = null;
            }
        }
        if (interfaceC622900OOnLIZ2 != null) {
            interfaceC622900OOnLIZ = C0OOT.LIZ(data, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC622900OOn[]{c0oot4.LJII, c0oot4.LJIIIIZZ, c0oot4.LJI, c0oot4.LJFF}));
            if (Intrinsics.areEqual(interfaceC622900OOnLIZ, c0oot4.LJII)) {
                interfaceC622900OOnLIZ = interfaceC622900OOnLIZ2;
                interfaceC622900OOnLIZ2 = c0oot4.LJII;
            }
        } else if (zLIZIZ4) {
            interfaceC622900OOnLIZ2 = c0oot4.LJIIIIZZ;
            interfaceC622900OOnLIZ = C0OOT.LIZ(data, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC622900OOn[]{c0oot4.LJII, c0oot4.LJFF, c0oot4.LJI}));
        } else if (zLIZIZ3) {
            interfaceC622900OOnLIZ2 = c0oot4.LJII;
            interfaceC622900OOnLIZ = C0OOT.LIZ(data, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC622900OOn[]{c0oot4.LJFF, c0oot4.LJI}));
        } else if (zLIZIZ && zLIZIZ2) {
            interfaceC622900OOnLIZ2 = c0oot4.LJFF;
            interfaceC622900OOnLIZ = c0oot4.LJI;
        } else {
            interfaceC622900OOnLIZ2 = C0OOT.LIZ(data, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC622900OOn[]{c0oot4.LJFF, c0oot4.LJI}));
            interfaceC622900OOnLIZ = null;
        }
        if (zLIZIZ5) {
            if (interfaceC622900OOnLIZ2 == null) {
                interfaceC622900OOnLIZ2 = c0oot4.LJIIIZ;
            } else if (interfaceC622900OOnLIZ == null) {
                interfaceC622900OOnLIZ = c0oot4.LJIIIZ;
            }
        }
        List<InterfaceC622900OOn> factoryList = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new InterfaceC622900OOn[]{interfaceC622900OOnLIZ2, interfaceC622900OOnLIZ});
        Intrinsics.checkNotNullParameter(factoryList, "factoryList");
        if (!c0oot4.LIZIZ.isEmpty()) {
            int i = 0;
            for (InterfaceC622900OOn interfaceC622900OOn : factoryList) {
                if (i >= c0oot4.LIZIZ.size()) {
                    break;
                }
                if (interfaceC622900OOn.LIZIZ(data)) {
                    InterfaceC622950OOs currentWidget = c0oot4.LIZIZ.get(i).getCurrentWidget();
                    if (currentWidget == null || !Intrinsics.areEqual(currentWidget.getType(), interfaceC622900OOn.getType())) {
                        c0oot4.LIZIZ.get(i).LIZ();
                        currentWidget = interfaceC622900OOn.LIZ(c0oot4.LIZ, c0oot4.LIZJ);
                        if (currentWidget.LIZ() && (parentContainer = currentWidget.getParentContainer()) != null) {
                            parentContainer.LIZ();
                        }
                        c0oot4.LIZIZ.get(i).LIZJ(currentWidget);
                    }
                    c0oot4.LIZIZ.get(i).show();
                    currentWidget.LIZIZ(data);
                    i++;
                }
            }
            List<? extends InterfaceC623140OPl> list2 = c0oot4.LIZIZ;
            Iterator<T> it2 = list2.subList(i, list2.size()).iterator();
            while (it2.hasNext()) {
                ((InterfaceC623140OPl) it2.next()).hide();
            }
        }
        ECUIPromotion eCUIPromotion = data.a;
        Iterator it3 = factoryList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (next instanceof C0OOW) {
                if (next != null) {
                    z = true;
                }
            }
        }
        z = false;
        eCUIPromotion.isShowUserRightsTag = z;
        List<? extends InterfaceC623140OPl> list3 = c0oot4.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (((InterfaceC623140OPl) obj).LIZIZ()) {
                arrayList.add(obj);
            }
        }
        Integer numValueOf = Integer.valueOf(arrayList.size());
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((InterfaceC623140OPl) it4.next()).getCurrentWidget());
        }
        if (!arrayList2.isEmpty()) {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                InterfaceC622950OOs interfaceC622950OOs = (InterfaceC622950OOs) it5.next();
                if (interfaceC622950OOs instanceof ECTagAndSalePointWidget) {
                    ECTagAndSalePointWidget eCTagAndSalePointWidget = (ECTagAndSalePointWidget) interfaceC622950OOs;
                    C0BPP c0bpp = eCTagAndSalePointWidget.i;
                    if (c0bpp == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("salePointLayout1");
                        c0bpp = null;
                    }
                    if (c0bpp.getVisibility() == 0) {
                        break;
                    }
                    C0BPP c0bpp2 = eCTagAndSalePointWidget.j;
                    if (c0bpp2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("salePointLayout2");
                        c0bpp2 = null;
                    }
                    if (c0bpp2.getVisibility() == 0) {
                        break;
                    }
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        aLambdaS951S0100000_14.invoke(numValueOf, Boolean.valueOf(z2));
    }

    public final void V(UpdateType updateType) {
        ListItemImageAreaModule listItemImageAreaModule = (ListItemImageAreaModule) getQuery().find(R.id.ort).view();
        PromotionCardItem promotionCardItem = this.d;
        if (promotionCardItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            promotionCardItem = null;
        }
        listItemImageAreaModule.LIZ(promotionCardItem, updateType);
    }

    public final void T(boolean z) {
        C2346221Gm1.LIZJ(getQuery().find(R.id.tv_title).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.pih).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.pq9).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.e1p).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.oq__res_0x7f0a627d).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.oq__res_0x7f0a627c).view(), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0336  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r23) {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.presenter.ListItemGroupPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public ListItemGroupPresenter(LivePromotionCardArgs argument, Map<PromotionCardModuleName, Integer> moduleIdMap) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(moduleIdMap, "moduleIdMap");
        this.a = argument;
        this.b = moduleIdMap;
    }
}
