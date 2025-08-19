package kotlin.jvm.internal;

import X.AbstractC21633419ej;
import X.C086W;
import X.C0TLP;
import X.C0TLQ;
import X.C0TLS;
import X.C1180380giH;
import X.C1489200okN;
import X.C1879830yuQ;
import X.C1880880yw7;
import X.C1882430yyc;
import X.C1882450yye;
import X.C1897650zNA;
import X.C1897750zNK;
import X.C1898110zNu;
import X.C1898200zO3;
import X.C1898250zO8;
import X.C1898260zO9;
import X.C1900800zSF;
import X.C1903130zW0;
import X.C1903140zW1;
import X.C1906550zbW;
import X.C1908620zer;
import X.C1909630zgU;
import X.C1914680zod;
import X.C1914690zoe;
import X.C1914810zoq;
import X.C1915790zqQ;
import X.C1915800zqR;
import X.C1916020zqn;
import X.C1916030zqo;
import X.C1916570zrg;
import X.C1916580zrh;
import X.C1917470zt8;
import X.C1917600ztL;
import X.C1917650ztQ;
import X.C1918050zu4;
import X.C1G59;
import X.C961470b1C;
import X.InterfaceC1880260yv7;
import X.InterfaceC1881510yx8;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.monitor.ComponentLifecycle;
import com.bytedance.android.ec.core.clientai.feature.cloud.ClientAIFeature;
import com.bytedance.android.ec.core.clientai.feature.cloud.CloudFeatureCenterAPI;
import com.bytedance.android.ec.core.clientai.feature.cloud.UploadFeatureRequest;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.livesdkapi.depend.model.live.ChatGroupExtendData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.data.DitoResponse;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import com.bytedance.ilasdk.jni.Tag;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.tempo2.node.Content;
import com.bytedance.locallife.tempo2.node.Transform;
import com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dito.container.api.DitoContainerApi;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.ui.PageCleaner;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoState;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.memory.MemoryUtils;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcApi;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionMobHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.mob.InfiniVoiceConversionMobHelper;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionRecommend;
import com.ss.android.ugc.aweme.trade.goods.img.GoodsDetailImagePreloader;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapWithDefaultKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class AFLambdaS395S0000000_37 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(138);
    public final int $t;

    public static AFLambdaS395S0000000_37 get$arr$(int i) {
        AFLambdaS395S0000000_37 aFLambdaS395S0000000_37 = (AFLambdaS395S0000000_37) arr$.get(i);
        if (aFLambdaS395S0000000_37 != null) {
            return aFLambdaS395S0000000_37;
        }
        arr$.compareAndSet(i, null, new AFLambdaS395S0000000_37(i));
        return (AFLambdaS395S0000000_37) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS395S0000000_37(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Boolean.valueOf(obj instanceof RelationPoiCommonItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        DrawableCompat.wrap((Drawable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Boolean.valueOf(obj instanceof PoiUgcFeedItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C086W)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof LinkedTreeMap)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) VoiceConversionMobHelper.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897650zNA postState = (C1897650zNA) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897650zNA.LIZ(postState, null, false, true, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897650zNA postState = (C1897650zNA) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897650zNA.LIZ(postState, null, true, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897650zNA postState = (C1897650zNA) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897650zNA.LIZ(postState, null, true, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897650zNA postState = (C1897650zNA) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897650zNA.LIZ(postState, null, true, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897650zNA postState = (C1897650zNA) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897650zNA.LIZ(postState, null, true, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897750zNK postState = (C1897750zNK) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897750zNK.LIZ(postState, false, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897750zNK setState = (C1897750zNK) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1897750zNK.LIZ(setState, false, false, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1897750zNK postState = (C1897750zNK) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1897750zNK.LIZ(postState, true, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) InfiniVoiceConversionMobHelper.LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        ComponentLifecycle it = (ComponentLifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        ComponentLifecycle it = (ComponentLifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        InterfaceC1881510yx8 it = (InterfaceC1881510yx8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        InterfaceC1881510yx8 it = (InterfaceC1881510yx8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setEnableVsyncAlignedMessageLoop(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1914680zod it = (C1914680zod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Intrinsics.checkNotNullParameter((C1917650ztQ) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1914680zod it = (C1914680zod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        PropertyValuesHolder receiver = (PropertyValuesHolder) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Intrinsics.checkNotNullParameter((TempoUnit) obj, "<anonymous parameter 0>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Intrinsics.checkNotNullParameter((com.bytedance.ies.ugc.aweme.evil.yoga.ext.TempoUnit) obj, "<anonymous parameter 0>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Intrinsics.checkNotNullParameter((C1917600ztL) obj, "<anonymous parameter 0>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcKeyboardMonitor");
        slcLogBuilder.setMsg("invoke SlcKeyboardMonitor#onKeyboardHide");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Intrinsics.checkNotNullParameter((PropertyValuesHolder) obj, "$this$null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Intrinsics.checkNotNullParameter((com.bytedance.locallife.tempo2.widget.TempoUnit) obj, "<anonymous parameter 0>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        InterfaceC1880260yv7 it = (InterfaceC1880260yv7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1879830yuQ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcKeyboardMonitor");
        slcLogBuilder.setMsg("invoke SlcKeyboardMonitor#onKeyboardShow");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom("poi_map");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcAnimation");
        slcLogBuilder.setMsg("animation scale动画：start == end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        FrescoHelper.bindDrawableResource((RemoteImageView) obj, R.drawable.__res_0x7f08142f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        FrescoHelper.bindDrawableResource((RemoteImageView) obj, R.drawable.__res_0x7f08146a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcAnimation");
        slcLogBuilder.setMsg("transition scale动画：start == end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof LinkedTreeMap)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcAnimation");
        slcLogBuilder.setMsg("transition动画：start == end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1882450yye) {
            return ((C1882450yye) it).LIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1882450yye) {
            return ((C1882450yye) it).LIZ;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom("poi_map");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom("bottom_lynx");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom("bottom_lynx");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        slcLogBuilder.setMsg("preCreateTemplateView");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        CubeInitConfig updateCubeInitConfig = (CubeInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateCubeInitConfig, "$this$updateCubeInitConfig");
        updateCubeInitConfig.setEnterFrom("poi_inner_detail_body");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C086W)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof LinkedTreeMap)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C1908620zer)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C1908620zer)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZIZ("UpdateDownloadStatus", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof LinkedTreeMap) && !(obj instanceof C1908620zer)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZIZ("UpdateDownloadStatus", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1898110zNu postState = (C1898110zNu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898110zNu.LIZ(postState, false, null, null, null, null, null, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1898110zNu postState = (C1898110zNu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898110zNu.LIZ(postState, false, null, null, null, null, null, null, "", NitaOptAB.OPEN_ALL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1898110zNu postState = (C1898110zNu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898110zNu.LIZ(postState, true, null, null, null, null, null, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1898260zO9 postState = (C1898260zO9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898260zO9.LIZ(postState, false, null, null, null, null, true, null, 191);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1898200zO3 postState = (C1898200zO3) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.LJ.getClass();
        return C1898200zO3.LIZ(postState, null, null, true, new C961470b1C(7), 39);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1898250zO8 postState = (C1898250zO8) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1898250zO8.LIZ(postState, false, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, true, null, 3067);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append((Throwable) obj);
        GameCPLogger.LIZIZ("UpdateDownloadStatus", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        GameCPLogger.LIZIZ("AnchorFloatBallTask", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916580zrh goodsDetailEntity = (C1916580zrh) obj;
        Intrinsics.checkNotNullParameter(goodsDetailEntity, "goodsDetailEntity");
        C1914680zod c1914680zod = goodsDetailEntity.LIZLLL;
        return new C1914680zod(c1914680zod.LIZ, c1914680zod.LIZIZ, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916580zrh goodsDetailEntity = (C1916580zrh) obj;
        Intrinsics.checkNotNullParameter(goodsDetailEntity, "goodsDetailEntity");
        C1914680zod c1914680zod = goodsDetailEntity.LIZLLL;
        return new C1914680zod(c1914680zod.LIZ, c1914680zod.LIZIZ, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        CubeConfig getCachedOrCreateLynxDelegate = (CubeConfig) obj;
        Intrinsics.checkNotNullParameter(getCachedOrCreateLynxDelegate, "$this$getCachedOrCreateLynxDelegate");
        getCachedOrCreateLynxDelegate.getLynxInitConfig().setThreadStrategy(ThreadStrategyForRendering.ALL_ON_UI.id());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGoodsDetailModuleInfo api failed,throwable:");
        sb.append(Log.getStackTraceString((Throwable) obj));
        GoodsDetailImagePreloader.Companion.LIZJ(StringBuilderCache.release(sb), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAnchorFloatBallData error: ");
        sb.append(((Throwable) obj).getMessage());
        GameCPLogger.LIZIZ("AnchorFloatBallTask", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAnchorFloatBallData error: ");
        sb.append(((Throwable) obj).getMessage());
        GameCPLogger.LIZIZ("AnchorFloatBallTask", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        GameCPLogger.LIZIZ("NewBetaDownloadPcEffect", String.valueOf(((Throwable) obj).getMessage()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        SlcLogBuilder e = (SlcLogBuilder) obj;
        Intrinsics.checkNotNullParameter(e, "$this$e");
        e.setTag("SlcWarmUpTemplateProvider");
        e.setMsg("url 解析失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEmpty()) {
            return (CXStickPointMusic) CollectionsKt___CollectionsKt.random(it, Random.Default);
        }
        throw new IllegalStateException("getHotMusicList return empty list");
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        String str;
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        boolean zLIZ = C1918050zu4.LIZ();
        if (zLIZ) {
            str = "poi_all_default_lynx_group";
        } else {
            str = "poi_detail_lynx_group";
        }
        updateLynxInitConfig.setGroupName(str);
        updateLynxInitConfig.setShareGroup(zLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916020zqn getOrPutComponentTimingInfo = (C1916020zqn) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJIIIZ(Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916020zqn getOrPutComponentTimingInfo = (C1916020zqn) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJFF(Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916020zqn getOrPutComponentTimingInfo = (C1916020zqn) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJ(C1915800zqR.LIZ(getOrPutComponentTimingInfo.LIZ(), Long.valueOf(System.currentTimeMillis())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916570zrg goodsDetailEntity = (C1916570zrg) obj;
        Intrinsics.checkNotNullParameter(goodsDetailEntity, "goodsDetailEntity");
        C1914690zoe c1914690zoe = goodsDetailEntity.LJ;
        return new C1914690zoe(c1914690zoe.LIZ, c1914690zoe.LIZIZ, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        String monitorId = (String) obj;
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        C1489200okN.LIZ.getClass();
        C1489200okN.LIZIZ = monitorId;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.CubeConfig getCachedOrCreateLynxDelegate = (com.bytedance.locallife.cube.api.config.CubeConfig) obj;
        Intrinsics.checkNotNullParameter(getCachedOrCreateLynxDelegate, "$this$getCachedOrCreateLynxDelegate");
        getCachedOrCreateLynxDelegate.getLynxInitConfig().setThreadStrategy(ThreadStrategyForRendering.ALL_ON_UI.id());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("rawData", "")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        String str;
        com.bytedance.locallife.cube.api.config.LynxInitConfig updateLynxInitConfig = (com.bytedance.locallife.cube.api.config.LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        boolean zLIZIZ = HostServiceUtilsKt.LJJIJIIJI().LIZIZ();
        if (zLIZIZ) {
            str = "poi_all_default_lynx_group";
        } else {
            str = "poi_detail_lynx_group";
        }
        updateLynxInitConfig.setGroupName(str);
        updateLynxInitConfig.setShareGroup(zLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.LynxInitConfig updateLynxInitConfig = (com.bytedance.locallife.cube.api.config.LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setLynxModuleMap(C1909630zgU.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        com.bytedance.locallife.cube.api.config.LynxInitConfig updateLynxInitConfig = (com.bytedance.locallife.cube.api.config.LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setLynxModuleMap(C1909630zgU.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "$this$null");
        imageView.setImageResource(R.drawable.__res_0x7f084d9d);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1906550zbW) it.getValue()).LIZJ().LIZLLL() == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        DitoPage ditoPage;
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoResponse ditoResponse = (DitoResponse) it.body();
        Map map = null;
        if (ditoResponse != null) {
            ditoPage = ditoResponse.getDitoPage();
        } else {
            ditoPage = null;
        }
        return new C1914680zod(ditoPage, map, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916030zqo getOrPutComponentTimingInfo = (C1916030zqo) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJIIIZ(Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916030zqo getOrPutComponentTimingInfo = (C1916030zqo) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJFF(Long.valueOf(System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1916030zqo getOrPutComponentTimingInfo = (C1916030zqo) obj;
        Intrinsics.checkNotNullParameter(getOrPutComponentTimingInfo, "$this$getOrPutComponentTimingInfo");
        getOrPutComponentTimingInfo.LJ(C1915790zqQ.LIZ(getOrPutComponentTimingInfo.LIZ(), Long.valueOf(System.currentTimeMillis())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setLynxModuleMap(C1914810zoq.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setLynxModuleMap(C1914810zoq.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setThreadStrategy(ThreadStrategyForRendering.ALL_ON_UI.id());
        updateLynxInitConfig.setLynxModuleMap(C1914810zoq.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setCodeCacheSourceUrl("lynxview://poi_lynx_poi_detail_shelf/list_card_v3/template.js");
        updateLynxInitConfig.setLynxModuleMap(C1914810zoq.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setThreadStrategy(ThreadStrategyForRendering.ALL_ON_UI.id());
        updateLynxInitConfig.setLynxModuleMap(C1914810zoq.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        AVMusic aVMusic = (AVMusic) pair.getFirst();
        return TuplesKt.to(C1900800zSF.LIZ(aVMusic), pair.getSecond());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        PageCleaner pageCleaner = PageCleaner.LIZ;
        ((MemoryUtils) PageCleaner.LIZLLL.getValue()).LIZ(Aweme.class, o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        PageCleaner pageCleaner = PageCleaner.LIZ;
        ((MemoryUtils) PageCleaner.LIZLLL.getValue()).LIZ(C1180380giH.class, o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        PageCleaner pageCleaner = PageCleaner.LIZ;
        ((MemoryUtils) PageCleaner.LIZLLL.getValue()).LIZ(AbstractC21633419ej.class, o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object o) {
        Intrinsics.checkNotNullParameter(o, "o");
        PageCleaner pageCleaner = PageCleaner.LIZ;
        ((MemoryUtils) PageCleaner.LIZLLL.getValue()).LIZ(UrlModel.class, o);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LivePendantInfoState setState = (LivePendantInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.chatGroupExtendData, false, setState.needAnim, setState.preViewEnd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LivePendantInfoState setState = (LivePendantInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new ChatGroupExtendData(), false, false, setState.preViewEnd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LivePendantInfoState setState = (LivePendantInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.chatGroupExtendData, setState.canShow, setState.needAnim, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LivePendantInfoState setState = (LivePendantInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.chatGroupExtendData, false, setState.needAnim, setState.preViewEnd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C1908620zer) && !(obj instanceof C086W)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C0TLS) {
            return new C1882430yyc(it, 2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C0TLP) {
            return new C1882430yyc(it, 2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C0TLS) {
            return new C1882430yyc(it, 2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C0TLQ) {
            return new C1882430yyc(it, 2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        updateLynxInitConfig.setThreadStrategy(ThreadStrategyForRendering.ALL_ON_UI.id());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof LinkedTreeMap) && !(obj instanceof C1908620zer)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        boolean z;
        if (!(obj instanceof PoiUgcFeedItem) && !(obj instanceof C1908620zer) && !(obj instanceof C086W)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        ShootPositionRecommend.ShootPositionRecommendResponse response = (ShootPositionRecommend.ShootPositionRecommendResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<ShootPositionRecommend.ShootPositionRecommendSample> list = response.positionList;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ShootPositionCommon.ShootPosition shootPosition = ((ShootPositionRecommend.ShootPositionRecommendSample) it.next()).shootPosition;
                if (shootPosition != null) {
                    arrayList.add(shootPosition);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Integer numValueOf;
        String strLIZIZ;
        DitoPage ditoPageLIZLLL;
        SsResponse originResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        C1903140zW1 c1903140zW1 = (C1903140zW1) originResponse.body();
        String strLIZJ = null;
        if (c1903140zW1 != null) {
            numValueOf = Integer.valueOf(c1903140zW1.LIZ());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (c1903140zW1 != null) {
            strLIZIZ = c1903140zW1.LIZIZ();
            ditoPageLIZLLL = c1903140zW1.LIZLLL();
        } else {
            strLIZIZ = null;
            ditoPageLIZLLL = null;
        }
        C1914680zod c1914680zodLIZ = C1917470zt8.LIZ(originResponse, ditoPageLIZLLL);
        if (c1903140zW1 != null) {
            strLIZJ = c1903140zW1.LIZJ();
        }
        return new C1916580zrh(strValueOf, strLIZIZ, strLIZJ, c1914680zodLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        String str;
        LynxInitConfig updateLynxInitConfig = (LynxInitConfig) obj;
        Intrinsics.checkNotNullParameter(updateLynxInitConfig, "$this$updateLynxInitConfig");
        boolean zLIZ = C1918050zu4.LIZ();
        if (zLIZ) {
            str = "poi_all_default_lynx_group";
        } else {
            str = "poi_detail_lynx_group";
        }
        updateLynxInitConfig.setGroupName(str);
        updateLynxInitConfig.setShareGroup(zLIZ);
        updateLynxInitConfig.setThreadStrategy(ThreadStrategyForRendering.MULTI_THREADS.id());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        JSONObject transformsJsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(transformsJsonObject, "transformsJsonObject");
        return new Transform(transformsJsonObject.optString("rotate"), transformsJsonObject.optString("rotate-x"), transformsJsonObject.optString("rotate-y"), transformsJsonObject.optString("scale-x"), transformsJsonObject.optString("scale-y"), transformsJsonObject.optString("translate-x"), transformsJsonObject.optString("translate-y"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        List listLJFF;
        JSONObject contentJsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(contentJsonObject, "contentJsonObject");
        double dOptDouble = contentJsonObject.optDouble("key-time");
        double dOptDouble2 = contentJsonObject.optDouble("opacity");
        String strOptString = contentJsonObject.optString("animation-timing-function");
        String strOptString2 = contentJsonObject.optString("background-color");
        JSONArray jSONArrayOptJSONArray = contentJsonObject.optJSONArray("transforms");
        if (jSONArrayOptJSONArray != null) {
            listLJFF = ProtoTreeTaskKt.LJFF(jSONArrayOptJSONArray, get$arr$(44));
        } else {
            listLJFF = null;
        }
        return new Content(strOptString2, strOptString, dOptDouble, dOptDouble2, listLJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            arrayList.add(C1900800zSF.LIZ((AVMusic) it2.next()));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Tag tag = (Tag) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(tag.getTag_id_());
        sb.append(" name:");
        sb.append(tag.getTag_name_());
        sb.append(" type:");
        sb.append(tag.getType_());
        sb.append(" prob:");
        sb.append(tag.getTag_prob_());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        DitoPage ditoPage;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        String str;
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DitoUgcApi.DitoResponse ditoResponse = (DitoUgcApi.DitoResponse) it.body();
        if (ditoResponse != null) {
            DitoPage ditoPage2 = ditoResponse.getDitoPage();
            if (ditoPage2 != null && (pageInfo = ditoPage2.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                BaseResponse.ServerTimeExtra serverTimeExtra = ditoResponse.extra;
                if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                    str = "";
                }
                data.put("extraLogId", str);
            }
            ditoPage = ditoResponse.getDitoPage();
        } else {
            ditoPage = null;
        }
        return C1917470zt8.LIZ(it, ditoPage);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) throws JSONException {
        List<ClientAIFeature> list = (List) obj;
        Intrinsics.checkNotNull(list);
        for (ClientAIFeature clientAIFeature : list) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload features[APPLOG] feature = ");
            sb.append(clientAIFeature);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", clientAIFeature.getName());
            jSONObject.put("features", clientAIFeature.getFeatures());
            jSONObject.put("version", clientAIFeature.getVersion());
            eCEventService.logV3("ecom_client_ai_features", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        List parsedFeatures = (List) obj;
        Intrinsics.checkNotNullParameter(parsedFeatures, "parsedFeatures");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload features[SERVER] parsedFeatures = ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(parsedFeatures, null, null, null, 0, null, null, 63, null));
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (!parsedFeatures.isEmpty()) {
            CloudFeatureCenterAPI.LIZ.getClass();
            return CloudFeatureCenterAPI.Companion.LIZIZ.getValue().uploadFeature(new UploadFeatureRequest(ECUserService.INSTANCE.getCurrentUserId(), CollectionsKt___CollectionsKt.toList(parsedFeatures)));
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0yw6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C1880880yw7> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ECApiData eCApiData = new ECApiData() { // from class: X.0yw7
                };
                eCApiData.statusCode = -100;
                eCApiData.statusMessage = "try to upload empty feature list!";
                it.onNext(eCApiData);
                it.onComplete();
            }
        });
        Intrinsics.checkNotNull(observableCreate);
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        C1880880yw7 c1880880yw7 = (C1880880yw7) obj;
        if (c1880880yw7.statusCode == 0) {
            ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager").d("upload features[SERVER] success");
        } else {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload features[SERVER] failed, code = ");
            sb.append(c1880880yw7.statusCode);
            sb.append(", msg = ");
            sb.append(c1880880yw7.statusMessage);
            sb.append(", logId = ");
            sb.append(c1880880yw7.getLogId());
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        DitoPage ditoPage;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        String str;
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Gson gson = new Gson();
        BaseResponse baseResponse = (BaseResponse) it.body();
        Object ditoPage2 = ((DitoContainerApi.DitoResponse) it.body()).getDitoPage();
        if (ditoPage2 instanceof String) {
            ditoPage = (DitoPage) GsonProtectorUtils.fromJson(gson, (String) ditoPage2, DitoPage.class);
        } else if (ditoPage2 instanceof Map) {
            ditoPage = (DitoPage) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, ditoPage2), DitoPage.class);
        } else {
            ditoPage = null;
            return C1917470zt8.LIZ(it, ditoPage);
        }
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
            BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
            if (serverTimeExtra == null || (str = serverTimeExtra.logid) == null) {
                str = "";
            }
            data.put("extraLogId", str);
        }
        return C1917470zt8.LIZ(it, ditoPage);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Integer numValueOf;
        String strLIZIZ;
        DitoPage ditoPageLIZLLL;
        SsResponse originResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        C1903140zW1 c1903140zW1 = (C1903140zW1) originResponse.body();
        String strLIZJ = null;
        if (c1903140zW1 != null) {
            numValueOf = Integer.valueOf(c1903140zW1.LIZ());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (c1903140zW1 != null) {
            strLIZIZ = c1903140zW1.LIZIZ();
            ditoPageLIZLLL = c1903140zW1.LIZLLL();
        } else {
            strLIZIZ = null;
            ditoPageLIZLLL = null;
        }
        List<Header> listHeaders = originResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10)), 16));
        for (Header header : listHeaders) {
            Pair pair = TuplesKt.to(header.getName(), header.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        C1914680zod c1914680zod = new C1914680zod(ditoPageLIZLLL, linkedHashMap, 4);
        if (c1903140zW1 != null) {
            strLIZJ = c1903140zW1.LIZJ();
        }
        return new C1916580zrh(strValueOf, strLIZIZ, strLIZJ, c1914680zod);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Integer numValueOf;
        String strLIZIZ;
        DitoPage ditoPageLIZLLL;
        SsResponse originResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        C1903140zW1 c1903140zW1 = (C1903140zW1) originResponse.body();
        String strLIZJ = null;
        if (c1903140zW1 != null) {
            numValueOf = Integer.valueOf(c1903140zW1.LIZ());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (c1903140zW1 != null) {
            strLIZIZ = c1903140zW1.LIZIZ();
            ditoPageLIZLLL = c1903140zW1.LIZLLL();
        } else {
            strLIZIZ = null;
            ditoPageLIZLLL = null;
        }
        List<Header> listHeaders = originResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10)), 16));
        for (Header header : listHeaders) {
            Pair pair = TuplesKt.to(header.getName(), header.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        C1914680zod c1914680zod = new C1914680zod(ditoPageLIZLLL, linkedHashMap, 4);
        if (c1903140zW1 != null) {
            strLIZJ = c1903140zW1.LIZJ();
        }
        return new C1916580zrh(strValueOf, strLIZIZ, strLIZJ, c1914680zod);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) {
        Integer numValueOf;
        String strLIZIZ;
        com.bytedance.locallife.dito.data.DitoPage ditoPageLIZLLL;
        SsResponse originResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        C1903130zW0 c1903130zW0 = (C1903130zW0) originResponse.body();
        String strLIZJ = null;
        if (c1903130zW0 != null) {
            numValueOf = Integer.valueOf(c1903130zW0.LIZ());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (c1903130zW0 != null) {
            strLIZIZ = c1903130zW0.LIZIZ();
            ditoPageLIZLLL = c1903130zW0.LIZLLL();
        } else {
            strLIZIZ = null;
            ditoPageLIZLLL = null;
        }
        List<Header> listHeaders = originResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10)), 16));
        for (Header header : listHeaders) {
            Pair pair = TuplesKt.to(header.getName(), header.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        C1914690zoe c1914690zoe = new C1914690zoe(ditoPageLIZLLL, linkedHashMap, 4);
        if (c1903130zW0 != null) {
            strLIZJ = c1903130zW0.LIZJ();
        }
        return new C1916570zrg(strValueOf, strLIZIZ, strLIZJ, c1914690zoe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) throws JSONException {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("component_page", ToolsLogBusiness.InfiniBusinessRoot.LIZIZ.getValue());
            jSONObject2.put("component_count", it.entrySet().size());
            long jLongValue = 0;
            for (Map.Entry entry : it.entrySet()) {
                Map mapWithDefault = MapsKt__MapWithDefaultKt.withDefault((Map) entry.getValue(), get$arr$(122));
                ComponentLifecycle componentLifecycle = ComponentLifecycle.ON_CREATE;
                long jLongValue2 = ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle)).longValue();
                if (jLongValue2 > 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((Class) entry.getKey()).getSimpleName());
                    sb.append(" - ON_CREATE");
                    jSONObject.put(StringBuilderCache.release(sb), jLongValue2);
                }
                ComponentLifecycle componentLifecycle2 = ComponentLifecycle.ON_START;
                long jLongValue3 = ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle2)).longValue();
                if (jLongValue3 > 3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((Class) entry.getKey()).getSimpleName());
                    sb2.append(" - ON_START");
                    jSONObject.put(StringBuilderCache.release(sb2), jLongValue3);
                }
                ComponentLifecycle componentLifecycle3 = ComponentLifecycle.ON_RESUME;
                long jLongValue4 = ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle3)).longValue();
                if (jLongValue4 > 3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(((Class) entry.getKey()).getSimpleName());
                    sb3.append(" - ON_RESUME");
                    jSONObject.put(StringBuilderCache.release(sb3), jLongValue4);
                }
                jLongValue += ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle)).longValue() + ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle2)).longValue() + ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle3)).longValue();
            }
            jSONObject2.put("total", jLongValue);
            jSONObject2.put("warning", jSONObject);
            ToolsLogBusiness.InfiniBusinessRoot infiniBusinessRoot = ToolsLogBusiness.InfiniBusinessRoot.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Components Performance ");
            sb4.append(jSONObject2);
            C1G59.LJIILIIL(infiniBusinessRoot, StringBuilderCache.release(sb4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.InfiniBusinessRootComponent$initComponentsPerformanceMonitor$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS395S0000000_37 aFLambdaS395S0000000_37, Object obj) throws JSONException {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("component_page", ToolsLogBusiness.InfiniBusinessRoot.LIZIZ.getValue());
            jSONObject2.put("component_count", it.entrySet().size());
            long jLongValue = 0;
            for (Map.Entry entry : it.entrySet()) {
                Map mapWithDefault = MapsKt__MapWithDefaultKt.withDefault((Map) entry.getValue(), get$arr$(124));
                ComponentLifecycle componentLifecycle = ComponentLifecycle.ON_CREATE;
                long jLongValue2 = ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle)).longValue();
                if (jLongValue2 > 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((Class) entry.getKey()).getSimpleName());
                    sb.append(" - ON_CREATE");
                    jSONObject.put(StringBuilderCache.release(sb), jLongValue2);
                }
                ComponentLifecycle componentLifecycle2 = ComponentLifecycle.ON_START;
                long jLongValue3 = ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle2)).longValue();
                if (jLongValue3 > 3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((Class) entry.getKey()).getSimpleName());
                    sb2.append(" - ON_START");
                    jSONObject.put(StringBuilderCache.release(sb2), jLongValue3);
                }
                ComponentLifecycle componentLifecycle3 = ComponentLifecycle.ON_RESUME;
                long jLongValue4 = ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle3)).longValue();
                if (jLongValue4 > 3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(((Class) entry.getKey()).getSimpleName());
                    sb3.append(" - ON_RESUME");
                    jSONObject.put(StringBuilderCache.release(sb3), jLongValue4);
                }
                jLongValue += ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle)).longValue() + ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle2)).longValue() + ((Number) MapsKt__MapsKt.getValue(mapWithDefault, componentLifecycle3)).longValue();
            }
            jSONObject2.put("total", jLongValue);
            jSONObject2.put("warning", jSONObject);
            ToolsLogBusiness.InfiniBusinessRoot infiniBusinessRoot = ToolsLogBusiness.InfiniBusinessRoot.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Components Performance ");
            sb4.append(jSONObject2);
            C1G59.LJIILIIL(infiniBusinessRoot, StringBuilderCache.release(sb4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.SolidInfiniBusinessRootComponent$initComponentsPerformanceMonitor$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
