package com.ss.android.ugc.campaign.coin.pendant;

import X.C962250b2S;
import X.InterfaceC595170NFw;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.campaign.coin.settings.CoinPendantOhrPredictExperiment;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;

/* loaded from: classes19.dex */
public final class CoinPendantClientAiHelper {
    public boolean LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(935));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(552));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(554));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(553));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 410));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(936));

    public final Keva LIZ() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final SmartOHRService LIZJ() {
        return (SmartOHRService) this.LIZLLL.getValue();
    }

    public final boolean LJ() {
        return LIZ().getBoolean("is_drag_up", false);
    }

    public final String LIZIZ() {
        int i = LIZ().getInt("lastPredictResult", 0);
        if (i != 1) {
            if (i != 2) {
                return "2";
            }
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final float LIZLLL() {
        if (((Keva) DouyinPendantDefaultPositionExp.LIZIZ.getValue()).getBoolean("is_enough", true) && ((Boolean) DouyinPendantDefaultPositionExp.LIZ.getValue()).booleanValue()) {
            return ((Number) this.LJI.getValue()).floatValue();
        }
        return 0.0f;
    }

    public final boolean LJFF() {
        boolean z;
        if (UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2 < LJI()) {
            z = true;
        } else {
            z = false;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isStayOnRight: ");
        sb.append(z);
        campaignLogger.d("PendantClientAiHelper", StringBuilderCache.release(sb));
        return z;
    }

    public final float LJI() {
        boolean z;
        boolean z2;
        float fLIZLLL = LIZLLL();
        if (CoinPendantOhrPredictExperiment.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (LJ()) {
                fLIZLLL = LIZ().getFloat("current_x", 0.0f);
            } else {
                fLIZLLL = LIZLLL();
            }
        } else {
            if (CoinPendantOhrPredictExperiment.LIZ() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (LJ()) {
                    fLIZLLL = LIZ().getFloat("current_x", 0.0f);
                } else if (LIZ().getInt("mostUsedHand", 0) != 0 && LIZ().getInt("mostUsedHand", 0) == 1) {
                    fLIZLLL = ((Number) this.LJI.getValue()).floatValue();
                } else {
                    fLIZLLL = LIZLLL();
                }
            } else if (CoinPendantOhrPredictExperiment.LIZ() == 3) {
                if (LJ()) {
                    fLIZLLL = LIZ().getFloat("current_x", 0.0f);
                } else if (LIZ().getInt("mostUsedHand", 0) != 0 && LIZ().getInt("mostUsedHand", 0) == 1) {
                    fLIZLLL = ((Number) this.LJI.getValue()).floatValue();
                } else {
                    fLIZLLL = LIZLLL();
                }
            }
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryInitialPositionX is called, result = ");
        sb.append(fLIZLLL);
        sb.append(", isDragUp = ");
        sb.append(LJ());
        campaignLogger.i("PendantClientAiHelper", StringBuilderCache.release(sb));
        return fLIZLLL;
    }

    public final float LJII() {
        boolean z;
        float fFloatValue;
        float fFloatValue2 = ((Number) this.LIZ.getValue()).floatValue();
        if (CoinPendantOhrPredictExperiment.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (LJ()) {
                fFloatValue = LIZ().getFloat("current_y", 0.0f);
            } else {
                fFloatValue = ((Number) this.LIZ.getValue()).floatValue();
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryInitialPositionY is called, result = ");
            sb.append(fFloatValue);
            campaignLogger.i("PendantClientAiHelper", StringBuilderCache.release(sb));
            return fFloatValue;
        }
        if (LJ() && (CoinPendantOhrPredictExperiment.LIZ() == 2 || CoinPendantOhrPredictExperiment.LIZ() == 3)) {
            fFloatValue2 = LIZ().getFloat("current_y", 0.0f);
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("queryInitialPositionY is called, result = ");
        sb2.append(fFloatValue2);
        sb2.append(", isDragUp = ");
        sb2.append(LJ());
        campaignLogger2.i("PendantClientAiHelper", StringBuilderCache.release(sb2));
        return fFloatValue2;
    }

    public final void LJIIIIZZ() {
        int iLIZ;
        boolean z;
        int iLIZ2;
        int iLIZ3;
        int iLIZ4;
        C962250b2S c962250b2SLIZ = LIZJ().LIZ();
        if (c962250b2SLIZ != null) {
            iLIZ = c962250b2SLIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        Integer numValueOf = Integer.valueOf(iLIZ);
        if (numValueOf.intValue() != LIZ().getInt("lastPredictResult", 0)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            LIZ().storeInt("lastPredictResult", iIntValue);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set lastPredictResult is called, lastPredictResult = ");
            sb.append(iIntValue);
            campaignLogger.i("PendantClientAiHelper", StringBuilderCache.release(sb));
        }
        C962250b2S c962250b2SMostUsedHand = LIZJ().mostUsedHand(true);
        if (c962250b2SMostUsedHand != null) {
            iLIZ2 = c962250b2SMostUsedHand.LIZ();
        } else {
            iLIZ2 = 0;
        }
        Integer numValueOf2 = Integer.valueOf(iLIZ2);
        if (numValueOf2.intValue() != LIZ().getInt("mostUsedHand", 0)) {
            int iIntValue2 = numValueOf2.intValue();
            LIZ().storeInt("mostUsedHand", iIntValue2);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set mostUsedHand is called, mostUsedHand = ");
            sb2.append(iIntValue2);
            campaignLogger2.i("PendantClientAiHelper", StringBuilderCache.release(sb2));
        }
        C962250b2S c962250b2SLIZJ = LIZJ().LIZJ(false);
        if (c962250b2SLIZJ != null) {
            iLIZ3 = c962250b2SLIZJ.LIZ();
        } else {
            iLIZ3 = 0;
        }
        Integer numValueOf3 = Integer.valueOf(iLIZ3);
        if (numValueOf3.intValue() != LIZ().getInt("sessionPreferredHand", 0)) {
            int iIntValue3 = numValueOf3.intValue();
            LIZ().storeInt("sessionPreferredHand", iIntValue3);
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("set sessionPreferredHand is called, sessionPreferredHand = ");
            sb3.append(iIntValue3);
            campaignLogger3.i("PendantClientAiHelper", StringBuilderCache.release(sb3));
        }
        InterfaceC595170NFw recentlyUsedHand = LIZJ().getRecentlyUsedHand();
        if (recentlyUsedHand != null) {
            iLIZ4 = recentlyUsedHand.LIZ();
        } else {
            iLIZ4 = 0;
        }
        Integer numValueOf4 = Integer.valueOf(iLIZ4);
        if (numValueOf4.intValue() != LIZ().getInt("recentlyUsedHand", 0)) {
            int iIntValue4 = numValueOf4.intValue();
            LIZ().storeInt("recentlyUsedHand", iIntValue4);
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("set recentlyUsedHand is called, recentlyUsedHand = ");
            sb4.append(iIntValue4);
            campaignLogger4.i("PendantClientAiHelper", StringBuilderCache.release(sb4));
        }
        CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("readAllHandsValue is called, lastPredictResult = ");
        sb5.append(LIZ().getInt("lastPredictResult", 0));
        sb5.append(", mostUsedHand = ");
        sb5.append(LIZ().getInt("mostUsedHand", 0));
        sb5.append(", sessionPreferredHand = ");
        sb5.append(LIZ().getInt("mostUsedHand", 0));
        sb5.append(", recentlyUsedHand = ");
        sb5.append(LIZ().getInt("recentlyUsedHand", 0));
        campaignLogger5.i("PendantClientAiHelper", StringBuilderCache.release(sb5));
    }

    public final void LJIIIZ(float f, float f2) {
        LIZ().storeFloat("current_x", f);
        LIZ().storeFloat("current_y", f2);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantPosition is called, x = ");
        sb.append(f);
        sb.append(", y = ");
        sb.append(f2);
        sb.append(", currentPosX = ");
        sb.append(LIZ().getFloat("current_x", 0.0f));
        sb.append(", currentPosY = ");
        sb.append(LIZ().getFloat("current_y", 0.0f));
        campaignLogger.i("PendantClientAiHelper", StringBuilderCache.release(sb));
    }
}
