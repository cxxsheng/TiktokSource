package com.ss.android.ugc.campaign.coin.alienation.new_pendant_style;

import X.C04CE;
import X.C0UKK;
import X.C1034203uL;
import X.C1039703vE;
import X.C1040703vO;
import X.C1107600eot;
import X.InterfaceC1034303uM;
import X.InterfaceC1039503vC;
import X.InterfaceC1103330ei0;
import Y.ACallableS7S0001000_1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class NewPendantStyleUICreator implements InterfaceC1034303uM {
    public final NewPendantUIBusinessOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean showCloseBtn() {
        return false;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZIZ() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf == null || (animationType = coinPendantConf.getAnimationType()) == null || animationType.intValue() != 20) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean LIZLLL() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf == null || (animationType = coinPendantConf.getAnimationType()) == null || animationType.intValue() != 21) {
            return false;
        }
        return true;
    }

    public NewPendantStyleUICreator(NewPendantUIBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040703vO c1040703vO = new C1040703vO(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040703vO, new ALambdaS885S0100000_1(this, 312));
        return c1040703vO;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJ(Context context) {
        boolean z;
        Integer animationType;
        Intrinsics.checkNotNullParameter(context, "context");
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 20) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06f1, null, false);
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) throws Throwable {
        boolean z;
        Integer animationType;
        Intrinsics.checkNotNullParameter(context, "context");
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 21) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06f1, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 311));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIIIIZZ(View view) {
        Context applicationContext;
        C1107600eot c1107600eot;
        if (!((NewPendantStyleUIHandler) this.LIZ.LIZIZ.getValue()).interceptPendantClick(view)) {
            this.LIZ.getClass();
            Task.callInBackground(new ACallableS7S0001000_1(0));
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            String strLJFF = null;
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null) {
                strLJFF = c1107600eot.LJFF();
            }
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("12click multiSchema:");
            sb2.append(strLJFF);
            campaignLogger2.i("NewPendantStyleUICreator", StringBuilderCache.release(sb2));
            InterfaceC1039503vC interfaceC1039503vCRouter = C04CE.LIZIZ.router();
            if (interfaceC1039503vCRouter == null) {
                campaignLogger2.e("NewPendantStyleUICreator", "router is null");
                return;
            }
            if (view == null || (applicationContext = view.getContext()) == null) {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            Intrinsics.checkNotNull(strLJFF);
            interfaceC1039503vCRouter.LIZ(applicationContext, strLJFF, "coin_pendant_view", null, null);
        }
    }
}
