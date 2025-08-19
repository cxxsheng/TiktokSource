package kotlin.jvm.internal;

import X.C01H3;
import X.C01LB;
import X.C0MRZ;
import X.C0WXH;
import X.C1075280dyl;
import X.C1147780frh;
import X.C146D;
import X.C1550160qKh;
import X.C1560670qbe;
import X.C1835810xlQ;
import X.C18ED;
import X.C18NE;
import X.C18NI;
import X.C18NV;
import X.C18S7;
import X.C18S8;
import X.C18S9;
import X.C18TR;
import X.C18U6;
import X.C18U7;
import X.C18UY;
import X.C18W1;
import X.C18WP;
import X.C18WR;
import X.C18WZ;
import X.C18XQ;
import X.C18YD;
import X.C19RT;
import X.C1BB5;
import X.C21333018Tt;
import X.C21342218Xh;
import X.C21353618ah;
import X.C21365218cZ;
import X.C21368718d8;
import X.C21370418dP;
import X.C21426418mR;
import X.C21443518pC;
import X.C215143191m;
import X.C215145191o;
import X.C215146191p;
import X.C21588719Uc;
import X.C21589719Um;
import X.C2185431AYg;
import X.C2185441AYh;
import X.C2186281Aad;
import X.C2268221DjV;
import X.C559630LqQ;
import X.C937270aOA;
import X.C953440aoF;
import X.C997103oM;
import X.InterfaceC374620Efh;
import Y.ARunnableS166S0000000_44;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.android.atm.impl.model.AtmTrackConfigHandler;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.fluent2.cache.ChangeEvent;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionService;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.service.AdHybridInteractionServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.monitor.SplashAdBootMonitorTask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdCachePickState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ui_for_d.downlaod.DefaultRes;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.model.SplashAdPeriod;
import com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor;
import com.ss.android.ad.splash.monitor.OriginSplashBootMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.bottomsheet.IFeedConvertFeedbackSheetFactory;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertFeedbackSheetComponentFactory;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentsRegister;
import com.ss.android.ugc.aweme.compliance.business.recommend.RecommendSwitchManager;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.utils.SocialTimeStatisticsUtil;
import com.ss.android.ugc.aweme.feed.experiment.ChapterPanelPresentOptExperiment;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformParent;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUploadManager;
import com.ss.android.ugc.aweme.hubble.feed.ab.EnableCardRecommendReason;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploaderSpeedProbe;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadAuthKeyConfigV2;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIMRefactorOpt;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.shortvideo.model.BehaviorType;
import com.ss.android.ugc.aweme.shortvideo.model.PublishBehaviorModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.bduploader.BDNetworkSpeedTest;
import com.ss.bduploader.BDNetworkSpeedTestListener;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AFLambdaS403S0000000_44 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(185);
    public final int $t;

    public static AFLambdaS403S0000000_44 get$arr$(int i) {
        AFLambdaS403S0000000_44 aFLambdaS403S0000000_44 = (AFLambdaS403S0000000_44) arr$.get(i);
        if (aFLambdaS403S0000000_44 != null) {
            return aFLambdaS403S0000000_44;
        }
        arr$.compareAndSet(i, null, new AFLambdaS403S0000000_44(i));
        return (AFLambdaS403S0000000_44) arr$.get(i);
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
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            default:
                return null;
        }
    }

    public static void lambda$semisugar$invoke$lambda$1$0$0() {
        try {
            C18XQ c18xqLJI = C18XQ.LJI();
            List<C18YD> list = C18W1.LIZIZ().LIZ;
            c18xqLJI.getClass();
            C18XQ.LJIIIIZZ(list);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.n.SplashDyLiteRealtimeRequest$onResponseSuccess$1", "invoke$lambda$1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS403S0000000_44(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return new C215143191m((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return new InterfaceC374620Efh() { // from class: X.191q
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return C21370418dP.LIZ((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return C21370418dP.LIZ((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return C21370418dP.LIZ((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return C21370418dP.LIZ((JSONObject) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.base.component.async.IAdFeedComponentLifecycle");
        return (InterfaceC374620Efh) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        return String.valueOf(obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Intrinsics.checkNotNullParameter((C18YD) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIJJLI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIJJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIIZILJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLJLI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIII(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Intrinsics.checkNotNullParameter((C18YD) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJLJLI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIJIIJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJZZI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIFFI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIIJJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return new C215145191o(bool.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        return new C215146191p(bool.booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        RecommendSwitchManager.LIZLLL.getClass();
        C18NV.LIZIZ("post success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        SocialTimeStatisticsUtil.LIZ.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C1075280dyl it = (C1075280dyl) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        String cid = ((TextExtraStruct) obj).getCid();
        if (cid == null) {
            return "";
        }
        return cid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        getOnPanelHeightChangeListener.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        MensaFunctionType it = (MensaFunctionType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        MensaFunctionType it = (MensaFunctionType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C953440aoF it = (C953440aoF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        getOnPanelHeightChangeListener.LIZ(PanelType.VISUAL_SPEECH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        getOnPanelHeightChangeListener.LIZ(PanelType.FOLLOW_SHOOT_ANCHOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onActivityCreated();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onEnterRoomPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onExitRoom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        ILiveRoomController performSubControllers = (ILiveRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onWidgetLoadFinished();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("openAlbumActivityReal");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("openAlbumActivityReal");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        getOnPanelHeightChangeListener.LIZ(PanelType.VIDEO_ANAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C937270aOA.LIZIZ("GeckoCDNCacheInterceptor", "refresh gecko cache fail", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        AdALogHelper.LJIIIIZZ("CommerceCouponFetcher", "requestCoupon onError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        AdALogHelper.LJIIIIZZ("CommerceCouponFetcher", "requestCoupon onError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        AdALogHelper.LJIIIIZZ("CommerceCouponFetcher", "shopFeedAnchor requestCoupon onError");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIJLIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIILLIIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdCardServiceImpl.LIZ().getV1CardComponent(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJII(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJLI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIJIIJIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LIZLLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIILJJIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIIZI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIJIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIIJZLJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIILL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJFF(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJIZL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJILLIZJL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIIIIZZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIILIIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJII(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LIZIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJLZIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJJIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJLL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJLIIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIIJLLLLLLLZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIIIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJIIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJIL(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LIZJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLIIJ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJJJZI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return AdFeedComponentsRegister.LIZ.LJJLI(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCoupon onError:");
        sb.append(((Throwable) obj).getMessage());
        AdALogHelper.LJIIIIZZ("requestRewardCoupon", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        if ((throwable instanceof ApiServerException) && (apiException = (ApiException) throwable) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        musicMixedCollectionsResponse.status_code = errorCode;
        return musicMixedCollectionsResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnShowHeightChangeListener.LJIILLIIL = true;
            getOnShowHeightChangeListener.LJIIIIZZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnPanelHeightChangeListener.LIZ(PanelType.CHAPTER);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnPanelHeightChangeListener.LIZ(PanelType.CHAPTER);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnShowHeightChangeListener.LJIILLIIL = true;
            getOnShowHeightChangeListener.LJIIIIZZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnPanelHeightChangeListener.LIZ(PanelType.CHAPTER);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnShowHeightChangeListener.LJIILLIIL = true;
            getOnShowHeightChangeListener.LJIIIIZZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        MensaTransformParent t2 = (MensaTransformParent) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        return Integer.valueOf(-t2.LIZJ().getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnShowHeightChangeListener.LJIILLIIL = true;
            getOnShowHeightChangeListener.LJIIIIZZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnPanelHeightChangeListener.LIZ(PanelType.CHAPTER);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LIZ(PhotoScaleScene.VIDEO_ANAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21589719Um getOnPanelTransYStartListener = (C21589719Um) obj;
        Intrinsics.checkNotNullParameter(getOnPanelTransYStartListener, "$this$getOnPanelTransYStartListener");
        PanelType panelType = PanelType.VISUAL_SPEECH;
        getOnPanelTransYStartListener.getClass();
        Intrinsics.checkNotNullParameter(panelType, "<set-?>");
        getOnPanelTransYStartListener.LIZLLL = panelType;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJFF = false;
        getOnShowHeightChangeListener.LJIIJ = true;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LIZ(PhotoScaleScene.FOLLOW_SHOOT_ANCHOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LIZ(PhotoScaleScene.FOLLOW_SHOOT_ANCHOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start chat error:");
            sb.append(c1835810xlQ);
            C0MRZ.LIZJ("TransferUnReceivePanel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LIZ(PhotoScaleScene.HAMLET_ANCHOR);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C1BB5 reason = (C1BB5) obj;
        Intrinsics.checkNotNullParameter(reason, "$this$reason");
        Lazy lazy = EnableCardRecommendReason.LIZ;
        reason.LIZJ = ((Boolean) EnableCardRecommendReason.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        long j = 1000;
        return new SplashAdPeriod(jSONObject.optLong("start_time") * j, jSONObject.optLong("end_time") * j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        int errorCode;
        ApiException apiException;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        if ((throwable instanceof ApiServerException) && (apiException = (ApiException) throwable) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        musicMixedCollectionsResponse.status_code = errorCode;
        return musicMixedCollectionsResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LIZ(PhotoScaleScene.VIDEO_ANAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIILJJIL = PhotoScaleScene.GAMECP_GAME_DETAIL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        return new C21333018Tt(String.valueOf(jSONObject.optLong("cid")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        if (Intrinsics.areEqual(((C01H3) obj).LIZ(), "success")) {
            AccountLog.LIZJ("QrCodeSubmitHelper", "postQrCodeImage success");
        } else {
            AccountLog.LIZJ("QrCodeSubmitHelper", "postQrCodeImage failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postQrCodeImage error: ");
        sb.append(((Throwable) obj).getMessage());
        AccountLog.LIZJ("QrCodeSubmitHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnShowHeightChangeListener.LJIILLIIL = true;
            getOnShowHeightChangeListener.LJIIIIZZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            getOnPanelHeightChangeListener.LIZ(PanelType.CHAPTER);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIIIZ = true;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIIIZ = true;
        getOnShowHeightChangeListener.LIZ(PhotoScaleScene.MARK_ANCHOR);
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIIIZ = true;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJIIIZ = true;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        IFeedConvertFeedbackSheetFactory iFeedConvertFeedbackSheetFactoryLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedConvertFeedbackSheetFactory.class, false);
        if (serviceFromMap != null) {
            iFeedConvertFeedbackSheetFactoryLIZIZ = (IFeedConvertFeedbackSheetFactory) serviceFromMap;
        } else {
            iFeedConvertFeedbackSheetFactoryLIZIZ = FeedConvertFeedbackSheetComponentFactory.LIZIZ();
        }
        return iFeedConvertFeedbackSheetFactoryLIZIZ.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Pair pair = (Pair) obj;
        if (pair == null) {
            return null;
        }
        ChangeEvent changeEvent = (ChangeEvent) pair.getSecond();
        if (changeEvent == null) {
            return changeEvent;
        }
        pair.getFirst();
        return changeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().getAnchorLightWebPageComponent(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().getAdLightWebPageComponent(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SplashAdLogger.COMMON.d("SplashAdInterceptorManager", "enterBackground");
            SplashAdInterceptorManager.LIZIZ = false;
            Disposable disposable = SplashAdInterceptorManager.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().getPopUpWebPageComponent(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        return new C21333018Tt(String.valueOf(jSONObject.optLong("cid")));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            C21426418mR.LJ(new AtpConfigResponse(null, -98, message), false, Boolean.FALSE, null, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C18NV c18nv = RecommendSwitchManager.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post failed ");
        sb.append(((Throwable) obj).getMessage());
        String strRelease = StringBuilderCache.release(sb);
        c18nv.getClass();
        C18NV.LIZIZ(strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C18NV c18nv = RecommendSwitchManager.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post failed ");
        sb.append(((Throwable) obj).getMessage());
        String strRelease = StringBuilderCache.release(sb);
        c18nv.getClass();
        C18NV.LIZIZ(strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        Aweme awemeLIZIZ;
        String aid;
        Reference it = (Reference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MensaContext mensaContext = (MensaContext) it.get();
        if (mensaContext != null && (awemeLIZIZ = C19RT.LIZIZ(mensaContext)) != null && (aid = awemeLIZIZ.getAid()) != null && aid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        VideoScalingParams getOnShowHeightChangeListener = (VideoScalingParams) obj;
        Intrinsics.checkNotNullParameter(getOnShowHeightChangeListener, "$this$getOnShowHeightChangeListener");
        if (getOnShowHeightChangeListener.getShowHeight() > getOnShowHeightChangeListener.LIZIZ) {
            getOnShowHeightChangeListener.LJIIL = true;
            getOnShowHeightChangeListener.LJIILIIL = true;
        } else {
            getOnShowHeightChangeListener.LJIIL = false;
            getOnShowHeightChangeListener.LJIILIIL = false;
        }
        getOnShowHeightChangeListener.LJI = true;
        getOnShowHeightChangeListener.LJFF = false;
        getOnShowHeightChangeListener.LJIIIIZZ = false;
        getOnShowHeightChangeListener.LJIIJJI = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        C21588719Uc getOnPanelHeightChangeListener = (C21588719Uc) obj;
        Intrinsics.checkNotNullParameter(getOnPanelHeightChangeListener, "$this$getOnPanelHeightChangeListener");
        if (getOnPanelHeightChangeListener.LIZ > getOnPanelHeightChangeListener.LIZIZ) {
            getOnPanelHeightChangeListener.LJI = true;
            getOnPanelHeightChangeListener.LJII = true;
        } else {
            getOnPanelHeightChangeListener.LJI = false;
            getOnPanelHeightChangeListener.LJII = false;
        }
        getOnPanelHeightChangeListener.LJFF = false;
        getOnPanelHeightChangeListener.LIZ(PanelType.DETAIL_PAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        PublishBehaviorModel behavior = (PublishBehaviorModel) obj;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if (Intrinsics.areEqual(behavior.getStage(), "SN") && behavior.getType() == BehaviorType.START) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        PublishBehaviorModel behavior = (PublishBehaviorModel) obj;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if (Intrinsics.areEqual(behavior.getStage(), "SN") && behavior.getType() == BehaviorType.START) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        PublishBehaviorModel behavior = (PublishBehaviorModel) obj;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if (Intrinsics.areEqual(behavior.getStage(), "AK") && behavior.getType() == BehaviorType.SUCCESS) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        PublishBehaviorModel behavior = (PublishBehaviorModel) obj;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if (Intrinsics.areEqual(behavior.getStage(), "UP") && behavior.getType() == BehaviorType.SUCCESS) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.FALSE) && !STFinishNoticeHelper.c) {
            if (InnerPushIMRefactorOpt.INSTANCE.enable()) {
                STFinishNoticeHelper.a.getClass();
                STFinishNoticeHelper.LJIILIIL();
            } else {
                STFinishNoticeHelper.a.getClass();
                STFinishNoticeHelper.LJIIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "trailer_prop");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("shoot_way", "live_end");
        creativeMobEvent.appendParam("guide", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        IAdHybridInteractionService iAdHybridInteractionServiceLIZIZ;
        C146D it = (C146D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdHybridInteractionService.LIZ.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHybridInteractionService.class, false);
        if (serviceFromMap != null) {
            iAdHybridInteractionServiceLIZIZ = (IAdHybridInteractionService) serviceFromMap;
        } else {
            iAdHybridInteractionServiceLIZIZ = AdHybridInteractionServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iAdHybridInteractionServiceLIZIZ, "getService(...)");
        return iAdHybridInteractionServiceLIZIZ.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C18U7 c18u7 = NormalSplashAdBootMonitor.LIZ;
        c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_init_duration");
        c18u7.LIZ(SystemClock.uptimeMillis(), "splash_pre_pick_duration");
        C18U7 c18u72 = OriginSplashBootMonitor.LIZ;
        c18u72.LIZJ(SystemClock.uptimeMillis(), "splash_init_duration");
        c18u72.LIZ(SystemClock.uptimeMillis(), "splash_pre_pick_duration");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            C21426418mR.LJ(new AtpConfigResponse(null, -100, message), false, null, Integer.valueOf(AtmTrackConfigHandler.LJ), null);
            if (th instanceof IOException) {
                AtmTrackConfigHandler.LJ++;
                C1560670qbe c1560670qbe = (C1560670qbe) AtmTrackConfigHandler.LIZLLL.getValue();
                if (c1560670qbe.LIZLLL.compareAndSet(false, true)) {
                    c1560670qbe.LIZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("type");
        int iOptInt2 = jSONObject.optInt("shader_type");
        String key = jSONObject.optString("key");
        String text = jSONObject.optString("text");
        String textColor = jSONObject.optString("text_color");
        float fOptDouble = (float) jSONObject.optDouble("font_size", 0.0d);
        int iOptInt3 = jSONObject.optInt("weight");
        int iOptDouble = (int) jSONObject.optDouble("width", 0.0d);
        int iOptDouble2 = (int) jSONObject.optDouble("height", 0.0d);
        List listLIZLLL = C1147780frh.LIZLLL("linear_gradient_colors", jSONObject);
        Intrinsics.checkNotNullExpressionValue(key, "key");
        Intrinsics.checkNotNullExpressionValue(text, "text");
        Intrinsics.checkNotNullExpressionValue(textColor, "textColor");
        return new C21353618ah(iOptInt, iOptInt2, key, text, textColor, fOptDouble, iOptInt3, iOptDouble, iOptDouble2, listLIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        RedPacketCoverUploadConfig redPacketCoverUploadConfig = (RedPacketCoverUploadConfig) obj;
        if (redPacketCoverUploadConfig != null) {
            try {
                RedPacketUploadManager.LIZ = redPacketCoverUploadConfig;
                String config = C0WXH.LIZIZ().toJson(redPacketCoverUploadConfig);
                C2185441AYh c2185441AYhLIZ = C2185431AYg.LIZ();
                Intrinsics.checkNotNull(config);
                c2185441AYhLIZ.getClass();
                Intrinsics.checkNotNullParameter(config, "config");
                c2185441AYhLIZ.LIZ.storeString("key_cover_upload_config", config);
                C0MRZ.LIZJ("RedPacketUploadConfigViewModel", "remote coverUploadConfig: ".concat(config));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vie1.RedPacketUploadConfigViewModel$getRedPacketUploadConfig$remoteObservable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.bduploader.BDNetworkSpeedTest] */
    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        UploadAuthKeyConfigV2 uploadAuthKeyConfigV2 = (UploadAuthKeyConfigV2) obj;
        if (uploadAuthKeyConfigV2 != null) {
            try {
                if (uploadAuthKeyConfigV2.getPublicImageConfig() != null) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C21443518pC c21443518pC = BDUploaderSpeedProbe.LIZ;
                    objectRef.element = BDUploaderSpeedProbe.LIZ(uploadAuthKeyConfigV2.getPublicImageConfig());
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    BDNetworkSpeedTest bDNetworkSpeedTest = (BDNetworkSpeedTest) objectRef.element;
                    if (bDNetworkSpeedTest != null) {
                        bDNetworkSpeedTest.setListener(new BDNetworkSpeedTestListener() { // from class: X.18p8
                            @Override // com.ss.bduploader.BDNetworkSpeedTestListener
                            public final int speedTestCheckNetState(int i, int i2) {
                                return NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ()) ? 1 : 0;
                            }

                            @Override // com.ss.bduploader.BDNetworkSpeedTestListener
                            public final void onSpeedTestContext(int i, int i2, String info) {
                                boolean z;
                                Intrinsics.checkNotNullParameter(info, "info");
                                if (i == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                C21443518pC c21443518pC2 = BDUploaderSpeedProbe.LIZ;
                                C21443518pC c21443518pC3 = new C21443518pC();
                                long j = jCurrentTimeMillis;
                                c21443518pC3.LIZIZ = Integer.valueOf(i);
                                c21443518pC3.LIZJ = i2;
                                c21443518pC3.LIZLLL = info;
                                c21443518pC3.LJ = j;
                                c21443518pC3.LJFF = System.currentTimeMillis();
                                BDUploaderSpeedProbe.LIZ = c21443518pC3;
                                c21443518pC3.LIZ = z;
                                BDNetworkSpeedTest bDNetworkSpeedTest2 = objectRef.element;
                                if (bDNetworkSpeedTest2 != null) {
                                    bDNetworkSpeedTest2.stop();
                                }
                                BDNetworkSpeedTest bDNetworkSpeedTest3 = objectRef.element;
                                if (bDNetworkSpeedTest3 != null) {
                                    bDNetworkSpeedTest3.close();
                                }
                                objectRef.element = null;
                            }
                        });
                    }
                    BDNetworkSpeedTest bDNetworkSpeedTest2 = (BDNetworkSpeedTest) objectRef.element;
                    if (bDNetworkSpeedTest2 != null) {
                        bDNetworkSpeedTest2.start();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.ttu.BDUploaderSpeedProbe$tryStartTestSpeed$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("style");
        int iOptInt2 = jSONObject.optInt("offset");
        String showText = jSONObject.optString("show_text");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image"));
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("flip_image"));
        C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObject.optJSONObject("bottom_image"));
        C21342218Xh c21342218XhLIZ4 = C21342218Xh.LIZ(jSONObject.optJSONObject("show_image"));
        Intrinsics.checkNotNullExpressionValue(showText, "showText");
        return new C21368718d8(iOptInt, iOptInt2, showText, c21342218XhLIZ, c21342218XhLIZ2, c21342218XhLIZ3, c21342218XhLIZ4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null) {
            return null;
        }
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("goods_image_info"));
        String goodsTitle = jSONObject.optString("goods_title");
        String openUrl = jSONObject.optString("open_url");
        String mpUrl = jSONObject.optString("mp_url");
        String webUrl = jSONObject.optString("web_url");
        String webTitle = jSONObject.optString("web_title");
        String weChatMpInfo = jSONObject.optString("wechat_mp_info");
        Intrinsics.checkNotNullExpressionValue(goodsTitle, "goodsTitle");
        Intrinsics.checkNotNullExpressionValue(openUrl, "openUrl");
        Intrinsics.checkNotNullExpressionValue(mpUrl, "mpUrl");
        Intrinsics.checkNotNullExpressionValue(webUrl, "webUrl");
        Intrinsics.checkNotNullExpressionValue(webTitle, "webTitle");
        Intrinsics.checkNotNullExpressionValue(weChatMpInfo, "weChatMpInfo");
        return new C21365218cZ(c21342218XhLIZ, goodsTitle, openUrl, mpUrl, webUrl, webTitle, weChatMpInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        String strLIZIZ;
        int iLIZ;
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2186281Aad.LIZ("download all the resource success");
        String str = (String) it.getFirst();
        String str2 = (String) it.getSecond();
        String str3 = (String) it.getThird();
        String text$default = FilesKt__FileReadWriteKt.readText$default(new File(str3, "extra.json"), null, 1, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C18ED(1024, str3, 1, ""));
        arrayList.add(new C18ED(512, str, 2, ""));
        if (C18S7.LIZ(text$default)) {
            C18S8.LIZ().getClass();
            List<DefaultRes> listLIZ = ((C01LB) C18S9.LIZ(C01LB.class, text$default)).LIZ();
            if (listLIZ != null) {
                for (DefaultRes defaultRes : listLIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(File.separator);
                    C18ED resInfo = defaultRes.getResInfo();
                    if (resInfo != null) {
                        strLIZIZ = resInfo.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    sb.append(strLIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    C18ED resInfo2 = defaultRes.getResInfo();
                    if (resInfo2 != null) {
                        iLIZ = resInfo2.LIZ();
                    } else {
                        iLIZ = 0;
                    }
                    arrayList.add(new C18ED(1, strRelease, iLIZ, ""));
                }
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        C18U6 it = (C18U6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SplashAdCachePickServiceImpl.LIZLLL().LIZIZ(SplashAdCachePickState.PICK_END);
        C997103oM.LIZ.LJI("method_splash_try_show_ad_duration", false);
        if (!it.LJIIIZ && !it.LJIIJ) {
            z = false;
        } else {
            z = true;
        }
        NormalSplashAdBootMonitor.LIZ(z);
        if (!it.LJIIIZ && !it.LJIIJ) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new SplashAdBootMonitorTask());
            transaction.commit();
        }
        if (it.LJIIIZ || it.LJIIJ) {
            C18UY.LJIIIZ();
        }
        OriginSplashBootMonitor.LIZ(it.LJIIJ);
        if (!it.LJIIJ) {
            C18UY.LJIIJ();
        }
        Integer numValueOf = Integer.valueOf(it.LJIIJJI);
        Integer num = it.LJFF;
        Integer num2 = it.LJI;
        if (numValueOf != null) {
            numValueOf.intValue();
        }
        if (num != null) {
            num.intValue();
        }
        if (num2 != null) {
            num2.intValue();
        }
        boolean z2 = it.LJII;
        boolean z3 = it.LJIIIIZZ;
        boolean z4 = it.LIZ;
        String str = it.LIZIZ;
        if (str == null) {
            str = "";
        }
        Long l = it.LJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        int i = it.LJIIJJI;
        Integer num3 = it.LJFF;
        if (num3 != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = -1;
        }
        Integer num4 = it.LJI;
        if (num4 != null) {
            iIntValue2 = num4.intValue();
        } else {
            iIntValue2 = -2;
        }
        C18NE.LIZJ(new C18NI(z2, z3, z4, str, jLongValue, i, iIntValue, iIntValue2, it.LIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS403S0000000_44 aFLambdaS403S0000000_44, Object obj) {
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        JSONObject data = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C18W1 c18w1LIZIZ = C18W1.LIZIZ();
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("bid_frequency_control_info");
        JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("bid_splash_info");
        data.optLong("next_bid_hot_req_time_interval", 0L);
        if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optInt("is_bid_splash_can_show", 0) != 0) {
            z = false;
        } else {
            z = true;
        }
        c18w1LIZIZ.LIZIZ = z;
        C18WP c18wpLIZ = C18WP.LIZ();
        if (z) {
            List<C18YD> list = c18w1LIZIZ.LIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((C18YD) it.next()).P1 = true;
                }
            }
            if (c18wpLIZ.LIZ == 0) {
                c18wpLIZ.LIZ = 9;
            }
            HashMap<String, Object> adExtra = c18wpLIZ.LIZJ;
            Intrinsics.checkNotNullExpressionValue(adExtra, "adExtra");
            adExtra.put("show_type", 0);
            adExtra.put("is_cache_show", 0);
            if (C18WP.LIZIZ()) {
                adExtra.put("is_rt_creative", 1);
            }
        } else {
            if (c18wpLIZ.LIZIZ == 0) {
                c18wpLIZ.LIZIZ = 2;
            }
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("bid_splash_data")) != null && jSONArrayOptJSONArray.length() != 0) {
                if (C18WP.LIZ().LIZLLL) {
                    JSONArray jSONArray = new JSONArray();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        try {
                            Object objOpt = jSONArrayOptJSONArray.opt(i);
                            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.String");
                            JSONObject jSONObject = new JSONObject(new JSONObject((String) objOpt).optString("raw_ad_data"));
                            if (jSONObject.has("ad_id")) {
                                jSONArray.put(String.valueOf(jSONObject.optLong("ad_id")));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.n.SplashDyLiteRealtimeRequest$onResponseSuccess$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    C18WR.LJII().LIZ.storeString("splash_bid_last_no_show_cids", jSONArray.toString());
                } else {
                    HashMap<String, Object> adExtra2 = c18wpLIZ.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(adExtra2, "adExtra");
                    adExtra2.put("show_type", 1);
                    adExtra2.put("is_rt_creative", 1);
                    adExtra2.put("is_cache_show", 0);
                    c18wpLIZ.LIZJ(true);
                }
            } else {
                c18wpLIZ.LIZJ(false);
            }
        }
        c18wpLIZ.getClass();
        if (C18WP.LIZ().LIZLLL) {
            C18WZ.LIZIZ.execute(new ARunnableS166S0000000_44(0));
        }
        if (C18WZ.LJIILLIIL != null) {
            SplashAdLogger.COMMON.i("SplashSDKManager", "saveBinFrequencyInfo");
            C18TR.LIZ(jSONObjectOptJSONObject);
        }
        return Unit.INSTANCE;
    }
}
