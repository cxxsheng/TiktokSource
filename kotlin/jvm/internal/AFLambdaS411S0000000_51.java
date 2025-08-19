package kotlin.jvm.internal;

import X.AbstractC2336191GQc;
import X.C0DWW;
import X.C1686720tsx;
import X.C1GQ8;
import X.C1GQ9;
import X.C1GQA;
import X.C1GQB;
import X.C1GQR;
import X.C1GQS;
import X.C1GV0;
import X.C1HP8;
import X.C1HQ0;
import X.C1HQ1;
import X.C1HQ2;
import X.C1HQ3;
import X.C2335101GLx;
import X.C2336231GQg;
import X.C2336251GQi;
import X.C2336261GQj;
import X.C2336271GQk;
import X.C2341741Gen;
import X.C2345151GkI;
import X.C2352701GwT;
import X.C2360491HLo;
import X.C2361021HNp;
import X.C2361071HNu;
import X.C2361151HOc;
import X.C2361591HPu;
import X.C2361601HPv;
import X.C2361621HPx;
import X.C2361631HPy;
import X.C2361641HPz;
import X.C2361751HQk;
import X.C659610PnI;
import X.InterfaceC2336721GSd;
import X.InterfaceC2346611Gme;
import X.InterfaceC2349911Gry;
import X.InterfaceC2349921Grz;
import X.InterfaceC2361661HQb;
import X.InterfaceC2361811HQq;
import Y.AFunctionS479S0100000_48;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IUxTracerAdapter;
import com.bytedance.android.ec.adapter.api.model.ECFollowPair;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.ec.core.address.api.GetAddressResponse;
import com.bytedance.android.ec.core.address.api.ReportAddressResponse;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.trace.LiveTraceMonitorDelegate;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameSticker;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionOfferRecordsPagingDataSource;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.ies.motion.config.SensorDetail;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.shake.MotionKitGlobalConfig;
import com.ss.android.ugc.aweme.face2face.shake.MotionKitInnerAlgorithmSettings;
import com.ss.android.ugc.aweme.favorites.bean.MixListCollectionResponse;
import com.ss.android.ugc.aweme.favorites.bean.PlayletCollectionResponse;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixState;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModelFixSetting;
import com.ss.android.ugc.aweme.favorites.viewmodel.PlayletState;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.LiveLocalLifeApiException;
import com.ss.android.ugc.aweme.memories.component.playcontrol.ui.PlayStatus;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaPlayletListState;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AFLambdaS411S0000000_51 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(122);
    public final int $t;

    public static AFLambdaS411S0000000_51 get$arr$(int i) {
        AFLambdaS411S0000000_51 aFLambdaS411S0000000_51 = (AFLambdaS411S0000000_51) arr$.get(i);
        if (aFLambdaS411S0000000_51 != null) {
            return aFLambdaS411S0000000_51;
        }
        arr$.compareAndSet(i, null, new AFLambdaS411S0000000_51(i));
        return (AFLambdaS411S0000000_51) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS411S0000000_51(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        return ((InterfaceC2336721GSd) obj).LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        return ((AuctionOfferRecordsPagingDataSource) obj).LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        return ((AuctionOfferRecordsPagingDataSource) obj).LJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IBaseUser it = (IBaseUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ECIUser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GameSticker it = (GameSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAlignMode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo build = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IdentitySubscriber ListListener = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(ListListener, "$this$ListListener");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C2352701GwT(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GameSticker it = (GameSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComponentMode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        return Integer.valueOf(-((InterfaceC2336721GSd) obj).priority());
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ComponentMode.Companion.getClass();
        return C2361151HOc.LIZ((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GameSticker it = (GameSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLogEvent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GameSticker it = (GameSticker) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSizeMode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onActivityCreated();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onDestroyView();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onEnterRoomPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onExitRoom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onWidgetLoadFinished();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ECIUser it = (ECIUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ECIUser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IBaseUser it = (IBaseUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ECIUser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        SensorDetail it = (SensorDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSensorStrategy().getId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349921Grz it = (InterfaceC2349921Grz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onCompletion();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349921Grz it = (InterfaceC2349921Grz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPrepare();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349921Grz it = (InterfaceC2349921Grz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349911Gry it = (InterfaceC2349911Gry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onCompletion();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349911Gry it = (InterfaceC2349911Gry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPrepare();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349911Gry it = (InterfaceC2349911Gry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        InterfaceC2349911Gry it = (InterfaceC2349911Gry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onDetach();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onActivityCreated();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onEnterRoomPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onExitRoom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onWidgetLoadFinished();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onActivityCreated();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onEnterRoomPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onExitRoom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onPause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onWidgetLoadFinished();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IFollowPair it = (IFollowPair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ECFollowPair(it.getFollowStatus(), String.valueOf(it.getRoomId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_capture";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_capture";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.legacyService().legacyEffectSDKService().messageCenter().init();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.legacyService().legacyEffectSDKService().messageCenter().init();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_dispatch";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_preprocess";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_preprocess";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_capture";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_capture";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_capture";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2360491HLo buildStress = (C2360491HLo) obj;
        Intrinsics.checkNotNullParameter(buildStress, "$this$buildStress");
        buildStress.getClass();
        buildStress.LIZ = "scan_capture";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.legacyService().legacyEffectSDKService().messageCenter().init();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IFollowPair it = (IFollowPair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ECFollowPair(it.getFollowStatus(), String.valueOf(it.getRoomId()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2345151GkI setState = (C2345151GkI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2345151GkI.LIZ(setState, null, null, null, null, null, null, null, null, null, false, 0, 3839);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        IUxTracerAdapter uxTracerService;
        IAdapterService iAdapterService = (IAdapterService) obj;
        if (iAdapterService != null && (uxTracerService = iAdapterService.getUxTracerService()) != null) {
            uxTracerService.setBeforeReportCallback(AFLambdaS349S0000000_51.get$arr$(29));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        ALogger.e("live_hybrid", "pluginLoadFailedCallback() >>>", t2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALogger.e("live_hybrid", "triggerLiveSDKInitialized() >>> FAILED callback.", it);
        LiveTraceMonitorDelegate.LJ.invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2336251GQi.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 25));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2336261GQj.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2336271GQk.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2336231GQg.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        ReportAddressResponse it = (ReportAddressResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AddressItemVO address = it.getAddress();
        if (address != null) {
            address.parseAddress();
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2361751HQk build = (C2361751HQk) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = 2;
        build.LIZ = false;
        build.LIZLLL = new InterfaceC2361811HQq() { // from class: X.18oE
            @Override // X.InterfaceC2361811HQq
            public final InterfaceC21437718oG logger() {
                return new InterfaceC21437718oG() { // from class: X.18oF
                    @Override // X.InterfaceC21437718oG
                    public final void LIZIZ(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        RelationLog.i("motion_kit", msg);
                    }
                };
            }

            @Override // X.InterfaceC2361811HQq
            public final boolean LIZ(String identity) {
                boolean z;
                List<String> listLIZIZ;
                Intrinsics.checkNotNullParameter(identity, "identity");
                C21330218Sr c21330218Sr = (C21330218Sr) MotionKitGlobalConfig.LIZ.getValue();
                if (c21330218Sr != null && (listLIZIZ = c21330218Sr.LIZIZ()) != null && listLIZIZ.contains(identity)) {
                    z = true;
                } else {
                    z = false;
                }
                return !z;
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
            @Override // X.InterfaceC2361811HQq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZJ(java.lang.String r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "identity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    boolean r0 = com.ss.android.ugc.aweme.face2face.shake.FamiliarShareManagerCalGuard.LIZIZ
                    r6 = 0
                    if (r0 == 0) goto L4b
                    boolean r0 = com.ss.android.ugc.aweme.face2face.shake.FamiliarShareManagerCalGuard.LIZ
                    if (r0 != 0) goto L4b
                    kotlin.Lazy r5 = com.ss.android.ugc.aweme.face2face.shake.ShakeGuardTouchDuration.LIZ
                    java.lang.Object r0 = r5.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    long r3 = r0.longValue()
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 < 0) goto L4a
                    boolean r0 = X.C1303030ju6.LIZ
                    if (r0 == 0) goto L4e
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.face2face.shake.ShakeGuardStillLaunchDistance.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    float r2 = r0.floatValue()
                    float r1 = X.C1303030ju6.LIZJ
                    float r0 = X.C1303030ju6.LJ
                    float r1 = r1 - r0
                    float r0 = java.lang.Math.abs(r1)
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 >= 0) goto L4e
                    float r1 = X.C1303030ju6.LIZLLL
                    float r0 = X.C1303030ju6.LJFF
                    float r1 = r1 - r0
                    float r0 = java.lang.Math.abs(r1)
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 >= 0) goto L4e
                L4a:
                    r6 = 1
                L4b:
                    r0 = r6 ^ 1
                    return r0
                L4e:
                    boolean r0 = X.C1303030ju6.LIZ
                    if (r0 != 0) goto L4b
                    java.lang.Object r0 = r5.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    long r4 = r0.longValue()
                    boolean r0 = X.C1303030ju6.LIZ
                    if (r0 != 0) goto L4b
                    long r2 = java.lang.System.currentTimeMillis()
                    long r0 = X.C1303030ju6.LIZIZ
                    long r2 = r2 - r0
                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L4a
                    goto L4b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21437518oE.LIZJ(java.lang.String):boolean");
            }

            @Override // X.InterfaceC2361811HQq
            public final void LIZIZ(String event, Map<String, String> param) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(param, "param");
                TrackerAttributionWrapper.mobClickHelperOnEventV3(event, param, "com.ss.android.ugc.aweme.face2face.shake.MotionInjectListenerImpl", "com.ss.android.ugc.aweme.face2face.shake.MotionInjectListenerImpl", "mobEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        };
        build.LIZJ = new C1GV0() { // from class: X.1GUz
            @Override // X.C1GV0
            public final List<Sensor> LIZ(C1GV1 param) {
                Intrinsics.checkNotNullParameter(param, "param");
                SensorManager sensorManager = param.LIZ;
                if (sensorManager != null) {
                    return SensorEntry.Companion.getSensorList(sensorManager, param.LIZIZ, TokenCert.Companion.with(param.LIZJ));
                }
                return null;
            }

            @Override // X.C1GV0
            public final Sensor LIZIZ(C1GV1 param) {
                Intrinsics.checkNotNullParameter(param, "param");
                TokenCert tokenCertWith = TokenCert.Companion.with(param.LIZJ);
                SensorManager sensorManager = param.LIZ;
                if (sensorManager != null) {
                    return SensorEntry.Companion.getDefaultSensor(sensorManager, param.LIZIZ, tokenCertWith);
                }
                return null;
            }
        };
        build.LJ = new InterfaceC2361661HQb() { // from class: X.0152
            @Override // X.InterfaceC2361661HQb
            public final String LIZ() {
                Lazy lazy = MotionKitInnerAlgorithmSettings.LIZ;
                String str = (String) MotionKitInnerAlgorithmSettings.LIZ.getValue();
                if (str == null) {
                    return "";
                }
                return str;
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1GQA.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        boolean z;
        LiveGoodsShelvesCard it = (LiveGoodsShelvesCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getLive_card_type() == 20) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        DisplayControl displayControl;
        String buttonJumpUrl;
        LiveGoodsShelvesCard it = (LiveGoodsShelvesCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLocalLifeCardData card_data = it.getCard_data();
        if (card_data == null || (displayControl = card_data.getDisplayControl()) == null || (buttonJumpUrl = displayControl.getButtonJumpUrl()) == null) {
            return it.getPlace_order_url();
        }
        return buttonJumpUrl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2335101GLx setState = (C2335101GLx) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        PlayStatus playStatus = PlayStatus.PLAY;
        setState.getClass();
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        return new C2335101GLx(playStatus);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C2335101GLx setState = (C2335101GLx) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        PlayStatus playStatus = PlayStatus.STOP;
        setState.getClass();
        Intrinsics.checkNotNullParameter(playStatus, "playStatus");
        return new C2335101GLx(playStatus);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        C1686720tsx it = (C1686720tsx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = it.getClass().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MediaPlayletListState it = (MediaPlayletListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Observable map = Observable.just(it.getMediaMixOfFirstPage()).map(new AFunctionS479S0100000_48(FunctoolsKt.LIZ(get$arr$(99)), 30));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1HQ1.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 8));
        state.LIZIZ(C659610PnI.LIZ(C2361621HPx.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2361631HPy.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 14));
        state.LIZIZ(C659610PnI.LIZ(C2361591HPu.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        boolean z;
        C1HP8 it = (C1HP8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.LIZLLL(), "ShowContainerTask") && !Intrinsics.areEqual(it.LIZLLL(), "HideContainerTask")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GetAddressResponse it = (GetAddressResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<AddressItemVO> addressList = it.getAddressList();
        if (addressList != null) {
            Iterator<T> it2 = addressList.iterator();
            while (it2.hasNext()) {
                ((AddressItemVO) it2.next()).parseAddress();
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GetAddressResponse it = (GetAddressResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<AddressItemVO> addressList = it.getAddressList();
        if (addressList != null) {
            Iterator<T> it2 = addressList.iterator();
            while (it2.hasNext()) {
                ((AddressItemVO) it2.next()).parseAddress();
            }
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        AddressSDK addressSDK = AddressSDK.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init success, setting_null=");
        sb.append(AddressSDK.LIZIZ.LJI.LIZ);
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MediaMixAndNewMixState setState = (MediaMixAndNewMixState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ListState<Object, C2361071HNu> listState = setState.getListState();
        C0DWW c0dww = C0DWW.LIZ;
        return setState.copy(setState.enterFrom, setState.enterMethod, setState.searchKeyword, listState.copy(listState.payload, listState.list, c0dww, c0dww, new DistinctBoolean(false)), setState.lastSeenMix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MixListCollectionResponse fmap = (MixListCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<MixStruct> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MixListCollectionResponse fmap = (MixListCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<MixStruct> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MixListCollectionResponse fmap = (MixListCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<MixStruct> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MixListCollectionResponse fmap = (MixListCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<MixStruct> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MixListCollectionResponse fmap = (MixListCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<MixStruct> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MediaMixState setState = (MediaMixState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ListState<MixStruct, C2361021HNp> listState = setState.getListState();
        return setState.copy(setState.enterFrom, setState.enterMethod, setState.searchKeyword, listState.copy(listState.payload, listState.list, listState.refresh, listState.loadMore, new DistinctBoolean(false)), setState.lastSeenMix);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        PlayletCollectionResponse fmap = (PlayletCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<SeriesStructV2> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        PlayletCollectionResponse fmap = (PlayletCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<SeriesStructV2> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        PlayletCollectionResponse fmap = (PlayletCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<SeriesStructV2> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        PlayletCollectionResponse fmap = (PlayletCollectionResponse) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        List<SeriesStructV2> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = true;
        if (fmap.getHasMore() != 1) {
            z = false;
        }
        return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1GQB.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 2));
        state.LIZIZ(C659610PnI.LIZ(C1GQ8.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        LiveGoodsShelvesResponse res = (LiveGoodsShelvesResponse) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStatus_code() != 0) {
            return Single.error(new LiveLocalLifeApiException(res.getStatus_code(), res.getStatus_msg()));
        }
        return Single.just(res);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        int status_code;
        String status_msg;
        C2341741Gen res = (C2341741Gen) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = res.e;
        if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
            return Single.just(res);
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = res.e;
        if (liveGoodsShelvesResponse2 != null) {
            status_code = liveGoodsShelvesResponse2.getStatus_code();
        } else {
            status_code = -1;
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = res.e;
        if (liveGoodsShelvesResponse3 != null) {
            status_msg = liveGoodsShelvesResponse3.getStatus_msg();
        } else {
            status_msg = null;
        }
        return Single.error(new LiveLocalLifeApiException(status_code, status_msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        int status_code;
        String status_msg;
        C2341741Gen res = (C2341741Gen) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = res.e;
        if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
            return Single.just(res);
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = res.e;
        if (liveGoodsShelvesResponse2 != null) {
            status_code = liveGoodsShelvesResponse2.getStatus_code();
        } else {
            status_code = -1;
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = res.e;
        if (liveGoodsShelvesResponse3 != null) {
            status_msg = liveGoodsShelvesResponse3.getStatus_msg();
        } else {
            status_msg = null;
        }
        return Single.error(new LiveLocalLifeApiException(status_code, status_msg));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        LiveGoodsShelvesResponse res = (LiveGoodsShelvesResponse) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStatus_code() != 0) {
            return Single.error(new LiveLocalLifeApiException(res.getStatus_code(), res.getStatus_msg()));
        }
        return Single.just(res);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        LiveLocalLifeCardData card_data;
        DisplayControl displayControl;
        Integer buttonJumpType;
        LiveGoodsShelvesCard it = (LiveGoodsShelvesCard) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.getLive_card_type() != 20 && ((card_data = it.getCard_data()) == null || (displayControl = card_data.getDisplayControl()) == null || (buttonJumpType = displayControl.getButtonJumpType()) == null || buttonJumpType.intValue() != 2)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MediaPlayletList fmap = (MediaPlayletList) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        boolean z = false;
        if (fmap.getHasMore() == 1) {
            List<SeriesStructV2> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI == null) {
                listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
            }
            if (fmap.getHasMore() == 1) {
                z = true;
            }
            return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
        }
        List<SeriesStructV2> listLJJLIIIJLJLI2 = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 == null) {
            listLJJLIIIJLJLI2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (fmap.getHasMore() == 1) {
            z = true;
        }
        return TuplesKt.to(listLJJLIIIJLJLI2, new C2361021HNp(z, fmap.getCursor()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ListState<GifEmoji, Payload> listState = setState.getListState();
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, setState.awemeUid, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, setState.commentText, listState.copy(listState.payload, CollectionsKt__CollectionsKt.emptyList(), listState.refresh, listState.loadMore, new DistinctBoolean(true)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C1HQ0.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 4));
        state.LIZIZ(C659610PnI.LIZ(C1HQ1.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 5));
        state.LIZIZ(C659610PnI.LIZ(C2361641HPz.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 6));
        state.LIZIZ(C659610PnI.LIZ(C2361631HPy.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 7));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2361641HPz.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 10));
        state.LIZIZ(C659610PnI.LIZ(C1HQ2.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 11));
        state.LIZIZ(C659610PnI.LIZ(C1HQ3.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 12));
        state.LIZIZ(C659610PnI.LIZ(C2361601HPv.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C2361641HPz.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 16));
        state.LIZIZ(C659610PnI.LIZ(C1HQ2.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 17));
        state.LIZIZ(C659610PnI.LIZ(C1HQ3.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 18));
        state.LIZIZ(C659610PnI.LIZ(C2361591HPu.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 19));
        state.LIZIZ(C659610PnI.LIZ(C2361601HPv.class), new ALambdaS987S0100000_51(state, (StateMachine.GraphBuilder<C1GQS, C1GQ9, AbstractC2336191GQc>.StateDefinitionBuilder<C1GQR>) 20));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        PlayletState setState = (PlayletState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Lazy lazy = MediaPlayletListViewModelFixSetting.LIZ;
        if (((Number) MediaPlayletListViewModelFixSetting.LIZ.getValue()).intValue() == 1) {
            ListState<SeriesStructV2, C2361021HNp> listState = setState.getListState();
            C0DWW c0dww = C0DWW.LIZ;
            return setState.copy(setState.enterFrom, setState.enterMethod, setState.searchKeyword, listState.copy(listState.payload, listState.list, c0dww, c0dww, new DistinctBoolean(false)));
        }
        ListState<SeriesStructV2, C2361021HNp> listState2 = setState.getListState();
        return setState.copy(setState.enterFrom, setState.enterMethod, setState.searchKeyword, listState2.copy(listState2.payload, listState2.list, listState2.refresh, listState2.loadMore, new DistinctBoolean(false)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS411S0000000_51 aFLambdaS411S0000000_51, Object obj) {
        MediaPlayletList fmap = (MediaPlayletList) obj;
        Intrinsics.checkNotNullParameter(fmap, "$this$fmap");
        boolean z = false;
        if (fmap.getHasMore() == 1) {
            List<SeriesStructV2> listLJJLIIIJLJLI = fmap.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI == null) {
                listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
            }
            if (fmap.getHasMore() == 1) {
                z = true;
            }
            return TuplesKt.to(listLJJLIIIJLJLI, new C2361021HNp(z, fmap.getCursor()));
        }
        List<SeriesStructV2> listLJJLIIIJLJLI2 = fmap.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 == null) {
            listLJJLIIIJLJLI2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (fmap.getHasMore() == 1) {
            z = true;
        }
        return TuplesKt.to(listLJJLIIIJLJLI2, new C2361021HNp(z, fmap.getCursor()));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$97(kotlin.jvm.internal.AFLambdaS411S0000000_51 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.miniapp.entrance.MiniAppAnrOpt$BlockMiniGamePreloadEntity r4 = (com.ss.android.ugc.aweme.miniapp.entrance.MiniAppAnrOpt.BlockMiniGamePreloadEntity) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = r4.LIZ
            r1 = 1
            if (r0 == 0) goto L33
            int r0 = r0.length()
            if (r0 <= 0) goto L33
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService$Companion r0 = com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService.Companion
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService r2 = r0.get()
            com.ss.android.ugc.aweme.miniapp_api.services.InitType r1 = com.ss.android.ugc.aweme.miniapp_api.services.InitType.MINI_GAME
            java.lang.String r0 = r4.LIZ
            r2.initMiniApp(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remove after call initMiniApp from: "
            r1.append(r0)
            java.lang.String r0 = r4.LIZ
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L30:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L33:
            java.lang.String r0 = r4.LIZIZ
            if (r0 == 0) goto L65
            int r0 = r0.length()
            if (r0 <= 0) goto L63
            r0 = 1
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService$Companion r0 = com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService.Companion
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService r2 = r0.get()
            int r1 = r4.LIZJ
            java.lang.String r0 = r4.LIZIZ
            r2.preloadAppProcess(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remove after call preloadAppProcess from: "
            r1.append(r0)
            java.lang.String r0 = r4.LIZIZ
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L30
        L63:
            r0 = 0
            goto L3e
        L65:
            java.lang.String r0 = r4.LJFF
            if (r0 == 0) goto L8f
            int r0 = r0.length()
            if (r0 <= 0) goto L8f
            r0 = 1
        L70:
            java.lang.String r2 = "remove after call preloadMiniApp schema: "
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService$Companion r0 = com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService.Companion
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService r1 = r0.get()
            java.lang.String r0 = r4.LJFF
            r1.preloadMiniApp(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = r4.LJFF
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L30
        L8f:
            r0 = 0
            goto L70
        L91:
            java.util.ArrayList<java.lang.String> r0 = r4.LJI
            if (r0 == 0) goto Lb9
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto Lb9
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService$Companion r0 = com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService.Companion
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService r1 = r0.get()
            java.util.ArrayList<java.lang.String> r0 = r4.LJI
            r1.preloadMiniApp(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.util.ArrayList<java.lang.String> r0 = r4.LJI
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L30
        Lb9:
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService$Companion r0 = com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService.Companion
            com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService r3 = r0.get()
            java.lang.String r2 = r4.LIZLLL
            int r1 = r4.LIZJ
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LJ
            r3.preloadMiniApp(r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remove after call preloadMiniApp appId: "
            r1.append(r0)
            java.lang.String r0 = r4.LIZLLL
            r1.append(r0)
            java.lang.String r0 = " appType: "
            r1.append(r0)
            int r0 = r4.LIZJ
            r1.append(r0)
            java.lang.String r0 = " extra: "
            r1.append(r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LJ
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS411S0000000_51.invoke$97(kotlin.jvm.internal.AFLambdaS411S0000000_51, java.lang.Object):java.lang.Object");
    }
}
