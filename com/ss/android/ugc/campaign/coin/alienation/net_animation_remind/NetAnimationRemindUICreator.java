package com.ss.android.ugc.campaign.coin.alienation.net_animation_remind;

import X.C04CE;
import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1034303uM;
import X.InterfaceC1039503vC;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NetAnimationRemindUICreator implements InterfaceC1034303uM {
    public final NetAnimationBusinessOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LJII() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean showCloseBtn() {
        return false;
    }

    public NetAnimationRemindUICreator(NetAnimationBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040703vO c1040703vO = new C1040703vO(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040703vO, new ALambdaS885S0100000_1(this, 310));
        return c1040703vO;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06f0, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 309));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIIIIZZ(View view, String str) {
        String bubbleUrl;
        CoinPendantConfBubble bubble;
        Context context = view.getContext();
        if (context == null) {
            return;
        }
        CoinPendantConf coinPendantConfLJIIJJI = this.LIZ.LJIIJJI();
        if (coinPendantConfLJIIJJI != null && (bubble = coinPendantConfLJIIJJI.getBubble()) != null) {
            bubbleUrl = bubble.getBubbleUrl();
        } else {
            bubbleUrl = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" click schema:");
        sb.append(bubbleUrl);
        campaignLogger.i("NetAnimationRemindUICreator", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(bubbleUrl)) {
            InterfaceC1039503vC interfaceC1039503vCRouter = C04CE.LIZIZ.router();
            if (interfaceC1039503vCRouter == null) {
                campaignLogger.e("NetAnimationRemindUICreator", "router is null");
            } else {
                Intrinsics.checkNotNull(bubbleUrl);
                interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
            }
        }
    }
}
