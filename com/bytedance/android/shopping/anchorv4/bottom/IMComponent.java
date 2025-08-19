package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0D9M;
import X.C326810Ckm;
import X.C332270Cta;
import X.C334620CxN;
import X.C336090Czk;
import X.C337620D5h;
import X.InterfaceC335580Cyv;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.verify.AuthUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IMComponent {
    public final AnchorV4VM LIZ;
    public final View LIZIZ;
    public final IMMeta LIZJ;
    public final String LIZLLL;

    public final void LIZIZ() {
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            View view = this.LIZIZ;
            c332270Cta.getClass();
            Activity activityLIZIZ = C332270Cta.LIZIZ(view);
            long promotionSource = this.LIZJ.getPromotionSource();
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 24);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZIZ, promotionSource, null, aLambdaS944S0100000_7);
            return;
        }
        LIZ(this.LIZJ);
    }

    public final void LIZ(IMMeta iMMeta) {
        Boolean boolValueOf;
        ECAdLogExtra adLogExtra;
        String promotionId;
        Integer numValueOf;
        Long productMinPrice;
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            String imUrl = iMMeta.getImUrl();
            if (imUrl != null) {
                IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
                if (iVisitUnit != null) {
                    iVisitUnit.hookToSchema(VisitActions.PDP_OUT_IM.getKey(), new ALambdaS105S1000000_7(imUrl, 58));
                }
                C0D9M c0d9m = C0D9M.LIZ;
                String str = this.LIZLLL;
                View view = this.LIZIZ;
                c0d9m.getClass();
                C0D9M.LIZLLL(view, imUrl, str);
                C334620CxN c334620CxN = C334620CxN.LIZ;
                CommonMeta commonMetaBl1 = this.LIZ.bl1();
                if (commonMetaBl1 != null) {
                    boolValueOf = Boolean.valueOf(commonMetaBl1.isLuban());
                } else {
                    boolValueOf = null;
                }
                boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ(boolValueOf);
                CommonMeta commonMetaBl12 = this.LIZ.bl1();
                if (commonMetaBl12 != null) {
                    adLogExtra = commonMetaBl12.getAdLogExtra();
                } else {
                    adLogExtra = null;
                }
                CommonMeta commonMetaBl13 = this.LIZ.bl1();
                if (commonMetaBl13 == null || (promotionId = commonMetaBl13.getPromotionId()) == null) {
                    promotionId = "";
                }
                CommonMeta commonMetaBl14 = this.LIZ.bl1();
                if (commonMetaBl14 != null) {
                    numValueOf = Integer.valueOf((int) commonMetaBl14.getPromotionSource());
                } else {
                    numValueOf = null;
                }
                CommonMeta commonMetaBl15 = this.LIZ.bl1();
                if (commonMetaBl15 != null) {
                    productMinPrice = commonMetaBl15.getProductMinPrice();
                } else {
                    productMinPrice = null;
                }
                long jKl1 = this.LIZ.kl1();
                c334620CxN.getClass();
                C334620CxN.LIZJ(zLJIIIIZZ, adLogExtra, promotionId, numValueOf, productMinPrice, jKl1);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZLLL, Boolean.FALSE);
                btmItemBuilder.withView(this.LIZIZ);
                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                AnchorV4VM anchorV4VM = this.LIZ;
                c326810Ckm.getClass();
                AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                if (anchorV4TrackerImplLIZIZ != null) {
                    anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId));
                    anchorV4TrackerImplLIZIZ.LIZ("click_consultation", true, "", true, null);
                }
                Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
                InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.LIZ.c);
                if (interfaceC335580CyvLIZJ != null) {
                    interfaceC335580CyvLIZJ.LJI("im", imUrl);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_im").LJIIIIZZ(-2, "");
            return;
        }
        Context context = this.LIZIZ.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        String sourcePage = iMMeta.getSourcePage();
        if (sourcePage == null) {
            sourcePage = "";
        }
        String enterMethod = iMMeta.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        eCUserService.showLogin(activity, sourcePage, enterMethod, new ALambdaS532S0200000_7(this, iMMeta, 38), new ALambdaS532S0200000_7(this, iMMeta, 39));
    }

    public IMComponent(AnchorV4VM anchorV4VM, View theView, IMMeta imMeta, String btmId) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(theView, "theView");
        Intrinsics.checkNotNullParameter(imMeta, "imMeta");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        this.LIZ = anchorV4VM;
        this.LIZIZ = theView;
        this.LIZJ = imMeta;
        this.LIZLLL = btmId;
    }
}
