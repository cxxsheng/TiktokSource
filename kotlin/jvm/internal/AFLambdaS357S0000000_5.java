package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C04YG;
import X.C06XU;
import X.C09V4;
import X.C09VA;
import X.C09W3;
import X.C0A0I;
import X.C0A68;
import X.C0AHM;
import X.C0AQE;
import X.C0AT0;
import X.C0AY2;
import X.C0B2E;
import X.C0BZ6;
import X.C0C2R;
import X.C0C7H;
import X.C0C7S;
import X.C0PVI;
import X.C0PWP;
import X.C0PWW;
import X.C1295704vQ;
import X.C12M5;
import X.C1430760nE7;
import X.C1456850nuC;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2035507rS;
import X.C2508109lU;
import X.C2514009mR;
import X.C268680AYd;
import X.C269060AZp;
import X.C269310AaE;
import X.C269430AaQ;
import X.C269530Aaa;
import X.C269730Aau;
import X.C269830Ab4;
import X.C270760AcZ;
import X.C271010Acy;
import X.C297730Bey;
import X.C307620Buv;
import X.C307640Bux;
import X.C309360Bxj;
import X.C310600Bzj;
import X.C650330PWa;
import X.C651350PZy;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC649360PSh;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Pair;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.goldboxentrance.api.EntranceResult;
import com.bytedance.android.goldboxentrance.api.TreasureTouchItem;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.model.AnchorPromotionGamesData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.KtvPreviewSongsResponse;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.GetStarWishSettingResponse;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.StarWishApi;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.StarWishOpenResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppSearchEntranceResponse;
import com.bytedance.android.live.profit.vip.IInfoResponse;
import com.bytedance.android.live.profit.vote.IGiftVoteResult;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.BottomToolbarLogUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ToolbarMiniAppState;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IAdventureStageInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IShowGuidelineResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UserPaidBenefitInfoResponse;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdk.gift.model.IGiftExtraListModel;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.chorus.api.GetChorusOrderedSongListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateAudienceAddSongSettingResponse;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes51.dex */
public class AFLambdaS357S0000000_5 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(131);
    public final int $t;

    public static AFLambdaS357S0000000_5 get$arr$(int i) {
        AFLambdaS357S0000000_5 aFLambdaS357S0000000_5 = (AFLambdaS357S0000000_5) arr$.get(i);
        if (aFLambdaS357S0000000_5 != null) {
            return aFLambdaS357S0000000_5;
        }
        arr$.compareAndSet(i, null, new AFLambdaS357S0000000_5(i));
        return (AFLambdaS357S0000000_5) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS357S0000000_5(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269830Ab4.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0AHM.LIZ((EntranceResult) it.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        C651350PZy.LIZIZ("CommonSearchViewModel", error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C1430760nE7 it = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IBaseUser) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C269060AZp.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C269060AZp.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Integer guideType;
        FeedGuideSceneInfo feedGuideSceneInfo = (FeedGuideSceneInfo) obj;
        if (feedGuideSceneInfo != null && (guideType = feedGuideSceneInfo.getGuideType()) != null) {
            guideType.intValue();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        return String.valueOf(((IAdventureStageInfo) obj).getStageLowerLimitScore());
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        AbstractC19783912Ly response = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        AbstractC19783912Ly response = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C09V4 it = (C09V4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.d;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C09VA it = (C09VA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.d;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IInfoResponse) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IChatResult) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C1430760nE7 it = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IBaseUser) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ALogger.i("OpusMvModel", "playMv success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ALogger.d("audience_resolution", "handlePullStreamUpdate request failed");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ALogger.d("audience_resolution", "handlePullStreamUpdate handle error");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ToolbarMiniAppState it = (ToolbarMiniAppState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isShow());
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        IGiftTopic it = (IGiftTopic) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C1430760nE7 response = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return (IBaseUser) response.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C1430760nE7 response = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        return (IBaseUser) response.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269430AaQ.LIZ("RequestProcessor request success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        MusicPanel it = (MusicPanel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(KtvUtilsKt.LJIIL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        MusicPanel it = (MusicPanel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(KtvUtilsKt.LJIIL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        KtvMusicManager.LIZ.LJIIJ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        MusicPanel it = (MusicPanel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(KtvUtilsKt.LJIIL(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269310AaE.LIZ("ChorusWidget", "closeChorus success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269310AaE.LIZ("ChorusWidget", "closeChorus success  reveal all the details");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269310AaE.LIZ("ChorusWidget", "startChorus success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        C651350PZy.LIZIZ("CommonSearchViewModel", error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, false, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, false, 22);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportChallengeMidiResult, exception: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("KtvSingChallengeViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        UpdateLinkTypeApplyResponse it = (UpdateLinkTypeApplyResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        UpdateLinkTypeApplyResponse it = (UpdateLinkTypeApplyResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b75));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        KtvMicLabelAnimData setState = (KtvMicLabelAnimData) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return KtvMicLabelAnimData.copy$default(setState, false, null, null, null, null, Boolean.FALSE, false, null, null, 414, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        KtvMicLabelAnimData setState = (KtvMicLabelAnimData) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return KtvMicLabelAnimData.copy$default(setState, false, null, null, null, null, Boolean.FALSE, true, null, null, 415, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        KtvMicLabelAnimData setState = (KtvMicLabelAnimData) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return KtvMicLabelAnimData.copy$default(setState, false, null, null, null, null, Boolean.FALSE, true, null, null, 415, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C0A68.LIZ("SingleBroadcastMultiChorusStrategy", "cancelMultiChorusPrepareApply success");
        C0C7H.LJIIJ().LJIILL(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelMultiChorusPrepareApply failed ");
        sb.append(((Throwable) obj).getMessage());
        C0A68.LIZ("SingleBroadcastMultiChorusStrategy", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (KtExtFunsKt.parseLong(it) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("err_msg", "长度已经发生了变化");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("err_msg", "列表正在滑动");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPaidInfoBeforeApply failed ");
        sb.append((Throwable) obj);
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
        ToastUtil.centerToast(R.string.__res_0x7f11991a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        HashMap it = (HashMap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("err_msg", "index已经发生了变化");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        boolean z;
        if (((IAdventureStageInfo) obj).getStageLowerLimitScore() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPaidInfoBeforeApply failed ");
        sb.append((Throwable) obj);
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
        ToastUtil.centerToast(R.string.__res_0x7f11991a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("AnchorShareListHelper", th.toString(), th);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# [fetchGuestBattleConfig] failed ");
        sb.append((Throwable) obj);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePromptPaidLinkProfileManual failed ");
        sb.append((Throwable) obj);
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchNormalPaidInfo failed ");
        sb.append((Throwable) obj);
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchUserPaidBenefitInfo failed ");
        sb.append((Throwable) obj);
        ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fastOpen error ");
        sb.append(((Throwable) obj).getMessage());
        C0AT0.LIZ("StarWishOutService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error message : ");
        sb.append((Throwable) obj);
        ALogger.e("ToolbarMultiSceneGamePlayBehavior", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C0AQE it = (C0AQE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZIZ);
        sb.append(": ");
        sb.append(it.LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        boolean z;
        CurrentRankItem it = (CurrentRankItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.user != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        List<C0C2R> roomStamps;
        Room room = (Room) obj;
        boolean z = false;
        if (room != null && (roomStamps = room.getRoomStamps()) != null && (!roomStamps.isEmpty())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        boolean z;
        TicketData ticketInfo;
        Room room = (Room) obj;
        BottomToolbarLogUtil bottomToolbarLogUtil = BottomToolbarLogUtil.LIZ;
        if (room != null && (ticketInfo = room.getTicketInfo()) != null && !ticketInfo.isOutOfStore() && ticketInfo.isSelling()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<C0C2R> roomStamps = it.getRoomStamps();
        boolean z = false;
        if (roomStamps != null && (!roomStamps.isEmpty())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Room room = (Room) it.data;
        if (room != null) {
            return room.roomChannel;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        boolean z;
        DoubleLikeUserDetail it = (DoubleLikeUserDetail) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.android.live.base.model.user.User user = it.user;
        if (user != null && user.getAvatarThumb() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(StringsKt__StringsKt.contains((CharSequence) it, (CharSequence) "NetworkException", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initChorusSongList failed ");
        sb.append(((Throwable) obj).getMessage());
        C269310AaE.LIZ("ChorusViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPause failed ");
        sb.append(((Throwable) obj).getMessage());
        C269310AaE.LIZ("ChorusViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeChorus failed ");
        sb.append(((Throwable) obj).getMessage());
        C269310AaE.LIZ("ChorusWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeChorus failed ");
        sb.append(((Throwable) obj).getMessage());
        C269310AaE.LIZ("ChorusWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, false, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRealTimeChorusSwitch error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.d("KtvComponentAnchorLogicWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, true, 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269730Aau setState = (C269730Aau) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C269730Aau.LIZ(setState, false, false, false, C310600Bzj.LIZJ(), 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, get$arr$(97));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiChorusPrepareApplyPermit, failure, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.w("SingleBroadcastMultiChorusStrategy", StringBuilderCache.release(sb));
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count : ");
            sb.append(((IShowGuidelineResponse) c12m5.LIZJ).getShowGuidelineCount());
            ALogger.d("ApplyPop", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        String string;
        JsonObject jsonObjectLIZ;
        Pair pair = (Pair) obj;
        if (pair != null && !Lists.isEmpty((List) pair.first) && pair.second != null) {
            for (FeedItem feedItem : (List) pair.first) {
                if (feedItem != null) {
                    FeedExtra feedExtra = (FeedExtra) pair.second;
                    if (feedExtra != null && (jsonObjectLIZ = feedExtra.LIZ()) != null) {
                        string = jsonObjectLIZ.toString();
                    } else {
                        string = null;
                    }
                    feedItem.logPb = string;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        String string;
        JsonObject jsonObjectLIZ;
        Pair pair = (Pair) obj;
        if (pair != null && !Lists.isEmpty((List) pair.first) && pair.second != null) {
            for (FeedItem feedItem : (List) pair.first) {
                if (feedItem != null) {
                    FeedExtra feedExtra = (FeedExtra) pair.second;
                    if (feedExtra != null && (jsonObjectLIZ = feedExtra.LIZ()) != null) {
                        string = jsonObjectLIZ.toString();
                    } else {
                        string = null;
                    }
                    feedItem.logPb = string;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        IInteractService iInteractService;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        List<ILinkmicInteractEntrance> list;
        List<ILinkmicInteractEntrance> entranceList = ((IInteractEntranceResponse) ((C12M5) obj).LIZJ).getEntranceList();
        if (entranceList != null && !entranceList.isEmpty() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (linkUserInfoCenter instanceof LinkUserInfoCenterV2) && (list = (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter).G) != null) {
            ((ArrayList) list).clear();
            ((ArrayList) linkUserInfoCenterV2.G).addAll(entranceList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        int discountMode;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        UserPaidBenefitInfoResponse userPaidBenefitInfoResponse = (UserPaidBenefitInfoResponse) ((C12M5) obj).LIZJ;
        if (userPaidBenefitInfoResponse != null) {
            discountMode = userPaidBenefitInfoResponse.getDiscountMode();
        } else {
            discountMode = 0;
        }
        C297730Bey.h.getClass();
        C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
        if (c297730BeyLIZ != null && (interfaceC1162204ZtZk1 = c297730BeyLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Integer.valueOf(discountMode));
        }
        RxBus.LIZJ().LIZ(new C2035507rS(discountMode));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        IGiftVoteResult it = (IGiftVoteResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getGiftId());
        sb.append(": ");
        sb.append(it.getCount());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        IGiftVoteResult it = (IGiftVoteResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getGiftId());
        sb.append(": ");
        sb.append(it.getCount());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error message == ");
        sb.append(error.getMessage());
        ALogger.e("SoloKtvOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error message == ");
        sb.append(error.getMessage());
        ALogger.e("SoloKtvOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error message == ");
        sb.append(error.getMessage());
        ALogger.e("SoloKtvOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData = (ReplayVideoInfoApi.EpisodeInfoResponseData) response.data;
        ArrayList arrayList = new ArrayList();
        Episode episode = ((ReplayVideoInfoApi.EpisodeInfoResponseData) response.data).b;
        if (episode != null) {
            arrayList.add(episode);
        }
        episodeInfoResponseData.c = arrayList;
        return (ReplayVideoInfoApi.EpisodeInfoResponseData) response.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        boolean z;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TicketData ticketInfo = it.getTicketInfo();
        if (ticketInfo != null && !ticketInfo.isOutOfStore() && ticketInfo.isSelling()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<IGiftExtraWrapper> giftExtras = ((IGiftExtraListModel) it.LIZJ).getGiftExtras();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(giftExtras, 10));
        Iterator<T> it2 = giftExtras.iterator();
        while (it2.hasNext()) {
            arrayList.add(((IGiftExtraWrapper) it2.next()).getDecoded());
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFavorite ;; error message == ");
        sb.append(error.getMessage());
        ALogger.e("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delFavorite ;; error message == ");
        sb.append(error.getMessage());
        ALogger.e("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHighScoreSongList ;; ");
        sb.append(error.getMessage());
        ALogger.e("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<C0A0I> musicInfoList = ((GetChorusOrderedSongListResponse) ((C12M5) obj).LIZJ).getMusicInfoList();
        if (musicInfoList != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initChorusSongList count :");
            sb.append(musicInfoList.size());
            C269310AaE.LIZ("ChorusViewModel", StringBuilderCache.release(sb));
            C307620Buv.f.getClass();
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null) {
                interfaceC1162704ZyAl1.setValue(C0AY2.LIZ(musicInfoList));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C269310AaE.LIZ("ChorusViewModel", "tryPause success");
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            value.aQ(new C0PVI(0), "ChorusViewModel");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChorus failed ");
        sb.append(th.getMessage());
        C269310AaE.LIZ("ChorusWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        ALogger.d("KtvComponentAnchorLogicWidget", "updateRealTimeChorusSwitch success");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(c12m5, (C12M5<KtvComponentSetting>) 153));
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119f32));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(response, (C12M5<KtvComponentSetting>) 164));
        }
        if (Intrinsics.areEqual(((UpdateAudienceAddSongSettingResponse) response.LIZJ).getAudienceSingEnable(), Boolean.TRUE)) {
            ToastUtil.centerToast(R.string.__res_0x7f119dc8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        long j;
        String str;
        TreasureTouchItem treasureTouchItem;
        Map<String, String> map;
        String str2;
        TreasureTouchItem treasureTouchItem2;
        Map<String, String> map2;
        TreasureTouchItem treasureTouchItem3;
        C09W3 c09w3;
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<TreasureTouchItem> list = ((EntranceResult) it.LIZJ).items;
        if (list != null && (treasureTouchItem3 = (TreasureTouchItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (c09w3 = treasureTouchItem3.b) != null) {
            j = c09w3.c;
        } else {
            j = 0;
        }
        String strValueOf = String.valueOf(j);
        List<TreasureTouchItem> list2 = ((EntranceResult) it.LIZJ).items;
        String str3 = "0";
        if (list2 == null || (treasureTouchItem2 = (TreasureTouchItem) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (map2 = treasureTouchItem2.c) == null || (str = map2.get("reward_times")) == null) {
            str = "0";
        }
        List<TreasureTouchItem> list3 = ((EntranceResult) it.LIZJ).items;
        if (list3 != null && (treasureTouchItem = (TreasureTouchItem) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null && (map = treasureTouchItem.c) != null && (str2 = map.get("action_times")) != null) {
            str3 = str2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("count_down", strValueOf);
        linkedHashMap.put("reward_times", str);
        linkedHashMap.put("action_times", str3);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        int i;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        KtvLoggerHelper.LJJJJ(C270760AcZ.LIZLLL(), C270760AcZ.LIZLLL());
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL()) {
            i = R.string.__res_0x7f119df2;
        } else {
            i = R.string.__res_0x7f119df3;
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(it.getContext());
        if (fragmentActivityLIZIZ != null) {
            C1456850nuC c1456850nuC = new C1456850nuC(fragmentActivityLIZIZ, 2);
            c1456850nuC.LJI(i);
            c1456850nuC.LIZIZ(R.string.__res_0x7f119deb);
            c1456850nuC.LJ(R.string.__res_0x7f119414, new DialogInterface.OnClickListener() { // from class: X.0Aag
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    InterfaceC269540Aab interfaceC269540AabLIZJ;
                    InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
                    dialogInterface.dismiss();
                    C650330PWa.n.getClass();
                    C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                    if (c650330PWaLIZ != null && (interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1()) != null) {
                        interfaceC1162704ZyCl1.setValue(new C269780Aaz(0, null, "click", null, null, null, null, null, 250));
                    }
                    C307620Buv.f.getClass();
                    if (C269530Aaa.LIZLLL() && !((Boolean) C0Q6W.Q0.getValue(null, C0Q6W.LIZ[326])).booleanValue() && (interfaceC269540AabLIZJ = C269530Aaa.LIZJ()) != null) {
                        interfaceC269540AabLIZJ.m5(1, ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId());
                    }
                }
            });
            c1456850nuC.LIZJ(R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0AcY
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            });
            c1456850nuC.LJIIIZ();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<KtvMusic> songs = ((KtvPreviewSongsResponse) response.data).getSongs();
        if (songs != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(songs, 10));
            Iterator<T> it = songs.iterator();
            while (it.hasNext()) {
                arrayList.add(new MusicPanel((KtvMusic) it.next(), 0, "冷启推荐", 0 == true ? 1 : 0, MusicPanel.MusicPanelSource.KTV, null, 0 == true ? 1 : 0, 536870870));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        Room room;
        Pair pair = (Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                String string = jsonObjectLIZ.toString();
                feedItem.logPb = string;
                feedItem.pullType = 2;
                int i = feedItem.type;
                if (i == 1 || i == 2) {
                    C0B2E c0b2e = feedItem.item;
                    if ((c0b2e instanceof Room) && (room = (Room) c0b2e) != null) {
                        room.setLog_pb(string);
                        com.bytedance.android.live.base.model.user.User owner = room.getOwner();
                        if (owner != null) {
                            owner.setLogPb(feedItem.logPb);
                        }
                        room.setRequestId(feedItem.resId);
                        room.isFromRecommendCard = feedItem.isRecommendCard;
                        room.liveReason = feedItem.liveReason;
                        room.pullType = feedItem.pullType;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Collection onlineUserList;
        String idString;
        String uid = (String) obj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenterLIZIZ = C0C7S.LIZIZ();
        boolean z = true;
        if (iLinkUserInfoCenterLIZIZ != null && (onlineUserList = iLinkUserInfoCenterLIZIZ.getOnlineUserList()) != null && (!(onlineUserList instanceof Collection) || !onlineUserList.isEmpty())) {
            Iterator it = onlineUserList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, uid)) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        AnchorPromotionGamesData anchorPromotionGamesData;
        Map<String, C2514009mR> map;
        List list;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAo1;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (anchorPromotionGamesData = (AnchorPromotionGamesData) c12m5.LIZJ) != null && (map = anchorPromotionGamesData.d) != null && (list = MapsKt___MapsKt.toList(map)) != null && (!list.isEmpty())) {
            Iterator it = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02CK
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((String) ((kotlin.Pair) t2).getFirst(), (String) ((kotlin.Pair) t3).getFirst());
                }
            }).iterator();
            if (it.hasNext()) {
                C2514009mR c2514009mR = (C2514009mR) ((kotlin.Pair) it.next()).getSecond();
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtAo1 = roomContextLIZLLL.Ao1()) != null) {
                    interfaceC1162204ZtAo1.setValue(String.valueOf(c2514009mR.b));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<MiniAppEntranceCell> list = ((MiniAppSearchEntranceResponse) it.LIZJ).a;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (MiniAppEntranceCell miniAppEntranceCell : list) {
                String str = miniAppEntranceCell.a;
                String str2 = miniAppEntranceCell.b;
                ImageModel imageModel = miniAppEntranceCell.c;
                String str3 = miniAppEntranceCell.e;
                String str4 = miniAppEntranceCell.f;
                List<String> list2 = miniAppEntranceCell.g;
                String str5 = miniAppEntranceCell.h;
                miniAppEntranceCell.getClass();
                arrayList.add(new MiniAppEntranceCell(str, str2, imageModel, -1L, str3, str4, list2, str5));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        Long permissionStatus;
        RoomLifeGrouponInfo roomLifeGrouponInfo2;
        Long aggCardId;
        RoomLifeGrouponInfo roomLifeGrouponInfo3;
        String iconUrl;
        Room room = (Room) obj;
        boolean z = true;
        if (room == null || (roomLifeGrouponInfo = room.lifeGrouponInfo) == null || (permissionStatus = roomLifeGrouponInfo.getPermissionStatus()) == null || permissionStatus.longValue() != 1 || room == null || (roomLifeGrouponInfo2 = room.lifeGrouponInfo) == null || (aggCardId = roomLifeGrouponInfo2.getAggCardId()) == null || aggCardId.longValue() <= 0 || room == null || (roomLifeGrouponInfo3 = room.lifeGrouponInfo) == null || (iconUrl = roomLifeGrouponInfo3.getIconUrl()) == null || iconUrl.length() <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        Long permissionStatus;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        Long aggCardId;
        RoomLifeGrouponInfo roomLifeGrouponInfo2;
        String iconUrl;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RoomLifeGrouponInfo roomLifeGrouponInfo3 = it.lifeGrouponInfo;
        boolean z = true;
        if (roomLifeGrouponInfo3 == null || (permissionStatus = roomLifeGrouponInfo3.getPermissionStatus()) == null || permissionStatus.longValue() != 1 || (roomLifeGrouponInfo = it.lifeGrouponInfo) == null || (aggCardId = roomLifeGrouponInfo.getAggCardId()) == null || aggCardId.longValue() <= 0 || (roomLifeGrouponInfo2 = it.lifeGrouponInfo) == null || (iconUrl = roomLifeGrouponInfo2.getIconUrl()) == null || iconUrl.length() <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        long jIntValue;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Integer> nextLiveData;
        Integer value2;
        C271010Acy setState = (C271010Acy) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.j) != null && (value2 = nextLiveData.getValue()) != null) {
            jIntValue = value2.intValue();
        } else {
            jIntValue = 0;
        }
        return C271010Acy.LIZ(setState, Long.valueOf(jIntValue), null, null, null, null, null, null, null, null, false, 1022);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS357S0000000_5 aFLambdaS357S0000000_5, Object obj) {
        long id;
        IRoom value;
        DATA data = ((C12M5) obj).LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.revenue.starwish.net.GetStarWishSettingResponse");
        GetStarWishSettingResponse getStarWishSettingResponse = (GetStarWishSettingResponse) data;
        C2508109lU c2508109lU = getStarWishSettingResponse.b;
        if (c2508109lU != null) {
            Intrinsics.checkNotNull(c2508109lU);
            if (c2508109lU.g) {
                C2508109lU c2508109lU2 = getStarWishSettingResponse.b;
                Intrinsics.checkNotNull(c2508109lU2);
                long j = c2508109lU2.b;
                C2508109lU c2508109lU3 = getStarWishSettingResponse.b;
                Intrinsics.checkNotNull(c2508109lU3);
                boolean z = c2508109lU3.e;
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    id = value.getId();
                } else {
                    id = 0;
                }
                Observable<C12M5<StarWishOpenResponse>> observableOpenStarWish = ((StarWishApi) LiveClient.get().getService(StarWishApi.class)).openStarWish(id, j, z);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableOpenStarWish.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) get$arr$(27), 8), new AConsumerS93S0100000_5((Function1) AFLambdaS354S0000000_2.get$arr$(30), 8));
            } else {
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                C06XU.LIZ(contextLJI, null, false);
            }
        }
        return Unit.INSTANCE;
    }
}
