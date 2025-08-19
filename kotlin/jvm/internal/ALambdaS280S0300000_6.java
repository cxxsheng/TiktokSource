package kotlin.jvm.internal;

import X.AbstractC272200Aet;
import X.C04QB;
import X.C075U;
import X.C0B94;
import X.C0BC0;
import X.C0H23;
import X.C1128804Mx;
import X.C1128904My;
import X.C1160604Zd;
import X.C1161304Zk;
import X.C1486070ofK;
import X.C18CC;
import X.C18CM;
import X.C18CU;
import X.C1C2L;
import X.C21694319oY;
import X.C271460Adh;
import X.C271510Adm;
import X.C271620Adx;
import X.C271670Ae2;
import X.C271890AeO;
import X.C271970AeW;
import X.C272030Aec;
import X.C272110Aek;
import X.C272170Aeq;
import X.C272280Af1;
import X.C272620AfZ;
import X.C272950Ag6;
import X.C273060AgH;
import X.C273180AgT;
import X.C273200AgV;
import X.C273210AgW;
import X.C273230AgY;
import X.C273240AgZ;
import X.C273360Agl;
import X.C273740AhN;
import X.C274150Ai2;
import X.C274160Ai3;
import X.C274170Ai4;
import X.C274180Ai5;
import X.C274370AiO;
import X.C274470AiY;
import X.C274600Ail;
import X.C277260An3;
import X.C651402Zh;
import X.C935310aL0;
import X.InterfaceC272480AfL;
import X.InterfaceC272730Afk;
import X.InterfaceC274590Aik;
import Y.ACallableS1S1000000_6;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layout.ViewPools;
import com.bytedance.android.live.core.utils.LiveRoomMemoryCacheOptUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.chatroom.connect.PlatformPlayerInnerDrawOptimizer;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.SessionContainerContextInitBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.SimpleComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business.VirtualContainerInitBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.basecomponents.session.CommonComponentsBusiness;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.slidetip.session.LiveRoomSlideTipsBusiness;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.live.LiveInnerCommonController;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.performance.LiveRoomNumberCounter;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewCleanScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.PreviewLandScapeUtils;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.android.livesdkapi.feed.IPersonalizedContext;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.ISummerService;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewCallbackType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS280S0300000_6 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS280S0300000_6(C1161304Zk c1161304Zk, C271670Ae2 c271670Ae2, LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1161304Zk;
        this.l0 = c271670Ae2;
        this.l2 = liveRoomSlideTipsBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS280S0300000_6(SessionContainerContextInitBusiness sessionContainerContextInitBusiness, SessionContainerContextInitBusiness sessionContainerContextInitBusiness2, C1161304Zk c1161304Zk, List<C0BC0<C1161304Zk, ?>> list) {
        super(0);
        this.$t = list;
        this.l2 = sessionContainerContextInitBusiness;
        this.l0 = sessionContainerContextInitBusiness2;
        this.l1 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS280S0300000_6(CommonComponentsBusiness commonComponentsBusiness, CommonComponentsBusiness commonComponentsBusiness2, C1161304Zk c1161304Zk, List<C0BC0<C1161304Zk, ?>> list) {
        super(0);
        this.$t = list;
        this.l2 = commonComponentsBusiness;
        this.l0 = commonComponentsBusiness2;
        this.l1 = c1161304Zk;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        ((List) aLambdaS280S0300000_6.l1).add(new C272170Aeq());
        List list = (List) aLambdaS280S0300000_6.l1;
        C0BC0<C1161304Zk, C271890AeO> c0bc0 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0AeP
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "HandlerBackRoomReleaseTask";
            }

            @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
            public final List<String> LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                C0B2A c0b2a;
                ObjectAnimator objectAnimator;
                if (LJ().LJIILJJIL != null && (objectAnimator = (c0b2a = LJ().LJIILJJIL).LJI) != null) {
                    objectAnimator.cancel();
                    c0b2a.LJI.removeAllListeners();
                }
                Lazy lazy = LiveBackRoomStackManager.LIZ;
                LiveBackRoomStackManager.LIZIZ(LJI().LJIIJJI);
                if (ServiceManager.getService(IRoomModuleService.class) != null && ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils() != null) {
                    ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getLiveRoomBackendUtils().clearApiStartTimestamp();
                }
            }
        };
        ?? r0 = ((SessionContainerContextInitBusiness) aLambdaS280S0300000_6.l2).a;
        if (r0 != 0) {
            c0bc0.LJFF = r0;
        }
        list.add(c0bc0);
        ((InterfaceC272480AfL) ((C1161304Zk) aLambdaS280S0300000_6.l0).LIZ(InterfaceC272480AfL.class)).pF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        Activity activity;
        Bundle bundle;
        String str;
        C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l1;
        String str2 = null;
        if (c1161304Zk != null) {
            activity = c1161304Zk.LJIIJJI;
            bundle = c1161304Zk.LJIILJJIL;
        } else {
            activity = null;
            bundle = null;
        }
        final C271670Ae2 c271670Ae2 = (C271670Ae2) aLambdaS280S0300000_6.l0;
        AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
        boolean z = c271670Ae2.LJIILIIL;
        C274150Ai2 c274150Ai2 = ((LiveRoomSlideTipsBusiness) aLambdaS280S0300000_6.l2).e;
        if (c1161304Zk != null) {
            str = c1161304Zk.LJ;
            str2 = c1161304Zk.LJFF;
        } else {
            str = null;
        }
        C274600Ail.LJIIJ(activity, bundle, abstractC272200Aet, z, c274150Ai2, str, str2, SlideUpTipsTriggerSource.STRATEGY_TRIGGER, new InterfaceC274590Aik() { // from class: X.0AiG
            @Override // X.InterfaceC274590Aik
            public final boolean LIZ() {
                LiveInnerCommonController liveInnerCommonController;
                LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategyLIZ;
                C271670Ae2 c271670Ae22 = c271670Ae2;
                if (c271670Ae22 != null && (liveInnerCommonController = c271670Ae22.LJJII) != null && (liveSlideUpTipsGuideStrategyLIZ = liveInnerCommonController.LIZ()) != null) {
                    return liveSlideUpTipsGuideStrategyLIZ.LJIILIIL;
                }
                return false;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS280S0300000_6.l1;
        if (!booleanRef.element) {
            booleanRef.element = true;
            C0B94 c0b94 = (C0B94) aLambdaS280S0300000_6.l0;
            if (c0b94 != null) {
                c0b94.LIZ(AntiAddictionExtraViewCallbackType.COUNTDOWN_FINISH);
            }
            if (!((Disposable) aLambdaS280S0300000_6.l2).isDisposed()) {
                ((Disposable) aLambdaS280S0300000_6.l2).dispose();
            }
            Task.callInBackground(new ACallableS1S1000000_6("Finish by countdown timer", 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        C651402Zh<Object, String> c651402Zh;
        ((SimpleComponentsBusiness) aLambdaS280S0300000_6.l2).getClass();
        C0H23 c0h23 = ((SimpleComponentsBusiness) aLambdaS280S0300000_6.l2).b;
        if (c0h23 != null) {
            c0h23.LIZ();
        }
        ((SimpleComponentsBusiness) aLambdaS280S0300000_6.l2).b = null;
        if (!LiveRoomMemoryCacheOptUtils.LIZ() && (c651402Zh = C075U.LIZ().LIZ) != null) {
            synchronized (c651402Zh) {
                c651402Zh.LIZJ(-1);
            }
        }
        ActivityLifeObserver.getInstance().unregister(C273740AhN.LIZ);
        if (!C935310aL0.LIZ) {
            C935310aL0.LIZ().getClass();
            C935310aL0.LIZIZ();
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            iBaseBrowserService.dismissAllWebDialogs(((C1161304Zk) aLambdaS280S0300000_6.l0).LJIIJJI);
        }
        ((List) aLambdaS280S0300000_6.l1).add(new C272030Aec());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        VirtualContainerInitBusiness virtualContainerInitBusiness = (VirtualContainerInitBusiness) aLambdaS280S0300000_6.l2;
        C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l0;
        virtualContainerInitBusiness.getClass();
        C271460Adh.LIZJ(c1161304Zk);
        C271890AeO c271890AeO = (C271890AeO) virtualContainerInitBusiness.a;
        if (c271890AeO != null) {
            c271890AeO.LJJIFFI = "";
        }
        if (!C271460Adh.LIZIZ((C1161304Zk) aLambdaS280S0300000_6.l0)) {
            ((List) aLambdaS280S0300000_6.l1).add(new C271510Adm());
            List list = (List) aLambdaS280S0300000_6.l1;
            C0BC0<C1161304Zk, C271890AeO> c0bc0 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0Adp
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "RoomSessionTaskConst_SessionInitProviderAndExtraTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("RoomSessionTaskConst_SessionContainerIntentInitTask");
                    return arrayList;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    C271890AeO c271890AeOLJ = LJ();
                    C1161304Zk c1161304ZkLJI = LJI();
                    Bundle bundle = LJI().LJIILJJIL;
                    if (C1930707aY.LIZ.getValue().booleanValue()) {
                        Context context = c1161304ZkLJI.LJIILIIL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enterFromMerge=");
                        sb.append(c1161304ZkLJI.LJ);
                        sb.append(" enterMethod=");
                        sb.append(c1161304ZkLJI.LJFF);
                        C288880BDv.LIZ(context, StringBuilderCache.release(sb));
                    }
                    c271890AeOLJ.LJIJJ = bundle.getString("live.intent.extra.EXTRA_ENTER_FEED_STYLE");
                    Bundle enterLiveExtra = c271890AeOLJ.LIZJ;
                    if (enterLiveExtra == null) {
                        enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(c1161304ZkLJI.LJIILJJIL);
                    }
                    int i = bundle.getInt("live.intent.extra.POSITION", 0);
                    if (i < 0) {
                        i = 0;
                    }
                    c1161304ZkLJI.LJIILL = i;
                    enterLiveExtra.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", false);
                    enterLiveExtra.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", -1);
                    c271890AeOLJ.LIZJ = enterLiveExtra;
                    c271890AeOLJ.LJII = Boolean.FALSE;
                    c271890AeOLJ.LJI = i;
                    boolean z = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", false);
                    c271890AeOLJ.LIZLLL = z;
                    C278020AoH.LJIILL().LJI = z;
                    C278020AoH.LJIILL().LJIIIIZZ = 0L;
                    InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) c1161304ZkLJI.LIZ(InterfaceC272730Afk.class);
                    if (ServiceManager.getService(IRoomModuleService.class) != null && c1161304ZkLJI.LJIILJJIL != null && interfaceC272730Afk.lT0() != null) {
                        ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newLiveEndTabGuideManager(c1161304ZkLJI.LJIILJJIL, interfaceC272730Afk.lT0(), null);
                    }
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveShareLog.class);
                    if (filter != null) {
                        filter.remove("from_user_id");
                        String string = bundle.getString("share_user_id", null);
                        if (!TextUtils.isEmpty(string)) {
                            filter.put("from_user_id", string);
                        }
                    }
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter2 instanceof C274770Aj2) {
                        ((C274770Aj2) filter2).LJIILL = i;
                    }
                }
            };
            ?? r0 = ((VirtualContainerInitBusiness) aLambdaS280S0300000_6.l2).a;
            if (r0 != 0) {
                c0bc0.LJFF = r0;
            }
            list.add(c0bc0);
            ((List) aLambdaS280S0300000_6.l1).add(new C271620Adx());
            ((List) aLambdaS280S0300000_6.l1).add(new C1160604Zd());
            ((List) aLambdaS280S0300000_6.l1).add(new C272280Af1());
        } else {
            ((List) aLambdaS280S0300000_6.l1).add(new C272110Aek());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        C1128904My c1128904My;
        Integer num;
        C271670Ae2 c271670Ae2 = (C271670Ae2) ((C1161304Zk) aLambdaS280S0300000_6.l0).LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
        C1128804Mx c1128804Mx = (C1128804Mx) aLambdaS280S0300000_6.l1;
        if ((c1128804Mx instanceof C1128904My) && (c1128904My = (C1128904My) c1128804Mx) != null && (num = c1128904My.LIZ) != null && num.intValue() == 0) {
            LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = (LiveRoomSlideTipsBusiness) aLambdaS280S0300000_6.l2;
            C1161304Zk c1161304Zk = liveRoomSlideTipsBusiness.b;
            if (C274370AiO.LIZ() && c271670Ae2.LJIILJJIL && c1161304Zk != null && c1161304Zk.LJIILL == 1) {
                C274370AiO.LIZJ(1, liveRoomSlideTipsBusiness.h);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        String str;
        Activity activity;
        Bundle bundle;
        String str2;
        String str3;
        LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategyLIZ;
        final C271670Ae2 c271670Ae2 = (C271670Ae2) aLambdaS280S0300000_6.l1;
        if (c271670Ae2 != null) {
            LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = (LiveRoomSlideTipsBusiness) aLambdaS280S0300000_6.l2;
            C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l0;
            liveRoomSlideTipsBusiness.getClass();
            if (C274370AiO.LIZ()) {
                C274370AiO.LIZJ(0, liveRoomSlideTipsBusiness.h);
            } else {
                if (c1161304Zk != null) {
                    str = c1161304Zk.LJ;
                } else {
                    str = null;
                }
                C271970AeW.LIZIZ(str, c271670Ae2.LIZJ, c271670Ae2.LJIILIIL, liveRoomSlideTipsBusiness.g);
                C274170Ai4 c274170Ai4 = liveRoomSlideTipsBusiness.d;
                if (c274170Ai4 != null) {
                    if (c1161304Zk != null) {
                        activity = c1161304Zk.LJIIJJI;
                        bundle = c1161304Zk.LJIILJJIL;
                    } else {
                        activity = null;
                        bundle = null;
                    }
                    AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
                    boolean z = c271670Ae2.LJIILIIL;
                    if (c1161304Zk != null) {
                        str2 = c1161304Zk.LJ;
                        str3 = c1161304Zk.LJFF;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    C274600Ail.LJIIJ(activity, bundle, abstractC272200Aet, z, c274170Ai4, str2, str3, SlideUpTipsTriggerSource.RESUME_TRIGGER, new InterfaceC274590Aik() { // from class: X.0AiH
                        @Override // X.InterfaceC274590Aik
                        public final boolean LIZ() {
                            LiveInnerCommonController liveInnerCommonController;
                            LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategyLIZ2;
                            C271670Ae2 c271670Ae22 = c271670Ae2;
                            if (c271670Ae22 != null && (liveInnerCommonController = c271670Ae22.LJJII) != null && (liveSlideUpTipsGuideStrategyLIZ2 = liveInnerCommonController.LIZ()) != null) {
                                return liveSlideUpTipsGuideStrategyLIZ2.LJIILIIL;
                            }
                            return false;
                        }
                    });
                    liveRoomSlideTipsBusiness.d = null;
                }
            }
            LiveInnerCommonController liveInnerCommonController = c271670Ae2.LJJII;
            if (liveInnerCommonController != null && (liveSlideUpTipsGuideStrategyLIZ = liveInnerCommonController.LIZ()) != null) {
                liveSlideUpTipsGuideStrategyLIZ.LIZ = new ALambdaS280S0300000_6(c1161304Zk, c271670Ae2, liveRoomSlideTipsBusiness, 10);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        String str;
        Activity activity;
        String str2;
        String str3;
        final C271670Ae2 c271670Ae2 = (C271670Ae2) aLambdaS280S0300000_6.l1;
        LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = (LiveRoomSlideTipsBusiness) aLambdaS280S0300000_6.l2;
        C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l0;
        liveRoomSlideTipsBusiness.getClass();
        if (c1161304Zk != null) {
            str = c1161304Zk.LJ;
        } else {
            str = null;
        }
        AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
        boolean z = c271670Ae2.LJIILIIL;
        C274180Ai5 c274180Ai5 = liveRoomSlideTipsBusiness.g;
        if (C271970AeW.LIZJ) {
            C271970AeW.LIZIZ(str, abstractC272200Aet, z, c274180Ai5);
        }
        C274160Ai3 c274160Ai3 = liveRoomSlideTipsBusiness.f;
        if (c274160Ai3 != null) {
            if (c1161304Zk != null) {
                activity = c1161304Zk.LJIIJJI;
            } else {
                activity = null;
            }
            AbstractC272200Aet abstractC272200Aet2 = c271670Ae2.LIZJ;
            boolean z2 = c271670Ae2.LJIILIIL;
            if (c1161304Zk != null) {
                str2 = c1161304Zk.LJ;
                str3 = c1161304Zk.LJFF;
            } else {
                str2 = null;
                str3 = null;
            }
            InterfaceC274590Aik interfaceC274590Aik = new InterfaceC274590Aik() { // from class: X.0AiI
                @Override // X.InterfaceC274590Aik
                public final boolean LIZ() {
                    LiveInnerCommonController liveInnerCommonController;
                    LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategyLIZ;
                    C271670Ae2 c271670Ae22 = c271670Ae2;
                    if (c271670Ae22 != null && (liveInnerCommonController = c271670Ae22.LJJII) != null && (liveSlideUpTipsGuideStrategyLIZ = liveInnerCommonController.LIZ()) != null) {
                        return liveSlideUpTipsGuideStrategyLIZ.LJIILIIL;
                    }
                    return false;
                }
            };
            if (C274600Ail.LJI) {
                C274600Ail.LJIIJJI(activity, abstractC272200Aet2, z2, c274160Ai3, str2, str3, SlideUpTipsTriggerSource.LOAD_MORE, interfaceC274590Aik);
            }
            liveRoomSlideTipsBusiness.f = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v8, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        final C272950Ag6 c272950Ag6;
        SessionContainerContextInitBusiness sessionContainerContextInitBusiness = (SessionContainerContextInitBusiness) aLambdaS280S0300000_6.l2;
        C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l0;
        sessionContainerContextInitBusiness.getClass();
        C271460Adh.LIZJ(c1161304Zk);
        C271890AeO c271890AeO = (C271890AeO) sessionContainerContextInitBusiness.a;
        if (c271890AeO != null) {
            c271890AeO.LJJIFFI = "";
        }
        if (!C271460Adh.LIZIZ((C1161304Zk) aLambdaS280S0300000_6.l0)) {
            ((List) aLambdaS280S0300000_6.l1).add(new C271510Adm());
            ((List) aLambdaS280S0300000_6.l1).add(new C271620Adx());
            List list = (List) aLambdaS280S0300000_6.l1;
            C0BC0<C1161304Zk, C271890AeO> c0bc0 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0Adk
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "RoomSessionTaskConst_SessionInitProviderAndExtraTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("RoomSessionTaskConst_SessionContainerIntentInitTask");
                    return arrayList;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() throws JSONException, NumberFormatException {
                    boolean z;
                    long j;
                    long j2;
                    long j3;
                    AbstractC272200Aet abstractC272200Aet;
                    final C271670Ae2 c271670Ae2 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    C271890AeO c271890AeOLJ = LJ();
                    C1161304Zk c1161304ZkLJI = LJI();
                    final Bundle bundle = LJI().LJIILJJIL;
                    if (C1930707aY.LIZ.getValue().booleanValue()) {
                        Context context = c1161304ZkLJI.LJIILIIL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enterFromMerge=");
                        sb.append(c1161304ZkLJI.LJ);
                        sb.append(" enterMethod=");
                        sb.append(c1161304ZkLJI.LJFF);
                        C288880BDv.LIZ(context, StringBuilderCache.release(sb));
                    }
                    c271890AeOLJ.LJIJJ = bundle.getString("live.intent.extra.EXTRA_ENTER_FEED_STYLE");
                    Bundle enterLiveExtra = c271890AeOLJ.LIZJ;
                    if (enterLiveExtra == null) {
                        enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(c1161304ZkLJI.LJIILJJIL);
                    }
                    InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) c1161304ZkLJI.LIZ(InterfaceC272730Afk.class);
                    InterfaceC272670Afe interfaceC272670Afe = c271670Ae2.LJIIJ;
                    if (interfaceC272670Afe != null) {
                        interfaceC272670Afe.w1(enterLiveExtra, String.valueOf(interfaceC272730Afk.c91()));
                    }
                    c271670Ae2.LJIILIIL = false;
                    int i = bundle.getInt("live.intent.extra.POSITION", 0);
                    if (i < 0) {
                        i = 0;
                    }
                    c1161304ZkLJI.LJIILL = i;
                    C277130Amq c277130AmqLIZ = C278110AoQ.LIZ(bundle, enterLiveExtra, c1161304ZkLJI.LJ, c1161304ZkLJI.LJFF);
                    boolean z2 = c277130AmqLIZ.LIZ;
                    int i2 = c277130AmqLIZ.LIZIZ;
                    if (!z2) {
                        i2 = -1;
                    }
                    c271670Ae2.LJIIL = i2;
                    String str = c277130AmqLIZ.LIZJ;
                    boolean z3 = bundle.getBoolean("live.intent.extra.IS_FROM_XTAB", false);
                    String string = bundle.getString("live.intent.extra.sub_tab_unique_label", "");
                    enterLiveExtra.putBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", z2);
                    enterLiveExtra.putInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", c271670Ae2.LJIIL);
                    enterLiveExtra.putString("live.intent.extra.PRE_ROOM_INNER_URL", str);
                    enterLiveExtra.putBoolean("live.intent.extra.IS_FROM_XTAB", z3);
                    enterLiveExtra.putString("live.intent.extra.sub_tab_unique_label", string);
                    InterfaceC272730Afk interfaceC272730Afk2 = (InterfaceC272730Afk) c1161304ZkLJI.LIZ(InterfaceC272730Afk.class);
                    PreviewLandScapeUtils previewLandScapeUtils = PreviewLandScapeUtils.INSTANCE;
                    previewLandScapeUtils.clear(0L, false);
                    if (bundle.getBoolean("extra_preview_lande_scape_enter")) {
                        previewLandScapeUtils.init(interfaceC272730Afk2.c91(), bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                        bundle.remove("extra_preview_lande_scape_enter");
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC272730Afk interfaceC272730Afk3 = (InterfaceC272730Afk) c1161304ZkLJI.LIZ(InterfaceC272730Afk.class);
                    PreviewCleanScreenUtils previewCleanScreenUtils = PreviewCleanScreenUtils.INSTANCE;
                    previewCleanScreenUtils.clear(0L, false);
                    if (bundle.getBoolean("extra_preview_clean_screen_enter")) {
                        previewCleanScreenUtils.init(interfaceC272730Afk3.c91(), bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                        bundle.remove("extra_preview_clean_screen_enter");
                    }
                    long[] longArray = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
                    enterLiveExtra.putLongArray("live.intent.extra.ENTER_ROOM_IDS", longArray);
                    boolean z4 = bundle.getBoolean("live.intent.extra.IS_MULTI", false);
                    bundle.getInt("live.intent.extra.EXTRA_ENTER_MULTI_TAB_TYPE", -1);
                    boolean z5 = enterLiveExtra.getBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM", false);
                    C078C c078cLLJLIL = ((InterfaceC272660Afd) c1161304ZkLJI.LIZ(InterfaceC272660Afd.class)).LLJLIL();
                    if (c271890AeOLJ.LJIJJLI || (c078cLLJLIL != null && c078cLLJLIL.f6(EXTERNAL_CONFIG_TYPE.Gesture, "upDownScroll"))) {
                        j = 0;
                        c271670Ae2.LIZJ = new C272190Aes(bundle);
                        C272100Aej.LIZ(c271670Ae2, bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                    } else {
                        if (z5 && (abstractC272200Aet = C278480Ap1.LIZ) != null) {
                            c271670Ae2.LIZJ = abstractC272200Aet;
                        } else {
                            if (z2) {
                                c271670Ae2.LIZJ = C278210Aoa.LIZIZ(new C278220Aob(bundle, enterLiveExtra, c1161304ZkLJI.LJ, c1161304ZkLJI.LJFF, c277130AmqLIZ, false, new InterfaceC274890AjE() { // from class: X.0AfA
                                    @Override // X.InterfaceC274890AjE
                                    public final void LIZ(AbstractC272200Aet abstractC272200Aet2) {
                                        Bundle bundle2 = bundle;
                                        C271670Ae2 c271670Ae22 = c271670Ae2;
                                        if (abstractC272200Aet2 instanceof DrawRoomListProvider) {
                                            DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) abstractC272200Aet2;
                                            if (drawRoomListProvider.i.size() > 0) {
                                                drawRoomListProvider.LJJJLL(bundle2, drawRoomListProvider.i.get(0));
                                            }
                                            C279290AqK retryLoadMoreManager = c271670Ae22.LJJIII;
                                            Intrinsics.checkNotNullParameter(retryLoadMoreManager, "retryLoadMoreManager");
                                            drawRoomListProvider.f = retryLoadMoreManager;
                                        }
                                    }
                                }, c271670Ae2.LIZLLL, null, c271670Ae2.LJJIII, C277830Any.LJI(c1161304ZkLJI.LJ, c1161304ZkLJI.LJFF)));
                            } else {
                                z2 = false;
                                if (z4) {
                                    c271670Ae2.LIZJ = LiveRoomListDataSource.LIZIZ.getLiveRoomListProvider();
                                } else if (longArray != null && longArray.length >= 1) {
                                    if (C273780AhR.LIZ(c1161304ZkLJI.LJFF)) {
                                        boolean zLIZJ = C277990AoE.LIZJ(c1161304ZkLJI.LJIILJJIL);
                                        if (longArray.length <= 0 || (zLIZJ && !C273520Ah1.LIZ.getValue().booleanValue())) {
                                            c271670Ae2.LIZJ = new C272190Aes(bundle);
                                            j = 0;
                                            C272100Aej.LIZ(c271670Ae2, bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                        }
                                    }
                                    long[] longArray2 = bundle.getLongArray("live.intent.extra.LINK_USER_IDS");
                                    long[] longArray3 = bundle.getLongArray("live.intent.extra.JOINT_ANCHOR_IDS");
                                    int[] intArray = bundle.getIntArray("live.intent.extra.story.type.array");
                                    boolean[] booleanArray = bundle.getBooleanArray("live.intent.extra.PSEUDO_LIVING_STATUS");
                                    long j4 = bundle.getLong("live.intent.extra.ROOM_ID");
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    ArrayList arrayList3 = new ArrayList();
                                    String string2 = bundle.getString("link_user_id");
                                    String string3 = bundle.getString("joint_anchor_id");
                                    if (string2 != null) {
                                        j2 = Long.parseLong(string2);
                                    } else {
                                        j2 = 0;
                                    }
                                    if (string3 != null) {
                                        j3 = Long.parseLong(string3);
                                    } else {
                                        j3 = 0;
                                    }
                                    ArrayList arrayList4 = new ArrayList();
                                    ArrayList arrayList5 = new ArrayList();
                                    for (int i3 = 0; i3 < longArray.length; i3++) {
                                        if (!arrayList.contains(Long.valueOf(longArray[i3]))) {
                                            arrayList.add(Long.valueOf(longArray[i3]));
                                            if (booleanArray != null && i3 < booleanArray.length) {
                                                arrayList4.add(Boolean.valueOf(booleanArray[i3]));
                                            }
                                            if (longArray2 != null && i3 < longArray2.length) {
                                                if (longArray[i3] == j4) {
                                                    arrayList2.add(Long.valueOf(j2));
                                                } else {
                                                    arrayList2.add(Long.valueOf(longArray2[i3]));
                                                }
                                            }
                                            if (longArray3 != null && i3 < longArray3.length) {
                                                if (longArray[i3] == j4) {
                                                    arrayList3.add(Long.valueOf(j3));
                                                } else {
                                                    arrayList3.add(Long.valueOf(longArray3[i3]));
                                                }
                                            }
                                            if (intArray != null && i3 < intArray.length) {
                                                arrayList5.add(Integer.valueOf(intArray[i3]));
                                            }
                                        }
                                    }
                                    InterfaceC272730Afk interfaceC272730Afk4 = (InterfaceC272730Afk) c1161304ZkLJI.LIZ(InterfaceC272730Afk.class);
                                    if (((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZ()) {
                                        c271670Ae2.LIZJ = new C279570Aqm(interfaceC272730Afk4.lT0().getLifecycle(), arrayList, arrayList5, arrayList4, bundle, arrayList2, arrayList3);
                                    } else {
                                        c271670Ae2.LIZJ = new C278660ApJ(interfaceC272730Afk4.lT0().getLifecycle(), arrayList, arrayList5, arrayList4, bundle, C273780AhR.LIZ(c1161304ZkLJI.LJFF), arrayList2, arrayList3);
                                    }
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            if (((Long) arrayList.get(i4)).longValue() == j4) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        } else {
                                            i4 = i;
                                            break;
                                        }
                                    }
                                    C272100Aej.LIZ(c271670Ae2, longArray);
                                    i = i4;
                                } else if (z3) {
                                    List<Room> arrayList6 = new ArrayList<>();
                                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                                    if (XTabRoomCacheService.LJIILLIIL(string)) {
                                        XTabRoomCacheService.INSTANCE.getClass();
                                        InterfaceC279550Aqk interfaceC279550AqkLJIILL = XTabRoomCacheService.LJIILL(string);
                                        arrayList6 = interfaceC279550AqkLJIILL.getRoomList();
                                        interfaceC279550AqkLJIILL.setDraw(1);
                                        j = 0;
                                        interfaceC279550AqkLJIILL.setDrawRoomId(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                        interfaceC279550AqkLJIILL.LJIIIZ(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
                                    } else {
                                        j = 0;
                                        if (iHostBusiness != null && iHostBusiness.getTabliveUnbindLiveInitOpt()) {
                                            XTabRoomCacheService xTabRoomCacheService = XTabRoomCacheService.INSTANCE;
                                            arrayList6 = xTabRoomCacheService.getRoomList();
                                            xTabRoomCacheService.setDraw(1);
                                            xTabRoomCacheService.setDrawRoomId(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                            xTabRoomCacheService.LJIIIZ(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
                                        } else {
                                            InterfaceC2267101Dhh xTabRoomCacheService2 = TTLiveService.getLiveService().getXTabRoomCacheService();
                                            if (xTabRoomCacheService2 != null) {
                                                arrayList6 = xTabRoomCacheService2.getRoomList();
                                                xTabRoomCacheService2.setDraw(1);
                                                xTabRoomCacheService2.setDrawRoomId(bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                                xTabRoomCacheService2.LJIIIZ(UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
                                            }
                                        }
                                    }
                                    c271670Ae2.LIZJ = new DouyinXTabListProvider(bundle, arrayList6, interfaceC272730Afk.lT0(), string, i);
                                } else {
                                    j = 0;
                                    c271670Ae2.LIZJ = new C272190Aes(bundle);
                                    C272100Aej.LIZ(c271670Ae2, bundle.getLong("live.intent.extra.ROOM_ID", 0L));
                                }
                            }
                            z4 = true;
                            j = 0;
                        }
                        j = 0;
                    }
                    InterfaceC272740Afl interfaceC272740Afl = c271670Ae2.LIZJ;
                    if ((interfaceC272740Afl instanceof ILiveRoomPersonalizedBackup) && ((ILiveRoomPersonalizedBackup) interfaceC272740Afl).getPersonalizedContext() != null) {
                        ((ILiveRoomPersonalizedBackup) c271670Ae2.LIZJ).getPersonalizedContext().configPreviewLandscapeEnter(z);
                        ((ILiveRoomPersonalizedBackup) c271670Ae2.LIZJ).getPersonalizedContext().LIZIZ();
                        ((ILiveRoomPersonalizedBackup) c271670Ae2.LIZJ).getPersonalizedContext().configCurrentContentCategory(c1161304ZkLJI.LJIIJJI, c1161304ZkLJI.LJIILL);
                        long jHashCode = c1161304ZkLJI.LIZ(C04JT.class).hashCode();
                        IPersonalizedContext personalizedContext = ((ILiveRoomPersonalizedBackup) c271670Ae2.LIZJ).getPersonalizedContext();
                        if (personalizedContext == null) {
                            C277840Anz c277840Anz = C277830Any.LIZ;
                        } else {
                            C277830Any.LJ.put(Long.valueOf(jHashCode), personalizedContext);
                        }
                    }
                    if (c271670Ae2.LJJIFFI) {
                        AbstractC272200Aet abstractC272200Aet2 = c271670Ae2.LIZJ;
                        if ((abstractC272200Aet2 instanceof DrawRoomListProvider) || (abstractC272200Aet2 instanceof C278660ApJ)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("status", 1);
                                jSONObject.put("enter_from_merge", c1161304ZkLJI.LJ);
                                jSONObject.put("enter_method", c1161304ZkLJI.LJFF);
                                jSONObject.put("feed_url", str);
                                jSONObject.put("provider", c271670Ae2.LIZJ.getClass().getSimpleName());
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.boo2.ses.ses9", "inandselipro8enex", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            LiveTracingMonitor.LIZLLL("ttlive_nested_fragment_inner_draw", LiveTracingMonitor.EventModule.INNER_DRAW, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject2, null, jSONObject);
                        }
                    }
                    c271890AeOLJ.LIZJ = enterLiveExtra;
                    c271890AeOLJ.LJII = Boolean.valueOf(z2);
                    c271890AeOLJ.LJ = Boolean.valueOf(z4);
                    c271890AeOLJ.LJI = i;
                    C273650AhE.LIZ.LIZ.clear();
                    boolean z6 = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", false);
                    c271890AeOLJ.LIZLLL = z6;
                    C278020AoH.LJIILL().LJI = z6;
                    C278020AoH.LJIILL().LJIIIIZZ = j;
                    if (ServiceManager.getService(IRoomModuleService.class) != null && interfaceC272730Afk.lT0() != null) {
                        ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newLiveEndTabGuideManager(c1161304ZkLJI.LJIILJJIL, interfaceC272730Afk.lT0(), c271670Ae2.LIZJ);
                    }
                    C278020AoH.LJIILL().LJIIJ = bundle.getInt("live.intent.extra.DRAWER_JUMP_FROM", 0);
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveShareLog.class);
                    if (filter != null) {
                        filter.remove("from_user_id");
                        String string4 = bundle.getString("share_user_id", null);
                        if (!TextUtils.isEmpty(string4)) {
                            filter.put("from_user_id", string4);
                        }
                    }
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter2 instanceof C274770Aj2) {
                        ((C274770Aj2) filter2).LJIILL = i;
                    }
                    LiveInnerCommonController liveInnerCommonController = c271670Ae2.LJJII;
                    String str2 = c1161304ZkLJI.LJ;
                    String str3 = c1161304ZkLJI.LJFF;
                    AbstractC272200Aet abstractC272200Aet3 = c271670Ae2.LIZJ;
                    liveInnerCommonController.LIZIZ = str2;
                    liveInnerCommonController.LIZJ = str3;
                    liveInnerCommonController.LIZ().LIZIZ(str2, str3, abstractC272200Aet3, bundle);
                }
            };
            ?? r0 = ((SessionContainerContextInitBusiness) aLambdaS280S0300000_6.l2).a;
            if (r0 != 0) {
                c0bc0.LJFF = r0;
            }
            list.add(c0bc0);
            ((List) aLambdaS280S0300000_6.l1).add(new C1160604Zd());
            List list2 = (List) aLambdaS280S0300000_6.l1;
            C271890AeO c271890AeO2 = (C271890AeO) ((SessionContainerContextInitBusiness) aLambdaS280S0300000_6.l2).a;
            if (c271890AeO2 != null) {
                c272950Ag6 = c271890AeO2.LJJIIJ;
            } else {
                c272950Ag6 = null;
            }
            list2.add(new C0BC0<C1161304Zk, LiveContext>(c272950Ag6) { // from class: X.04Zn
                public final C272950Ag6 LJI;

                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "SessionLoadFirstRoomTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("RoomSessionTaskConst_SessionFeedInnerContextInitTask");
                    return arrayList;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    C271890AeO c271890AeO3 = (C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data");
                    C271670Ae2 c271670Ae2 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    InterfaceC272480AfL interfaceC272480AfL = (InterfaceC272480AfL) LJI().LIZ(InterfaceC272480AfL.class);
                    if (c271670Ae2.LIZJ != null) {
                        String string = LJI().LJIILJJIL.getString("live.intent.extra.ENTER_LIVE_SOURCE");
                        String str = c271890AeO3.LJIJJ;
                        interfaceC272480AfL.Mj1(LJI().LIZLLL, c271890AeO3.LIZJ, this.LJI, string, str);
                        interfaceC272480AfL.iA();
                    }
                }

                {
                    this.LJI = c272950Ag6;
                }
            });
            ((List) aLambdaS280S0300000_6.l1).add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.04Zi
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "SessionPlayerInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("RoomSessionTaskConst_SessionFeedInnerContextInitTask");
                    return arrayList;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    Object objCreateFailure;
                    C277150Ams c277150Ams;
                    Object obj = null;
                    try {
                        C1161304Zk c1161304ZkLJI = LJI();
                        if (c1161304ZkLJI != null) {
                            objCreateFailure = (C271670Ae2) c1161304ZkLJI.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.new2.bu.pl.ses.tas.SessionPlayerInitTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    C271670Ae2 c271670Ae2 = (C271670Ae2) obj;
                    if (c271670Ae2 != null && (c277150Ams = c271670Ae2.LJII) != null) {
                        PlatformPlayerInnerDrawOptimizer.LIZ.attachInnerDraw(c277150Ams);
                        ALogger.i("SessionPlayerInitTask", "exe attachInnerDraw");
                    }
                }
            });
            ((List) aLambdaS280S0300000_6.l1).add(new C272280Af1());
        } else {
            ((List) aLambdaS280S0300000_6.l1).add(new C272110Aek());
        }
        List list3 = (List) aLambdaS280S0300000_6.l1;
        C0BC0<C1161304Zk, C271890AeO> c0bc02 = new C0BC0<C1161304Zk, C271890AeO>() { // from class: X.0AeZ
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "HandlerBackRoomInitTask";
            }

            @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
            public final List<String> LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                long j;
                LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
                LiveMultiTabHandler.LJIILJJIL(LJI().LJIIJJI, LJI().LJIILJJIL);
                if (LJ().LJIILJJIL != null) {
                    if (LJI().LJIILJJIL != null) {
                        j = LJI().LJIILJJIL.getLong("live.intent.extra.ROOM_ID");
                    } else {
                        j = 0;
                    }
                    LJ().LJIILJJIL.LIZLLL(j);
                }
            }
        };
        ?? r02 = ((SessionContainerContextInitBusiness) aLambdaS280S0300000_6.l2).a;
        if (r02 != 0) {
            c0bc02.LJFF = r02;
        }
        list3.add(c0bc02);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS280S0300000_6 r6) {
        /*
            com.minigame.merge.miniapp.business.rank.RankFailDialog r3 = new com.minigame.merge.miniapp.business.rank.RankFailDialog
            java.lang.Object r0 = r6.l2
            com.minigame.merge.miniapp.business.rank.RankServiceImpl r0 = (com.minigame.merge.miniapp.business.rank.RankServiceImpl) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r5 = r0.getAppContext()
            X.0Bpn r4 = new X.0Bpn
            java.lang.Object r2 = r6.l2
            com.minigame.merge.miniapp.business.rank.RankServiceImpl r2 = (com.minigame.merge.miniapp.business.rank.RankServiceImpl) r2
            java.lang.Object r1 = r6.l1
            X.1C2L r1 = (X.C1C2L) r1
            java.lang.Object r0 = r6.l0
            com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback r0 = (com.bytedance.minigame.merge.appbase.service.protocol.rank.RankListDataCallback) r0
            r4.<init>()
            r3.<init>(r5, r4)
            java.lang.Object r0 = r6.l2
            com.minigame.merge.miniapp.business.rank.RankServiceImpl r0 = (com.minigame.merge.miniapp.business.rank.RankServiceImpl) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Activity r0 = r0.getCurrentActivity()
            r4 = 0
            if (r0 == 0) goto L87
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L87
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto L87
            int r1 = r0.orientation
            r0 = 1
            if (r1 != r0) goto L87
        L3e:
            r2 = 0
            if (r0 == 0) goto L65
            r0 = 2131887307(0x7f1204cb, float:1.9409217E38)
            r3.setStyle(r4, r0)
            java.lang.Object r0 = r6.l2
            com.minigame.merge.miniapp.business.rank.RankServiceImpl r0 = (com.minigame.merge.miniapp.business.rank.RankServiceImpl) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Activity r1 = r0.getCurrentActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L62
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L62
            androidx.fragment.app.FragmentManager r0 = r1.getSupportFragmentManager()
            r3.show(r0, r2)
        L62:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L65:
            r0 = 2131887308(0x7f1204cc, float:1.940922E38)
            r3.setStyle(r4, r0)
            java.lang.Object r0 = r6.l2
            com.minigame.merge.miniapp.business.rank.RankServiceImpl r0 = (com.minigame.merge.miniapp.business.rank.RankServiceImpl) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.app.Activity r1 = r0.getCurrentActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L62
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L62
            androidx.fragment.app.FragmentManager r0 = r1.getSupportFragmentManager()
            r3.show(r0, r2)
            goto L62
        L87:
            r0 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS280S0300000_6.invoke$11(kotlin.jvm.internal.ALambdaS280S0300000_6):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        IHostPerformanceHelper iHostPerformanceHelperLJII;
        Handler handler;
        C1128904My c1128904My;
        C1128804Mx c1128804Mx = (C1128804Mx) aLambdaS280S0300000_6.l1;
        Integer num = null;
        if ((c1128804Mx instanceof C1128904My) && (c1128904My = (C1128904My) c1128804Mx) != null) {
            num = c1128904My.LIZ;
        }
        CommonComponentsBusiness commonComponentsBusiness = (CommonComponentsBusiness) aLambdaS280S0300000_6.l2;
        final C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l0;
        commonComponentsBusiness.getClass();
        if (num != null) {
            if (num.intValue() == 1) {
                c1161304Zk.getClass();
                C21694319oY.LJI().LJIIIIZZ(c1161304Zk.LJIIJJI);
                C273230AgY c273230AgY = C273240AgZ.LIZ;
                long j = c273230AgY.LIZLLL;
                if (j > 0) {
                    C273240AgZ.LIZ(c273230AgY.LIZIZ, c1161304Zk.LJIIJJI);
                    Handler handler2 = c1161304Zk.LJIJI;
                    if (handler2 != null) {
                        handler2.postDelayed(new Runnable() { // from class: X.0AgU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C273240AgZ.LIZ(70, c1161304Zk.LJIIJJI);
                            }
                        }, j);
                    }
                }
                if (C273360Agl.LIZ.getValue().LIZIZ) {
                    ALogger.i("LiveAnimDelay", "open animation delay when scroll");
                    C273180AgT.LIZ();
                }
                C273200AgV c273200AgV = C273210AgW.LIZ;
                int i = c273200AgV.LIZLLL;
                if (i == 1) {
                    long j2 = c273200AgV.LIZJ;
                    if (c273200AgV.LIZ && j2 > 0) {
                        C273210AgW.LIZ(true);
                        C1161304Zk c1161304Zk2 = commonComponentsBusiness.c;
                        if (c1161304Zk2 != null && (handler = c1161304Zk2.LJIJI) != null) {
                            handler.postDelayed(new Runnable() { // from class: X.0AgX
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C273210AgW.LIZ(false);
                                }
                            }, j2);
                        }
                    }
                    ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when scroll 1");
                } else if (i == 2 && c273200AgV.LIZ) {
                    C273210AgW.LIZ(true);
                    ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when scroll 2");
                }
            }
            if (num.intValue() == 0) {
                C273360Agl c273360Agl = C273360Agl.LIZ;
                if (c273360Agl.getValue().LIZIZ) {
                    ALogger.i("LiveAnimDelay", "close animation delay after scroll idle 3s");
                    long j3 = c273360Agl.getValue().LIZJ;
                    C04QB hostService = TTLiveSDKContext.getHostService();
                    if (hostService != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
                        iHostPerformanceHelperLJII.closePeriodAnimDelay(j3);
                    }
                }
                C273200AgV c273200AgV2 = C273210AgW.LIZ;
                if (c273200AgV2.LIZLLL == 2 && c273200AgV2.LIZ) {
                    C273210AgW.LIZ(false);
                    ALogger.d("LiveBlockJitUtil", "requestBlockJitCompile when scroll 2");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        String string;
        int strategy = WidgetFrameworkOptHelper.getStrategy();
        if (strategy != 0) {
            if (strategy != 1) {
                if (strategy != 2) {
                    if (strategy == 3) {
                        WidgetFrameworkOptHelper.LJFF();
                    }
                } else {
                    C274470AiY.LIZ();
                }
            } else {
                WidgetFrameworkOptHelper.LJFF();
            }
        } else {
            C273060AgH c273060AgH = (C273060AgH) ((CommonComponentsBusiness) aLambdaS280S0300000_6.l2).a;
            if (c273060AgH != null) {
                c273060AgH.LIZJ = WidgetFrameworkOptHelper.LJFF();
            }
        }
        InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) ((C1161304Zk) aLambdaS280S0300000_6.l0).LIZ(InterfaceC272730Afk.class);
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.setIsAnchor(false);
        }
        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager2 != null) {
            iPerformanceManager2.setIsLive(false);
        }
        IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager3 != null) {
            iPerformanceManager3.startTimerMonitor(interfaceC272730Afk.c91());
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_from_longer_video_horizontal", ((C271890AeO) ((C1161304Zk) aLambdaS280S0300000_6.l0).LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJIL);
        Bundle bundle2 = ((C1161304Zk) aLambdaS280S0300000_6.l0).LJIIIIZZ;
        String string2 = null;
        if (bundle2 != null) {
            string = bundle2.getString("enter_method");
        } else {
            string = null;
        }
        bundle.putString("enter_method", string);
        Bundle bundle3 = ((C1161304Zk) aLambdaS280S0300000_6.l0).LJIIIIZZ;
        if (bundle3 != null) {
            string2 = bundle3.getString("enter_from_merge");
        }
        bundle.putString("enter_from_merge", string2);
        IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager4 != null) {
            iPerformanceManager4.onEnterRoom(bundle);
        }
        ((List) aLambdaS280S0300000_6.l1).add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.0Ae6
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "ObjectAcceleratedOptInitTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                if (C1126204Lx.LIZ.getValue().booleanValue()) {
                    IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
                    if (iAcceleratedService != null) {
                        iAcceleratedService.getGlobalLiveLifecycle(1).onExit();
                        return;
                    }
                    return;
                }
                if (C04SD.LIZ("widget_preload") && C274420AiT.LIZ.getValue().booleanValue()) {
                    if (ServiceManager.getService(ISummerService.class) != null) {
                        ALogger.i("BDLog", "ObjectAcceleratedOptInitTask Async cancelTask");
                        ((ISummerService) ServiceManager.getService(ISummerService.class)).cancelTask(1);
                    } else {
                        ALogger.e("BDLog", "ObjectAcceleratedOptInitTask Async cancelTask failed");
                    }
                }
                if (C274430AiU.LIZ.getValue().booleanValue()) {
                    if (ServiceManager.getService(ISummerService.class) != null) {
                        ALogger.i("BDLog", "ObjectAcceleratedOptInitTask Sync cancelTask");
                        ((ISummerService) ServiceManager.getService(ISummerService.class)).cancelTask(2);
                    } else {
                        ALogger.e("BDLog", "ObjectAcceleratedOptInitTask Sync cancelTask failed");
                    }
                }
                if (!C04SD.LIZ("assets_preload") || !C273460Agv.LIZ.getValue().booleanValue()) {
                    return;
                }
                if (ServiceManager.getService(ISummerService.class) != null) {
                    ALogger.i("BDLog", "ObjectAcceleratedOptInitTask Sync cancelTask");
                    ((ISummerService) ServiceManager.getService(ISummerService.class)).cancelTask(4);
                } else {
                    ALogger.e("BDLog", "ObjectAcceleratedOptInitTask Sync cancelTask failed");
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS280S0300000_6 aLambdaS280S0300000_6) {
        C651402Zh<Object, String> c651402Zh;
        ((CommonComponentsBusiness) aLambdaS280S0300000_6.l2).getClass();
        C0H23 c0h23 = ((CommonComponentsBusiness) aLambdaS280S0300000_6.l2).b;
        if (c0h23 != null) {
            c0h23.LIZ();
        }
        ((CommonComponentsBusiness) aLambdaS280S0300000_6.l2).b = null;
        C0BC0<C1161304Zk, C273060AgH> c0bc0 = new C0BC0<C1161304Zk, C273060AgH>() { // from class: X.0Aed
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "PerformanceMonitorReleaseTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    iFeatureService.onLiveRoomFragmentDestroy();
                }
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    iPerformanceManager.onModuleStop("stream");
                }
                IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager2 != null) {
                    iPerformanceManager2.onExitRoom();
                }
                InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) LJI().LIZ(InterfaceC272730Afk.class);
                IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager3 != null) {
                    iPerformanceManager3.stopTimerMonitor(interfaceC272730Afk.c91());
                }
                IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager4 != null) {
                    iPerformanceManager4.release(interfaceC272730Afk.c91());
                }
                int strategy = WidgetFrameworkOptHelper.getStrategy();
                if (strategy != 0) {
                    if (strategy != 1) {
                        if (strategy != 2) {
                            if (strategy == 3) {
                                WidgetFrameworkOptHelper.stopFWatchDog();
                                return;
                            }
                            return;
                        }
                        C274470AiY.LIZIZ();
                        return;
                    }
                    WidgetFrameworkOptHelper.stopFWatchDog();
                    return;
                }
                WidgetFrameworkOptHelper.LJI(LJ().LIZJ);
            }
        };
        C1161304Zk c1161304Zk = (C1161304Zk) aLambdaS280S0300000_6.l0;
        CommonComponentsBusiness commonComponentsBusiness = (CommonComponentsBusiness) aLambdaS280S0300000_6.l2;
        c0bc0.LJ = c1161304Zk;
        c0bc0.LJFF = commonComponentsBusiness.a;
        c0bc0.run();
        ILiveBrightnessService iLiveBrightnessService = (ILiveBrightnessService) ServiceManager.getService(ILiveBrightnessService.class);
        if (iLiveBrightnessService != null) {
            iLiveBrightnessService.reset();
        }
        if (!LiveRoomMemoryCacheOptUtils.LIZ() && (c651402Zh = C075U.LIZ().LIZ) != null) {
            synchronized (c651402Zh) {
                c651402Zh.LIZJ(-1);
            }
        }
        ActivityLifeObserver.getInstance().unregister(C273740AhN.LIZ);
        ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
        C18CU.LIZ(C18CC.LIZLLL, null);
        if (!C935310aL0.LIZ) {
            C935310aL0.LIZ().getClass();
            C935310aL0.LIZIZ();
        }
        C277260An3.LIZ();
        if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
            JatoOptDrawableCache.clearDrawableCache();
        }
        ViewPools.INSTANCE.forceRelease();
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            iBaseBrowserService.dismissAllWebDialogs(((C1161304Zk) aLambdaS280S0300000_6.l0).LJIIJJI);
        }
        List list = (List) aLambdaS280S0300000_6.l1;
        final C272620AfZ c272620AfZ = ((CommonComponentsBusiness) aLambdaS280S0300000_6.l2).d;
        list.add(new C272030Aec(c272620AfZ) { // from class: X.0Adu
            public final AnonymousClass0681 LJI;

            @Override // X.C272030Aec, X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SessionBaseComponentsReleaseTask";
            }

            @Override // X.C272030Aec, X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.C272030Aec, X.InterfaceC2270431Dn4
            public final void run() {
                super.run();
                LiveRoomNumberCounter.Companion.getClass();
                LiveRoomNumberCounter.LIZ = 1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDestroy");
                sb.append(((InterfaceC272500AfN) LJI().LIZ(InterfaceC272500AfN.class)).getCurrentFragment());
                C04O4.LIZIZ(StringBuilderCache.release(sb));
                LiveInnerIndependentManager.LJII(LJI().LJIIJJI);
                C1557505wY.LIZ();
                C276670Am6.LIZIZ().LJ();
                C1905007Rl.LIZ = false;
                C1905007Rl.LIZJ = false;
                C1905007Rl.LIZIZ = null;
                InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) LJI().LIZ(InterfaceC272730Afk.class);
                PreviewLandScapeUtils.INSTANCE.clear(interfaceC272730Afk.c91(), false);
                PreviewCleanScreenUtils.INSTANCE.clear(interfaceC272730Afk.c91(), false);
                long jHashCode = LJI().LIZ(C04JT.class).hashCode();
                Map<Long, IPersonalizedContext> map = C277830Any.LJ;
                if (map.containsKey(Long.valueOf(jHashCode))) {
                    map.remove(Long.valueOf(jHashCode));
                }
                C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this.LJI);
                C1713006gX.LIZLLL().LJ().release();
                C04N6.LIZ = false;
            }

            {
                Intrinsics.checkNotNullParameter(c272620AfZ, "recordRecordStatusChangeListener");
                this.LJI = c272620AfZ;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS280S0300000_6(RankServiceImpl rankServiceImpl, C1C2L c1c2l, RankListDataCallback rankListDataCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = rankServiceImpl;
        this.l1 = c1c2l;
        this.l0 = rankListDataCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS280S0300000_6(C1128804Mx c1128804Mx, CommonComponentsBusiness commonComponentsBusiness, C1161304Zk c1161304Zk, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1128804Mx;
        this.l2 = commonComponentsBusiness;
        this.l0 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS280S0300000_6(List list, List<C0BC0<C1161304Zk, ?>> list2, SessionContainerContextInitBusiness sessionContainerContextInitBusiness, C1161304Zk c1161304Zk) {
        super(0);
        this.$t = c1161304Zk;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = sessionContainerContextInitBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS280S0300000_6(C271670Ae2 c271670Ae2, LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness, C1161304Zk c1161304Zk, int i) {
        super(0);
        this.$t = i;
        this.l1 = c271670Ae2;
        this.l2 = liveRoomSlideTipsBusiness;
        this.l0 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS280S0300000_6(C1161304Zk c1161304Zk, C1128804Mx c1128804Mx, LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1161304Zk;
        this.l1 = c1128804Mx;
        this.l2 = liveRoomSlideTipsBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS280S0300000_6(VirtualContainerInitBusiness virtualContainerInitBusiness, VirtualContainerInitBusiness virtualContainerInitBusiness2, C1161304Zk c1161304Zk, List<C0BC0<C1161304Zk, ?>> list) {
        super(0);
        this.$t = list;
        this.l2 = virtualContainerInitBusiness;
        this.l0 = virtualContainerInitBusiness2;
        this.l1 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS280S0300000_6(SimpleComponentsBusiness simpleComponentsBusiness, SimpleComponentsBusiness simpleComponentsBusiness2, C1161304Zk c1161304Zk, List<C0BC0<C1161304Zk, ?>> list) {
        super(0);
        this.$t = list;
        this.l2 = simpleComponentsBusiness;
        this.l0 = simpleComponentsBusiness2;
        this.l1 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS280S0300000_6(Ref.BooleanRef booleanRef, C0B94 c0b94, Disposable disposable, int i) {
        super(0);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = c0b94;
        this.l2 = disposable;
    }
}
