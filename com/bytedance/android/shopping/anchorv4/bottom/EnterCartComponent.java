package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0D0O;
import X.C326810Ckm;
import X.C337620D5h;
import X.C396401Zf;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class EnterCartComponent {
    public final View LIZ;
    public final AnchorV4VM LIZIZ;
    public final Activity LIZJ;
    public final EnterCartMeta LIZLLL;

    public final void LIZ() {
        String strLIZJ;
        String str;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c7963.d3567", Boolean.FALSE);
        btmItemBuilder.withView(this.LIZ);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[2];
            if (this.LIZLLL.getFirstCount() > 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("is_marked", str);
            pairArr[1] = TuplesKt.to("btm_id", strCreateBtmId);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.LIZLLL.getTrackParamsJStr());
            if (jSONObjectLJIJI != null) {
                mapHashMapOf.putAll(C396401Zf.LIZIZ(jSONObjectLJIJI));
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = mapHashMapOf;
            anchorV4TrackerImplLIZIZ.LIZ("click_cart", true, "", true, null);
        }
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Activity activity = this.LIZJ;
        String cartUrl = this.LIZLLL.getCartUrl();
        if (cartUrl != null) {
            strLIZJ = C0D0O.LIZJ(cartUrl, this.LIZ, "a1.b8094.c7963.d3567", new Pair[0]);
        } else {
            strLIZJ = null;
        }
        eCRouterService.openSchema(activity, strLIZJ);
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToSchema(VisitActions.PDP_OUT_CART.getKey(), new ALambdaS838S0100000_7(this, 221));
        }
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZIZ("ec_product_detail", "enter_cart").LJI();
    }

    public EnterCartComponent(View btmView, AnchorV4VM anchorV4VM, Activity activity, EnterCartMeta enterCartMeta) {
        Intrinsics.checkNotNullParameter(btmView, "btmView");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(enterCartMeta, "enterCartMeta");
        this.LIZ = btmView;
        this.LIZIZ = anchorV4VM;
        this.LIZJ = activity;
        this.LIZLLL = enterCartMeta;
    }
}
