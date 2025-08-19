package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C098S;
import X.C1225190hsY;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPDescViewModule extends DetailPagePanelAbsModule {
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPDescViewModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1225190hsY() { // from class: X.0hso
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:103:0x02de A[LOOP:5: B:101:0x02d8->B:103:0x02de, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:105:0x02ec  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x02fd A[LOOP:6: B:107:0x02f7->B:109:0x02fd, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:113:0x0313 A[LOOP:7: B:111:0x030d->B:113:0x0313, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:115:0x0321  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x0361  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x0389 A[LOOP:8: B:122:0x0387->B:123:0x0389, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:126:0x039f  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x0431  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00b7 A[EDGE_INSN: B:140:0x00b7->B:34:0x00b7 BREAK  A[LOOP:0: B:25:0x009b->B:33:0x00b4]] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x0124  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x01d2  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x01f9 A[LOOP:2: B:85:0x01f3->B:87:0x01f9, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0251  */
            /* JADX WARN: Removed duplicated region for block: B:99:0x02c8 A[LOOP:4: B:97:0x02c2->B:99:0x02c8, LOOP_END] */
            /* JADX WARN: Type inference failed for: r0v10, types: [T, android.text.SpannableString] */
            /* JADX WARN: Type inference failed for: r0v66, types: [T, android.text.SpannableString] */
            /* JADX WARN: Type inference failed for: r2v13, types: [T, android.text.SpannableString] */
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJIL(android.view.View r34, com.ss.android.ugc.aweme.kiwi.model.QModel r35) {
                /*
                    Method dump skipped, instructions count: 1107
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1225350hso.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    public DPPDescViewModule() {
        super(R.id.gf_);
        this.b = R.id.gf_;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C098S.LIZ(Boolean.valueOf(params.f9845m))) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.b);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d0858);
            return viewStub;
        }
        return new View(context);
    }
}
