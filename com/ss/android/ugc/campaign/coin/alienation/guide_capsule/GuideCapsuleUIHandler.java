package com.ss.android.ugc.campaign.coin.alienation.guide_capsule;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1135130fXI;
import X.InterfaceC1028803tT;
import X.InterfaceC1039503vC;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfSeparateText;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinExtendBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin.FirstCycleCoinUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GuideCapsuleUIHandler implements C04CL {
    public final GuideCapsuleBusinessOwner LIZ;
    public volatile CoinPendantConf LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    public final void LJ() {
        FirstCycleCoinExtendBusinessOwner firstCycleCoinExtendBusinessOwner;
        FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner;
        FirstCycleVideoExperienceBusinessOwner firstCycleVideoExperienceBusinessOwner;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZJ.getValue(), null);
        this.LIZIZ = null;
        GuideCapsuleBusinessOwner guideCapsuleBusinessOwner = this.LIZ;
        guideCapsuleBusinessOwner.getClass();
        C1028103tM.LIZIZ(guideCapsuleBusinessOwner);
        C04CE c04ce = C04CE.LIZIZ;
        Object objFindOwnerByPriority = c04ce.findOwnerByPriority(95000);
        if ((objFindOwnerByPriority instanceof FirstCycleVideoExperienceBusinessOwner) && (firstCycleVideoExperienceBusinessOwner = (FirstCycleVideoExperienceBusinessOwner) objFindOwnerByPriority) != null) {
            firstCycleVideoExperienceBusinessOwner.LIZIZ().LJFF();
        }
        Object objFindOwnerByPriority2 = c04ce.findOwnerByPriority(93001);
        if ((objFindOwnerByPriority2 instanceof FirstCycleCoinExtendBusinessOwner) && (firstCycleCoinExtendBusinessOwner = (FirstCycleCoinExtendBusinessOwner) objFindOwnerByPriority2) != null) {
            CoinPendantConf coinPendantConf = firstCycleCoinExtendBusinessOwner.LIZJ;
            if (coinPendantConf != null && coinPendantConf.getBottomArea() != null) {
                firstCycleCoinExtendBusinessOwner.LIZJ = null;
            }
            Object objFindOwnerByPriority3 = c04ce.findOwnerByPriority(93000);
            if ((objFindOwnerByPriority3 instanceof FirstCycleCoinBusinessOwner) && (firstCycleCoinBusinessOwner = (FirstCycleCoinBusinessOwner) objFindOwnerByPriority3) != null) {
                FirstCycleCoinUIHandler firstCycleCoinUIHandler = (FirstCycleCoinUIHandler) firstCycleCoinBusinessOwner.LIZ.getValue();
                firstCycleCoinUIHandler.LIZIZ = null;
                FirstCycleCoinBusinessOwner firstCycleCoinBusinessOwner2 = firstCycleCoinUIHandler.LIZ;
                firstCycleCoinBusinessOwner2.getClass();
                C1028103tM.LIZIZ(firstCycleCoinBusinessOwner2);
            }
        }
    }

    public GuideCapsuleUIHandler(GuideCapsuleBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((GuideCapsuleUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.guide_capsule.GuideCapsuleUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "GuideCapsuleUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJFF(View view) {
        PendantCapsuleView pendantCapsuleView;
        if (view != null) {
            UIUtils.setViewVisibility(view, 8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3s);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) && (pendantCapsuleView = (PendantCapsuleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            pendantCapsuleView.hideCapsule(null, false);
        }
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        Context context;
        String bubbleUrl;
        CoinPendantConfBubble bubble;
        if (view != null && (context = view.getContext()) != null) {
            CoinPendantConf coinPendantConf = this.LIZIZ;
            if (coinPendantConf != null && (bubble = coinPendantConf.getBubble()) != null) {
                bubbleUrl = bubble.getBubbleUrl();
            } else {
                bubbleUrl = null;
            }
            if (!TextUtils.isEmpty(bubbleUrl)) {
                C04CE c04ce = C04CE.LIZIZ;
                InterfaceC1039503vC interfaceC1039503vCRouter = c04ce.router();
                if (interfaceC1039503vCRouter == null) {
                    CampaignLogger.INSTANCE.e("GuideCapsuleUIHandler", "router is null");
                    return false;
                }
                InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
                this.LIZ.getClass();
                interfaceC1028803tTEventHelper.LJFF(99990, false, false);
                Intrinsics.checkNotNull(bubbleUrl);
                interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
                LJ();
                return true;
            }
        }
        return false;
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        int i = reason.LIZ;
        if (i != 1) {
            if (i == 3) {
                LJFF(view2);
            }
        } else {
            this.LIZLLL = true;
            LJFF(view2);
        }
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PendantCapsuleView pendantCapsuleView;
        CoinPendantConfBottomArea bottomArea;
        CoinPendantConfSeparateText bubbleTitle;
        Map<String, Object> logExtra;
        float fIntValue;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusiness GuideCapsuleUIHandler :");
        sb.append(reason);
        campaignLogger.i("GuideCapsuleUIHandler", StringBuilderCache.release(sb));
        int i = reason.LIZ;
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 6) {
            return;
        }
        if (view2 != null) {
            UIUtils.setViewVisibility(view2, 0);
        }
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d3s);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) {
            pendantCapsuleView = (PendantCapsuleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            pendantCapsuleView = null;
        }
        CoinPendantConf coinPendantConf = this.LIZIZ;
        if (coinPendantConf != null && (bottomArea = coinPendantConf.getBottomArea()) != null && (bubbleTitle = bottomArea.getBubbleTitle()) != null) {
            String str = "";
            if (pendantCapsuleView != null) {
                C1135130fXI c1135130fXI = new C1135130fXI("#FFE3AE", Float.valueOf(1.0f), "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f));
                ArrayList arrayList = new ArrayList();
                String contentPrefix = bubbleTitle.getContentPrefix();
                if (contentPrefix == null) {
                    contentPrefix = "";
                }
                String textColor = bubbleTitle.getTextColor();
                Integer textSize = bubbleTitle.getTextSize();
                float fIntValue2 = 11.0f;
                if (textSize != null) {
                    fIntValue = textSize.intValue();
                } else {
                    fIntValue = 11.0f;
                }
                arrayList.add(new C1132940fTl(contentPrefix, textColor, true, null, fIntValue, null));
                String contentSuffix = bubbleTitle.getContentSuffix();
                if (contentSuffix == null) {
                    contentSuffix = "";
                }
                String textColor2 = bubbleTitle.getTextColor();
                Integer textSize2 = bubbleTitle.getTextSize();
                if (textSize2 != null) {
                    fIntValue2 = textSize2.intValue();
                }
                arrayList.add(new C1132940fTl(contentSuffix, textColor2, true, null, fIntValue2, null));
                pendantCapsuleView.showCapsule(new C1127350fKk(c1135130fXI, new C1132900fTh(arrayList, null, null, null, null, false, null, null, 222), null, null, 36, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14316), false);
            }
            HashMap map = new HashMap();
            try {
                CoinPendantConf coinPendantConf2 = this.LIZIZ;
                if (coinPendantConf2 != null && (logExtra = coinPendantConf2.getLogExtra()) != null) {
                    for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                        if (entry.getValue() instanceof String) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                            map.put(key, (String) value);
                        } else {
                            map.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.guide_capsule.GuideCapsuleUIHandler", "showCapsule", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("build map event e:");
                sb2.append(th);
                campaignLogger2.e("GuideCapsuleUIHandler", StringBuilderCache.release(sb2));
            }
            map.put("bar_type", "capsule");
            C04CE c04ce = C04CE.LIZIZ;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
            String contentPrefix2 = bubbleTitle.getContentPrefix();
            if (contentPrefix2 == null) {
                contentPrefix2 = "";
            }
            String contentSuffix2 = bubbleTitle.getContentSuffix();
            if (contentSuffix2 != null) {
                str = contentSuffix2;
            }
            interfaceC1028803tTEventHelper.LJIIIZ(contentPrefix2.concat(str), map);
            if (!this.LIZLLL) {
                return;
            }
            InterfaceC1028803tT interfaceC1028803tTEventHelper2 = c04ce.eventHelper();
            this.LIZ.getClass();
            interfaceC1028803tTEventHelper2.LJ(99990);
            this.LIZLLL = false;
            return;
        }
        if (pendantCapsuleView == null) {
            return;
        }
        pendantCapsuleView.hideCapsule(null, false);
    }
}
