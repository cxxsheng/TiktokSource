package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import android.graphics.drawable.GradientDrawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorSharePlugin;
import com.tt.option.share.ShareInfoModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class LiveShareAnchorView extends NormalAnchorView {
    public final /* synthetic */ LiveAnchorSharePlugin LIZLLL;

    static {
        new Companion(0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZIZ() {
        return "live_share";
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final String LIZLLL() {
        return "live_share";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILJJIL() {
        LJ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJFF() {
        super.LJFF();
        this.LIZLLL.getClass();
        LiveAnchorSharePlugin.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJIIL() {
        super.LJIIL();
        this.LIZLLL.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILLIIL() {
        this.LIZJ.setText("分享此页");
        this.LIZJ.setTextColor(ResUtils.getColor(R.color.__res_0x7f061372));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.NormalAnchorView
    public final void LJIILL() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(LJIIIZ(Float.valueOf(27.0f)));
        this.LIZJ.setBackground(gradientDrawable);
        this.LIZJ.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f0846e0, 0, 0, 0);
        this.LIZJ.setPadding(LJIIIZ(73), 0, LJIIIZ(73), 0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView
    public final void LJIIIIZZ(ShareInfoModel shareInfoModel) throws JSONException {
        this.LIZLLL.LIZIZ(shareInfoModel);
        String currentPage = LIZJ();
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        this.LIZLLL.LIZ(shareInfoModel, currentPage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShareAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        super(container, appContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZLLL = new LiveAnchorSharePlugin(appContext);
    }
}
