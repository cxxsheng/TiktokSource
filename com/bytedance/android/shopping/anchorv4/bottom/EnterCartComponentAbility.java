package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0D0O;
import X.C332270Cta;
import X.C336090Czk;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.common.api.abilities.EnterCartCallback;
import com.bytedance.android.ec.common.api.abilities.EnterCartOptional;
import com.bytedance.android.ec.common.api.abilities.EnterCartRequired;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.verify.AuthUtils;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EnterCartComponentAbility {
    public final Context LIZ;
    public final EnterCartRequired LIZIZ;
    public final EnterCartOptional LIZJ;
    public final EnterCartCallback LIZLLL;

    public final void LIZIZ() {
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            Context context = this.LIZ;
            c332270Cta.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            long promotionSource = this.LIZJ.getPromotionSource();
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 21);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZ, promotionSource, null, aLambdaS944S0100000_7);
            return;
        }
        LIZ();
    }

    public final void LIZ() {
        EnterCartCallback enterCartCallback = this.LIZLLL;
        if (enterCartCallback != null) {
            enterCartCallback.logCallBack();
        }
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = this.LIZ;
        c332270Cta.getClass();
        eCRouterService.openSchema(C332270Cta.LIZ(context), C0D0O.LIZJ(this.LIZIZ.getCartUrl(), this.LIZIZ.getView(), this.LIZIZ.getBtmId(), new Pair[0]));
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZIZ("ec_product_detail", "enter_cart").LJI();
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToSchema(VisitActions.PDP_OUT_CART.getKey(), new ALambdaS838S0100000_7(this, 222));
        }
    }

    public EnterCartComponentAbility(Context context, EnterCartRequired required, EnterCartOptional optional, EnterCartCallback enterCartCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        this.LIZ = context;
        this.LIZIZ = required;
        this.LIZJ = optional;
        this.LIZLLL = enterCartCallback;
    }
}
