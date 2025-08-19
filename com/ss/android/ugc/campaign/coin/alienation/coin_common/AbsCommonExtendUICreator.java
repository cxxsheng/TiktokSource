package com.ss.android.ugc.campaign.coin.alienation.coin_common;

import X.AbstractC1019903s2;
import X.C04CE;
import X.C1022203sP;
import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1034303uM;
import X.InterfaceC1039503vC;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class AbsCommonExtendUICreator implements InterfaceC1034303uM {
    public final AbstractC1019903s2 LIZ;

    @Override // X.InterfaceC1034303uM
    public boolean LIZ() {
        return this instanceof C1022203sP;
    }

    @Override // X.InterfaceC1034303uM
    public boolean LIZIZ() {
        return this instanceof C1022203sP;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public View LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC1034303uM
    public boolean LJII() {
        return this instanceof C1022203sP;
    }

    @Override // X.InterfaceC1034303uM
    public boolean showCloseBtn() {
        return this instanceof C1022203sP;
    }

    public AbsCommonExtendUICreator(AbstractC1019903s2 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040703vO c1040703vO = new C1040703vO(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040703vO, new ALambdaS885S0100000_1(this, 294));
        return c1040703vO;
    }

    public void LJIIIIZZ(View view) {
        Context context;
        CoinPendantConfBubble bubble;
        String bubbleUrl = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context == null) {
            CampaignLogger.INSTANCE.e("AbsCommonExtendUICreator", "interceptPendantClick context null");
            return;
        }
        CoinPendantConf coinPendantConfLJIIL = this.LIZ.LJIIL();
        if (coinPendantConfLJIIL != null && (bubble = coinPendantConfLJIIL.getBubble()) != null) {
            bubbleUrl = bubble.getBubbleUrl();
        }
        if (!TextUtils.isEmpty(bubbleUrl)) {
            InterfaceC1039503vC interfaceC1039503vCRouter = C04CE.LIZIZ.router();
            if (interfaceC1039503vCRouter == null) {
                CampaignLogger.INSTANCE.e("AbsCommonExtendUICreator", "router is null");
            } else {
                Intrinsics.checkNotNull(bubbleUrl);
                interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
            }
        }
    }
}
