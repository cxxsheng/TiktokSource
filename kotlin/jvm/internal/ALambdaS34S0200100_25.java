package kotlin.jvm.internal;

import X.C0WJ2;
import X.C1125790fIE;
import X.C1126590fJW;
import X.C1131790fRu;
import X.C1132340fSn;
import X.C1132410fSu;
import X.C1132470fT0;
import X.C1132930fTk;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133000fTr;
import X.C1133010fTs;
import X.C1133020fTt;
import X.C1133640fUt;
import X.C1134360fW3;
import X.C1137170faa;
import X.C1137290fam;
import X.C1137350fas;
import X.C1137370fau;
import X.C1137390faw;
import X.C1138310fcQ;
import X.C1139710feg;
import X.C1141390fhO;
import X.C1146630fpq;
import X.C1146650fps;
import X.C1146670fpu;
import X.C1146680fpv;
import X.C1147000fqR;
import X.C1530330poi;
import X.C21031085q;
import X.C21032085r;
import X.C910510Zh0;
import X.C976580bPZ;
import X.InterfaceC1102320egN;
import X.InterfaceC1129700fOX;
import X.InterfaceC1131920fS7;
import X.InterfaceC1146760fq3;
import X.InterfaceC1147080fqZ;
import X.RunnableC972903kS;
import Y.ACallableS412S0100000_25;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.ExtendType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAwardPipeline;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS34S0200100_25 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS34S0200100_25) kotlin.jvm.internal.ALambdaS34S0200100_25.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS34S0200100_25, kotlin.jvm.internal.Lambda] */
    public ALambdaS34S0200100_25(long j, long j2, InterfaceC1146760fq3 interfaceC1146760fq3, Function2<? super Aweme, ? super Integer, Unit> function2) {
        long j3;
        lambda.$t = function2;
        lambda.j2 = j3;
        lambda.l0 = interfaceC1146760fq3;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0200100_25(C910510Zh0 c910510Zh0, ShareFissionFeedVM shareFissionFeedVM, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c910510Zh0;
        this.l1 = shareFissionFeedVM;
        this.j2 = j;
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

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        Throwable th = (Throwable) obj;
        ShoppingAllowanceAwardPipeline shoppingAllowanceAwardPipeline = (ShoppingAllowanceAwardPipeline) aLambdaS34S0200100_25.l1;
        Intrinsics.checkNotNull(th);
        shoppingAllowanceAwardPipeline.LJIL(th, (InterfaceC1129700fOX) aLambdaS34S0200100_25.l0, System.currentTimeMillis() - aLambdaS34S0200100_25.j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPendant, res=");
        sb.append(c1139710feg);
        ALog.i("ShareFissionFeedVM", StringBuilderCache.release(sb));
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null) {
            ShareFissionFeedVM shareFissionFeedVM = (ShareFissionFeedVM) aLambdaS34S0200100_25.l1;
            shareFissionFeedVM.p++;
            shareFissionFeedVM.f.setValue(c1139710feg.LIZ());
        }
        Function1 function1 = (Function1) aLambdaS34S0200100_25.l0;
        if (function1 != null) {
            function1.invoke(c1139710feg);
        }
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS34S0200100_25.j2, "/aweme/ug/lite/luckyapi/v1/awemelite/fission_share/pendant", strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        String strLIZJ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestInviteDone, params");
        sb.append((C910510Zh0) aLambdaS34S0200100_25.l0);
        sb.append(", res=");
        sb.append(c1139710feg);
        ALog.i("ShareFissionFeedVM", StringBuilderCache.release(sb));
        if (!c1139710feg.LIZLLL() && (strLIZJ = c1139710feg.LIZJ()) != null && strLIZJ.length() != 0) {
            ShareFissionFeedVM shareFissionFeedVM = (ShareFissionFeedVM) aLambdaS34S0200100_25.l1;
            shareFissionFeedVM.q = new RunnableC972903kS(shareFissionFeedVM, strLIZJ);
        }
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ2 = c1139710feg.LIZJ();
        if (strLIZJ2 == null) {
            strLIZJ2 = "";
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS34S0200100_25.j2, "/aweme/ug/lite/luckyapi/v1/awemelite/fission_share/share_done", strLIZJ2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        C1125790fIE c1125790fIE = (C1125790fIE) obj;
        if (c1125790fIE.LIZJ() == 0 && c1125790fIE.LIZ() != null) {
            ((Function1) aLambdaS34S0200100_25.l1).invoke(c1125790fIE.LIZ());
            Task.callInBackground(new ACallableS412S0100000_25(c1125790fIE, 27));
        } else {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            String strLIZIZ = c1125790fIE.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "网络异常，请稍后重试";
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, strLIZIZ, null, null, 0, true, null, false, 220, null);
            ((Function0) aLambdaS34S0200100_25.l0).invoke();
        }
        int iLIZJ = c1125790fIE.LIZJ();
        String strLIZIZ2 = c1125790fIE.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        C21032085r.LIZ(iLIZJ, System.currentTimeMillis() - aLambdaS34S0200100_25.j2, "/aweme/ug/incentive/luckyapi/v1/awemeug/big_luck_draw/task_done/", strLIZIZ2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        Throwable th = (Throwable) obj;
        ((C976580bPZ) aLambdaS34S0200100_25.l1).LIZ.set(false);
        Function1 function1 = (Function1) aLambdaS34S0200100_25.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorMsg = ");
        sb.append(th.getMessage());
        function1.invoke(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request error: ");
        sb2.append(th.getMessage());
        C21032085r.LIZ(-1, System.currentTimeMillis() - aLambdaS34S0200100_25.j2, "/aweme/ughun/incentive/pendant_guide/", StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        boolean z;
        List<String> crossTokens;
        PayTributeTokenData payTributeTokenData;
        List<String> crossTokens2;
        C1139710feg c1139710feg = (C1139710feg) obj;
        boolean z2 = false;
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null && (payTributeTokenData = (PayTributeTokenData) c1139710feg.LIZ()) != null && (crossTokens2 = payTributeTokenData.getCrossTokens()) != null && (!crossTokens2.isEmpty())) {
            Function1 function1 = (Function1) aLambdaS34S0200100_25.l1;
            Object objLIZ = c1139710feg.LIZ();
            Intrinsics.checkNotNull(objLIZ);
            function1.invoke(objLIZ);
        } else {
            Function1 function12 = (Function1) aLambdaS34S0200100_25.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTokens from net -- no:");
            sb.append(c1139710feg.LIZIZ());
            sb.append(" tips:");
            sb.append(c1139710feg.LIZJ());
            sb.append(" dataNull:");
            if (c1139710feg.LIZ() == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" crossTokens notEmpty:");
            PayTributeTokenData payTributeTokenData2 = (PayTributeTokenData) c1139710feg.LIZ();
            if (payTributeTokenData2 != null && (crossTokens = payTributeTokenData2.getCrossTokens()) != null && (!crossTokens.isEmpty())) {
                z2 = true;
            }
            sb.append(z2);
            function12.invoke(new Throwable(StringBuilderCache.release(sb)));
        }
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21031085q.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS34S0200100_25.j2, "/luckycat/crossover/v1/general_get_time_token/", strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg != null) {
            ShortVideoTaskServiceImpl shortVideoTaskServiceImpl = (ShortVideoTaskServiceImpl) aLambdaS34S0200100_25.l1;
            long j = aLambdaS34S0200100_25.j2;
            InterfaceC1147080fqZ interfaceC1147080fqZ = (InterfaceC1147080fqZ) aLambdaS34S0200100_25.l0;
            if (c1139710feg.LIZIZ() == 0 && c1139710feg.LIZ() != null) {
                shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.NEW_STYLE_PUBLISH.getValue(), -1), false);
                interfaceC1147080fqZ.onSuccess(c1139710feg.LIZ());
            } else {
                if (c1139710feg.LIZ() == null) {
                    shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.NEW_STYLE_PUBLISH.getValue(), -1), false);
                } else {
                    shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.NEW_STYLE_PUBLISH.getValue(), -1), false);
                }
                String strLIZJ = c1139710feg.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                interfaceC1147080fqZ.onFailed(strLIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg != null) {
            ShortVideoTaskServiceImpl shortVideoTaskServiceImpl = (ShortVideoTaskServiceImpl) aLambdaS34S0200100_25.l1;
            long j = aLambdaS34S0200100_25.j2;
            InterfaceC1147080fqZ interfaceC1147080fqZ = (InterfaceC1147080fqZ) aLambdaS34S0200100_25.l0;
            if (c1139710feg.LIZIZ() == 0 && c1139710feg.LIZ() != null) {
                shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK_PUBLISH.getValue(), -1), false);
                Object objLIZ = c1139710feg.LIZ();
                Intrinsics.checkNotNull(objLIZ);
                interfaceC1147080fqZ.onSuccess(objLIZ);
            } else if (ArraysKt___ArraysKt.contains(new int[]{0, 10007}, c1139710feg.LIZIZ()) && c1139710feg.LIZ() == null) {
                if (c1139710feg.LIZ() == null) {
                    shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestSuccessEvent(System.currentTimeMillis() - j, Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK_PUBLISH.getValue(), -1), false);
                } else {
                    shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK_PUBLISH.getValue(), -1), false);
                }
            } else {
                shortVideoTaskServiceImpl.mIGoldBoosterDialog.mobRequestFailureEvent(Integer.valueOf(c1139710feg.LIZIZ()), c1139710feg.LIZJ(), "", new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK_PUBLISH.getValue(), -1), false);
                String strLIZJ = c1139710feg.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                interfaceC1147080fqZ.onFailed(strLIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        Integer numLIZJ;
        boolean zBooleanValue;
        String strLJ;
        Long lLIZ;
        C1146680fpv c1146680fpv;
        C1146650fps c1146650fpsLIZ;
        String strLJ2;
        boolean zBooleanValue2;
        C1139710feg c1139710feg = (C1139710feg) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS34S0200100_25.j2;
        String str = FeedTaskGuideCardManager.LIZ;
        FeedTaskGuideCardManager.LJIIJJI = (C1146680fpv) c1139710feg.LIZ();
        C1146680fpv c1146680fpv2 = (C1146680fpv) c1139710feg.LIZ();
        boolean z4 = true;
        if (c1146680fpv2 != null) {
            C1146670fpu c1146670fpuLIZJ = c1146680fpv2.LIZJ();
            if (c1146670fpuLIZJ != null) {
                Keva keva = (Keva) FeedTaskGuideCardManager.LJIILLIIL.getValue();
                Boolean boolLIZIZ = c1146670fpuLIZJ.LIZIZ();
                if (boolLIZIZ != null) {
                    zBooleanValue2 = boolLIZIZ.booleanValue();
                } else {
                    zBooleanValue2 = true;
                }
                keva.storeBoolean("card_show_has_more_times", zBooleanValue2);
            }
            if (ABManager.getInstance().getBooleanValue(true, "feed_card_preload", 31744, false) && (c1146680fpv = (C1146680fpv) c1139710feg.LIZ()) != null && (c1146650fpsLIZ = c1146680fpv.LIZ()) != null && (strLJ2 = c1146650fpsLIZ.LJ()) != null) {
                C1530330poi.LIZJ(strLJ2, new JSONObject(GsonUtil.toJson(c1139710feg.LIZ())));
            }
            C1146670fpu c1146670fpuLIZJ2 = c1146680fpv2.LIZJ();
            if (c1146670fpuLIZJ2 != null) {
                lLIZ = c1146670fpuLIZJ2.LIZ();
            } else {
                lLIZ = null;
            }
            System.currentTimeMillis();
            if (lLIZ != null) {
                long jLongValue = lLIZ.longValue();
                if (lLIZ.longValue() != -1) {
                    FeedTaskGuideCardManager.LIZIZ = jLongValue;
                }
            }
        }
        if (c1139710feg.LIZLLL()) {
            ALog.i("FeedTaskGuideCardApiManager", "task card request success");
            C1146680fpv c1146680fpv3 = (C1146680fpv) c1139710feg.LIZ();
            if (c1146680fpv3 != null) {
                Function2 function2 = (Function2) aLambdaS34S0200100_25.l0;
                C1146650fps c1146650fpsLIZ2 = c1146680fpv3.LIZ();
                if (c1146650fpsLIZ2 != null && (strLJ = c1146650fpsLIZ2.LJ()) != null && StringUtilKt.isNotNullOrEmpty(strLJ)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String str2 = "";
                if (z2) {
                    FeedTaskGuideCardManager.LIZ = c1146680fpv3.LIZIZ();
                    Aweme aweme = new Aweme();
                    aweme.setAwemeType(10779);
                    FeedEventCardInfo feedEventCardInfo = new FeedEventCardInfo();
                    C1146650fps c1146650fpsLIZ3 = c1146680fpv3.LIZ();
                    if (c1146650fpsLIZ3 != null) {
                        feedEventCardInfo.schema = c1146650fpsLIZ3.LJ();
                        feedEventCardInfo.feData = c1146650fpsLIZ3.LIZIZ();
                        JSONObject jSONObject = new JSONObject();
                        Boolean boolLJFF = c1146650fpsLIZ3.LJFF();
                        if (boolLJFF != null) {
                            zBooleanValue = boolLJFF.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        jSONObject.put("show_inspire", zBooleanValue);
                        feedEventCardInfo.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    FeedEventCardClientData feedEventCardClientData = new FeedEventCardClientData();
                    feedEventCardInfo.clientData = feedEventCardClientData;
                    int iIntValue = 4;
                    feedEventCardClientData.setContainerType(4);
                    aweme.feedEventCardInfo = feedEventCardInfo;
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    aweme.setAid(strValueOf);
                    FeedTaskGuideCardManager.LJIIJ = aweme;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("feedEventCardInfo : ");
                    sb.append(aweme.feedEventCardInfo);
                    sb.append(", aid : ");
                    sb.append(strValueOf);
                    ALog.i("FeedTaskGuideCardApiManager", StringBuilderCache.release(sb));
                    C1146670fpu c1146670fpuLIZJ3 = c1146680fpv3.LIZJ();
                    if (c1146670fpuLIZJ3 != null && (numLIZJ = c1146670fpuLIZJ3.LIZJ()) != null) {
                        iIntValue = numLIZJ.intValue();
                    }
                    function2.invoke(aweme, Integer.valueOf(iIntValue));
                    FeedTaskGuideCardManager.LJII = false;
                    FeedTaskGuideCardManager.LJIILIIL = false;
                    FeedTaskGuideCardManager.LJIILJJIL = 0;
                    FeedTaskGuideCardManager.LJIILL = false;
                    String str3 = FeedTaskGuideCardManager.LIZ;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    int i = FeedTaskGuideCardManager.LJI;
                    if (i <= 0) {
                        z4 = false;
                    }
                    C1146630fpq.LIZ.onFeedTaskCardRequestEvent(str2, true, jCurrentTimeMillis, z4, i, c1139710feg.LIZIZ(), null);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("schema为空，data = ");
                    sb2.append(c1146680fpv3);
                    String strRelease = StringBuilderCache.release(sb2);
                    C1146630fpq c1146630fpq = C1146630fpq.LIZ;
                    String str4 = FeedTaskGuideCardManager.LIZ;
                    if (str4 == null) {
                        str4 = "";
                    }
                    int i2 = FeedTaskGuideCardManager.LJI;
                    if (i2 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1146630fpq.onFeedTaskCardRequestEvent(str4, true, jCurrentTimeMillis, z3, i2, c1139710feg.LIZIZ(), strRelease);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("本次不推卡片, data = ");
                    sb3.append(c1146680fpv3);
                    ALog.i("FeedTaskGuideCardApiManager", StringBuilderCache.release(sb3));
                }
                FeedTaskGuideCardManager.LJI = 0;
            }
        } else {
            String strLIZJ = c1139710feg.LIZJ();
            C1146630fpq c1146630fpq2 = C1146630fpq.LIZ;
            int i3 = FeedTaskGuideCardManager.LJI;
            if (i3 > 0) {
                z = true;
            } else {
                z = false;
            }
            c1146630fpq2.onFeedTaskCardRequestEvent("", false, jCurrentTimeMillis, z, i3, c1139710feg.LIZIZ(), strLIZJ);
            FeedTaskGuideCardManager.LJI++;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        InterfaceC1131920fS7 interfaceC1131920fS7 = (InterfaceC1131920fS7) GoldPendantService.INSTANCE.query(InterfaceC1131920fS7.class);
        if (interfaceC1131920fS7 != null) {
            interfaceC1131920fS7.LJJJJLI();
        }
        float f = aLambdaS34S0200100_25.j2;
        C1131790fRu c1131790fRu = (C1131790fRu) aLambdaS34S0200100_25.l1;
        c1131790fRu.LIZJ = c1131790fRu.LIZJ + (f * c1131790fRu.LJFF);
        int i = ((Ref.IntRef) aLambdaS34S0200100_25.l0).element;
        if (i == 1) {
            c1131790fRu.LIZLLL = (float) (10 * Math.sqrt((r8 / c1131790fRu.LJ) * 100));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("progress: ");
            sb.append(((C1131790fRu) aLambdaS34S0200100_25.l1).LIZLLL);
            Log.d("CountTimePresenter11", StringBuilderCache.release(sb));
        } else if (i == 2) {
            float f2 = 100;
            c1131790fRu.LIZLLL = (float) Math.sqrt(10000 - Math.pow(((r8 / c1131790fRu.LJ) * f2) - f2, 2.0d));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("progress: ");
            sb2.append(((C1131790fRu) aLambdaS34S0200100_25.l1).LIZLLL);
            Log.d("CountTimePresenter22", StringBuilderCache.release(sb2));
        }
        C1131790fRu c1131790fRu2 = (C1131790fRu) aLambdaS34S0200100_25.l1;
        if (c1131790fRu2.LIZJ >= c1131790fRu2.LJ) {
            c1131790fRu2.LIZJ = 0.0f;
            c1131790fRu2.LIZLLL = 0.0f;
            Iterator it = ((ArrayList) c1131790fRu2.LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1102320egN) it.next()).onProgressUpdate(1.0f);
            }
            Disposable disposable = ((C1131790fRu) aLambdaS34S0200100_25.l1).LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            C1131790fRu c1131790fRu3 = (C1131790fRu) aLambdaS34S0200100_25.l1;
            c1131790fRu3.LIZIZ = null;
            Iterator it2 = ((ArrayList) c1131790fRu3.LIZ).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1102320egN) it2.next()).uT();
            }
        } else {
            Iterator it3 = ((ArrayList) c1131790fRu2.LIZ).iterator();
            while (it3.hasNext()) {
                InterfaceC1102320egN interfaceC1102320egN = (InterfaceC1102320egN) it3.next();
                C1131790fRu c1131790fRu4 = (C1131790fRu) aLambdaS34S0200100_25.l1;
                float f3 = c1131790fRu4.LIZLLL;
                if (f3 == 0.0f) {
                    interfaceC1102320egN.onProgressUpdate(c1131790fRu4.LIZJ / c1131790fRu4.LJ);
                } else {
                    interfaceC1102320egN.onProgressUpdate(RangesKt___RangesKt.coerceAtMost(f3, 100.0f) / 100.0f);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS34S0200100_25 aLambdaS34S0200100_25, Object obj) {
        String strLJIILJJIL;
        int iLJ;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        int iLJIIJJI;
        Object obj2;
        Integer numValueOf4;
        C1138310fcQ c1138310fcQLJI;
        Integer numLJI;
        C1132340fSn c1132340fSnLIZIZ;
        String strLJI;
        C1132340fSn c1132340fSnLIZIZ2;
        C1132340fSn c1132340fSnLIZIZ3;
        C1132340fSn c1132340fSnLIZIZ4;
        C1132340fSn c1132340fSnLIZIZ5;
        C1132990fTq c1132990fTqLJIILIIL;
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        C1132930fTk c1132930fTkLJIIIIZZ;
        String strLJII;
        C1133640fUt c1133640fUt;
        C1132990fTq c1132990fTqLJIILIIL2;
        C1133000fTr c1133000fTrLJ2;
        C1133020fTt c1133020fTtLJFF2;
        C1138310fcQ c1138310fcQLJI2;
        Integer numLJI2;
        String strLIZIZ;
        C1132990fTq c1132990fTqLJIILIIL3;
        C1132990fTq c1132990fTqLJIILIIL4;
        C1132990fTq c1132990fTqLJIILIIL5;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1132990fTq c1132990fTqLJIILIIL6;
        C1132990fTq c1132990fTqLJIILIIL7;
        C1133000fTr c1133000fTrLJ3;
        C1138310fcQ c1138310fcQLJI3;
        ICoinAwardExitService coinAwardExitService;
        C1139710feg c1139710feg = (C1139710feg) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request data success isSuccess:");
        sb.append(c1139710feg.LIZLLL());
        sb.append(", data:");
        sb.append(c1139710feg.LIZ());
        C1137170faa.LIZ(4, "PendantDataSourceForDylite", StringBuilderCache.release(sb));
        if (c1139710feg.LIZLLL() && c1139710feg.LIZ() != null) {
            C1133640fUt c1133640fUt2 = (C1133640fUt) c1139710feg.LIZ();
            if (c1133640fUt2 != null && (c1138310fcQLJI3 = c1133640fUt2.LJI()) != null && (coinAwardExitService = GoldBoosterDowngradeImpl.LIZ().getCoinAwardExitService()) != null) {
                coinAwardExitService.LIZLLL(c1138310fcQLJI3, ICoinAwardExitService.UpdateStrategy.ALL);
            }
            C1133640fUt c1133640fUt3 = (C1133640fUt) c1139710feg.LIZ();
            if (c1133640fUt3 != null) {
                strLJIILJJIL = c1133640fUt3.LJIILJJIL();
            } else {
                strLJIILJJIL = null;
            }
            if (Intrinsics.areEqual(strLJIILJJIL, "update_newbie")) {
                C1133640fUt c1133640fUt4 = (C1133640fUt) c1139710feg.LIZ();
                if (c1133640fUt4 != null) {
                    c1133640fUt4.LJJIII();
                }
                C1133640fUt c1133640fUt5 = (C1133640fUt) c1139710feg.LIZ();
                if (c1133640fUt5 != null && (c1132990fTqLJIILIIL7 = c1133640fUt5.LJIILIIL()) != null && (c1133000fTrLJ3 = c1132990fTqLJIILIIL7.LJ()) != null) {
                    c1133000fTrLJ3.LJII();
                }
                C1133640fUt c1133640fUt6 = (C1133640fUt) c1139710feg.LIZ();
                if (c1133640fUt6 != null && (c1132990fTqLJIILIIL6 = c1133640fUt6.LJIILIIL()) != null) {
                    c1132990fTqLJIILIIL6.LJIILJJIL("update_newbie");
                }
            }
            C1133640fUt c1133640fUt7 = (C1133640fUt) c1139710feg.LIZ();
            boolean z = false;
            if (c1133640fUt7 != null && (c1138310fcQLJI2 = c1133640fUt7.LJI()) != null && (numLJI2 = c1138310fcQLJI2.LJI()) != null && numLJI2.intValue() == 1) {
                C1133640fUt c1133640fUt8 = (C1133640fUt) c1139710feg.LIZ();
                if (c1133640fUt8 != null && (c1132990fTqLJIILIIL5 = c1133640fUt8.LJIILIIL()) != null && (c1132970fToLJFF = c1132990fTqLJIILIIL5.LJFF()) != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null) {
                    strLIZIZ = c1133010fTsLJI.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, ExtendType.PERMANENT.getType())) {
                    C1133640fUt c1133640fUt9 = (C1133640fUt) c1139710feg.LIZ();
                    if (c1133640fUt9 != null && (c1132990fTqLJIILIIL4 = c1133640fUt9.LJIILIIL()) != null) {
                        c1132990fTqLJIILIIL4.LJIIL(null);
                    }
                    C1133640fUt c1133640fUt10 = (C1133640fUt) c1139710feg.LIZ();
                    if (c1133640fUt10 != null && (c1132990fTqLJIILIIL3 = c1133640fUt10.LJIILIIL()) != null) {
                        c1132990fTqLJIILIIL3.LJIIJJI();
                    }
                }
            }
            C1133640fUt c1133640fUt11 = (C1133640fUt) c1139710feg.LIZ();
            if (c1133640fUt11 != null && (c1132990fTqLJIILIIL = c1133640fUt11.LJIILIIL()) != null && (c1133000fTrLJ = c1132990fTqLJIILIIL.LJ()) != null && (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) != null && (c1132930fTkLJIIIIZZ = c1133020fTtLJFF.LJIIIIZZ()) != null && (strLJII = c1132930fTkLJIIIIZZ.LJII()) != null && ((StringsKt__StringsKt.contains$default((CharSequence) strLJII, (CharSequence) "{", false, 2, (Object) null) || Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) strLJII).toString(), "+0")) && (c1133640fUt = (C1133640fUt) c1139710feg.LIZ()) != null && (c1132990fTqLJIILIIL2 = c1133640fUt.LJIILIIL()) != null && (c1133000fTrLJ2 = c1132990fTqLJIILIIL2.LJ()) != null && (c1133020fTtLJFF2 = c1133000fTrLJ2.LJFF()) != null)) {
                c1133020fTtLJFF2.LJIIJ();
            }
            PendantDataSourceForDylite pendantDataSourceForDylite = (PendantDataSourceForDylite) aLambdaS34S0200100_25.l1;
            C1133640fUt c1133640fUt12 = (C1133640fUt) c1139710feg.LIZ();
            pendantDataSourceForDylite.getClass();
            C1132410fSu.LIZ = false;
            C1132410fSu.LIZIZ = false;
            C1132410fSu.LIZJ = false;
            C1132410fSu.LIZLLL = false;
            C1132410fSu.LJ = false;
            C1132410fSu.LJFF = false;
            HashMap map = new HashMap();
            if (c1133640fUt12 != null && (c1132340fSnLIZIZ5 = c1133640fUt12.LIZIZ()) != null) {
                iLJ = c1132340fSnLIZIZ5.LJ();
            } else {
                iLJ = 1;
            }
            map.put("boost_ratio", String.valueOf(Math.max(1, iLJ)));
            if (c1133640fUt12 != null) {
                numValueOf = Integer.valueOf(c1133640fUt12.LJIIZILJ());
            } else {
                numValueOf = null;
            }
            map.put("gold_amount", String.valueOf(numValueOf));
            String str = "0";
            map.put("redpacket_type", "0");
            map.put("type", UGCMonitor.TYPE_VIDEO);
            if (c1133640fUt12 != null) {
                C1132340fSn c1132340fSnLIZIZ6 = c1133640fUt12.LIZIZ();
                if (c1132340fSnLIZIZ6 != null && !TextUtils.isEmpty(c1132340fSnLIZIZ6.LIZ())) {
                    map.put("activity_label", c1132340fSnLIZIZ6.LIZ());
                }
                numValueOf2 = Integer.valueOf(c1133640fUt12.LJ());
            } else {
                numValueOf2 = null;
            }
            map.put("cash_amount", String.valueOf(numValueOf2));
            if (c1133640fUt12 != null && (c1132340fSnLIZIZ4 = c1133640fUt12.LIZIZ()) != null) {
                numValueOf3 = Integer.valueOf(c1132340fSnLIZIZ4.LIZLLL());
            } else {
                numValueOf3 = null;
            }
            map.put("bubble_round", String.valueOf(numValueOf3));
            if (c1133640fUt12 != null && (c1132340fSnLIZIZ3 = c1133640fUt12.LIZIZ()) != null) {
                iLJIIJJI = c1132340fSnLIZIZ3.LJIIJJI();
            } else {
                iLJIIJJI = -1;
            }
            if (iLJIIJJI <= 0) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_success", obj2);
            if (c1133640fUt12 != null && (c1132340fSnLIZIZ2 = c1133640fUt12.LIZIZ()) != null) {
                numValueOf4 = Integer.valueOf(c1132340fSnLIZIZ2.LJIIJJI());
            } else {
                numValueOf4 = null;
            }
            map.put("send_money_amount", String.valueOf(numValueOf4));
            if (c1133640fUt12 != null && (c1132340fSnLIZIZ = c1133640fUt12.LIZIZ()) != null && (strLJI = c1132340fSnLIZIZ.LJI()) != null && strLJI.length() != 0) {
                str = ProfileManager.VERSION;
            }
            map.put("with_bubble", str);
            map.put("widget_style", String.valueOf(C1132470fT0.LIZ));
            TrackerAttributionWrapper.LIZJ("read_progress_bar_done", "com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite", "com.ss.android.ugc.luckybird.pendant.core.data.source.PendantDataSourceForDylite", "sendEvent", "(Lcom/ss/android/ugc/aweme/model/VideoAwardResponse;Z)V", "0", map);
            Function1 function1 = (Function1) aLambdaS34S0200100_25.l0;
            C1137390faw c1137390faw = new C1137390faw(null, "1478");
            C1137370fau c1137370fau = new C1137370fau(C1134360fW3.LIZJ, null);
            Object objLIZ = ((PendantDataSourceForDylite) aLambdaS34S0200100_25.l1).LIZ.LIZ(c1139710feg.LIZ());
            C1133640fUt c1133640fUt13 = (C1133640fUt) c1139710feg.LIZ();
            if (c1133640fUt13 != null && (c1138310fcQLJI = c1133640fUt13.LJI()) != null && (numLJI = c1138310fcQLJI.LJI()) != null && numLJI.intValue() == 1) {
                z = true;
            }
            function1.invoke(new C1137290fam(c1137390faw, c1137370fau, new C1137350fas("NORMAL_PLAY", objLIZ, Boolean.valueOf(z), "done_read", 32)));
        } else {
            C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
            C1134360fW3.LIZJ();
        }
        int iLIZIZ = c1139710feg.LIZIZ();
        String strLIZJ = c1139710feg.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C21032085r.LIZ(iLIZIZ, System.currentTimeMillis() - aLambdaS34S0200100_25.j2, "/luckycat/aweme/v1/task/done/read", strLIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS34S0200100_25) (LINE:67239943) kotlin.jvm.internal.ALambdaS34S0200100_25.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS34S0200100_25(ShortVideoTaskServiceImpl shortVideoTaskServiceImpl, ShortVideoTaskServiceImpl shortVideoTaskServiceImpl2, long j, InterfaceC1147080fqZ<C1147000fqR> interfaceC1147080fqZ) {
        Object obj;
        super(1);
        this.$t = interfaceC1147080fqZ;
        this.l1 = shortVideoTaskServiceImpl;
        this.j2 = shortVideoTaskServiceImpl2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0200100_25) (LINE:67305472) kotlin.jvm.internal.ALambdaS34S0200100_25.$t int, block:B:2:0x0000 */
    public ALambdaS34S0200100_25(Function1 function1, Function1<? super PayTributeTokenData, Unit> function12, Function1<? super Throwable, Unit> function13, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.l0 = function12;
        this.j2 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0200100_25(ShoppingAllowanceAwardPipeline shoppingAllowanceAwardPipeline, InterfaceC1129700fOX interfaceC1129700fOX, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = shoppingAllowanceAwardPipeline;
        this.l0 = interfaceC1129700fOX;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0200100_25) (LINE:67436544) kotlin.jvm.internal.ALambdaS34S0200100_25.$t int, block:B:2:0x0000 */
    public ALambdaS34S0200100_25(Function1 function1, Function1<? super C1126590fJW, Unit> function12, Function0<Unit> function0, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.l0 = function12;
        this.j2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0200100_25) (LINE:67502080) kotlin.jvm.internal.ALambdaS34S0200100_25.$t int, block:B:2:0x0000 */
    public ALambdaS34S0200100_25(ShareFissionFeedVM shareFissionFeedVM, ShareFissionFeedVM shareFissionFeedVM2, Function1<? super C1139710feg<C1141390fhO>, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = shareFissionFeedVM;
        this.l0 = shareFissionFeedVM2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0200100_25) (LINE:67567616) kotlin.jvm.internal.ALambdaS34S0200100_25.$t int, block:B:2:0x0000 */
    public ALambdaS34S0200100_25(PendantDataSourceForDylite pendantDataSourceForDylite, PendantDataSourceForDylite pendantDataSourceForDylite2, Function1<? super C1137290fam, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = pendantDataSourceForDylite;
        this.l0 = pendantDataSourceForDylite2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0200100_25) (LINE:67633152) kotlin.jvm.internal.ALambdaS34S0200100_25.$t int, block:B:2:0x0000 */
    public ALambdaS34S0200100_25(C976580bPZ c976580bPZ, C976580bPZ c976580bPZ2, Function1<? super String, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = c976580bPZ;
        this.l0 = c976580bPZ2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0200100_25(long j, C1131790fRu c1131790fRu, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c1131790fRu;
        this.l0 = intRef;
    }
}
