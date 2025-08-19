package com.ss.android.ugc.campaign.coin.alienation.watch_video_experience;

import X.C04CE;
import X.C0UKK;
import X.C1034203uL;
import X.C1039703vE;
import X.C1040703vO;
import X.C1107600eot;
import X.InterfaceC1034303uM;
import X.InterfaceC1039503vC;
import X.InterfaceC1103330ei0;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class WatchVideoExperienceUICreator implements InterfaceC1034303uM {
    public final WatchVideoExperienceBusinessOwner LIZ;

    @Override // X.InterfaceC1034303uM
    public final boolean LIZ() {
        return true;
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
        return true;
    }

    @Override // X.InterfaceC1034303uM
    public final boolean showCloseBtn() {
        return true;
    }

    public WatchVideoExperienceUICreator(WatchVideoExperienceBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040703vO c1040703vO = new C1040703vO(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040703vO, new ALambdaS885S0100000_1(this, 327));
        return c1040703vO;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06f7, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 326));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIIIIZZ(View view, String str) {
        String str2;
        C1107600eot c1107600eot;
        Context context = view.getContext();
        if (context == null) {
            return;
        }
        WatchVideoExperienceUIHandler watchVideoExperienceUIHandlerLJII = this.LIZ.LJII();
        String strLJFF = null;
        if (watchVideoExperienceUIHandlerLJII.LJIIJJI) {
            str2 = watchVideoExperienceUIHandlerLJII.LJIIL;
        } else {
            str2 = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" click schema:");
        sb.append(str2);
        campaignLogger.i("WatchVideoExperienceUICreator", StringBuilderCache.release(sb));
        if (str2 == null || str2.length() == 0) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null) {
                strLJFF = c1107600eot.LJFF();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(" click multiSchema:");
            sb3.append(strLJFF);
            campaignLogger.i("WatchVideoExperienceUICreator", StringBuilderCache.release(sb3));
            str2 = strLJFF;
        }
        if (!TextUtils.isEmpty(str2)) {
            InterfaceC1039503vC interfaceC1039503vCRouter = C04CE.LIZIZ.router();
            if (interfaceC1039503vCRouter == null) {
                campaignLogger.e("WatchVideoExperienceUICreator", "router is null");
            } else {
                Intrinsics.checkNotNull(str2);
                interfaceC1039503vCRouter.LIZ(context, str2, "coin_pendant_view", null, null);
            }
        }
    }
}
