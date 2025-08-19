package com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout;

import X.AbstractC1279570jIG;
import X.C2243331CkS;
import X.InterfaceC1254620ie1;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RouteOutControlDialogForceTrigger extends CommonForceTrigger {
    public final ControlRule LIZ;
    public final InterfaceC1254620ie1 LIZIZ;
    public final C2243331CkS LIZJ;
    public final String LIZLLL;

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger, com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return "trigger_ug_hg";
    }

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.CommonForceTrigger
    public final AbstractC1279570jIG LIZIZ() {
        final ControlRule controlRule = this.LIZ;
        final InterfaceC1254620ie1 interfaceC1254620ie1 = this.LIZIZ;
        final C2243331CkS c2243331CkS = this.LIZJ;
        return new AbstractC1279570jIG(controlRule, interfaceC1254620ie1, c2243331CkS) { // from class: X.0jIE
            public final ControlRule LIZIZ;
            public final InterfaceC1254620ie1 LIZJ;
            public final C2243331CkS LIZLLL;

            @Override // X.AbstractC1279570jIG
            public final C2243331CkS LIZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final Map<String, String> LLIIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("certid", this.LIZIZ.getCertId()));
            }

            @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILLL(C2243481Ckh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.LIZJ.LJ(this.LIZIZ);
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILII(C2243481Ckh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (this.LIZIZ.actionIsDialogIntercept()) {
                    this.LIZJ.LIZJ(this.LIZIZ);
                } else {
                    this.LIZJ.LIZIZ(this.LIZIZ);
                }
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILLJJLI(C2243481Ckh param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (this.LIZIZ.actionIsDialogIntercept()) {
                    this.LIZJ.LIZIZ(this.LIZIZ);
                } else {
                    this.LIZJ.LIZJ(this.LIZIZ);
                }
            }

            @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
            public final void LLILLIZIL(C2243481Ckh param, PopViewCloseType closeType) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(closeType, "closeType");
                if (closeType == PopViewCloseType.CLOSE_BY_X_BTN || closeType == PopViewCloseType.CLICK_OUTSIDE_CLOSE || closeType == PopViewCloseType.CLOSE_BY_SYSTEM_BACK || closeType == PopViewCloseType.CLOSE_BY_AUTO_DISMISS) {
                    this.LIZJ.LIZLLL(this.LIZIZ);
                }
            }

            {
                Intrinsics.checkNotNullParameter(controlRule, "controlRule");
                Intrinsics.checkNotNullParameter(interfaceC1254620ie1, "routeOutUserAlertCallback");
                Intrinsics.checkNotNullParameter(c2243331CkS, "customDynamicPopViewConfig");
                this.LIZIZ = controlRule;
                this.LIZJ = interfaceC1254620ie1;
                this.LIZLLL = c2243331CkS;
            }
        };
    }

    public RouteOutControlDialogForceTrigger(ControlRule controlRule, InterfaceC1254620ie1 routeOutUserAlertCallback, C2243331CkS customDynamicPopViewConfig) {
        String str;
        Intrinsics.checkNotNullParameter(controlRule, "controlRule");
        Intrinsics.checkNotNullParameter(routeOutUserAlertCallback, "routeOutUserAlertCallback");
        Intrinsics.checkNotNullParameter(customDynamicPopViewConfig, "customDynamicPopViewConfig");
        this.LIZ = controlRule;
        this.LIZIZ = routeOutUserAlertCallback;
        this.LIZJ = customDynamicPopViewConfig;
        if (controlRule.actionIsDialogIntercept()) {
            str = "ug_hg_prevent";
        } else {
            str = "ug_hg_prompt";
        }
        this.LIZLLL = str;
    }
}
