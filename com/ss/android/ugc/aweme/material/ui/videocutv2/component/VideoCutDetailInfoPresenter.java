package com.ss.android.ugc.aweme.material.ui.videocutv2.component;

import X.C1325200kTr;
import X.C1325210kTs;
import X.C1325270kTy;
import X.C510010Jsa;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detailpage.base.components.header.BaseDetailInfoPresenter;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class VideoCutDetailInfoPresenter extends BaseDetailInfoPresenter {
    @Override // com.ss.android.ugc.aweme.detailpage.base.components.header.BaseDetailInfoPresenter, X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.detailpage.base.components.header.BaseDetailInfoPresenter
    public final C1325210kTs V() {
        return (C1325210kTs) getQContext().vmOfActivity(C1325200kTr.class);
    }

    public final C1325270kTy W() {
        return (C1325270kTy) getQContext().vmOfActivity(C1325270kTy.class);
    }

    @Override // com.ss.android.ugc.aweme.detailpage.base.components.header.BaseDetailInfoPresenter, X.AbstractC2239808jJ
    public final void T() {
        C1325200kTr c1325200kTr;
        C1325210kTs c1325210kTsV = V();
        if ((c1325210kTsV instanceof C1325200kTr) && (c1325200kTr = (C1325200kTr) c1325210kTsV) != null) {
            c1325200kTr.b.observe(getQContext().lifecycleOwner(), new C510010Jsa(new ALambdaS912S0100000_28(this, 219)));
            c1325200kTr.d.observe(getQContext().lifecycleOwner(), new C510010Jsa(new ALambdaS912S0100000_28(this, 220)));
            c1325200kTr.f.observe(getQContext().lifecycleOwner(), new C510010Jsa(new ALambdaS912S0100000_28(this, 221)));
            c1325200kTr.r.observe(getQContext().lifecycleOwner(), new C510010Jsa(new ALambdaS501S0200000_28(this, c1325200kTr, 48)));
            c1325200kTr.p.observe(getQContext().lifecycleOwner(), new C510010Jsa(new ALambdaS912S0100000_28(this, 222)));
            c1325200kTr.n.observe(getQContext().lifecycleOwner(), new C510010Jsa(new ALambdaS912S0100000_28(this, 223)));
        }
    }

    @Override // X.AbstractC2239808jJ
    public final void U() {
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        ((TextView) getQuery().find(R.id._2g9_res_0x7f0ab92a).view()).setTextSize(1, UIUtils.px2dip(getView().getContext(), r2.getTextSize() / currentFontScale) * 1.0f);
        ((TextView) getQuery().find(R.id._2g7_res_0x7f0ab928).view()).setTextSize(1, UIUtils.px2dip(getView().getContext(), r2.getTextSize() / currentFontScale) * 1.0f);
        ((TextView) getQuery().find(R.id._2g2_res_0x7f0ab923).view()).setTextSize(1, UIUtils.px2dip(getView().getContext(), r2.getTextSize() / currentFontScale) * 1.0f);
        ((TextView) getQuery().find(R.id._2g3_res_0x7f0ab924).view()).setTextSize(1, UIUtils.px2dip(getView().getContext(), r2.getTextSize() / currentFontScale) * 1.0f);
        getQuery().find(R.id._2g3_res_0x7f0ab924).view().setVisibility(8);
    }
}
