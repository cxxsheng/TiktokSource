package com.bytedance.android.shopping.mall.homepage.card.flexible;

import X.C0N1I;
import X.C0N1N;
import X.C0N1R;
import X.C0NBB;
import X.C591330N1c;
import X.C591350N1e;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.hybrid.data.entity.NativeTemplateItem;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.Cover;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.CoverCommon;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.MainCoverData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.NegFeedBackComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.PriceComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.ProductStyle;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.RecommendComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.TitleComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.WindVaneComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes7.dex */
public final class LayoutFactory {
    public static final Map<Integer, LayoutItem> LIZ = new ConcurrentHashMap();

    public static void LIZIZ(IECNativeDataEngine dataEngine, List list) {
        Intrinsics.checkNotNullParameter(dataEngine, "dataEngine");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final NativeTemplateItem nativeTemplateItem = (NativeTemplateItem) it.next();
            if (nativeTemplateItem.getSchema() != null && nativeTemplateItem.getItemType() != null) {
                String schema = nativeTemplateItem.getSchema();
                Intrinsics.checkNotNull(schema);
                dataEngine.LJFF(schema, new Function4<Boolean, Throwable, String, byte[], Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.card.flexible.LayoutFactory$preloadTemplate$1$1
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str, byte[] bArr) {
                        String str2 = str;
                        byte[] bArr2 = bArr;
                        if (bool.booleanValue() && bArr2 != null) {
                            NativeTemplateItem nativeTemplateItem2 = nativeTemplateItem;
                            try {
                                LayoutItem layoutItem = (LayoutItem) C591350N1e.LIZIZ(new String(bArr2, Charsets.UTF_8), LayoutItem.class);
                                Map<Integer, LayoutItem> map = LayoutFactory.LIZ;
                                Integer itemType = nativeTemplateItem2.getItemType();
                                Intrinsics.checkNotNull(itemType);
                                ((ConcurrentHashMap) map).put(itemType, layoutItem);
                                Lazy lazy = ECMallLogUtil.LIZ;
                                ECMallLogUtil.LIZLLL(C0NBB.LIZIZ, "native template preload success, itemType = " + nativeTemplateItem2.getItemType() + ", from = " + str2 + " ,schema = " + nativeTemplateItem2.getSchema());
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.ho.car.flexible.LayoutFactory$preloadTemplate$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0N1R] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.ViewGroup, java.lang.Object] */
    public static BaseComponent LIZ(ViewGroup parent, LayoutItem layoutItem, final C0N1N ability) {
        BaseComponent recommendComponent;
        C591330N1c c591330N1c;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        Intrinsics.checkNotNullParameter(ability, "ability");
        C591330N1c c591330N1c2 = null;
        if (Intrinsics.areEqual(layoutItem.isContainer(), Boolean.TRUE)) {
            String type = layoutItem.getType();
            if (Intrinsics.areEqual(type, "Frame")) {
                c591330N1c = new C0N1R(ability);
            } else {
                if (Intrinsics.areEqual(type, "Linear")) {
                    c591330N1c = new C591330N1c(ability);
                }
                return c591330N1c2;
            }
            ViewGroup viewGroupLJIIIIZZ = c591330N1c.LJIIIIZZ(parent, layoutItem);
            List<LayoutItem> items = layoutItem.getItems();
            if (items != null) {
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    BaseComponent baseComponentLIZ = LIZ(viewGroupLJIIIIZZ, (LayoutItem) it.next(), ability);
                    if (baseComponentLIZ != null) {
                        c591330N1c.LIZ(baseComponentLIZ);
                    }
                }
            }
            parent.addView(viewGroupLJIIIIZZ);
            c591330N1c2 = c591330N1c;
            return c591330N1c2;
        }
        String type2 = layoutItem.getType();
        if (type2 != null) {
            switch (type2.hashCode()) {
                case -1301794660:
                    if (type2.equals("Recommend")) {
                        recommendComponent = new RecommendComponent(ability);
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
                case -1069806626:
                    if (type2.equals("instant_recommend")) {
                        recommendComponent = new C0N1I(ability);
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
                case -231806087:
                    if (type2.equals("wind_vane")) {
                        recommendComponent = new WindVaneComponent(ability);
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
                case -127810619:
                    if (type2.equals("FeedBack")) {
                        recommendComponent = new NegFeedBackComponent(ability);
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
                case 65299351:
                    if (type2.equals("Cover")) {
                        recommendComponent = new BaseComponent(ability) { // from class: X.0N1d
                            public static final /* synthetic */ int LJIIJ = 0;
                            public final C0N1P LJIIIIZZ;
                            public SimpleDraweeView LJIIIZ;

                            @Override // X.C0N1O
                            public final boolean LIZIZ() {
                                return true;
                            }

                            @Override // X.C0N1O
                            public final void LJFF() {
                            }

                            @Override // X.C0N1O
                            public final String getComponentName() {
                                return "Cover";
                            }

                            @Override // X.C0N1O
                            public final View getView() {
                                return this.LJIIIZ;
                            }

                            @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent
                            public final void LJIIJ() {
                                this.LJIIIIZZ.LJJJJIZL(CollectionsKt__CollectionsKt.mutableListOf("feed_ad_realtime_click_image"));
                            }

                            {
                                super(ability);
                                this.LJIIIIZZ = ability;
                            }

                            @Override // X.C0N1O
                            public final boolean LIZLLL(C590980Mzt event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (Intrinsics.areEqual(event.LIZ(), "global_click")) {
                                    onComponentClick();
                                    return false;
                                }
                                return false;
                            }

                            @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
                            public final void updateData(Object obj) {
                                MainCoverData mainCoverData;
                                Cover cover;
                                String src;
                                float fFloatValue;
                                String backGround;
                                Integer numLJ;
                                Float aspectRatio;
                                super.updateData(obj);
                                if ((obj instanceof MainCoverData) && (mainCoverData = (MainCoverData) obj) != null) {
                                    CoverCommon coverCommon = mainCoverData.getCoverCommon();
                                    if (coverCommon != null && (cover = coverCommon.getCover()) != null && (src = cover.getSrc()) != null) {
                                        ConcurrentHashMap<String, C0N3H> concurrentHashMap = C0N45.LIZ;
                                        Pair pair = TuplesKt.to("ec_na_mall", "ec_na_mall_product");
                                        SimpleDraweeView simpleDraweeView = this.LJIIIZ;
                                        if (simpleDraweeView != null) {
                                            ProductStyle style = mainCoverData.getCoverCommon().getCover().getStyle();
                                            if (style != null && (aspectRatio = style.getAspectRatio()) != null) {
                                                fFloatValue = aspectRatio.floatValue();
                                            } else {
                                                fFloatValue = 1.0f;
                                            }
                                            simpleDraweeView.setAspectRatio(fFloatValue);
                                            ProductStyle style2 = mainCoverData.getCoverCommon().getCover().getStyle();
                                            if (style2 != null && (backGround = style2.getBackGround()) != null && (numLJ = C0N45.LJ(backGround)) != null) {
                                                simpleDraweeView.setBackgroundColor(numLJ.intValue());
                                            }
                                            String bizTag = mainCoverData.getBizTag();
                                            if (bizTag == null) {
                                                bizTag = (String) pair.getFirst();
                                            }
                                            String sceneTag = mainCoverData.getSceneTag();
                                            if (sceneTag == null) {
                                                sceneTag = (String) pair.getSecond();
                                            }
                                            if (!C585190MqY.LIZIZ(simpleDraweeView, src, bizTag, sceneTag)) {
                                                simpleDraweeView.setImageURI(src);
                                            }
                                        }
                                    }
                                    this.LJ = mainCoverData.getSchema();
                                    this.LJFF = mainCoverData.getEventNames();
                                }
                            }

                            @Override // X.C0N1O
                            public final View LIZJ(ViewGroup parent2, LayoutItem layoutItem2) {
                                Intrinsics.checkNotNullParameter(parent2, "parent");
                                Intrinsics.checkNotNullParameter(layoutItem2, "layoutItem");
                                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(parent2.getContext());
                                this.LJIIIZ = simpleDraweeView;
                                Intrinsics.checkNotNull(simpleDraweeView);
                                LJIIIZ(parent2, simpleDraweeView, layoutItem2.getParams(), layoutItem2.getId());
                                SimpleDraweeView simpleDraweeView2 = this.LJIIIZ;
                                Intrinsics.checkNotNull(simpleDraweeView2);
                                return simpleDraweeView2;
                            }
                        };
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
                case 77381929:
                    if (type2.equals("Price")) {
                        recommendComponent = new PriceComponent(ability);
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
                case 80818744:
                    if (type2.equals("Title")) {
                        recommendComponent = new TitleComponent(ability);
                        parent.addView(recommendComponent.LIZJ(parent, layoutItem));
                        return recommendComponent;
                    }
                    break;
            }
        }
        return null;
    }
}
