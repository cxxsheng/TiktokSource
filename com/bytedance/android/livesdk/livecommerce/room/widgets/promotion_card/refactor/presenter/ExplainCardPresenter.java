package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C0OM5;
import X.C0OMI;
import X.C0ORU;
import X.C0OV6;
import X.C2344151Gig;
import X.C321390Cc2;
import X.InterfaceC623680ORn;
import Y.AObjectS71S0200000_14;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainCardPresenter extends AbstractC623640ORj {
    public Long c;
    public ECUIPromotion d;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        String productId;
        String strRoomId;
        ILiveRoomInfo iLiveRoomInfo;
        UtilityKotlinExtentionsKt.LIZLLL(this.c, this.d, new ALambdaS951S0100000_14(this, 25));
        C0OV6 c0ov6 = null;
        this.c = null;
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null && (value = qLiveData.getValue()) != null && (productId = value.getProductId()) != null) {
            ExplainCardViewModel explainCardViewModel2 = this.b;
            if (explainCardViewModel2 != null && (iLiveRoomInfo = explainCardViewModel2.d) != null) {
                strRoomId = iLiveRoomInfo.roomId();
            } else {
                strRoomId = null;
            }
            ExplainCardViewModel explainCardViewModel3 = this.b;
            if (explainCardViewModel3 != null) {
                c0ov6 = explainCardViewModel3.g;
            }
            C0OM5.LIZ("ECProductIntroduceEvent", new C0OMI(C2344151Gig.LIZJ(c0ov6, strRoomId), productId));
        }
        super.onUnBind();
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null) {
            explainCardViewModel.v.observe(model.getLifecycleOwner(), new C0ORU(new ALambdaS487S0200000_14(explainCardViewModel, this, 42)));
            explainCardViewModel.x.observe(model.getLifecycleOwner(), new C0ORU(new ALambdaS898S0100000_14(this, 221)));
            explainCardViewModel.j.observe(model.getLifecycleOwner(), new AObjectS71S0200000_14(this, explainCardViewModel, 3));
            explainCardViewModel.s.observe(model.getLifecycleOwner(), new C0ORU(new ALambdaS898S0100000_14(this, 222)));
        }
        C321390Cc2.LIZIZ(getQuery().view(), null, "bind_key_live_cart_card", new ALambdaS898S0100000_14(this, 223));
        View view = getQuery().view();
        AccessibilityDelegateCompat accessibilityDelegateCompat = new AccessibilityDelegateCompat() { // from class: X.0OPF
            /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onInitializeAccessibilityNodeInfo(android.view.View r7, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "host"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "info"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    super.onInitializeAccessibilityNodeInfo(r7, r8)
                    com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.ExplainCardPresenter r3 = r6.a
                    com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel r0 = r3.b     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto Lbc
                    com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.android.ec.model.promotion.ECUIPromotion> r0 = r0.j     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto Lbc
                    java.lang.Object r5 = r0.getValue()     // Catch: java.lang.Exception -> Lc0
                    com.bytedance.android.ec.model.promotion.ECUIPromotion r5 = (com.bytedance.android.ec.model.promotion.ECUIPromotion) r5     // Catch: java.lang.Exception -> Lc0
                    if (r5 == 0) goto Lbc
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc0
                    r2.<init>()     // Catch: java.lang.Exception -> Lc0
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()     // Catch: java.lang.Exception -> Lc0
                    android.content.Context r0 = r0.context()     // Catch: java.lang.Exception -> Lc0
                    java.lang.String r0 = X.C0OP3.LIZ(r5, r0)     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()     // Catch: java.lang.Exception -> Lc0
                    android.content.Context r1 = r0.context()     // Catch: java.lang.Exception -> Lc0
                    r0 = 1
                    java.lang.String r0 = X.C0OP3.LIZIZ(r5, r1, r0)     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                    java.lang.String r0 = r5.title     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                    boolean r0 = r5.isActivity()     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto Lb9
                    com.bytedance.android.ec.model.promotion.ECUICampaign r0 = r5.campaign     // Catch: java.lang.Exception -> Lc0
                    java.lang.String r4 = r0.price     // Catch: java.lang.Exception -> Lc0
                L52:
                    boolean r0 = r5.isActivity()     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto Lb6
                    com.bytedance.android.ec.model.promotion.ECUICampaign r0 = r5.campaign     // Catch: java.lang.Exception -> Lc0
                    java.lang.String r1 = r0.priceHeader     // Catch: java.lang.Exception -> Lc0
                L5c:
                    boolean r0 = r5.isPreSale()     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto La3
                    com.bytedance.android.ec.model.promotion.ECUICampaign r0 = r5.campaign     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto L75
                    com.bytedance.android.ec.model.response.ECPreSaleData r0 = r0.preSaleData     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto L75
                    long r0 = r0.getDepositPrice()     // Catch: java.lang.Exception -> Lc0
                    java.lang.String r0 = X.C0OP7.LJIIIIZZ(r0)     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                L75:
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()     // Catch: java.lang.Exception -> Lc0
                    android.content.Context r1 = r0.context()     // Catch: java.lang.Exception -> Lc0
                    r0 = 2131831203(0x7f1129a3, float:1.9295425E38)
                    java.lang.String r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r1, r0)     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                    com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()     // Catch: java.lang.Exception -> Lc0
                    android.content.Context r1 = r0.context()     // Catch: java.lang.Exception -> Lc0
                    r0 = 2131831158(0x7f112976, float:1.9295334E38)
                    java.lang.String r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r1, r0)     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                    java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto Lbc
                L9f:
                    r8.setContentDescription(r0)     // Catch: java.lang.Exception -> Lc0
                    goto Lbf
                La3:
                    boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r1)     // Catch: java.lang.Exception -> Lc0
                    if (r0 == 0) goto Lb0
                    r2.append(r1)     // Catch: java.lang.Exception -> Lc0
                    r2.append(r4)     // Catch: java.lang.Exception -> Lc0
                    goto L75
                Lb0:
                    java.lang.String r0 = r5.price     // Catch: java.lang.Exception -> Lc0
                    r2.append(r0)     // Catch: java.lang.Exception -> Lc0
                    goto L75
                Lb6:
                    java.lang.String r1 = r5.priceHeader     // Catch: java.lang.Exception -> Lc0
                    goto L5c
                Lb9:
                    java.lang.String r4 = r5.price     // Catch: java.lang.Exception -> Lc0
                    goto L52
                Lbc:
                    java.lang.String r0 = ""
                    goto L9f
                Lbf:
                    return
                Lc0:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.li.liv.r.wid.pro30.re.pre.ExplainCardPresenter$bind$3"
                    java.lang.String r0 = "oiniaccnodi"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OPF.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
            }
        };
        if (view != null) {
            ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompat);
        }
    }
}
