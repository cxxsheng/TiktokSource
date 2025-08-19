package kotlin.jvm.internal;

import X.AbstractC1506330pC0;
import X.C01LP;
import X.C1031550cqE;
import X.C1031600cqJ;
import X.C116G;
import X.C1280400jJb;
import X.C1449140nhl;
import X.C1449150nhm;
import X.C1482780oa1;
import X.C1482800oa3;
import X.C1489920olX;
import X.C1501310p3u;
import X.C1501690p4W;
import X.C1501710p4Y;
import X.C1504570p9A;
import X.C1505640pAt;
import X.C1512000pL9;
import X.C1512030pLC;
import X.C1514590pPK;
import X.C1517420pTt;
import X.C1521500paT;
import X.C1521510paU;
import X.C1523700pe1;
import X.C1524160pel;
import X.C1524390pf8;
import X.C1524510pfK;
import X.C1524950pg2;
import X.C1528520pln;
import X.C1528750pmA;
import X.C1531870prC;
import X.C1532320prv;
import X.C1534870pw2;
import X.C1550060qKX;
import X.C1551290qMW;
import X.C1553310qPm;
import X.C1553370qPs;
import X.C1558280qXn;
import X.C1559990qaY;
import X.C1560300qb3;
import X.C1560310qb4;
import X.C1560670qbe;
import X.C1560830qbu;
import X.C1560840qbv;
import X.C1569840qqR;
import X.C1571190qsc;
import X.C1572910qvO;
import X.C1743160vLz;
import X.C1837540xoD;
import X.C1837550xoE;
import X.C1837560xoF;
import X.C1837590xoI;
import X.C1837600xoJ;
import X.C1906790zbu;
import X.C20707415tl;
import X.C2339711GbW;
import X.C345870DaQ;
import X.C607202Ih;
import X.C809270Vi6;
import X.C814120Vpv;
import X.C951690alQ;
import X.C959550ay6;
import X.InterfaceC1429040nBL;
import X.InterfaceC1512310pLe;
import X.InterfaceC1520760pZH;
import X.InterfaceC1544980qCL;
import Y.ACListenerS569S0100000_51;
import Y.ACallableS418S0100000_31;
import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.business.latch.AnnieBusinessLatchMonitorImpl;
import com.bytedance.android.annie.lynx.service.latch.LatchMonitorImpl;
import com.bytedance.android.annie.lynx.service.latch.LatchPrefetchProcessorHolder;
import com.bytedance.android.annie.lynx.service.latch.LatchServiceImpl$latch$2$1$1;
import com.bytedance.android.annie.lynx.service.latch.PrefetchContentLoaderImpl;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.StateMethodFinder;
import com.bytedance.android.gamecp.base.network.annotation.MonitorTimeCost;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.RequestExecutor;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.argus.strategy.ArgusTTMStrategyManagerWrapper;
import com.bytedance.ies.argus.strategy.GlobalStrategyManager;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadUriListener;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.ugc.aweme.evil.annotation.CallFromDsl;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.iesgurd.core.ReportNode;
import com.bytedance.iesgurd.model.ApiResponse;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.iesgurd.settings.SettingsExtra;
import com.bytedance.locallife.host.tempo.plugin.PoiTempoPreloadPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.AccessLayerStringField;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.bullet.bridge.framework.RecordParamMethod;
import com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod;
import com.ss.android.ugc.aweme.bullet.bridge.im.OpenConversationMethod;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.components.video.playbox.DeclarativeVideoPlayBox;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.SendImMessageMethod;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.svsimpl.initialize.DefaultXResourceLoader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AFLambdaS389S0000000_31 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(114);
    public final int $t;

    public static AFLambdaS389S0000000_31 get$arr$(int i) {
        AFLambdaS389S0000000_31 aFLambdaS389S0000000_31 = (AFLambdaS389S0000000_31) arr$.get(i);
        if (aFLambdaS389S0000000_31 != null) {
            return aFLambdaS389S0000000_31;
        }
        arr$.compareAndSet(i, null, new AFLambdaS389S0000000_31(i));
        return (AFLambdaS389S0000000_31) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS389S0000000_31(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return "异形卡模版订阅卡副标题";
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return Boolean.valueOf(obj instanceof PoiAwemeFeedResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return Boolean.valueOf(obj instanceof MonitorTimeCost);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1569840qqR noName_0 = (C1569840qqR) obj;
        Intrinsics.checkNotNullParameter(noName_0, "$noName_0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) throws JSONException {
        ((JSONObject) obj).put("jsb_name", "getBcmChainV2");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNull(map);
        C2339711GbW.LIZ(null, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1489920olX it = (C1489920olX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZJ = it.LIZJ();
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1743160vLz(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1743160vLz(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1743160vLz(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1743160vLz(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DeclarativeVideoPlayBox(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        C1531870prC.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        return ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LJLIIL((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ICJContextProvider it = (ICJContextProvider) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        LokiComponentData it = (LokiComponentData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComponentId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Intrinsics.checkNotNullParameter((C1534870pw2) obj, "$this$null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Intrinsics.checkNotNullParameter((LynxEnv) obj, "$this$null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams _params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(_params, "_params");
        _params.LJIILLIIL = NetWorker.TTNet;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams _params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(_params, "_params");
        _params.LJIILLIIL = NetWorker.TTNet;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        InterfaceC1520760pZH it = (InterfaceC1520760pZH) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.name();
        return "cjpay";
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = new DeclarativeVideoPlayBoxViewBaseImpl((Context) obj);
        declarativeVideoPlayBoxViewBaseImpl.setResourceLoader(new LuckyCatXResourceLoader());
        return declarativeVideoPlayBoxViewBaseImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ALog.e("RelatedVideoServiceImpl", "preload failed", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ALog.e("RelatedVideoServiceImpl", "preload client ai failed", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        final ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new AbstractC1506330pC0(p) { // from class: X.1Gy0
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(p);
                Intrinsics.checkNotNullParameter(p, "contextProviderFactory");
                this.a = "showModal";
            }

            /* JADX WARN: Type inference failed for: r5v0, types: [X.1Gy1] */
            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                String strLIZIZ;
                String strLIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                if (getContext() == null) {
                    iReturn.onFailed(0, "context is null");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                ?? r5 = new Object() { // from class: X.1Gy1
                    public static final /* synthetic */ int LJFF = 0;

                    @SerializedName(MiPushMessage.KEY_TITLE)
                    public String LIZ;

                    @SerializedName(MiPushMessage.KEY_CONTENT)
                    public String LIZIZ;

                    @SerializedName("confirmText")
                    public String LIZJ;

                    @SerializedName("showCancel")
                    public boolean LIZLLL;

                    @SerializedName("cancelText")
                    public String LJ;

                    public final String LIZ() {
                        return this.LJ;
                    }

                    public final String LIZIZ() {
                        return this.LIZJ;
                    }

                    public final String LIZJ() {
                        return this.LIZIZ;
                    }

                    public final boolean LIZLLL() {
                        return this.LIZLLL;
                    }

                    public final String LJ() {
                        return this.LIZ;
                    }

                    public final void LJFF(String str) {
                        this.LJ = str;
                    }

                    public final void LJI(String str) {
                        this.LIZJ = str;
                    }

                    public final void LJII(String str) {
                        this.LIZIZ = str;
                    }

                    public final void LJIIIIZZ(boolean z) {
                        this.LIZLLL = z;
                    }

                    public final void LJIIIZ(String str) {
                        this.LIZ = str;
                    }
                };
                r5.LJIIIZ(params.optString(MiPushMessage.KEY_TITLE));
                r5.LJII(params.optString(MiPushMessage.KEY_CONTENT));
                r5.LJI(params.optString("confirmText"));
                r5.LJIIIIZZ(params.optBoolean("showCancel"));
                r5.LJFF(params.optString("cancelText"));
                if (!TextUtils.isEmpty(r5.LIZJ())) {
                    builder.setMessage(r5.LIZJ());
                }
                if (!TextUtils.isEmpty(r5.LJ())) {
                    View viewInflate = LayoutInflater.from(builder.getContext()).inflate(R.layout.__res_0x7f0d0243, (ViewGroup) null);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ai4)).setText(r5.LJ());
                    builder.setCustomTitle(viewInflate);
                }
                if (TextUtils.isEmpty(r5.LIZIZ())) {
                    strLIZIZ = "确定";
                } else {
                    strLIZIZ = r5.LIZIZ();
                }
                builder.setPositiveButton(strLIZIZ, new ACListenerS569S0100000_51(iReturn, 19));
                if (r5.LIZLLL()) {
                    if (TextUtils.isEmpty(r5.LIZ())) {
                        strLIZ = "取消";
                    } else {
                        strLIZ = r5.LIZ();
                    }
                    builder.setNegativeButton(strLIZ, new ACListenerS569S0100000_51(iReturn, 20));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.setCancelable(false).create());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new C1553310qPm(p);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new C1553370qPs(p);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        final ContextProviderFactory p = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(p, "p");
        return new AbstractC1506330pC0(p) { // from class: X.0qPv
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(p);
                Intrinsics.checkNotNullParameter(p, "contextProviderFactory");
                this.a = "updateLynxViewWithHeight";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                InterfaceC1553410qPw interfaceC1553410qPw = (InterfaceC1553410qPw) getContextProviderFactory().provideInstance(InterfaceC1553410qPw.class);
                if (interfaceC1553410qPw != null) {
                    interfaceC1553410qPw.LIZ(params);
                    iReturn.onSuccess(null);
                } else {
                    iReturn.onFailed(0, "no receiver");
                }
                iReturn.onSuccess(null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        final ContextProviderFactory it = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new BaseBridgeMethod(it) { // from class: X.0pGj
            public final String a;

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(it);
                Intrinsics.checkNotNullParameter(it, "contextProviderFactory");
                this.a = "cardStatus";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
            public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1509290pGm c1509290pGm = new C1509290pGm(params.optInt("status"), params.optInt("type"), params.optString("form_type"));
                InterfaceC1509270pGk interfaceC1509270pGk = (InterfaceC1509270pGk) getContextProviderFactory().provideInstance(InterfaceC1509270pGk.class);
                if (interfaceC1509270pGk != null) {
                    interfaceC1509270pGk.LIZ(c1509290pGm);
                }
                iReturn.onSuccess(null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C959550ay6 it = (C959550ay6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1532320prv it = (C1532320prv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1837560xoF(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1837590xoI(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new OpenConversationMethod(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new SendImMessageMethod(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1837550xoE(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ShareMethod(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C814120Vpv(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1550060qKX(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1501310p3u(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1514590pPK(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1031600cqJ(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1501710p4Y(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1505640pAt(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1512000pL9(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1512030pLC(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1031550cqE(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1571190qsc(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1501690p4W(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new RecordParamMethod(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1517420pTt(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C116G(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C809270Vi6(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C20707415tl(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1551290qMW(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1504570p9A(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1280400jJb(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1558280qXn(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1837600xoJ(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1837540xoD(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) throws JSONException {
        ((JSONObject) obj).put("jsb_name", "getBcmChain");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        InterfaceC1544980qCL it = (InterfaceC1544980qCL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Wl("", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        AbsAdRouterHandler it = (AbsAdRouterHandler) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams param = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        param.setDisableCdn(true);
        param.setDisableBuiltin(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams param = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        param.setDisableCdn(true);
        param.setDisableBuiltin(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams it = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setDisableCdn(true);
        it.setCheckGeckoFileAvailable(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultXResourceLoader defaultXResourceLoader = new DefaultXResourceLoader(new TaskConfig(""));
        DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = new DeclarativeVideoPlayBoxViewBaseImpl(it);
        declarativeVideoPlayBoxViewBaseImpl.setResourceLoader(defaultXResourceLoader);
        return declarativeVideoPlayBoxViewBaseImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String processType = (String) obj;
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (!Intrinsics.areEqual(processType, "templateBundle")) {
            return null;
        }
        return new C1528520pln(null, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String processType = (String) obj;
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (!Intrinsics.areEqual(processType, "templateBundle")) {
            return null;
        }
        return new C1528520pln(null, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String processType = (String) obj;
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (!Intrinsics.areEqual(processType, "templateBundle")) {
            return null;
        }
        return new C1528520pln(null, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String processType = (String) obj;
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (!Intrinsics.areEqual(processType, "templateBundle")) {
            return null;
        }
        return new C1528520pln(null, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams requestParams = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        requestParams.setDisableCdn(true);
        requestParams.setCheckGeckoFileAvailable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZLLL = false;
        params.setEnableMemoryCache(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams requestParams = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        requestParams.setDisableCdn(true);
        requestParams.setCheckGeckoFileAvailable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZLLL = false;
        params.setEnableMemoryCache(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams params = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZLLL = false;
        params.setEnableMemoryCache(Boolean.FALSE);
        params.LJII = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams requestParams = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        requestParams.setDisableCdn(true);
        requestParams.setCheckGeckoFileAvailable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String strMethodName;
        Method it = (Method) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CallFromDsl callFromDsl = (CallFromDsl) it.getAnnotation(CallFromDsl.class);
        if (callFromDsl != null && (strMethodName = callFromDsl.methodName()) != null) {
            return strMethodName;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.ClientComponent, Components.Activity.getTag());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.ClientComponent, Components.DialogFragment.getTag());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RifleLoaderBuilder it = (RifleLoaderBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            iAdHybridServiceLIZ.LIZ(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.callInBackground(new ACallableS418S0100000_31(it, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger.INSTANCE.onReject(it, "setRustRulesPath file failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.callInBackground(new ACallableS418S0100000_31(it, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger.INSTANCE.onReject(it, "setRustRulesPath file failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.ClientComponent, Components.View.getTag());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        SLAnnieXMonitor collectContainerBaseStringField = (SLAnnieXMonitor) obj;
        Intrinsics.checkNotNullParameter(collectContainerBaseStringField, "$this$collectContainerBaseStringField");
        collectContainerBaseStringField.LIZIZ(AccessLayerStringField.ClientComponent, Components.View.getTag());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ContextProviderFactory providerFactory = (ContextProviderFactory) obj;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return ISearchService.Companion.LIZ(ISearchService.LIZ).V(providerFactory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        RequestParams requestParams = (RequestParams) obj;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        requestParams.setDisableCdn(true);
        requestParams.setCheckGeckoFileAvailable(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.callInBackground(new ACallableS418S0100000_31(it, 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BulletLogger.INSTANCE.onReject(it, "setRustRulesPath file failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1572910qvO c1572910qvO;
        Fragment fragment = (Fragment) obj;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null || (c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class)) == null) {
            return null;
        }
        return c1572910qvO.x;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ResourceInfo it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            String filePath = it.getFilePath();
            if (filePath != null) {
                MapModeKtxKt.runOnUiThread(C1531870prC.LIZ, 0L, new ALambdaS126S1000000_31(filePath, 1));
                C1531870prC.LIZLLL = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for11.FormatGeckoUtil$loadFontFromCDNAsync$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1531870prC.LIZLLL = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        LatchStateHolder.JsonPath path = (LatchStateHolder.JsonPath) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        LinkedList linkedList = new LinkedList();
        Iterator<LatchStateHolder.JsonPath> it = path.LIZ().iterator();
        while (it.hasNext()) {
            linkedList.addFirst(it.next().LIZ);
        }
        TransmitHandler transmitHandler = C607202Ih.LIZ;
        return new JSONArray((Collection) linkedList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        PlugInContainerService plugInContainerService;
        JSONObject financeRiskInfo;
        String field = (String) obj;
        Intrinsics.checkNotNullParameter(field, "field");
        if (!Intrinsics.areEqual(field, "finance_risk") || (plugInContainerService = (PlugInContainerService) CJServiceManagerKt.getCJService(PlugInContainerService.class)) == null || (financeRiskInfo = plugInContainerService.getFinanceRiskInfo("cj_anniex")) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(financeRiskInfo)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        String strEncode = Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (strEncode == null) {
            return "";
        }
        return strEncode;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1524510pfK conf = (C1524510pfK) obj;
        Intrinsics.checkNotNullParameter(conf, "conf");
        GlobalStrategyManager globalStrategyManager = GlobalStrategyManager.LIZ;
        JSONObject jSONObject = conf.LIZ;
        globalStrategyManager.getClass();
        Lazy<ArgusTTMStrategyManagerWrapper> lazy = ArgusTTMStrategyManagerWrapper.LIZJ;
        if (lazy.getValue().LIZIZ == null) {
            C1524950pg2.LIZJ("GlobalStrategy", "trigger parse ttm rule but ttmCore is null, try to register listener instead");
            ArgusTTMStrategyManagerWrapper value = lazy.getValue();
            ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31(jSONObject, 174);
            value.getClass();
            value.LIZ.add(aLambdaS862S0100000_31);
        } else {
            GlobalStrategyManager.LIZ(jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) throws JSONException {
        C1906790zbu fmpInfo = (C1906790zbu) obj;
        Intrinsics.checkNotNullParameter(fmpInfo, "fmpInfo");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fmp", fmpInfo.LIZLLL);
        EventCenter.enqueueEvent(new Event("lf_lynx_fmp_event", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        return Boolean.valueOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fetch", "sendLogV3", "requestPermission", "sendAdLog", "sendLog", "launchChat", "openSchema", "getLiveRoomInfo", "share", "darkMode", "getNativeItem", "setNativeItem", "preview_picture"}).contains(name));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        final C1521510paU create = (C1521510paU) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        AnnieBusinessLatchMonitorImpl annieBusinessLatchMonitorImpl = new AnnieBusinessLatchMonitorImpl();
        create.getClass();
        create.LIZIZ = annieBusinessLatchMonitorImpl;
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"__prefetch", "fetch"});
        Intrinsics.checkNotNullParameter(of, "<set-?>");
        create.LIZJ = of;
        boolean z = false;
        Set of2 = SetsKt__SetsKt.setOf((Object[]) new Integer[]{13, 35});
        C1482800oa3.LIZIZ().getClass();
        create.LIZLLL = of2.contains(Integer.valueOf(C1482780oa1.LIZ.LIZ));
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            z = true;
        }
        LatchOptions.LIZ(z);
        create.LJFF = new Function3<Context, String, LatchProcessOptions, InterfaceC1512310pLe>() { // from class: X.0pZg
            @Override // kotlin.jvm.functions.Function3
            public final InterfaceC1512310pLe invoke(Context context, String str, LatchProcessOptions latchProcessOptions) {
                Context context2 = context;
                String pageUrl = str;
                LatchProcessOptions options = latchProcessOptions;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                Intrinsics.checkNotNullParameter(options, "options");
                return new InterfaceC1512310pLe(context2, pageUrl, options, CollectionsKt___CollectionsKt.toHashSet(create.LIZJ)) { // from class: X.0pZM
                    public final String LIZ;
                    public final HashSet<String> LIZIZ;
                    public final LynxBDXBridge LIZJ;

                    @Override // X.InterfaceC1512310pLe
                    public final void release() {
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("AnnieBusinessLatchService", "======AnnieBusinessLatchJsBridgeHandlerImpl release=======", null, null);
                        this.LIZJ.release();
                    }

                    @Override // X.InterfaceC1512310pLe
                    public final void LIZ(String methodName, JavaOnlyMap params, InterfaceC1510340pIT callback) {
                        Object objCreateFailure;
                        String str2;
                        WritableMap javaOnlyMap;
                        WritableMap writableMap;
                        CommonConfig commonConfig;
                        Boolean boolLLILIL;
                        Intrinsics.checkNotNullParameter(methodName, "methodName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handle: ");
                        sb.append(methodName);
                        String strRelease = StringBuilderCache.release(sb);
                        hybridLogger.getClass();
                        HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease, null, null);
                        C1508310pFC c1508310pFC = new C1508310pFC(methodName, params, this.LIZ);
                        boolean zBooleanValue = true;
                        c1508310pFC.LJJIJIIJI = true;
                        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (boolLLILIL = commonConfig.LLILIL()) != null) {
                            zBooleanValue = boolLLILIL.booleanValue();
                        }
                        if (zBooleanValue) {
                            ReadableMap readableMap = c1508310pFC.LJJIZ;
                            if ((readableMap instanceof ReadableMap) && readableMap != null) {
                                if (Intrinsics.areEqual(methodName, "fetch")) {
                                    str2 = "headers";
                                } else if (Intrinsics.areEqual(methodName, "x.request")) {
                                    str2 = "header";
                                }
                                ReadableMap map = readableMap.getMap(str2);
                                if (!(map instanceof WritableMap) || (javaOnlyMap = (WritableMap) map) == null) {
                                    javaOnlyMap = new JavaOnlyMap();
                                    if ((readableMap instanceof WritableMap) && (writableMap = (WritableMap) readableMap) != null) {
                                        writableMap.putMap(str2, javaOnlyMap);
                                    }
                                }
                                javaOnlyMap.putString("Anniex-Prefetch", ProfileManager.VERSION);
                            }
                        }
                        try {
                            this.LIZJ.handleCall(c1508310pFC, new BridgeResultCallback<Object>(methodName, callback) { // from class: X.0pIR
                                public final /* synthetic */ String LIZLLL;
                                public final /* synthetic */ InterfaceC1510340pIT LJ;

                                @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
                                public final void dispatchPlatformInvoke(Object data) {
                                    JSONObject jSONObject;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    try {
                                        Map<String, ?> map2 = (Map) data;
                                        boolean z2 = true;
                                        if (!Intrinsics.areEqual(map2.get("code"), (Object) 1)) {
                                            Object obj2 = map2.get("__jsb2__data__");
                                            if (!(obj2 instanceof JSONObject) || (jSONObject = (JSONObject) obj2) == null || !Intrinsics.areEqual(jSONObject.get("code"), (Object) 1)) {
                                                z2 = false;
                                            }
                                        }
                                        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("handle ");
                                        sb2.append(this.LIZLLL);
                                        sb2.append(".success:");
                                        sb2.append(z2);
                                        sb2.append(", message:");
                                        sb2.append(this.LIZJ.getMessage());
                                        String strRelease2 = StringBuilderCache.release(sb2);
                                        hybridLogger2.getClass();
                                        HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease2, null, null);
                                        if (z2) {
                                            this.LJ.LIZ(map2);
                                        } else {
                                            this.LJ.onFail(this.LIZJ.getMessage());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.lat.AnnieBusinessLatchJsBridgeHandlerImpl$handle$2$1", "dispatchPlatformInvoke", "java/lang/Exception", ProfileManager.VERSION);
                                        HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("dispatchPlatformInvoke  ");
                                        sb3.append(this.LIZLLL);
                                        sb3.append(" exception:. ");
                                        sb3.append(e);
                                        hybridLogger3.e("AnnieBusinessLatchService", StringBuilderCache.release(sb3), null, null);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this.LIZJ);
                                    this.LIZLLL = methodName;
                                    this.LJ = callback;
                                    Intrinsics.checkNotNull(this.LIZJ, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<kotlin.Any>");
                                }
                            });
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.lat.ann72", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handle  ");
                            sb2.append(methodName);
                            sb2.append(" exception:. ");
                            sb2.append(thM1869exceptionOrNullimpl);
                            hybridLogger2.e("AnnieBusinessLatchService", StringBuilderCache.release(sb2), null, null);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                        Intrinsics.checkNotNullParameter(options, "options");
                        Intrinsics.checkNotNullParameter(methodNames, "methodNames");
                        this.LIZ = pageUrl;
                        this.LIZIZ = methodNames;
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("AnnieBusinessLatchService", "======new AnnieBusinessLatchJsBridgeHandlerImpl=======", null, null);
                        Boolean usePipeData = AnnieConfigSettingKeys.LATCH_PIPE_DATA.LIZ();
                        C1537400q07 c1537400q07 = options.LIZLLL;
                        Intrinsics.checkNotNull(c1537400q07, "null cannot be cast to non-null type com.bytedance.android.annie.business.latch.AnnieBusinessLatchClient");
                        LynxBDXBridge lynxBDXBridge = new LynxBDXBridge(context2, ((C1537450q0C) c1537400q07).LIZIZ, "webcast");
                        Intrinsics.checkNotNullExpressionValue(usePipeData, "usePipeData");
                        boolean zBooleanValue = usePipeData.booleanValue();
                        lynxBDXBridge.LJIILL = zBooleanValue;
                        ((C1508130pEu) lynxBDXBridge.LJIILJJIL.getValue()).LIZIZ.LIZ = zBooleanValue;
                        final LynxView lynxView = new LynxView(context2);
                        lynxBDXBridge.LIZLLL(lynxView);
                        IBridgeService iBridgeService = (IBridgeService) ServiceCenter.Companion.instance().get("default_bid", IBridgeService.class);
                        if (iBridgeService != null) {
                            final ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                            final String str2 = lynxBDXBridge.LJIIJJI;
                            contextProviderFactory.registerHolder(IBulletContainer.class, new IBulletContainer(context2, pageUrl, contextProviderFactory, str2, lynxView) { // from class: X.0paf
                                public final String a;
                                public final String b;
                                public final BulletContext c;
                                public final C1523460pdd d;
                                public final ContextProviderFactory e;
                                public IBulletActivityWrapper f;

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void addEventObserver(String actionType, List<String> name, List<? extends JSONObject> params) {
                                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void bind(String bid) {
                                    Intrinsics.checkNotNullParameter(bid, "bid");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> type) {
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
                                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final Uri getProcessingUri() {
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final SchemaModelUnion getSchemaModelUnion() {
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    return null;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public void onEvent(IEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void reLoadUri() {
                                }

                                @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                                public final void release() {
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void reload(ContextProviderFactory contextProviderFactory2, IBulletLifeCycle iBulletLifeCycle) {
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
                                    Intrinsics.checkNotNullParameter(loadingView, "loadingView");
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final IBulletActivityWrapper getActivityWrapper() {
                                    return this.f;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final BulletContext getBulletContext() {
                                    return this.c;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final IKitViewService getKitView() {
                                    return this.d;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final ContextProviderFactory getProviderFactory() {
                                    return this.e;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final String getSessionId() {
                                    return this.b;
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void onEnterBackground() {
                                    IBulletContainer.DefaultImpls.onEnterBackground(this);
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void onEnterForeground() {
                                    IBulletContainer.DefaultImpls.onEnterForeground(this);
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final Uri getCurrentUri() {
                                    return Uri.parse(this.a);
                                }

                                @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
                                public final void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
                                    this.f = iBulletActivityWrapper;
                                }

                                /* JADX WARN: Type inference failed for: r0v7, types: [X.0pdd] */
                                {
                                    Intrinsics.checkNotNullParameter(context2, "viewContext");
                                    Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                                    Intrinsics.checkNotNullParameter(str2, "containerId");
                                    Intrinsics.checkNotNullParameter(lynxView, "view");
                                    this.a = pageUrl;
                                    this.b = str2;
                                    BulletContext bulletContextCreateBulletContext = BulletContextManager.Companion.getInstance().createBulletContext();
                                    bulletContextCreateBulletContext.setContext(context2);
                                    this.c = bulletContextCreateBulletContext;
                                    this.d = new IKitViewService(contextProviderFactory, str2, lynxView) { // from class: X.0pdd
                                        public final String a;
                                        public final LynxView b;
                                        public KitType c;
                                        public IServiceToken d;
                                        public InterfaceC895170YxM e;

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void destroy(boolean z2) {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final boolean ensureViewCreated() {
                                            return true;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final boolean ensureViewCreated(String schemaUrl) {
                                            Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
                                            return true;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final AbstractC1523490pdg getKitViewCallback() {
                                            return null;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final String getSdkVersion() {
                                            return "";
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final String getViewTag() {
                                            return "fakeKitViewService";
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void load(String url, ILoadUriListener iLoadUriListener) {
                                            Intrinsics.checkNotNullParameter(url, "url");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final boolean onBackPressed() {
                                            return false;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void onHide() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void onShow() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void reload() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void reloadCurrentUrl() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void renderSSR(byte[] template, String baseUrl, Map<String, ? extends Object> data) {
                                            Intrinsics.checkNotNullParameter(template, "template");
                                            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                                            Intrinsics.checkNotNullParameter(data, "data");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void renderSSRHydrate(byte[] templateArray, String baseUrl, Map<String, ? extends Object> data) {
                                            Intrinsics.checkNotNullParameter(templateArray, "templateArray");
                                            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                                            Intrinsics.checkNotNullParameter(data, "data");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void sendEvent(String eventName, Object obj2) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void sendEvent(String eventName, Object obj2, boolean z2) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setKitViewCallback(AbstractC1523490pdg abstractC1523490pdg) {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void triggerBlankDetect() {
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void updateData(Map<String, ? extends Object> data) {
                                            Intrinsics.checkNotNullParameter(data, "data");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void updateGlobalProps(Map<String, ? extends Object> globalprops) {
                                            Intrinsics.checkNotNullParameter(globalprops, "globalprops");
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final IServiceToken getContext() {
                                            return this.d;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final InterfaceC895170YxM getContextProviderFactory() {
                                            return this.e;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final KitType getKitType() {
                                            return this.c;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final SccConfig.SccLevel getSccLevel() {
                                            return SccConfig.SccLevel.SAFE;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final String getSessionId() {
                                            return this.a;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final View realView() {
                                            return this.b;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setContextProviderFactory(InterfaceC895170YxM interfaceC895170YxM) {
                                            this.e = interfaceC895170YxM;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setContext(IServiceToken iServiceToken) {
                                            Intrinsics.checkNotNullParameter(iServiceToken, "<set-?>");
                                            this.d = iServiceToken;
                                        }

                                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                                        public final void setKitType(KitType kitType) {
                                            Intrinsics.checkNotNullParameter(kitType, "<set-?>");
                                            this.c = kitType;
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(str2, "containerId");
                                            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                                            this.a = str2;
                                            this.b = lynxView;
                                            this.c = KitType.LYNX;
                                            this.d = new IServiceToken() { // from class: X.0pan
                                                public final BaseServiceContext a = new BaseServiceContext(null, false);

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final String getBid() {
                                                    return "Latch";
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final IServiceContext getServiceContext() {
                                                    return this.a;
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final Map<Class<?>, Object> getAllDependency() {
                                                    return IServiceToken.DefaultImpls.getAllDependency(this);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final <T> T getDependency(Class<T> cls) {
                                                    return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
                                                }

                                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                                public final <T extends IBulletService> T getService(Class<T> cls) {
                                                    return (T) IServiceToken.DefaultImpls.getService(this, cls);
                                                }
                                            };
                                            this.e = contextProviderFactory;
                                        }
                                    };
                                    this.e = contextProviderFactory;
                                }
                            });
                            List<MethodFinder> listCreateMethodFinder = iBridgeService.createMethodFinder(contextProviderFactory);
                            lynxBDXBridge.addCustomMethodFinder(new StateMethodFinder(contextProviderFactory), 0);
                            Iterator<T> it = listCreateMethodFinder.iterator();
                            while (it.hasNext()) {
                                lynxBDXBridge.addCustomMethodFinder((MethodFinder) it.next());
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        C1520830pZO c1520830pZO = new C1520830pZO(null, null, 31);
                        c1520830pZO.LIZ = SetsKt__SetsKt.hashSetOf("bdx_thread_opt_all_schema");
                        c1520830pZO.LIZIZ = this.LIZIZ;
                        arrayList.add(c1520830pZO);
                        lynxBDXBridge.LJFF(arrayList, true);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Lazy lazy = OptimizeConfigKt.LIZ;
                        linkedHashMap.put("latch_skip_bpea", Boolean.valueOf(IConditionCallKt.latchSkipBpea()));
                        linkedHashMap.put("latch_skip_auth", Boolean.valueOf(IConditionCallKt.latchSkipAuth()));
                        linkedHashMap.put("mix_jsb_opt_switch", Boolean.valueOf(IConditionCallKt.mixJsbSwitch()));
                        lynxBDXBridge.addSettings(linkedHashMap);
                        XBridge xBridge = XBridge.INSTANCE;
                        boolean zEnableAnnieXJsbParamInNumberAdapterFix = IConditionCallKt.enableAnnieXJsbParamInNumberAdapterFix();
                        xBridge.getClass();
                        XBridge.LJ = zEnableAnnieXJsbParamInNumberAdapterFix;
                        this.LIZJ = lynxBDXBridge;
                    }
                };
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1521500paT create = (C1521500paT) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        C1449150nhm c1449150nhm = C1449140nhl.LIZIZ;
        create.getClass();
        Intrinsics.checkNotNullParameter(c1449150nhm, "<set-?>");
        create.LJFF = c1449150nhm;
        LatchMonitorImpl latchMonitorImpl = LatchMonitorImpl.LIZ;
        Intrinsics.checkNotNullParameter(latchMonitorImpl, "<set-?>");
        create.LIZIZ = latchMonitorImpl;
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"__prefetch", "fetch"});
        Intrinsics.checkNotNullParameter(of, "<set-?>");
        create.LIZJ = of;
        boolean z = false;
        Set of2 = SetsKt__SetsKt.setOf((Object[]) new Integer[]{13, 35});
        C1482800oa3.LIZIZ().getClass();
        create.LIZLLL = of2.contains(Integer.valueOf(C1482780oa1.LIZ.LIZ));
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            z = true;
        }
        LatchOptions.LIZ(z);
        create.LJ = new PrefetchContentLoaderImpl(LatchPrefetchProcessorHolder.LIZ, (LatchServiceImpl$latch$2$1$1) new Function1<String, Unit>() { // from class: com.bytedance.android.annie.lynx.service.latch.LatchServiceImpl$latch$2$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                List channels = CollectionsKt__CollectionsJVMKt.listOf(it);
                Intrinsics.checkNotNullParameter(channels, "channels");
                LatchPrefetchProcessorHolder.LIZ(channels);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        C1524160pel it = (C1524160pel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalStrategyManager.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C1524390pf8> entry : it.LIZ.entrySet()) {
            String key = entry.getKey();
            C1524390pf8 value = entry.getValue();
            Lazy lazy = ArgusGsonUtils.LIZ;
            Object objLIZIZ = ArgusGsonUtils.LIZIZ(C1523700pe1.class, value.LIZIZ.LIZ);
            if (objLIZIZ != null) {
                linkedHashMap.put(key, objLIZIZ);
            }
        }
        GlobalStrategyManager.LIZIZ = MapsKt__MapsKt.toMap(linkedHashMap);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish update container strategy config, cost: ");
        sb.append(jCurrentTimeMillis2);
        C1524950pg2.LIZJ("GlobalStrategy", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) {
        ResLoader resLoader;
        Response responseLIZ;
        Forest forestLIZ;
        if (!PoiTempoPreloadPlugin.d) {
            String[] strArrLIZ = C01LP.LIZ();
            int length = strArrLIZ.length;
            int i = 0;
            while (true) {
                int i2 = 1;
                if (i >= length) {
                    break;
                }
                String str = strArrLIZ[i];
                if (str != null && (responseLIZ = (resLoader = new ResLoader("", str)).LIZ()) != null && !responseLIZ.isSucceed() && (forestLIZ = C1528750pmA.LIZ.LIZ()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(resLoader.LIZ);
                    sb.append(resLoader.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    RequestParams requestParams = new RequestParams(null, i2, 0 == true ? 1 : 0);
                    requestParams.setDisableBuiltin(true);
                    requestParams.setLoadRetryTimes(3);
                    requestParams.setEnableCDNCache(Boolean.TRUE);
                    Forest.preload$default(forestLIZ, strRelease, requestParams, false, null, null, 28, null);
                }
                i++;
            }
            PoiTempoPreloadPlugin.d = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS389S0000000_31 aFLambdaS389S0000000_31, Object obj) throws Throwable {
        com.bytedance.geckox.net.Response response = (com.bytedance.geckox.net.Response) obj;
        GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
        GlobalSettingsManager.LIZ().LIZ = response.code;
        GlobalSettingsManager.LIZ().LIZJ = response.msg;
        C1560300qb3 c1560300qb3LIZ = GlobalSettingsManager.LIZ();
        int i = RequestExecutor.LJFF;
        c1560300qb3LIZ.LIZLLL = C1559990qaY.LIZ(response);
        GeckoLogger geckoLogger = GeckoLogger.LIZJ;
        ReportNode reportNode = ReportNode.SETTINGS_RESPONSE;
        String str = "settings response log id:" + GlobalSettingsManager.LIZ().LIZLLL;
        geckoLogger.getClass();
        GeckoLogger.LIZJ(reportNode, str);
        if (response.code == 200) {
            try {
                Type type = new TypeToken<ApiResponse<GlobalConfigSettings>>() { // from class: X.0qbs
                }.getType();
                C345870DaQ c345870DaQ = C345870DaQ.LIZIZ;
                Object objFromJson = c345870DaQ.LIZ.fromJson(response.body, type);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "GsonUtil.inst().gson().fromJson(it.body, type)");
                ApiResponse apiResponse = (ApiResponse) objFromJson;
                if (apiResponse.getStatus() == 0 && apiResponse.getData() == null) {
                    throw new Throwable("get settings error,response data is null");
                }
                if (apiResponse.getStatus() != 2100 && apiResponse.getStatus() != 0) {
                    GlobalSettingsManager.LIZ().LIZIZ = apiResponse.getStatus();
                    GlobalSettingsManager.LIZ().LIZJ = apiResponse.getMsg();
                }
                SettingsExtra extra = apiResponse.getExtra();
                if (extra != null) {
                    C1560310qb4 c1560310qb4 = GlobalSettingsManager.LIZJ;
                    c1560310qb4.getClass();
                    GeckoLogger.LIZ("settings extra cache stored");
                    C1560840qbv.LIZ.LIZJ(c1560310qb4.LIZ, "gecko_settings_extra", GsonProtectorUtils.toJson(c345870DaQ.LIZ, extra));
                    GlobalSettingsManager.LJIIJ = extra;
                }
                if (apiResponse.getStatus() == 0) {
                    C1560670qbe c1560670qbe = GlobalSettingsManager.LIZLLL;
                    if (c1560670qbe == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mExponentialBackoffRetry");
                    }
                    c1560670qbe.LIZIZ();
                    GlobalConfigSettings globalConfigSettings2 = (GlobalConfigSettings) apiResponse.getData();
                    GlobalSettingsManager.LIZ = globalConfigSettings2;
                    if (globalConfigSettings2 == null) {
                        Intrinsics.throwNpe();
                    }
                    String version = globalConfigSettings2.getVersion();
                    Intrinsics.checkExpressionValueIsNotNull(version, "globalSettings!!.version");
                    GlobalSettingsManager.LIZIZ = version;
                    C1560300qb3 c1560300qb3 = GlobalSettingsManager.LJI;
                    if (c1560300qb3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statisticData");
                    }
                    c1560300qb3.LJII = GlobalSettingsManager.LIZIZ;
                    C1560310qb4 c1560310qb42 = GlobalSettingsManager.LIZJ;
                    GlobalConfigSettings globalConfigSettings3 = GlobalSettingsManager.LIZ;
                    if (globalConfigSettings3 == null) {
                        Intrinsics.throwNpe();
                    }
                    c1560310qb42.getClass();
                    GeckoLogger.LIZ("settings cache stored");
                    C1560840qbv.LIZ.LIZJ(c1560310qb42.LIZ, "gecko_settings", GsonProtectorUtils.toJson(c345870DaQ.LIZ, globalConfigSettings3));
                    Handler handler = C1560830qbu.LIZ.LIZ.LIZ;
                    if (handler != null) {
                        HandlerMethodProxy.removeMessages(handler, 0);
                    }
                    GlobalSettingsManager.LIZJ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request finish: ");
                sb.append(apiResponse.getStatus());
                sb.append(", ");
                sb.append(apiResponse.getMsg());
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
                C1560670qbe c1560670qbe2 = GlobalSettingsManager.LIZLLL;
                if (c1560670qbe2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExponentialBackoffRetry");
                }
                c1560670qbe2.LIZIZ();
                C1560300qb3 c1560300qb32 = GlobalSettingsManager.LJI;
                if (c1560300qb32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statisticData");
                }
                c1560300qb32.LIZ();
                return Unit.INSTANCE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.iesgurd.set1.GlobalSettingsManager$syncRequestServer$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                throw new Throwable("json parse failed：" + e.getMessage() + ", content: " + response.body);
            }
        }
        throw new Throwable("settings failed, code: " + response.code + ", msg: " + response.msg);
    }
}
