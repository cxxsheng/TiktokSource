package com.ss.android.ugc.aweme.sharebutton;

import X.AbstractC550300LbN;
import X.C1318760kJT;
import X.C1341050ktQ;
import X.C1341100ktV;
import X.C1341130ktY;
import X.InterfaceC550250LbI;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptFixANRAB;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AddToCollectBtnBottomView extends AbstractC550300LbN {
    public static boolean w;
    public String q;
    public String r;
    public DmtButton s;

    /* renamed from: t, reason: collision with root package name */
    public CollectClient<C1341050ktQ, C1341130ktY, C1341100ktV, CollectsResponse> f12341t;
    public boolean u;
    public boolean v;

    @Override // X.AbstractC550300LbN
    public final void LJIJJ(int i, float f, int i2) {
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        this.v = true;
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
        CollectClient<C1341050ktQ, C1341130ktY, C1341100ktV, CollectsResponse> collectClient;
        if (((Boolean) BravoCommentDetailFeedInputOptFixANRAB.LIZ.getValue()).booleanValue() && (collectClient = this.f12341t) != null) {
            collectClient.LJIIIZ();
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
        if (this.i.Ha() == null) {
            return;
        }
        this.i.getViewModel();
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        View view;
        LJI(videoItemParams);
        DmtButton dmtButton = this.s;
        if (dmtButton != null) {
            dmtButton.setAlpha(1.0f);
        }
        DmtButton dmtButton2 = this.s;
        if (dmtButton2 != null) {
            dmtButton2.setEnabled(true);
        }
        DmtButton dmtButton3 = this.s;
        Object parent = null;
        if (dmtButton3 != null) {
            parent = dmtButton3.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setAlpha(1.0f);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.s = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cef);
        this.s = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cef);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            Integer num = 8;
            num.intValue();
            int iIntValue = 0;
            if (BravoCommentDetailFeedInputOptAB.LIZ() || !BravoCommentDetailFeedInputOptAB.LIZIZ()) {
                iIntValue = num.intValue();
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(iIntValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d8  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // X.AbstractC550510Lbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r19) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharebutton.AddToCollectBtnBottomView.LJI(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToCollectBtnBottomView(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.q = "";
        this.r = "";
    }
}
