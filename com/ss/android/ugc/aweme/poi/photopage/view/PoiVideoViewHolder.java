package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0WZH;
import X.C16H1;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiVideoViewHolder extends C0WZH {
    public final C16H1 a;
    public final PoiAlbumVideoView b;
    public final AvatarImageView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxTextView f;

    @Override // X.C0WZH
    public final void h2() {
    }

    @Override // X.C0WZH
    public final void j2() {
    }

    @Override // X.C0WZH
    public final void k2() {
    }

    @Override // X.C0WZH
    public final void l2() {
    }

    public final void o2() {
        String aid;
        C16H1 c16h1 = this.a;
        Aweme aweme = this.b.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c16h1.r = aid;
        PoiAlbumVideoView poiAlbumVideoView = this.b;
        poiAlbumVideoView.LJIIJ(poiAlbumVideoView.a);
    }

    @Override // X.C0WZH
    public final void i2() {
        String aid;
        String str = this.a.r;
        Aweme aweme = this.b.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            this.b.LJIILIIL();
            this.b.LJII();
        }
    }

    @Override // X.C0WZH
    public final void m2(boolean z) {
        String aid;
        if (z) {
            String str = this.a.r;
            Aweme aweme = this.b.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                o2();
                return;
            }
        }
        this.b.LJIILIIL();
        this.b.LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c8 A[PHI: r5
      0x01c8: PHI (r5v1 long) = (r5v0 long), (r5v0 long), (r5v2 long) binds: [B:74:0x011e, B:76:0x0124, B:78:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e2  */
    @Override // X.C0WZH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(int r13) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder.bindData(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiVideoViewHolder(View itemView, C16H1 viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_i_res_0x7f0a8549);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (PoiAlbumVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_h_res_0x7f0a8548);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ki_res_0x7f0ac651);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ew_res_0x7f0ac56d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zc5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
