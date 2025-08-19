package com.bytedance.android.shopping.anchorv4.voavhs.head.view;

import X.C0XNL;
import X.C2047407tN;
import X.C322740CeD;
import X.InterfaceC321340Cbx;
import X.InterfaceC321930Ccu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsData;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchItemData;
import com.bytedance.android.shopping.anchorv4.dto.business.ProductInfo;
import com.bytedance.android.shopping.anchorv4.dto.business.SameGoodsItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4FindSameItemView extends ConstraintLayout {
    public final SimpleDraweeView a;
    public final ImageView b;
    public final PriceView c;
    public final ImageView d;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FindSameItemView", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FindSameItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorV4FindSameItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorV4FindSameItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0ccd, this, true);
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iqg);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iqf);
        this.c = (PriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iqh);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iqe);
    }

    public static void D1(final AnchorV4FindSameItemView anchorV4FindSameItemView, final int i, final InterfaceC321340Cbx interfaceC321340Cbx, SameGoodsItem sameGoodsItem, PicSearchGoodsData picSearchGoodsData, final Integer num, int i2) {
        PicSearchItemData data;
        ProductInfo productInfo;
        String img;
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
        PicSearchItemData data2;
        ProductInfo productInfo2;
        C322740CeD product;
        String strLIZLLL;
        C322740CeD product2;
        ECUrlModel eCUrlModelLIZ;
        final PicSearchGoodsData picSearchGoodsData2 = picSearchGoodsData;
        final SameGoodsItem sameGoodsItem2 = sameGoodsItem;
        String gid = null;
        if ((i2 & 4) != 0) {
            sameGoodsItem2 = null;
        }
        if ((i2 & 8) != 0) {
            picSearchGoodsData2 = null;
        }
        SimpleDraweeView simpleDraweeView = anchorV4FindSameItemView.a;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(0);
        }
        ImageView imageView = anchorV4FindSameItemView.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        PriceView priceView = anchorV4FindSameItemView.c;
        if (priceView != null) {
            priceView.setVisibility(0);
        }
        ImageView imageView2 = anchorV4FindSameItemView.d;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (sameGoodsItem2 != null && (product2 = sameGoodsItem2.getProduct()) != null && (eCUrlModelLIZ = product2.LIZ()) != null) {
            ECFrescoHelper.bindImage(anchorV4FindSameItemView.a, eCUrlModelLIZ);
        } else if (picSearchGoodsData2 != null && (data = picSearchGoodsData2.getData()) != null && (productInfo = data.getProductInfo()) != null && (img = productInfo.getImg()) != null) {
            ECFrescoHelper.bindImage(anchorV4FindSameItemView.a, img);
        }
        PriceView priceView2 = anchorV4FindSameItemView.c;
        if (priceView2 != null) {
            priceView2.updatePrice(new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4FindSameItemView$update$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder) {
                    Long showPrice;
                    PicSearchItemData data3;
                    ProductInfo productInfo3;
                    C322740CeD product3;
                    C2047407tN c2047407tNLIZJ;
                    PriceBuilder it = priceBuilder;
                    Intrinsics.checkNotNullParameter(it, "it");
                    SameGoodsItem sameGoodsItem3 = sameGoodsItem2;
                    if (sameGoodsItem3 != null && (product3 = sameGoodsItem3.getProduct()) != null && (c2047407tNLIZJ = product3.LIZJ()) != null) {
                        showPrice = Long.valueOf(c2047407tNLIZJ.LIZ());
                    } else {
                        PicSearchGoodsData picSearchGoodsData3 = picSearchGoodsData2;
                        if (picSearchGoodsData3 != null && (data3 = picSearchGoodsData3.getData()) != null && (productInfo3 = data3.getProductInfo()) != null) {
                            showPrice = productInfo3.getShowPrice();
                        } else {
                            showPrice = null;
                        }
                    }
                    it.setPriceInFen(showPrice);
                    it.setYuanSymbolTextSizeRatio(0.78f);
                    return Unit.INSTANCE;
                }
            });
        }
        if (interfaceC321340Cbx != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx.LJIILJJIL()) != null) {
            int i3 = i + 1;
            if (sameGoodsItem2 != null && (product = sameGoodsItem2.getProduct()) != null && (strLIZLLL = product.LIZLLL()) != null) {
                gid = strLIZLLL;
            } else if (picSearchGoodsData2 != null && (data2 = picSearchGoodsData2.getData()) != null && (productInfo2 = data2.getProductInfo()) != null) {
                gid = productInfo2.getGid();
            }
            interfaceC321930CcuLJIILJJIL.LJIJJLI(i3, gid, num);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anchorV4FindSameItemView, new View.OnClickListener() { // from class: X.0CeC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC322730CeC.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC322730CeC viewOnClickListenerC322730CeC, View view) {
                PicSearchGoodsData picSearchGoodsData3;
                PicSearchItemData data3;
                ProductInfo productInfo3;
                String schema;
                InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL2;
                String gid2;
                PicSearchItemData data4;
                ProductInfo productInfo4;
                C322740CeD product3;
                C322740CeD product4;
                SameGoodsItem sameGoodsItem3 = sameGoodsItem2;
                String simpleName = null;
                if ((sameGoodsItem3 != null && (product4 = sameGoodsItem3.getProduct()) != null && (schema = product4.LIZIZ()) != null) || ((picSearchGoodsData3 = picSearchGoodsData2) != null && (data3 = picSearchGoodsData3.getData()) != null && (productInfo3 = data3.getProductInfo()) != null && (schema = productInfo3.getSchema()) != null)) {
                    ECRouterService.INSTANCE.openSchema(anchorV4FindSameItemView.getContext(), ECUrlUtil.INSTANCE.replaceOrAppend(schema, "source_page", "pic_sim_recommend"));
                }
                InterfaceC321340Cbx interfaceC321340Cbx2 = interfaceC321340Cbx;
                if (interfaceC321340Cbx2 != null && (interfaceC321930CcuLJIILJJIL2 = interfaceC321340Cbx2.LJIILJJIL()) != null) {
                    int i4 = i + 1;
                    SameGoodsItem sameGoodsItem4 = sameGoodsItem2;
                    if (sameGoodsItem4 == null || (product3 = sameGoodsItem4.getProduct()) == null || (gid2 = product3.LIZLLL()) == null) {
                        PicSearchGoodsData picSearchGoodsData4 = picSearchGoodsData2;
                        if (picSearchGoodsData4 != null && (data4 = picSearchGoodsData4.getData()) != null && (productInfo4 = data4.getProductInfo()) != null) {
                            gid2 = productInfo4.getGid();
                        } else {
                            gid2 = null;
                        }
                    }
                    interfaceC321930CcuLJIILJJIL2.LJJIIZ(i4, gid2, num);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC322730CeC.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FindSameItemView$update$4", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FindSameItemView$update$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
