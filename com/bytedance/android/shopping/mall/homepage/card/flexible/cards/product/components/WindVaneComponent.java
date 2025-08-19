package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import X.C0N1J;
import X.C0N1N;
import X.C0N1P;
import X.C590980Mzt;
import X.C592000N3r;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.FlexibleNativeCardData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.Product;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindVaneComponent extends BaseComponent {
    public static final /* synthetic */ int LJIIL = 0;
    public final C0N1P LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public IECLynxCard LJIIJ;
    public FlexibleNativeCardData LJIIJJI;

    @Override // X.C0N1O
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0N1O
    public final void LJFF() {
    }

    @Override // X.C0N1O
    public final String getComponentName() {
        return "wind_vane";
    }

    @Override // X.C0N1O
    public final View getView() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void onRelease() {
        IECLynxCard iECLynxCard = this.LJIIJ;
        if (iECLynxCard != null) {
            iECLynxCard.release();
        }
    }

    public WindVaneComponent(C0N1N c0n1n) {
        super(c0n1n);
        this.LJIIIIZZ = c0n1n;
    }

    @Override // X.C0N1O
    public final boolean LIZLLL(C590980Mzt event) {
        FlexibleNativeCardData flexibleNativeCardData;
        String productId;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ(), "record_action") && (flexibleNativeCardData = this.LJIIJJI) != null) {
            C0N1P c0n1p = this.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1_2_");
            Product product = flexibleNativeCardData.getProduct();
            if (product != null) {
                productId = product.getProductId();
            } else {
                productId = null;
            }
            sb.append(productId);
            c0n1p.LJJJJJ(StringBuilderCache.release(sb), new ALambdaS539S0200000_14(this, flexibleNativeCardData, 69));
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        FlexibleNativeCardData flexibleNativeCardData;
        FlexibleNativeCardData flexibleNativeCardData2;
        CommonData.WindVaneEventData windVaneData;
        String windVaneSchema;
        String windVaneSchema2;
        CommonData.WindVaneEventData windVaneData2;
        String windVaneLynxData;
        FlexibleNativeCardData flexibleNativeCardData3;
        CommonData.WindVaneEventData windVaneData3;
        String windVaneSchema3;
        final ViewGroup viewGroup;
        CommonData.WindVaneEventData windVaneData4;
        CommonData.WindVaneEventData windVaneData5;
        super.updateData(obj);
        ECLynxCard eCLynxCardHp = null;
        if ((obj instanceof FlexibleNativeCardData) && (flexibleNativeCardData = (FlexibleNativeCardData) obj) != null) {
            this.LJIIJJI = flexibleNativeCardData;
            CommonData.WindVaneEventData windVaneData6 = flexibleNativeCardData.getWindVaneData();
            if (windVaneData6 != null) {
                String windVaneLynxData2 = windVaneData6.getWindVaneLynxData();
                boolean z = true;
                if (windVaneLynxData2 != null && windVaneLynxData2.length() != 0 && (flexibleNativeCardData2 = this.LJIIJJI) != null && (windVaneData = flexibleNativeCardData2.getWindVaneData()) != null && (windVaneSchema = windVaneData.getWindVaneSchema()) != null && windVaneSchema.length() != 0) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C592000N3r c592000N3r = C592000N3r.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start handler wind vane, data : ");
                    FlexibleNativeCardData flexibleNativeCardData4 = this.LJIIJJI;
                    if (flexibleNativeCardData4 != null && (windVaneData5 = flexibleNativeCardData4.getWindVaneData()) != null && windVaneData5.getWindVaneLynxData() != null) {
                        z = false;
                    }
                    sb.append(z);
                    sb.append(", ");
                    FlexibleNativeCardData flexibleNativeCardData5 = this.LJIIJJI;
                    if (flexibleNativeCardData5 != null && (windVaneData4 = flexibleNativeCardData5.getWindVaneData()) != null) {
                        windVaneSchema2 = windVaneData4.getWindVaneSchema();
                    } else {
                        windVaneSchema2 = null;
                    }
                    sb.append(windVaneSchema2);
                    ECMallLogUtil.LIZLLL(c592000N3r, StringBuilderCache.release(sb));
                    FlexibleNativeCardData flexibleNativeCardData6 = this.LJIIJJI;
                    if (flexibleNativeCardData6 != null && (windVaneData2 = flexibleNativeCardData6.getWindVaneData()) != null && (windVaneLynxData = windVaneData2.getWindVaneLynxData()) != null && (flexibleNativeCardData3 = this.LJIIJJI) != null && (windVaneData3 = flexibleNativeCardData3.getWindVaneData()) != null && (windVaneSchema3 = windVaneData3.getWindVaneSchema()) != null && (viewGroup = this.LJIIIZ) != null) {
                        viewGroup.setVisibility(0);
                        if (this.LJIIJ == null) {
                            C0N1J c0n1jLJJJJI = this.LJIIIIZZ.LJJJJI();
                            if (c0n1jLJJJJI != null) {
                                eCLynxCardHp = c0n1jLJJJJI.Hp(viewGroup, windVaneSchema3, windVaneLynxData, null, new ViewGroup.LayoutParams(-1, -2), new IECLynxCardLifeCycle() { // from class: X.0N1G
                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onRealSuccess() {
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onDestroy() {
                                        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onFirstScreen() {
                                        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onLoadStart() {
                                        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onRuntimeReady() {
                                        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onLoadSuccess() {
                                        CommonData.WindVaneEventData windVaneData7;
                                        Integer appendMargin;
                                        ViewGroup.MarginLayoutParams marginLayoutParams;
                                        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
                                        Lazy lazy2 = ECMallLogUtil.LIZ;
                                        ECMallLogUtil.LIZLLL(C592000N3r.LIZIZ, "load wind vane success");
                                        FlexibleNativeCardData flexibleNativeCardData7 = this.a.LJIIJJI;
                                        if (flexibleNativeCardData7 != null && (windVaneData7 = flexibleNativeCardData7.getWindVaneData()) != null && (appendMargin = windVaneData7.getAppendMargin()) != null) {
                                            ViewGroup viewGroup2 = viewGroup;
                                            int iIntValue = appendMargin.intValue();
                                            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                                marginLayoutParams.setMargins(0, (int) UIUtils.dip2Px(viewGroup2.getContext(), iIntValue), 0, 0);
                                            }
                                        }
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void createViewDuration(long j) {
                                        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onCreateKitViewEnd(long j) {
                                        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onPreCreateView(boolean z2) {
                                        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z2);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onReceivedError(LynxServiceError lynxServiceError) {
                                        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onTimingSetup(Map<String, ? extends Object> map) {
                                        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                                        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                                        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void useCache(String str) {
                                        IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onTransDataTime(long j, long j2) {
                                        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                                    }

                                    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                    public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                                        Intrinsics.checkNotNullParameter(type, "type");
                                        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
                                        Lazy lazy2 = ECMallLogUtil.LIZ;
                                        C592000N3r c592000N3r2 = C592000N3r.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("load wind vane error code: ");
                                        sb2.append(num);
                                        sb2.append(", msg: ");
                                        sb2.append(str);
                                        ECMallLogUtil.LIZLLL(c592000N3r2, StringBuilderCache.release(sb2));
                                    }
                                }, null);
                            }
                            this.LJIIJ = eCLynxCardHp;
                            return;
                        }
                        ECMallLogUtil.LIZLLL(c592000N3r, "update wind vane");
                        IECLynxCard iECLynxCard = this.LJIIJ;
                        if (iECLynxCard == null) {
                            return;
                        }
                        IECLynxCard.DefaultImpls.updateData$default(iECLynxCard, ECLynxUpdateParam.Companion.fromStringAndAppendMap(windVaneLynxData, null), false, 2, null);
                        return;
                    }
                    return;
                }
            }
            ViewGroup viewGroup2 = this.LJIIIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
    }

    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        LJIIIZ(parent, frameLayout, layoutItem.getParams(), layoutItem.getId());
        this.LJIIIZ = frameLayout;
        frameLayout.setVisibility(8);
        return frameLayout;
    }
}
