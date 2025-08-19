package com.ss.android.ugc.aweme.ad.c2.photos.detail;

import X.C1072090dtc;
import X.C1072310dty;
import X.C1079290e5E;
import X.C19818112Zc;
import X.InterfaceC1071960dtP;
import X.InterfaceC1072100dtd;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class AdFlowPhotosPageComponent extends AbsFlowPageComponent {
    public final Lazy d;
    public C1072310dty e;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
    public final void onDestroyView() {
        Set<Long> set = C1072090dtc.LIZ;
        C1072090dtc.LIZ.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFlowPhotosPageComponent(InterfaceC1071960dtP pageContext) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.d = C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1072100dtd.class), new ALambdaS855S0100000_24(this, 169));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071990dtS
    public final void LIZ(boolean z) {
        Aweme aweme;
        Aweme aweme2;
        if (z) {
            this.e = ((InterfaceC1072100dtd) this.d.getValue()).hU0();
            String enterMethod = ((InterfaceC1072100dtd) this.d.getValue()).getEnterMethod();
            if (!Intrinsics.areEqual(enterMethod, "pinch")) {
                Intrinsics.areEqual(enterMethod, "click");
            }
            C1072310dty c1072310dty = this.e;
            if (c1072310dty != null) {
                aweme2 = c1072310dty.LIZ;
            } else {
                aweme2 = null;
            }
            String enterMethod2 = ((InterfaceC1072100dtd) this.d.getValue()).getEnterMethod();
            if (aweme2 != null) {
                if (aweme2.isAd()) {
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme2), "otherclick", null);
                    if (StringExtKt.isNotNullOrEmpty("attention")) {
                        c19818112ZcLJ.LIZLLL("attention", "refer");
                    }
                    if (StringExtKt.isNotNullOrEmpty(enterMethod2)) {
                        c19818112ZcLJ.LIZJ(enterMethod2, "enter_method");
                    }
                    c19818112ZcLJ.LJIIIZ();
                    if (aweme2 == null) {
                        return;
                    }
                }
                if (aweme2.isAd()) {
                    AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme2), "othershow", null).LJIIIZ();
                    return;
                }
                return;
            }
            return;
        }
        C1072310dty c1072310dty2 = this.e;
        if (c1072310dty2 != null && (aweme = c1072310dty2.LIZ) != null && aweme.isAd()) {
            AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "exit", null).LJIIIZ();
        }
        this.e = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1071970dtQ
    public final void onViewCreated(View view, Bundle bundle) {
        Set<Long> set = C1072090dtc.LIZ;
        C1072090dtc.LIZIZ = System.currentTimeMillis();
    }
}
