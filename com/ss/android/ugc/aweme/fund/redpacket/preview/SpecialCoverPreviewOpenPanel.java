package com.ss.android.ugc.aweme.fund.redpacket.preview;

import X.C1AV7;
import X.C2184461AUn;
import X.C2184571AUy;
import X.C2185381AYb;
import X.C23435090c;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0200000_46;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.model.CommonInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.ContentInfo;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SpecialCoverPreviewOpenPanel extends C1AV7 {
    public final RedPacketCoverPreviewActivity q;

    @Override // X.C1AV7
    public final void LJJI() {
    }

    @Override // X.AbstractC2184481AUp
    public final boolean LJIILLIIL() {
        C2184571AUy.LIZ(this.q._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e), this.d, this.l, new ALambdaS851S0100000_20(this, 434));
        return false;
    }

    @Override // X.C1AV7
    public final void LJIJJLI() {
        DuxImageView duxImageView = this.l;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS33S0200000_20(this, duxImageView, 61));
        LinearLayout linearLayout = this.j;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS57S0200000_46(linearLayout, this, 8));
    }

    @Override // X.C1AV7, X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) {
        String str;
        C2184461AUn c2184461AUn;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof C2184461AUn) || (c2184461AUn = (C2184461AUn) params) == null || (str = c2184461AUn.LJI) == null) {
            str = "";
        }
        this.p = str;
        super.LJIIL(params);
    }

    @Override // X.C1AV7
    public final void LJIL(ContentInfo contentInfo) throws Resources.NotFoundException {
        this.i.LJIJJ(this.n, Integer.valueOf(contentInfo.getFontColor()), C23435090c.LIZJ(R.string.__res_0x7f114821));
    }

    @Override // X.C1AV7
    public final void LJJ(CommonInfo commonInfo) {
        this.g.setActualImageResource(R.drawable.__res_0x7f082a7a);
        this.h.setText(C23435090c.LIZJ(R.string.__res_0x7f1147f1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialCoverPreviewOpenPanel(RedPacketCoverPreviewActivity activity, ViewGroup container) {
        super(container, activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        this.q = activity;
    }
}
