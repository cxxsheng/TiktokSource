package kotlin.jvm.internal;

import X.C021M;
import X.C08CF;
import X.C0WJ2;
import X.C1114080ezL;
import X.C1126060fIf;
import X.C1128350fMM;
import X.C1128380fMP;
import X.C112J;
import X.C112K;
import X.C1131490fRQ;
import X.C1132820fTZ;
import X.C1133640fUt;
import X.C1139680fed;
import X.C1139690fee;
import X.C1139710feg;
import X.C1143070fk6;
import X.C1147300fqv;
import X.C1355760lH9;
import X.C1GPP;
import X.C1GPR;
import X.C1GPY;
import X.C21032085r;
import X.C779860Ubl;
import X.InterfaceC1126030fIc;
import X.InterfaceC1126360fJ9;
import X.InterfaceC1126420fJF;
import X.InterfaceC1129700fOX;
import X.InterfaceC1130990fQc;
import X.InterfaceC1147080fqZ;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IPendantGrayService;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WatchVideoTrigger;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import com.ss.android.ugc.pendant.pipeline.DoneReadAwardType;
import com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAwardPipeline;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS10S1200100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1200100_25 aLambdaS10S1200100_25, Object obj) {
        ALog.i(((LottieFileManager) aLambdaS10S1200100_25.l2).LIZ, "loadLottieInner success");
        String sessionId = aLambdaS10S1200100_25.s0;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS10S1200100_25.j3;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1139690fee c1139690fee = C1139680fed.LIZ.get(sessionId);
        if (c1139690fee != null) {
            c1139690fee.LJIIJJI = jElapsedRealtime;
        }
        Function1 function1 = (Function1) aLambdaS10S1200100_25.l1;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1200100_25 aLambdaS10S1200100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg != null) {
            InterfaceC1147080fqZ interfaceC1147080fqZ = (InterfaceC1147080fqZ) aLambdaS10S1200100_25.l1;
            ShortVideoTaskServiceImpl shortVideoTaskServiceImpl = (ShortVideoTaskServiceImpl) aLambdaS10S1200100_25.l2;
            long j = aLambdaS10S1200100_25.j3;
            String str = aLambdaS10S1200100_25.s0;
            if (c1139710feg.LIZIZ() == 0) {
                if (interfaceC1147080fqZ != null) {
                    interfaceC1147080fqZ.onSuccess(c1139710feg.LIZ());
                }
                shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, "native_video_red_pack_consume", -1), false);
                Object objLIZ = c1139710feg.LIZ();
                Intrinsics.checkNotNull(objLIZ);
                shortVideoTaskServiceImpl.updateAwemeRedPacketStatus(str, ((C1147300fqv) objLIZ).LJIILL());
            } else {
                shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, "native_video_red_pack_consume", -1), false);
                if (interfaceC1147080fqZ != null) {
                    String strLIZJ = c1139710feg.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    interfaceC1147080fqZ.onFailed(strLIZJ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S1200100_25 aLambdaS10S1200100_25, Object obj) {
        String aid;
        int iIntValue;
        Integer numLIZIZ;
        C1126060fIf c1126060fIfLIZ;
        int iIntValue2;
        Integer numLIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        String str = "";
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null) {
            InterfaceC1126030fIc toastService = GoldBoosterDowngradeImpl.LIZ().getToastService();
            int iIntValue3 = 0;
            if (toastService != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                C021M c021m = (C021M) c1139710feg.LIZ();
                if (c021m != null && (numLIZ = c021m.LIZ()) != null) {
                    iIntValue2 = numLIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c1126060fIfLIZ.LIZLLL(iIntValue2, "分享成功");
            }
            Aweme aweme = (Aweme) aLambdaS10S1200100_25.l1;
            if (aweme != null && aweme.getAid() != null) {
                Keva kevaLIZ = C08CF.LIZ();
                Set<String> stringSet = kevaLIZ.getStringSet("has_coin_showed_aweme_social", new LinkedHashSet());
                if (stringSet == null) {
                    stringSet = new LinkedHashSet<>();
                }
                if (!stringSet.contains(aweme.getAid())) {
                    stringSet.add(aweme.getAid());
                    kevaLIZ.storeStringSet("has_coin_showed_aweme_social", stringSet);
                    long jLIZIZ = C1114080ezL.LIZIZ();
                    HashMap mapLIZIZ = C08CF.LIZIZ();
                    Integer num = (Integer) mapLIZIZ.get(Long.valueOf(jLIZIZ));
                    if (num != null) {
                        iIntValue3 = num.intValue();
                    }
                    mapLIZIZ.put(Long.valueOf(jLIZIZ), Integer.valueOf(iIntValue3 + 1));
                    C779860Ubl.LIZJ("SocialGoldFrequencyRepo", "awemeid=" + aweme.getAid() + ", dayCount=" + iIntValue3);
                    try {
                        String json = GsonUtil.getGson().toJson(mapLIZIZ);
                        if (json != null) {
                            kevaLIZ.storeString("has_coin_shared_times_social", json);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.rep3.soc3", "reccoishcom10", "java/lang/Throwable", ProfileManager.VERSION);
                        String message = th.getMessage();
                        if (message == null) {
                            message = "null";
                        }
                        C779860Ubl.LIZJ("SocialGoldFrequencyRepo", message);
                    }
                }
            }
            QLiveData<C1355760lH9> qLiveDataTaskLiveDate = C1GPY.LIZIZ.taskLiveDate();
            Aweme aweme2 = (Aweme) aLambdaS10S1200100_25.l1;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            C1GPR c1gpr = ((C1GPP) aLambdaS10S1200100_25.l2).LJI;
            if (c1gpr != null && (numLIZIZ = c1gpr.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = -1;
            }
            qLiveDataTaskLiveDate.postValue(new C1355760lH9(aid, iIntValue, 2));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doneSocialTask error:");
            sb.append(c1139710feg.LIZIZ());
            sb.append("--");
            sb.append(c1139710feg.LIZ());
            C779860Ubl.LIZIZ("SocialGoldRulesManager", StringBuilderCache.release(sb));
            String str2 = "网络异常，请稍后重试";
            if (!TextUtils.isEmpty(c1139710feg.LIZJ())) {
                if (UGSocialBigFontExperiment.LIZIZ()) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    String strLIZJ = c1139710feg.LIZJ();
                    if (strLIZJ != null) {
                        str2 = strLIZJ;
                    }
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, str2, null, null, 0, true, null, false, 220, null);
                } else {
                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                    String strLIZJ2 = c1139710feg.LIZJ();
                    if (strLIZJ2 != null) {
                        str2 = strLIZJ2;
                    }
                    DuxToast.showText(applicationContext2, str2);
                }
            } else if (UGSocialBigFontExperiment.LIZIZ()) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试", null, null, 0, true, null, false, 220, null);
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "网络异常，请稍后重试");
            }
        }
        String str3 = aLambdaS10S1200100_25.s0;
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ3 = c1139710feg.LIZJ();
        if (strLIZJ3 != null) {
            str = strLIZJ3;
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS10S1200100_25.j3, str3, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S1200100_25 aLambdaS10S1200100_25, Object obj) {
        C1132820fTZ c1132820fTZLIZJ;
        Activity currentActivity;
        String enterFrom;
        String activityPopupWatchVideoRegistryId;
        boolean zAreEqual;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null) {
            String pageName = aLambdaS10S1200100_25.s0;
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1200100_25.j3;
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", "success");
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/aweme/ug/lite/allowance/done/read");
            eventMapBuilderNewBuilder.appendParam("page_name", pageName);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_shopping_lite_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowanceMobHelper", "reportAllowanceTaskDownRequestSuccessEvent", "(Ljava/lang/String;JLjava/lang/String;)V", "0");
            IPendantGrayService iPendantGrayService = (IPendantGrayService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IPendantGrayService.class));
            if (iPendantGrayService != null) {
                C1133640fUt c1133640fUt = (C1133640fUt) c1139710feg.LIZ();
                if (c1133640fUt != null) {
                    zAreEqual = Intrinsics.areEqual(c1133640fUt.LJJ(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                iPendantGrayService.setPendantGray(Boolean.valueOf(zAreEqual), "done/read");
            }
            Object objLIZ = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ);
            long jLJIIL = ((C1133640fUt) objLIZ).LJIIL();
            C1131490fRQ.LJII = (int) jLJIIL;
            Lazy lazy = PolarisKevaHelper.LIZ;
            PolarisKevaHelper.LIZJ("key_loop_duration", C1131490fRQ.LJII);
            C1128350fMM.LIZ.LIZIZ(new ALambdaS52S0100100_25(c1139710feg, (C1139710feg<C1133640fUt>) jLJIIL, 10));
            InterfaceC1130990fQc interfaceC1130990fQc = (InterfaceC1130990fQc) C1128380fMP.LIZ(InterfaceC1130990fQc.class);
            if (interfaceC1130990fQc != null) {
                interfaceC1130990fQc.LJLLJ((C1133640fUt) c1139710feg.LIZ());
            }
            Iterator it = ((ArrayList) ((ShoppingAllowanceAwardPipeline) aLambdaS10S1200100_25.l2).b).iterator();
            while (it.hasNext()) {
                InterfaceC1129700fOX interfaceC1129700fOX = (InterfaceC1129700fOX) it.next();
                Object objLIZ2 = c1139710feg.LIZ();
                Intrinsics.checkNotNull(objLIZ2);
                interfaceC1129700fOX.LLLLLL(objLIZ2, DoneReadAwardType.NORMAL);
            }
            TypeIntrinsics.asMutableCollection(((ShoppingAllowanceAwardPipeline) aLambdaS10S1200100_25.l2).b).remove((InterfaceC1129700fOX) aLambdaS10S1200100_25.l1);
            C1133640fUt c1133640fUt2 = (C1133640fUt) c1139710feg.LIZ();
            if (c1133640fUt2 != null && (c1132820fTZLIZJ = c1133640fUt2.LIZJ()) != null) {
                ShoppingAllowanceAwardPipeline shoppingAllowanceAwardPipeline = (ShoppingAllowanceAwardPipeline) aLambdaS10S1200100_25.l2;
                if (!TextUtils.isEmpty(c1132820fTZLIZJ.LIZIZ())) {
                    String strLIZIZ = c1132820fTZLIZJ.LIZIZ();
                    shoppingAllowanceAwardPipeline.getClass();
                    if (!(!PopViewManager.LJFF().isEmpty()) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != 0 && (currentActivity instanceof LifecycleOwner)) {
                        C1143070fk6.LIZJ = strLIZIZ;
                        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
                        String str = "";
                        if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                            enterFrom = "";
                        }
                        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                        if (iGoldBoosterServiceLIZ != null && (activityPopupWatchVideoRegistryId = iGoldBoosterServiceLIZ.getActivityPopupWatchVideoRegistryId()) != null) {
                            str = activityPopupWatchVideoRegistryId;
                        }
                        LifecycleOwner lifecycleOwner = (LifecycleOwner) currentActivity;
                        PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{str}, new ALambdaS120S1000000_25(enterFrom, 9));
                        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, currentActivity, lifecycleOwner), WatchVideoTrigger.LIZ);
                    }
                }
            }
        } else {
            ShoppingAllowanceAwardPipeline shoppingAllowanceAwardPipeline2 = (ShoppingAllowanceAwardPipeline) aLambdaS10S1200100_25.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error code is ");
            sb.append(c1139710feg.LIZIZ());
            sb.append(".Error tips:");
            sb.append(c1139710feg.LIZJ());
            shoppingAllowanceAwardPipeline2.LJIL(new Throwable(StringBuilderCache.release(sb)), (InterfaceC1129700fOX) aLambdaS10S1200100_25.l1, System.currentTimeMillis() - aLambdaS10S1200100_25.j3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1200100_25(Aweme aweme, C1GPP c1gpp, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l2 = c1gpp;
        this.s0 = str;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS10S1200100_25) (LINE:84082697) kotlin.jvm.internal.ALambdaS10S1200100_25.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS10S1200100_25(LottieFileManager lottieFileManager, LottieFileManager lottieFileManager2, String str, long j, Function1<? super Boolean, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.l2 = lottieFileManager;
        this.s0 = lottieFileManager2;
        this.j3 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1200100_25(String str, long j, ShoppingAllowanceAwardPipeline shoppingAllowanceAwardPipeline, InterfaceC1129700fOX interfaceC1129700fOX, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j3 = j;
        this.l2 = shoppingAllowanceAwardPipeline;
        this.l1 = interfaceC1129700fOX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS10S1200100_25) (LINE:84213769) kotlin.jvm.internal.ALambdaS10S1200100_25.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS10S1200100_25(InterfaceC1147080fqZ interfaceC1147080fqZ, InterfaceC1147080fqZ<C1147300fqv> interfaceC1147080fqZ2, ShortVideoTaskServiceImpl shortVideoTaskServiceImpl, long j, String str) {
        String str2;
        super(1);
        this.$t = str;
        this.l1 = interfaceC1147080fqZ;
        this.l2 = interfaceC1147080fqZ2;
        this.j3 = shortVideoTaskServiceImpl;
        this.s0 = str2;
    }
}
