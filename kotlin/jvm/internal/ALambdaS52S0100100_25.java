package kotlin.jvm.internal;

import X.C1025060cfl;
import X.C1038603v3;
import X.C1125790fIE;
import X.C1128360fMN;
import X.C1132990fTq;
import X.C1133640fUt;
import X.C1139710feg;
import X.C1140360ffj;
import X.C1141390fhO;
import X.C1141860fi9;
import X.C1143910flS;
import X.C1146630fpq;
import X.C1147290fqu;
import X.C21032085r;
import X.C549160LYx;
import X.C824140WEn;
import X.C910510Zh0;
import X.InterfaceC1146760fq3;
import X.InterfaceC1152290fyy;
import X.InterfaceC5649022a;
import Y.ACallableS412S0100000_25;
import android.app.Activity;
import android.content.Context;
import bolts.Task;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog;
import com.ss.android.ugc.aweme.goldbooster.popup.ChallengeTaskPublishTask;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsDataBuilder;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import com.ss.android.ugc.aweme.share_fission.spi.ShareFissionFeedDyliteServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ALambdaS52S0100100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(InterfaceC1146760fq3 interfaceC1146760fq3, long j, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
    }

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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        TipsDataBuilder TipsData = (TipsDataBuilder) obj;
        Intrinsics.checkNotNullParameter(TipsData, "$this$TipsData");
        String strLJFF = ((C1143910flS) aLambdaS52S0100100_25.l0).LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        TipsData.setContent(strLJFF);
        TipsData.setDuration(aLambdaS52S0100100_25.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        C1132990fTq c1132990fTqLJIILIIL;
        long j;
        boolean z;
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        C1133640fUt c1133640fUt = (C1133640fUt) ((C1139710feg) aLambdaS52S0100100_25.l0).LIZ();
        if (c1133640fUt != null) {
            c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL();
        } else {
            c1132990fTqLJIILIIL = null;
        }
        send.LIZ = c1132990fTqLJIILIIL;
        long j2 = aLambdaS52S0100100_25.j1;
        if (j2 > 0) {
            j = j2;
        } else {
            j = send.LJII;
        }
        send.LJII = j;
        if (j2 > 0) {
            z = true;
        } else {
            z = false;
        }
        send.LIZJ = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        RewardedAdTimer rewardedAdTimer = (RewardedAdTimer) aLambdaS52S0100100_25.l0;
        rewardedAdTimer.LJI(rewardedAdTimer.LIZ + aLambdaS52S0100100_25.j1);
        if (((RewardedAdTimer) aLambdaS52S0100100_25.l0).LIZIZ()) {
            Disposable disposable = ((RewardedAdTimer) aLambdaS52S0100100_25.l0).LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            ((RewardedAdTimer) aLambdaS52S0100100_25.l0).LIZLLL = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS52S0100100_25.j1;
        ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).showRetryDialog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestDoneRedPacket, request client error, msg=");
        String message = th.getMessage();
        String str = "";
        if (message == null) {
            message = "";
        }
        sb.append(message);
        ALog.i("BigRedPacketDialog", StringBuilderCache.release(sb));
        C1141860fi9.LJII("big_red_packet_open_request_client_fail", ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).enterFrom, -99, -99, Boolean.FALSE, false, 0, 0, 0, 0, "");
        String str2 = ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).enterFrom;
        String message2 = th.getMessage();
        if (message2 != null) {
            str = message2;
        }
        C1141860fi9.LJ(str2, "red_packet_by_default", false, jCurrentTimeMillis, -1, str, null, 64);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        boolean z;
        String message;
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS52S0100100_25.j1;
        String str = FeedTaskGuideCardManager.LIZ;
        if (str == null) {
            str = "";
        }
        int i = FeedTaskGuideCardManager.LJI;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C1146630fpq.LIZ.onFeedTaskCardRequestEvent(str, false, jCurrentTimeMillis, z, i, 0, message);
        FeedTaskGuideCardManager.LJI++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRequest is failed. errMsg = ");
        if (th != null) {
            message2 = th.getMessage();
        }
        sb.append(message2);
        ALog.e("FeedTaskGuideCardApiManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        String strLIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL()) {
            ShareFissionFeedDyliteServiceImpl shareFissionFeedDyliteServiceImpl = (ShareFissionFeedDyliteServiceImpl) aLambdaS52S0100100_25.l0;
            C1038603v3 c1038603v3 = (C1038603v3) c1139710feg.LIZ();
            if (c1038603v3 != null) {
                strLIZ = c1038603v3.LIZ();
            } else {
                strLIZ = null;
            }
            shareFissionFeedDyliteServiceImpl.showToast(strLIZ);
        } else {
            ((ShareFissionFeedDyliteServiceImpl) aLambdaS52S0100100_25.l0).showToast(c1139710feg.LIZJ());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reflowDone, res=");
        sb.append(c1139710feg);
        ALog.i("ShareFissionFeedService", StringBuilderCache.release(sb));
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS52S0100100_25.j1, "/luckycat/activity/i/api/v1/i/invite/ack_invite/", strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPendant fail, t=");
        sb.append(th);
        ALog.e("ShareFissionFeedVM", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS52S0100100_25.l0;
        if (function1 != null) {
            function1.invoke(null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS52S0100100_25.j1, "/aweme/ug/lite/luckyapi/v1/awemelite/fission_share/pendant", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestInviteDone fail, params=");
        sb.append((C910510Zh0) aLambdaS52S0100100_25.l0);
        sb.append(", t=");
        sb.append(th);
        ALog.e("ShareFissionFeedVM", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS52S0100100_25.j1, "/aweme/ug/lite/luckyapi/v1/awemelite/fission_share/share_done", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        C1125790fIE c1125790fIE = (C1125790fIE) obj;
        if (c1125790fIE.LIZJ() == 0 && c1125790fIE.LIZ() != null) {
            ((Function1) aLambdaS52S0100100_25.l0).invoke(c1125790fIE.LIZ());
            Task.callInBackground(new ACallableS412S0100000_25(c1125790fIE, 28));
        } else {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            String strLIZIZ = c1125790fIE.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "网络异常，请稍后重试";
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, strLIZIZ, null, null, 0, true, null, false, 220, null);
        }
        int iLIZJ = c1125790fIE.LIZJ();
        String strLIZIZ2 = c1125790fIE.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        C21032085r.LIZ(iLIZJ, System.currentTimeMillis() - aLambdaS52S0100100_25.j1, "/aweme/ug/incentive/luckyapi/v1/awemeug/big_luck_draw/video_task_info/", strLIZIZ2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        Integer numLJIIJ;
        boolean z;
        String strLJIIJJI;
        C824140WEn c824140WEn;
        C1139710feg c1139710feg = (C1139710feg) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS52S0100100_25.j1;
        if (c1139710feg != null && (c824140WEn = (C824140WEn) c1139710feg.LIZ()) != null) {
            numLJIIJ = c824140WEn.LJIIJ();
        } else {
            numLJIIJ = null;
        }
        if (c1139710feg != null && c1139710feg.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z && numLJIIJ != null) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            C824140WEn c824140WEn2 = (C824140WEn) c1139710feg.LIZ();
            if (c824140WEn2 != null) {
                strLJIIJJI = c824140WEn2.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            if (numLJIIJ.intValue() == 0) {
                ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).goRedPacketActivity(validTopActivity, (C824140WEn) c1139710feg.LIZ());
            } else if (numLJIIJ.intValue() == 1) {
                if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
                    InterfaceC5649022a.LIZ.getClass();
                    InterfaceC5649022a interfaceC5649022aLIZ = C1140360ffj.LIZ();
                    if (interfaceC5649022aLIZ != null) {
                        interfaceC5649022aLIZ.LIZ("BigRedPacketDialog", validTopActivity, strLJIIJJI, null, null, null, new InterfaceC1152290fyy() { // from class: X.0fi3
                            @Override // X.InterfaceC1152290fyy
                            public final void onClose() {
                                ALog.i("BigRedPacketDialog", "requestDoneRedPacket, onClose");
                            }

                            @Override // X.InterfaceC1152290fyy
                            public final void onLoadSuccess() {
                                ALog.i("BigRedPacketDialog", "requestDoneRedPacket, onLoadSuccess");
                            }

                            @Override // X.InterfaceC1152290fyy
                            public final void onOpen() {
                                ALog.i("BigRedPacketDialog", "requestDoneRedPacket, onOpen");
                            }

                            @Override // X.InterfaceC1152290fyy
                            public final void onLoadFailed(Throwable throwable) {
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                ALog.i("BigRedPacketDialog", "requestDoneRedPacket, onLoadFailed");
                            }
                        }, null);
                    }
                } else {
                    ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).goRedPacketActivity(validTopActivity, null);
                }
            } else if (numLJIIJ.intValue() == 2) {
                if (strLJIIJJI != null && strLJIIJJI.length() != 0) {
                    AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(validTopActivity, strLJIIJJI, null);
                } else {
                    ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).goRedPacketActivity(validTopActivity, null);
                }
            }
            ALog.i("BigRedPacketDialog", "requestDoneRedPacket, schema=" + strLJIIJJI + ", landingType=" + numLJIIJ);
            C1141860fi9.LJII("big_red_packet_open_request_suc", ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).enterFrom, -99, -99, Boolean.FALSE, false, 0, 0, 0, 0, "");
            C1141860fi9.LJ(((BigRedPacketDialog) aLambdaS52S0100100_25.l0).enterFrom, "red_packet_by_default", true, jCurrentTimeMillis, 0, null, (C824140WEn) c1139710feg.LIZ(), 48);
        } else {
            Activity validTopActivity2 = ActivityStack.getValidTopActivity();
            if (validTopActivity2 != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, validTopActivity2, "抱歉，您的账号存在异常", null, null, 0, false, null, false, 252, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestDoneRedPacket, request server error, msg=");
                String strLIZJ = c1139710feg.LIZJ();
                String str = "";
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                sb.append(strLIZJ);
                ALog.i("BigRedPacketDialog", StringBuilderCache.release(sb));
                C1141860fi9.LJII("big_red_packet_open_request_fail", ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).enterFrom, -99, -99, Boolean.FALSE, false, 0, 0, 0, 0, "");
                String str2 = ((BigRedPacketDialog) aLambdaS52S0100100_25.l0).enterFrom;
                int errorCode = c1139710feg.getErrorCode();
                String errorMsg = c1139710feg.getErrorMsg();
                if (errorMsg != null) {
                    str = errorMsg;
                }
                C1141860fi9.LJ(str2, "red_packet_by_default", false, jCurrentTimeMillis, errorCode, str, null, 64);
            } else {
                ALog.e("BigRedPacketDialog", "requestDoneRedpack, activity is null");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS52S0100100_25 aLambdaS52S0100100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg == null) {
            C549160LYx.LIZ((ChallengeTaskPublishTask) aLambdaS52S0100100_25.l0, false);
            ALog.i("ChallengeTaskPublishTask", "data is null");
        } else {
            ChallengeTaskPublishTask challengeTaskPublishTask = (ChallengeTaskPublishTask) aLambdaS52S0100100_25.l0;
            long j = aLambdaS52S0100100_25.j1;
            if (c1139710feg.LIZIZ() == 0 && c1139710feg.LIZ() != null) {
                challengeTaskPublishTask.a = (C1147290fqu) c1139710feg.LIZ();
                C549160LYx.LIZ(challengeTaskPublishTask, true);
                challengeTaskPublishTask.LJI().mobTriggerEvent("", challengeTaskPublishTask.LJFF(), false);
                challengeTaskPublishTask.LJI().mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", challengeTaskPublishTask.LJFF(), false);
                ALog.i("ChallengeTaskPublishTask", "request success");
            } else if (ArraysKt___ArraysKt.contains(new int[]{0, 10007}, c1139710feg.LIZIZ()) && c1139710feg.LIZ() == null) {
                C549160LYx.LIZ(challengeTaskPublishTask, false);
                if (c1139710feg.LIZ() == null) {
                    challengeTaskPublishTask.LJI().mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", challengeTaskPublishTask.LJFF(), false);
                } else {
                    challengeTaskPublishTask.LJI().mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", challengeTaskPublishTask.LJFF(), false);
                }
                ALog.i("ChallengeTaskPublishTask", "inner data is null and error number is in 0..10007");
            } else {
                C549160LYx.LIZ(challengeTaskPublishTask, false);
                challengeTaskPublishTask.LJI().mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", challengeTaskPublishTask.LJFF(), false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error number is ");
                sb.append(c1139710feg.LIZIZ());
                ALog.i("ChallengeTaskPublishTask", StringBuilderCache.release(sb));
            }
        }
        ((ChallengeTaskPublishTask) aLambdaS52S0100100_25.l0).getClass();
        C1025060cfl.LIZ = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS52S0100100_25) (LINE:50462720) kotlin.jvm.internal.ALambdaS52S0100100_25.$t int, block:B:2:0x0000 */
    public ALambdaS52S0100100_25(C1139710feg c1139710feg, C1139710feg<C1133640fUt> c1139710feg2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = c1139710feg;
        this.j1 = c1139710feg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(C910510Zh0 c910510Zh0, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c910510Zh0;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS52S0100100_25) (LINE:50593792) kotlin.jvm.internal.ALambdaS52S0100100_25.$t int, block:B:2:0x0000 */
    public ALambdaS52S0100100_25(Function1 function1, Function1<? super C1139710feg<C1141390fhO>, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(C1143910flS c1143910flS, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1143910flS;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(ChallengeTaskPublishTask challengeTaskPublishTask, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = challengeTaskPublishTask;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(ShareFissionFeedDyliteServiceImpl shareFissionFeedDyliteServiceImpl, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = shareFissionFeedDyliteServiceImpl;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(RewardedAdTimer rewardedAdTimer, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = rewardedAdTimer;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0100100_25(long j, BigRedPacketDialog bigRedPacketDialog, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = bigRedPacketDialog;
    }
}
