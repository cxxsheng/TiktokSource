package com.bytedance.android.shopping.mall.homepage.card.flexible;

import X.C0N1N;
import X.C0N1O;
import X.C0N1P;
import X.C0N1Q;
import X.C0NBB;
import X.C588810MwO;
import X.C588990Mwg;
import X.C590980Mzt;
import X.C591350N1e;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.NativeTemplateItem;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.CardOnShowMonitorAbility;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedFrameLayout;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.Schema;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Extra;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.FlexibleNativeCardData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Product;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.ProductExtra;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes7.dex */
public class ECMallFlexibleNativeCard extends BaseViewHolder {
    public final ViewGroup p;
    public final C588810MwO q;
    public final C0N1N r;
    public C0N1O s;

    /* renamed from: t, reason: collision with root package name */
    public FlexibleNativeCardData f7171t;
    public final Map<String, C0N1O> u;
    public boolean v;
    public boolean w;
    public String x;
    public boolean y;
    public Map<String, Object> z;

    public void l2(List<String> eventNames) {
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        super.onRelease();
        Iterator it = ((LinkedHashMap) this.u).keySet().iterator();
        while (it.hasNext()) {
            C0N1O c0n1o = (C0N1O) ((LinkedHashMap) this.u).get(it.next());
            if (c0n1o != null) {
                c0n1o.onRelease();
            }
        }
    }

    public void m2() {
        List<ComponentDataItem> components;
        FlexibleNativeCardData flexibleNativeCardData = this.f7171t;
        if (flexibleNativeCardData != null && (components = flexibleNativeCardData.getComponents()) != null) {
            for (ComponentDataItem componentDataItem : components) {
                C0N1O c0n1o = (C0N1O) ((LinkedHashMap) this.u).get(componentDataItem.getId());
                if (c0n1o != null) {
                    c0n1o.updateData(componentDataItem.getData());
                    c0n1o.LJII(this, componentDataItem.getComponentEvents(), componentDataItem.getGlobalEvents());
                }
            }
        }
        this.w = false;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onCreate() {
        ECHybridDataEngine eCHybridDataEngine;
        ECHybridConfigDTO eCHybridConfigDTO;
        List<NativeTemplateItem> nativeTemplates;
        Object next;
        final String schema;
        super.onCreate();
        C588810MwO c588810MwO = this.q;
        DataEngineWrapper dataEngineWrapper = c588810MwO.LJ;
        final int i = c588810MwO.LIZ;
        final ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 255);
        Object obj = ((ConcurrentHashMap) LayoutFactory.LIZ).get(Integer.valueOf(i));
        if (obj != null) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBB c0nbb = C0NBB.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native template load from cache, itemType = ");
            sb.append(i);
            ECMallLogUtil.LIZLLL(c0nbb, StringBuilderCache.release(sb));
            aLambdaS898S0100000_14.invoke(obj);
            return;
        }
        if (dataEngineWrapper != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null && (eCHybridConfigDTO = eCHybridDataEngine.LJIIIZ) != null && (nativeTemplates = eCHybridConfigDTO.getNativeTemplates()) != null) {
            Iterator<T> it = nativeTemplates.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Integer itemType = ((NativeTemplateItem) next).getItemType();
                    if (itemType != null && itemType.intValue() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NativeTemplateItem nativeTemplateItem = (NativeTemplateItem) next;
            if (nativeTemplateItem != null && (schema = nativeTemplateItem.getSchema()) != null) {
                dataEngineWrapper.LJFF(schema, new Function4<Boolean, Throwable, String, byte[], Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.card.flexible.LayoutFactory$loadTemplate$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str, byte[] bArr) {
                        Object objCreateFailure;
                        Throwable th2 = th;
                        String str2 = str;
                        byte[] bArr2 = bArr;
                        if (bool.booleanValue() && bArr2 != null) {
                            Function1<LayoutItem, Unit> function1 = aLambdaS898S0100000_14;
                            int i2 = i;
                            String str3 = schema;
                            try {
                                LayoutItem layoutItem = (LayoutItem) C591350N1e.LIZIZ(new String(bArr2, Charsets.UTF_8), LayoutItem.class);
                                function1.invoke(layoutItem);
                                ((ConcurrentHashMap) LayoutFactory.LIZ).put(Integer.valueOf(i2), layoutItem);
                                Lazy lazy2 = ECMallLogUtil.LIZ;
                                ECMallLogUtil.LIZLLL(C0NBB.LIZIZ, "native template load from gecko,itemType = " + i2 + " from = " + str2 + " ,schema = " + str3 + ' ');
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.a.sh.ma.ho.car.flexible.LayoutFactory$loadTemplate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th3);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Function1<LayoutItem, Unit> function12 = aLambdaS898S0100000_14;
                            int i3 = i;
                            String str4 = schema;
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                function12.invoke(null);
                                Lazy lazy3 = ECMallLogUtil.LIZ;
                                ECMallLogUtil.LIZIZ(C0NBB.LIZIZ, "native template load failed ,itemType = " + i3 + " ,schema = " + str4 + " ,reason = " + thM1869exceptionOrNullimpl);
                            }
                        } else {
                            aLambdaS898S0100000_14.invoke(null);
                            Lazy lazy4 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZIZ(C0NBB.LIZIZ, "native template load failed ,itemType = " + i + " ,schema = " + schema + ",reason = " + th2);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        aLambdaS898S0100000_14.invoke(null);
    }

    public final void o2(C0N1O c0n1o) {
        C0N1Q c0n1q;
        String strLJI = c0n1o.LJI();
        if (strLJI != null) {
            this.u.put(strLJI, c0n1o);
        }
        if ((c0n1o instanceof C0N1Q) && (c0n1q = (C0N1Q) c0n1o) != null) {
            c0n1q.isContainer();
            Iterator<T> it = c0n1q.getItems().iterator();
            while (it.hasNext()) {
                o2((C0N1O) it.next());
            }
        }
    }

    public final void p2(C590980Mzt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = event.LIZIZ().iterator();
        while (it.hasNext()) {
            C0N1O c0n1o = (C0N1O) ((LinkedHashMap) this.u).get(it.next());
            if (c0n1o != null) {
                c0n1o.LIZLLL(event);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0N1N] */
    public ECMallFlexibleNativeCard(ECRoundedFrameLayout parent, C588810MwO config) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(config, "config");
        this.p = parent;
        this.q = config;
        this.r = new C0N1P() { // from class: X.0N1N
            @Override // X.C0N1P
            public final int LIZIZ() {
                return ToolsKt.LJIILJJIL(this.LIZ);
            }

            @Override // X.C0N1P
            public final String LIZJ() {
                return this.LIZ.q.LJFF;
            }

            @Override // X.C0N1P
            public final String LJJJI() {
                return this.LIZ.q.LIZJ;
            }

            @Override // X.C0N1P
            public final Map<String, Object> LJJJJ() {
                return this.LIZ.z;
            }

            @Override // X.C0N1P
            public final C0N1J LJJJJI() {
                return this.LIZ.q.LIZLLL;
            }

            @Override // X.C0N1P
            public final String LJJJJJL() {
                return this.LIZ.x;
            }

            @Override // X.C0N1P
            public final int index() {
                return ToolsKt.LJFF(this.LIZ);
            }

            @Override // X.C0N1P
            public final String LIZ() {
                Product product;
                String productId;
                FlexibleNativeCardData flexibleNativeCardData = this.LIZ.f7171t;
                if (flexibleNativeCardData == null || (product = flexibleNativeCardData.getProduct()) == null || (productId = product.getProductId()) == null) {
                    return "";
                }
                return productId;
            }

            @Override // X.C0N1P
            public final Schema LJJIZ() {
                Product product;
                ProductExtra productExtra;
                FlexibleNativeCardData flexibleNativeCardData = this.LIZ.f7171t;
                if (flexibleNativeCardData != null && (product = flexibleNativeCardData.getProduct()) != null && (productExtra = product.getProductExtra()) != null) {
                    return productExtra.getSimilarLink();
                }
                return null;
            }

            @Override // X.C0N1P
            public final View LJJJIL() {
                C0N1O c0n1o = (C0N1O) ((LinkedHashMap) this.LIZ.u).get("main_container");
                if (c0n1o != null) {
                    return c0n1o.getView();
                }
                return null;
            }

            @Override // X.C0N1P
            public final void LJJJJIZL(List<String> list) {
                if (list == null) {
                    return;
                }
                this.LIZ.l2(list);
            }

            @Override // X.C0N1P
            public final void LJJJ(List<String> list, Map<String, ? extends Object> map) {
                AbilityManager abilityManager;
                CardOnShowMonitorAbility cardOnShowMonitorAbility;
                if (list != null && (abilityManager = this.LIZ.getAbilityManager()) != null && (cardOnShowMonitorAbility = (CardOnShowMonitorAbility) abilityManager.getAbility(CardOnShowMonitorAbility.class)) != null) {
                    ECMallFlexibleNativeCard eCMallFlexibleNativeCard = this.LIZ;
                    cardOnShowMonitorAbility.HC(eCMallFlexibleNativeCard, ToolsKt.LJFF(eCMallFlexibleNativeCard), list, map);
                }
            }

            @Override // X.C0N1P
            public final void LJJJJJ(String lastActionInfo, Function0 function0) {
                C0N1X c0n1x;
                Intrinsics.checkNotNullParameter(lastActionInfo, "lastActionInfo");
                AbilityManager abilityManager = this.LIZ.getAbilityManager();
                if (abilityManager != null && (c0n1x = (C0N1X) abilityManager.getAbility(C0N1X.class)) != null) {
                    c0n1x.LIZ(lastActionInfo, function0, true);
                }
            }

            @Override // X.C0N1P
            public final void LJJIL(String schema, String scene) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(scene, "scene");
                C0N30.LIZIZ.LIZIZ(this.LIZ.p.getContext(), schema, null);
                if (scene.length() > 0) {
                    ECMallFlexibleNativeCard eCMallFlexibleNativeCard = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("na_");
                    sb.append(scene);
                    ToolsKt.LJIJJ(eCMallFlexibleNativeCard, schema, StringBuilderCache.release(sb));
                    ToolsKt.LJIJI(this.LIZ, LIZJ(), scene);
                }
            }
        };
        this.u = new LinkedHashMap();
        this.x = "";
        this.z = new LinkedHashMap();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        FlexibleNativeCardData flexibleNativeCardData;
        String recommendInfo;
        Boolean boolIsAd;
        ECTrackDataVO trackData;
        List<ECExposureDataVO> exposureData;
        Object obj2;
        String str;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        ECHybridListItemVO eCHybridListItemVO = this.c;
        boolean zBooleanValue = false;
        if (eCHybridListItemVO != null && (trackData = eCHybridListItemVO.getTrackData()) != null && (exposureData = trackData.getExposureData()) != null) {
            Iterator<T> it = exposureData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ECExposureDataVO eCExposureDataVO = (ECExposureDataVO) it.next();
                if (Intrinsics.areEqual(eCExposureDataVO.getEventName(), "show_product")) {
                    Map<String, Object> extra = eCExposureDataVO.getExtra();
                    if (extra != null) {
                        obj2 = extra.get("btm");
                    } else {
                        obj2 = null;
                    }
                    if ((obj2 instanceof String) && (str = (String) obj2) != null && str.length() != 0) {
                        C588990Mwg.LIZIZ(this, str, this.itemView);
                        break;
                    }
                }
            }
        }
        if ((obj instanceof FlexibleNativeCardData) && (flexibleNativeCardData = (FlexibleNativeCardData) obj) != null) {
            this.f7171t = flexibleNativeCardData;
            if (!this.v) {
                this.w = true;
                return;
            }
            Extra extra2 = flexibleNativeCardData.getExtra();
            if (extra2 == null || (recommendInfo = extra2.getRecommendInfo()) == null) {
                recommendInfo = "";
            }
            this.x = recommendInfo;
            Extra extra3 = flexibleNativeCardData.getExtra();
            if (extra3 != null && (boolIsAd = extra3.isAd()) != null) {
                zBooleanValue = boolIsAd.booleanValue();
            }
            this.y = zBooleanValue;
            Map<String, Object> abValues = flexibleNativeCardData.getAbValues();
            if (abValues != null) {
                this.z = abValues;
            }
            m2();
        }
    }
}
