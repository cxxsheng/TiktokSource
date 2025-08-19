package kotlin.jvm.internal;

import X.C0IU8;
import X.C0IY6;
import X.C0IZ9;
import X.C0JRY;
import X.C472600IYl;
import X.C473260IaP;
import X.C475360Idn;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveErrorCode;
import com.bytedance.bdp.app.miniapp.business.security.Status;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.se.security.sensitive.SensitiveServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.MultiResult;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsUserInfoRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.LoginMiniAppModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.Unicorn;
import com.bytedance.unisus.uniservice.security.ISecurityService;
import com.minigame.merge.miniapp.game.live.GameLiveServiceV2Impl;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JscLoader;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapphost.util.TimeMeter;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class ALambdaS94S0100100_11 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(long j, JscLoader jscLoader, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = jscLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(long j, InteractLaunchSchedulerServiceImpl interactLaunchSchedulerServiceImpl, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = interactLaunchSchedulerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(long j, GameLiveServiceV2Impl gameLiveServiceV2Impl, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = gameLiveServiceV2Impl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AbsentValue.Value valueLIZ = ((AbsentValue) aLambdaS94S0100100_11.l0).LIZ(new ALambdaS484S0200000_11(map, (Flow) objectRef, 4), true);
        PuppetValue puppetValue = (PuppetValue) objectRef.element;
        if (puppetValue != null) {
            return puppetValue.suspend(aLambdaS94S0100100_11.j1, TimeUnit.MILLISECONDS);
        }
        if (valueLIZ != null) {
            return valueLIZ.getV();
        }
        throw new IllegalStateException("waitIfAbsent can not run here!");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(long j, MiniAppMetaInfo miniAppMetaInfo, int i) {
        super(2);
        this.$t = i;
        this.j1 = j;
        this.l0 = miniAppMetaInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) {
        Handler v;
        Flow joinIfAbsent = (Flow) obj;
        Intrinsics.checkNotNullParameter(joinIfAbsent, "$this$joinIfAbsent");
        AbsentValue<Handler>.Value<Handler> value = ((TMIRuntime) aLambdaS94S0100100_11.l0).getMLynxJsHandler().getValue();
        if (value != null && (v = value.getV()) != null) {
            final TMIRuntime tMIRuntime = (TMIRuntime) aLambdaS94S0100100_11.l0;
            final long j = aLambdaS94S0100100_11.j1;
            v.post(new Runnable() { // from class: com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime$jscReady$2$1$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    tMIRuntime.setupSharedThread(j);
                }
            });
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("jscReady wait result");
        return chainCreate.waitIfAbsent(((TMIRuntime) aLambdaS94S0100100_11.l0).getMJscLoadValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= aLambdaS94S0100100_11.j1) {
            if (BdpTrace.ENABLE) {
                BdpTrace.appendTrace("miniapp loadUsableLocalMeta meta is not expired, can be used.", null);
            }
            return (MiniAppMetaInfo) aLambdaS94S0100100_11.l0;
        }
        if (!BdpTrace.ENABLE) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp loadUsableLocalMeta meta is expired:");
        sb.append(jLongValue);
        BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        JsLoaderBase.JsData jsData = (JsLoaderBase.JsData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(jsData, "jsData");
        byte[] bArr = jsData.data;
        if (bArr != null) {
            Unicorn.OnLoad(aLambdaS94S0100100_11.j1, 0, bArr, jsData.msg);
            BdpLogger.i("JsLoaderBase", "LoadScriptAsync ：success");
            String str = jsData.keyJsPath;
            if (str != null) {
                ((JscLoader) aLambdaS94S0100100_11.l0).keyJsLoaded(str);
            }
        } else {
            long j = aLambdaS94S0100100_11.j1;
            JsLoaderBase.LoadScriptErrorCode loadScriptErrorCode = jsData.errorCode;
            if (loadScriptErrorCode == null) {
                loadScriptErrorCode = JsLoaderBase.LoadScriptErrorCode.INTERNAL_ERROR;
            }
            Unicorn.OnLoad(j, loadScriptErrorCode.getCode(), null, jsData.msg);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadScriptAsync fail：");
            sb.append(jsData.msg);
            BdpLogger.i("JsLoaderBase", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(SensitiveServiceImpl sensitiveServiceImpl, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = sensitiveServiceImpl;
        this.j1 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) throws Throwable {
        String message;
        Flow map = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS94S0100100_11.j1;
        String str = "success";
        if (th == null) {
            String appId = ((InteractLaunchSchedulerServiceImpl) aLambdaS94S0100100_11.l0).getAppContext().a.getAppId();
            if (appId == null) {
                appId = "";
            }
            LaunchInfo launchInfoLIZLLL = InteractLaunchInfoPool.LIZLLL(appId);
            if (launchInfoLIZLLL != null) {
                launchInfoLIZLLL.envReady(((InteractLaunchSchedulerServiceImpl) aLambdaS94S0100100_11.l0).getAppContext().a.getVersionCode());
            }
            ((InteractLaunchSchedulerServiceImpl) aLambdaS94S0100100_11.l0).dispatchAppLaunchSuccess();
            C472600IYl.LJI(((InteractLaunchSchedulerServiceImpl) aLambdaS94S0100100_11.l0).getAppContext(), "success", jElapsedRealtime, "");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load game js fail:");
            sb.append(th);
            C472600IYl.LJI(((InteractLaunchSchedulerServiceImpl) aLambdaS94S0100100_11.l0).getAppContext(), "fail", jElapsedRealtime, StringBuilderCache.release(sb));
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("runtime load game.js result:");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb2.append(message);
        objArr[0] = StringBuilderCache.release(sb2);
        BdpLogger.i("LaunchSchedulerServiceI", objArr);
        ExternalAccessService externalAccessService = (ExternalAccessService) ((InteractLaunchSchedulerServiceImpl) aLambdaS94S0100100_11.l0).getAppContext().getService(ExternalAccessService.class);
        if (th != null) {
            str = "fail";
        }
        externalAccessService.dispatchCustomEvent("onGameKeyPhase", C0IY6.LIZ(jElapsedRealtime, "game.js", str));
        if (th == null) {
            return null;
        }
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) {
        boolean z;
        Flow map = (Flow) obj;
        NetResult it = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        T t2 = it.data;
        C0IU8 c0iu8 = (C0IU8) t2;
        int i = 0;
        if (c0iu8 != null && c0iu8.LIZ) {
            z = true;
        } else {
            z = false;
        }
        List<Integer> list = null;
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS94S0100100_11.j1;
            C0IU8 c0iu82 = (C0IU8) it.data;
            if (c0iu82 != null) {
                i = c0iu82.LIZJ;
            }
            long j = i;
            if (jCurrentTimeMillis > j) {
                ((GameLiveServiceV2Impl) aLambdaS94S0100100_11.l0).doShowGameLiveGuidePanel(1, null);
            } else {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.runnable(new ALambdaS842S0100000_11((GameLiveServiceV2Impl) aLambdaS94S0100100_11.l0, 411));
                builder.delayed(j - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
                builder.onIO();
                BdpPool.execute(builder.build());
            }
        } else {
            Object[] objArr = new Object[1];
            C0IU8 c0iu83 = (C0IU8) t2;
            if (c0iu83 != null) {
                list = c0iu83.LIZIZ;
            }
            objArr[0] = list;
            BdpLogger.e("GameLiveServiceV2Impl", objArr);
        }
        if (it.errInfo.errCode != DefLocalErrorCode.success.code) {
            ((GameLiveServiceV2Impl) aLambdaS94S0100100_11.l0).clearDailyFirstStart();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(UserInfoRequester userInfoRequester, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = userInfoRequester;
        this.j1 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) throws ErrorCodeEvent {
        Integer numValueOf;
        Flow map = (Flow) obj;
        MultiResult.Multi2 it = (MultiResult.Multi2) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) it.getP1();
        String[] strArr = (String[]) it.getP2();
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: ");
        sb.append(((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIIZZ().getClass().getSimpleName());
        sb.append(", num of files: ");
        if (strArr != null) {
            numValueOf = Integer.valueOf(strArr.length);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("SensitiveManager", objArr);
        if (str != null && !StringsKt__StringsKt.isBlank(str) && strArr != null && strArr.length != 0) {
            String str2 = ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJI().LIZJ;
            if (((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIJJI(str2)) {
                ((BdpNpthService) ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).b.getValue()).addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tma_security_corpus_version", str2)));
                try {
                    ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIILIIL(Status.CREATING);
                    ISecurityService iSecurityServiceLJIIIIZZ = ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIIZZ();
                    byte[] bytes = str.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    boolean zInit = iSecurityServiceLJIIIIZZ.init(strArr, bytes, new byte[]{((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getEnableExemptWord(), ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getEnablePureAlphaMatch(), ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getEnableFullWordMatch(), ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getEnableUrlFilter(), ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getEnableNewDelete(), ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getEnableCompoundWord()});
                    ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).i = (int) (System.currentTimeMillis() - aLambdaS94S0100100_11.j1);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("init duration ");
                    sb2.append(((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).i);
                    sb2.append(" ms, result: ");
                    sb2.append(zInit);
                    String strRelease = StringBuilderCache.release(sb2);
                    BdpLogger.i("SensitiveManager", strRelease);
                    if (zInit) {
                        ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIILIIL(Status.CREATED);
                        ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).p = null;
                    } else {
                        ((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIILIIL(Status.NOT_CREATE);
                        throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.ACTRIE_BUILD_ERROR, strRelease, null), strRelease, null, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sec.sen6.SensitiveServiceImpl$loadServiceIfNeed$5", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.ACTRIE_BUILD_ERROR, e.getMessage(), CollectionsKt__CollectionsJVMKt.listOf(Log.getStackTraceString(e))), String.valueOf(e.getMessage()), e, null);
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append(" vs ");
                sb3.append(((SensitiveServiceImpl) aLambdaS94S0100100_11.l0).LJIIIZ().getCorpusMinVersion());
                String strRelease2 = StringBuilderCache.release(sb3);
                BdpLogger.i("SensitiveManager", "本地资源版本不可用，放弃创建", strRelease2);
                throw new ErrorCodeEvent(new C475360Idn(SensitiveErrorCode.CORPUS_TOO_OLD, strRelease2, null), strRelease2, null, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS94S0100100_11 aLambdaS94S0100100_11, Object obj, Object obj2) {
        String str;
        String string;
        long jLongValue;
        Flow map = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(param, "param");
        LoginMiniAppModel loginMiniAppModel = (LoginMiniAppModel) param.data;
        if (loginMiniAppModel != null) {
            final String session = loginMiniAppModel.data.session;
            if (session != null && session.length() != 0) {
                Long l = loginMiniAppModel.data.sessionexpires;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                final long jCurrentTimeMillis = jLongValue + (System.currentTimeMillis() / 1000);
                final String appId = ((UserInfoRequester) aLambdaS94S0100100_11.l0).getQuery_LoginMiniApp_Appid();
                if (((AbsUserInfoRequester) ((UserInfoRequester) aLambdaS94S0100100_11.l0)).appContext.getAppInfo().isInteractGame()) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    if (!TextUtils.isEmpty(session) && !TextUtils.isEmpty(appId)) {
                        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Iix
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C483500Iqv.LIZ().savePlatformSession(appId, session, jCurrentTimeMillis);
                            }
                        });
                    }
                } else {
                    final Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    if (!TextUtils.isEmpty(session) && !TextUtils.isEmpty(appId)) {
                        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0Iij
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C483820IrR.LIZIZ().savePlatformSession(appId, session, lValueOf);
                            }
                        });
                    }
                }
            }
            String str2 = loginMiniAppModel.data.anonymousid;
            if (str2 != null && (!Intrinsics.areEqual(str2, ((UserInfoRequester) aLambdaS94S0100100_11.l0).LIZJ()))) {
                UserInfoRequester userInfoRequester = (UserInfoRequester) aLambdaS94S0100100_11.l0;
                if (((AbsUserInfoRequester) userInfoRequester).appContext.getAppInfo().isInteractGame()) {
                    C0JRY.LIZIZ(((AbsUserInfoRequester) userInfoRequester).appContext.getApplicationContext(), "tmaUser").edit().putString("anonymousId", str2).commit();
                } else {
                    C0JRY.LIZIZ(((AbsUserInfoRequester) userInfoRequester).appContext.getApplicationContext(), "mgl_user").edit().putString("anonymousId", str2).commit();
                }
            }
            String str3 = "";
            if (TextUtils.isEmpty(loginMiniAppModel.data.code)) {
                ((UserInfoRequester) aLambdaS94S0100100_11.l0).LJII("");
            } else {
                String str4 = loginMiniAppModel.data.openid;
                if (str4 != null) {
                    UserInfoRequester userInfoRequester2 = (UserInfoRequester) aLambdaS94S0100100_11.l0;
                    if (!((AbsUserInfoRequester) userInfoRequester2).appContext.getAppInfo().isInteractGame() ? (string = C0JRY.LIZIZ(((AbsUserInfoRequester) userInfoRequester2).appContext.getApplicationContext(), "mgl_openid").getString("openId", "")) != null : (string = C0JRY.LIZIZ(((AbsUserInfoRequester) userInfoRequester2).appContext.getApplicationContext(), "tmaOpenid").getString("openId", "")) != null) {
                        str3 = string;
                    }
                    if (true ^ Intrinsics.areEqual(str4, str3)) {
                        ((UserInfoRequester) aLambdaS94S0100100_11.l0).LJII(str4);
                    }
                }
            }
            str = "success";
        } else {
            str = "fail";
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_login_result", ((AbsUserInfoRequester) ((UserInfoRequester) aLambdaS94S0100100_11.l0)).appContext, null, null);
        c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(TimeMeter.currentMillis() - aLambdaS94S0100100_11.j1));
        c473260IaPLIZ.LIZ.kv("status", str);
        c473260IaPLIZ.LIZ();
        return param;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS94S0100100_11) (LINE:50855936) kotlin.jvm.internal.ALambdaS94S0100100_11.$t int, block:B:2:0x0000 */
    public ALambdaS94S0100100_11(AbsentValue absentValue, AbsentValue<N> absentValue2, long j) {
        int i;
        super(2);
        this.$t = i;
        this.l0 = absentValue;
        this.j1 = absentValue2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S0100100_11(TMIRuntime tMIRuntime, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = tMIRuntime;
        this.j1 = j;
    }
}
