package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0D0T;
import X.C332270Cta;
import X.C336090Czk;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.abilities.AddCartOptional;
import com.bytedance.android.ec.common.api.abilities.AddCartRequired;
import com.bytedance.android.ec.common.api.abilities.AddCartResult;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AddCartComponentAbility {
    public final View LIZ;
    public final AddCartRequired LIZIZ;
    public final AddCartOptional LIZJ;
    public final AddCartResult LIZLLL;

    public final void LIZIZ() {
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            View view = this.LIZ;
            c332270Cta.getClass();
            Activity activityLIZIZ = C332270Cta.LIZIZ(view);
            long promotionSource = this.LIZJ.getPromotionSource();
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 16);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZIZ, promotionSource, null, aLambdaS944S0100000_7);
            return;
        }
        LIZ();
    }

    public final void LIZ() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        AddCartResult addCartResult = this.LIZLLL;
        if (addCartResult != null) {
            addCartResult.clickCallBack();
        }
        if (this.LIZJ.getSetCartGrey()) {
            UIUtils.displayToast(this.LIZ.getContext(), R.string.__res_0x7f1116db);
            ECProcessMonitor.LIZ.getClass();
            C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_product_detail"), -4, null, null, null, 14);
            return;
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        IECCommonService iECCommonService = (IECCommonService) eCSdk.getService(IECCommonService.class);
        if (iECCommonService != null) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int sceneType = this.LIZIZ.getSceneType();
            int addToastType = this.LIZIZ.getAddToastType();
            String originType = this.LIZIZ.getOriginType();
            String originId = this.LIZIZ.getOriginId();
            String promotionId = this.LIZIZ.getPromotionId();
            String productId = this.LIZIZ.getProductId();
            String authorId = this.LIZJ.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            String secAuthorId = this.LIZJ.getSecAuthorId();
            String roomId = this.LIZJ.getRoomId();
            if (roomId == null) {
                roomId = "";
            }
            String shopId = this.LIZJ.getShopId();
            if (shopId == null) {
                shopId = "";
            }
            String trackExtra = this.LIZIZ.getTrackExtra();
            Boolean boolIsGroupingBuy = this.LIZJ.isGroupingBuy();
            if (boolIsGroupingBuy != null) {
                zBooleanValue = boolIsGroupingBuy.booleanValue();
            } else {
                zBooleanValue = false;
            }
            String receiveAddressId = this.LIZJ.getReceiveAddressId();
            String marketChannel = this.LIZJ.getMarketChannel();
            Boolean needShowAddCartMotion = this.LIZJ.getNeedShowAddCartMotion();
            if (needShowAddCartMotion != null) {
                zBooleanValue2 = needShowAddCartMotion.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            String addCartEntranceInfo = this.LIZJ.getAddCartEntranceInfo();
            String comboId = this.LIZJ.getComboId();
            String btmPageId = this.LIZJ.getBtmPageId();
            if (btmPageId == null) {
                btmPageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(this.LIZ));
            }
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm("a1.b8094.c7963.d8736");
            PageFinder pageFinderVia = PageFinder.via(this.LIZ);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(new BcmParams());
            IECCommonService.DefaultImpls.addCartDirectly$default(iECCommonService, context, sceneType, addToastType, originType, originId, promotionId, productId, authorId, secAuthorId, roomId, shopId, trackExtra, zBooleanValue, receiveAddressId, marketChannel, zBooleanValue2, addCartEntranceInfo, comboId, false, btmPageId, btmModel, false, null, null, null, null, null, null, null, this.LIZJ.getAddCartListener(), null, null, null, new ALambdaS891S0100000_7(this, 98), -538705920, 1, null);
        }
        IVisitUnit iVisitUnit = (IVisitUnit) eCSdk.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.PDP_OUT_ADD_CART.getKey(), new ALambdaS838S0100000_7(this, 214));
        }
        AddCartResult addCartResult2 = this.LIZLLL;
        if (addCartResult2 != null) {
            addCartResult2.logCallBack();
        }
    }

    public AddCartComponentAbility(View view, AddCartRequired required, AddCartOptional optional, AddCartResult addCartResult) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        this.LIZ = view;
        this.LIZIZ = required;
        this.LIZJ = optional;
        this.LIZLLL = addCartResult;
    }
}
