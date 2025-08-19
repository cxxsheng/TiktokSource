package com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down;

import X.C04CE;
import X.C0UKK;
import X.C1034203uL;
import X.C1039703vE;
import X.C1040703vO;
import X.C1107600eot;
import X.InterfaceC1034303uM;
import X.InterfaceC1039503vC;
import X.InterfaceC1103330ei0;
import X.InterfaceC1106530enA;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class UnLoginCountDownUICreator implements InterfaceC1034303uM {
    public final UnLoginCountDownBusinessOwner LIZ;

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

    public UnLoginCountDownUICreator(UnLoginCountDownBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1040703vO c1040703vO = new C1040703vO(context);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, c1040703vO, new ALambdaS885S0100000_1(this, 325));
        return c1040703vO;
    }

    @Override // X.InterfaceC1034303uM
    public final View LJI(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06f8, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1034203uL.LIZJ(PageSessionHandleDelay.DEFAULT, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS885S0100000_1(this, 324));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIIIIZZ(View view, final String str) {
        final Activity activity;
        Context context = view.getContext();
        Object obj = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (!ABManager.getInstance().getBooleanValue(true, "unlogin_jump_to_money", 31744, true)) {
                C1039703vE.LIZ.getClass();
                Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj2 == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inject not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                }
                if (obj2 instanceof InterfaceC1106530enA) {
                    obj = obj2;
                }
                InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
                if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                    loginParamBuilder.setActivity(activity);
                    loginParamBuilder.setEnterFrom("video_redpacket_pendant");
                    loginParamBuilder.setEnterMethod("click_pendant");
                    loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.03ug
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i, int i2, Object obj3) {
                            if (i == 1 && i2 == 1) {
                                this.a.LJIIIZ(activity, str);
                            }
                        }
                    });
                    iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                    return;
                }
            }
            LJIIIZ(activity, str);
        }
    }

    public final void LJIIIZ(Context context, String str) {
        String bubbleUrl;
        C1107600eot c1107600eot;
        CoinPendantConf coinPendantConf;
        CoinPendantConfBubble bubble;
        UnLoginCountDownUIHandler unLoginCountDownUIHandler = (UnLoginCountDownUIHandler) this.LIZ.LIZIZ.getValue();
        String strLJFF = null;
        if (unLoginCountDownUIHandler.LJIIIZ && (coinPendantConf = unLoginCountDownUIHandler.LIZIZ) != null && (bubble = coinPendantConf.getBubble()) != null) {
            bubbleUrl = bubble.getBubbleUrl();
        } else {
            bubbleUrl = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" click schema:");
        sb.append(bubbleUrl);
        campaignLogger.i("UnLoginCountDownUICreator", StringBuilderCache.release(sb));
        if (bubbleUrl == null || bubbleUrl.length() == 0) {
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
            campaignLogger.i("UnLoginCountDownUICreator", StringBuilderCache.release(sb3));
            bubbleUrl = strLJFF;
        }
        if (!TextUtils.isEmpty(bubbleUrl)) {
            InterfaceC1039503vC interfaceC1039503vCRouter = C04CE.LIZIZ.router();
            if (interfaceC1039503vCRouter == null) {
                campaignLogger.e("UnLoginCountDownUICreator", "router is null");
            } else {
                Intrinsics.checkNotNull(bubbleUrl);
                interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
            }
        }
    }
}
