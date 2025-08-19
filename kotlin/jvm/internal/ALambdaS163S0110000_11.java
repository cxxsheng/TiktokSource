package kotlin.jvm.internal;

import X.C0IVI;
import X.C472780IZd;
import X.C483820IrR;
import X.C483860IrV;
import X.InterfaceC483850IrU;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.annie.BdpLynxConfigService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.minigame.merge.miniapp.base.MiniGamePreloadAB;
import com.minigame.merge.miniapp.base.MiniGameSetupEngineAB;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsworker.preload.WebImageCachePool;
import com.tt.miniapp.livecast.LiveCastUtil;
import com.tt.miniapp.livecast.core.LiveBizActionHandler;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.lift.LiftLayout;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS163S0110000_11 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(MiniAppFileDao miniAppFileDao, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppFileDao;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(BdpAppContext bdpAppContext, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = subscribeFeedServiceImpl;
        this.z1 = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, TMGRuntime tMGRuntime, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = favoriteServiceImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        MiniAppMetaInfo metaInfo = (MiniAppMetaInfo) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        return WebImageCachePool.getRequestLcpImageWithMetaCn(metaInfo, aLambdaS163S0110000_11.z1, ((SchemaInfo) aLambdaS163S0110000_11.l0).getStartPagePath());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, MiniAppLiveCastWrapper miniAppLiveCastWrapper, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = miniAppLiveCastWrapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS163S0110000_11 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r4 = (com.bytedance.bdp.appbase.chain.Flow) r4
            java.lang.String r0 = "$this$map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r2 = r3.z1
            java.lang.Object r0 = r3.l0
            com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl r0 = (com.bytedance.bdp.app.miniapp.se.favorite.FavoriteServiceImpl) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r0.getAppContext()
            java.lang.Class<com.bytedance.bdp.app.miniapp.se.account.UserInfoManager> r0 = com.bytedance.bdp.app.miniapp.se.account.UserInfoManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.se.account.UserInfoManager r0 = (com.bytedance.bdp.app.miniapp.se.account.UserInfoManager) r0
            com.tt.miniapp.manager.UserInfoManagerFlavor$UserInfo r0 = r0.getHostClientUserInfo()
            boolean r1 = r0.isLogin
            boolean r0 = r3.z1
            if (r0 != 0) goto L31
            java.util.LinkedHashSet r0 = com.tt.miniapp.process.bridge.InnerHostProcessBridge.getFavoriteSet()
            if (r0 != 0) goto L2b
        L29:
            if (r1 != 0) goto L2e
        L2b:
            r4.cancel()
        L2e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            if (r2 == 0) goto L2b
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS163S0110000_11.invoke$1(kotlin.jvm.internal.ALambdaS163S0110000_11, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!aLambdaS163S0110000_11.z1) {
            return null;
        }
        BdpLogger.i("live_cast_importance_key", "MiniAppLiveCaster start requestLiveBizStopCast onSucceed");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS163S0110000_11.l0;
        miniAppLiveCastWrapper.actionHandler.requestLiveBizStopCast(miniAppLiveCastWrapper.appId, new LiveBizActionHandler.LiveCastResultCallback<Object>() { // from class: com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper$stopLiveCast$2$1
            @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler.LiveCastResultCallback
            public void onError(Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                BdpLogger.i("live_cast_importance_key", "MiniAppLiveCaster requestLiveBizStopCast onError", tr.getMessage());
                puppetValueSuspendChain.error(tr);
            }

            @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler.LiveCastResultCallback
            public void onSucceed(Object obj3) {
                BdpLogger.i("live_cast_importance_key", "MiniAppLiveCaster requestLiveBizStopCast onSucceed", obj3);
                puppetValueSuspendChain.resume(null);
            }
        }, null);
        return (Throwable) puppetValueSuspendChain.suspend();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        boolean z = aLambdaS163S0110000_11.z1;
        boolean z2 = ((UserInfoManager) ((com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl) aLambdaS163S0110000_11.l0).getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF;
        if (!aLambdaS163S0110000_11.z1) {
            C483820IrR.LIZ();
        } else {
            if (!z || !z2) {
            }
            return Unit.INSTANCE;
        }
        map.cancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) throws Event {
        Flow map = (Flow) obj;
        Event event = (Event) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (event == null) {
            if (MiniGamePreloadAB.LIZ()) {
                final TMGRuntime tMGRuntime = (TMGRuntime) aLambdaS163S0110000_11.l0;
                final boolean z = aLambdaS163S0110000_11.z1;
                BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0IWU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        tMGRuntime.LJI(z);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw event;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, com.minigame.merge.miniapp.business.favorite.FavoriteServiceImpl favoriteServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = favoriteServiceImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasSidebar:");
        sb.append(aLambdaS163S0110000_11.z1);
        BdpLogger.i("VideoInspireManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://minigame.zijieapi.com/mgplatform/api/apps/ad/get_backup_config?has_side_bar=");
        sb2.append(aLambdaS163S0110000_11.z1);
        String strRelease = StringBuilderCache.release(sb2);
        BdpRequest bdpRequest = new BdpRequest();
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS163S0110000_11.l0;
        bdpRequest.setMethod("GET");
        bdpRequest.setUrl(strRelease);
        bdpRequest.setFromSource(BdpRequest.FromSource.ad);
        bdpRequest.setSchemaInfo(bdpAppContext.getAppInfo().getSchemeInfo());
        bdpRequest.setNeedAddCommonParam(true);
        return ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).request(((BdpAppContext) aLambdaS163S0110000_11.l0).getApplicationContext(), bdpRequest);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.errInfo.errCode == DefLocalErrorCode.success.code) {
            ((SubscribeFeedServiceImpl) aLambdaS163S0110000_11.l0).isExitUserSubscribed = Boolean.valueOf(aLambdaS163S0110000_11.z1);
            ((SubscribeFeedServiceImpl) aLambdaS163S0110000_11.l0).updateExitSubscribeTemplate();
            ((SubscribeFeedServiceImpl) aLambdaS163S0110000_11.l0).notifyUserSubscribeFeedStatusChange(aLambdaS163S0110000_11.z1);
        }
        return new Pair(Integer.valueOf(it.errInfo.errCode), it.errInfo.msg);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        boolean zOptBoolean;
        boolean z;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(Settings.SCWEBGL_CONFIG_ANDROID.toString());
        if (jSONObjectLIZLLL != null) {
            zOptBoolean = jSONObjectLIZLLL.optBoolean(Settings.ScwebglConfigAndroid.ENABLE_SETUP_ENGINE.toString(), true);
        } else {
            zOptBoolean = true;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mgl--- enableUnitySetupEngine = ");
        sb.append(zOptBoolean);
        sb.append(", scConfig is null = ");
        if (jSONObjectLIZLLL == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("TMGRuntime", objArr);
        if (th == null) {
            Lazy lazy = MiniGameSetupEngineAB.LIZ;
            if (((Boolean) MiniGameSetupEngineAB.LIZ.getValue()).booleanValue() || (aLambdaS163S0110000_11.z1 && zOptBoolean)) {
                BdpLogger.i("TMGRuntime", "pre send setupEngine start");
                ((TMGRuntime) aLambdaS163S0110000_11.l0).LJIIJJI().start();
            }
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        AppbrandSinglePage currentPage;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((BdpAppContext) aLambdaS163S0110000_11.l0).getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            final LiftLayout mContentView = currentPage.getMContentView();
            final BdpTitleBar titleBar = currentPage.getTitleBar();
            if (mContentView.getWidth() > 0 && mContentView.getHeight() > 0) {
                Context context = mContentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "contentView.context");
                return LiveCastUtil.getLiveCastRectInternal(context, mContentView, titleBar, aLambdaS163S0110000_11.z1);
            }
            final PuppetValue puppetValueSuspendChain = map.suspendChain();
            final boolean z = aLambdaS163S0110000_11.z1;
            TimonTransmit.android_view_View_post(mContentView, new Runnable() { // from class: com.tt.miniapp.livecast.LiveCastUtil$getLiveCastRect$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PuppetValue<Rect> puppetValue = puppetValueSuspendChain;
                    Context context2 = mContentView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "contentView.context");
                    puppetValue.resume(LiveCastUtil.getLiveCastRectInternal(context2, mContentView, titleBar, z));
                }
            });
            return (Rect) puppetValueSuspendChain.suspend();
        }
        throw new IllegalStateException("appbrand currentPage is null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = bdpAppContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!aLambdaS163S0110000_11.z1) {
            return null;
        }
        BdpLogger.i("live_cast_importance_key", "MiniGameLiveCaster start requestLiveBizStopCast onSucceed");
        final PuppetValue puppetValueSuspendChain = map.suspendChain();
        MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS163S0110000_11.l0;
        C483860IrV c483860IrV = miniGameLiveCastWrapper.LIZJ;
        String appId = miniGameLiveCastWrapper.LIZ;
        InterfaceC483850IrU<Object> interfaceC483850IrU = new InterfaceC483850IrU<Object>() { // from class: X.0IrY
            @Override // X.InterfaceC483850IrU
            public final void onError(Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                BdpLogger.i("live_cast_importance_key", "MiniGameLiveCaster requestLiveBizStopCast onError", tr.getMessage());
                puppetValueSuspendChain.error(tr);
            }

            @Override // X.InterfaceC483850IrU
            public final void onSucceed(Object obj3) {
                BdpLogger.i("live_cast_importance_key", "MiniGameLiveCaster requestLiveBizStopCast onSucceed", obj3);
                puppetValueSuspendChain.resume(null);
            }
        };
        c483860IrV.getClass();
        Intrinsics.checkNotNullParameter(appId, "appId");
        synchronized (c483860IrV) {
            c483860IrV.LIZLLL = interfaceC483850IrU;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCasterDelegate requestLiveBizStopCast appId");
        sb.append(appId);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DouyinHostIpcProviderImpl notifyLiveBizStopCast appId ");
        sb2.append(appId);
        sb2.append(" extraParam:");
        sb2.append((Object) null);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
        MiniGameEventBridge.INSTANCE.dispatchEventAsync(appId, "on_live_biz_stop_cast", null);
        return (Throwable) puppetValueSuspendChain.suspend();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, SchemaInfo schemaInfo, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = schemaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS163S0110000_11 aLambdaS163S0110000_11, Object obj, Object obj2) {
        String lynxConfig;
        AppConfig appConfigLJFF;
        String startPage;
        C0IVI c0ivi;
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) aLambdaS163S0110000_11.l0;
        AppConfig appConfig = miniAppFileDao.LIZIZ;
        if (appConfig != null && (!aLambdaS163S0110000_11.z1 || appConfig.appConfigJson.length() != 0 || !miniAppFileDao.metaInfo.LJIJJLI)) {
            return appConfig;
        }
        map.put("PARSE_JSON_BEGIN_TS", Long.valueOf(System.currentTimeMillis()));
        map.put("PARSE_JSON_BEGIN_CPU_TIME", Long.valueOf(SystemClock.elapsedRealtime()));
        MiniAppFileDao miniAppFileDao2 = (MiniAppFileDao) aLambdaS163S0110000_11.l0;
        MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao2.metaInfo;
        if (miniAppMetaInfo.LJIJJLI) {
            SchemaInfo schemaInfo = miniAppFileDao2.schema;
            if (schemaInfo != null && (startPage = schemaInfo.getStartPage()) != null) {
                if (!miniAppMetaInfo.LJII().containsKey(AppConfigParser.getPagePath(startPage))) {
                    startPage = (String) miniAppMetaInfo.LJJIJIIJIL.getValue();
                }
            } else {
                startPage = (String) miniAppMetaInfo.LJJIJIIJIL.getValue();
            }
            String strLJFF = miniAppMetaInfo.LJFF(startPage);
            if (!DebugUtil.DEBUG || (c0ivi = ((MiniAppFileDao) aLambdaS163S0110000_11.l0).metaInfo.LJII().get("app-config.json")) == null || (lynxConfig = c0ivi.LIZ) == null) {
                lynxConfig = ((BdpLynxConfigService) BdpManager.getInst().getService(BdpLynxConfigService.class)).getLynxConfig(strLJFF);
            }
        } else {
            lynxConfig = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lynxConfig.length() == 0) {
            MiniAppFileDao miniAppFileDao3 = (MiniAppFileDao) aLambdaS163S0110000_11.l0;
            appConfigLJFF = miniAppFileDao3.LIZIZ;
            if (appConfigLJFF == null) {
                appConfigLJFF = AppConfigParser.LJ(miniAppFileDao3.metaInfo);
            }
        } else {
            appConfigLJFF = AppConfigParser.LJFF(lynxConfig, ((MiniAppFileDao) aLambdaS163S0110000_11.l0).metaInfo);
        }
        appConfigLJFF.LIZJ = jCurrentTimeMillis;
        appConfigLJFF.LIZLLL = System.currentTimeMillis();
        map.put("PARSE_JSON_END_TS", Long.valueOf(System.currentTimeMillis()));
        map.put("PARSE_JSON_END_CPU_TIME", Long.valueOf(SystemClock.elapsedRealtime()));
        BdpPool.execute(new ALambdaS536S0200000_11(appConfigLJFF, (MiniAppFileDao) aLambdaS163S0110000_11.l0, 18));
        ((MiniAppFileDao) aLambdaS163S0110000_11.l0).LIZIZ = appConfigLJFF;
        return appConfigLJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(boolean z, MiniGameLiveCastWrapper miniGameLiveCastWrapper, int i) {
        super(2);
        this.$t = i;
        this.z1 = z;
        this.l0 = miniGameLiveCastWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0110000_11(TMGRuntime tMGRuntime, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMGRuntime;
        this.z1 = z;
    }
}
