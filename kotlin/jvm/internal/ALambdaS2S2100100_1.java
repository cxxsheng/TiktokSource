package kotlin.jvm.internal;

import X.C04CE;
import X.C1028103tM;
import X.C1033403uD;
import X.C1102720eh1;
import X.C19VI;
import X.C21032085r;
import X.InterfaceC1033303uC;
import Y.ACallableS389S0100000_1;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS2S2100100_1 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        String aid;
        Map track = (Map) obj;
        Intrinsics.checkNotNullParameter(track, "$this$track");
        String eventType = ((C19VI) aLambdaS2S2100100_1.l2).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        track.put("enter_from", eventType);
        track.put("enter_method", aLambdaS2S2100100_1.s0);
        Aweme aweme = ((C19VI) aLambdaS2S2100100_1.l2).getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        track.put("group_id", aid);
        track.put("duration", String.valueOf(aLambdaS2S2100100_1.j3));
        track.put("exit_method", aLambdaS2S2100100_1.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        Throwable th = (Throwable) obj;
        ((NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2).LJIILIIL = false;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDYCoinSlideFinish doneCountTask error:");
        sb.append(th);
        campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
        DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
        String str = aLambdaS2S2100100_1.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS2S2100100_1.j3, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        Throwable th = (Throwable) obj;
        ((UnLoginCountDownUIHandler) aLambdaS2S2100100_1.l2).LJFF = false;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDYCoinSlideFinish doneCountTask error:");
        sb.append(th);
        campaignLogger.i("UnLoginCountDownUIHandler", StringBuilderCache.release(sb));
        DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
        String str = aLambdaS2S2100100_1.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS2S2100100_1.j3, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        Throwable th = (Throwable) obj;
        ((WatchVideoExperienceUIHandler) aLambdaS2S2100100_1.l2).LJII = false;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDYCoinSlideFinish doneCountTask error:");
        sb.append(th);
        campaignLogger.i("WatchVideoExperienceUIHandler", StringBuilderCache.release(sb));
        DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
        String str = aLambdaS2S2100100_1.s0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS2S2100100_1.j3, str, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        C1033403uD c1033403uD = (C1033403uD) obj;
        ((UnLoginCountDownUIHandler) aLambdaS2S2100100_1.l2).LJFF = false;
        int iLIZLLL = c1033403uD.LIZLLL();
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1000008) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyDYCoinSlideFinish doneCountTask code:");
                sb.append(c1033403uD.LIZLLL());
                sb.append(", do nothing");
                campaignLogger.i("UnLoginCountDownUIHandler", StringBuilderCache.release(sb));
                String strLJIIIIZZ = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
            } else {
                String strLJIIIIZZ2 = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ2)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ2, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
                CampaignLogger.INSTANCE.i("UnLoginCountDownUIHandler", "notifyDYCoinSlideFinish doneCountTask 1000008, need finish");
                UnLoginCountDownUIHandler unLoginCountDownUIHandler = (UnLoginCountDownUIHandler) aLambdaS2S2100100_1.l2;
                unLoginCountDownUIHandler.LIZJ = null;
                Task.callInBackground(new ACallableS389S0100000_1(unLoginCountDownUIHandler, 34));
            }
        } else {
            CoinPendantConf coinPendantConfLIZIZ = c1033403uD.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ != null) {
                ((UnLoginCountDownUIHandler) aLambdaS2S2100100_1.l2).LJ(coinPendantConfLIZIZ, true, true);
            } else {
                UnLoginCountDownUIHandler unLoginCountDownUIHandler2 = (UnLoginCountDownUIHandler) aLambdaS2S2100100_1.l2;
                unLoginCountDownUIHandler2.LIZJ = null;
                Task.callInBackground(new ACallableS389S0100000_1(unLoginCountDownUIHandler2, 33));
            }
        }
        C21032085r.LIZ(c1033403uD.LIZLLL(), System.currentTimeMillis() - aLambdaS2S2100100_1.j3, aLambdaS2S2100100_1.s0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        C1033403uD c1033403uD = (C1033403uD) obj;
        ((WatchVideoExperienceUIHandler) aLambdaS2S2100100_1.l2).LJII = false;
        int iLIZLLL = c1033403uD.LIZLLL();
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1000008) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyDYCoinSlideFinish doneCountTask code:");
                sb.append(c1033403uD.LIZLLL());
                sb.append(", do nothing");
                campaignLogger.i("WatchVideoExperienceUIHandler", StringBuilderCache.release(sb));
                String strLJIIIIZZ = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
            } else {
                String strLJIIIIZZ2 = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ2)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ2, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
                CampaignLogger.INSTANCE.i("WatchVideoExperienceUIHandler", "notifyDYCoinSlideFinish doneCountTask 1000008, need finish");
                WatchVideoExperienceUIHandler watchVideoExperienceUIHandler = (WatchVideoExperienceUIHandler) aLambdaS2S2100100_1.l2;
                watchVideoExperienceUIHandler.LIZJ = null;
                Task.callInBackground(new ACallableS389S0100000_1(watchVideoExperienceUIHandler, 38));
            }
        } else {
            CoinPendantConf coinPendantConfLIZIZ = c1033403uD.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ != null) {
                ((WatchVideoExperienceUIHandler) aLambdaS2S2100100_1.l2).LJI(coinPendantConfLIZIZ, true, true);
            } else {
                WatchVideoExperienceUIHandler watchVideoExperienceUIHandler2 = (WatchVideoExperienceUIHandler) aLambdaS2S2100100_1.l2;
                watchVideoExperienceUIHandler2.LIZJ = null;
                Task.callInBackground(new ACallableS389S0100000_1(watchVideoExperienceUIHandler2, 37));
            }
        }
        C21032085r.LIZ(c1033403uD.LIZLLL(), System.currentTimeMillis() - aLambdaS2S2100100_1.j3, aLambdaS2S2100100_1.s0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        BusinessStateManager businessStateManager;
        final C1033403uD c1033403uD = (C1033403uD) obj;
        int iLIZLLL = c1033403uD.LIZLLL();
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1000008) {
                ((NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2).LJIILIIL = false;
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyDYCoinSlideFinish doneCountTask code:");
                sb.append(c1033403uD.LIZLLL());
                sb.append(", do nothing");
                campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
                String strLJIIIIZZ = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
            } else {
                ((NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2).LJIILIIL = false;
                String strLJIIIIZZ2 = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ2)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ2, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
                CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "notifyDYCoinSlideFinish doneCountTask 1000008, need finish");
                Task.callInBackground(new ACallableS389S0100000_1((NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2, 31));
            }
        } else {
            CoinPendantConf coinPendantConfLIZIZ = c1033403uD.LIZ().LIZIZ();
            boolean z = true;
            if (coinPendantConfLIZIZ != null) {
                NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2;
                newPendantStyleUIHandler.LIZIZ = false;
                newPendantStyleUIHandler.LIZ.LJIIJ(coinPendantConfLIZIZ, true);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS2S2100100_1.j3;
            if (jCurrentTimeMillis > 800) {
                NewPendantStyleUIHandler newPendantStyleUIHandler2 = (NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2;
                newPendantStyleUIHandler2.LIZLLL = true;
                CoinPendantConf coinPendantConfLIZIZ2 = c1033403uD.LIZ().LIZIZ();
                if (coinPendantConfLIZIZ2 == null || coinPendantConfLIZIZ2.getBubble() == null) {
                    z = false;
                }
                newPendantStyleUIHandler2.LIZJ = z;
                IAlienationStateManager iAlienationStateManagerLIZ = BusinessStateManager.LIZ();
                if ((iAlienationStateManagerLIZ instanceof BusinessStateManager) && (businessStateManager = (BusinessStateManager) iAlienationStateManagerLIZ) != null) {
                    businessStateManager.LJ(new C1033403uD(c1033403uD.LIZ(), new C1102720eh1(null, false), 0), 180000);
                }
                ((NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2).LJIILIIL = false;
            } else {
                final NewPendantStyleUIHandler newPendantStyleUIHandler3 = (NewPendantStyleUIHandler) aLambdaS2S2100100_1.l2;
                View view = newPendantStyleUIHandler3.LJIIJ;
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.03tv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BusinessStateManager businessStateManager2;
                            NewPendantStyleUIHandler newPendantStyleUIHandler4 = newPendantStyleUIHandler3;
                            boolean z2 = true;
                            newPendantStyleUIHandler4.LIZLLL = true;
                            CoinPendantConf coinPendantConfLIZIZ3 = c1033403uD.LIZ().LIZIZ();
                            CoinPendantConfBubble bubble = null;
                            if (coinPendantConfLIZIZ3 != null) {
                                bubble = coinPendantConfLIZIZ3.getBubble();
                            }
                            if (bubble == null) {
                                z2 = false;
                            }
                            newPendantStyleUIHandler4.LIZJ = z2;
                            IAlienationStateManager iAlienationStateManagerLIZ2 = BusinessStateManager.LIZ();
                            if ((iAlienationStateManagerLIZ2 instanceof BusinessStateManager) && (businessStateManager2 = (BusinessStateManager) iAlienationStateManagerLIZ2) != null) {
                                businessStateManager2.LJ(new C1033403uD(c1033403uD.LIZ(), new C1102720eh1(null, false), 0), 180000);
                            }
                            newPendantStyleUIHandler3.LJIILIIL = false;
                        }
                    }, 800 - jCurrentTimeMillis);
                }
            }
        }
        C21032085r.LIZ(c1033403uD.LIZLLL(), System.currentTimeMillis() - aLambdaS2S2100100_1.j3, aLambdaS2S2100100_1.s0, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS2S2100100_1 aLambdaS2S2100100_1, Object obj) {
        Integer animationType;
        C1033403uD c1033403uD = (C1033403uD) obj;
        int iLIZLLL = c1033403uD.LIZLLL();
        Integer animationType2 = null;
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1000008) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyDYCoinSlideFinish doneCountTask code:");
                sb.append(c1033403uD.LIZLLL());
                sb.append(", do nothing");
                campaignLogger.i("UpwardStrokeUIHandler", StringBuilderCache.release(sb));
                String strLJIIIIZZ = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
            } else {
                String strLJIIIIZZ2 = c1033403uD.LIZ().LJIIIIZZ();
                if (!TextUtils.isEmpty(strLJIIIIZZ2)) {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), strLJIIIIZZ2, (Drawable) null);
                } else {
                    DuxToast.showToast(UGFileUtilsKt.getContext(), aLambdaS2S2100100_1.s1, (Drawable) null);
                }
                CampaignLogger.INSTANCE.i("UpwardStrokeUIHandler", "notifyDYCoinSlideFinish doneCountTask 1000008, need finish");
                ((UpwardStrokeUIHandler) aLambdaS2S2100100_1.l2).LJ();
            }
        } else {
            CoinPendantConf coinPendantConfLIZIZ = c1033403uD.LIZ().LIZIZ();
            if (coinPendantConfLIZIZ != null) {
                animationType = coinPendantConfLIZIZ.getAnimationType();
            } else {
                animationType = null;
            }
            ((UpwardStrokeUIHandler) aLambdaS2S2100100_1.l2).LIZ.getClass();
            if (UpwardStrokeBusinessOwner.LJIIJJI(animationType) || (animationType != null && animationType.intValue() == 7)) {
                UpwardStrokeBusinessOwner upwardStrokeBusinessOwner = ((UpwardStrokeUIHandler) aLambdaS2S2100100_1.l2).LIZ;
                Intrinsics.checkNotNull(c1033403uD);
                upwardStrokeBusinessOwner.getClass();
                CoinPendantConf coinPendantConfLIZIZ2 = c1033403uD.LIZ().LIZIZ();
                if (coinPendantConfLIZIZ2 != null) {
                    animationType2 = coinPendantConfLIZIZ2.getAnimationType();
                }
                if (!UpwardStrokeBusinessOwner.LJIIJJI(animationType2) && ((animationType2 == null || animationType2.intValue() != 7) && !UpwardStrokeBusinessOwner.LJIIIZ(c1033403uD.LIZ().LIZIZ()))) {
                    ((UpwardStrokeUIHandler) upwardStrokeBusinessOwner.LIZJ.getValue()).LJFF();
                } else {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    campaignLogger2.i("UpwardStrokeBusinessOwner", "countTaskResponse");
                    upwardStrokeBusinessOwner.LIZ = UpwardStrokeBusinessOwner.LJII();
                    upwardStrokeBusinessOwner.LIZLLL = c1033403uD.LIZ().LIZIZ();
                    CoinPendantConf coinPendantConf = upwardStrokeBusinessOwner.LIZLLL;
                    if (coinPendantConf != null) {
                        ((UpwardStrokeUIHandler) upwardStrokeBusinessOwner.LIZJ.getValue()).LJI(coinPendantConf);
                        Integer animationType3 = coinPendantConf.getAnimationType();
                        if (UpwardStrokeBusinessOwner.LJIIJJI(animationType3)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("toShowAwardAnimation coinPendantConf:");
                            sb2.append(coinPendantConf);
                            campaignLogger2.i("UpwardStrokeBusinessOwner", StringBuilderCache.release(sb2));
                            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
                            if (bubble != null && animationType3 != null) {
                                if (animationType3.intValue() == 6) {
                                    InterfaceC1033303uC interfaceC1033303uCLIZ = C1028103tM.LIZ(800000);
                                    if (interfaceC1033303uCLIZ != null) {
                                        interfaceC1033303uCLIZ.LJIIJ(new CoinPendantConf(5, null, coinPendantConf.getCenterLottie(), bubble, coinPendantConf.getAmount(), null, null, coinPendantConf.getNextAction(), null, null, null, null, null, false, null, null, null, null, null, null, null, true, ""), true);
                                    }
                                } else if (animationType3.intValue() == 10) {
                                    InterfaceC1033303uC interfaceC1033303uCLIZ2 = C1028103tM.LIZ(790000);
                                    if (interfaceC1033303uCLIZ2 != null) {
                                        interfaceC1033303uCLIZ2.LJIIJ(new CoinPendantConf(9, null, coinPendantConf.getCenterLottie(), bubble, coinPendantConf.getAmount(), null, null, coinPendantConf.getNextAction(), null, null, null, null, null, false, null, null, null, null, null, null, null, true, ""), true);
                                    }
                                }
                                C1028103tM.LIZIZ(upwardStrokeBusinessOwner);
                            }
                        }
                    }
                    if (animationType2 != null) {
                        animationType2.intValue();
                        C04CE.LIZIZ.eventHelper().LJIIIIZZ();
                    }
                }
            } else {
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("notifyDYCoinSlideFinish doneCountTask type:");
                sb3.append(animationType);
                sb3.append(", need finish");
                campaignLogger3.i("UpwardStrokeUIHandler", StringBuilderCache.release(sb3));
                if (animationType != null && (animationType.intValue() == 20 || animationType.intValue() == 21)) {
                    ((UpwardStrokeUIHandler) aLambdaS2S2100100_1.l2).LIZ.getClass();
                    InterfaceC1033303uC interfaceC1033303uCLIZ3 = C1028103tM.LIZ(180000);
                    if (interfaceC1033303uCLIZ3 != null) {
                        interfaceC1033303uCLIZ3.LJIIJ(c1033403uD.LIZ().LIZIZ(), false);
                    }
                }
                ((UpwardStrokeUIHandler) aLambdaS2S2100100_1.l2).LJ();
            }
        }
        C21032085r.LIZ(c1033403uD.LIZLLL(), System.currentTimeMillis() - aLambdaS2S2100100_1.j3, aLambdaS2S2100100_1.s0, "");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2100100_1(NewPendantStyleUIHandler newPendantStyleUIHandler, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = newPendantStyleUIHandler;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2100100_1(C19VI c19vi, String str, long j, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c19vi;
        this.s0 = str;
        this.j3 = j;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2100100_1(UnLoginCountDownUIHandler unLoginCountDownUIHandler, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = unLoginCountDownUIHandler;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2100100_1(WatchVideoExperienceUIHandler watchVideoExperienceUIHandler, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = watchVideoExperienceUIHandler;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2100100_1(UpwardStrokeUIHandler upwardStrokeUIHandler, String str, String str2, long j, int i) {
        super(1);
        this.$t = i;
        this.l2 = upwardStrokeUIHandler;
        this.s1 = str;
        this.s0 = str2;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2100100_1(long j, NewPendantStyleUIHandler newPendantStyleUIHandler, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = newPendantStyleUIHandler;
        this.s1 = str;
        this.s0 = str2;
    }
}
