package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0D9M;
import X.C332270Cta;
import X.C336090Czk;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.common.api.abilities.IMCallback;
import com.bytedance.android.ec.common.api.abilities.IMOptional;
import com.bytedance.android.ec.common.api.abilities.IMRequired;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.verify.AuthUtils;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IMComponentAbility {
    public final Context LIZ;
    public final IMRequired LIZIZ;
    public final IMOptional LIZJ;
    public final IMCallback LIZLLL;

    public final void LIZIZ() {
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            C332270Cta c332270Cta = C332270Cta.LIZ;
            Context context = this.LIZ;
            c332270Cta.getClass();
            Activity activityLIZ = C332270Cta.LIZ(context);
            long promotionSource = this.LIZJ.getPromotionSource();
            ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(this, 25);
            authUtils.getClass();
            AuthUtils.LIZ(activityLIZ, promotionSource, null, aLambdaS944S0100000_7);
            return;
        }
        LIZ();
    }

    public final void LIZ() {
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            String imUrl = this.LIZIZ.getImUrl();
            IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
            if (iVisitUnit != null) {
                iVisitUnit.hookToSchema(VisitActions.PDP_OUT_IM.getKey(), new ALambdaS105S1000000_7(imUrl, 59));
            }
            C0D9M c0d9m = C0D9M.LIZ;
            String btmId = this.LIZIZ.getBtmId();
            View view = this.LIZIZ.getView();
            c0d9m.getClass();
            C0D9M.LIZLLL(view, imUrl, btmId);
            this.LIZLLL.logCallBack();
            return;
        }
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        String sourcePage = this.LIZJ.getSourcePage();
        String str = "";
        if (sourcePage == null) {
            sourcePage = "";
        }
        String enterMethod = this.LIZJ.getEnterMethod();
        if (enterMethod != null) {
            str = enterMethod;
        }
        eCUserService.showLogin(activity, sourcePage, str, new ALambdaS838S0100000_7(this, 223), new ALambdaS838S0100000_7(this, 224));
    }

    public IMComponentAbility(Context context, IMRequired required, IMOptional optional, IMCallback callbacks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.LIZ = context;
        this.LIZIZ = required;
        this.LIZJ = optional;
        this.LIZLLL = callbacks;
    }
}
